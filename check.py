"""How long is Al-Husary's whole recitation, and how small does it get? 700 of 6,236 ayahs spread evenly; asks only for sizes, and encodes 40."""
import concurrent.futures as c, subprocess, urllib.request as u, os, time
U = "https://cdn.islamic.network/quran/audio/128/ar.husary/%d.mp3"
def size(n):
    for t in range(4):
        try: return n, int(u.urlopen(u.Request(U % n, method="HEAD", headers={"User-Agent": "rafiqi"}), timeout=20).headers["Content-Length"])
        except Exception as e: time.sleep(2); err = e
    print("no", n, err); return n, None
ns = list(range(4, 6237, 9))
with c.ThreadPoolExecutor(6) as p: S = [(n, s) for n, s in p.map(size, ns) if s]
mean = sum(s for _, s in S) / len(S); print("RESULT sampled", len(S), "mean bytes", round(mean), "total GB at source", round(mean * 6236 / 1e9, 2))
src = dur = 0; out = {}
for n, _ in S[::len(S) // 40]:
    open("a.mp3", "wb").write(u.urlopen(u.Request(U % n, headers={"User-Agent": "rafiqi"})).read()); src += os.path.getsize("a.mp3")
    dur += float(subprocess.check_output(["ffprobe", "-v", "0", "-show_entries", "format=duration", "-of", "csv=p=0", "a.mp3"]))
    for k in (16, 24, 32):
        subprocess.check_call(["ffmpeg", "-v", "error", "-y", "-i", "a.mp3", "-af", "atempo=1.25", "-ac", "1", "-c:a", "libopus", "-b:a", f"{k}k", "a.ogg"]); out[k] = out.get(k, 0) + os.path.getsize("a.ogg")
print("RESULT hours at his own pace", round(mean * 6236 * dur / src / 3600, 1)); [print("RESULT opus", k, "kbps at 1.25x: MB", round(mean * 6236 * v / src / 1e6)) for k, v in out.items()]
