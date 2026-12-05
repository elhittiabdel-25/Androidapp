package app.usulcards.ui

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.drawText
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin

/*
 * Kit 86 (2026-11-04): v1.4, the Quran category (tafsir of al-Fatiha and Juz' 'Amma, the virtues of the Quran).
 * After the users' review: what a beat names is drawn as its word with a symbol (a glyph card), never as a row of
 * identical dots; a surah is announced by its header band, as in the mushaf; Allah is never drawn, only His names
 * as words, high in the picture.
 */

internal object Qn {
    val Night = Color(0xFF0B1424)
    val NightLow = Color(0xFF1C2B46)
    val Teal = Color(0xFF15393C)
    val TealLight = Color(0xFF2E6B66)
    val Parch = Color(0xFFF3E6C4)
    val ParchLow = Color(0xFFE2CC98)
    val Gold = Color(0xFFE8B84A)
    val GoldLight = Color(0xFFF6D88A)
    val Ink = Color(0xFF2A1E10)
    val Lapis = Color(0xFF2C4A86)
    val Rose = Color(0xFFC0566A)
    val Leaf = Color(0xFF5FA36E)
    val Soil = Color(0xFF6B4F35)
    val Back = Color(0xE6121A24)
    val Person = Color(0xFFEDE4D0)
    val DayTop = Color(0xFF8FC1E3)
    val DayLow = Color(0xFFF4E3C1)
    val Smoke = Color(0xFF2A2430)
    val Jade = Color(0xFF6FCB9A)
    val Ember = Color(0xFFE8794A)
}

/** [tl] drawn at [c], scaled down to fit [maxW] x [maxH]. */
internal fun DrawScope.qFit(tl: TextLayoutResult?, c: Offset, maxW: Float, maxH: Float, color: Color, alpha: Float, glow: Color? = null) {
    if (tl == null || alpha <= 0.01f) return
    val sc = min(1f, min(maxW / max(1f, tl.size.width.toFloat()), maxH / max(1f, tl.size.height.toFloat())))
    if (glow != null) softGlow(c, tl.size.width * sc * 0.6f, glow, 0.4f * alpha)
    bigText(tl, c, sc, color, alpha)
}

/** A verse-end rosette: a gold eight-pointed star round a teal disc. */
internal fun DrawScope.qRosette(c: Offset, r: Float, alpha: Float, fill: Color = Qn.Teal) {
    if (alpha <= 0.01f) return
    drawPath(starPath(c, r), Qn.Gold, alpha = alpha)
    drawCircle(fill, r * 0.62f, c, alpha = alpha)
    drawCircle(Qn.GoldLight, r * 0.62f, c, alpha = alpha, style = Stroke(r * 0.08f))
}

/** A surah's header band, as in the mushaf: teal with gold rules and pointed ends, the name in a cartouche. */
internal fun DrawScope.qPlate(c: Offset, wd: Float, name: TextLayoutResult?, alpha: Float) {
    if (alpha <= 0.01f) return
    val ht = wd * 0.2f
    val band = Path().apply {
        moveTo(c.x - wd / 2f, c.y); lineTo(c.x - wd / 2f + ht * 0.5f, c.y - ht / 2f); lineTo(c.x + wd / 2f - ht * 0.5f, c.y - ht / 2f)
        lineTo(c.x + wd / 2f, c.y); lineTo(c.x + wd / 2f - ht * 0.5f, c.y + ht / 2f); lineTo(c.x - wd / 2f + ht * 0.5f, c.y + ht / 2f); close()
    }
    drawPath(band, Qn.Teal, alpha = alpha)
    drawPath(band, Qn.Gold, alpha = alpha, style = Stroke(max(1.2f * density, wd * 0.008f)))
    for (s in listOf(-1f, 1f)) {
        drawLine(Qn.Gold, Offset(c.x - wd / 2f + ht * 0.62f, c.y + s * ht * 0.36f), Offset(c.x + wd / 2f - ht * 0.62f, c.y + s * ht * 0.36f), max(0.8f * density, wd * 0.004f), alpha = alpha * 0.7f)
        qRosette(Offset(c.x + s * wd * 0.37f, c.y), ht * 0.3f, alpha)
    }
    val cw = wd * 0.58f
    val ch = ht * 0.74f
    drawRoundRect(Qn.Parch, Offset(c.x - cw / 2f, c.y - ch / 2f), Size(cw, ch), CornerRadius(ch / 2f), alpha = alpha)
    drawRoundRect(Qn.Gold, Offset(c.x - cw / 2f, c.y - ch / 2f), Size(cw, ch), CornerRadius(ch / 2f), alpha = alpha, style = Stroke(max(1f * density, wd * 0.005f)))
    qFit(name, c, cw * 0.9f, ch * 1.25f, Qn.Ink, alpha)
}

