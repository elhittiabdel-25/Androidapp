package app.usulcards.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.usulcards.data.ContentRepo
import app.usulcards.data.ProgressStore
import app.usulcards.data.Rounds
import kotlin.math.min
import kotlin.math.sin

/** The night the lamps hang in, the same in both themes: a lamp only glows in the dark. */
internal val RoundNight = Brush.verticalGradient(listOf(Color(0xFF0E1A3C), Color(0xFF1E3371)))
internal val RoundInk = Color(0xFFF6F2E4)
internal val RoundMuted = Color(0xFFC3CEE8)
private val LampGold = Color(0xFFF2C568)
private val Flame = Color(0xFFFFD36B)
private val Ember = Color(0xFFFF9A2E)

/**
 * «جولة اليوم» on the home screen: the cards still needed before the first round, a round ready or under way, or the
 * day's result. It never counts the cards that wait: a backlog is no invitation.
 */
@Composable
internal fun RoundCard(repo: ContentRepo, progress: ProgressStore, onPlay: () -> Unit, onLearn: () -> Unit) {
    val round = progress.round
    val known = remember(progress.learned) { progress.known(repo).size }
    val finished = progress.roundsToday()
    val more = remember(progress.learned, round, progress.today) { finished > 0 && progress.moreDue(repo) }
    val underWay = round?.takeIf { !it.done && it.at > 0 && progress.today - it.day in 0L..1L }
    val size = Rounds.SIZE
    when {
        known < Rounds.UNLOCK -> RoundCardView(
            List(known) { true },
            if (known == 0) "أتقن ${Rounds.UNLOCK} بطاقات تُفتح لك أول جولة: $size أسئلة قصيرة"
            else "أتقنت $known من ${Rounds.UNLOCK}، وبعدها تُفتح أول جولة",
            button = if (known == 0) "ابدأ ببطاقة" else "تعلّم بطاقة", onClick = onLearn,
        )
        underWay != null -> RoundCardView(
            underWay.results,
            when (val left = underWay.specs.size - underWay.at) {
                1 -> "بقي لك سؤال واحد"
                2 -> "بقي لك سؤالان"
                else -> "بقي لك $left أسئلة"
            },
            button = "تابع", onClick = onPlay,
        )
        finished > 0 -> {
            val score = progress.roundScore()
            val results = round?.takeIf { it.done && it.daily && it.day == progress.today }?.results ?: List(size) { it < score }
            RoundCardView(
                results, "أضأت $score من $size اليوم" + if (more) "" else "، وموعدنا غدًا",
                button = if (more) "جولة أخرى" else null, onClick = onPlay,
            )
        }
        else -> RoundCardView(
            emptyList(), "$size أسئلة من بطاقاتك، نحو دقيقتين",
            note = if (progress.rested) "أمس يوم راحتك الأسبوعي، وسلسلتك باقية" else "", button = "ابدأ", onClick = onPlay,
        )
    }
}

/** The card itself, from plain values (also used by its previews). */
@Composable
internal fun RoundCardView(results: List<Boolean>, line: String, note: String = "", button: String?, onClick: () -> Unit) {
    Column(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)).background(RoundNight)
            .clickable(enabled = button != null, role = Role.Button, onClick = onClick)
            .padding(bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Lamps(results, Rounds.SIZE, Modifier.height(76.dp))
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text("جولة اليوم", fontFamily = Fonts.kufi, fontWeight = FontWeight.Bold, fontSize = 21.sp, lineHeight = 33.sp, color = RoundInk)
                Text(line, fontFamily = Fonts.ui, fontSize = 13.sp, lineHeight = 21.sp, color = RoundMuted)
                if (note.isNotEmpty()) Text(note, fontFamily = Fonts.ui, fontSize = 13.sp, lineHeight = 21.sp, color = LampGold)
            }
            if (button != null) {
                Text(
                    button, fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, color = Color(0xFF17224A),
                    modifier = Modifier.clip(RoundedCornerShape(12.dp)).background(LampGold).padding(horizontal = 18.dp, vertical = 11.dp),
                )
            }
        }
    }
}

/**
 * The round's lamps on their string, from the right: one catches for each right answer, a missed one keeps an ember.
 * [current] is the question being asked, whose lamp is a little brighter.
 */
@Composable
internal fun Lamps(results: List<Boolean>, count: Int, modifier: Modifier = Modifier, current: Int = -1) {
    val lit = List(count) { i ->
        animateFloatAsState(if (results.getOrNull(i) == true) 1f else 0f, spring(dampingRatio = 0.55f, stiffness = 110f), label = "lamp")
    }
    val said = "أضأت ${results.count { it }} من $count"
    Canvas(modifier.fillMaxWidth().semantics { contentDescription = said }) {
        lampString(count, { lit[it].value }, missed = { results.getOrNull(it) == false }, current)
    }
}

