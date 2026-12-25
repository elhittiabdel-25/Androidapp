"""Writes tools/cards/tracks.json: how each scene follows the voice. finish_pack.py puts it into cards.json.

    python3 tools/cards/pauses.py                 (after new clips: their lengths and pauses)
    tools/scenes/local/build.sh                   (after new scenes)
    python3 tools/cards/tracks.py && python3 tools/cards/finish_pack.py

For every beat: `frac` and `to`, the part of the clip it is told over (from its cue to the next beat's, or the clip's
end), and `track`, the points [share of that part, progress of the beat] that make each word in the picture come up as
the voice says it. When a word is spoken is known exactly for the clips Kareem read since 2026-12-25 (times.json, from the
voice itself: tools/tts/take_in.py); for the others (Abdullah's) it is worked out from the clip's text and its pauses: commas
and stops are matched to the silences, and the letters between them share the time. When a word comes up in the drawing is
measured by the local renderer (Audit.kt)."""
import glob, json, os, re, shutil, subprocess, sys
HERE = os.path.dirname(os.path.abspath(__file__)); ROOT = os.path.join(HERE, "../.."); O = os.environ.get("SCENE_OUT", "/tmp/scenes")
sys.path.insert(0, HERE); sys.path.insert(0, os.path.join(HERE, "../tts"))
from build_content import spoken                                    # noqa: E402
from finish_pack import speech_raw                                  # noqa: E402
from reader import plain                                            # noqa: E402
ART = f"{ROOT}/app/src/main/java/app/usulcards/ui/Art.kt"
MARK = re.compile("[\u0610-\u061a\u064b-\u065f\u0670\u0640]")
STOP = "،.:؛؟!…"
bare = lambda s: re.sub("[أإآٱ]", "ا", MARK.sub("", s)).replace("ى", "ي").replace("ة", "ه")


def word_times(text, ms, pauses):
    """[(bare word, start ms)] of a clip."""
    begin = pauses[0][1] if pauses and pauses[0][0] < 60 else 0
    end = pauses[-1][0] if pauses and pauses[-1][1] > ms - 60 else ms
    gaps = [p for p in pauses if p[0] > begin + 80 and p[1] < end - 20]
    words, u, stops = [], 0.0, []                     # u: how long the voice takes over what came before
    for w in text.split():
        b = bare(w)
        letters = re.sub(r"[^\w]", "", b)
        if letters:
            words.append((letters, u))
            # ms, fitted on 4690 clips of the app's voices (phrases between two pauses)
            u += 80
            for k, ch in enumerate(w):
                nx = w[k + 1] if k + 1 < len(w) else ""
                if ch in "\u064e\u064f\u0650": u += 92
                elif ch in "\u064b\u064c\u064d": u += 159
                elif ch == "\u0651": u += 33
                elif ch == "\u0652": u += 39
                elif k and ch in "اىآ" or ch in "وي" and nx not in list("\u064b\u064c\u064d\u064e\u064f\u0650\u0651\u0652"): u += 56
                elif ch.isalpha(): u += 17
        if w[-1] in STOP or any(c in STOP for c in w[-2:]): stops.append(u)
    stops = [s for s in stops if s < u - 20]
    if not words: return []
    talk = (end - begin) - sum(b - a for a, b in gaps)
    # each stop takes one silence, in order: the cheapest pairing by distance, long silences and stops wanting a partner
    def said(t):                                      # ms of speech before the moment t
        return (t - begin) - sum(min(b, t) - a for a, b in gaps if a < t)
    G = [(said(a), b - a) for a, b in gaps]; S = [s / u * talk for s in stops]
    INF = 1e9; n, m = len(S), len(G)
    D = [[INF] * (m + 1) for _ in range(n + 1)]; B = {}
    D[0][0] = 0
    for i in range(n + 1):
        for j in range(m + 1):
            for c, ni, nj in ((260, i + 1, j), (max(0, G[j][1] - 170) * 0.6 if j < m else INF, i, j + 1), (abs(S[i] - G[j][0]) - min(G[j][1], 500) * 0.4 if i < n and j < m else INF, i + 1, j + 1)):
                if ni <= n and nj <= m and D[i][j] + c < D[ni][nj]: D[ni][nj] = D[i][j] + c; B[ni, nj] = (i, j)
    pts, i, j = [(u, end, end)], n, m
    while (i, j) != (0, 0):
        pi, pj = B[i, j]
        if pi < i and pj < j: pts.append((stops[pi], gaps[pj][0], gaps[pj][1]))
        i, j = pi, pj
    pts.append((0, begin, begin)); pts.reverse()
    out = []
    for w, x in words:
        for (u0, _, t0), (u1, t1, _) in zip(pts, pts[1:]):
            if u0 <= x < u1 or u1 == u:
                out.append((w, t0 + (t1 - t0) * (x - u0) / max(u1 - u0, 0.01))); break
    return out


