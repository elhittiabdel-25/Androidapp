"""The scenes of the stories (ArtWave211.kt on): writes their specs from the line above each scene, and wires them.

    //@ card-id : tag|tag ; tag ; tag|tag ; tag          four beats: face-0, face-1, face-2, deep-0 (or  at=tag|tag )
Tags are written without harakat, as the card says them (finish_pack.py vowels them from the card's text).

    python3 tools/scenes/tales.py                 -> tools/cards/scenes_tales.py, the layouts and beats in Art.kt
    python3 tools/scenes/tales.py OUT.jpg id...   the same, then pictures of these scenes (before the cards are in the pack)"""
import glob, json, os, re, subprocess, sys
R = os.path.abspath(os.path.join(os.path.dirname(os.path.abspath(__file__)), "../..")); UI = f"{R}/app/src/main/java/app/usulcards/ui"
sys.path.insert(0, f"{R}/tools/cards")
T = {}
for f in sorted(glob.glob(f"{UI}/ArtWave2[1-9]*.kt")):
    s = open(f, encoding="utf-8").read()
    for cid, line in re.findall(r"^//@ ([\w-]+) : (.*)$", s, re.M):
        lay = cid.replace("-", ""); T[cid] = (lay, [])
        assert f"fun DrawScope.{lay}Scene(" in s, (f, cid, "no scene of that name")
        for i, b in enumerate(line.split(" ; ")):
            at, sub = b.split("=", 1) if re.match(r"(face|deep|had)-\d=", b) else (("face-0", "face-1", "face-2", "deep-0")[i], b)
            T[cid][1].append((at, sub.strip()))
with open(f"{R}/tools/cards/scenes_tales.py", "w", encoding="utf-8") as o:
    o.write('"""Written by tools/scenes/tales.py from the //@ lines of ArtWave211.kt on: do not edit."""\nfrom scenes_kit import I, S\n\nTALES = {\n')
    for cid, (lay, beats) in T.items():
        o.write(f'    "{cid}": S("art", [\n' + "".join(f'        I("{re.sub("ﷺ", "", sub.split("|")[0]).strip().split(" ")[0]}", None, "{at}", sub="{sub}", kind="{lay}{i}"),\n' for i, (at, sub) in enumerate(beats)) + f'    ], layout="{lay}"),\n')
    o.write("}\n")
p = f"{UI}/Art.kt"; s = open(p, encoding="utf-8").read(); A, B = "        // the stories (tools/scenes/tales.py)\n", "        else -> drawRect(fallback)\n"
if A in s: s = s[:s.index(A)] + s[s.index(B, s.index(A)):]
s = s.replace(B, A + "".join(f'        "{lay}" -> {lay}Scene(a)\n' for lay, _ in T.values()) + B, 1)
open(p, "w", encoding="utf-8").write(s); print(len(T), "scenes wired")
if len(sys.argv) > 2:
    import finish_pack as fp
    sp = json.load(open(f"{R}/tools/tts/speech.json", encoding="utf-8")); O = os.environ.get("SCENE_OUT", "/tmp/scenes"); rows = []
    ids = [i for a in sys.argv[2:] for i in T if i == a or (a.endswith("*") and i.startswith(a[:-1]))]
    for i in ids:
        lay, beats = T[i]; x = sp[i]; seg = {"title": x["title"], **{f"face-{k}": v for k, v in enumerate(x["face"])}, **{f"deep-{k}": v for k, v in enumerate(x["deeper"])}}
        its = []
        for k, (at, sub) in enumerate(beats):
            tx = [seg[at]] + list(seg.values()); vs = []
            for part in sub.split("|"):
                v = fp.vowel_from(tx, part)
                if v is None: print("!!", i, at, f"«{part}» is not in the card"); v = part
                elif fp.vowel_from([seg[at]], part) is None: print("  ", i, at, f"«{part}» is not said in this beat")
                vs.append(v.strip(" ،؛:."))
            its.append("¦".join([f"{lay}{k}", "|".join(vs), "-1", "0"]))
        rows.append("\t".join([i, lay, ""] + its))
    os.makedirs(f"{O}/png", exist_ok=True)
    for f in glob.glob(f"{O}/png/*.png"): os.remove(f)
    open(f"{O}/specs.tsv", "w", encoding="utf-8").write("\n".join(rows)); std = sorted(glob.glob("/opt/gradle*/lib/kotlin-stdlib-2*.jar"))[-1]
    subprocess.run(["java", "-Djava.awt.headless=true", "-cp", f"{O}/new:{O}/all:{std}", "app.usulcards.ui.RenderKt", f"{O}/specs.tsv", f"{R}/app/src/main/res/font", f"{O}/png", "1"], check=True)
    from PIL import Image
    sh = [[Image.open(f) for f in sorted(glob.glob(f"{O}/png/{i}__*.png"))][1:] for i in ids]; w, h = sh[0][0].size; print("picture", w, h)
    W = 480; H = round(h * W / w); im = Image.new("RGB", (4 * (W + 4), len(sh) * (H + 4)), "white")
    for y, r in enumerate(sh):
        for x, a in enumerate(r): im.paste(a.resize((W, H)), ((3 - x) * (W + 4), y * (H + 4)))
    im.save(sys.argv[1], quality=85); print(sys.argv[1], im.size, " ".join(ids))
