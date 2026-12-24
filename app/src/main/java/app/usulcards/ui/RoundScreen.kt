package app.usulcards.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.usulcards.audio.AudioPlayer
import app.usulcards.audio.PlayItem
import app.usulcards.audio.PlaybackView
import app.usulcards.data.Ask
import app.usulcards.data.AudioSeg
import app.usulcards.data.ContentRepo
import app.usulcards.data.ProgressStore
import app.usulcards.data.Question
import app.usulcards.data.RoundState
import app.usulcards.data.Rounds
import app.usulcards.data.text
import kotlinx.coroutines.delay

/**
 * «جولة اليوم»: the questions of [ProgressStore.round] one after the other, a lamp lit for each right answer, then the
 * result. Every answer is saved at once, so the round can be left and taken up again at any point.
 */
@Composable
internal fun RoundScreen(
    repo: ContentRepo, progress: ProgressStore, player: AudioPlayer, confetti: ConfettiState,
    onCard: (String) -> Unit, onClose: () -> Unit,
) {
    val round = progress.round ?: return
    val marks = progress.showDiacritics
    Asking(repo, progress, player, round, "جولة اليوم", test = false, onAnswer = { progress.answerRound(it) }, onCard, onClose) { fresh ->
        val more = remember(round) { progress.moreDue(repo) }
        RoundEnd(
            round, progress.streak, progress.rested, round.missed.map { it to repo.titleOf(it, marks) }, more, fresh, confetti,
            onCard = onCard, onAgain = { progress.openRound(repo) }, onClose = onClose,
        )
    }
}

internal fun ContentRepo.titleOf(id: String, marks: Boolean): String = byId[id]?.let { it.text("title", marks) ?: it.title } ?: ""

/** The questions of a round or of a city's [test], one after the other, then its [end] (fresh: just played). */
@Composable
internal fun Asking(
    repo: ContentRepo, progress: ProgressStore, player: AudioPlayer, round: RoundState, title: String, test: Boolean,
    onAnswer: (Boolean) -> Unit, onCard: (String) -> Unit, onClose: () -> Unit, end: @Composable (fresh: Boolean) -> Unit,
) {
    val marks = progress.showDiacritics
    var shown by remember(round.specs) { mutableIntStateOf(round.at) }      // the answered question stays until «التالي»
    var justDone by remember(round.specs) { mutableStateOf(false) }
    if (shown >= round.specs.size) {
        end(justDone)
        return
    }
    val q = remember(round.specs, shown, marks) { Rounds.build(round.specs[shown], repo.byId, marks) } ?: return
    key(shown) {
        QuestionPage(
            q, round.results, round.specs.size, shown, q.spec.main?.let { repo.titleOf(it, marks) } ?: "", player,
            onPlay = { clip ->
                if (player.isPlaying) player.stop()
                else player.play(listOf(PlayItem(clip.file, clip.key)), progress.speed, owner = "round", title = title) {}
            },
            onAnswer = onAnswer,
            onNext = {
                player.stop()
                if (shown == round.specs.size - 1) justDone = true
                shown++
            },
            onCard = { q.spec.main?.let(onCard) },
            onClose = onClose,
            title = title, test = test,
        )
    }
}

/** How far a question already is when it is drawn: only its previews begin anywhere but at the start. */
internal data class Started(
    val pick: Int = -1, val placed: Int = 0, val matched: List<Int> = emptyList(), val word: Int = -1,
    val reading: Boolean = false, val right: Boolean? = null,
)