def said(text, at):
    """[(bare word, start ms)] of a clip whose voice told when it began each spoken word («ﷺ» is four of them)."""
    out, k = [], 0
    for w in text.split():
        n = len(plain(w).split())
        if n: out.append((re.sub(r"[^\w]", "", bare(w)), at[k])); k += n
    assert k == len(at), text
    return out


def stem(w):
    for p in ("وال", "بال", "فال", "كال", "لل", "ال", "و", "ف", "ب", "ل"):
        if w.startswith(p) and len(w) - len(p) >= 3: return w[len(p):]
    return w


def find(words, phrase, after=0):
    """The place in [words] where [phrase] is said, from word [after] on: its words in a row, else its first long one."""
    q = [stem(x) for x in re.sub(r"[^\w ]", " ", bare(phrase)).split() if x not in ("ﷺ",)]
    q = [x for x in q if x]
    if not q: return None
    st = [stem(w) for w, _ in words]
    same = lambda a, b: a == b or (min(len(a), len(b)) >= 4 and (a.startswith(b) or b.startswith(a)))
    for k in range(min(3, len(q)), 0, -1):
        if k == 1 and len(q[0]) < 3: break
        for i in range(after, len(st) - k + 1):
            if all(same(st[i + d], q[d]) for d in range(k)): return i
    # «التصريح» for «يصرح»: the same three root letters or more
    root = lambda w: re.sub("[اويتمنسءئؤه]", "", w)
    r = root(q[0])
    if len(r) >= 3:
        for i in range(after, len(st)):
            if root(st[i]) == r: return i
    return None


def beat_ms():
    s, t = open(ART, encoding="utf-8").read(), {}
    for fn in ("beatMillis", "beatMillisB", "beatMillisC"):
        i = s.index(f"internal fun {fn}(")
        for m in re.finditer(r'((?:"[^"]+",?\s*)+)->\s*(\d+)', s[i:s.index("\n}\n", i)]):
            for k in re.findall(r'"([^"]+)"', m.group(1)): t.setdefault(k, int(m.group(2)))
    return t


