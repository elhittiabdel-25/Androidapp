"""A card's animation with its voice, as a video: python3 film.py OUT.mp4 id [--old] [--speed 1.5]
--old plays every beat at its fixed time, as the app did before tracks.json. Run build.sh first."""
import glob, json, os, re, subprocess, sys
here = os.path.dirname(os.path.abspath(__file__)); root = os.path.join(here, "../../.."); A = f"{root}/app/src/main/assets"
O = os.environ.get("SCENE_OUT", "/tmp/scenes"); sys.path.insert(0, f"{root}/tools/cards")
import numpy as np
args = sys.argv[1:]; old = "--old" in args; speed = float(args[args.index("--speed") + 1]) if "--speed" in args else 1.0
out, cid = args[0], args[1]
c = next(c for c in json.load(open(f"{A}/content/cards.json", encoding="utf-8"))["cards"] if c["id"] == cid); s = c["scene"]; its = s["items"]
pauses = json.load(open(f"{root}/tools/cards/pauses.json")); from tracks import beat_ms; natural = beat_ms()
keys = [a["key"] for a in c["audio"]]; clips, t = [], 0.4
for k in keys:
    r = speed; d = pauses[f"{cid}/{k}"][1] / 1000 / r
    clips.append((k, t, d, r)); t += d
FPS = 25; at = {k: (a, d) for k, a, d, _ in clips}
def go(track, x):
    p = [(0, 0)] + list(zip(track[::2], track[1::2]))
    for (u0, p0), (u1, p1) in zip(p, p[1:]):
        if x < u1: return p0 + (p1 - p0) * max(0, min(1, (x - u0) / max(u1 - u0, 1e-4)))
    return p[-1][1]
lines = []
for n in range(int((t + 0.8) * FPS)):
    now = n / FPS; b = []
    for i in its:
        a, d = at[i["at"]]; x = (now - a) / d
        if x < i["frac"]: b.append(0.0)
        elif old: b.append(min(1.0, (now - a - i["frac"] * d) * 1000 / natural.get(i.get("kind", ""), 1000)))
        else: b.append(go(i["track"], min(1, (x - i["frac"]) / max(i["to"] - i["frac"], 1e-3))))
    lines.append(" ".join(f"{v:.4f}" for v in [now + 2] + b))
open(f"{O}/beats.txt", "w").write("\n".join(lines))
row = "\t".join([cid, s["layout"], "|".join(x["title"] for x in s.get("sides", []))] + ["¦".join([x.get("kind", ""), x.get("sub", ""), str(x.get("side", -1)), str(x.get("value", 0))]) for x in its])
open(f"{O}/film.tsv", "w", encoding="utf-8").write(row)
std = sorted(glob.glob("/opt/gradle*/lib/kotlin-stdlib-2*.jar"))[0]
j = subprocess.Popen(["java", "-Djava.awt.headless=true", "-cp", f"{O}/all:{std}", "app.usulcards.ui.Film", f"{O}/film.tsv", f"{root}/app/src/main/res/font", f"{O}/beats.txt"], stdout=subprocess.PIPE, stderr=subprocess.DEVNULL)
cmd = ["ffmpeg", "-y", "-v", "error", "-f", "rawvideo", "-pix_fmt", "bgr24", "-s", "480x330", "-r", str(FPS), "-i", "-"]
SR = 48000; sound = np.zeros(int(len(lines) / FPS * SR) + SR, np.float32)                 # the clips one after the other, 9 dB up as in the app
for k, a, _, r in clips:
    x = np.frombuffer(subprocess.run(["ffmpeg", "-v", "error", "-i", f"{A}/audio/{cid}/{k}.ogg"] + (["-af", f"atempo={r}"] if r != 1 else []) + ["-ar", str(SR), "-ac", "1", "-f", "f32le", "-"], capture_output=True, check=True).stdout, np.float32)
    p = int(a * SR); x = x[:len(sound) - p]; sound[p:p + len(x)] += x * 10 ** (9 / 20)
assert np.abs(sound).max() > 0.05, "no sound"
(np.clip(sound, -1, 1) * 32767).astype("<i2").tofile(f"{O}/film.pcm"); cmd += ["-f", "s16le", "-ar", str(SR), "-ac", "1", "-i", f"{O}/film.pcm"]
subprocess.run(cmd + ["-map", "0:v", "-map", "1:a", "-t", str(len(lines) / FPS), "-c:v", "libx264", "-crf", "20", "-preset", "veryfast", "-pix_fmt", "yuv420p", "-c:a", "aac", out], stdin=j.stdout, check=True)
print(out, f"{len(lines) / FPS:.1f} s")
