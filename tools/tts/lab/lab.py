"""Kareem taken apart: text reader (enc), rhythm (dp), melody flow (flow), sound maker (dec); parts of any training stage, or blends."""
import sys, os, json, unicodedata, numpy as np, onnx, onnxruntime as ort
from onnx import numpy_helper as nh
sys.path.insert(0, "/home/claude/androidapp/tools/tts"); os.environ.setdefault("TTS_TOOLS", "/home/claude/tts-tools")
from arabic_g2p import phonemize
from espeak_ph import phonemize as espeak
import kareem
R = 22050; V = "/home/claude/voice/m/"
def part(n): return "enc" if n.startswith("enc_p") else "dp" if n.startswith("dp.") or n == "onnx::Exp_8159" else "flow" if n.startswith("flow") or n.startswith("onnx::Conv") else "dec" if n.startswith("dec.") else None
_w = {}
def weights(s):
    if s not in _w: _w[s] = {i.name: nh.to_array(i) for i in onnx.load(V + s + ".onnx").graph.initializer if i.data_type == 1 and part(i.name)}
    return _w[s]
_proto = None
def _cut(m, ins, outs, new=()):
    e = onnx.utils.Extractor(m); return e.extract_model(ins, outs)
def _opts():
    o = ort.SessionOptions(); o.intra_op_num_threads = int(os.environ.get("TH", "2")); o.inter_op_num_threads = 1; o.log_severity_level = 3; return o
class Voice:
    """parts: {'enc': 'e399' | {'e399': .7, 'base': .3}, 'dp': …, 'flow': …, 'dec': …}"""
    def __init__(self, parts="e399"):
        if isinstance(parts, str): parts = dict(enc=parts, dp=parts, flow=parts, dec=parts)
        m = onnx.load(V + "e399.onnx")
        for i in m.graph.initializer:
            p = part(i.name)
            if not p or i.data_type != 1: continue
            mix = parts[p]; mix = {mix: 1.0} if isinstance(mix, str) else mix
            if mix == {"e399": 1.0}: continue
            if any(i.name not in weights(s) for s in mix): continue        # the one folded constant of the rhythm part
            a = sum(k * weights(s)[i.name].astype(np.float64) for s, k in mix.items()).astype(np.float32); i.CopyFrom(nh.from_array(a, i.name))
        T = onnx.TensorProto
        for n in list(m.graph.node):                                       # chance of the rhythm comes from outside
            if n.op_type == "RandomNormalLike" and n.name.startswith("/dp"): m.graph.node.remove(n); m.graph.input.append(onnx.helper.make_tensor_value_info(n.output[0], T.FLOAT, [1, 2, None]))
        del m.graph.value_info[:]
        for name, shape in (("/enc_p/Split_output_0", [1, 192, None]), ("/enc_p/Split_output_1", [1, 192, None]), ("/Exp_output_0", [1, 1, None]), ("/Add_output_0", [1, 192, None]), ("/Cast_2_output_0", [1, 1, None]), ("/Mul_7_output_0", [1, 192, None])):
            m.graph.value_info.append(onnx.helper.make_tensor_value_info(name, T.FLOAT, shape))
        s = lambda ins, outs: ort.InferenceSession(_cut(m, ins, outs).SerializeToString(), _opts(), providers=["CPUExecutionProvider"])
        self.text = s(["input", "input_lengths", "scales", "/dp/RandomNormalLike_output_0"], ["/enc_p/Split_output_0", "/enc_p/Split_output_1", "/Exp_output_0"])
        self.flow = s(["/Add_output_0", "/Cast_2_output_0"], ["/Mul_7_output_0"])
        self.dec = s(["/Mul_7_output_0"], ["output"])
    def read(self, ids, noise_w, rng):
        x = np.array([ids], np.int64); nd = rng.standard_normal((1, 2, len(ids))).astype(np.float32)
        m, l, w = self.text.run(None, {"input": x, "input_lengths": np.array([len(ids)], np.int64), "scales": np.array([0.667, 1.0, noise_w], np.float32), "/dp/RandomNormalLike_output_0": nd})
        return m, l, w[0, 0]
    def sound(self, m, l, d, noise, nz):
        """d: whole frames of each symbol; noise: one number or one for each symbol; nz: [1,192,frames]"""
        k = np.repeat(np.arange(len(d)), d); s = np.broadcast_to(np.asarray(noise, np.float32), (len(d),))[k]
        z = m[:, :, k] + nz[:, :, :len(k)] * np.exp(l[:, :, k]) * s; mask = np.ones((1, 1, len(k)), np.float32)
        z = self.flow.run(None, {"/Add_output_0": z.astype(np.float32), "/Cast_2_output_0": mask})[0]
        return self.dec.run(None, {"/Mul_7_output_0": z})[0].reshape(-1)
    def say(self, text, seed=0, noise=0.667, noise_w=0.8, length=1.0, raw=False):
        rng = np.random.default_rng(seed); out = []
        for ph in phonemize(text, espeak=espeak):
            ids = kareem.ids(ph); m, l, w = self.read(ids, noise_w, rng); d = np.maximum(1, np.ceil(w * length)).astype(int)
            out.append(self.sound(m, l, d, noise, rng.standard_normal((1, 192, int(d.sum()))).astype(np.float32)))
        a = np.concatenate(out); return a if raw else kareem.scale_silence(a)
