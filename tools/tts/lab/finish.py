"""The last touch, as for an audiobook: takes the phone microphone's colour off the voice, and keeps the ends of sentences from fading away."""
import numpy as np
from scipy.signal import firwin2, fftconvolve, lfilter, butter, sosfilt, sosfiltfilt
SR = 22050
# spectrum of male speech (mean of Byrne 1994 and Moore 2008, dB per Hz)
HZ = np.array([100, 125, 160, 200, 250, 315, 400, 500, 630, 800, 1000, 1250, 1600, 2000, 2500, 3150, 4000, 5000, 6300, 8000, 10000.])
MAN = np.array([36.5, 37.7, 36.6, 36.7, 37.1, 36.8, 37.5, 36.6, 33.7, 28.0, 23.8, 23.6, 21.8, 18.2, 17.1, 14.6, 11.2, 9.3, 7.0, 5.2, 0.8])
def spectrum(L):
    P = 0
    for a in L:
        n = 1024; w = np.hanning(n); f = np.stack([a[i:i + n] * w for i in range(0, len(a) - n, 512)]); e = (f ** 2).sum(1); f = f[e > np.percentile(e, 40)]; s = (np.abs(np.fft.rfft(f, axis=1)) ** 2).mean(0); P = P + s / s.sum()
    fr = np.fft.rfftfreq(1024, 1 / SR); return np.array([10 * np.log10(P[(fr >= h / 1.13) & (fr < h * 1.13)].mean()) for h in HZ])
def curve(L, share=0.7, most=8.0):
    """The correction in dB at HZ: `share` of the way to the average man, never more than `most`."""
    s = spectrum(L); k = (HZ >= 315) & (HZ <= 1600); d = (MAN - MAN[k].mean()) - (s - s[k].mean()); d = np.convolve(np.r_[d[0], d, d[-1]], [.25, .5, .25], "valid"); return np.clip(d * share, -most, most)
def fir(d, n=511): return firwin2(n, np.r_[0, HZ / (SR / 2), 1], 10 ** (np.r_[d[0], d, d[-1]] / 20))
def tone(a, h): return fftconvolve(a, h, "same")
def level(a, ratio=1.9, knee=-9.0, most=9.0):
    """Quiet speech comes up (the last syllables most of all); loud speech and true silence stay as they are."""
    n = 110; e = np.sqrt(np.convolve(a ** 2, np.ones(441) / 441, "same"))[::n]; r = np.sqrt(np.percentile(e ** 2, 95)); d = 20 * np.log10(e / r + 1e-7)
    g = np.clip((knee - d) * (1 - 1 / ratio), 0, most) * np.clip((d + 50) / 10, 0, 1)
    up, dn = np.exp(-1 / (200 * .035)), np.exp(-1 / (200 * .012)); s = np.empty_like(g); x = g[0]
    for i, v in enumerate(g): c = up if v > x else dn; x = c * x + (1 - c) * v; s[i] = x
    b = a * 10 ** (np.interp(np.arange(len(a)), np.arange(len(s)) * n, s) / 20); return b
