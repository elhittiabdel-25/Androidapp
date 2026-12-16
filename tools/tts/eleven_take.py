"""Put ElevenLabs takes (voice «Abdullah - Dramatic Bass», model eleven_multilingual_v2) in place of clips the
speech check heard badly. Each take is downloaded, its loudness set to the app's clips (-25.4 LUFS, the median of
the enhanced Kareem) and its pace to theirs (8.8 letters a second, atempo kept within 0.9-1.2), encoded like the
app's clips, transcribed with the same Whisper-small, and it replaces the clip only if it scores clearly better
(by more than 0.05 WER), as best_take.py does.

    TTS_TOOLS=DIR python3 tools/tts/eleven_take.py takes.tsv        (lines: card<TAB>key<TAB>mp3 url or path)
Prints one line per clip; run tools/tts/old_voice.py (finish_pack.py) after, before committing.
"""
import os, re, shutil, subprocess, sys, tempfile, urllib.request, concurrent.futures as cf

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, HERE)
import best_take as bt                                   # noqa: E402
from build_content import spoken, letters, encode        # noqa: E402
from roundtrip import wer                                # noqa: E402

LUFS, RATE = -25.4, 8.8
TMP = tempfile.mkdtemp()


def text_for(cid, key):
    """What ElevenLabs is asked to say for a clip: the spoken text with ﷺ written out."""
    return spoken(bt.raw(cid, key)).replace("ﷺ", "صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ")


def duration(f):
    return float(subprocess.run(["ffprobe", "-v", "error", "-show_entries", "format=duration", "-of", "csv=p=0", f],
                                capture_output=True, text=True).stdout)


def one(row):
    cid, key, src = row
    tag = f"{cid}__{key}"
    mp3 = os.path.join(TMP, tag + ".mp3")
    if src.startswith("http"):
        urllib.request.urlretrieve(src, mp3)
    else:
        shutil.copy(src, mp3)
    say = spoken(bt.raw(cid, key))
    n = len(letters(say).replace(" ", ""))
    tempo = min(1.2, max(0.9, RATE / (n / duration(mp3))))
    wav = os.path.join(TMP, tag + ".wav")
    subprocess.run(["ffmpeg", "-y", "-v", "error", "-i", mp3, "-af",
                    f"silenceremove=start_periods=1:start_threshold=-50dB,areverse,silenceremove=start_periods=1:"
                    f"start_threshold=-50dB,areverse,atempo={tempo:.3f},loudnorm=I={LUFS}:TP=-1.5:LRA=11,"
                    "adelay=150,apad=pad_dur=0.5",
                    "-ar", "22050", "-ac", "1", wav], check=True)
    ogg = os.path.join(TMP, tag + ".ogg")
    encode(wav, ogg)
    app = os.path.join(bt.ASSETS, "audio", cid, key + ".ogg")
    w_app = wer(letters(say), letters(bt.asr(app, tag + "_app")))
    hyp = bt.asr(ogg, tag + "_new")
    w_new = wer(letters(say), letters(hyp))
    swap = w_new + 0.05 < w_app
    if swap:
        shutil.copy(ogg, app)
    return f"{cid} {key} app={w_app:.3f} new={w_new:.3f} tempo={tempo:.2f} {'REPLACED' if swap else 'kept'} | {hyp}"


if __name__ == "__main__":
    rows = [l.rstrip("\n").split("\t") for l in open(sys.argv[1], encoding="utf-8") if l.strip()]
    with cf.ThreadPoolExecutor(2) as ex:
        for line in ex.map(one, rows):
            print(line, flush=True)
