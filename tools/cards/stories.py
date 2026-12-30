"""Stories in episodes (2026-12-30): how batches 114-117 write a card in one call. A path is one or more stories told in
order; every episode opens with what is at stake, ends its story with the lesson («وَالْعِبْرَةُ») and names what comes next.
Nothing is told that is not in the Quran or an accepted hadith; Ibn Kathir's «قصص الأنبياء» explains, his reports from the
People of the Book are left out. Verses are shown, never read by the voice."""

BOOKS = {
    "qasas": {"title": "قصص الأنبياء", "author": "ابن كثير، تحقيق مصطفى عبد الواحد"},
    "bukhari": {"title": "صحيح البخاري", "author": "محمد بن إسماعيل البخاري"},
    "muslim": {"title": "صحيح مسلم", "author": "مسلم بن الحجاج"},
    "tirmidhi": {"title": "سنن الترمذي", "author": "محمد بن عيسى الترمذي"},
    "siyar": {"title": "سير أعلام النبلاء", "author": "شمس الدين الذهبي، تحقيق شعيب الأرناؤوط"},
}
QASAS = {"pr-adam": "قصة آدم", "pr-ibnay": "قصة ابني آدم", "pr-idris": "ذكر إدريس", "pr-nuh": "قصة نوح", "pr-hud": "قصة هود",
         "pr-salih": "قصة صالح", "pr-lut": "قصة لوط", "pr-shuayb": "قصة مدين قوم شعيب", "pr-ib-": "قصة إبراهيم الخليل", "pr-ys": "قصة يوسف",
         "pr-mu-": "قصة موسى الكليم", "pr-ayyub": "قصة أيوب", "pr-yunus": "قصة يونس", "pr-dw": "قصة داود", "pr-sl": "قصة سليمان",
         "pr-zak": "قصة زكريا ويحيى", "pr-mr": "قصة عيسى بن مريم", "pr-is": "قصة عيسى بن مريم"}
NAMES = {"b": "bukhari", "m": "muslim", "t": "tirmidhi"}
GRADE = {"b": "صحيح البخاري", "m": "صحيح مسلم", "bm": "متفق عليه", "t": "سنن الترمذي، وقال: حسن صحيح"}


def path(out, prefix, name):
    """Returns the function that adds the next episode of path [name] to [out]."""
    def card(cid, title, face, deeper, quran, quiz, hadith=(), check=(), qasas=None, siyar=None, also=()):
        n = sum(c["path"] == name for c in out)
        refs = {}
        for book, _ in check:
            if ":" in book:
                k, num = book.split(":")
                refs.setdefault(NAMES[k], []).append(num)
        src = ([("qasas", qasas)] if qasas else []) + ([("siyar", siyar)] if siyar else []) + \
              [(b, "حديث " + "، ".join(dict.fromkeys(ns))) for b, ns in refs.items()]
        out.append(dict(id=prefix + cid, type="مفهوم", topic="العقيدة", path=name, order=n, title=title, face=list(face),
                        deeper=list(deeper), quran=list(quran), hadith=[(t, GRADE[g]) for t, g in hadith], sources=src,
                        related=list(also), quiz=(quiz[0], quiz[1]), check=list(check), quizx=quiz))
    return card


def link(out):
    """Each episode points to the one before it and the one after it."""
    for c in out:                        # the chapter of Ibn Kathir's book that explains the story
        for key, chapter in QASAS.items():
            if c["id"].startswith(key):
                c["sources"].insert(0, ("qasas", chapter))
                break
    for a, b in zip(out, out[1:]):
        if a["path"] == b["path"]:
            a["related"].insert(0, b["id"])
            b["related"].append(a["id"])
    return out
