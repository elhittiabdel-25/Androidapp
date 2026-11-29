package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope

/*
 * Wave 164 (2026-11-29): «فقه السنة» of al-Sayyid Sabiq, the sick and the dead (visiting the sick, complaining,
 * wishing for death, the shroud, mourning, food for the bereaved) and the newborn (aqiqa, names) and custody. Kit 153
 * vocabulary only; the Prophet ﷺ only his named light; companions roundels; women covered silhouettes; the dead are
 * never drawn, only the white cloth; Allah never drawn.
 */

private val Cloth164 = Color(0xFFF4F1EA)
private val Woman164 = Color(0xFF3C3550)

private fun DrawScope.day164() = daySky12(Qn.DayTop, Qn.DayLow, size.height * 0.8f, Color(0xFFCBB48A))

/** A row of [n] dots from right to left, the first [lit] of them lit. */
private fun DrawScope.dots164(right: Offset, n: Int, gap: Float, r: Float, lit: Int, alpha: Float, on: Color = Qn.Gold) {
    for (k in 0 until n) drawCircle(on, r, right + Offset(-gap * k, 0f), alpha = alpha * (if (k < lit) 1f else 0.18f))
}

/** A folded white sheet centred on [c]. */
private fun DrawScope.sheet164(c: Offset, wid: Float, alpha: Float) {
    drawRect(Cloth164, Offset(c.x - wid / 2f, c.y - wid * 0.08f), Size(wid, wid * 0.16f), alpha = alpha)
    drawLine(Color(0xFFCFC6B0), Offset(c.x - wid / 2f, c.y), Offset(c.x + wid / 2f, c.y), wid * 0.01f, alpha = alpha)
}

/** A pot with steam: food made for a bereaved family. */
private fun DrawScope.pot164(foot: Offset, s: Float, alpha: Float, t: Float) {
    if (alpha <= 0.01f) return
    drawRect(Color(0xFF8A6A40), Offset(foot.x - s * 0.5f, foot.y - s * 0.55f), Size(s, s * 0.55f), alpha = alpha)
    drawLine(Color(0xFF6B4F35), Offset(foot.x - s * 0.6f, foot.y - s * 0.55f), Offset(foot.x + s * 0.6f, foot.y - s * 0.55f), s * 0.08f, StrokeCap.Round, alpha = alpha)
    for (k in 0 until 3) {
        val q = (t * 0.5f + k / 3f) % 1f
        drawCircle(Color.White, s * 0.08f, Offset(foot.x + (k - 1) * s * 0.25f, foot.y - s * (0.7f + 0.5f * q)), alpha = alpha * 0.5f * (1f - q))
    }
}

/** A hospital: a building with a red crescent. */
private fun DrawScope.hospital164(foot: Offset, s: Float, alpha: Float) {
    drawRect(Cloth164, Offset(foot.x - s * 0.5f, foot.y - s * 0.7f), Size(s, s * 0.7f), alpha = alpha)
    crescent12(Offset(foot.x, foot.y - s * 0.45f), s * 0.12f, V153.Enemy, Cloth164, alpha)
}

