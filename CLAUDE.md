# Re-Iman (Android, Kotlin/Compose) — working notes for Claude

Read this instead of exploring. Keep replies short; the owner is a visual learner and wants results, not narration.

## Rules
- Western digits only (0-9), everywhere. «توحيد الألوهية», never «الإلهية». Contact: Reiman.app@gmail.com.
- Work on branch `batch5`; intermediate commits end the subject with `[skip ci]`. Release = one push to `main` without it
  (`git push origin HEAD:main HEAD:batch5`); CI builds the .aab into GitHub Releases. Then send release notes (ar + en,
  `<ar>…</ar><en-US>…</en-US>`). Testing tracks are paused: releases go to Production. Before a release, write the
  notes into distribution/whatsnew/whatsnew-ar and whatsnew-en-US (≤500 chars); once the secret
  PLAY_SERVICE_ACCOUNT_JSON exists, CI uploads the .aab to Production itself, else the owner uploads it by hand.
- Cards on a science (mustalah, transactions, inheritance, tajwid, usul): the owner finds them hard, so each one also
  gets plain explanation and worked examples ("مِثَالُهُ: …") from the same source pages, not only definitions.
- Visual codex: tools/cards/CODEX.md (Allah never drawn; the Prophet ﷺ only a named light; companions = roundels).
- A figure that draws its own arms must pass `armsAlpha = 0f` to `figure()` (else four arms).

## Where things are
- Cards: tools/cards/cards_batchNN.py (+ verify_batchNN.py) → build_cards.py → tools/tts/build_content.py (voice,
  `TTS_TOOLS=… REUSE_AUDIO=app/src/main/assets/audio`) → copy new audio + content/cards.json into assets → finish_pack.py.
- Quizzes: tools/cards/quiz_*.py. Categories: tools/cards/categories.py. Store text: docs/store/listing.py.
- Scenes: app/src/main/java/app/usulcards/ui/ArtWaveNN.kt (one `<layout>Scene(a: ArtCtx)` per card), shared kit
  ArtKit86.kt (`glyphCard`, `qIcon`, `qPlate`, `qFit`, `qSmoke`), specs in tools/cards/scenes.py.
  Per wave: write ArtWaveNN.kt + wNN.py (see tools/scenes/example_wave.py) → kindclash.py → kc/check.sh (local
  type-check, ~15 s) → add_scenes.py → wireall.py → wire2.py → finish_pack.py. Scripts in tools/scenes/ (their
  hard-coded scratch paths need adjusting per session).
- Local pictures of scenes, no Android and no CI (2026-12-23): `tools/scenes/local/build.sh` (all scenes, ~70 s, once a
  session; then again after edits), `python3 tools/scenes/local/render.py [--split 2] out.jpg id...` (~2 s). Use this
  instead of the 42-minute previews workflow.
- Settings (ui/ArtWorlds.kt): the 580 cards of waves 102-182 stand in nine shared settings (`nightNNN` = `world`), with
  the camera framed per beat by ui/ArtFrames.kt, written by `tools/scenes/worlds.py` (run after adding such cards).
- Animations follow the voice (2026-12-23): each beat has a `track` in cards.json (word said → progress of the beat);
  `ArtScene` reads the audio position, so any speed works. After new clips or scenes: tools/cards/pauses.py (clips),
  local/build.sh, tools/cards/tracks.py, finish_pack.py (fails if a track is missing). `beatMillis` is only the pace with
  no voice. Video with voice: `python3 tools/scenes/local/film.py out.mp4 id [--old] [--speed 1.5]`.
- «جولة اليوم» (2026-12-24): data/Round.kt (review after 1/3/7/30 days, streak with a weekly rest day, six kinds of
  question; plain Kotlin), saved by ProgressStore, screens in ui/RoundCard.kt + ui/RoundScreen.kt. Questions are built from
  the cards; only tools/cards/round_items.py is hand-written (true or false, order, who said it, events; checked word for
  word by finish_pack.py). `tools/round/test.sh [sample]` runs it over all cards here (~20 s). Screenshots, ~3 min:
  `gh workflow run previews.yml --ref batch5 -f only=RoundPreviewTest` → branch `previews-ui`.