/** The string of lamps over a few still stars; [lit] is how far each one has caught, 0 to 1. */
internal fun DrawScope.lampString(count: Int, lit: (Int) -> Float, missed: (Int) -> Boolean, current: Int) {
    val w = size.width
    val h = size.height
    val hair = h / 84f
    for (k in 0 until 16) {
        val star = Offset((k * 73 + 29) % 100 / 100f * w, (k * 41 + 13) % 100 / 100f * h)
        drawCircle(Color.White.copy(alpha = 0.12f + k % 3 * 0.10f), (0.5f + k % 2 * 0.3f) * hair, star)
    }
    fun string(x: Float): Float = h * (0.05f + 0.44f * (x / w) * (1f - x / w))
    val wire = Path().apply {
        moveTo(0f, string(0f))
        for (s in 1..32) lineTo(w * s / 32f, string(w * s / 32f))
    }
    drawPath(wire, RoundMuted.copy(alpha = 0.5f), style = Stroke(1.2f * hair))
    val tall = min(h * 0.80f, w / count * 1.25f)
    for (i in 0 until count) {
        val x = w - (i + 0.5f) * w / count
        lamp(Offset(x, string(x)), tall, lit(i), missed(i), now = i == current)
    }
}

/** One lamp hanging from [hook], [tall] high: its glass fills with light as [lit] goes from 0 to 1. */
private fun DrawScope.lamp(hook: Offset, tall: Float, lit: Float, missed: Boolean, now: Boolean) {
    val on = lit.coerceIn(0f, 1f)
    val half = tall * 0.31f
    val x = hook.x
    fun y(t: Float) = hook.y + tall * t
    rotate(sin(lit * 9.42f) * (1f - lit) * 16f, hook) {        // it rocks a little as it catches
        val heart = Offset(x, y(0.60f))
        if (on > 0f) {
            // orange, not yellow: over the blue night a yellow glow turns grey
            for ((reach, strength) in listOf(0.78f to 0.30f, 0.46f to 0.45f)) {
                val r = tall * reach * (0.7f + 0.3f * lit.coerceAtLeast(0f))
                drawCircle(Brush.radialGradient(listOf(Ember.copy(alpha = strength * on), Ember.copy(alpha = 0f)), heart, r), r, heart)
            }
        }
        val metal = lerp(if (now) RoundInk else RoundMuted.copy(alpha = if (missed) 0.5f else 0.8f), Color(0xFFE8B557), on)
        val thin = tall * 0.022f
        drawLine(metal, hook, Offset(x, y(0.09f)), thin)
        drawCircle(metal, tall * 0.038f, Offset(x, y(0.128f)), style = Stroke(thin))
        val cap = Path().apply {
            moveTo(x - half * 0.58f, y(0.31f))
            quadraticTo(x - half * 0.44f, y(0.20f), x, y(0.165f))
            quadraticTo(x + half * 0.44f, y(0.20f), x + half * 0.58f, y(0.31f))
            close()
        }
        drawPath(cap, metal)
        val glass = Path().apply {
            moveTo(x - half * 0.56f, y(0.33f))
            lineTo(x - half, y(0.57f))
            lineTo(x - half * 0.56f, y(0.87f))
            lineTo(x + half * 0.56f, y(0.87f))
            lineTo(x + half, y(0.57f))
            lineTo(x + half * 0.56f, y(0.33f))
            close()
        }
        drawPath(glass, Color.White.copy(alpha = if (now) 0.14f else 0.07f))
        if (on > 0f) {
            drawPath(glass, Brush.radialGradient(listOf(Color(0xFFFFF9E0), Flame, Color(0xFFE8983A)), heart, tall * 0.40f), alpha = on)
        }
        if (missed) {
            drawCircle(Color(0xFFD98B4A).copy(alpha = 0.30f), tall * 0.10f, Offset(x, y(0.74f)))
            drawCircle(Color(0xFFE59A56), tall * 0.035f, Offset(x, y(0.74f)))
        }
        for (side in listOf(-1f, 1f)) {
            val rib = Path().apply {
                moveTo(x + side * half * 0.20f, y(0.33f))
                lineTo(x + side * half * 0.36f, y(0.57f))
                lineTo(x + side * half * 0.20f, y(0.87f))
            }
            drawPath(rib, metal.copy(alpha = metal.alpha * 0.7f), style = Stroke(thin * 0.8f))
        }
        drawPath(glass, metal, style = Stroke(thin * 1.25f, cap = StrokeCap.Round, join = StrokeJoin.Round))
        drawRoundRect(metal, Offset(x - half * 0.70f, y(0.87f)), Size(half * 1.40f, tall * 0.055f), CornerRadius(tall * 0.02f))
        drawRoundRect(metal, Offset(x - half * 0.40f, y(0.925f)), Size(half * 0.80f, tall * 0.04f), CornerRadius(tall * 0.015f))
    }
}
