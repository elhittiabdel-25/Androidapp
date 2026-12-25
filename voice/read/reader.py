"""Reads a text in Kareem's voice the way the app's clips are read since 2026-12-25 (the owner chose it by ear).

1. The voice draws lots for every moment (rhythm and colour). Several takes are drawn, a recogniser says how sure it is of
   each letter, every word keeps its clearest draw, and the whole is sounded once, in one breath: no cuts.
2. The voice keeps its own pauses, learned from the owner's reading; only one longer than 0.42 s is shortened.
3. The last touch, as for an audiobook: takes the phone microphone's colour off, keeps the ends of sentences from fading,
   evens the loudness (-25 LUFS, like all clips; the player adds 9 dB).

    TTS_TOOLS=DIR python3 tools/tts/reader.py "نص مشكول" out.ogg
In TTS_TOOLS: kareem-ft-e399.onnx (release voice-ft) in vits-piper-ar_JO-kareem-medium/ as ar_JO-kareem-medium.onnx, and the
recogniser sherpa-onnx-omnilingual-asr-1600-languages-300M-ctc-int8-2025-11-12/ (sherpa-onnx's asr-models release).
All clips at once, on a GPU: tools/tts/read_all.py."""
import os, re, subprocess, sys, zlib
import numpy as np
import onnxruntime as ort
from scipy.signal import fftconvolve, firwin2, lfilter, resample_poly
from scipy.ndimage import maximum_filter1d, uniform_filter1d
try: from numba import njit
except ImportError: njit = lambda **k: (lambda f: f)

SR, HOP = 22050, 256
NOISE, NOISE_W = 0.5, 0.8                  # calmer than Piper's 0.667: a quarter of the badly unclear lines, the same melody
MARKS, QUIET = (4, 8, 10, 11, 12, 13), (0, 1, 2, 3, 120, 121)      # the voice's symbols: punctuation; others that take no time of their own
HEAD, TAIL = 0.06, 0.39                    # silence around a clip: 0.45 s between two sentences of a card
TOOLS = os.environ.get("TTS_TOOLS", "/home/claude/tts-tools")


def session(model, gpu=None):
    o = ort.SessionOptions(); o.intra_op_num_threads = int(os.environ.get("TTS_THREADS", "2")); o.inter_op_num_threads = 1; o.log_severity_level = 3
    p = ["CPUExecutionProvider"]
    if gpu is not None: p.insert(0, ("CUDAExecutionProvider", {"device_id": gpu, "cudnn_conv_algo_search": "HEURISTIC", "arena_extend_strategy": "kSameAsRequested"}))
    s = ort.InferenceSession(model, o, providers=p); r = ort.RunOptions()
    if gpu is not None:
        if s.get_providers()[0] != "CUDAExecutionProvider": raise SystemExit("no GPU for onnxruntime")
        r.add_run_config_entry("memory.enable_memory_arena_shrinkage", f"gpu:{gpu}")            # clips differ in length: give memory back
    return lambda outs, feeds: s.run(outs, feeds, r)