- The stories (2026-12-30): 107 cards, sections `anbiya` (Mount Sinai) and `sahaba` (Basra). Text: cards_batch114-117.py through
  stories.py (each card carries its quiz, `quizx`); every phrase is checked by verify_stories.py against Bukhari, Muslim, Tirmidhi,
  al-Bidaya and the Siyar. Prophets: only Quran and sound hadith, no Isra'iliyyat (owner). Scenes: ArtTale.kt (the stage: nabi, light,
  rasul, sahabi, crowd, animals) + ArtWave211-215.kt; the tags stand in the `//@ card-id : …` line above each scene, and
  tools/scenes/tales.py writes scenes_tales.py and Art.kt from them: run it before local/build.sh.
- The map of cities (2026-12-24): the sections as 19 cities, a second view of the sections page («قائمة | خريطة»). Facts of each
  city: data/Cities.kt (each claim checked; keep the reason next to the section's own books). Land: ui/MapArt.kt from the 11 KB of
  ui/MapData.kt, written by `tools/map/gen.py` (places, ranges, trees, names; needs Natural Earth's land-50m.json, see its head).
  Buildings and city pages: ui/CityArt.kt. Screens: ui/MapScreen.kt, ui/CityScreen.kt; the test is `Rounds.test` + `CityTest`.
  No borders or countries, no crescents on buildings, the grey-domed Qibli mosque for al-Quds, no green dome over Madinah, no names
  over Makkah, Madinah and al-Quds. Pictures here: `tools/map/render.sh` (seconds). Taps and real screenshots, ~5 min:
  `gh workflow run previews.yml --ref batch5 -f only=MapTapTest` → branch `preview-logs`.
- Promo film (2026-12-25): `tools/promo/` (README there): flies over the app's own map, real screens from PromoTapTest, Kareem's voice.
- Before a release: `git fetch origin tag build-NNN --no-tags && tools/round/upgrade.sh build-NNN` (the last public version saves a
  learner's progress, today's code opens it: nothing may be lost). Never rename a card id or a key of ProgressStore. An APK from
  GitHub is signed with the upload key, Google Play's with Google's: one cannot update the other.
- App size matters to the owner (260 MB, nearly all voice): no new images, sounds or libraries without asking.
- Search: ui/Search.kt + data/SearchIndex.kt (offline). Survey: ui/Survey.kt.
- Reminder: reminder/Reminders.kt + ui/ReminderCard.kt. Summary overlay: ui/Scenes.kt (SceneRecap). Seasons: ui/Seasons.kt.
- Scene review backlog, worst first: tools/cards/REVIEW-2026-11.md (groups 24-29 not yet reviewed).

## Voice
- One Kareem everywhere since 2026-12-25: all 8,862 clips read again with `kareem-ft-e399` (fine-tuned on the owner's 51 min of
  reading) by tools/tts/reader.py: his own pauses, the clearest draw of every word, the phone microphone's colour taken off. The recipe,
  the numbers, what TTS_TOOLS needs and how to read all clips on Kaggle (~3 h): tools/tts/READING.md. A clip again:
  `python3 tools/tts/revoice.py card:key`. The voice skips digits: write [40|أَرْبَعُونَ] ("[shown|spoken]").
- tools/cards/times.json: the ms at which Kareem begins each word, from the voice itself; tracks.py uses it for the animations.
- 407 clips are Abdullah's (ElevenLabs, paid by the owner, kept on purpose): tools/tts/abdullah.txt.
- Clarity run 12 (kareem-ft-e548/598/648, 2026-11-18): slightly clearer, but the melody switches between speakers
  inside one sentence: REJECTED; keep e399. Voice training paused; the owner will try ElevenLabs later to make
  more training audio. Do not pursue it until he asks.
- Training: branch `voice-train`, workflow voice-kaggle (Kaggle GPU via secret KAGGLE_JSON; push voice/kaggle.cmd).

## Saving tokens
- Never read whole ArtWave files or cards.json; grep for the layout/kind and read ~40 lines.
- Check Kotlin locally with kc/check.sh before any CI run; use the previews workflow only for a final look, and view at
  most 2-3 sheets (each image is costly).
- Batch edits with one python script per step; one commit per wave.
- Blind scene reviews go to cheaper sub-agents (model sonnet), 15 sheets each, only when asked.
- GitHub: REST only (`gh api`, `gh run list`); GraphQL commands (`gh release list`) fail here.
