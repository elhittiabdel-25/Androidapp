"""Writes tools/cards/pauses.json: for every voice clip, its length and its pauses (ms), measured with ffmpeg.
Run after new or re-voiced clips (only clips whose size changed are measured again): python3 tools/cards/pauses.py"""
import concurrent.futures as cf, glob, json, os, re, subprocess
HERE = os.path.dirname(os.path.abspath(__file__)); A = os.path.join(HERE, "../../app/src/main/assets/audio"); OUT = os.path.join(HERE, "pauses.json")
old = json.load(open(OUT)) if os.path.exists(OUT) else {}
def one(f):
    key = os.path.relpath(f, A)[:-4]; size = os.path.getsize(f)
    if key in old and old[key][0] == size: return key, old[key]
    r = subprocess.run(["ffmpeg", "-hide_banner", "-i", f, "-af", "silencedetect=noise=-34dB:d=0.09", "-f", "null", "-"], capture_output=True, text=True).stderr
    end = re.findall(r"time=(\d+):(\d+):([\d.]+)", r)[-1]
    ms = round((int(end[0]) * 3600 + int(end[1]) * 60 + float(end[2])) * 1000)
    a = [round(float(x) * 1000) for x in re.findall(r"silence_start: (-?[\d.]+)", r)]; b = [round(float(x) * 1000) for x in re.findall(r"silence_end: ([\d.]+)", r)]
    b += [ms] * (len(a) - len(b))
    return key, [size, ms, [[max(0, x), y] for x, y in zip(a, b)]]
fs = [f for f in sorted(glob.glob(f"{A}/*/*.ogg")) if "/_lead/" not in f]
with cf.ThreadPoolExecutor(3) as ex: res = dict(ex.map(one, fs))
open(OUT, "w").write("{\n" + ",\n".join(f'"{k}": {json.dumps(v, separators=(",", ":"))}' for k, v in sorted(res.items())) + "\n}\n")
print(len(res), "clips")
