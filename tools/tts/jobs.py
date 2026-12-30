"""The work list of read_all.py: for every clip of the app (or only those named) its text and the voice's symbols.

    python3 tools/tts/jobs.py jobs.json [card | card/key ...]
Clips read by Abdullah (abdullah.txt: ElevenLabs, chosen by the owner) are left out unless named."""
import json, os, sys
HERE = os.path.dirname(os.path.abspath(__file__)); sys.path.insert(0, HERE); ROOT = os.path.join(HERE, "../..")
from build_content import spoken                        # noqa: E402
from speech_check import raw_text                       # noqa: E402
from arabic_g2p import phonemize                        # noqa: E402
from espeak_ph import phonemize as espeak               # noqa: E402
import kareem, reader                                   # noqa: E402

LEAD = {"_lead/nabi": "قَالَ النَّبِيُّ ﷺ:", "_lead/hadith": "وَفِي الْحَدِيثِ:"}          # said before a hadith (Content.kt)


def texts():
    speech = json.load(open(f"{HERE}/speech.json", encoding="utf-8")); cards = json.load(open(f"{ROOT}/app/src/main/assets/content/cards.json", encoding="utf-8"))["cards"]
    new = {c: ["title"] + [f"{k}-{i}" for k, n in (("face", "face"), ("deep", "deeper"), ("had", "hadith")) for i in range(len(s[n]))]
           for c, s in speech.items() if c not in {x["id"] for x in cards}}          # cards that have no sound yet
    return {**{f"{c}/{k}": spoken(raw_text(speech[c], k)) for c, ks in new.items() for k in ks}, **LEAD, **{f"{c['id']}/{a['key']}": spoken(raw_text(speech[c["id"]], a["key"])) for c in cards for a in c["audio"]}}


if __name__ == "__main__":
    named, skip = set(sys.argv[2:]), set(open(f"{HERE}/abdullah.txt").read().split()); J = []
    for k, t in texts().items():
        if (named and not {k, k.split("/")[0]} & named) or (not named and k in skip): continue
        ph = phonemize(t, espeak=espeak); n = sum(len(p.split(" ")) for p in ph)
        assert n == len(reader.plain(t).split()), (k, "a word is not said (digits?)", t)
        J.append({"id": k, "text": t, "ids": [kareem.ids(p) for p in ph]})
    json.dump(J, open(sys.argv[1], "w", encoding="utf-8"), ensure_ascii=False, separators=(",", ":")); print(len(J), "clips")
