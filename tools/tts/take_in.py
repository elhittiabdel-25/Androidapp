"""Takes clips that were read again into the app: the sound, and the moment each word begins, which the animations follow.

    python3 tools/tts/take_in.py FOLDER            (from read_all.py: FOLDER/ogg/<card>/<key>.ogg and FOLDER/read.jsonl)
Then: tools/cards/pauses.py, tools/scenes/local/build.sh, tools/cards/tracks.py, tools/cards/finish_pack.py."""
import json, os, shutil, sys
HERE = os.path.dirname(os.path.abspath(__file__)); ROOT = os.path.join(HERE, "../.."); TIMES = f"{ROOT}/tools/cards/times.json"; AUDIO = f"{ROOT}/app/src/main/assets/audio"


def note(new):
    """{"card/key": [ms at which each spoken word begins]} -> times.json"""
    t = json.load(open(TIMES)) if os.path.exists(TIMES) else {}
    t.update(new); open(TIMES, "w").write("{\n" + ",\n".join(f'"{k}": {json.dumps(v, separators=(",", ":"))}' for k, v in sorted(t.items())) + "\n}\n")


if __name__ == "__main__":
    rows = [json.loads(l) for l in open(f"{sys.argv[1]}/read.jsonl", encoding="utf-8")]
    for r in rows: shutil.copy(f"{sys.argv[1]}/ogg/{r['id']}.ogg", f"{AUDIO}/{r['id']}.ogg")
    note({r["id"]: r["at"] for r in rows}); print(len(rows), "clips taken in")