def main():
    # the cues as finish_pack finds them by letters, before any track moved them
    shutil.copy(f"{ROOT}/app/src/main/assets/content/cards.json", f"{O}/pack.json")
    subprocess.run([sys.executable, f"{HERE}/finish_pack.py", f"{O}/pack.json"], env={**os.environ, "NO_TRACKS": "1"}, stdout=subprocess.DEVNULL, check=True)
    pack = json.load(open(f"{O}/pack.json", encoding="utf-8")); cards = [c for c in pack["cards"] if (c.get("scene") or {}).get("type") == "art"]
    speech = json.load(open(f"{HERE}/../tts/speech.json", encoding="utf-8")); pauses = json.load(open(f"{HERE}/pauses.json")); times = json.load(open(f"{HERE}/times.json"))
    rows = []
    for c in cards:
        s = c["scene"]
        rows.append("\t".join([c["id"], s["layout"], "|".join(x["title"] for x in s.get("sides", []))] + ["¦".join([x.get("kind", ""), x.get("sub", ""), str(x.get("side", -1)), str(x.get("value", 0))]) for x in s["items"]]))
    open(f"{O}/audit.tsv", "w", encoding="utf-8").write("\n".join(rows))
    std = sorted(glob.glob("/opt/gradle*/lib/kotlin-stdlib-2*.jar"))[0]
    seen = subprocess.run(["java", "-Djava.awt.headless=true", "-cp", f"{O}/all:{std}", "app.usulcards.ui.Audit", f"{O}/audit.tsv", f"{ROOT}/app/src/main/res/font"], capture_output=True, text=True, check=True).stdout
    came = {ln.split("\t")[0]: [[float(x) for x in b.split("|")[1].split(",") if x] for b in ln.split("\t")[1:]] for ln in seen.strip().split("\n")}
    natural = beat_ms(); out = {}
    st = dict(beats=0, cut=0, cut15=0, was=[], now=[], never=[], order=[], nocue=0, moved=[])
    for c in cards:
        cid, items, res = c["id"], c["scene"]["items"], []
        W = {}
        for it in items:
            at = it["at"]
            if at not in W:
                key = f"{cid}/{at}"
                text = spoken(speech_raw(speech[cid], at))
                W[at] = (said(text, times[key]) if key in times else word_times(text, pauses[key][1], pauses[key][2]), pauses[key][1])
        starts, last = [], {}
        for it in items:
            words, ms = W[it["at"]]
            # the same word as the cue finish_pack found (its place by letters, LEAD early), at its real moment
            total = sum(len(w) for w, _ in words); x, k = 0, 0
            want = it["frac"] + (0.03 if it["frac"] > 0 else 0)
            best = min(range(len(words)), key=lambda i: abs(sum(len(w) for w, _ in words[:i]) / total - want)) if want > 0 else 0
            near = find(words, it["label"], max(0, best - 2))
            i = near if near is not None and abs(near - best) <= 2 else best
            i = max(i, last.get(it["at"], 0)); last[it["at"]] = i
            t = max(0, words[i][1] - 130) if i else 0
            st["moved"].append(abs(t - it["frac"] * ms)); starts.append((t, i))
        for k, it in enumerate(items):
            words, ms = W[it["at"]]
            t0, i0 = starts[k]
            t1 = starts[k + 1][0] if k + 1 < len(items) and items[k + 1]["at"] == it["at"] else ms
            t1 = max(t1, t0 + 300)
            L, N = t1 - t0, natural.get(it.get("kind", ""), 1000)
            st["beats"] += 1; st["cut"] += N > L * 1.02; st["cut15"] += N > L / 1.5 * 1.02
            want = []
            for part, p in zip([x for x in it.get("sub", "").split("|") if x], came[cid][k]):
                if p < 0: st["never"].append(f"{cid} {k + 1} {part}"); continue
                j = find(words, part, i0)
                if j is None: st["nocue"] += 1; continue
                tau = words[j][1] - 90 - t0
                if tau >= L: continue
                want.append((max(tau, 0), p)); st["was"].append(p * N - tau)
            want.sort()
            # keep the longest run in which the voice and the picture go the same way
            best = []
            for t, p in want:
                run = max((r for r in best if r[-1][1] < p - 0.015 and r[-1][0] < t), key=len, default=[])
                best.append(run + [(t, p)])
            keep = max(best, key=len, default=[])
            if len(keep) < len({p for _, p in want}): st["order"].append(f"{cid} {k + 1}")
            pts = [(0.0, 0.0)]
            quick = min(450, 0.1 * N, 0.25 * L)
            if not keep or keep[0][1] > 0.14: pts.append((quick, 0.1))
            # a beat that draws nothing before its first word waits for it, the picture before it still up
            elif k and keep[0][0] > 900: pts.append((keep[0][0] - 500, 0.0))
            for t, p in keep:
                a, b = pts[-1]
                t = max(t, a + (p - b) * N / 2.6)               # never more than 2.6 times the drawing's own pace
                if t < L - 60: pts.append((t, p))
            a, b = pts[-1]
            pts.append((min(L - 40, a + (1 - b) * N * 1.3), 1.0) if L - 40 > a + 20 else (max(L, a + 20), 1.0))
            f = lambda t: next((p0 + (p1 - p0) * (t - q0) / max(q1 - q0, 1) for (q0, p0), (q1, p1) in zip(pts, pts[1:]) if t <= q1), 1.0)
            for t, p in want:
                now = next((q0 + (q1 - q0) * (p - p0) / max(p1 - p0, 1e-6) for (q0, p0), (q1, p1) in zip(pts, pts[1:]) if p <= p1 + 1e-9), L)
                st["now"].append(now - t)
            res.append([round(t0 / ms, 4), round(min(1.0, t1 / ms), 4), round(L), [[round(min(1.0, t / L), 3), round(p, 3)] for t, p in pts[1:]]])
        out[cid] = res
    open(f"{HERE}/tracks.json", "w").write("{\n" + ",\n".join(f'"{k}": {json.dumps(v, separators=(",", ":"))}' for k, v in out.items()) + "\n}\n")
    def tell(v):
        a = sorted(abs(x) for x in v); return f"median {a[len(a) // 2]:.0f} ms, 9 in 10 within {a[int(len(a) * .9)]:.0f} ms, over 1 s off: {sum(x > 1000 for x in a)} of {len(a)}"
    print("beats", st["beats"], "| longer than their sentence: at x1", st["cut"], ", at x1.5", st["cut15"])
    print("words, before:", tell(st["was"])); print("words, now:   ", tell(st["now"]))
    print("cues moved:", tell(st["moved"])); print("words not said in the beat", st["nocue"], "| never shown", len(st["never"]), "| in another order than said", len(st["order"]))
    json.dump({k: st[k] for k in ("never", "order")}, open(f"{O}/tracks-report.json", "w"), ensure_ascii=False, indent=0)


if __name__ == "__main__":
    main()
