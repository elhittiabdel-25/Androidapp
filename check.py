"""Can tarteel-ai/tlog be read, under which licence, and what is in it? Prints no recording and no secret."""
import os, sys, collections, io
t = os.environ.get("HF_TOKEN", ""); print("RESULT token present:", bool(t.strip()))
if not t.strip(): sys.exit(0)
from huggingface_hub import HfApi, hf_hub_download, HfFileSystem
api = HfApi(token=t.strip()); R = "tarteel-ai/tlog"
try: w = api.whoami(); print("RESULT token works, role:", w.get("auth", {}).get("accessToken", {}).get("role"))
except Exception as e: print("RESULT token refused:", type(e).__name__); sys.exit(0)
i = api.dataset_info(R, files_metadata=True); print("RESULT licence:", (i.card_data or {}).get("license"), "| gated:", i.gated, "| changed:", i.last_modified)
f = [(s.rfilename, s.size or 0) for s in i.siblings]; print("RESULT files", len(f), "GB", round(sum(s for _, s in f) / 1e9, 1)); print("RESULT kinds", collections.Counter(n.split("/")[-1].split("-")[0] for n, _ in f).most_common(12)); print("RESULT some", f[:4], f[-2:])
try:
    p = hf_hub_download(R, "README.md", repo_type="dataset", token=t.strip())
    print("RESULT access: yes"); print("\n".join("CARD " + l[:400] for l in open(p).read().split("\n")[:110]))
except Exception as e: print("RESULT access: no,", type(e).__name__); sys.exit(0)
import pyarrow.parquet as pq, soundfile as sf
fs = HfFileSystem(token=t.strip())
seen = set()
for n, s in f:
    k = n.split("/")[-1].split("-")[0]
    if not n.endswith(".parquet") or k in seen: continue
    seen.add(k); g = pq.ParquetFile(fs.open(f"datasets/{R}/{n}")); print("RESULT", n, "rows", g.metadata.num_rows, "groups", g.num_row_groups, "MB", round(s / 1e6)); print("RESULT columns", g.schema_arrow.names, [str(x) for x in g.schema_arrow.types])
    b = next(g.iter_batches(batch_size=200)).to_pylist(); a = [r.get("audio") for r in b if isinstance(r.get("audio"), dict) and r["audio"].get("bytes")]
    d = []
    for x in a:
        try: q = sf.info(io.BytesIO(x["bytes"])); d.append((q.duration, q.samplerate, q.format))
        except Exception as e: d.append((0, 0, type(e).__name__))
    print("RESULT of 200: seconds in the middle", sorted(x[0] for x in d)[len(d) // 2] if d else None, collections.Counter(x[1:] for x in d).most_common(4)); print("RESULT fields", [{k: (v if not isinstance(v, (dict, bytes)) else "sound") for k, v in r.items()} for r in b[:4]])