/** One question: the lamps, the question with its answers, and once answered what was right and «التالي». */
@Composable
internal fun QuestionPage(
    q: Question, results: List<Boolean>, count: Int, at: Int, cardTitle: String, sound: PlaybackView?,
    onPlay: (AudioSeg) -> Unit, onAnswer: (Boolean) -> Unit, onNext: () -> Unit, onCard: () -> Unit, onClose: () -> Unit,
    started: Started = Started(), title: String = "جولة اليوم", test: Boolean = false,
) {
    val pal = LocalPalette.current
    val haptics = LocalHapticFeedback.current
    var right by remember { mutableStateOf(started.right) }
    fun done(ok: Boolean) {
        if (right != null) return
        right = ok
        if (ok) haptics.performHapticFeedback(HapticFeedbackType.LongPress)
        onAnswer(ok)
    }
    Column(Modifier.fillMaxSize().background(pal.bg)) {
        Row(
            Modifier.fillMaxWidth().padding(start = 16.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(title, fontFamily = Fonts.kufi, fontWeight = FontWeight.Medium, fontSize = 17.sp, color = pal.ink)
            Text(
                "${at + 1} من $count", fontFamily = Fonts.ui, fontSize = 14.sp, color = pal.muted,
                modifier = Modifier.weight(1f).padding(start = 12.dp),
            )
            Box(
                Modifier.size(48.dp).clip(CircleShape).clickable(role = Role.Button, onClick = onClose)
                    .semantics { contentDescription = if (test) "اخرج من الاختبار، ويبقى محفوظًا" else "اخرج من الجولة، وتبقى محفوظة" },
                contentAlignment = Alignment.Center,
            ) { Icon(Icons.Filled.Close, contentDescription = null, tint = pal.muted) }
        }
        Lamps(
            results, count,
            Modifier.padding(horizontal = 16.dp).clip(RoundedCornerShape(18.dp)).background(RoundNight).height(84.dp),
            current = if (right == null) at else -1,
        )
        val body = Modifier.weight(1f).fillMaxWidth()
        when (q.ask) {
            Ask.Order, Ask.Events -> OrderBody(q, started, body, ::done)
            Ask.Match -> MatchBody(q, started, body, ::done)
            else -> PickBody(q, started, sound, onPlay, body, ::done)
        }
        AnimatedVisibility(visible = right != null, enter = expandVertically(tween(240)) + fadeIn(tween(240)), exit = ExitTransition.None) {
            Verdict(q, right == true, last = at == count - 1, cardTitle, returns = !test, onNext, onCard)
        }
    }
}

private val BodyPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 20.dp, bottom = 24.dp)

@Composable
private fun Heading(text: String, how: String = "") {
    val pal = LocalPalette.current
    Column(Modifier.padding(bottom = 4.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(text, fontFamily = Fonts.naskh, fontWeight = FontWeight.Bold, fontSize = 21.sp, lineHeight = 37.sp, color = pal.ink)
        if (how.isNotEmpty()) Text(how, fontFamily = Fonts.ui, fontSize = 14.sp, lineHeight = 22.sp, color = pal.muted)
    }
}

// ------------------------------------------------------------------ pick an answer (quiz, claim, saying, sentence heard)

@Composable
private fun PickBody(
    q: Question, started: Started, sound: PlaybackView?, onPlay: (AudioSeg) -> Unit, modifier: Modifier, onDone: (Boolean) -> Unit,
) {
    val pal = LocalPalette.current
    var picked by remember { mutableIntStateOf(started.pick) }
    var reading by remember { mutableStateOf(started.reading) }
    fun state(i: Int) = when {
        picked < 0 -> ChoiceState.Open
        i == q.right -> ChoiceState.Right
        i == picked -> ChoiceState.Wrong
        else -> ChoiceState.Other
    }
    fun pick(i: Int) {
        if (picked >= 0) return
        picked = i
        onDone(i == q.right)
    }
    LazyColumn(modifier, contentPadding = BodyPadding, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { Heading(q.prompt, if (q.ask == Ask.TrueFalse) "هل هذا الجواب صحيح؟" else "") }
        when (q.ask) {
            Ask.Listen -> item { Hear(q, sound, reading, onPlay) { reading = true } }
            Ask.Who, Ask.TrueFalse -> item {
                Text(
                    if (q.ask == Ask.Who) "«${q.said}»" else q.said,
                    fontFamily = Fonts.naskh, fontSize = 19.sp, lineHeight = 37.sp, color = pal.ink, textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(pal.accentSoft).padding(16.dp),
                )
            }
            else -> {}
        }
        if (q.ask == Ask.TrueFalse) {
            item {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Judge(q.options[0], Icons.Filled.Check, state(0), Modifier.weight(1f)) { pick(0) }
                    Judge(q.options[1], Icons.Filled.Close, state(1), Modifier.weight(1f)) { pick(1) }
                }
            }
        } else {
            items(q.options.size) { i -> Choice(q.options[i], state(i), Modifier) { pick(i) } }
        }
    }
}

