# Voice lab (2026-12-25)

What still held the new Kareem (e399) back, and how to fix it without training. The voice itself is untouched.
The owner judges by ear on the page "Kareem before and after"; nothing here is in the app yet.

## Found
| What | Numbers | Fix |
|---|---|---|
| Pauses cut | owner 0.27 s at a comma, Kareem 0.28 s; `kareem.py` `scale_silence` cuts every pause over 0.2 s to a fifth (made for the old voice) | do not call it for the new voice; `make.py` `breathe` only shortens pauses over 0.42 s |
| The owner's phone microphone was learned | bass +5 dB, 3-4 kHz -5 dB, hiss over 7 kHz +8 dB against the average man (Byrne 1994, Moore 2008) | `finish.tone`, 70% of `curve100.json` (old Kareem: `curve_old.json`) |
| Sentence ends fade | last 0.15 s is 28 dB under the voice (old Kareem 13 dB) | `finish.level` (ratio 1.9, knee -9 dB, at most +9 dB) |
| Each take is a throw of dice | badly unclear lines 8% at randomness 0.667, 2% at 0.5 | `polish.py`: 6 takes, the clearest take of each word, sounded once (no cuts), weak words drawn again; about 40 s a clip on one core |

## Measured (40 app clips, half old Kareem, 16 kbps Opus, equal loudness; words misheard by Whisper small)
| | now | touch (tone + ends + peak limit, same file) | read again (polished, own pauses) + touch |
|---|---|---|---|
| quiet | 14.2% | 13.9% | 12.5% |
| phone speaker, noise at +10 dB | 29.4% | 23.6% | 24.0% |
| phone speaker, noise at +4 dB | 59.0% | 43.8% | 46.0% |

So the touch gives the gain in noise; reading again gives the pauses, one Kareem everywhere, and fewer wrong letters
(letters misheard in quiet 1.6% -> 1.2%). Not a gain: other training stages or their parts (flatter melody), 24 kbps files.

## Files (scratch paths `/home/claude/voice/...` need adjusting per session)
- `lab.py` the voice in four parts (reader, rhythm, melody, sound), any training stage or blend. Models: release `voice-ft`.
- `judge.py` how sure a recogniser is of every letter (Omnilingual 300M CTC, int8, from the sherpa-onnx releases).
- `polish.py`, `make.py` read a clip again. `finish.py`, `final.py` the touch. `versions.py` the three versions of the test clips.
- `noisy_phone.py`, `measure.py`, `bench.py` the tests (`measure.py` reads the lab folder's `phone.py` = `noisy_phone.py`).
