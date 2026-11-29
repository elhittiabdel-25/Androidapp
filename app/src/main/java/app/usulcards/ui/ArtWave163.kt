package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope

/*
 * Wave 163 (2026-11-29): «فقه السنة» of al-Sayyid Sabiq, dealings: pricing, hoarding, share-cropping, reviving dead
 * land, orchard contracts, pre-emption, deposits, usurpation, reward contracts and partnership. Kit 153 vocabulary only;
 * the Prophet ﷺ only his named light; companions roundels; ordinary people faceless; Allah never drawn.
 */

private val Box163 = Color(0xFFB08A5A)
private val Field163 = Color(0xFF7C9A4E)
private val Barren163 = Color(0xFFB49A6E)

private fun DrawScope.day163() = daySky12(Qn.DayTop, Qn.DayLow, size.height * 0.8f, Color(0xFFCBB48A))

/** A stack of [n] coins standing on [foot]. */
private fun DrawScope.coins163(foot: Offset, n: Int, s: Float, alpha: Float) {
    for (k in 0 until n) {
        val c = foot + Offset(0f, -s * 0.28f * k - s * 0.15f)
        drawOval(Qn.Gold, Offset(c.x - s * 0.5f, c.y - s * 0.15f), Size(s, s * 0.3f), alpha = alpha)
        drawOval(Color(0xFF9A7428), Offset(c.x - s * 0.5f, c.y - s * 0.15f), Size(s, s * 0.3f), alpha = alpha * 0.5f,
            style = androidx.compose.ui.graphics.drawscope.Stroke(s * 0.05f))
    }
}

/** A small chest (a deposit) centred on [c]. */
private fun DrawScope.chest163(c: Offset, s: Float, alpha: Float) {
    if (alpha <= 0.01f) return
    drawRect(Box163, Offset(c.x - s * 0.5f, c.y - s * 0.32f), Size(s, s * 0.64f), alpha = alpha)
    drawLine(Color(0xFF6B4F35), Offset(c.x - s * 0.5f, c.y - s * 0.1f), Offset(c.x + s * 0.5f, c.y - s * 0.1f), s * 0.06f, alpha = alpha)
    drawCircle(Qn.Gold, s * 0.07f, Offset(c.x, c.y), alpha = alpha)
}

/** A plot of land from [x0] to [x1] at the ground line [y]. */
private fun DrawScope.plot163(x0: Float, x1: Float, y: Float, color: Color, alpha: Float) {
    drawRect(color, Offset(x0, y), Size(x1 - x0, size.height * 0.08f), alpha = alpha)
}

/** A cat sitting, facing left, its feet at [foot]. */
private fun DrawScope.cat163(foot: Offset, s: Float, alpha: Float) {
    if (alpha <= 0.01f) return
    val col = Color(0xFF8A7A6A)
    drawOval(col, Offset(foot.x - s * 0.3f, foot.y - s * 0.55f), Size(s * 0.6f, s * 0.55f), alpha = alpha)
    val head = Offset(foot.x - s * 0.25f, foot.y - s * 0.65f)
    drawCircle(col, s * 0.2f, head, alpha = alpha)
    val ear = androidx.compose.ui.graphics.Path().apply {
        moveTo(head.x - s * 0.17f, head.y - s * 0.08f); lineTo(head.x - s * 0.12f, head.y - s * 0.3f); lineTo(head.x - s * 0.02f, head.y - s * 0.16f)
        moveTo(head.x + s * 0.02f, head.y - s * 0.16f); lineTo(head.x + s * 0.12f, head.y - s * 0.3f); lineTo(head.x + s * 0.17f, head.y - s * 0.08f)
    }
    drawPath(ear, col, alpha = alpha)
    drawLine(col, Offset(foot.x + s * 0.28f, foot.y - s * 0.1f), Offset(foot.x + s * 0.45f, foot.y - s * 0.45f), s * 0.08f, StrokeCap.Round, alpha = alpha)
}

/** A bird in flight (two strokes), facing left. */
private fun DrawScope.bird163(c: Offset, s: Float, alpha: Float, t: Float) {
    val flap = kotlin.math.sin(t * 9f) * s * 0.2f
    drawLine(Qn.Ink, c, c + Offset(-s * 0.5f, -s * 0.3f - flap), s * 0.12f, StrokeCap.Round, alpha = alpha)
    drawLine(Qn.Ink, c, c + Offset(s * 0.5f, -s * 0.3f - flap), s * 0.12f, StrokeCap.Round, alpha = alpha)
}