/** «صحيح» or «خطأ», under the claim to judge. */
@Composable
private fun Judge(text: String, icon: ImageVector, state: ChoiceState, modifier: Modifier, onClick: () -> Unit) {
    val pal = LocalPalette.current
    val edge = when (state) {
        ChoiceState.Right -> pal.ok
        ChoiceState.Wrong -> pal.warn
        else -> pal.line
    }
    val ink = when (state) {
        ChoiceState.Open -> pal.ink
        ChoiceState.Other -> pal.muted
        else -> edge
    }
    val said = when (state) {
        ChoiceState.Right -> "الجواب الصحيح"
        ChoiceState.Wrong -> "اخترته، وليس هو الجواب"
        else -> ""
    }
    Row(
        modifier.heightIn(min = 60.dp).clip(RoundedCornerShape(14.dp))
            .background(when (state) { ChoiceState.Right -> pal.okSoft; ChoiceState.Wrong -> pal.warnSoft; else -> pal.surface })
            .border(if (edge == pal.line) 1.dp else 1.5.dp, edge, RoundedCornerShape(14.dp))
            .clickable(enabled = state == ChoiceState.Open, role = Role.Button, onClick = onClick)
            .semantics { if (said.isNotEmpty()) stateDescription = said },
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
    ) {
        Icon(icon, contentDescription = null, tint = ink, modifier = Modifier.size(22.dp))
        Text(text, fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 17.sp, color = ink)
    }
}

/** The sentence to listen to; it can be read instead, by someone who cannot listen now. */
@Composable
private fun Hear(q: Question, sound: PlaybackView?, reading: Boolean, onPlay: (AudioSeg) -> Unit, onRead: () -> Unit) {
    val pal = LocalPalette.current
    val clip = q.clip ?: return
    val on = sound?.isPlaying == true
    Column(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(pal.accentSoft).padding(8.dp),
    ) {
        Row(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable(role = Role.Button) { onPlay(clip) }.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Box(Modifier.size(52.dp).clip(CircleShape).background(pal.accent), contentAlignment = Alignment.Center) {
                if (on) Equalizer(pal.surface)
                else Icon(Icons.Filled.PlayArrow, contentDescription = null, tint = pal.surface, modifier = Modifier.size(30.dp))
            }
            Text(
                if (on) "يُقرأ الآن، اضغط للإيقاف" else "اسمع المقطع، ثم اختر الجواب",
                fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, lineHeight = 24.sp, color = pal.ink,
                modifier = Modifier.weight(1f),
            )
        }
        if (reading) {
            Text(
                q.said, fontFamily = Fonts.naskh, fontSize = 18.sp, lineHeight = 35.sp, color = pal.ink,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
            )
        } else {
            Text(
                "لا أستطيع الاستماع الآن، أرني النص", fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = pal.accent,
                modifier = Modifier.clip(RoundedCornerShape(10.dp)).clickable(role = Role.Button, onClick = onRead)
                    .padding(horizontal = 8.dp, vertical = 12.dp),
            )
        }
    }
}

// ------------------------------------------------------------------ put in order

/** The steps, tapped one after the other: each joins the list at its place; one tapped too soon shakes its head. */
@Composable
private fun OrderBody(q: Question, started: Started, modifier: Modifier, onDone: (Boolean) -> Unit) {
    val haptics = LocalHapticFeedback.current
    val n = q.steps.size
    var placed by remember { mutableIntStateOf(started.placed) }       // steps 0 until placed are in their place
    var slips by remember { mutableIntStateOf(0) }
    var slipped by remember { mutableIntStateOf(-1) }
    val rows = List(placed) { it } + q.shuffle.filter { it >= placed }
    LazyColumn(modifier, contentPadding = BodyPadding, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item(key = "question") { Heading(q.prompt, "اضغطها بالترتيب، من الأول إلى الأخير") }
        items(rows, key = { it }) { i ->
            Step(q.steps[i], if (i < placed) i + 1 else 0, if (slipped == i) slips else 0, Modifier.animateItem()) {
                when {
                    i < placed -> {}
                    i == placed -> {
                        placed = if (placed >= n - 2) n else placed + 1       // the last one left falls into place
                        if (placed == n) onDone(slips <= q.slips) else haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    }
                    else -> {
                        slips++
                        slipped = i
                    }
                }
            }
        }
    }
}

