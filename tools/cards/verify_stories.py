"""Checks batches 114-117 (stories): python3 tools/cards/verify_stories.py [n ...]
Phrases against the hadith collections themselves (HADITH_JSON: ara-bukhari.json, ara-muslim.json, ara-tirmidhi.json of
fawazahmed0/hadith-api) and against BOOKS_TXT/shamela/{ibnkathir,siyar12}.txt; verses, tashkeel, sentences, related ids; and
that the voice never reads a verse."""
import importlib, json, os, re, sys
HERE = os.path.dirname(os.path.abspath(__file__)); sys.path.insert(0, HERE)
import verify_common as v3
HJ = os.environ.get("HADITH_JSON", "/home/claude/src"); BT = os.environ.get("BOOKS_TXT", "/home/claude/srcs/sources")
H = {}
for k, n in (("b", "bukhari"), ("m", "muslim"), ("t", "tirmidhi")):
    H[k] = {str(h.get("arabicnumber") if k == "m" else h["hadithnumber"]): v3.norm(h.get("text", ""))
            for h in json.load(open(f"{HJ}/ara-{n}.json", encoding="utf-8"))["hadiths"]}
books = {}
for k, f in (("ik", "ibnkathir"), ("si", "siyar12")):
    p = f"{BT}/shamela/{f}.txt"
    if os.path.exists(p): books[k] = v3.norm(open(p, encoding="utf-8").read())
batches = [int(x) for x in sys.argv[1:]] or [n for n in (114, 115, 116, 117) if os.path.exists(f"{HERE}/cards_batch{n}.py")]
NEW = [c for n in batches for c in getattr(importlib.import_module(f"cards_batch{n}"), f"NEW{n}")]
old = {c["id"] for c in json.load(open(f"{HERE}/../../app/src/main/assets/content/cards.json", encoding="utf-8"))["cards"]}
ids = [c["id"] for c in NEW]; problems, n = [], 0
if len(set(ids)) < len(ids): problems.append("duplicate ids")
for c in NEW:
    cid = c["id"]
    def bad(m): problems.append(f"{cid}: {m}")
    for ref, phrase in c["check"]:
        n += 1
        if ":" in ref:
            k, num = ref.split(":"); t = H[k].get(num)
        else:
            t = books.get(ref)
            if t is None: bad(f"waiting for {ref}"); continue
        if t is None or v3.norm(phrase) not in t:
            bad(f"not in {ref}: «{phrase}»" + (f" (found in {[a for a, x in H[ref[0]].items() if v3.norm(phrase) in x][:4]})" if ":" in ref else ""))
    for q in c["quran"]:
        ref = q if isinstance(q, str) else q[0]
        try: v3.verse_text(ref)
        except Exception: bad(f"bad verse {ref}")
    for i, s in enumerate(c["face"]):
        p = v3.H.sub("", s).strip()
        if len(v3.SPLIT.split(p)) != 1 or not p.endswith((".", "؟")): bad(f"face {i}: one sentence ending with . or ؟")
    segs = [("title", c["title"])] + [(f"face{i}", s) for i, s in enumerate(c["face"])] + [(f"deep{i}", s) for i, s in enumerate(c["deeper"])] + [(f"had{i}", t) for i, (t, _) in enumerate(c["hadith"])]
    for tag, s in segs:
        if v3.H.sub("", s).startswith("ر"): bad(f"{tag} starts with ر")
        b = [w for w in re.findall(r"[ء-يً-ْٰ]+", s) if len(v3.H.sub("", w)) > 2 and not v3.H.search(w)]
        if b: bad(f"{tag} without tashkeel: {b[:6]}")
        # every letter that can carry a mark has one (alif, lam of the article before a sun letter, and long vowels apart)
        w = v3.words(v3.spoken_text(s))
        hits = {" ".join(w[i:i + 5]) for i in range(len(w) - 4)} & v3.QW
        if hits and not tag.startswith("had"): bad(f"{tag} reads Quran words: {sorted(hits)}")
        if re.search(r"[0-9٠-٩]", s): bad(f"{tag} has digits")
    for r in c["related"]:
        if r not in old and r not in ids: bad(f"related {r}?")
    for cap, seg in (("face", " ".join(c["face"])),):
        L = len(v3.H.sub("", seg))
        if L > 430: bad(f"face is long ({L})")
    if not (len(c["quizx"]) == 4 and len(c["quizx"][2]) == 2): bad("quiz")
print(len(NEW), "cards,", n, "phrases checked,", sum(len(c["quran"]) for c in NEW), "verses;", len(problems), "problems"); print("\n".join(problems))
