"""One item and one scene: the two functions the scene lists are written with (scenes.py, scenes_tales.py)."""


def I(label, cue=None, at=None, sub="", side=None, value=None, kind=""):
    d = {"label": label, "cue": cue, "sub": sub, "kind": kind}
    if at is not None:
        d["at"] = at
    if side is not None:
        d["side"] = side
    if value is not None:
        d["value"] = value
    return d


def S(type, items, layout="", title="", tone="", sides=(), note=""):
    return {"type": type, "layout": layout, "title": title, "tone": tone,
            "sides": [{"title": t, "tone": k} for t, k in sides], "items": items, "note": note}
