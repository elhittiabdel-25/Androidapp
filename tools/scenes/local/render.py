"""Pictures of card scenes in seconds, without Android: python3 render.py [--split N] OUT.jpg id [id ...]
One row a card: its opening, then a frame at the end of each beat (N frames a beat with --split). Run build.sh first.
Colours and text are close to the phone, not identical; the film grain and the caption are left out."""
import glob, json, os, subprocess, sys
from PIL import Image
here = os.path.dirname(os.path.abspath(__file__)); root = os.path.join(here, "../../..")
args = sys.argv[1:]; split = 1
if args[0] == "--split": split = int(args[1]); args = args[2:]
out, ids = args[0], args[1:]
O = os.environ.get("SCENE_OUT", "/tmp/scenes")
cards = {c["id"]: c for c in json.load(open(f"{root}/app/src/main/assets/content/cards.json", encoding="utf-8"))["cards"]}
rows = []
for i in ids:
    s = cards[i]["scene"]
    its = ["¦".join([x.get("kind", ""), x.get("sub", ""), str(x.get("side", -1)), str(x.get("value", 0))]) for x in s["items"]]
    rows.append("\t".join([i, s["layout"], "|".join(x["title"] for x in s.get("sides", []))] + its))
os.makedirs(f"{O}/png", exist_ok=True)
for f in glob.glob(f"{O}/png/*.png"): os.remove(f)
open(f"{O}/specs.tsv", "w", encoding="utf-8").write("\n".join(rows))
std = sorted(glob.glob("/opt/gradle*/lib/kotlin-stdlib-2*.jar"))[-1]
subprocess.run(["java", "-Djava.awt.headless=true", "-cp", f"{O}/new:{O}/all:{std}", "app.usulcards.ui.RenderKt", f"{O}/specs.tsv", f"{root}/app/src/main/res/font", f"{O}/png", str(split)], check=True)
sheets = [[Image.open(f) for f in sorted(glob.glob(f"{O}/png/{i}__*.png"))] for i in ids]
cols = 4 if max(map(len, sheets)) > 5 else max(map(len, sheets)); w, h = sheets[0][0].size; lines = []
for r in sheets:
    for k in range(0, len(r), cols): lines.append(r[k:k + cols])
sheet = Image.new("RGB", (cols * (w + 6), len(lines) * (h + 6)), "white")
for y, l in enumerate(lines):
    for x, im in enumerate(l): sheet.paste(im, (x * (w + 6), y * (h + 6)))
sheet.save(out, quality=88); print(out, sheet.size)
