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
HEAD, TAIL = 0.06, 0.39                    # silence around a clip: 0.45 s between two sentences of a card
TOOLS = os.environ.get("TTS_TOOLS", "/home/claude/tts-tools")


def session(model, gpu=None):
    o = ort.SessionOptions(); o.intra_op_num_threads = int(os.environ.get("TTS_THREADS", "2")); o.inter_op_num_threads = 1; o.log_severity_level = 3
    p = ["CPUExecutionProvider"]
    if gpu is not None: p.insert(0, ("CUDAExecutionProvider", {"device_id": gpu, "cudnn_conv_algo_search": "HEURISTIC", "arena_extend_strategy": "kSameAsRequested"}))
    s = ort.InferenceSession(model, o, providers=p)
    if gpu is not None and s.get_providers()[0] != "CUDAExecutionProvider": raise SystemExit("no GPU for onnxruntime")
    return s


class Voice:
    """Kareem in three parts: text and rhythm, melody, sound."""
    def __init__(self, model=None, gpu=None):
        import onnx
        m = onnx.load(model or f"{TOOLS}/vits-piper-ar_JO-kareem-medium/ar_JO-kareem-medium.onnx"); T = onnx.TensorProto
        for n in list(m.graph.node):                                       # the chance in the rhythm comes from outside
            if n.op_type == "RandomNormalLike" and n.name.startswith("/dp"): m.graph.node.remove(n); m.graph.input.append(onnx.helper.make_tensor_value_info(n.output[0], T.FLOAT, [1, 2, None]))
        del m.graph.value_info[:]
        for name, shape in (("/enc_p/Split_output_0", [1, 192, None]), ("/enc_p/Split_output_1", [1, 192, None]), ("/Exp_output_0", [1, 1, None]), ("/Add_output_0", [1, 192, None]), ("/Cast_2_output_0", [1, 1, None]), ("/Mul_7_output_0", [1, 192, None])):
            m.graph.value_info.append(onnx.helper.make_tensor_value_info(name, T.FLOAT, shape))
        part = lambda i, o, g: session(onnx.utils.Extractor(m).extract_model(i, o).SerializeToString(), g)
        self.text = part(["input", "input_lengths", "scales", "/dp/RandomNormalLike_output_0"], ["/enc_p/Split_output_0", "/enc_p/Split_output_1", "/Exp_output_0"], None)
        self.flow = part(["/Add_output_0", "/Cast_2_output_0"], ["/Mul_7_output_0"], gpu); self.dec = part(["/Mul_7_output_0"], ["output"], gpu)

    def read(self, ids, rng):
        m, l, w = self.text.run(None, {"input": np.array([ids], np.int64), "input_lengths": np.array([len(ids)], np.int64), "scales": np.array([NOISE, 1.0, NOISE_W], np.float32),
                                       "/dp/RandomNormalLike_output_0": rng.standard_normal((1, 2, len(ids))).astype(np.float32)})
        return m, l, np.maximum(1, np.ceil(w[0, 0])).astype(int)

    def sound(self, m, l, d, nz):
        """d: frames of each symbol; nz: the draw of each frame."""
        k = np.repeat(np.arange(len(d)), d); z = (m[:, :, k] + nz * np.exp(l[:, :, k]) * NOISE).astype(np.float32)
        z = self.flow.run(None, {"/Add_output_0": z, "/Cast_2_output_0": np.ones((1, 1, len(k)), np.float32)})[0]
        return self.dec.run(None, {"/Mul_7_output_0": z})[0].reshape(-1)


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
    for p in ("", "و", "ف", "ب", "ل", "ك", "ال", "وال", "فال", "بال", "كال", "لل"):
        if w.startswith(p) and w[len(p):] in _NUM: return _NUM[w[len(p):]]


def digits(words):
    """Number words -> digits («ستمائة وتسع وعشرين» -> 629), so that two ways of writing a number are equal."""
    out, run = [], []
    def flush():
        total = cur = 0
        for n in run:
            if n >= 1000 and n not in (2000,): total += (cur or 1) * n; cur = 0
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


class Judge:
    def __init__(self, folder=None, gpu=None):
        d = folder or f"{TOOLS}/sherpa-onnx-omnilingual-asr-1600-languages-300M-ctc-int8-2025-11-12"
        f = next(x for x in ("model.onnx", "model.int8.onnx") if os.path.exists(f"{d}/{x}")); self.net = session(f"{d}/{f}", gpu); t = {}
        for l in open(f"{d}/tokens.txt", encoding="utf-8"): l = l.rstrip("\n"); i = l.rfind(" "); t[l[:i]] = int(l[i + 1:])
        self.ix = [[t[x] for x in g if x in t] for g in HEAR.values()]; self.name = {v: k for k, v in t.items()}

    def hear(self, a, text=False):
        """Log-probability of every letter class at every 20 ms (class 0: nothing said)."""
        x = np.r_[np.zeros(3200), resample_poly(a.astype(np.float64), 320, 441), np.zeros(4800)]; x = (x - x.mean()) / (x.std() + 1e-7)
        L = self.net.run(None, {"x": x[None].astype(np.float32)})[0][0]
        if text:
            p = L.argmax(1); return "".join(self.name[i] for i, b in zip(p, np.r_[-1, p[:-1]]) if i != b and i > 3)
        L = np.exp(L - L.max(1, keepdims=True)); L /= L.sum(1, keepdims=True)
        return np.log(np.stack([L[:, :4].sum(1)] + [L[:, i].sum(1) for i in self.ix], 1).astype(np.float64) + 1e-12)

    def doubt(self, a, y):
        """Per letter: 0 is perfect, every wrong or blurred letter raises it."""
        return -_forward(self.hear(a), np.asarray(y)) / len(y)


