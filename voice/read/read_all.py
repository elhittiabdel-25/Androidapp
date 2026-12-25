"""Reads all of Kareem's clips again, on GPUs: Kaggle, through the workflow voice-read of the branch voice-train.

    GPU=0 python read_all.py K/N jobs.json OUT MODEL JUDGE_DIR          (process K of N)

For each clip up to 6 polished readings (reader.py), each stored exactly as the app will play it and heard by two
recognisers: the judge, letter by letter, and Whisper large-v3-turbo, word by word. The clearest stays.
Writes OUT/ogg/<card>/<key>.ogg, OUT/raw/<card>/<key>.flac (before the last touch) and OUT/read-K.jsonl (a line a clip).
jobs.json comes from tools/tts/jobs.py."""
import json, os, re, sys, time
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
    """Share of the words misheard."""
    a, b = words(ref), words(hyp); p = list(range(len(b) + 1))
    for i, x in enumerate(a, 1):
        q = [i]
        for j, y in enumerate(b, 1): q.append(min(p[j] + 1, q[j - 1] + 1, p[j - 1] + (x != y)))
        p = q
    return min(1.0, p[-1] / max(1, len(a)))


def heard(a):
    x = torch.from_numpy(R.resample_poly(a.astype(np.float64), 320, 441).astype(np.float32)).to(W.device)
    return whisper.decode(W, whisper.log_mel_spectrogram(whisper.pad_or_trim(x), n_mels=W.dims.n_mels), opt).text.strip()


mine = [j for i, j in enumerate(jobs) if i % N == K]; log = open(f"{OUT}/read-{K}.jsonl", "a", encoding="utf-8"); t0 = time.time(); S = []
for n, job in enumerate(mine):
    if time.time() > STOP: print("time is up at", n, flush=True); break
    card, key = job["id"].split("/"); ogg, tmp = f"{OUT}/ogg/{card}/{key}.ogg", f"/tmp/read-{K}.ogg"; os.makedirs(os.path.dirname(ogg), exist_ok=True); os.makedirs(f"{OUT}/raw/{card}", exist_ok=True)
    tail = 0.5 if key == "title" else 0.25 if card == "_lead" else R.TAIL; best, seen = None, []
    for r in range(6):
        L = R.Line(voice, judge, job["ids"], job["text"]); h = L.polish(*((8, 14) if r == 0 else (6, 10)), R.seed(job["id"], r)); raw, spans = R.breathe(h[2], h[3])
        sec = R.save(R.touch(raw), tmp, tail); z = R.load(tmp); d = judge.doubt(z, L.y); t = heard(z); w = wrong(job["text"], t); seen.append(round(w, 3))
        if best is None or d + w < best["d"] + best["w"]:
            best = dict(id=job["id"], d=round(float(d), 4), w=round(w, 4), heard=t, sec=round(sec, 3), at=[round(x * 1000) for x, _ in spans], end=round(spans[-1][1] * 1000), weak=[round(float(x), 2) for x in h[1]]); os.replace(tmp, ogg)
            sf.write(f"{OUT}/raw/{card}/{key}.flac", np.clip(raw, -1, 1), R.SR, subtype="PCM_16")
        if d < 0.05 and w == 0 or r >= 2 and d < 0.06 and len(set(seen)) == 1: break
    best["tries"] = seen; log.write(json.dumps(best, ensure_ascii=False) + "\n"); log.flush(); S.append((best["d"], best["w"], len(seen)))
    if n % 50 == 49 or n == len(mine) - 1: m = np.mean(S, 0); print(f"{K}: {n + 1}/{len(mine)}  doubt {m[0]:.3f}  misheard {m[1] * 100:.1f}%  readings {m[2]:.1f}  {(time.time() - t0) / (n + 1):.2f} s a clip", flush=True)
print(K, "finished", flush=True)
