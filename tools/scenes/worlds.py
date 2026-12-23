"""Writes ui/ArtFrames.kt: for every card told in a shared setting (ArtWorlds.kt), which of the nine settings it gets
and how the camera frames each beat. Run after adding such cards: tools/scenes/local/build.sh, then this, then build.sh again.

Setting: cards next to each other in a path never share one, and a scene that draws outdoor things (a house, a palm, a
road...) never gets a room. Framing: the local renderer measures what each beat draws; the camera closes in until it
fills the picture (at most ZMAX), so nothing is told by a small thing in an empty frame."""
import collections, glob, json, os, re, subprocess
HERE = os.path.dirname(os.path.abspath(__file__)); ROOT = os.path.join(HERE, "../.."); UI = f"{ROOT}/app/src/main/java/app/usulcards/ui"
O = os.environ.get("SCENE_OUT", "/tmp/scenes"); ZMAX = 1.6
ROOMS = {3, 4, 8}
OUTDOOR = re.compile(r"palm|tree|house|camel|tent|car131|sun12|moon|crescent|mosque|hill|mount|road|rain|cloud|horse|sheep|kaaba|\"home\"|\"kaaba\"|\"mosque\"|\"tree\"|\"sun\"|\"moon\"|\"camel\"|\"star\"|grave|field|stall|market|ship|boat|wall1|lightShafts|smoke|flame|battle", re.I)
# the same, from the words of the card's beats
OUTWORDS = re.compile("شمس|جنة|سماء|مطر|بحر|جبل|سفر|صحر|طريق|نخل|قبر|غزو|معرك|قمر|سحاب|نهر|هاجر|هجر|سيف|راية|خشفة|حديد")
src = {}
for f in glob.glob(f"{UI}/ArtWave*.kt"):
    s = open(f, encoding="utf-8").read()
    for m in re.finditer(r"fun DrawScope\.(\w+)Scene\(a: ArtCtx\)", s):
        src[m.group(1)] = s[m.start():s.find("\n}\n", m.start())]
cards = json.load(open(f"{ROOT}/app/src/main/assets/content/cards.json", encoding="utf-8"))["cards"]
paths = collections.defaultdict(list)
for c in cards: paths[c["path"]].append(c)
uses = lambda lay: re.search(r"\{ night1\d\d\(a|\{ world\(a", src.get(lay, ""))
order = [c for p in paths.values() for c in sorted(p, key=lambda c: c["order"])]
mine = [c for c in order if uses(c["scene"].get("layout"))]
# the settings: the least used of those allowed, never one of the two cards before it
world, count, last = {}, collections.Counter(), []
for c in order:
    lay = c["scene"].get("layout")
    if not uses(lay): last = last[-1:]; continue
    said = re.sub("[\u064b-\u0652\u0670]", "", " ".join(x.get("label", "") + " " + x.get("sub", "") for x in c["scene"]["items"]))
    out = OUTDOOR.search(src[lay]) or OUTWORDS.search(said)
    ok = [w for w in range(9) if w not in last[-3:] and not (w in ROOMS and out)]
    world[lay] = min(ok, key=lambda w: (count[w], (sum(map(ord, lay)) + w) % 9))
    count[world[lay]] += 1; last = (last + [world[lay]])[-3:]
print(len(mine), "cards; settings", dict(sorted(count.items())))
rows = []
for c in mine:
    s = c["scene"]
    rows.append("\t".join([c["id"], s["layout"], "|".join(x["title"] for x in s.get("sides", []))] + ["¦".join([x.get("kind", ""), x.get("sub", ""), str(x.get("side", -1)), str(x.get("value", 0))]) for x in s["items"]]))
open(f"{O}/frames.tsv", "w", encoding="utf-8").write("\n".join(rows))
std = sorted(glob.glob("/opt/gradle*/lib/kotlin-stdlib-2*.jar"))[-1]
res = subprocess.run(["java", "-Djava.awt.headless=true", "-cp", f"{O}/all:{std}", "app.usulcards.ui.Frames", f"{O}/frames.tsv", f"{ROOT}/app/src/main/res/font"], capture_output=True, text=True, check=True).stdout
lines, zs = [], []
for ln in res.strip().split("\n"):
    cid, lay, *boxes = ln.split("\t")
    shots = []
    for b in boxes:
        x0, y0, x1, y1 = map(float, b.split(","))
        if x1 <= x0 or y1 <= y0: shots.append("50,50,100"); continue
        z = min(ZMAX, 0.88 / (x1 - x0), 0.86 / (y1 - y0))
        if z < 1.05: shots.append("50,50,100"); zs.append(1); continue
        # the fixed point of the zoom that brings the middle of the box to the middle of the picture, kept inside it
        at = []
        for lo, hi in ((x0, x1), (y0, y1)):
            f = (z * (lo + hi) / 2 - 0.5) / (z - 1)
            at.append(min(1.0, max(0.0, f)))
        shots.append(f"{round(at[0] * 100)},{round(at[1] * 100)},{int(z * 100)}"); zs.append(z)
    lines.append(f"{lay} {world[lay]} {' '.join(shots)}")
print("mean zoom %.2f, closer than 1.2: %d of %d beats" % (sum(zs) / len(zs), sum(z > 1.2 for z in zs), len(zs)))
body = "\n".join(lines)
open(f"{UI}/ArtFrames.kt", "w", encoding="utf-8").write(f'''package app.usulcards.ui

/*
 * Written by tools/scenes/worlds.py, not by hand. A line a card: its layout, its setting (ArtWorlds.kt), then for each
 * beat where the camera zooms (percent across, percent down) and how much (percent).
 */
internal const val FRAME_TABLE = """
{body}
"""
''')