class Line:
    """One clip: `ids`, the voice's symbols of each sentence; `text`, what the recogniser should hear."""
    def __init__(self, voice, judge, ids, text):
        self.v, self.j, self.y, self.sent, self.ml = voice, judge, np.asarray(target(text)), [], {}
        self.num = [k for k, w in enumerate(plain(text).split()) if number(w)]
        for s in ids:
            w = np.cumsum(np.r_[0, np.array(s[:-1]) == 3])                 # symbol 3, the space, ends a spoken word
            self.sent.append((s, w))

    def draw(self, rng):
        """One take, cut by spoken word: the rhythm and the draw of every frame."""
        t = []
        for n, (ids, w) in enumerate(self.sent):
            m, l, d = self.v.read(ids, rng); self.ml[n] = (m, l); nz = rng.standard_normal((1, 192, int(d.sum()))).astype(np.float32); e = np.r_[0, np.cumsum(d)]
            for k in range(w[-1] + 1): s = np.where(w == k)[0]; t.append((d[s], nz[:, :, e[s[0]]:e[s[-1] + 1]]))
        return t

    def hear(self, t):
        """(doubt of the whole, doubt of each word, sound, [start, end] of each word in seconds, what was heard)"""
        out, spans, at, i = [], [], 0.0, 0
        for n, (ids, w) in enumerate(self.sent):
            c = t[i:i + w[-1] + 1]; i += len(c); out.append(self.v.sound(*self.ml[n], np.concatenate([x[0] for x in c]), np.concatenate([x[1] for x in c], 2))); p = at
            for x in c: q = p + x[0].sum() * HOP / SR; spans.append((p, q)); p = q
            at += len(out[-1]) / SR
        a = np.concatenate(out); return self.rate(a, spans, self.j.hear(a))

    def rate(self, a, spans, P):
        f, sure = _align(P, self.y); sec = (len(a) * 320 / 441 + 8000) / 16000 / len(P)
        k = np.minimum(np.searchsorted([e for _, e in spans], (f + .5) * sec - .2), len(spans) - 1); D = np.zeros(len(spans))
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

    def polish(self, takes=8, tries=14, seed=0, goal=0.02):
        rng = np.random.default_rng(seed); T = [self.draw(rng) for _ in range(takes)]; H = [self.hear(t) for t in T]; H = self.deaf(H) if self.num else H; D = np.stack([h[1] for h in H])
        best = [T[int(D[:, k].argmin())][k] for k in range(D.shape[1])]; h = self.hear(best); o = min(range(takes), key=lambda i: H[i][0])
        if H[o][0] < h[0]: best, h = list(T[o]), H[o]
        for _ in range(tries):                                             # what is still unclear is drawn again, the rest stays
            if h[0] < goal or h[1].max() < 0.08: break
            weak = [k for k in np.argsort(-h[1])[:max(1, len(best) // 5)] if h[1][k] > 0.06]
            if not weak: break
            n = self.draw(rng); c = [n[k] if k in weak else best[k] for k in range(len(best))]; g = self.hear(c)
            if g[0] < h[0]: best, h = c, g
        return h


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
def read(text, path, takes=6, tries=10, rounds=2):
    """Voices `text` into `path`. -> doubt per letter (0.02 is very clear, over 0.08 worth a look)"""
    from arabic_g2p import phonemize
    from espeak_ph import phonemize as espeak
    import kareem
    if re.search("[0-9A-Za-z٠-٩]", text): raise ValueError(f"the voice skips digits and Latin letters; write them as [40|أَرْبَعُونَ]: {text}")
    if not _made: _made.update(v=Voice(), j=Judge())
    L = Line(_made["v"], _made["j"], [kareem.ids(p) for p in phonemize(text, espeak=espeak)], text); best = None
    for r in range(rounds):
        h = L.polish(takes, tries, seed(text, r))
        if best is None or h[0] < best[0]: best = h
        if best[0] < 0.045: break
    save(touch(breathe(best[2], best[3])[0]), path); return best[0]


if __name__ == "__main__":
    print(f"doubt {read(sys.argv[1], sys.argv[2]):.3f}")
