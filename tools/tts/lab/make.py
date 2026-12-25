"""make.py OUT CLIPS.json W/N: for each app clip (card, key, text): what the app plays now, and the same text polished."""
import sys, json, os, subprocess, wave, time, numpy as np
sys.path.insert(0, "/home/claude/voice"); import lab, polish, judge
A = "/home/claude/androidapp/app/src/main/assets/audio/"; SR = 22050
def dec(p, tempo=1.0): return np.frombuffer(subprocess.run(["ffmpeg", "-v", "error", "-i", p, *(["-af", f"atempo={tempo}"] if tempo != 1 else []), "-ar", str(SR), "-ac", "1", "-f", "f32le", "-"], capture_output=True).stdout, np.float32).copy()
def wav(p, a):
    w = wave.open(p, "wb"); w.setnchannels(1); w.setsampwidth(2); w.setframerate(SR); w.writeframes((np.clip(a, -1, 1) * 32767).astype("<i2").tobytes()); w.close()
def breathe(a, most=0.42):
    """The voice keeps its own pauses; only one longer than `most` is shortened, from its middle. Quiet ends trimmed."""
    n = int(.01 * SR); e = np.array([np.abs(a[i:i + n]).max() for i in range(0, len(a) - n + 1, n)]); q = e < 0.006; on = np.where(~q)[0]
    if not len(on): return a
    out = []; at = max(0, on[0] - 6) * n; i = on[0]; end = min(len(e), on[-1] + 18)
    while i < on[-1]:
        if q[i]:
            j = i
            while q[j]: j += 1
            if (j - i) * .01 > most:
                cut = int(((j - i) * .01 - most) * SR); mid = (i + j) // 2 * n; out.append(a[at:mid - cut // 2]); at = mid - cut // 2 + cut
            i = j
        else: i += 1
    out.append(a[at:end * n]); b = np.concatenate(out).copy(); f = int(.02 * SR); b[-f:] *= np.linspace(1, 0, f); return b
if __name__ == "__main__":
    out, clips = sys.argv[1], json.load(open(sys.argv[2])); w, n = map(int, sys.argv[3].split("/")); os.makedirs(out, exist_ok=True); v = lab.Voice()
    old = set(open(A + "old-kareem.txt").read().split())
    for i, (c, key, s) in enumerate(clips):
        if i % n != w: continue
        t = time.time(); o = f"audio/{c}/{key}.ogg" in old; now = dec(A + f"{c}/{key}.ogg"); L = polish.Line(v, s, noise=0.5); best, h, first, bk = L.polish(6, 8, seed=i); new = breathe(h[2])
        a, ha = judge.score(now, s); b, hb = judge.score(new, s); wav(f"{out}/{i:02d}-new.wav", new); wav(f"{out}/{i:02d}-now.wav", dec(A + f"{c}/{key}.ogg", 1.25) if o else now)
        print(json.dumps(dict(i=i, id=f"{c}/{key}", old=o, now=a, one=first[0], best=bk[0], new=b, sec_now=len(now) / SR / (1.25 if o else 1), sec_new=len(new) / SR, listens=L.calls, took=time.time() - t, text=judge.target(s)[1], heard_now=ha, heard_new=hb), ensure_ascii=False), flush=True)
