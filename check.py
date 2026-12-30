"""The size of each ayah of Al-Husary, asked for once; the app shows the size of a surah before it is downloaded."""
import concurrent.futures as c, urllib.request as u, time
U = "https://cdn.islamic.network/quran/audio/128/ar.husary/%d.mp3"
def size(n):
    for t in range(6):
        try: return int(u.urlopen(u.Request(U % n, method="HEAD", headers={"User-Agent": "rafiqi"}), timeout=20).headers["Content-Length"])
        except Exception as e: time.sleep(2 + 3 * t); err = e
    print("no", n, err); return 0
with c.ThreadPoolExecutor(6) as p: S = list(p.map(size, range(1, 6237)))
print("missing", S.count(0))
for i in range(0, 6236, 60): print("SIZES", i, " ".join(str(round(s / 1000)) for s in S[i:i + 60]))