// ═════════════ fs-tasir ═════════════
internal fun DrawScope.fstasirScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fstasir", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { day163() },
        { p, f ->
            qIcon("scale", Offset(w * 0.5f, h * 0.5f), w * 0.16f, Qn.Gold, f, a.t)
            tagAt(a.tag("fstasir0", 0, 0), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            figure(Offset(w * 0.8f, h * 0.8f), h * 0.18f, Qn.Person, f)
            sack153(Offset(w * 0.68f, h * 0.74f), w * 0.06f, f)
            tagAt(a.tag("fstasir0", 0, 1), Offset(w * 0.78f, h * 0.9f), f * seg(p, 0.3f, 0.45f))
            figure(Offset(w * 0.2f, h * 0.8f), h * 0.18f, Qn.Person, f, face = 1f)
            coins163(Offset(w * 0.32f, h * 0.8f), 2, w * 0.05f, f)
            tagAt(a.tag("fstasir0", 0, 2), Offset(w * 0.24f, h * 0.9f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            val up = (seg(p, 0.05f, 0.35f) * 6f).toInt() + 1
            coins163(Offset(w * 0.25f, h * 0.8f), up, w * 0.06f, f)
            tagAt(a.tag("fstasir1", 0, 1), Offset(w * 0.25f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            sirajMunir(Offset(w * 0.65f, h * 0.62f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.65f, h * 0.72f))
            tagAt(a.tag("fstasir1", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
            qIcon("scale", Offset(w * 0.8f, h * 0.42f), w * 0.1f, Qn.Parch, f * seg(p, 0.6f, 0.75f), a.t)
            tagAt(a.tag("fstasir1", 0, 2), Offset(w * 0.8f, h * 0.9f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            figure(Offset(w * 0.7f, h * 0.8f), h * 0.18f, Qn.Person, f)
            for (k in 0 until 3) sack153(Offset(w * (0.36f + 0.1f * k), h * 0.74f), w * 0.06f, f)
            tagAt(a.tag("fstasir2", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            qIcon("lock", Offset(w * 0.46f, h * 0.52f), w * 0.09f, Qn.Rose, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("fstasir2", 0, 1), Offset(w * 0.46f, h * 0.38f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            for (k in 0 until 3) figure(Offset(w * (0.62f + 0.08f * k), h * 0.8f), h * 0.16f, Dim145, f, lean = 0.1f)
            val fair = seg(p, 0.45f, 0.7f)
            coins163(Offset(w * 0.4f, h * 0.8f), 6 - (fair * 3f).toInt(), w * 0.06f, f)
            tagAt(a.tag("fstasir3", 0, 0), Offset(w * 0.7f, h * 0.44f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            lawBook153(Offset(w * 0.22f, h * 0.48f), w * 0.1f, f * seg(p, 0.35f, 0.5f))
            qIcon("scale", Offset(w * 0.4f, h * 0.3f), w * 0.1f, Qn.Gold, f * fair, a.t)
            tagAt(a.tag("fstasir3", 0, 1), Offset(w * 0.4f, h * 0.16f), f * fair, ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fs-ihtikar ═════════════
internal fun DrawScope.fsihtikarScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fsihtikar", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.78f, h * 0.68f), w * 0.16f, Qn.Parch, f, a.t)
            val n = (seg(p, 0.1f, 0.5f) * 4f).toInt()
            for (k in 0 until 4) {
                val x = if (k < n) w * 0.78f else w * (0.18f + 0.08f * k)
                sack153(Offset(x, h * 0.76f), w * 0.05f, f * (if (k < n) 0.3f else 1f))
            }
            qIcon("lock", Offset(w * 0.78f, h * 0.5f), w * 0.07f, Qn.Rose, f * seg(p, 0.5f, 0.6f), a.t)
            coins163(Offset(w * 0.5f, h * 0.8f), 1 + (seg(p, 0.6f, 0.9f) * 5f).toInt(), w * 0.05f, f)
            row131(a, "fsihtikar0", 3, h * 0.22f, p, f, from = 0.05f, step = 0.25f)
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.5f, h * 0.42f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.5f, h * 0.3f))
            for (k in 0 until 3) sack153(Offset(w * (0.38f + 0.12f * k), h * 0.74f), w * 0.06f, f)
            qIcon("lock", Offset(w * 0.5f, h * 0.62f), w * 0.07f, Qn.Rose, f, a.t)
            tagAt(a.tag("fsihtikar1", 0, 0), Offset(w * 0.78f, h * 0.56f), f * seg(p, 0.1f, 0.25f))
            qIcon("cross", Offset(w * 0.5f, h * 0.7f), w * 0.16f, Qn.Rose, f * seg(p, 0.4f, 0.5f), a.t)
            tagAt(a.tag("fsihtikar1", 0, 1), Offset(w * 0.22f, h * 0.56f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            crescent12(Offset(w * 0.8f, h * 0.16f), w * 0.04f, Qn.GoldLight, Qn.Night, f)
            qIcon("house", Offset(w * 0.7f, h * 0.68f), w * 0.16f, Qn.Parch, f, a.t)
            sack153(Offset(w * 0.7f, h * 0.74f), w * 0.06f, f * (1f - 0.7f * seg(p, 0.3f, 0.45f)))
            tagAt(a.tag("fsihtikar2", 0, 0), Offset(w * 0.7f, h * 0.9f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fsihtikar2", 0, 1), Offset(w * 0.7f, h * 0.4f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
            val dbl = seg(p, 0.6f, 0.75f)
            coins163(Offset(w * 0.3f, h * 0.8f), 3, w * 0.05f, f)
            coins163(Offset(w * 0.38f, h * 0.8f), 3, w * 0.05f, f * dbl)
            tagAt(a.tag("fsihtikar2", 0, 2), Offset(w * 0.34f, h * 0.5f), f * dbl, ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.5f, h * 0.66f), w * 0.18f, Qn.Parch, f, a.t)
            sack153(Offset(w * 0.42f, h * 0.78f), w * 0.05f, f)
            sack153(Offset(w * 0.58f, h * 0.78f), w * 0.05f, f)
            for (k in 0 until 12) crescent12(Offset(w * (0.1f + 0.073f * k), h * 0.3f), w * 0.018f, Qn.GoldLight, Qn.Night, f * seg(p, 0.05f + 0.02f * k, 0.1f + 0.02f * k))
            tagAt(a.tag("fsihtikar3", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f))
            qIcon("check", Offset(w * 0.78f, h * 0.56f), w * 0.08f, Qn.Jade, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("fsihtikar3", 0, 1), Offset(w * 0.5f, h * 0.92f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ fs-muzaraa ═════════════
internal fun DrawScope.fsmuzaraaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fsmuzaraa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { day163() },
        { p, f ->
            plot163(w * 0.25f, w * 0.75f, h * 0.8f, Field163, f)
            figure(Offset(w * 0.85f, h * 0.8f), h * 0.18f, Qn.Person, f, arms = 0.5f * seg(p, 0.1f, 0.25f))
            figure(Offset(mix(w * 0.05f, w * 0.2f, seg(p, 0.05f, 0.3f)), h * 0.8f), h * 0.18f, Qn.Person, f, face = 1f)
            val g = seg(p, 0.35f, 0.7f)
            for (k in 0 until 5) qIcon("sprout", Offset(w * (0.3f + 0.1f * k), h * 0.76f), w * 0.05f * (0.4f + 0.6f * g), Qn.Leaf, f * g, a.t)
            tagAt(a.tag("fsmuzaraa0", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fsmuzaraa0", 0, 1), Offset(w * 0.5f, h * 0.5f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            for (k in 0 until 4) qIcon("tree", Offset(w * (0.2f + 0.12f * k), h * 0.66f), w * 0.1f, Qn.Leaf, f, a.t)
            for (k in 0 until 3) qIcon("wheat", Offset(w * (0.72f + 0.08f * k), h * 0.72f), w * 0.07f, Qn.Gold, f, a.t)
            tagAt(a.tag("fsmuzaraa1", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f))
            sirajMunir(Offset(w * 0.5f, h * 0.38f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.5f, h * 0.28f))
            val half = seg(p, 0.45f, 0.7f)
            drawLine(Qn.Parch, Offset(w * 0.5f, h * 0.5f), Offset(w * 0.5f, h * 0.9f), w * 0.006f, alpha = f * half)
            tagAt(a.tag("fsmuzaraa1", 0, 1), Offset(w * 0.5f, h * 0.92f), f * half, ink = ArtInk.Gold)
        },
        { p, f ->
            figure(Offset(w * 0.75f, h * 0.8f), h * 0.18f, Qn.Person, f, lean = 0.3f)
            val g = seg(p, 0.1f, 0.35f)
            qIcon("tree", Offset(w * 0.55f, h * 0.8f - w * 0.06f * g), w * 0.06f + w * 0.08f * g, Qn.Leaf, f, a.t)
            tagAt(a.tag("fsmuzaraa2", 0, 0), Offset(w * 0.7f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            bird163(Offset(mix(w * 0.15f, w * 0.48f, seg(p, 0.35f, 0.5f)), h * 0.5f), w * 0.05f, f * seg(p, 0.35f, 0.45f), a.t)
            figure(Offset(w * 0.25f, h * 0.8f), h * 0.15f, Qn.Person, f * seg(p, 0.45f, 0.55f), face = 1f)
            camelFar153(Offset(w * 0.12f, h * 0.8f), w * 0.07f, 1f, f * seg(p, 0.5f, 0.6f))
            tagAt(a.tag("fsmuzaraa2", 0, 1), Offset(w * 0.3f, h * 0.3f), f * seg(p, 0.4f, 0.55f))
            softGlow(Offset(w * 0.75f, h * 0.65f), w * 0.12f, Qn.GoldLight, f * seg(p, 0.65f, 0.8f) * 0.6f)
            tagAt(a.tag("fsmuzaraa2", 0, 2), Offset(w * 0.75f, h * 0.18f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Gold)
        },
        { p, f ->
            figure(Offset(w * 0.85f, h * 0.8f), h * 0.18f, Qn.Person, f)
            figure(Offset(w * 0.15f, h * 0.8f), h * 0.18f, Qn.Person, f, face = 1f)
            tagAt(a.tag("fsmuzaraa3", 0, 0), Offset(w * 0.82f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            val m = seg(p, 0.35f, 0.65f)
            for (k in 0 until 3) {
                val x0 = w * (0.42f + 0.08f * k)
                val x = if (k == 0) mix(x0, w * 0.28f, m) else mix(x0, w * (0.64f + 0.08f * k), m)
                qIcon("wheat", Offset(x, h * 0.72f), w * 0.08f, Qn.Gold, f, a.t)
            }
            tagAt(a.tag("fsmuzaraa3", 0, 1), Offset(w * 0.24f, h * 0.5f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
            tagAt(a.tag("fsmuzaraa3", 0, 2), Offset(w * 0.76f, h * 0.5f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fs-ihya ═════════════
internal fun DrawScope.fsihyaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fsihya", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { day163() },
        { p, f ->
            val g = seg(p, 0.3f, 0.75f)
            plot163(0f, w, h * 0.8f, lerpColor(Barren163, Field163, g), f)
            crack153(Offset(w * 0.5f, h * 0.88f), w * 0.3f, 1f, f * (1f - g))
            qIcon("house", Offset(w * 0.3f, h * 0.7f), w * 0.12f, Qn.Parch, f * g, a.t)
            for (k in 0 until 4) qIcon("sprout", Offset(w * (0.55f + 0.1f * k), h * 0.76f), w * 0.05f, Qn.Leaf, f * g, a.t)
            tagAt(a.tag("fsihya0", 0, 0), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fsihya0", 0, 1), Offset(w * 0.5f, h * 0.42f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Jade)
        },
        { p, f ->
            plot163(0f, w, h * 0.8f, Barren163, f)
            walker153(Offset(mix(w * 0.9f, w * 0.55f, seg(p, 0.05f, 0.3f)), h * 0.8f), h * 0.18f, Qn.Person, f, a.t * 0.7f, -1f)
            val fence = seg(p, 0.3f, 0.6f)
            for (k in 0 until 6) drawLine(Qn.Soil, Offset(w * (0.12f + 0.07f * k), h * 0.8f), Offset(w * (0.12f + 0.07f * k), h * 0.72f), w * 0.01f, alpha = f * seg(fence, k / 6f, (k + 1) / 6f))
            sirajMunir(Offset(w * 0.75f, h * 0.36f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.75f, h * 0.26f))
            tagAt(a.tag("fsihya1", 0, 0), Offset(w * 0.4f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
            qIcon("check", Offset(w * 0.3f, h * 0.6f), w * 0.07f, Qn.Jade, f * seg(p, 0.65f, 0.75f), a.t)
            tagAt(a.tag("fsihya1", 0, 1), Offset(w * 0.3f, h * 0.46f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Jade)
        },
        { p, f ->
            plot163(0f, w, h * 0.8f, Field163, f)
            for (k in 0 until 5) qIcon("wheat", Offset(w * (0.2f + 0.15f * k), h * 0.74f), w * 0.07f, Qn.Gold, f, a.t)
            figure(Offset(w * 0.85f, h * 0.8f), h * 0.16f, Qn.Person, f)
            tagAt(a.tag("fsihya2", 0, 0), Offset(w * 0.75f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            for (k in 0 until 3) bird163(Offset(w * (0.25f + 0.15f * k), h * (0.45f + 0.05f * k)), w * 0.045f, f * seg(p, 0.3f, 0.4f), a.t + k)
            tagAt(a.tag("fsihya2", 0, 1), Offset(w * 0.4f, h * 0.3f), f * seg(p, 0.3f, 0.45f))
            softGlow(Offset(w * 0.85f, h * 0.68f), w * 0.1f, Qn.GoldLight, f * seg(p, 0.6f, 0.75f) * 0.6f)
            tagAt(a.tag("fsihya2", 0, 2), Offset(w * 0.85f, h * 0.92f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            val g = seg(p, 0.55f, 0.85f)
            plot163(0f, w, h * 0.8f, lerpColor(Barren163, Field163, g), f)
            tagAt(a.tag("fsihya3", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
            figure(Offset(w * 0.62f, h * 0.8f), h * 0.17f, Qn.Person, f, lean = 0.35f * seg(p, 0.2f, 0.3f))
            drawCircle(Color(0xFF4A3A2A), w * 0.05f, Offset(w * 0.45f, h * 0.84f), alpha = f * seg(p, 0.25f, 0.4f))
            qIcon("drop", Offset(w * 0.45f, h * 0.66f), w * 0.06f, Color(0xFF6FB8E8), f * seg(p, 0.4f, 0.5f), a.t)
            tagAt(a.tag("fsihya3", 0, 1), Offset(w * 0.3f, h * 0.5f), f * seg(p, 0.3f, 0.45f))
            for (k in 0 until 3) qIcon("sprout", Offset(w * (0.2f + 0.08f * k), h * 0.76f), w * 0.05f, Qn.Leaf, f * g, a.t)
            tagAt(a.tag("fsihya3", 0, 2), Offset(w * 0.7f, h * 0.4f), f * seg(p, 0.7f, 0.85f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ fs-musaqat ═════════════
internal fun DrawScope.fsmusaqatScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun palms(alpha: Float, fruit: Float) {
        for (k in 0 until 4) {
            val c = Offset(w * (0.2f + 0.14f * k), h * 0.62f)
            qIcon("tree", c, w * 0.12f, Qn.Leaf, alpha, a.t)
            if (fruit > 0f) dates153(c + Offset(0f, w * 0.02f), w * 0.05f, alpha * fruit)
        }
    }
    film98(a, "fsmusaqat", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { day163() },
        { p, f ->
            palms(f, seg(p, 0.6f, 0.8f))
            figure(Offset(w * 0.85f, h * 0.8f), h * 0.18f, Qn.Person, f, arms = 0.5f)
            for (k in 0 until 3) qIcon("drop", Offset(w * (0.7f - 0.06f * k), h * (0.6f + 0.06f * ((a.t * 2f + k) % 1f))), w * 0.03f, Color(0xFF6FB8E8), f * seg(p, 0.25f, 0.35f), a.t)
            tagAt(a.tag("fsmusaqat0", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fsmusaqat0", 0, 1), Offset(w * 0.7f, h * 0.36f), f * seg(p, 0.25f, 0.4f), ink = ArtInk.Jade)
            tagAt(a.tag("fsmusaqat0", 0, 2), Offset(w * 0.35f, h * 0.92f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            plain97(Offset(w * 0.75f, h * 0.36f), w * 0.07f, a, "fsmusaqat1", 0, f * seg(p, 0.02f, 0.15f))
            sirajMunir(Offset(w * 0.4f, h * 0.34f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.4f, h * 0.24f))
            qIcon("cross", Offset(w * 0.5f, h * 0.5f), w * 0.05f, Qn.Rose, f * seg(p, 0.15f, 0.25f) * (1f - seg(p, 0.3f, 0.4f)), a.t)
            for (k in 0 until 3) qIcon("tree", Offset(w * (0.2f + 0.14f * k), h * 0.7f), w * 0.1f, Qn.Leaf, f, a.t)
            figure(Offset(w * 0.75f, h * 0.84f), h * 0.15f, Qn.Person, f * seg(p, 0.3f, 0.4f), arms = 0.4f)
            tagAt(a.tag("fsmusaqat1", 0, 1), Offset(w * 0.75f, h * 0.56f), f * seg(p, 0.3f, 0.45f))
            dates153(Offset(w * 0.34f, h * 0.88f), w * 0.05f, f * seg(p, 0.6f, 0.7f))
            dates153(Offset(w * 0.46f, h * 0.88f), w * 0.05f, f * seg(p, 0.6f, 0.7f))
            tagAt(a.tag("fsmusaqat1", 0, 2), Offset(w * 0.4f, h * 0.5f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            lawBook153(Offset(w * 0.7f, h * 0.55f), w * 0.14f, f * seg(p, 0.05f, 0.2f))
            for (k in 0 until 5) figure(Offset(w * (0.58f + 0.06f * k), h * 0.86f), h * 0.12f, Qn.Person, f * seg(p, 0.05f, 0.2f))
            qIcon("check", Offset(w * 0.7f, h * 0.36f), w * 0.07f, Qn.Jade, f * seg(p, 0.2f, 0.3f), a.t)
            tagAt(a.tag("fsmusaqat2", 0, 0), Offset(w * 0.7f, h * 0.2f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            lawBook153(Offset(w * 0.3f, h * 0.55f), w * 0.11f, f * seg(p, 0.5f, 0.65f))
            figure(Offset(w * 0.3f, h * 0.86f), h * 0.12f, Dim145, f * seg(p, 0.5f, 0.65f))
            tagAt(a.tag("fsmusaqat2", 0, 1), Offset(w * 0.3f, h * 0.2f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            palms(f, seg(p, 0.55f, 0.7f))
            camelFar153(Offset(mix(w * 0.85f, w * 1.1f, seg(p, 0.2f, 0.45f)), h * 0.82f), w * 0.09f, 1f, f * (1f - seg(p, 0.4f, 0.45f)), a.t)
            figure(Offset(w * 0.12f, h * 0.84f), h * 0.15f, Qn.Person, f, arms = 0.4f, face = 1f)
            tagAt(a.tag("fsmusaqat3", 0, 0), Offset(w * 0.4f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fsmusaqat3", 0, 1), Offset(w * 0.82f, h * 0.5f), f * seg(p, 0.2f, 0.35f))
            dates153(Offset(w * 0.25f, h * 0.9f), w * 0.05f, f * seg(p, 0.7f, 0.8f))
            tagAt(a.tag("fsmusaqat3", 0, 2), Offset(w * 0.55f, h * 0.92f), f * seg(p, 0.7f, 0.85f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fs-shufa ═════════════
internal fun DrawScope.fsshufaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fsshufa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plot163(w * 0.2f, w * 0.8f, h * 0.72f, Field163, f)
            figure(Offset(w * 0.78f, h * 0.72f), h * 0.16f, Qn.Person, f)
            figure(Offset(w * 0.22f, h * 0.72f), h * 0.16f, Qn.Person, f, face = 1f)
            figure(Offset(w * 0.5f, h * 0.9f), h * 0.14f, Dim145, f * seg(p, 0.1f, 0.2f) * (1f - seg(p, 0.6f, 0.75f)))
            tagAt(a.tag("fsshufa0", 0, 0), Offset(w * 0.22f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            val pay = seg(p, 0.4f, 0.6f)
            coins163(Offset(mix(w * 0.3f, w * 0.5f, pay), h * 0.86f), 3, w * 0.04f, f * seg(p, 0.35f, 0.45f))
            tagAt(a.tag("fsshufa0", 0, 1), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
            tagAt(a.tag("fsshufa0", 0, 2), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            plot163(w * 0.15f, w * 0.85f, h * 0.7f, Field163, f)
            tagAt(a.tag("fsshufa1", 0, 0), Offset(w * 0.5f, h * 0.26f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            val b = seg(p, 0.35f, 0.55f)
            drawLine(Qn.Parch, Offset(w * 0.5f, h * 0.7f), Offset(w * 0.5f, mix(h * 0.7f, h * 0.78f, b)), w * 0.008f, alpha = f)
            drawLine(Color(0xFF7A6448), Offset(w * 0.5f, h * 0.78f), Offset(w * 0.5f, h * 0.95f), w * 0.03f * b, alpha = f)
            tagAt(a.tag("fsshufa1", 0, 1), Offset(w * 0.5f, h * 0.42f), f * seg(p, 0.35f, 0.5f))
            qIcon("cross", Offset(w * 0.5f, h * 0.58f), w * 0.06f, Qn.Rose, f * seg(p, 0.65f, 0.75f), a.t)
            tagAt(a.tag("fsshufa1", 0, 2), Offset(w * 0.78f, h * 0.42f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.5f, h * 0.24f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.5f, h * 0.14f))
            figure(Offset(w * 0.75f, h * 0.8f), h * 0.18f, Qn.Person, f)
            figure(Offset(w * 0.25f, h * 0.8f), h * 0.18f, Qn.Person, f, face = 1f)
            speech153(Offset(w * 0.66f, h * 0.62f), w * 0.05f, V153.Wave, f * seg(p, 0.1f, 0.25f), a.t, -1f)
            tagAt(a.tag("fsshufa2", 0, 0), Offset(w * 0.5f, h * 0.44f), f * seg(p, 0.1f, 0.25f))
            qIcon("check", Offset(w * 0.25f, h * 0.48f), w * 0.07f, Qn.Jade, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("fsshufa2", 0, 1), Offset(w * 0.25f, h * 0.92f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.78f, h * 0.8f), h * 0.18f, Qn.Person, f)
            figure(Offset(w * 0.66f, h * 0.8f), h * 0.18f, Qn.Person, f)
            tagAt(a.tag("fsshufa3", 0, 0), Offset(w * 0.72f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            figure(Offset(w * 0.22f, h * 0.8f), h * 0.17f, Dim145, f * seg(p, 0.2f, 0.3f) * (1f - seg(p, 0.75f, 0.9f)), face = 1f)
            tagAt(a.tag("fsshufa3", 0, 1), Offset(w * 0.22f, h * 0.4f), f * seg(p, 0.2f, 0.35f))
            val pay = seg(p, 0.5f, 0.7f)
            coins163(Offset(mix(w * 0.6f, w * 0.3f, pay), h * 0.88f), 3, w * 0.04f, f * seg(p, 0.45f, 0.5f))
            tagAt(a.tag("fsshufa3", 0, 2), Offset(w * 0.45f, h * 0.22f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fs-wadia ═════════════
internal fun DrawScope.fswadiaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fswadia", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.78f, h * 0.8f), h * 0.18f, Qn.Person, f, arms = 0.4f)
            figure(Offset(w * 0.22f, h * 0.8f), h * 0.18f, Qn.Person, f, arms = 0.4f, face = 1f)
            chest163(Offset(mix(w * 0.68f, w * 0.32f, seg(p, 0.2f, 0.5f)), h * 0.66f), w * 0.08f, f)
            tagAt(a.tag("fswadia0", 0, 0), Offset(w * 0.25f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fswadia0", 0, 1), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.3f, h * 0.66f), w * 0.2f, Qn.Parch, f, a.t)
            val back = seg(p, 0.55f, 0.8f)
            chest163(Offset(mix(w * 0.3f, w * 0.68f, back), h * 0.74f), w * 0.07f, f)
            qIcon("lock", Offset(w * 0.3f, h * 0.44f), w * 0.06f, Qn.Jade, f * seg(p, 0.1f, 0.2f) * (1f - back), a.t)
            tagAt(a.tag("fswadia1", 0, 0), Offset(w * 0.3f, h * 0.26f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            figure(Offset(w * 0.8f, h * 0.8f), h * 0.18f, Qn.Person, f * seg(p, 0.4f, 0.5f), arms = 0.4f)
            tagAt(a.tag("fswadia1", 0, 1), Offset(w * 0.72f, h * 0.4f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("fswadia2", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.05f, 0.2f))
            close97(Offset(w * 0.72f, h * 0.42f), w * 0.08f, a, "fswadia2", 1, 0, f * seg(p, 0.2f, 0.35f))
            sack153(Offset(w * 0.3f, h * 0.6f), w * 0.09f, f)
            drawCircle(Color(0xFF14102A), w * 0.012f, Offset(w * 0.3f, h * 0.66f), alpha = f)
            for (k in 0 until 3) {
                val q = ((a.t * 0.8f + k / 3f) % 1f)
                drawCircle(Qn.Gold, w * 0.012f, Offset(w * 0.3f, h * (0.68f + 0.14f * q)), alpha = f * seg(p, 0.3f, 0.4f) * (1f - q))
            }
            tagAt(a.tag("fswadia2", 0, 2), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.72f, h * 0.66f), w * 0.2f, Qn.Parch, f, a.t)
            chest163(Offset(w * 0.72f, h * 0.74f), w * 0.06f, f)
            softGlow(Offset(w * 0.72f, h * 0.62f), w * 0.16f, Qn.Ember, f * seg(p, 0.15f, 0.3f) * 0.7f)
            tagAt(a.tag("fswadia3", 0, 0), Offset(w * 0.72f, h * 0.34f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fswadia3", 0, 1), Offset(w * 0.72f, h * 0.9f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Jade)
            drawLine(Color(0xFF7A6448), Offset(0f, h * 0.84f), Offset(w * 0.45f, h * 0.84f), h * 0.012f, alpha = f * seg(p, 0.5f, 0.6f))
            chest163(Offset(w * 0.22f, h * 0.8f), w * 0.06f, f * seg(p, 0.5f, 0.6f))
            qIcon("cross", Offset(w * 0.22f, h * 0.68f), w * 0.06f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("fswadia3", 0, 2), Offset(w * 0.25f, h * 0.5f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ fs-ghasb ═════════════
internal fun DrawScope.fsghasbScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fsghasb", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.25f, h * 0.8f), h * 0.2f, Dim145, f, arms = 0.6f * seg(p, 0.2f, 0.35f), face = 1f)
            figure(Offset(w * 0.75f, h * 0.8f), h * 0.15f, Qn.Person, f)
            sack153(Offset(mix(w * 0.66f, w * 0.36f, seg(p, 0.25f, 0.45f)), h * 0.72f), w * 0.06f, f)
            tagAt(a.tag("fsghasb0", 0, 0), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fsghasb0", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
            qIcon("cross", Offset(w * 0.5f, h * 0.56f), w * 0.1f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("fsghasb0", 0, 2), Offset(w * 0.72f, h * 0.4f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            plot163(w * 0.1f, w * 0.9f, h * 0.6f, Field163, f)
            drawRect(V153.Enemy, Offset(w * 0.47f, h * 0.6f), Size(w * 0.06f, h * 0.08f), alpha = f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("fsghasb1", 0, 0), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Ember)
            for (k in 0 until 7) {
                val y = h * (0.7f + 0.035f * k)
                drawLine(V153.Enemy, Offset(w * (0.47f - 0.02f * k), y), Offset(w * (0.53f + 0.02f * k), y), h * 0.012f, alpha = f * seg(p, 0.4f + 0.05f * k, 0.45f + 0.05f * k))
            }
            tagAt(a.tag("fsghasb1", 0, 1), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("fsghasb2", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            flames153(f * seg(p, 0.1f, 0.25f) * 0.7f, a.t)
            figure(Offset(w * 0.5f, h * 0.72f), h * 0.18f, Dim145, f)
            oathHand153(Offset(w * 0.6f, h * 0.48f), w * 0.07f, Qn.Parch, f * seg(p, 0.05f, 0.15f))
            tagAt(a.tag("fsghasb2", 0, 1), Offset(w * 0.25f, h * 0.36f), f * seg(p, 0.35f, 0.5f))
            drawLine(Color(0xFF8A6A40), Offset(w * 0.7f, h * 0.44f), Offset(w * 0.82f, h * 0.36f), w * 0.012f, StrokeCap.Round, alpha = f * seg(p, 0.6f, 0.7f))
            tagAt(a.tag("fsghasb2", 0, 2), Offset(w * 0.76f, h * 0.52f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.25f, h * 0.68f), w * 0.16f, Qn.Parch, f, a.t)
            qIcon("house", Offset(w * 0.75f, h * 0.68f), w * 0.16f, Qn.Parch, f, a.t)
            val x = w * 0.5f - w * 0.06f * seg(p, 0.05f, 0.25f) * (1f - seg(p, 0.6f, 0.8f))
            drawRect(Color(0xFFCFC6B0), Offset(x - w * 0.012f, h * 0.6f), Size(w * 0.024f, h * 0.2f), alpha = f)
            tagAt(a.tag("fsghasb3", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("fsghasb3", 0, 1), Offset(w * 0.75f, h * 0.42f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
            tagAt(a.tag("fsghasb3", 0, 2), Offset(w * 0.5f, h * 0.9f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ fs-juala ═════════════
internal fun DrawScope.fsjualaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fsjuala", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { day163() },
        { p, f ->
            coins163(Offset(w * 0.5f, h * 0.5f), 3, w * 0.06f, f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fsjuala0", 0, 0), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            sack153(Offset(w * 0.8f, h * 0.78f), w * 0.06f, f * seg(p, 0.3f, 0.4f))
            tagAt(a.tag("fsjuala0", 0, 1), Offset(w * 0.78f, h * 0.6f), f * seg(p, 0.3f, 0.45f))
            camelFar153(Offset(mix(w * 0.35f, w * 0.15f, seg(p, 0.55f, 0.9f)), h * 0.8f), w * 0.09f, -1f, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("fsjuala0", 0, 2), Offset(w * 0.25f, h * 0.6f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            qIcon("book", Offset(w * 0.5f, h * 0.3f), w * 0.1f, Qn.Gold, f, a.t)
            tagAt(a.tag("fsjuala1", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.05f, 0.2f))
            camelFar153(Offset(w * 0.68f, h * 0.8f), w * 0.12f, -1f, f * seg(p, 0.25f, 0.35f), 0f)
            for (k in 0 until 2) sack153(Offset(w * (0.64f + 0.07f * k), h * 0.62f), w * 0.05f, f * seg(p, 0.3f, 0.4f))
            tagAt(a.tag("fsjuala1", 0, 1), Offset(w * 0.68f, h * 0.46f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            qIcon("cup", Offset(w * 0.25f, h * 0.66f), w * 0.09f, Qn.Gold, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("fsjuala1", 0, 2), Offset(w * 0.25f, h * 0.46f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            sirajMunir(Offset(w * 0.5f, h * 0.24f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.5f, h * 0.14f))
            qIcon("book", Offset(w * 0.7f, h * 0.55f), w * 0.12f, Qn.Gold, f, a.t)
            speech153(Offset(w * 0.6f, h * 0.55f), w * 0.05f, V153.Wave, f * seg(p, 0.1f, 0.2f), a.t, -1f)
            figure(Offset(w * 0.4f, h * 0.8f), h * 0.15f, Qn.Person, f * seg(p, 0.1f, 0.2f), face = 1f)
            tagAt(a.tag("fsjuala2", 0, 1), Offset(w * 0.7f, h * 0.76f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
            coins163(Offset(w * 0.2f, h * 0.8f), 3, w * 0.05f, f * seg(p, 0.55f, 0.65f))
            qIcon("check", Offset(w * 0.2f, h * 0.48f), w * 0.06f, Qn.Jade, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("fsjuala2", 0, 0), Offset(w * 0.2f, h * 0.36f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Jade)
        },
        { p, f ->
            cat163(Offset(mix(w * 0.1f, w * 0.45f, seg(p, 0.35f, 0.55f)), h * 0.8f), w * 0.1f, f)
            tagAt(a.tag("fsjuala3", 0, 0), Offset(w * 0.3f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            figure(Offset(w * 0.8f, h * 0.8f), h * 0.18f, Qn.Person, f)
            coins163(Offset(w * 0.68f, h * 0.8f), 4, w * 0.05f, f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("fsjuala3", 0, 1), Offset(w * 0.74f, h * 0.36f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
            figure(Offset(w * 0.55f, h * 0.8f), h * 0.16f, Qn.Person, f * seg(p, 0.35f, 0.45f))
            qIcon("check", Offset(w * 0.55f, h * 0.48f), w * 0.06f, Qn.Jade, f * seg(p, 0.65f, 0.75f), a.t)
            tagAt(a.tag("fsjuala3", 0, 2), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ fs-shirka ═════════════
internal fun DrawScope.fsshirkaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fsshirka", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val m = seg(p, 0.1f, 0.35f)
            coins163(Offset(mix(w * 0.75f, w * 0.54f, m), h * 0.75f), 3, w * 0.06f, f)
            coins163(Offset(mix(w * 0.25f, w * 0.46f, m), h * 0.75f), 3, w * 0.06f, f)
            tagAt(a.tag("fsshirka0", 0, 0), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.05f, 0.2f))
            val g = seg(p, 0.4f, 0.6f)
            coins163(Offset(w * 0.5f, h * 0.55f), (g * 3f).toInt(), w * 0.05f, f)
            softGlow(Offset(w * 0.5f, h * 0.5f), w * 0.1f, Qn.GoldLight, f * g * 0.5f)
            tagAt(a.tag("fsshirka0", 0, 1), Offset(w * 0.5f, h * 0.34f), f * g, ink = ArtInk.Gold)
            tagAt(a.tag("fsshirka0", 0, 2), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.65f, 0.8f))
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("fsshirka1", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            for (k in 0 until 3) {
                val x = w * (0.2f + 0.3f * k)
                val good = k == 1
                figure(Offset(x - w * 0.05f, h * 0.8f), h * 0.15f, if (good) Qn.Person else Dim145, f, face = 1f)
                figure(Offset(x + w * 0.05f, h * 0.8f), h * 0.15f, if (good) Qn.Person else Dim145, f)
                coins163(Offset(x, h * 0.84f), 2, w * 0.035f, f)
                if (good) mercy153(Offset(x, h * 0.8f), f * seg(p, 0.55f, 0.7f), a.t)
                else qIcon("cross", Offset(x, h * 0.5f), w * 0.05f, Qn.Rose, f * seg(p, 0.25f, 0.35f), a.t)
            }
            tagAt(a.tag("fsshirka1", 0, 1), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.2f, 0.35f))
            tagAt(a.tag("fsshirka1", 0, 2), Offset(w * 0.5f, h * 0.94f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.72f, h * 0.62f), w * 0.16f, Qn.Parch, f, a.t)
            for (k in 0 until 3) figure(Offset(w * (0.62f + 0.1f * k), h * 0.84f), h * 0.13f, Qn.Person, f)
            tagAt(a.tag("fsshirka2", 0, 0), Offset(w * 0.72f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fsshirka2", 0, 1), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.2f, 0.35f))
            qIcon("scroll", Offset(w * 0.27f, h * 0.56f), w * 0.1f, Qn.Parch, f * seg(p, 0.5f, 0.6f), a.t)
            figure(Offset(w * 0.35f, h * 0.84f), h * 0.15f, Qn.Person, f * seg(p, 0.5f, 0.6f))
            figure(Offset(w * 0.19f, h * 0.84f), h * 0.15f, Qn.Person, f * seg(p, 0.5f, 0.6f), face = 1f)
            tagAt(a.tag("fsshirka2", 0, 2), Offset(w * 0.27f, h * 0.24f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            coins163(Offset(w * 0.75f, h * 0.7f), 2, w * 0.06f, f)
            tagAt(a.tag("fsshirka3", 0, 0), Offset(w * 0.75f, h * 0.84f), f * seg(p, 0.05f, 0.2f))
            coins163(Offset(w * 0.25f, h * 0.7f), 4, w * 0.06f, f * seg(p, 0.2f, 0.3f))
            tagAt(a.tag("fsshirka3", 0, 1), Offset(w * 0.25f, h * 0.84f), f * seg(p, 0.2f, 0.35f))
            val sp = seg(p, 0.5f, 0.75f)
            coins163(Offset(mix(w * 0.5f, w * 0.62f, sp), h * 0.46f), 2, w * 0.05f, f * seg(p, 0.45f, 0.5f))
            coins163(Offset(mix(w * 0.5f, w * 0.38f, sp), h * 0.46f), 2, w * 0.05f, f * seg(p, 0.45f, 0.5f))
            tagAt(a.tag("fsshirka3", 0, 2), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
    )
}