/**
 * A word with its symbol: a small dark card, the symbol above the word. It rises into place as [alpha] grows.
 * [icon] draws the symbol at a centre with a size and an alpha.
 */
internal fun DrawScope.glyphCard(c: Offset, s: Float, tl: TextLayoutResult?, alpha: Float, rim: Color = Qn.Gold, lit: Float = 0f, icon: DrawScope.(Offset, Float, Float) -> Unit) {
    if (alpha <= 0.01f) return
    val a = alpha.coerceIn(0f, 1f)
    val rise = (1f - easeOut(a)) * 10f * density
    val tw = (tl?.size?.width ?: 0).toFloat()
    val th = (tl?.size?.height ?: 0).toFloat()
    val cw = max(s, tw + 12f * density)
    val ch = s * 0.92f + th + 6f * density
    val o = Offset(c.x - cw / 2f, c.y - ch / 2f + rise)
    val cr = CornerRadius(8f * density)
    if (lit > 0f) softGlow(c, cw * 0.9f, rim, 0.45f * lit * a)
    drawRoundRect(Color.Black, o + Offset(0f, 3f * density), Size(cw, ch), cr, alpha = 0.25f * a)
    drawRoundRect(Qn.Back, o, Size(cw, ch), cr, alpha = a)
    drawRoundRect(rim, o, Size(cw, ch), cr, alpha = a * (0.6f + 0.4f * lit), style = Stroke(1.3f * density))
    // the symbol fills most of the card: a small one reads as a dot (the review of 2026-11-04)
    icon(Offset(c.x, o.y + s * 0.47f), s * 0.8f, a)
    if (tl != null) drawText(tl, color = ArtInk.Ivory, topLeft = Offset(c.x - tw / 2f, o.y + s * 0.9f), alpha = a)
}

