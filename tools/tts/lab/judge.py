"""Hears a clip letter by letter: how sure a large Arabic-capable recogniser is of each letter we meant (not only which words it guesses)."""
import os, re, numpy as np, onnxruntime as ort
from scipy.signal import resample_poly
D = "/home/claude/voice/asr/sherpa-onnx-omnilingual-asr-1600-languages-300M-ctc-int8-2025-11-12/"
_o = ort.SessionOptions(); _o.intra_op_num_threads = int(os.environ.get("TH", "2")); _o.log_severity_level = 3
_s = ort.InferenceSession(D + "model.int8.onnx", _o, providers=["CPUExecutionProvider"])
_t = {}
for l in open(D + "tokens.txt", encoding="utf-8"):
    l = l.rstrip("\n"); i = l.rfind(" "); _t[l[:i]] = int(l[i + 1:])
# each letter with the other ways it may be written for the same sound
HEAR = {"ا": "اأإآٱى", "أ": "أاإآؤئء", "إ": "إاأئ", "آ": "آاأ", "ٱ": "ٱا", "ى": "ىايأ", "ي": "يىئ", "ئ": "ئيءأؤإ", "ؤ": "ؤوأءئ", "و": "وؤ", "ء": "ءأئؤا", "ة": "ةه", "ه": "هة", " ": " "}
for c in "بتثجحخدذرزسشصضطظعغفقكلمن": HEAR[c] = c
CLS = {c: k + 1 for k, c in enumerate(HEAR)}
IDX = [[_t[x] for x in g if x in _t] for g in HEAR.values()]
FOLD = {c: ("ا" if c in "اأإآٱىؤئء" else "ه" if c in "هة" else c) for c in HEAR}
MARK = re.compile("[\u0610-\u061a\u064b-\u065f\u0670\u0640\u06d6-\u06ed]")
def target(text):
    t = text.replace("ﷺ", " صلى الله عليه وسلم ").replace("ﷻ", " جل جلاله "); t = MARK.sub("", t); t = re.sub(r"[^\u0621-\u064a\u0671 ]", " ", t); t = re.sub(" +", " ", t).strip()
    return [CLS[c] for c in t if c in CLS], t
def hear(a, rate=22050):
    """Log-probability of every class at every frame (20 ms); class 0 is the blank."""
    x = resample_poly(a.astype(np.float64), 320, 441) if rate == 22050 else a.astype(np.float64) if rate == 16000 else resample_poly(a.astype(np.float64), 16000, rate)
    x = np.concatenate([np.zeros(3200), x, np.zeros(4800)]); x = (x - x.mean()) / (x.std() + 1e-7)
    L = _s.run(None, {"x": x[None].astype(np.float32)})[0][0].astype(np.float64)
    L -= np.logaddexp.reduce(L, 1, keepdims=True)
    P = np.empty((len(L), len(IDX) + 1)); blank = [0, 1, 2, 3]
    P[:, 0] = np.logaddexp.reduce(L[:, blank], 1)
    for k, ix in enumerate(IDX): P[:, k + 1] = np.logaddexp.reduce(L[:, ix], 1)
    return P, L
_inv = None
def greedy(L):
    global _inv
    if _inv is None: _inv = {v: k for k, v in _t.items()}
    p = L.argmax(1); out = []; last = -1
    for i in p:
        if i != last and i > 3: out.append(_inv[i])
        last = i
    return "".join(out)
def forward(P, y):
    """CTC: log-probability that exactly these letters were said."""
    S = len(y); n = 2 * S + 1; lab = np.zeros(n, int); lab[1::2] = y; a = np.full(n, -np.inf); a[0] = P[0, 0]; a[1] = P[0, y[0]]
    skip = np.zeros(n, bool); skip[3::2] = np.array(y[1:]) != np.array(y[:-1])
    for t in range(1, len(P)):
        b = np.logaddexp(a, np.r_[-np.inf, a[:-1]]); c = np.r_[-np.inf, -np.inf, a[:-2]]; b = np.where(skip, np.logaddexp(b, c), b); a = b + P[t, lab]
    return np.logaddexp(a[-1], a[-2])
def align(P, y):
    """Best path: the frames and the mean log-probability of each letter."""
    S = len(y); n = 2 * S + 1; lab = np.zeros(n, int); lab[1::2] = y; T = len(P); a = np.full(n, -np.inf); a[0] = P[0, 0]; a[1] = P[0, y[0]]; B = np.zeros((T, n), np.int8)
    skip = np.zeros(n, bool); skip[3::2] = np.array(y[1:]) != np.array(y[:-1])
    for t in range(1, T):
        c = np.stack([a, np.r_[-np.inf, a[:-1]], np.where(skip, np.r_[-np.inf, -np.inf, a[:-2]], -np.inf)]); k = c.argmax(0); B[t] = k; a = c[k, np.arange(n)] + P[t, lab]
    s = n - 1 if a[-1] > a[-2] else n - 2; path = np.empty(T, int)
    for t in range(T - 1, -1, -1): path[t] = s; s -= int(B[t, s])
    r = []
    for i in range(S):
        f = np.where(path == 2 * i + 1)[0]; r.append((f[0], f[-1], P[f, y[i]].max()) if len(f) else (0, 0, -20.0))
    return r
def score(a, text, rate=22050):
    """Doubt per letter: 0 is perfect; every wrong or blurred letter raises it."""
    y, _ = target(text); P, L = hear(a, rate); return -forward(P, y) / len(y), greedy(L)