@Composable
private fun Step(text: String, number: Int, shake: Int, modifier: Modifier, onClick: () -> Unit) {
    val pal = LocalPalette.current
    val x = shaken(shake)
    val inPlace = number > 0
    val bg by animateColorAsState(if (inPlace) pal.okSoft else pal.surface, tween(200), label = "stepBg")
    Row(
        modifier.fillMaxWidth().graphicsLayer { translationX = x.value.dp.toPx() }
            .clip(RoundedCornerShape(12.dp)).background(bg)
            .border(1.dp, if (inPlace) pal.ok else if (x.isRunning) pal.warn else pal.line, RoundedCornerShape(12.dp))
            .clickable(enabled = !inPlace, role = Role.Button, onClick = onClick)
            .semantics { if (inPlace) stateDescription = "في مكانها، رقم $number" }
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Badge(number)
        Text(text, fontFamily = Fonts.naskh, fontSize = 17.sp, lineHeight = 31.sp, color = pal.ink, modifier = Modifier.weight(1f))
    }
}

/** The place a step took, or an empty ring while it waits. */
@Composable
private fun Badge(number: Int) {
    val pal = LocalPalette.current
    Box(
        Modifier.size(28.dp).clip(CircleShape).background(if (number > 0) pal.ok else Color.Transparent)
            .border(1.5.dp, if (number > 0) pal.ok else pal.line, CircleShape),
        contentAlignment = Alignment.Center,
    ) { if (number > 0) Text("$number", fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = pal.surface) }
}

/** A short shake of the head each time [times] grows, in dp from the resting place. */
@Composable
private fun shaken(times: Int): Animatable<Float, *> {
    val x = remember { Animatable(0f) }
    LaunchedEffect(times) {
        if (times > 0) {
            for (to in listOf(9f, -8f, 5f, -3f, 0f)) x.animateTo(to, tween(65))
        }
    }
    return x
}

// ------------------------------------------------------------------ match words and meanings

@Composable
private fun MatchBody(q: Question, started: Started, modifier: Modifier, onDone: (Boolean) -> Unit) {
    val haptics = LocalHapticFeedback.current
    var word by remember { mutableIntStateOf(started.word) }
    var meaning by remember { mutableIntStateOf(-1) }
    var matched by remember { mutableStateOf(started.matched) }          // in the order they were found
    var slips by remember { mutableIntStateOf(0) }
    var slipped by remember { mutableStateOf(-1 to -1) }
    fun check() {
        if (word < 0 || meaning < 0) return
        if (word == meaning) {
            matched = matched + word
            if (matched.size == q.pairs.size) onDone(slips <= q.slips) else haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
        } else {
            slips++
            slipped = word to meaning
        }
        word = -1
        meaning = -1
    }
    LazyColumn(modifier, contentPadding = BodyPadding, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item { Heading("صِل الكلمة بمعناها", "اضغط كلمة ثم معناها") }
        items(q.pairs.size) { w ->
            val m = q.shuffle[w]
            Row(Modifier.fillMaxWidth().height(IntrinsicSize.Min), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MatchTile(
                    q.pairs[w].first, matched.indexOf(w) + 1, word == w, if (slipped.first == w) slips else 0, bold = true,
                    modifier = Modifier.weight(0.42f).fillMaxHeight(),
                ) { word = if (word == w) -1 else w; check() }
                MatchTile(
                    q.pairs[m].second, matched.indexOf(m) + 1, meaning == m, if (slipped.second == m) slips else 0, bold = false,
                    modifier = Modifier.weight(0.58f).fillMaxHeight(),
                ) { meaning = if (meaning == m) -1 else m; check() }
            }
        }
    }
}