/** A simple symbol by name, about [s] across, centred at [c]. */
internal fun DrawScope.qIcon(name: String, c: Offset, s: Float, color: Color, alpha: Float, t: Float = 0f) {
    if (alpha <= 0.01f) return
    val sw = max(1.4f * density, s * 0.08f)
    when (name) {
        "sprout" -> {
            drawLine(Qn.Soil, c + Offset(-s * 0.45f, s * 0.42f), c + Offset(s * 0.45f, s * 0.42f), sw, StrokeCap.Round, alpha = alpha)
            drawLine(Qn.Leaf, c + Offset(0f, s * 0.42f), c + Offset(0f, -s * 0.15f), sw, StrokeCap.Round, alpha = alpha)
            for (k in listOf(-1f, 1f)) drawOval(Qn.Leaf, Offset(c.x + (if (k < 0) -s * 0.42f else 0f), c.y - s * 0.32f + (if (k < 0) s * 0.1f else 0f)), Size(s * 0.42f, s * 0.2f), alpha = alpha)
        }
        "wheat" -> {
            drawLine(Qn.GoldLight, c + Offset(0f, s * 0.48f), c + Offset(0f, -s * 0.45f), sw * 0.8f, StrokeCap.Round, alpha = alpha)
            for (k in 0 until 4) for (side in listOf(-1f, 1f)) {
                val y = c.y - s * 0.38f + k * s * 0.17f
                drawOval(Qn.Gold, Offset(c.x + (if (side < 0) -s * 0.2f else s * 0.02f), y), Size(s * 0.18f, s * 0.1f), alpha = alpha)
            }
        }
        "nest" -> {
            drawArc(Qn.Soil, 0f, 180f, true, Offset(c.x - s * 0.42f, c.y), Size(s * 0.84f, s * 0.4f), alpha = alpha)
            drawOval(Qn.Parch, Offset(c.x - s * 0.2f, c.y - s * 0.08f), Size(s * 0.18f, s * 0.22f), alpha = alpha)
            drawOval(Qn.Parch, Offset(c.x + s * 0.02f, c.y - s * 0.06f), Size(s * 0.18f, s * 0.22f), alpha = alpha)
            drawLine(color, c + Offset(-s * 0.45f, -s * 0.45f), c + Offset(-s * 0.08f, -s * 0.2f), sw, StrokeCap.Round, alpha = alpha)
            arrowHead(c + Offset(-s * 0.06f, -s * 0.18f), Offset(1f, 0.7f), s * 0.16f, color, sw, alpha)
        }
        "heart" -> heart12(c, s * 0.9f, Qn.Rose, alpha, fill = true)
        "book" -> openBook21(c + Offset(0f, -s * 0.12f), s * 1.1f, Qn.Parch, Qn.Ink, alpha)
        "coin" -> {
            coin12(c + Offset(s * 0.14f, -s * 0.06f), s * 0.3f, alpha)
            coin12(c + Offset(-s * 0.14f, s * 0.1f), s * 0.3f, alpha)
        }
        "eye" -> eye73(c, s, color, alpha)
        "ear" -> ear73(c, s, color, alpha)
        "lips", "speech" -> speech153(c, s * 0.9f, V153.Wave, alpha, t, -1f)
        "oath" -> oathHand153(c, s, color, alpha)
        "dua" -> dua153(c, s, color, alpha, t)
        "grave" -> grave153(c, s * 0.5f, alpha)
        "sack" -> sack153(c, s, alpha)
        "dates" -> dates153(c, s, alpha)
        "lawbook" -> lawBook153(c, s, alpha)
        "hands" -> hands12(c + Offset(0f, -s * 0.05f), s, color, alpha)
        "sun" -> sun12(c, s * 0.26f, alpha)
        "moon" -> crescent12(c, s * 0.4f, Qn.GoldLight, Qn.Back, alpha)
        "star" -> drawPath(starPath(c, s * 0.45f), color, alpha = alpha)
        "cloud" -> cloud38(c, s * 0.3f, color, alpha)
        "drop" -> fqDrop(c + Offset(0f, s * 0.15f), s * 0.24f, Fq.Water, alpha)
        "flame" -> qFlame(c + Offset(0f, s * 0.45f), s * 0.9f, Qn.Ember, alpha, t)
        "scale" -> balance12(c + Offset(0f, s * 0.45f), s * 0.9f, 0f, color, alpha)
        "hourglass" -> hourglass73(c, s * 0.95f, 0.5f, Qn.Gold, alpha)
        "scroll" -> scroll14(c, s * 0.95f, s * 0.7f, 1f, alpha)
        "key" -> key21(c, s * 0.75f, color, alpha)
        "lock" -> padlock21(c, s * 0.55f, color, 0f, alpha)
        "check" -> checkMark(c, s * 0.38f, Qn.Jade, sw * 1.3f, alpha)
        "cross" -> crossMark(c, s * 0.32f, Qn.Rose, sw * 1.3f, alpha)
        "mat" -> {
            drawRoundRect(Qn.Rose, Offset(c.x - s * 0.28f, c.y - s * 0.45f), Size(s * 0.56f, s * 0.9f), CornerRadius(s * 0.04f), alpha = alpha)
            drawPath(archPath26(c.x, c.y - s * 0.36f, c.y - s * 0.02f, s * 0.15f), Qn.GoldLight, alpha = alpha * 0.9f)
            drawLine(Qn.GoldLight, c + Offset(-s * 0.2f, s * 0.3f), c + Offset(s * 0.2f, s * 0.3f), sw * 0.7f, alpha = alpha)
        }
        "crescent" -> crescent12(c, s * 0.38f, Qn.GoldLight, Qn.Back, alpha)
        "people" -> for (k in -1..1) {
            val p = c + Offset(k * s * 0.3f, if (k == 0) -s * 0.04f else s * 0.06f)
            drawCircle(color, s * 0.11f, p + Offset(0f, -s * 0.16f), alpha = alpha)
            drawArc(color, 180f, 180f, true, Offset(p.x - s * 0.16f, p.y - s * 0.02f), Size(s * 0.32f, s * 0.36f), alpha = alpha)
        }
        "tree" -> tree86(c, s, alpha)
        "house" -> house86(c, s, color, alpha)
        "kaaba" -> kaaba29(c + Offset(0f, s * 0.4f), s * 0.8f, alpha)
        "light" -> {
            softGlow(c, s * 0.8f, Qn.GoldLight, 0.7f * alpha)
            drawCircle(Color(0xFFFFF4D2), s * 0.2f, c, alpha = alpha)
            for (k in 0 until 8) {
                val an = k * PI.toFloat() / 4f + t * 0.2f
                drawLine(Qn.GoldLight, c + Offset(cos(an), sin(an)) * (s * 0.28f), c + Offset(cos(an), sin(an)) * (s * 0.46f), sw * 0.7f, StrokeCap.Round, alpha = alpha * 0.8f)
            }
        }
        "chain" -> chain72(c + Offset(-s * 0.45f, 0f), c + Offset(s * 0.45f, 0f), s * 0.22f, color, alpha)
        "cup" -> cup12(c + Offset(0f, s * 0.4f), s * 0.8f, color, alpha, Color(0xFFF8F4EA))
        "mountain" -> {
            drawPath(Path().apply { moveTo(c.x - s * 0.5f, c.y + s * 0.4f); lineTo(c.x - s * 0.1f, c.y - s * 0.4f); lineTo(c.x + s * 0.1f, c.y - s * 0.05f); lineTo(c.x + s * 0.22f, c.y - s * 0.22f); lineTo(c.x + s * 0.5f, c.y + s * 0.4f); close() }, color, alpha = alpha)
            // the shaded face, the light ridge and a cap of snow (owner, 2026-12-05)
            drawPath(Path().apply { moveTo(c.x - s * 0.1f, c.y - s * 0.4f); lineTo(c.x + s * 0.02f, c.y + s * 0.4f); lineTo(c.x + s * 0.5f, c.y + s * 0.4f); lineTo(c.x + s * 0.22f, c.y - s * 0.22f); lineTo(c.x + s * 0.1f, c.y - s * 0.05f); close() }, lerpColor(color, Color(0xFF15151C), 0.3f), alpha = alpha)
            drawPath(Path().apply { moveTo(c.x - s * 0.1f, c.y - s * 0.4f); lineTo(c.x - s * 0.2f, c.y - s * 0.2f); lineTo(c.x - s * 0.12f, c.y - s * 0.24f); lineTo(c.x - s * 0.06f, c.y - s * 0.18f); lineTo(c.x - s * 0.02f, c.y - s * 0.26f); close() }, Color(0xFFF4F1EA), alpha = alpha * 0.9f)
        }
        "pen" -> quill72(c + Offset(-s * 0.3f, s * 0.35f), s * 0.9f, color, alpha)
        "crown" -> {
            drawPath(Path().apply {
                moveTo(c.x - s * 0.4f, c.y + s * 0.25f); lineTo(c.x - s * 0.42f, c.y - s * 0.2f); lineTo(c.x - s * 0.2f, c.y + s * 0.02f)
                lineTo(c.x, c.y - s * 0.32f); lineTo(c.x + s * 0.2f, c.y + s * 0.02f); lineTo(c.x + s * 0.42f, c.y - s * 0.2f); lineTo(c.x + s * 0.4f, c.y + s * 0.25f); close()
            }, Qn.Gold, alpha = alpha)
            drawRect(Qn.Gold, Offset(c.x - s * 0.4f, c.y + s * 0.28f), Size(s * 0.8f, s * 0.1f), alpha = alpha)
            // a darker band, three gems and pearls on the points (owner, 2026-12-05)
            drawRect(lerpColor(Qn.Gold, Color(0xFF15151C), 0.3f), Offset(c.x - s * 0.4f, c.y + s * 0.18f), Size(s * 0.8f, s * 0.07f), alpha = alpha)
            for ((k, gem) in listOf(Color(0xFFB0302A), Color(0xFF2E6A8A), Color(0xFFB0302A)).withIndex()) drawCircle(gem, s * 0.045f, Offset(c.x + (k - 1) * s * 0.24f, c.y + s * 0.215f), alpha = alpha)
            for (px in listOf(-0.42f, 0f, 0.42f)) drawCircle(Color(0xFFF8F4EA), s * 0.04f, Offset(c.x + px * s, c.y + (if (px == 0f) -0.34f else -0.22f) * s), alpha = alpha)
        }
        "point" -> {   // a hand pointing: a fist and one finger
            drawCircle(color, s * 0.2f, c + Offset(s * 0.12f, s * 0.05f), alpha = alpha)
            drawLine(color, c + Offset(s * 0.0f, -s * 0.02f), c + Offset(-s * 0.42f, -s * 0.12f), s * 0.11f, StrokeCap.Round, alpha = alpha)
            drawLine(color, c + Offset(s * 0.3f, s * 0.12f), c + Offset(s * 0.46f, s * 0.32f), s * 0.16f, StrokeCap.Round, alpha = alpha)
        }
        "child" -> child12(c + Offset(0f, s * 0.45f), s * 0.85f, color, alpha)
        "bed" -> {   // one lying down: idleness
            drawRect(Qn.Soil, Offset(c.x - s * 0.45f, c.y + s * 0.1f), Size(s * 0.9f, s * 0.12f), alpha = alpha)
            drawCircle(color, s * 0.1f, c + Offset(-s * 0.32f, 0f), alpha = alpha)
            drawLine(color, c + Offset(-s * 0.2f, s * 0.04f), c + Offset(s * 0.38f, s * 0.04f), s * 0.12f, StrokeCap.Round, alpha = alpha)
        }
        else -> drawCircle(color, s * 0.3f, c, alpha = alpha)
    }
}

