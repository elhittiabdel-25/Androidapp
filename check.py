import json, os
from google.oauth2 import service_account
from google.auth.transport.requests import AuthorizedSession
s = AuthorizedSession(service_account.Credentials.from_service_account_info(json.loads(os.environ["KEY"]), scopes=["https://www.googleapis.com/auth/androidpublisher"]))
B = "https://androidpublisher.googleapis.com/androidpublisher/v3/applications/com.ael.rafiqi/edits"
r = s.post(B); print("edit", r.status_code, "" if r.ok else r.text[:500]); r.raise_for_status(); E = f"{B}/{r.json()['id']}"
try:
    tracks = s.get(E + "/tracks").json().get("tracks", [])
    for t in tracks: print("track", t["track"], json.dumps([{k: x.get(k) for k in ("name", "versionCodes", "status", "userFraction")} for x in t.get("releases", [])]))
    code = next(x["versionCodes"] for t in tracks if t["track"] == "alpha" for x in t["releases"] if x.get("versionCodes"))
    r = s.put(E + "/tracks/alpha", json={"track": "alpha", "releases": [{"versionCodes": code, "status": "completed"}]}); print("full release", r.status_code, "" if r.ok else r.text[:500])
    r = s.post(E + ":validate"); print("validate", r.status_code, "" if r.ok else r.text[:700])
finally: print("deleted", s.delete(E).status_code)
