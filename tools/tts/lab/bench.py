"""bench.py NAME JSON [N] [SEEDS]: one voice recipe on the test lines; two workers. Results are kept in res/NAME.json."""
import json, os, sys, subprocess, numpy as np
H = "/home/claude/voice/"
def edit(a, b):
    d = list(range(len(b) + 1))
    for i, x in enumerate(a):
        p, d[0] = d[0], i + 1
        for j, y in enumerate(b): p, d[j + 1] = d[j + 1], min(d[j + 1] + 1, d[j] + 1, p + (x != y))
    return d[-1]
_enc = None
def ear():
    global _enc
    if _enc is None:
        import io, contextlib
        from resemblyzer import VoiceEncoder
        import torch; keep = torch.load; torch.load = lambda *p, **k: keep(*p, **{**k, "weights_only": False})      # the weights that come inside the installed package (old file format)
        with contextlib.redirect_stdout(io.StringIO()): _enc = VoiceEncoder("cpu")
        torch.load = keep; torch.set_num_threads(int(os.environ.get("TH", "2")))
    return _enc
def look(a, text, refs, rate=22050):
    import judge, pyworld
    from scipy.signal import resample_poly
    from speechmos import dnsmos
    y, _ = judge.target(text); P, L = judge.hear(a, rate); doubt = -judge.forward(P, y) / len(y); heard = judge.greedy(L); h = [judge.FOLD[c] for c in heard if c in judge.FOLD]; yt = [judge.FOLD[c] for c in judge.target(text)[1] if c in judge.FOLD]
    x = resample_poly(a.astype(np.float64), 320, 441) if rate == 22050 else a.astype(np.float64); x16 = (x / max(1e-6, np.abs(x).max()) * 0.7).astype(np.float32)
    q = dnsmos.run(x16, sr=16000) if os.environ.get("MOS") else dict(ovrl_mos=0, sig_mos=0, p808_mos=0)
    e, part, _ = ear().embed_utterance(x16, return_partials=True, rate=4); part = part / np.linalg.norm(part, axis=1, keepdims=True)
    f, t = pyworld.dio(x, 16000, f0_floor=60, f0_ceil=320, frame_period=10); f = pyworld.stonemask(x, f, t, 16000); v = f[f > 0]; st = 12 * np.log2(v / 110) if len(v) else np.zeros(1)
    return dict(doubt=float(doubt), cer=edit(yt, h) / len(yt), ovrl=float(q["ovrl_mos"]), sig=float(q["sig_mos"]), p808=float(q["p808_mos"]), owner=float(e @ refs["owner"]), base=float(e @ refs["base"]), steady=float((part @ part.mean(0) / np.linalg.norm(part.mean(0))).min()), pitch=float(np.median(st)), melody=float(np.percentile(st, 90) - np.percentile(st, 10)), rate=len(y) / (len(a) / rate), heard=heard)
KEYS = "doubt cer ovrl sig p808 owner base steady pitch melody rate".split()
def main(name, cfg, n, seeds):
    ps = [subprocess.Popen([sys.executable, __file__, "--w", str(w), json.dumps(cfg), str(n), str(seeds)], stdout=subprocess.PIPE, env={**os.environ, "TH": "1", "TTS_THREADS": "1", "OMP_NUM_THREADS": "1"}) for w in (0, 1)]
    rows = [json.loads(l) for p in ps for l in p.communicate()[0].decode().splitlines() if l.startswith("{")]
    os.makedirs(H + "res", exist_ok=True); json.dump(dict(cfg=cfg, rows=rows), open(H + f"res/{name}.json", "w"), ensure_ascii=False)
    show(name, rows)
def show(name, rows):
    m = {k: np.mean([r[k] for r in rows]) for k in KEYS}; d = [r["doubt"] for r in rows]
    print(f"{name:22s} doubt {m['doubt']:.3f} (med {np.median(d):.3f}, bad {np.mean(np.array(d) > .2) * 100:3.0f}%) cer {m['cer']:.3f} | sig {m['sig']:.2f} ovrl {m['ovrl']:.2f} p808 {m['p808']:.2f} | owner {m['owner']:.3f} base {m['base']:.3f} steady {m['steady']:.3f} | pitch {m['pitch']:+.1f} melody {m['melody']:.1f} rate {m['rate']:.1f}  n={len(rows)}", flush=True)
if __name__ == "__main__":
    if sys.argv[1] == "--w":
        sys.path.insert(0, H); import lab
        w, cfg, n, seeds = int(sys.argv[2]), json.loads(sys.argv[3]), int(sys.argv[4]), int(sys.argv[5]); T = json.load(open(H + "test.json"))[:n]; refs = {k: np.array(v) for k, v in json.load(open(H + "refs.json")).items()}
        v = lab.Voice(cfg.get("parts", "e399")); kw = {k: x for k, x in cfg.items() if k != "parts"}
        for i, (c, k, j, s) in enumerate(T):
            if i % 2 != w: continue
            for sd in range(seeds): print(json.dumps({"i": i, "seed": sd, **look(v.say(s, seed=1000 * sd + i, **kw), s, refs)}, ensure_ascii=False), flush=True)
    else: main(sys.argv[1], json.loads(sys.argv[2]), int(sys.argv[3]) if len(sys.argv) > 3 else 30, int(sys.argv[4]) if len(sys.argv) > 4 else 2)
