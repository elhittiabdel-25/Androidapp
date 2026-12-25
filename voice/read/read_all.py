"""Reads all of Kareem's clips again, on GPUs: Kaggle, through the workflow voice-read of the branch voice-train.

    GPU=0 python read_all.py K/N jobs.json OUT MODEL JUDGE_DIR          (process K of N)

For each clip up to 5 polished readings (reader.py), each stored exactly as the app will play it and heard by two
recognisers: the judge, letter by letter, and Whisper large-v3-turbo, word by word. The clearest stays.
Writes OUT/ogg/<card>/<key>.ogg, OUT/raw/<card>/<key>.flac (before the last touch) and OUT/read-K.jsonl (a line a clip).
jobs.json comes from tools/tts/jobs.py."""
import collections, json, os, re, shutil, sys, time
import numpy as np, soundfile as sf, torch, whisper
import onnxruntime as ort
ort.preload_dlls()
import reader as R

K, N = map(int, sys.argv[1].split("/")); jobs = json.load(open(sys.argv[2], encoding="utf-8")); OUT = sys.argv[3]; G = int(os.environ.get("GPU", "0")); STOP = time.time() + 3600 * float(os.environ.get("HOURS", "10"))
voice, judge = R.Voice(sys.argv[4], G), R.Judge(sys.argv[5], G); W = whisper.load_model("turbo", device=f"cuda:{G}"); opt = whisper.DecodingOptions(language="ar", without_timestamps=True, temperature=0.0)


def words(t):
    t = R._MARK.sub("", t.replace("ﷺ", " صلى الله عليه وسلم ").replace("ﷻ", " جل جلاله ")).translate(str.maketrans("٠١٢٣٤٥٦٧٨٩", "0123456789"))
    return R.digits([R.same(w).replace("ؤ", "و").replace("ئ", "ي").replace("ء", "") for w in re.sub(r"[^\u0621-\u064a\u06710-9 ]", " ", t).split()])


def wrong(ref, hyp):
    """Share of the words misheard; a word that differs only in its long vowels («رضا», «رضى») counts a quarter."""
    a, b = words(ref), words(hyp); bone = lambda w: re.sub("[اويه]", "", w); p = list(range(len(b) + 1))
    if "".join(a) == "".join(b): return 0.0
    for i, x in enumerate(a, 1):
        q = [i]
        for j, y in enumerate(b, 1): q.append(min(p[j] + 1, q[j - 1] + 1, p[j - 1] + (0 if x == y else .25 if len(x) > 2 and bone(x) == bone(y) else 1)))
        p = q
    return min(1.0, p[-1] / max(1, len(a)))


def heard(a):
    x = torch.from_numpy(R.resample_poly(a.astype(np.float64), 320, 441).astype(np.float32)).to(W.device)
    return whisper.decode(W, whisper.log_mel_spectrogram(whisper.pad_or_trim(x), n_mels=W.dims.n_mels), opt).text.strip()


spent = collections.defaultdict(float)
def timed(name, f):
    def g(*a, **k):
        t = time.time(); r = f(*a, **k); spent[name] += time.time() - t; return r
    return g
voice.text, voice.beat, voice.sound, judge.hear, heard = timed("text", voice.text), timed("rhythm", voice.beat), timed("sound", voice.sound), timed("judge", judge.hear), timed("whisper", heard)
R.touch, R.save, R.load = timed("touch", R.touch), timed("file", R.save), timed("file", R.load)


def one(job):
    card, key = job["id"].split("/"); ogg, tmp = f"{OUT}/ogg/{card}/{key}.ogg", f"/tmp/read-{K}.ogg"; os.makedirs(os.path.dirname(ogg), exist_ok=True); os.makedirs(f"{OUT}/raw/{card}", exist_ok=True)
    tail = 0.5 if key == "title" else 0.25 if card == "_lead" else R.TAIL; best, seen = None, []
    for r in range(5):
        L = R.Line(voice, judge, job["ids"], job["text"]); h = L.polish(8, 4, R.seed(job["id"], r)); raw, spans = R.breathe(h[2], h[3])
        sec = R.save(R.touch(raw), tmp, tail); z = R.load(tmp); d = judge.doubt(z, L.y); t = heard(z); w = wrong(job["text"], t); seen.append([round(float(d), 3), round(w, 3)])
        if best is None or d + w < best["d"] + best["w"]:
            best = dict(id=job["id"], d=round(float(d), 4), w=round(w, 4), heard=t, sec=round(sec, 3), at=[round(x * 1000) for x, _ in spans], end=round(spans[-1][1] * 1000), weak=[round(float(x), 2) for x in h[1]]); shutil.move(tmp, ogg)
            sf.write(f"{OUT}/raw/{card}/{key}.flac", np.clip(raw, -1, 1), R.SR, subtype="PCM_16")
        # clear to both; or, on a second reading, Whisper hears every word (the judge's own quirks stay); or both keep hearing the same
        if best["w"] < 0.04 and (r or best["d"] < 0.05 and max(best["weak"]) < 0.12) or r > 1 and len({x[1] for x in seen}) == 1: break
    return dict(best, tries=seen)


mine = [j for i, j in enumerate(jobs) if i % N == K]; log = open(f"{OUT}/read-{K}.jsonl", "a", encoding="utf-8"); t0 = time.time(); S = []; again = []
for n, job in enumerate(mine + [None]):
    if time.time() > STOP: print("time is up at", n, flush=True); break
    for x in ([job] if job else again):
        try: b = one(x)
        except Exception as e:
            print(K, x["id"], "failed:", repr(e)[:160], flush=True); torch.cuda.empty_cache()
            if job: again.append(x)
            continue
        log.write(json.dumps(b, ensure_ascii=False) + "\n"); log.flush(); S.append((b["d"], b["w"], len(b["tries"])))
    if S and (n % 50 == 49 or n == len(mine)): m = np.mean(S, 0); print(f"{K}: {len(S)}/{len(mine)}  doubt {m[0]:.3f}  misheard {m[1] * 100:.1f}%  readings {m[2]:.1f}  {(time.time() - t0) / len(S):.2f} s a clip |", " ".join(f"{k} {v / len(S):.2f}" for k, v in spent.items()), flush=True)
    if n == 20: print(K, "memory:", os.popen("nvidia-smi --query-gpu=memory.used,utilization.gpu --format=csv,noheader").read().replace("\n", " | "), flush=True)
print(K, "finished", len(again), "failed once", flush=True)