def together(run, X, step, room):
    """Runs a list of arrays [..., length] in batches, padded to whole `step`s, at most `room` of length a batch."""
    out = []; X = list(X)
    while X:
        size = -(-max(x.shape[-1] for x in X) // step) * step; n = max(1, min(len(X), room // size)); b = X[:n]; Z = np.zeros((n, *b[0].shape[:-1], size), np.float32)
        for z, x in zip(Z, b): z[..., :x.shape[-1]] = x
        try: out += list(run(Z, [x.shape[-1] for x in b])); X = X[n:]
        except Exception:                                                  # no memory: half as many
            if n == 1: raise
            room = n // 2 * size
    return out


class Voice:
    """Kareem in four parts: text, rhythm, melody, sound; many takes at a time.
    share: how much of the original Kareem reads the text. The voice knows some 650 lines by heart, those of its training, and about
    30 of them with the faults of their recording (a cut beginning, a slurred end): read by half or three quarters of the
    original they come out right, and the sound stays the same man."""
    def __init__(self, model=None, gpu=None, share=0.0, original=None):
        import onnx
        m = onnx.load(model or f"{TOOLS}/vits-piper-ar_JO-kareem-medium/ar_JO-kareem-medium.onnx")
        if share:
            o = {i.name: i for i in onnx.load(original or f"{TOOLS}/vits-piper-ar_JO-kareem-medium/ar_JO-kareem-medium.base.onnx").graph.initializer}; A = onnx.numpy_helper
            other = {i for n in m.graph.node if not n.name.startswith(("/enc_p", "/dp")) for i in n.input}
            for i in m.graph.initializer:
                if i.name not in other and i.data_type == 1 and i.name in o and o[i.name].dims == i.dims: i.CopyFrom(A.from_array((A.to_array(i) * (1 - share) + A.to_array(o[i.name]) * share).astype(np.float32), i.name))
        info = lambda name, shape: onnx.helper.make_tensor_value_info(name, onnx.TensorProto.FLOAT, shape)
        for n in list(m.graph.node):                                       # the chance in the rhythm comes from outside
            if n.op_type == "RandomNormalLike" and n.name.startswith("/dp"): m.graph.node.remove(n); m.graph.input.append(info(n.output[0], [None, 2, None]))
        del m.graph.value_info[:]; E = "/enc_p/"
        X, K, M, V = E + "encoder/Mul_2_output_0", E + "Cast_1_output_0", E + "Split_output_0", E + "Split_output_1"
        for name, d in ((X, 192), (K, 1), (M, 192), (V, 192), ("/Exp_output_0", 1), ("/Add_output_0", 192), ("/Cast_2_output_0", 1), ("/Mul_7_output_0", 192)): m.graph.value_info.append(info(name, [None, d, None]))
        m.graph.value_info.append(info("/Gather_2_output_0", [])); part = lambda i, o, g=None: session(onnx.utils.Extractor(m).extract_model(i, o).SerializeToString(), g)
        text, beat, flow, dec = part(["input", "input_lengths"], [X, K, M, V]), part([X, K, "/Gather_2_output_0", "/dp/RandomNormalLike_output_0"], ["/Exp_output_0"]), part(["/Add_output_0", "/Cast_2_output_0"], ["/Mul_7_output_0"], gpu), part(["/Mul_7_output_0"], ["output"], gpu)
        self.text = lambda ids: text(None, {"input": np.array([ids], np.int64), "input_lengths": np.array([len(ids)], np.int64)})
        self.beat = lambda x, k, r: beat(None, {X: np.repeat(x, len(r), 0), K: np.repeat(k, len(r), 0), "/Gather_2_output_0": np.array(NOISE_W, np.float32), "/dp/RandomNormalLike_output_0": r})[0][:, 0]
        def sing(Z, n):
            mask = np.stack([np.arange(Z.shape[2]) < k for k in n])[:, None].astype(np.float32)
            a = dec(None, {"/Mul_7_output_0": flow(None, {"/Add_output_0": Z, "/Cast_2_output_0": mask})[0]})[0].reshape(len(Z), -1)
            return [x[:k * HOP] for x, k in zip(a, n)]
        self.sound = lambda Z: together(sing, Z, 64, (48 if gpu is not None else 24) * SR // HOP)      # list of [192, frames] -> list of sounds


# ---- the recogniser: how sure it is of each letter we meant ----
HEAR = {"ا": "اأإآٱى", "أ": "أاإآؤئء", "إ": "إاأئ", "آ": "آاأ", "ٱ": "ٱا", "ى": "ىايأ", "ي": "يىئ", "ئ": "ئيءأؤإ", "ؤ": "ؤوأءئ", "و": "وؤ", "ء": "ءأئؤا", "ة": "ةه", "ه": "هة", " ": " "}
for _c in "بتثجحخدذرزسشصضطظعغفقكلمن": HEAR[_c] = _c      # each letter with the other ways to write the same sound
CLS = {c: k + 1 for k, c in enumerate(HEAR)}
_MARK = re.compile("[\u0610-\u061a\u064b-\u065f\u0670\u0640\u06d6-\u06ed]")


def plain(text):
    t = _MARK.sub("", text.replace("ﷺ", " صلى الله عليه وسلم ").replace("ﷻ", " جل جلاله "))
    return re.sub(" +", " ", re.sub(r"[^\u0621-\u064a\u0671 ]", " ", t)).strip()


def target(text): return [CLS[c] for c in plain(text) if c in CLS]


_UNIT = {k: n for n, w in enumerate(("واحد واحده احد احدي", "اثنان اثنين اثنتان اثنتين اثنا اثني اثنتا اثنتي", "ثلاث ثلاثه", "اربع اربعه", "خمس خمسه", "ست سته", "سبع سبعه", "ثمان ثماني ثمانيه", "تسع تسعه"), 1) for k in w.split()}
_NUM = {**_UNIT, "عشر": 10, "عشره": 10, "مايه": 100, "مائه": 100, "مئه": 100, "مائتان": 200, "مائتين": 200, "مائتا": 200, "مائتي": 200, "الف": 1000, "الفا": 1000, "الاف": 1000, "الفان": 2000, "الفين": 2000, "مليون": 10 ** 6, "ملايين": 10 ** 6,
        **{t + e: 10 * n for n, t in enumerate(("عشر", "ثلاث", "اربع", "خمس", "ست", "سبع", "ثمان", "تسع"), 2) for e in ("ون", "ين")}, **{t + h: 100 * n for n, t in enumerate(("ثلاث", "اربع", "خمس", "ست", "سبع", "ثمان", "تسع"), 3) for h in ("مائه", "مئه", "مايه")}}
same = lambda w: re.sub("[أإآٱ]", "ا", w).replace("ة", "ه").replace("ى", "ي")


def number(w):
    """Value of a number word, with what may stand before it; None for other words."""
    w = same(w)
    if w.isdigit(): return int(w)
    for p in ("", "و", "ف", "ب", "ل", "ك", "ال", "وال", "فال", "بال", "كال", "لل"):
        if w.startswith(p) and w[len(p):] in _NUM: return _NUM[w[len(p):]]


def digits(words):
    """Number words -> digits («ستمائة وتسع وعشرين» -> 629), so that two ways of writing a number are equal."""
    out, run = [], []
    def flush():
        total = cur = 0
        for n in run:
            if n in (1000, 10 ** 6): total += (cur or 1) * n; cur = 0
            elif n == 100 and 0 < cur < 10: cur *= 100
            else: cur += n
        if run: out.append(str(total + cur)); run.clear()
    for i, w in enumerate(words):
        n = number(w)
        if n == 1 and not run and (number(words[i + 1]) if i + 1 < len(words) else None) != 10: n = None      # «أحد», «واحد» alone
        if n is None or run and not same(w).startswith("و") and not (n in (10, 100, 1000, 10 ** 6)): flush()
        if n is None: out.append(w)
        else: run.append(n)
    flush(); return out


@njit(cache=True)
def _forward(P, y):
    """CTC: log-probability that exactly these letters were said."""
    S = len(y); n = 2 * S + 1; a = np.full(n, -1e9); a[0] = P[0, 0]; a[1] = P[0, y[0]]
    for t in range(1, len(P)):
        for s in range(n - 1, -1, -1):
            b = a[s]
            if s > 0: b = np.logaddexp(b, a[s - 1])
            if s > 2 and s % 2 and y[s // 2] != y[s // 2 - 1]: b = np.logaddexp(b, a[s - 2])
            a[s] = b + P[t, y[s // 2] if s % 2 else 0]
    return np.logaddexp(a[n - 1], a[n - 2])


@njit(cache=True)
def _align(P, y):
    """Best path: for each letter its middle frame and how sure the recogniser is of it."""
    S = len(y); n = 2 * S + 1; T = len(P); a = np.full(n, -1e9); a[0] = P[0, 0]; a[1] = P[0, y[0]]; B = np.zeros((T, n), np.int8)
    for t in range(1, T):
        for s in range(n - 1, -1, -1):
            b, k = a[s], 0
            if s > 0 and a[s - 1] > b: b, k = a[s - 1], 1
            if s > 2 and s % 2 and y[s // 2] != y[s // 2 - 1] and a[s - 2] > b: b, k = a[s - 2], 2
            a[s] = b + P[t, y[s // 2] if s % 2 else 0]; B[t, s] = k
    first = np.full(S, -1); last = np.full(S, -1); best = np.full(S, -20.0); s = n - 1 if a[n - 1] > a[n - 2] else n - 2
    for t in range(T - 1, -1, -1):
        if s % 2:
            i = s // 2
            if last[i] < 0: last[i] = t
            first[i] = t; best[i] = max(best[i], P[t, y[i]])
        s -= B[t, s]
    return (first + last) / 2, best


def half(m):
    """The big matrix products in half precision, all else exact: about twice as fast on a GPU."""
    import onnx
    W = {i.name: i for i in m.graph.initializer if i.data_type == 1}; cast = lambda a, b, t: onnx.helper.make_node("Cast", [a], [b], to=t); out = []; done = set()
    used = [i for n in m.graph.node if n.op_type not in ("MatMul", "Conv") for i in n.input]
    for k, n in enumerate(list(m.graph.node)):
        big = [i for i in n.input if i in W and i not in used] if n.op_type in ("MatMul", "Conv") else []
        if not big or len(big) != sum(i in W for i in n.input): out.append(n); continue
        for j, i in enumerate(n.input):
            if i in W:
                if i not in done: W[i].CopyFrom(onnx.numpy_helper.from_array(onnx.numpy_helper.to_array(W[i]).astype(np.float16), i)); done.add(i)
            else: out.append(cast(i, f"{i}_h{k}", 10)); n.input[j] = f"{i}_h{k}"
        o = n.output[0]; n.output[0] = o + "_h"; out += [n, cast(o + "_h", o, 1)]
    c = [onnx.NodeProto.FromString(n.SerializeToString()) for n in out]; del m.graph.node[:]; m.graph.node.extend(c)


class Judge:
    def __init__(self, folder=None, gpu=None):
        import onnx
        d = folder or f"{TOOLS}/sherpa-onnx-omnilingual-asr-1600-languages-300M-ctc-int8-2025-11-12"; t = {}
        for l in open(f"{d}/tokens.txt", encoding="utf-8"): l = l.rstrip("\n"); i = l.rfind(" "); t[l[:i]] = int(l[i + 1:])
        self.name = {v: k for k, v in t.items()}; S = np.zeros((max(t.values()) + 1, len(HEAR) + 1), np.float32); S[:4, 0] = 1
        for k, g in enumerate(HEAR.values()): S[[t[x] for x in g if x in t], k + 1] = 1
        m = onnx.load(next(f"{d}/{x}" for x in ("model.onnx", "model.int8.onnx") if os.path.exists(f"{d}/{x}"))); h = onnx.helper   # only our letters come out
        if gpu is not None: half(m)
        m.graph.initializer.append(onnx.numpy_helper.from_array(S, "our_letters")); m.graph.node.extend([h.make_node("Softmax", ["logits"], ["shares"], axis=-1), h.make_node("MatMul", ["shares", "our_letters"], ["letters"])])
        m.graph.output.append(h.make_tensor_value_info("letters", onnx.TensorProto.FLOAT, ["N", "T", S.shape[1]])); self.net = session(m.SerializeToString(), gpu); self.room = (48 if gpu is not None else 24) * 16000      # seconds at a time

    def _in(self, a):
        x = np.r_[np.zeros(3200), resample_poly(a.astype(np.float64), 320, 441), np.zeros(4800)]; return ((x - x.mean()) / (x.std() + 1e-7)).astype(np.float32)

    def hear(self, A):
        """For each sound: the log-probability of every letter class at every 20 ms (class 0: nothing said)."""
        f = lambda Z, n: [np.log(p[:(k - 400) // 320 + 1].astype(np.float64) + 1e-12) for p, k in zip(self.net(["letters"], {"x": Z})[0], n)]
        return together(f, [self._in(a) for a in A], 16000, self.room)

    def text(self, a):
        p = self.net(["logits"], {"x": self._in(a)[None]})[0][0].argmax(1); return "".join(self.name[i] for i, b in zip(p, np.r_[-1, p[:-1]]) if i != b and i > 3)

    def doubt(self, a, y):
        """Per letter: 0 is perfect, every wrong or blurred letter raises it."""
        return -_forward(self.hear([a])[0], np.asarray(y)) / len(y)


def unhurried(d, w, ids, slow=1.0):
    """Now and then the voice rushes through a phrase («الناس» in 0.16 s): no word gets less than 0.8 of its usual time."""
    d = d.copy(); sound = ~np.isin(ids, MARKS + QUIET)
    for k in range(w[-1] + 1):
        i = np.where((w == k) & sound)[0]
        if not len(i): continue
        s = slice(np.searchsorted(w, k), i[-1] + 1); usual = len(i) * 0.064 + 0.021; t = d[s].sum() * HOP / SR      # up to its last sound: the pause after it is free
        d[s] = np.maximum(1, np.round(d[s] * slow * (0.9 * usual / t if t < 0.8 * usual else 1)))
    return d


class Line:
    """One clip: `ids`, the voice's symbols of each sentence; `text`, what the recogniser should hear."""
    def __init__(self, voice, judge, ids, text):
        self.v, self.j, self.y, self.sent = voice, judge, np.asarray(target(text)), []
        self.num = [k for k, w in enumerate(plain(text).split()) if number(w)]
        for s in ids: self.sent.append((np.cumsum(np.r_[0, np.array(s[:-1]) == 3]), *voice.text(s), np.array(s)))   # symbol 3, the space, ends a spoken word

    def draw(self, rng, n, slow=1.0):
        """n takes, each cut by spoken word: the rhythm and the draw of every frame."""
        T = [[] for _ in range(n)]
        for w, x, mask, _, _, ids in self.sent:
            for t, d in zip(T, np.maximum(1, np.ceil(self.v.beat(x, mask, rng.standard_normal((n, 2, len(w))).astype(np.float32)))).astype(int)):
                d = unhurried(d, w, ids, slow)
                nz = rng.standard_normal((192, int(d.sum()))).astype(np.float32); e = np.r_[0, np.cumsum(d)]
                for k in range(w[-1] + 1): s = np.where(w == k)[0]; t.append((d[s], nz[:, e[s[0]]:e[s[-1] + 1]]))
        return T

    def hear(self, T):
        """For each take: (doubt of the whole, doubt of each word, sound, [start, end] of each word in seconds, what was heard)"""
        Z = []
        for t in T:
            i = 0
            for w, _, _, m, l, _ in self.sent:
                c = t[i:i + w[-1] + 1]; i += len(c); k = np.repeat(np.arange(len(w)), np.concatenate([x[0] for x in c])); Z.append(m[0][:, k] + np.concatenate([x[1] for x in c], 1) * np.exp(l[0][:, k]) * NOISE)
        S = self.v.sound(Z); n = len(self.sent); A = [np.concatenate(S[i:i + n]) for i in range(0, len(S), n)]; H = []
        for t, a, P in zip(T, A, self.j.hear(A)): e = np.r_[0, np.cumsum([x[0].sum() for x in t])] * HOP / SR; H.append(self.rate(a, list(zip(e[:-1], e[1:])), P))
        return H

    def rate(self, a, spans, P):
        f, sure = _align(P, self.y); k = np.minimum(np.searchsorted([e for _, e in spans], f * .02 + .0125 - .2), len(spans) - 1); D = np.zeros(len(spans))
        for n in range(len(spans)):
            q = -sure[(k == n) & (self.y != CLS[" "])]
            if len(q): D[n] = (q.mean() + q.max()) / 2
        return -_forward(P, self.y) / len(self.y), D, a, spans, P

    def deaf(self, H):
        """The recogniser writes nothing for many numbers («أربعون»): those it hears in no take are left out of its judgement."""
        w = np.cumsum(self.y == CLS[" "]); s = np.stack([_align(h[4], self.y)[1] for h in H])
        gone = [k for k in self.num if -s[:, (w == k) & (self.y != CLS[" "])].mean(1).max() > 0.7]; y = self.y[~np.isin(w, gone)]; y = y[1:] if len(y) and y[0] == CLS[" "] else y
        if not gone or len(y) < 2: return H
        self.y = y; return [self.rate(*h[2:]) for h in H]

    def polish(self, n=8, rounds=3, seed=0, goal=0.03):
        """The clearest draw of every word, together; words still unclear are drawn again, five at a time."""
        rng = np.random.default_rng(seed); C = self.draw(rng, n); H = self.hear(C); H = self.deaf(H) if self.num else H; best = min(H, key=lambda h: h[0])
        for r in range(rounds + 1):
            D = np.stack([h[1] for h in H]); mix = [C[i][k] for k, i in enumerate(D.argmin(0))]; weak = set(np.where(D.min(0) > 0.08)[0]) if r < rounds else set()
            C = [mix] + [[x[k] if k in weak else mix[k] for k in range(len(mix))] for x in (self.draw(rng, 5) if weak else [])]
            H = self.hear(C); b = min(H, key=lambda h: h[0]); best = min(best, b, key=lambda h: h[0])
            if best[0] < goal or not weak: break
        return best


def swallowed(a, spans):
    """How much of the words cannot be heard: 0 when each comes within 9 dB of the voice at its loudest moment."""
    e = np.convolve(a.astype(np.float64) ** 2, np.ones(441) / 441, "same"); top = np.percentile(e, 95)
    return sum(max(0.0, -9 - 10 * np.log10(e[int(x * SR):max(int(y * SR), int(x * SR) + 200)].max(initial=1e-12) / top)) for x, y in spans) / 10


def breathe(a, spans, most=0.42):
    """The voice's own pauses, none longer than `most`; quiet ends trimmed. -> sound, [start, end] of each word"""
    n = int(.01 * SR); e = np.array([np.abs(a[i:i + n]).max() for i in range(0, len(a) - n + 1, n)]); q = e < 0.006; on = np.where(~q)[0]
    if not len(on): return a, spans
    at = begin = max(0, on[0] - int(HEAD * 100)) * n; end = min(len(e), on[-1] + 25) * n; out, cuts, i = [], [(0, begin)], on[0]
    while i < on[-1]:
        if q[i]:
            j = i
            while q[j]: j += 1
            if (j - i) * .01 > most: c = int(((j - i) * .01 - most) * SR); s = (i + j) // 2 * n - c // 2; out.append(a[at:s]); at = s + c; cuts.append((s, c))
            i = j
        else: i += 1
    b = np.concatenate(out + [a[at:end]]); f = int(.03 * SR); b[-f:] *= np.linspace(1, 0, f)
    new = lambda t: max(0.0, t - sum(min(c, max(0, t * SR - s)) for s, c in cuts) / SR)
    return b, [(new(x), min(new(y), len(b) / SR)) for x, y in spans]


# ---- the last touch ----
# the voice against the average man on a good microphone (Byrne 1994, Moore 2008), dB; 70% of the way was chosen
HZ = np.array([100, 125, 160, 200, 250, 315, 400, 500, 630, 800, 1000, 1250, 1600, 2000, 2500, 3150, 4000, 5000, 6300, 8000, 10000.])
FIX = 0.7 * np.array([-4.61, -3.74, -3.69, -3.56, -1.95, -0.3, 0.02, -0.52, -1.09, -1.15, -0.34, 1.11, 2.28, 3.33, 4.31, 4.88, 4.79, 2.69, -2.28, -7.09, -8.0])
_TONE = firwin2(511, np.r_[0, HZ / (SR / 2), 1], 10 ** (np.r_[FIX[0], FIX, FIX[-1]] / 20))


def _shelf(f, gain, q, high):
    A = 10 ** (gain / 40); w = 2 * np.pi * f / SR; al, c = np.sin(w) / (2 * q), np.cos(w)
    if high: b = A * np.array([(A + 1) + (A - 1) * c + 2 * A ** .5 * al, -2 * ((A - 1) + (A + 1) * c), (A + 1) + (A - 1) * c - 2 * A ** .5 * al]); a = np.array([(A + 1) - (A - 1) * c + 2 * A ** .5 * al, 2 * ((A - 1) - (A + 1) * c), (A + 1) - (A - 1) * c - 2 * A ** .5 * al])
    else: b = np.array([(1 + c) / 2, -(1 + c), (1 + c) / 2]); a = np.array([1 + al, -2 * c, 1 - al])
    return b / a[0], a / a[0]
_K = (_shelf(1500, 4.0, 2 ** -.5, True), _shelf(38, 0, .5, False))


def loudness(a):
    """LUFS (ITU-R BS.1770, gated)."""
    x = np.r_[a, np.zeros(SR)]
    for b, c in _K: x = lfilter(b, c, x)
    n = int(.4 * SR); e = np.array([(x[i:i + n] ** 2).mean() for i in range(0, len(x) - n + 1, n // 4)]); db = lambda v: -0.691 + 10 * np.log10(v + 1e-12)
    g = e[db(e) > -70]; g = g[db(g) > db(g.mean()) - 10]; return db(g.mean())


def lift(a, ratio=1.9, knee=-9.0, most=9.0):
    """Quiet speech comes up, the last syllables most of all; loud speech and true silence stay as they are."""
    n = 110; e = np.sqrt(np.convolve(a ** 2, np.ones(441) / 441, "same"))[::n]; d = 20 * np.log10(e / np.sqrt(np.percentile(e ** 2, 95)) + 1e-7)
    g = np.clip((knee - d) * (1 - 1 / ratio), 0, most) * np.clip((d + 50) / 10, 0, 1); up, dn = np.exp(-1 / (200 * .035)), np.exp(-1 / (200 * .012)); s = np.empty_like(g); x = g[0]
    for i, v in enumerate(g): c = up if v > x else dn; x = c * x + (1 - c) * v; s[i] = x
    return a * 10 ** (np.interp(np.arange(len(a)), np.arange(len(s)) * n, s) / 20)


def touch(a, lufs=-25.0, top=-10.5):
    b = lift(fftconvolve(a, _TONE, "same")); n = int(.004 * SR) | 1; m = 10 ** (top / 20)
    for _ in range(2):
        b = b * 10 ** ((lufs - loudness(b)) / 20); b = b * uniform_filter1d(np.minimum(1, m / np.maximum(maximum_filter1d(np.abs(b), 2 * n + 1), 1e-9)), n)
    return b


def save(a, path, tail=TAIL):
    """Opus 16 kbps mono, as all clips, with `tail` seconds of rest at the end."""
    on = np.where(np.abs(a) > 0.004)[0][-1]; a = np.r_[a, np.zeros(max(0, on + int(tail * SR) - len(a)))][:on + int(tail * SR)]
    subprocess.run(["ffmpeg", "-y", "-v", "error", "-f", "f32le", "-ar", str(SR), "-ac", "1", "-i", "-", "-c:a", "libopus", "-b:a", "16k", "-ac", "1", path], input=a.astype(np.float32).tobytes(), check=True)
    return len(a) / SR


def load(path):
    return np.frombuffer(subprocess.run(["ffmpeg", "-v", "error", "-i", path, "-ar", str(SR), "-ac", "1", "-f", "f32le", "-"], capture_output=True, check=True).stdout, np.float32).copy()


def seed(name, n=0): return zlib.crc32(name.encode()) + n


_made = {}
def voice(share=0.0):
    if share not in _made: _made[share] = Voice(share=share)
    return _made[share]


def read(text, path):
    """Voices `text` into `path`. -> d: doubt per letter (0.02 is very clear, over 0.08 worth a look); at: ms at which each word begins"""
    from arabic_g2p import phonemize
    from espeak_ph import phonemize as espeak
    import kareem
    if re.search("[0-9A-Za-z٠-٩]", text): raise ValueError(f"the voice skips digits and Latin letters; write them as [40|أَرْبَعُونَ]: {text}")
    if "judge" not in _made: _made["judge"] = Judge()
    ids = [kareem.ids(p) for p in phonemize(text, espeak=espeak)]; best = None
    for r, share in enumerate((0, 0, .5, .75)):
        if best and best[0] < (0.045 if r < 2 else 0.12): break
        h = Line(voice(share), _made["judge"], ids, text).polish(6, 3, seed(text, r))
        if best is None or h[0] < best[0] - (.02 if share else 0): best = h
    a, spans = breathe(best[2], best[3]); save(touch(a), path); return dict(d=float(best[0]), at=[round(x * 1000) for x, _ in spans])


if __name__ == "__main__":
    print(read(sys.argv[1], sys.argv[2]))
