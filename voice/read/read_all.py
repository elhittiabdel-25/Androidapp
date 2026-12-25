"""Reads all of Kareem's clips again, on GPUs: Kaggle, through the workflow voice-read of the branch voice-train.

    GPU=0 python read_all.py K/N jobs.json OUT MODEL JUDGE_DIR [ORIGINAL]          (process K of N)

For each clip up to 5 polished readings (reader.py), each stored exactly as the app will play it and heard by two
recognisers: the judge, letter by letter, and Whisper large-v3-turbo, word by word. The clearest stays.
Writes OUT/ogg/<card>/<key>.ogg, OUT/raw/<card>/<key>.flac (before the last touch) and OUT/read-K.jsonl (a line a clip).
jobs.json comes from tools/tts/jobs.py. A job with "before", the score of its clip so far, is a hard line: it is read by three voices, ours and
ours with half and three quarters of the original Kareem (ORIGINAL) reading the text; the clip is written only if it got better."""
import collections, json, os, re, shutil, sys, time
import numpy as np, soundfile as sf, torch, whisper
import onnxruntime as ort
ort.preload_dlls()
import reader as R

K, N = map(int, sys.argv[1].split("/")); jobs = json.load(open(sys.argv[2], encoding="utf-8")); OUT = sys.argv[3]; G = int(os.environ.get("GPU", "0")); STOP = time.time() + 3600 * float(os.environ.get("HOURS", "10"))
judge = R.Judge(sys.argv[5], G); VOICES = [R.Voice(sys.argv[4], G)] + ([R.Voice(sys.argv[4], G, x, sys.argv[6]) for x in (.5, .75)] if "before" in jobs[0] else []); W = whisper.load_model("turbo", device=f"cuda:{G}"); opt = whisper.DecodingOptions(language="ar", without_timestamps=True, temperature=0.0)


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
for v in VOICES: v.text, v.beat, v.sound = timed("text", v.text), timed("rhythm", v.beat), timed("sound", v.sound)
judge.hear, heard = timed("judge", judge.hear), timed("whisper", heard)
R.touch, R.save, R.load = timed("touch", R.touch), timed("file", R.save), timed("file", R.load)


def reading(voice, job, r, tail, tmp):
    """One polished reading, stored in tmp as the app will play it, and what both recognisers make of it."""
    L = R.Line(voice, judge, job["ids"], job["text"]); h = L.polish(seed=R.seed(job["id"], r)); raw, spans = R.breathe(h[2], h[3]); a = R.touch(raw)
    sec = R.save(a, tmp, tail); z = R.load(tmp); t = heard(z); weak = [round(float(x), 2) for x in h[1]]
    return dict(id=job["id"], d=round(float(judge.doubt(z, L.y)), 4), w=round(wrong(job["text"], t), 4), quiet=round(R.swallowed(a, spans), 2), heard=t, sec=round(sec, 3), at=[round(x * 1000) for x, _ in spans], end=round(spans[-1][1] * 1000), weak=weak), raw


def one(job):
    card, key = job["id"].split("/"); ogg, tmp = f"{OUT}/ogg/{card}/{key}.ogg", f"/tmp/read-{K}.ogg"; os.makedirs(os.path.dirname(ogg), exist_ok=True); os.makedirs(f"{OUT}/raw/{card}", exist_ok=True)
    tail = 0.5 if key == "title" else 0.25 if card == "_lead" else R.TAIL; best, seen, hard = None, [], "before" in job; low = job.get("before", 99)
    for r in range(6 if hard else 5):
        n = r if hard and r < 3 else best["voice"] if hard else 0                    # hard: once with each voice, then the best one again
        b, raw = reading(VOICES[n], job, r + 5 * hard, tail, tmp); b["voice"] = n; b["score"] = round(b["d"] + b["w"] + b["quiet"] + 0.015 * n, 3); seen.append([n, b["d"], b["w"], b["quiet"]])
        if best is None or b["score"] < best["score"]:
            best = b
            if b["score"] < low - 0.01 or not hard: shutil.move(tmp, ogg); sf.write(f"{OUT}/raw/{card}/{key}.flac", np.clip(raw, -1, 1), R.SR, subtype="PCM_16"); best["taken"] = True
        if hard:
            if best["score"] < 0.05 or r == 2 and best["score"] > low - 0.03 or r > 2 and best["score"] < 0.1: break      # clear; or nothing helps: the recognisers' own quirk
        # clear to both; or, on a second reading, Whisper hears every word (the judge's own quirks stay); or both keep hearing the same
        elif best["w"] < 0.04 and (r or best["d"] < 0.05 and max(best["weak"]) < 0.12) or r > 1 and len({x[2] for x in seen}) == 1: break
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
        log.write(json.dumps(b, ensure_ascii=False) + "\n"); log.flush(); S.append((b["d"], b["w"], len(b["tries"]), "taken" in b))
    if S and (n % 50 == 49 or n == len(mine)): m = np.mean(S, 0); print(f"{K}: {len(S)}/{len(mine)}  doubt {m[0]:.3f}  misheard {m[1] * 100:.1f}%  readings {m[2]:.1f}  taken {m[3] * 100:.0f}%  {(time.time() - t0) / len(S):.2f} s a clip |", " ".join(f"{k} {v / len(S):.2f}" for k, v in spent.items()), flush=True)
print(K, "finished", len(again), "failed once", flush=True)