/** A flame standing on [base], [s] tall; it flickers with [t]. */
internal fun DrawScope.qFlame(base: Offset, s: Float, color: Color, alpha: Float, t: Float) {
    if (alpha <= 0.01f) return
    val wob = sin(t * 7f) * s * 0.05f
    for ((k, col) in listOf(color, Color(0xFFF6C35A)).withIndex()) {
        val f = 1f - k * 0.4f
        drawPath(Path().apply {
            moveTo(base.x, base.y)
            cubicTo(base.x - s * 0.34f * f, base.y - s * 0.1f, base.x - s * 0.24f * f, base.y - s * 0.55f * f, base.x + wob, base.y - s * f)
            cubicTo(base.x + s * 0.24f * f, base.y - s * 0.55f * f, base.x + s * 0.34f * f, base.y - s * 0.1f, base.x, base.y)
            close()
        }, col, alpha = alpha)
    }
}

/** A beam of light from [from] toward [to], [p] of the way. */
internal fun DrawScope.qBeam(from: Offset, to: Offset, p: Float, color: Color, alpha: Float, wd: Float) {
    if (alpha <= 0.01f || p <= 0.001f) return
    val end = from + (to - from) * p.coerceIn(0f, 1f)
    drawLine(color, from, end, wd * 3f, StrokeCap.Round, alpha = alpha * 0.14f)
    drawLine(color, from, end, wd, StrokeCap.Round, alpha = alpha * 0.85f)
}

