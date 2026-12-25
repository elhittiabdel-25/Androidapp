"""Times the voice's sound part and the judge on the GPU under several onnxruntime settings (run_read.sh with LIMIT=1)."""
import sys, time, json, itertools, os, numpy as np, torch, onnx, onnxruntime as ort
ort.preload_dlls(); import reader as R
G = 0; rng = np.random.default_rng(0); taken = {}; real = R.session
def grab(model, gpu=None):
    taken[len(taken)] = model; return real(model, None) if len(model) < 2e8 else None
R.session = grab; v = R.Voice(sys.argv[1], 0); n0 = len(taken)
class J(R.Judge): pass
j = R.Judge(sys.argv[2], 0); judge = taken[len(taken) - 1]; flow, dec = taken[n0 - 2], taken[n0 - 1]; print("models", [len(x) // 1000000 for x in taken.values()], flush=True)
def go(name, model, feeds, outs, shrink=False, runs=4, **opt):
    o = ort.SessionOptions(); o.log_severity_level = 3; o.intra_op_num_threads = 2
    try:
        t = time.time(); s = ort.InferenceSession(model, o, providers=[("CUDAExecutionProvider", {"device_id": G, **opt}), "CPUExecutionProvider"]); t0 = time.time() - t; r = ort.RunOptions()
        if shrink: r.add_run_config_entry("memory.enable_memory_arena_shrinkage", f"gpu:{G}")
        T = []
        for f in feeds * runs: t = time.time(); y = s.run(outs, f, r); T.append(time.time() - t)
        free, tot = torch.cuda.mem_get_info(G); k = len(feeds); print(f"{name:52s} load {t0:5.1f}  first {np.mean(T[:k]):6.3f}  then {np.mean(T[k:]):6.3f} s   memory {(tot - free) / 1e9:.1f} GB", flush=True); return y
    except Exception as e: print(name, "FAILED", repr(e)[:200], flush=True)
    finally: s = None; torch.cuda.empty_cache()
Z = [{"/Add_output_0": rng.standard_normal((8, 192, f)).astype(np.float32), "/Cast_2_output_0": np.ones((8, 1, f), np.float32)} for f in (576, 640, 704)]; M = [{"/Mul_7_output_0": z["/Add_output_0"]} for z in Z]
X = [{"x": rng.standard_normal((6, 16000 * s)).astype(np.float32)} for s in (7, 8, 6)]
for pad, alg in itertools.product(("0", "1"), ("DEFAULT", "HEURISTIC", "EXHAUSTIVE")):
    k = dict(cudnn_conv1d_pad_to_nc1d=pad, cudnn_conv_algo_search=alg); go(f"sound 8 x 7.4 s   nc1d={pad} {alg}", dec, M, None, **k); y = go(f"judge 6 x 7 s     nc1d={pad} {alg}", judge, X, ["letters"], **k)
k = dict(cudnn_conv1d_pad_to_nc1d="1", cudnn_conv_algo_search="DEFAULT"); go("melody 8 x 7.4 s  nc1d=1 DEFAULT", flow, Z, None, **k); go("sound, giving memory back", dec, M, None, True, **k); go("judge, giving memory back", judge, X, ["letters"], True, **k)
go("judge, same size each time", judge, X[:1] * 3, ["letters"], arena_extend_strategy="kSameAsRequested", **k)
try:
    from onnxconverter_common import float16
    m = onnx.load(f"{sys.argv[2]}/model.onnx"); t = time.time(); h = float16.convert_float_to_float16(m, keep_io_types=True, disable_shape_infer=True); print("to half precision", round(time.time() - t), "s", flush=True); b = h.SerializeToString()
    a = go("judge, half precision (logits)", b, X[:1], ["logits"], **k); c = go("judge, full precision (logits)", m.SerializeToString(), X[:1], ["logits"], **k)
    if a is not None: print("difference of the logits", float(np.abs(a[0] - c[0]).mean()), "of", float(np.abs(c[0]).mean()), "nan", bool(np.isnan(a[0]).any()), flush=True)
except Exception as e: print("half precision FAILED", repr(e)[:300], flush=True)
import whisper; w = whisper.load_model("turbo", device="cuda:0"); mel = whisper.log_mel_spectrogram(np.zeros(16000 * 30, np.float32), n_mels=128).cuda(); o = whisper.DecodingOptions(language="ar", without_timestamps=True, temperature=0.0)
for n in (1, 8): t = time.time(); [whisper.decode(w, torch.stack([mel] * n), o) for _ in range(3)]; print(f"whisper on {n}: {(time.time() - t) / 3:.2f} s", flush=True)