/** A word or a meaning; once matched, both carry the same number. */
@Composable
private fun MatchTile(text: String, number: Int, picked: Boolean, shake: Int, bold: Boolean, modifier: Modifier, onClick: () -> Unit) {
    val pal = LocalPalette.current
    val x = shaken(shake)
    val found = number > 0
    val edge = when {
        found -> pal.ok
        picked -> pal.accent
        x.isRunning -> pal.warn
        else -> pal.line
    }
    Row(
        modifier.heightIn(min = 58.dp).graphicsLayer { translationX = x.value.dp.toPx() }
            .clip(RoundedCornerShape(12.dp)).background(if (found) pal.okSoft else if (picked) pal.accentSoft else pal.surface)
            .border(if (found || picked) 1.5.dp else 1.dp, edge, RoundedCornerShape(12.dp))
            .clickable(enabled = !found, role = Role.Button, onClick = onClick)
            .semantics { if (found) stateDescription = "موصولة، رقم $number" else if (picked) stateDescription = "مختارة" }
            .padding(horizontal = 10.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Text(
            text, fontFamily = Fonts.naskh, fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
            fontSize = if (bold) 18.sp else 16.sp, lineHeight = 29.sp, color = pal.ink, textAlign = TextAlign.Center,
            modifier = Modifier.weight(1f),
        )
        if (found) Text("$number", fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = pal.ok)
    }
}

// ------------------------------------------------------------------ after the answer

@Composable
private fun Verdict(q: Question, right: Boolean, last: Boolean, cardTitle: String, returns: Boolean, onNext: () -> Unit, onCard: () -> Unit) {
    val pal = LocalPalette.current
    val tone = if (right) pal.ok else pal.warn
    Column(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
            .background(if (right) pal.okSoft else pal.warnSoft).padding(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            when {
                right -> "أحسنت!"
                returns && q.spec.main != null -> "لا بأس، ستعود إليك غدًا"
                else -> "لا بأس، تأمّلها مرة أخرى"
            },
            fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 18.sp, lineHeight = 30.sp, color = tone,
            modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
        )
        if (q.explain.isNotEmpty()) {
            Text(
                q.explain, fontFamily = Fonts.naskh, fontSize = 16.sp, lineHeight = 30.sp, color = pal.ink,
                modifier = Modifier.heightIn(max = 180.dp).verticalScroll(rememberScrollState()),
            )
        }
        if (cardTitle.isNotEmpty()) {
            Text(
                "اقرأ البطاقة: $cardTitle", fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, lineHeight = 24.sp,
                color = pal.accent,
                modifier = Modifier.clip(RoundedCornerShape(10.dp)).clickable(role = Role.Button, onClick = onCard).padding(vertical = 10.dp),
            )
        }
        WideButton(if (last) "انظر نتيجتك" else "التالي", tone, onClick = onNext)
    }
}

@Composable
internal fun WideButton(text: String, color: Color, modifier: Modifier = Modifier, filled: Boolean = true, onClick: () -> Unit) {
    val pal = LocalPalette.current
    Box(
        modifier.fillMaxWidth().heightIn(min = 52.dp).clip(RoundedCornerShape(14.dp))
            .background(if (filled) color else Color.Transparent).border(1.5.dp, color, RoundedCornerShape(14.dp))
            .clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) { Text(text, fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, color = if (filled) pal.surface else color) }
}

// ------------------------------------------------------------------ the end of the round

/** The result: the lamps catch one after the other when [fresh], then the points, the streak and what comes back. */
@Composable
internal fun RoundEnd(
    round: RoundState, streak: Int, rested: Boolean, missed: List<Pair<String, String>>, more: Boolean, fresh: Boolean,
    confetti: ConfettiState?, onCard: (String) -> Unit, onAgain: () -> Unit, onClose: () -> Unit,
) {
    val pal = LocalPalette.current
    val count = round.specs.size
    val all = round.right == count
    var lit by remember { mutableIntStateOf(if (fresh) 0 else count) }
    var center by remember { mutableStateOf(Offset.Zero) }
    LaunchedEffect(Unit) {
        while (lit < count) {
            delay(260)
            lit++
        }
        if (fresh && all) {
            delay(350)
            confetti?.burst(center, listOf(Color(0xFFFFD36B), Color(0xFFF2C568), pal.ok, pal.accent), 70)
        }
    }
    Column(Modifier.fillMaxSize().background(pal.bg)) {
        LazyColumn(Modifier.weight(1f).fillMaxWidth(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item {
                Column(
                    Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)).background(RoundNight)
                        .onGloballyPositioned { center = it.boundsInRoot().center }.padding(bottom = 22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Lamps(round.results.take(lit), count, Modifier.height(120.dp))
                    Text(
                        when {
                            all -> "أضأتها كلها، ما شاء الله!"
                            round.right == 0 -> "جولة للتعلّم"
                            else -> "أضأت ${round.right} من $count"
                        },
                        fontFamily = Fonts.kufi, fontWeight = FontWeight.Bold, fontSize = 25.sp, lineHeight = 42.sp, color = RoundInk,
                        textAlign = TextAlign.Center, modifier = Modifier.padding(horizontal = 16.dp),
                    )
                    Text(
                        when {
                            all -> "نوّر الله قلبك بالعلم"
                            missed.isEmpty() -> "بارك الله فيك"
                            round.right * 2 > count -> "بارك الله فيك، وما أخطأت فيه يعود غدًا"
                            else -> "لا بأس، ما أخطأت فيه يعود إليك حتى تتقنه"
                        },
                        fontFamily = Fonts.ui, fontSize = 15.sp, lineHeight = 25.sp, color = RoundMuted,
                        textAlign = TextAlign.Center, modifier = Modifier.padding(horizontal = 16.dp),
                    )
                }
            }
            item {
                Column(Modifier.fillMaxWidth().padding(horizontal = 4.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        (if (round.points > 0) "كسبت ${pointsText(round.points)}، " else "") +
                            if (streak <= 1) "وهذا أول يوم في سلسلتك." else "وسلسلتك ${daysText(streak)}.",
                        fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 27.sp, color = pal.ink,
                    )
                    if (rested) {
                        Text(
                            "لك يوم راحة كل أسبوع، وكان أمس، فبقيت سلسلتك.",
                            fontFamily = Fonts.ui, fontSize = 14.sp, lineHeight = 24.sp, color = pal.muted,
                        )
                    }
                }
            }
            if (missed.isNotEmpty()) {
                item {
                    Text(
                        "تعود إليك غدًا", fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 17.sp, lineHeight = 28.sp,
                        color = pal.ink, modifier = Modifier.padding(start = 4.dp, end = 4.dp, top = 8.dp),
                    )
                }
                items(missed, key = { it.first }) { (id, title) -> MissedRow(title) { onCard(id) } }
            }
        }
        Row(Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            if (more) WideButton("جولة أخرى", pal.accent, Modifier.weight(1f), filled = false, onClick = onAgain)
            WideButton("تم", pal.accent, Modifier.weight(1f), onClick = onClose)
        }
    }
}

/** A card whose question was missed, to read again. */
@Composable
internal fun MissedRow(title: String, onClick: () -> Unit) {
    val pal = LocalPalette.current
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(pal.surface).border(1.dp, pal.line, RoundedCornerShape(12.dp))
            .clickable(role = Role.Button, onClick = onClick).padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            title, fontFamily = Fonts.kufi, fontWeight = FontWeight.Medium, fontSize = 15.sp, lineHeight = 26.sp, color = pal.ink,
            modifier = Modifier.weight(1f),
        )
        Text("اقرأها", fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = pal.accent)
    }
}

private fun daysText(n: Int): String = when {
    n == 1 -> "يوم واحد"
    n == 2 -> "يومان"
    n % 100 in 3..10 -> "$n أيام"
    else -> "$n يومًا"
}

private fun pointsText(n: Int): String = if (n % 100 in 3..10) "$n نقاط" else "$n نقطة"