/** A plant that grows from [base]: a stem [ht] tall, leaves, and a flower at [grow] near 1. */
internal fun DrawScope.qPlant(base: Offset, ht: Float, grow: Float, alpha: Float, t: Float = 0f) {
    if (alpha <= 0.01f) return
    val g = grow.coerceIn(0f, 1f)
    drawOval(Qn.Soil, Offset(base.x - ht * 0.06f, base.y - ht * 0.03f), Size(ht * 0.12f, ht * 0.07f), alpha = alpha)
    if (g <= 0.02f) return
    val sway = sin(t * 1.3f) * ht * 0.03f * g
    val top = base + Offset(sway, -ht * g)
    drawLine(Qn.Leaf, base, top, max(1.5f * density, ht * 0.045f), StrokeCap.Round, alpha = alpha)
    val leaves = (g * 4f).toInt().coerceAtMost(3)
    for (k in 0 until leaves) {
        val y = base.y - ht * g * (0.25f + 0.22f * k)
        val side = if (k % 2 == 0) -1f else 1f
        val lw = ht * 0.24f * seg(g, 0.2f + 0.2f * k, 0.5f + 0.2f * k)
        drawOval(Qn.Leaf, Offset(if (side < 0) base.x - lw + sway * 0.5f else base.x + sway * 0.5f, y - lw * 0.22f), Size(lw, lw * 0.44f), alpha = alpha)
    }
    val fl = seg(g, 0.75f, 1f)
    if (fl > 0f) {
        for (k in 0 until 5) {
            val an = k * 2f * PI.toFloat() / 5f
            drawCircle(Qn.Rose, ht * 0.06f * fl, top + Offset(cos(an), sin(an)) * (ht * 0.06f * fl), alpha = alpha)
        }
        drawCircle(Qn.GoldLight, ht * 0.04f * fl, top, alpha = alpha)
    }
}

