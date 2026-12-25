# The promo film (made for 1.1.35)

58 s, 1080×1920, drawn with the app's own map, cities and card scenes; the phone shows real screens. No music.

1. Copy this folder to `/home/claude/promo`, run `tools/scenes/local/build.sh` and `tools/map/render.sh /tmp/m.png 2` once, then `python3 patch.py`.
2. Screens: `gh workflow run previews.yml --ref batch5 -f only=PromoTapTest`, then the PNGs of branch `preview-logs` into `shots/`.
3. Headline font: `npm pack @fontsource/noto-kufi-arabic` (arabic and latin, weight 800, woff2 → ttf with fontTools) into `fonts/noto-kufi-arabic-800.ttf` and `fonts/noto-kufi-latin-800.ttf`.
4. Voice: the words are in `lines.py`; `TTS_TOOLS=… python3 vo.py 8` records eight takes a line and scores them; put the best numbers in `PICK` of `timeline.py`, then `python3 timeline.py` (all pictures follow this timeline).
5. `./build.sh`; `./run.sh Promo sheet out.jpg 270 8 0.5 1.0 …` draws frames at those seconds; `./run.sh Promo cover cover.png`.
6. `./run.sh Promo speed > speed.txt`, `python3 sound.py`; `./render.sh FROM TO NAME` renders a segment (96 frames each, two at a time, about 8 min in all); join with ffmpeg's concat, `-c:v copy`; `python3 scan.py` looks for flashes and jumps.

The owner's wishes: the voice not slow, «متجر التطبيقات» spoken instead of Google Play (its name only as text, no logo), English subtitles.

Voice: vo.py still speaks with the older kareem.py. For the next film use tools/tts/reader.py (`read(text, "x.ogg")`), the voice of the app since 2026-12-25.
