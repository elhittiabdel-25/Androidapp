"""Copies the scene files (Art*.kt) and the map's drawings without what only runs on a phone: the @Composable parts of Art.kt."""
import glob, os, re, sys
ui, out = sys.argv[1:]
for f in glob.glob(f"{ui}/Art*.kt") + [f"{ui}/{n}.kt" for n in ("MapArt", "CityArt", "MapData")]:
    s = open(f, encoding="utf-8").read()
    if os.path.basename(f) == "Art.kt":
        keep, skip = [], False
        for ln in s.split("\n"):
            if ln.startswith("@Composable") or ln.startswith("internal fun animationsOff"):
                skip = True
            if not skip:
                keep.append(ln)
            elif ln == "}":
                skip = False
        s = "\n".join(keep).replace("private fun DrawScope.drawLayout", "internal fun DrawScope.drawLayout")
        s = re.sub(r"^import (android\.|androidx\.compose\.(animation|foundation|runtime)|androidx\.compose\.ui\.(Modifier|draw\.|platform|unit|text\.(TextStyle|font|remember))|app\.).*\n", "", s, flags=re.M)
    open(os.path.join(out, os.path.basename(f)), "w", encoding="utf-8").write(s)