/** A name plate: a dark rounded stone with a name on it (for a named person who is never drawn as a figure). */
internal fun DrawScope.qNamePlate(c: Offset, tl: TextLayoutResult?, alpha: Float, fill: Color = Color(0xFF3A3340), ink: Color = ArtInk.Ivory) {
    if (alpha <= 0.01f || tl == null) return
    val wd = tl.size.width + 18f * density
    val ht = tl.size.height + 12f * density
    drawRoundRect(fill, Offset(c.x - wd / 2f, c.y - ht / 2f), Size(wd, ht), CornerRadius(ht * 0.3f), alpha = alpha)
    drawRoundRect(Color(0xFF6A6070), Offset(c.x - wd / 2f, c.y - ht / 2f), Size(wd, ht), CornerRadius(ht * 0.3f), alpha = alpha, style = Stroke(1.2f * density))
    drawText(tl, color = ink, topLeft = Offset(c.x - tl.size.width / 2f, c.y - tl.size.height / 2f), alpha = alpha.coerceIn(0f, 1f))
}

/** A plain parchment page with ruled lines, [wd] wide, centred at [c]. */
internal fun DrawScope.qPage(c: Offset, wd: Float, ht: Float, alpha: Float, lines: Int = 7, frame: Boolean = true) {
    if (alpha <= 0.01f) return
    val o = Offset(c.x - wd / 2f, c.y - ht / 2f)
    drawRoundRect(Color.Black, o + Offset(3f * density, 4f * density), Size(wd, ht), CornerRadius(4f * density), alpha = 0.3f * alpha)
    drawRoundRect(Qn.Parch, o, Size(wd, ht), CornerRadius(4f * density), alpha = alpha)
    if (frame) drawRoundRect(Qn.Gold, o + Offset(wd * 0.04f, wd * 0.04f), Size(wd * 0.92f, ht - wd * 0.08f), CornerRadius(2f * density), alpha = alpha * 0.8f, style = Stroke(1.2f * density))
    for (k in 0 until lines) {
        val y = o.y + ht * (0.2f + 0.66f * k / max(1, lines - 1))
        drawLine(Qn.Ink, Offset(o.x + wd * 0.14f, y), Offset(o.x + wd * 0.86f, y), max(1f * density, wd * 0.012f), StrokeCap.Round, alpha = alpha * 0.4f)
    }
}

