"""Polishes one sentence before it becomes sound. The voice draws lots for every moment (rhythm and colour); any mix of draws is as
natural as another, so each word keeps its luckiest draw and the whole is sounded once, in one breath: no cuts, nothing added."""
import sys, numpy as np
sys.path.insert(0, "/home/claude/voice"); import lab, judge, kareem
from lab import phonemize, espeak
HOP = 256; SR = 22050
class Line:
    def __init__(self, v, text, noise=0.667, noise_w=0.8, length=1.0, shape=None):
        self.v, self.text, self.noise, self.nw, self.length = v, text, noise, noise_w, length
        self.y, _ = judge.target(text); self.sent = []
        for ph in phonemize(text, espeak=espeak):
            ids = kareem.ids(ph); w = np.zeros(len(ids), int); k = 0
            for i, x in enumerate(ids):
                w[i] = k
                if x == 3: k += 1                                       # a space ends a spoken word
            self.sent.append((ids, w))
        self.calls = 0
    def draw(self, rng):
        """One take: the rhythm and the colours of every sentence, cut by spoken word."""
        t = []
        for ids, w in self.sent:
            m, l, dur = self.v.read(ids, self.nw, rng); d = np.maximum(1, np.ceil(dur * self.length)).astype(int); nz = rng.standard_normal((1, 192, int(d.sum()))).astype(np.float32)
            e = np.r_[0, np.cumsum(d)]; self.ml = getattr(self, "ml", {}); self.ml[id(ids)] = (m, l)
            for k in range(w.max() + 1): s = np.where(w == k)[0]; t.append((d[s], nz[:, :, e[s[0]]:e[s[-1] + 1]]))
        return t
    def sound(self, t):
        """All words together -> audio, and where each spoken word stands (seconds)."""
        out = []; spans = []; at = 0; i = 0
        for ids, w in self.sent:
            n = w.max() + 1; m, l = self.ml[id(ids)]; d = np.concatenate([x[0] for x in t[i:i + n]]); nz = np.concatenate([x[1] for x in t[i:i + n]], 2)
            out.append(self.v.sound(m, l, d, self.noise, nz)); p = at
            for x in t[i:i + n]: q = p + x[0].sum() * HOP / SR; spans.append((p, q)); p = q
            at += len(out[-1]) / SR; i += n
        return np.concatenate(out), spans
    def hear(self, t):
        """Doubt of the whole, and of each spoken word (mean over its letters, the worst letter counting double)."""
        self.calls += 1; a, spans = self.sound(t); P, _ = judge.hear(a); whole = -judge.forward(P, self.y) / len(self.y)
        L = [(((f0 + f1) / 2 + 0.5) * len(a) / SR / 1.0, p) for f0, f1, p in judge.align(P, self.y)]; T = len(P); sec = (len(a) * 320 / 441 + 8000) / 16000 / T
        L = [(((f0 + f1) / 2 + 0.5) * sec - 0.2, c, p) for (f0, f1, p), c in zip(judge.align(P, self.y), self.y)]
        D = np.zeros(len(spans)); N = [[] for _ in spans]; ends = np.array([s[1] for s in spans])
        for x, c, p in L:
            if c != judge.CLS[" "]: N[min(int(np.searchsorted(ends, x)), len(spans) - 1)].append(-p)
        for k, q in enumerate(N): D[k] = (np.mean(q) + max(q)) / 2 if q else 0.0
        return whole, D, a
    def polish(self, takes=6, tries=10, seed=0, goal=0.02):
        rng = np.random.default_rng(seed); T = [self.draw(rng) for _ in range(takes)]; H = [self.hear(t) for t in T]; first = H[0]
        D = np.stack([h[1] for h in H]); best = [T[int(D[:, k].argmin())][k] for k in range(D.shape[1])]; hb = self.hear(best)
        o = min(range(takes), key=lambda i: H[i][0])
        if H[o][0] < hb[0]: best, hb = list(T[o]), H[o]
        for _ in range(tries):                                              # what is still unclear is drawn again, the rest stays
            if hb[0] < goal or hb[1].max() < 0.08: break
            weak = set(np.argsort(-hb[1])[:max(1, len(best) // 5)].tolist()) & set(np.where(hb[1] > 0.06)[0].tolist())
            if not weak: break
            n = self.draw(rng); c = [n[k] if k in weak else best[k] for k in range(len(best))]; h = self.hear(c)
            if h[0] < hb[0]: best, hb = c, h
        return best, hb, first, H[o]
