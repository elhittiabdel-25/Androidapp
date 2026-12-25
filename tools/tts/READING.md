# How Kareem reads (since 2026-12-25)

Every clip in Kareem's voice was read again; the owner chose this reading by ear on the page "Kareem before and after".
The voice itself is the same (kareem-ft-e399). `reader.py` holds the recipe, for one clip or for all.

## What was holding the voice back
| What | Numbers | Now |
|---|---|---|
| Pauses cut | the owner pauses 0.27 s at a comma, Kareem learned 0.28 s; `kareem.py` `scale_silence` cut every pause over 0.2 s to a fifth | his own pauses, none over 0.42 s; 0.45 s between two sentences |
| The owner's phone microphone was learned | bass +5 dB, 3-4 kHz -5 dB, hiss over 7 kHz +8 dB against the average man (Byrne 1994, Moore 2008) | corrected by 70% (`FIX`), baked into the file: as good as doing it in the player |
| Sentence ends faded | last 0.15 s was 28 dB under the voice | `lift`: up to +9 dB for quiet speech |
| Each take is a throw of dice | badly unclear lines: 8% at randomness 0.667, 2% at 0.5 | 0.5, and every word keeps the clearest of 8 to 23 draws; the line is sounded once, no cuts |
| Digits were skipped | 6 clips said nothing for «40» | texts with digits are refused: write [40|أَرْبَعُونَ] |
| Some lines learned by heart, faults and all | about 30 of the 649 clips whose text was in the training recordings: a cut beginning, a slurred end, in every take and at every training stage | such a line is read with 50 or 75% of the original Kareem's text reader (`Voice(share=)`); the sound stays the new Kareem |
| Now and then a phrase is rushed | 12 clips («الناس» in 0.16 s) | `unhurried`: no word gets less than 0.8 of its usual time |

## Measured before (40 clips of the app, half of them the old Kareem, 16 kbps Opus, equal loudness; words misheard by Whisper small)
| | as it was | touch only | read again |
|---|---|---|---|
| quiet | 14.2% | 13.9% | 12.5% |
| phone speaker, noise at +10 dB | 29.4% | 23.6% | 24.0% |
| phone speaker, noise at +4 dB | 59.0% | 43.8% | 46.0% |

Not a gain: other training stages or parts of them (flatter melody), 24 kbps files, longer Opus frames.
The recogniser writes nothing for many number words («أربعون», «ستمائة»): `Line.deaf` leaves those out of its judgement.
The scripts of these tests are in git history: tools/tts/lab at commit 42511fb9.

## One clip, or new cards
`python3 tools/tts/revoice.py card:key`, or build_content.py for new cards; about 30 s a clip on two cores. TTS_TOOLS must hold the
voice (release voice-ft, kareem-ft-e399.onnx, as vits-piper-ar_JO-kareem-medium/ar_JO-kareem-medium.onnx) and the recogniser
https://github.com/k2-fsa/sherpa-onnx/releases/download/asr-models/sherpa-onnx-omnilingual-asr-1600-languages-300M-ctc-int8-2025-11-12.tar.bz2

## All clips (about 3 hours on two Kaggle notebooks with two T4 each, free)
1. `python3 tools/tts/jobs.py jobs.json`, then on the branch voice-train: `xz -9` it to voice/read/jobs.json.xz, copy reader.py and read_all.py there.
   For a second pass over the doubtful ones give each job "before", its score so far (doubt + share of words misheard + swallowed): three voices try, only a better clip is written.
2. Push voice/read.cmd: `start reiman-voice-read-a 0 0/2 x`, and when that run is over `start reiman-voice-read-b 0 1/2 x`; `status ...`; `fetch ...`
   puts the sound (ogg.tar), the sound before the touch (raw.tar.*) and read.jsonl into the release voice-read.
3. `python3 tools/tts/take_in.py FOLDER`, then pauses.py, tools/scenes/local/build.sh, tracks.py, finish_pack.py.