/** Shaytan as dark smoke (the codex): a winding chain of dark puffs from [from] toward [to], [p] of the way. */
internal fun DrawScope.qSmoke(from: Offset, to: Offset, p: Float, t: Float, alpha: Float, r: Float) {
    if (alpha <= 0.01f || p <= 0.01f) return
    val n = 14
    val d = to - from
    val len = kotlin.math.sqrt(d.x * d.x + d.y * d.y).coerceAtLeast(1f)
    val nrm = Offset(-d.y / len, d.x / len)
    for (k in 0 until n) {
        val u = k / (n - 1f) * p
        val wob = sin(u * 9f - t * 2.4f) * r * 1.4f
        val c = from + d * u + nrm * wob
        val rr = r * (1.25f - 0.6f * u)
        drawCircle(Qn.Smoke, rr * 1.5f, c, alpha = alpha * 0.25f)
        drawCircle(Color(0xFF17121C), rr, c, alpha = alpha * 0.75f)
    }
}


/**
 * A house in three-quarter view (owner, 2026-12-05: the flat box read as nothing): a front wall and a darker side
 * wall, a roof with eaves, an arched door, a lit window, brick lines and an outline. Same footprint as before.
 */
internal fun DrawScope.house86(c: Offset, s: Float, color: Color, alpha: Float) {
    if (alpha <= 0.01f) return
    val edge = lerpColor(color, Color(0xFF15151C), 0.5f)
    val side = lerpColor(color, Color(0xFF15151C), 0.28f)
    val roof = lerpColor(color, Color(0xFF7A3A2A), 0.55f)
    val l = c.x - s * 0.36f; val r = c.x + s * 0.2f; val d = s * 0.16f
    val top = c.y - s * 0.05f; val bot = c.y + s * 0.43f
    // side wall (to the right, receding)
    val sideWall = Path().apply { moveTo(r, top); lineTo(r + d, top - d * 0.45f); lineTo(r + d, bot - d * 0.45f); lineTo(r, bot); close() }
    drawPath(sideWall, side, alpha = alpha)
    // front wall
    drawRect(color, Offset(l, top), Size(r - l, bot - top), alpha = alpha)
    for (k in 1..3) drawLine(side, Offset(l, top + (bot - top) * k / 4f), Offset(r, top + (bot - top) * k / 4f), s * 0.008f, alpha = alpha * 0.35f)
    // roof: a gable over the front, its slope over the side
    val apex = Offset((l + r) / 2f, top - s * 0.3f)
    val roofFront = Path().apply { moveTo(l - s * 0.05f, top + s * 0.01f); lineTo(apex.x, apex.y); lineTo(r + s * 0.05f, top + s * 0.01f); close() }
    val roofSide = Path().apply { moveTo(apex.x, apex.y); lineTo(apex.x + d, apex.y - d * 0.45f); lineTo(r + d + s * 0.04f, top - d * 0.45f); lineTo(r + s * 0.05f, top + s * 0.01f); close() }
    drawPath(roofSide, lerpColor(roof, Color(0xFF15151C), 0.25f), alpha = alpha)
    drawPath(roofFront, roof, alpha = alpha)
    // arched door and a lit window
    val dw = s * 0.15f; val dx = c.x - s * 0.08f - dw / 2f
    drawPath(archPath26(dx + dw / 2f, bot - s * 0.26f, bot, dw / 2f), lerpColor(color, Color(0xFF2A1A12), 0.7f), alpha = alpha)
    drawCircle(Qn.GoldLight, s * 0.012f, Offset(dx + dw * 0.78f, bot - s * 0.12f), alpha = alpha)
    val wc = Offset(r - s * 0.11f, top + s * 0.13f)
    softGlow(wc, s * 0.12f, Qn.GoldLight, alpha * 0.35f)
    drawRect(Color(0xFFF3D98A), Offset(wc.x - s * 0.05f, wc.y - s * 0.05f), Size(s * 0.1f, s * 0.1f), alpha = alpha)
    drawLine(edge, Offset(wc.x, wc.y - s * 0.05f), Offset(wc.x, wc.y + s * 0.05f), s * 0.01f, alpha = alpha)
    drawLine(edge, Offset(wc.x - s * 0.05f, wc.y), Offset(wc.x + s * 0.05f, wc.y), s * 0.01f, alpha = alpha)
    // outline
    val st = Stroke(s * 0.012f)
    drawRect(edge, Offset(l, top), Size(r - l, bot - top), alpha = alpha * 0.6f, style = st)
    drawPath(sideWall, edge, alpha = alpha * 0.6f, style = st)
    drawPath(roofFront, edge, alpha = alpha * 0.6f, style = st)
    drawPath(roofSide, edge, alpha = alpha * 0.6f, style = st)
}


