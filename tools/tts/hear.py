"""What Whisper-small, the speech check's model, hears in a clip; and the spoken text of a clip."""
import json, os, re, subprocess, sys, tempfile

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, HERE)

T = os.environ.get("TTS_TOOLS", HERE)
B = f"{T}/sherpa-onnx-v1.12.20-linux-x64-static/bin"
M = f"{T}/vits-piper-ar_JO-kareem-medium"
W = f"{T}/sherpa-onnx-whisper-small"
ASSETS = os.path.normpath(os.path.join(HERE, "..", "..", "app", "src", "main", "assets"))
TARGET = {"face": "face", "deep": "deeper", "had": "hadith"}
speech = json.load(open(os.path.join(HERE, "speech.json"), encoding="utf-8"))
TMP = tempfile.mkdtemp()


def raw(cid, key):
    sp = speech[cid]
    if key == "title":
        return sp["title"]
    kind, i = key.split("-")
    return sp[TARGET[kind]][int(i)]


def asr(audio, tag):
    w16 = os.path.join(TMP, tag + ".16k.wav")
    subprocess.run(["ffmpeg", "-y", "-v", "error", "-i", audio, "-ar", "16000", "-ac", "1", w16], check=True)
    r = subprocess.run([f"{B}/sherpa-onnx-offline", f"--whisper-encoder={W}/small-encoder.int8.onnx",
                        f"--whisper-decoder={W}/small-decoder.int8.onnx", f"--tokens={W}/small-tokens.txt",
                        "--whisper-language=ar", "--whisper-task=transcribe", "--num-threads=1", w16],
                       capture_output=True, text=True)
    for line in reversed((r.stdout + "\n" + r.stderr).splitlines()):    # the result line is JSON (as in speech_check)
        line = line.strip()
        if line.startswith("{") and '"text"' in line:
            try:
                return json.loads(line)["text"].strip()
            except ValueError:
                m = re.search(r'"text"\s*:\s*"([^"]*)"', line)
                return m.group(1).strip() if m else ""
    return ""