// ═════════════ fs-iyada ═════════════
internal fun DrawScope.fsiyadaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fsiyada", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("bed", Offset(w * 0.3f, h * 0.7f), w * 0.2f, Qn.Parch, f, a.t)
            val x = mix(w * 0.9f, w * 0.52f, seg(p, 0.05f, 0.4f))
            walker153(Offset(x, h * 0.8f), h * 0.18f, Qn.Person, f, a.t * 0.7f, -1f)
            tagAt(a.tag("fsiyada0", 0, 0), Offset(w * 0.6f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            mood153(Offset(w * 0.3f, h * 0.66f), w * 0.12f, 1, f * seg(p, 0.5f, 0.65f))
            tagAt(a.tag("fsiyada0", 0, 1), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("fsiyada1", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f))
            dots164(Offset(w * 0.82f, h * 0.38f), 6, w * 0.12f, w * 0.03f, (seg(p, 0.1f, 0.4f) * 6f).toInt(), f)
            softGlow(Offset(w * 0.34f, h * 0.38f), w * 0.06f, Qn.GoldLight, f * seg(p, 0.4f, 0.55f))
            softGlow(Offset(w * 0.22f, h * 0.38f), w * 0.06f, Qn.GoldLight, f * seg(p, 0.65f, 0.8f))
            qIcon("bed", Offset(w * 0.6f, h * 0.68f), w * 0.14f, Qn.Parch, f * seg(p, 0.4f, 0.55f), a.t)
            tagAt(a.tag("fsiyada1", 0, 1), Offset(w * 0.6f, h * 0.88f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Jade)
            grave153(Offset(w * 0.25f, h * 0.74f), w * 0.1f, f * seg(p, 0.65f, 0.8f))
            tagAt(a.tag("fsiyada1", 0, 2), Offset(w * 0.25f, h * 0.88f), f * seg(p, 0.65f, 0.8f))
        },
        { p, f ->
            veil131(f)
            qIcon("bed", Offset(w * 0.35f, h * 0.72f), w * 0.2f, Qn.Parch, f, a.t)
            tagAt(a.tag("fsiyada2", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            figure(Offset(mix(w * 0.9f, w * 0.6f, seg(p, 0.3f, 0.55f)), h * 0.8f), h * 0.18f, Qn.Person, f)
            mercy153(Offset(w * 0.4f, h * 0.72f), f * seg(p, 0.55f, 0.7f), a.t)
            tagAt(a.tag("fsiyada2", 0, 1), Offset(w * 0.35f, h * 0.36f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            hospital164(Offset(w * 0.3f, h * 0.8f), w * 0.3f, f)
            val x = mix(w * 0.9f, w * 0.55f, seg(p, 0.05f, 0.3f))
            walker153(Offset(x, h * 0.8f), h * 0.18f, Qn.Person, f, a.t * 0.7f, -1f)
            tagAt(a.tag("fsiyada3", 0, 0), Offset(w * 0.7f, h * 0.3f), f * seg(p, 0.1f, 0.25f))
            dua153(Offset(w * 0.55f, h * 0.5f), w * 0.08f, Qn.Person, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("fsiyada3", 0, 1), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ fs-shakwa ═════════════
internal fun DrawScope.fsshakwaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fsshakwa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            kneel80(Offset(w * 0.7f, h * 0.76f), h * 0.18f, Qn.Person, f)
            figure(Offset(w * 0.3f, h * 0.8f), h * 0.18f, Qn.Person, f, face = 1f)
            speech153(Offset(w * 0.6f, h * 0.6f), w * 0.05f, V153.Wave, f * seg(p, 0.1f, 0.2f), a.t, -1f)
            tagAt(a.tag("fsshakwa0", 0, 0), Offset(w * 0.4f, h * 0.36f), f * seg(p, 0.1f, 0.25f))
            qIcon("check", Offset(w * 0.5f, h * 0.5f), w * 0.06f, Qn.Jade, f * seg(p, 0.3f, 0.4f), a.t)
            tagAt(a.tag("fsshakwa0", 0, 1), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
            qIcon("cross", Offset(w * 0.72f, h * 0.18f), w * 0.05f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.7f, h * 0.42f), w * 0.08f, a, "fsshakwa1", 0, 3, f * seg(p, 0.02f, 0.15f))
            speech153(Offset(w * 0.6f, h * 0.42f), w * 0.04f, V153.Wave, f * seg(p, 0.15f, 0.25f), a.t, -1f)
            sirajMunir(Offset(w * 0.3f, h * 0.42f), w * 0.012f, f * seg(p, 0.3f, 0.45f), a.t, nameAt = Offset(w * 0.3f, h * 0.32f))
            speech153(Offset(w * 0.38f, h * 0.42f), w * 0.04f, V153.Wave, f * seg(p, 0.5f, 0.6f), a.t, 1f)
            tagAt(a.tag("fsshakwa1", 0, 1), Offset(w * 0.3f, h * 0.66f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("bed", Offset(w * 0.3f, h * 0.72f), w * 0.2f, Qn.Parch, f, a.t)
            tagAt(a.tag("fsshakwa2", 0, 0), Offset(w * 0.3f, h * 0.88f), f * seg(p, 0.05f, 0.2f))
            pray12(Offset(w * 0.68f, h * 0.8f), h * 0.18f, Qn.GoldLight, f * seg(p, 0.3f, 0.45f) * 0.6f)
            val n = (seg(p, 0.35f, 0.8f) * 5f).toInt()
            dots164(Offset(w * 0.86f, h * 0.36f), 5, w * 0.08f, w * 0.02f, n, f)
            tagAt(a.tag("fsshakwa2", 0, 1), Offset(w * 0.7f, h * 0.22f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
            tagAt(a.tag("fsshakwa2", 0, 2), Offset(w * 0.68f, h * 0.92f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            sun12(Offset(w * 0.75f, h * 0.24f), w * 0.04f, f)
            tagAt(a.tag("fsshakwa3", 0, 0), Offset(w * 0.75f, h * 0.38f), f * seg(p, 0.05f, 0.2f))
            qIcon("bed", Offset(w * 0.3f, h * 0.72f), w * 0.18f, Qn.Parch, f, a.t)
            qIcon("mat", Offset(w * 0.7f, h * 0.76f), w * 0.1f, Color(0xFF3F9A5C), f * 0.5f, a.t)
            softGlow(Offset(w * 0.7f, h * 0.72f), w * 0.1f, Qn.GoldLight, f * seg(p, 0.45f, 0.6f) * 0.7f)
            tagAt(a.tag("fsshakwa3", 0, 1), Offset(w * 0.5f, h * 0.54f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fs-tamanni ═════════════
internal fun DrawScope.fstamanniScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fstamanni", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            moodFigure153(Offset(w * 0.6f, h * 0.8f), h * 0.18f, 0, f)
            grave153(Offset(w * 0.25f, h * 0.74f), w * 0.1f, f * seg(p, 0.2f, 0.35f))
            qIcon("cross", Offset(w * 0.25f, h * 0.6f), w * 0.07f, Qn.Rose, f * seg(p, 0.4f, 0.5f), a.t)
            tagAt(a.tag("fstamanni0", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Ember)
            tagAt(a.tag("fstamanni0", 0, 1), Offset(w * 0.6f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.5f, h * 0.8f), h * 0.18f, Qn.Person, f)
            dua153(Offset(w * 0.5f, h * 0.54f), w * 0.1f, Qn.Person, f * seg(p, 0.05f, 0.15f), a.t)
            tagAt(a.tag("fstamanni1", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("fstamanni1", 0, 1), Offset(w * 0.25f, h * 0.4f), f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("fstamanni1", 0, 2), Offset(w * 0.75f, h * 0.4f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            qIcon("hourglass", Offset(w * 0.75f, h * 0.5f), w * 0.12f, Qn.Parch, f, a.t)
            tagAt(a.tag("fstamanni2", 0, 0), Offset(w * 0.75f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            figure(Offset(w * 0.35f, h * 0.8f), h * 0.18f, Qn.Person, f, lean = 0.15f * seg(p, 0.1f, 0.6f))
            val n = (seg(p, 0.35f, 0.85f) * 5f).toInt()
            for (k in 0 until 5) softGlow(Offset(w * (0.2f + 0.075f * k), h * 0.4f), w * 0.03f, Qn.GoldLight, f * (if (k < n) 0.8f else 0f))
            tagAt(a.tag("fstamanni2", 0, 1), Offset(w * 0.35f, h * 0.24f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("fstamanni3", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            figure(Offset(w * 0.5f, h * 0.8f), h * 0.18f, Qn.Person, f, arms = 0.4f)
            sack153(Offset(w * 0.38f, h * 0.74f), w * 0.05f, f * seg(p, 0.3f, 0.4f))
            mercy153(Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("fstamanni3", 0, 1), Offset(w * 0.5f, h * 0.92f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ fs-kafan ═════════════
internal fun DrawScope.fskafanScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fskafan", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            sheet164(Offset(w * 0.5f, h * 0.6f), w * 0.4f * (0.3f + 0.7f * seg(p, 0.05f, 0.3f)), f)
            tagAt(a.tag("fskafan0", 0, 0), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            for (k in 0 until 3) figure(Offset(w * (0.3f + 0.2f * k), h * 0.86f), h * 0.12f, Qn.Person, f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("fskafan0", 0, 1), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.5f, h * 0.3f), w * 0.07f, a, "fskafan1", 0, f * seg(p, 0.02f, 0.15f))
            sheet164(Offset(w * 0.55f, h * 0.66f), w * 0.3f, f * seg(p, 0.2f, 0.35f))
            tagAt(a.tag("fskafan1", 0, 1), Offset(w * 0.55f, h * 0.52f), f * seg(p, 0.2f, 0.35f))
            for (k in 0 until 4) drawLine(Qn.Leaf, Offset(w * (0.33f + 0.02f * k), h * 0.7f), Offset(w * (0.3f + 0.025f * k), h * 0.6f), w * 0.008f, StrokeCap.Round, alpha = f * seg(p, 0.55f, 0.7f))
            tagAt(a.tag("fskafan1", 0, 2), Offset(w * 0.3f, h * 0.84f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            sheet164(Offset(w * 0.5f, h * 0.66f), w * 0.36f, f)
            figure(Offset(w * 0.8f, h * 0.84f), h * 0.15f, Qn.Person, f, arms = 0.4f)
            figure(Offset(w * 0.2f, h * 0.84f), h * 0.15f, Qn.Person, f, arms = 0.4f, face = 1f)
            tagAt(a.tag("fskafan2", 0, 0), Offset(w * 0.5f, h * 0.26f), f * seg(p, 0.05f, 0.2f))
            softGlow(Offset(w * 0.5f, h * 0.66f), w * 0.2f, Qn.GoldLight, f * seg(p, 0.4f, 0.55f) * 0.5f)
            tagAt(a.tag("fskafan2", 0, 1), Offset(w * 0.5f, h * 0.44f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) sheet164(Offset(w * 0.65f, h * (0.72f - 0.05f * k)), w * 0.3f, f * seg(p, 0.05f + 0.08f * k, 0.15f + 0.08f * k))
            tagAt(a.tag("fskafan3", 0, 0), Offset(w * 0.65f, h * 0.4f), f * seg(p, 0.1f, 0.3f), ink = ArtInk.Jade)
            for (k in 0 until 3) qIcon("coin", Offset(w * (0.18f + 0.06f * k), h * 0.7f), w * 0.05f, Qn.Gold, f * seg(p, 0.5f, 0.6f), a.t)
            qIcon("cross", Offset(w * 0.24f, h * 0.7f), w * 0.1f, Qn.Rose, f * seg(p, 0.65f, 0.75f), a.t)
            tagAt(a.tag("fskafan3", 0, 1), Offset(w * 0.24f, h * 0.5f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ fs-ihdad ═════════════
internal fun DrawScope.fsihdadScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun ring(c: Offset, s: Float, alpha: Float) = drawCircle(Qn.Gold, s, c, alpha = alpha, style = androidx.compose.ui.graphics.drawscope.Stroke(s * 0.3f))
    fun bottle(c: Offset, s: Float, alpha: Float) {
        drawRect(Color(0xFFB98FC8), Offset(c.x - s * 0.3f, c.y - s * 0.4f), Size(s * 0.6f, s * 0.8f), alpha = alpha)
        drawRect(Qn.Gold, Offset(c.x - s * 0.12f, c.y - s * 0.6f), Size(s * 0.24f, s * 0.2f), alpha = alpha)
    }
    film98(a, "fsihdad", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.6f, h * 0.8f), h * 0.2f, Woman164, f, sit = 0.6f)
            mood153(Offset(w * 0.6f, h * 0.66f), w * 0.1f, 0, f * seg(p, 0.05f, 0.2f))
            dots164(Offset(w * 0.4f, h * 0.4f), 3, w * 0.08f, w * 0.025f, (seg(p, 0.1f, 0.4f) * 3f).toInt(), f, Qn.Parch)
            tagAt(a.tag("fsihdad0", 0, 0), Offset(w * 0.32f, h * 0.26f), f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("fsihdad0", 0, 1), Offset(w * 0.6f, h * 0.2f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            dots164(Offset(w * 0.86f, h * 0.3f), 3, w * 0.07f, w * 0.02f, 3, f, Qn.Parch)
            qIcon("cross", Offset(w * 0.6f, h * 0.3f), w * 0.05f, Qn.Rose, f * seg(p, 0.15f, 0.25f), a.t)
            tagAt(a.tag("fsihdad1", 0, 0), Offset(w * 0.79f, h * 0.18f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            for (k in 0 until 4) crescent12(Offset(w * (0.8f - 0.12f * k), h * 0.52f), w * 0.03f, Qn.GoldLight, Qn.Night, f * seg(p, 0.35f + 0.06f * k, 0.4f + 0.06f * k))
            dots164(Offset(w * 0.8f, h * 0.64f), 10, w * 0.05f, w * 0.012f, (seg(p, 0.6f, 0.8f) * 10f).toInt(), f, Qn.GoldLight)
            tagAt(a.tag("fsihdad1", 0, 1), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.8f, h * 0.84f), h * 0.2f, Woman164, f)
            ring(Offset(w * 0.6f, h * 0.48f), w * 0.03f, f * (1f - 0.7f * seg(p, 0.15f, 0.25f)))
            drawLine(Qn.Ink, Offset(w * 0.4f, h * 0.56f), Offset(w * 0.4f, h * 0.42f), w * 0.015f, StrokeCap.Round, alpha = f * (1f - 0.7f * seg(p, 0.4f, 0.5f)))
            bottle(Offset(w * 0.2f, h * 0.5f), w * 0.06f, f * (1f - 0.7f * seg(p, 0.65f, 0.75f)))
            tagAt(a.tag("fsihdad2", 0, 0), Offset(w * 0.6f, h * 0.66f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fsihdad2", 0, 1), Offset(w * 0.4f, h * 0.66f), f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("fsihdad2", 0, 2), Offset(w * 0.2f, h * 0.66f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.5f, h * 0.84f), h * 0.2f, Woman164, f)
            ring(Offset(w * 0.22f, h * 0.44f), w * 0.025f, f * 0.5f)
            bottle(Offset(w * 0.3f, h * 0.46f), w * 0.05f, f * 0.5f)
            qIcon("cross", Offset(w * 0.26f, h * 0.45f), w * 0.08f, Qn.Rose, f * seg(p, 0.1f, 0.2f), a.t)
            tagAt(a.tag("fsihdad3", 0, 0), Offset(w * 0.26f, h * 0.26f), f * seg(p, 0.05f, 0.2f))
            for (k in 0 until 3) qIcon("drop", Offset(w * (0.68f + 0.06f * k), h * (0.4f + 0.05f * ((a.t + k * 0.3f) % 1f))), w * 0.03f, Color(0xFF6FB8E8), f * seg(p, 0.45f, 0.55f), a.t)
            qIcon("check", Offset(w * 0.74f, h * 0.6f), w * 0.06f, Qn.Jade, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("fsihdad3", 0, 1), Offset(w * 0.74f, h * 0.26f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ fs-taziya ═════════════
internal fun DrawScope.fstaziyaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fstaziya", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.25f, h * 0.66f), w * 0.2f, Qn.Parch, f, a.t)
            mood153(Offset(w * 0.25f, h * 0.62f), w * 0.12f, 0, f)
            val x = mix(w * 0.85f, w * 0.45f, seg(p, 0.1f, 0.5f))
            walker153(Offset(x, h * 0.8f), h * 0.17f, Qn.Person, f, a.t * 0.7f, -1f)
            pot164(Offset(x - h * 0.06f, h * 0.7f), w * 0.06f, f, a.t)
            tagAt(a.tag("fstaziya0", 0, 0), Offset(w * 0.6f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("fstaziya0", 0, 1), Offset(w * 0.25f, h * 0.38f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.5f, h * 0.58f), w * 0.24f, Qn.Parch, f, a.t)
            for (k in 0 until 7) figure(Offset(w * (0.2f + 0.1f * k), h * 0.86f), h * 0.12f, Dim145, f * seg(p, 0.15f + 0.03f * k, 0.25f + 0.03f * k))
            pot164(Offset(w * 0.5f, h * 0.74f), w * 0.1f, f * seg(p, 0.3f, 0.4f), a.t)
            tagAt(a.tag("fstaziya1", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fstaziya1", 0, 1), Offset(w * 0.5f, h * 0.38f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Ember)
            qIcon("cross", Offset(w * 0.5f, h * 0.66f), w * 0.16f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.7f, h * 0.4f), w * 0.07f, a, "fstaziya2", 0, f * seg(p, 0.02f, 0.15f))
            speech153(Offset(w * 0.6f, h * 0.4f), w * 0.04f, V153.Wave, f * seg(p, 0.15f, 0.25f), a.t, -1f)
            for (k in 0 until 4) figure(Offset(w * (0.18f + 0.08f * k), h * 0.8f), h * 0.13f, Dim145, f)
            qIcon("cross", Offset(w * 0.3f, h * 0.58f), w * 0.08f, Qn.Rose, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("fstaziya2", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val night = seg(p, 0.4f, 0.7f)
            sun12(Offset(w * 0.8f, mix(h * 0.2f, h * 0.6f, night)), w * 0.035f, f * (1f - night))
            moon12(Offset(w * 0.2f, mix(h * 0.5f, h * 0.2f, night)), w * 0.03f, f * night)
            for (k in 0 until 2) figure(Offset(w * (0.62f + 0.1f * k), h * 0.8f), h * 0.16f, Qn.Person, f, arms = 0.4f)
            pot164(Offset(w * 0.45f, h * 0.8f), w * 0.1f, f, a.t)
            tagAt(a.tag("fstaziya3", 0, 0), Offset(w * 0.67f, h * 0.44f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fstaziya3", 0, 1), Offset(w * 0.45f, h * 0.3f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fs-aqiqa ═════════════
internal fun DrawScope.fsaqiqaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fsaqiqa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { day164() },
        { p, f ->
            qIcon("child", Offset(w * 0.7f, h * 0.66f), w * 0.14f, Qn.Person, f, a.t)
            sheep26(Offset(w * 0.32f, h * 0.74f), w * 0.12f, Cloth164, f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("fsaqiqa0", 0, 0), Offset(w * 0.32f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fsaqiqa0", 0, 1), Offset(w * 0.7f, h * 0.44f), f * seg(p, 0.25f, 0.4f))
            tagAt(a.tag("fsaqiqa0", 0, 2), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            qIcon("child", Offset(w * 0.5f, h * 0.68f), w * 0.14f, Qn.Person, f, a.t)
            tagAt(a.tag("fsaqiqa1", 0, 0), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.05f, 0.2f))
            dots164(Offset(w * 0.86f, h * 0.3f), 7, w * 0.12f, w * 0.025f, (seg(p, 0.15f, 0.45f) * 7f).toInt(), f)
            tagAt(a.tag("fsaqiqa1", 0, 1), Offset(w * 0.14f, h * 0.44f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
            softGlow(Offset(w * 0.5f, h * 0.58f), w * 0.1f, Qn.GoldLight, f * seg(p, 0.6f, 0.75f) * 0.6f)
            tagAt(a.tag("fsaqiqa1", 0, 2), Offset(w * 0.82f, h * 0.5f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            qIcon("child", Offset(w * 0.75f, h * 0.48f), w * 0.1f, Qn.Person, f, a.t)
            sheep26(Offset(w * 0.68f, h * 0.76f), w * 0.09f, Cloth164, f * seg(p, 0.1f, 0.2f))
            sheep26(Offset(w * 0.84f, h * 0.76f), w * 0.09f, Cloth164, f * seg(p, 0.15f, 0.25f))
            tagAt(a.tag("fsaqiqa2", 0, 0), Offset(w * 0.75f, h * 0.24f), f * seg(p, 0.1f, 0.25f))
            woman153(Offset(w * 0.25f, h * 0.56f), h * 0.1f, Woman164, f * seg(p, 0.45f, 0.55f))
            sheep26(Offset(w * 0.25f, h * 0.76f), w * 0.09f, Cloth164, f * seg(p, 0.5f, 0.6f))
            tagAt(a.tag("fsaqiqa2", 0, 1), Offset(w * 0.25f, h * 0.24f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            sirajMunir(Offset(w * 0.5f, h * 0.3f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.5f, h * 0.2f))
            plain97(Offset(w * 0.75f, h * 0.44f), w * 0.07f, a, "fsaqiqa3", 0, f * seg(p, 0.1f, 0.25f))
            sheep26(Offset(w * 0.3f, h * 0.76f), w * 0.1f, Cloth164, f * seg(p, 0.4f, 0.5f))
            sheep26(Offset(w * 0.5f, h * 0.76f), w * 0.1f, Cloth164, f * seg(p, 0.45f, 0.55f))
            tagAt(a.tag("fsaqiqa3", 0, 1), Offset(w * 0.4f, h * 0.56f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fs-tasmiya ═════════════
internal fun DrawScope.fstasmiyaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fstasmiya", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            tagAt(a.tag("fstasmiya0", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            qIcon("child", Offset(w * 0.5f, h * 0.7f), w * 0.14f, Qn.Person, f, a.t)
            softGlow(Offset(w * 0.5f, h * 0.62f), w * 0.12f, Qn.GoldLight, f * seg(p, 0.4f, 0.6f) * 0.6f)
            tagAt(a.tag("fstasmiya0", 0, 1), Offset(w * 0.72f, h * 0.4f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
            tagAt(a.tag("fstasmiya0", 0, 2), Offset(w * 0.28f, h * 0.4f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            lawBook153(Offset(w * 0.72f, h * 0.5f), w * 0.12f, f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fstasmiya1", 0, 0), Offset(w * 0.72f, h * 0.28f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("fstasmiya1", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.25f, 0.4f))
            tagAt(a.tag("fstasmiya1", 0, 2), Offset(w * 0.3f, h * 0.56f), f * seg(p, 0.45f, 0.6f))
            qIcon("cross", Offset(w * 0.3f, h * 0.56f), w * 0.1f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                val c = Offset(w * (0.78f - 0.28f * k), h * 0.34f)
                tagAt(a.tag("fstasmiya2", 0, k), c, f * seg(p, 0.05f + 0.15f * k, 0.2f + 0.15f * k))
                qIcon("cross", c + Offset(0f, h * 0.12f), w * 0.05f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
            }
            figure(Offset(w * 0.7f, h * 0.84f), h * 0.15f, Qn.Person, f)
            figure(Offset(w * 0.3f, h * 0.84f), h * 0.15f, Qn.Person, f, face = 1f)
            speech153(Offset(w * 0.62f, h * 0.7f), w * 0.04f, V153.Wave, f * seg(p, 0.6f, 0.7f), a.t, -1f)
            speech153(Offset(w * 0.38f, h * 0.7f), w * 0.04f, V153.Wave, f * seg(p, 0.75f, 0.85f), a.t, 1f)
        },
        { p, f ->
            veil131(f)
            qIcon("scale", Offset(w * 0.5f, h * 0.5f), w * 0.2f, Qn.Gold, f, a.t)
            qIcon("child", Offset(w * 0.75f, h * 0.76f), w * 0.1f, Qn.Person, f, a.t)
            tagAt(a.tag("fstasmiya3", 0, 0), Offset(w * 0.75f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            drawCircle(Color(0xFFD8DCE4), w * 0.03f, Offset(w * 0.36f, h * 0.56f), alpha = f * seg(p, 0.3f, 0.4f))
            tagAt(a.tag("fstasmiya3", 0, 1), Offset(w * 0.3f, h * 0.24f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            figure(Offset(w * 0.22f, h * 0.84f), h * 0.14f, Qn.Person, f * seg(p, 0.6f, 0.7f), face = 1f)
            tagAt(a.tag("fstasmiya3", 0, 2), Offset(w * 0.3f, h * 0.92f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ fs-hadana ═════════════
internal fun DrawScope.fshadanaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fshadana", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.6f, h * 0.82f), h * 0.22f, Woman164, f)
            qIcon("child", Offset(w * 0.48f, h * 0.76f), w * 0.08f, Qn.Person, f, a.t)
            softGlow(Offset(w * 0.52f, h * 0.7f), w * 0.14f, Qn.GoldLight, f * seg(p, 0.3f, 0.45f) * 0.5f)
            row131(a, "fshadana0", 3, h * 0.24f, p, f, from = 0.05f, step = 0.25f)
        },
        { p, f ->
            veil131(f)
            row131(a, "fshadana1", 3, h * 0.22f, p, f, from = 0.05f, step = 0.12f)
            woman153(Offset(w * 0.7f, h * 0.84f), h * 0.2f, Woman164, f)
            qIcon("child", Offset(w * 0.6f, h * 0.8f), w * 0.07f, Qn.Person, f, a.t)
            sirajMunir(Offset(w * 0.3f, h * 0.56f), w * 0.012f, f * seg(p, 0.45f, 0.55f), a.t, nameAt = Offset(w * 0.3f, h * 0.46f))
            mercy153(Offset(w * 0.66f, h * 0.84f), f * seg(p, 0.6f, 0.75f), a.t)
            tagAt(a.tag("fshadana1", 0, 3), Offset(w * 0.5f, h * 0.38f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.75f, h * 0.34f), w * 0.07f, a, "fshadana2", 0, 1, f * seg(p, 0.02f, 0.15f))
            woman153(Offset(w * 0.5f, h * 0.84f), h * 0.18f, Woman164, f * seg(p, 0.1f, 0.2f))
            qIcon("child", Offset(mix(w * 0.66f, w * 0.42f, seg(p, 0.6f, 0.8f)), h * 0.8f), w * 0.07f, Qn.Person, f, a.t)
            close97(Offset(w * 0.25f, h * 0.34f), w * 0.07f, a, "fshadana2", 1, 0, f * seg(p, 0.3f, 0.45f))
            speech153(Offset(w * 0.33f, h * 0.34f), w * 0.04f, V153.Wave, f * seg(p, 0.45f, 0.55f), a.t, 1f)
            tagAt(a.tag("fshadana2", 0, 2), Offset(w * 0.5f, h * 0.56f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.75f, h * 0.66f), w * 0.16f, Qn.Parch, f, a.t)
            qIcon("house", Offset(w * 0.25f, h * 0.66f), w * 0.16f, Qn.Parch, f, a.t)
            woman153(Offset(w * 0.25f, h * 0.86f), h * 0.16f, Woman164, f)
            qIcon("child", Offset(w * 0.36f, h * 0.84f), w * 0.06f, Qn.Person, f, a.t)
            tagAt(a.tag("fshadana3", 0, 0), Offset(w * 0.36f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fshadana3", 0, 1), Offset(w * 0.25f, h * 0.44f), f * seg(p, 0.25f, 0.4f), ink = ArtInk.Jade)
            figure(Offset(w * 0.75f, h * 0.86f), h * 0.16f, Qn.Person, f)
            qIcon("coin", Offset(mix(w * 0.66f, w * 0.42f, seg(p, 0.55f, 0.8f)), h * 0.74f), w * 0.04f, Qn.Gold, f * seg(p, 0.5f, 0.55f), a.t)
            tagAt(a.tag("fshadana3", 0, 2), Offset(w * 0.72f, h * 0.44f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}