/** A tree: a tapering trunk with two branches and a canopy of overlapping clusters, lit from the left (2026-12-05). */
internal fun DrawScope.tree86(c: Offset, s: Float, alpha: Float) {
    if (alpha <= 0.01f) return
    val bark = Qn.Soil
    val base = c + Offset(0f, s * 0.48f)
    drawPath(Path().apply {
        moveTo(base.x - s * 0.06f, base.y); lineTo(c.x - s * 0.025f, c.y - s * 0.05f)
        lineTo(c.x + s * 0.025f, c.y - s * 0.05f); lineTo(base.x + s * 0.06f, base.y); close()
    }, bark, alpha = alpha)
    drawLine(bark, c + Offset(0f, s * 0.12f), c + Offset(-s * 0.16f, -s * 0.06f), s * 0.035f, StrokeCap.Round, alpha = alpha)
    drawLine(bark, c + Offset(0f, s * 0.06f), c + Offset(s * 0.15f, -s * 0.1f), s * 0.03f, StrokeCap.Round, alpha = alpha)
    val dark = lerpColor(Qn.Leaf, Color(0xFF15151C), 0.35f)
    val light = lerpColor(Qn.Leaf, Color.White, 0.2f)
    val blobs = listOf(Offset(-0.18f, -0.08f) to 0.17f, Offset(0.18f, -0.1f) to 0.17f, Offset(0f, -0.26f) to 0.2f,
        Offset(-0.1f, -0.36f) to 0.13f, Offset(0.12f, -0.34f) to 0.13f, Offset(0f, -0.06f) to 0.15f)
    for ((o, r) in blobs) drawCircle(dark, s * r, c + Offset(o.x * s + s * 0.02f, o.y * s + s * 0.03f), alpha = alpha)
    for ((o, r) in blobs) drawCircle(Qn.Leaf, s * r * 0.92f, c + Offset(o.x * s, o.y * s), alpha = alpha)
    for ((o, r) in blobs.take(4)) drawCircle(light, s * r * 0.45f, c + Offset(o.x * s - s * r * 0.3f, o.y * s - s * r * 0.3f), alpha = alpha * 0.6f)
}
