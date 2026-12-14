package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 191 (2026-12-14): «أعلام الصحابة», part 3: the Prophet's family (Khadija, Fatima, al-Hasan and al-Husayn,
 * Hamza, Ja'far, al-Abbas). Rows read right to left. Codex: the Prophet ﷺ only as a named light; Khadija, Fatima and
 * Ali as close roundels (k = 3), the others as plain roundels; angels only as angel98; Maryam and Asiya only as tags;
 * no animals (the mule of Hunayn is a bridle only); tags holding the Name of Allah sit at the top.
 */

/** A pearl pavilion: a hollow dome of pearl, calm and quiet. */
private fun DrawScope.pearl191(c: Offset, s: Float, alpha: Float, t: Float) {
    if (alpha <= 0.01f) return
    softGlow(c, s * 1.3f, Color(0xFFF4ECDC), 0.5f * alpha)
    drawArc(Color(0xFFF1E9DA), 180f, 180f, true, Offset(c.x - s, c.y - s), Size(s * 2f, s * 2f), alpha = alpha)
    drawRect(Color(0xFFF1E9DA), Offset(c.x - s, c.y), Size(s * 2f, s * 0.5f), alpha = alpha)
    drawArc(Color(0xFFFFFFFF), 200f, 60f, false, Offset(c.x - s * 0.8f, c.y - s * 0.8f), Size(s * 1.6f, s * 1.6f), style = Stroke(s * 0.06f), alpha = alpha * (0.5f + 0.3f * kotlin.math.sin(t * 2f)))
    drawPath(archPath26(c.x, c.y - s * 0.3f, c.y + s * 0.5f, s * 0.3f), Color(0xFFD8CCB4), alpha = alpha)
}

/** A bridle: reins and a ring, held. */
private fun DrawScope.bridle191(c: Offset, s: Float, alpha: Float) {
    if (alpha <= 0.01f) return
    drawCircle(Color(0xFFB8A070), s * 0.12f, c, style = Stroke(s * 0.04f), alpha = alpha)
    drawLine(Color(0xFF6A4A30), c, c + Offset(s * 0.8f, s * 0.5f), s * 0.05f, alpha = alpha)
    drawLine(Color(0xFF6A4A30), c, c + Offset(-s * 0.7f, s * 0.6f), s * 0.05f, alpha = alpha)
}

/** Rain falling from a cloud: [rain] 0..1. */
private fun DrawScope.rain191(c: Offset, s: Float, rain: Float, alpha: Float, t: Float) {
    if (alpha <= 0.01f) return
    qIcon("cloud", c, s, Qn.ParchLow, alpha, t)
    for (k in 0 until 9) {
        val ph = (t * 1.2f + k * 0.13f) % 1f
        val x = c.x + (k - 4) * s * 0.12f
        drawLine(Color(0xFF6FB8D8), Offset(x, c.y + s * 0.3f + ph * s * 1.2f), Offset(x - s * 0.03f, c.y + s * 0.42f + ph * s * 1.2f), s * 0.025f, alpha = alpha * rain)
    }
}

// ═════════════ um-khadija ═════════════
internal fun DrawScope.umkhadijaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "umkhadija", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.7f, h * 0.55f), w * 0.12f, a, "umkhadija0", 0, 3, f * seg(p, 0.05f, 0.25f))
            qIcon("light", Offset(w * 0.32f, h * 0.5f), w * 0.1f, Qn.GoldLight, f * seg(p, 0.35f, 0.5f), a.t)
            tagAt(a.tag("umkhadija0", 0, 1), Offset(w * 0.32f, h * 0.7f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
            tagAt(a.tag("umkhadija0", 0, 2), Offset(w * 0.32f, h * 0.3f), f * seg(p, 0.65f, 0.8f))
        },
        { p, f ->
            veil131(f)
            angel98(Offset(w * 0.74f, h * 0.44f), w * 0.08f, f * seg(p, 0.05f, 0.2f))
            sirajMunir(Offset(w * 0.5f, h * 0.56f), w * 0.01f, f, a.t, named = false)
            pearl191(Offset(w * 0.26f, h * 0.68f), w * 0.12f, f * seg(p, 0.5f, 0.7f), a.t)
            tagAt(a.tag("umkhadija1", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Gold)
            tagAt(a.tag("umkhadija1", 0, 1), Offset(w * 0.26f, h * 0.88f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) qIcon("star", Offset(w * (0.14f + 0.24f * k), h * 0.22f), w * 0.03f, Qn.GoldLight, 0.7f * f, a.t)
            tagAt(a.tag("umkhadija2", 0, 0), Offset(w * 0.7f, h * 0.5f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            close97(Offset(w * 0.3f, h * 0.55f), w * 0.1f, a, "umkhadija0", 0, 3, f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.72f, h * 0.55f), w * 0.09f, a, "umkhadija0", 0, 3, f)
            qIcon("check", Offset(w * 0.72f, h * 0.36f), w * 0.05f, Qn.Jade, f * seg(p, 0.1f, 0.2f), a.t)
            pearl191(Offset(w * 0.3f, h * 0.66f), w * 0.13f, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("umkhadija3", 0, 0), Offset(w * 0.72f, h * 0.8f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("umkhadija3", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ sh-fatima ═════════════
internal fun DrawScope.shfatimaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shfatima", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.5f, h * 0.44f), w * 0.12f, a, "shfatima0", 0, 3, f * seg(p, 0.05f, 0.25f))
            close97(Offset(w * 0.78f, h * 0.7f), w * 0.07f, a, "shfatima0", 1, 3, f * seg(p, 0.3f, 0.45f))
            plain97(Offset(w * 0.22f, h * 0.72f), w * 0.07f, a, "shfatima0", 2, f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.7f, h * 0.5f), w * 0.011f, f, a.t, nameAt = Offset(w * 0.7f, h * 0.37f))
            close97(Offset(w * 0.3f, h * 0.55f), w * 0.1f, a, "shfatima0", 0, 3, f * seg(p, 0.05f, 0.25f))
            for (k in 0 until 4) drawCircle(Qn.GoldLight, w * 0.008f, Offset(w * (0.38f + 0.06f * k), h * 0.55f), alpha = f * seg(p, 0.35f + 0.08f * k, 0.45f + 0.08f * k))
            tagAt(a.tag("shfatima1", 0, 0), Offset(w * 0.3f, h * 0.8f), f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("shfatima1", 0, 1), Offset(w * 0.7f, h * 0.76f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val meet = seg(p, 0.1f, 0.5f)
            sirajMunir(Offset(w * (0.78f - 0.14f * meet), h * 0.52f), w * 0.011f, f, a.t, named = false)
            close97(Offset(w * (0.22f + 0.14f * meet), h * 0.55f), w * 0.09f, a, "shfatima0", 0, 3, f)
            qIcon("heart", Offset(w * 0.5f, h * 0.36f), w * 0.07f, Qn.Rose, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("shfatima2", 0, 0), Offset(w * 0.72f, h * 0.8f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shfatima2", 0, 1), Offset(w * 0.3f, h * 0.8f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            garden153(0.55f * f * seg(p, 0.2f, 0.5f), a.t)
            angel98(Offset(w * 0.72f, h * 0.36f), w * 0.07f, f * seg(p, 0.05f, 0.2f))
            close97(Offset(w * 0.4f, h * 0.48f), w * 0.1f, a, "shfatima0", 0, 3, f * seg(p, 0.2f, 0.4f))
            tagAt(a.tag("shfatima3", 0, 0), Offset(w * 0.4f, h * 0.76f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ sh-hasanayn ═════════════
internal fun DrawScope.shhasanaynScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shhasanayn", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.68f, h * 0.55f), w * 0.11f, a, "shhasanayn0", 0, f * seg(p, 0.05f, 0.25f))
            plain97(Offset(w * 0.32f, h * 0.55f), w * 0.11f, a, "shhasanayn0", 1, f * seg(p, 0.45f, 0.65f))
        },
        { p, f ->
            veil131(f)
            garden153(0.6f * f, a.t)
            plain97(Offset(w * 0.64f, h * 0.44f), w * 0.07f, a, "shhasanayn0", 0, f)
            plain97(Offset(w * 0.36f, h * 0.44f), w * 0.07f, a, "shhasanayn0", 1, f)
            tagAt(a.tag("shhasanayn1", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.6f, h * 0.6f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.6f, h * 0.76f))
            plain97(Offset(w * 0.68f, h * 0.4f), w * 0.06f, a, "shhasanayn0", 0, f * seg(p, 0.1f, 0.25f))
            qIcon("heart", Offset(w * 0.3f, h * 0.5f), w * 0.09f, Qn.Rose, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("shhasanayn2", 0, 0), Offset(w * 0.84f, h * 0.28f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shhasanayn2", 0, 1), Offset(w * 0.3f, h * 0.72f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 5) qIcon("mat", Offset(w * (0.2f + 0.15f * k), h * 0.82f), w * 0.09f, Qn.TealLight, 0.8f * f, a.t)
            sirajMunir(Offset(w * 0.5f, h * 0.74f), w * 0.011f, f, a.t, named = false)
            plain97(Offset(w * 0.44f, h * 0.6f), w * 0.05f, a, "shhasanayn0", 0, f * seg(p, 0.1f, 0.25f))
            plain97(Offset(w * 0.56f, h * 0.6f), w * 0.05f, a, "shhasanayn0", 1, f * seg(p, 0.15f, 0.3f))
            tagAt(a.tag("shhasanayn3", 0, 0), Offset(w * 0.78f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shhasanayn3", 0, 1), Offset(w * 0.24f, h * 0.4f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ sh-hamza ═════════════
internal fun DrawScope.shhamzaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shhamza", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.68f, h * 0.55f), w * 0.12f, a, "shhamza0", 0, f * seg(p, 0.05f, 0.25f))
            woman153(Offset(w * 0.3f, h * 0.86f), h * 0.22f, Qn.Parch, f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("shhamza0", 0, 1), Offset(w * 0.3f, h * 0.48f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            qIcon("mountain", Offset(w * 0.5f, h * 0.86f), w * 0.6f, Qn.Soil, 0.7f * f, a.t)
            sirajMunir(Offset(w * 0.34f, h * 0.56f), w * 0.011f, f, a.t, named = false)
            plain97(Offset(w * 0.6f, h * 0.56f), w * 0.08f, a, "shhamza0", 0, f)
            tagAt(a.tag("shhamza1", 0, 0), Offset(w * 0.8f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shhamza1", 0, 1), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            garden153(0.5f * f * seg(p, 0.2f, 0.5f), a.t)
            plain97(Offset(w * 0.5f, h * 0.5f), w * 0.12f, a, "shhamza0", 0, f)
            qIcon("crown", Offset(w * 0.5f, h * 0.3f), w * 0.08f, Qn.Gold, f * seg(p, 0.3f, 0.45f), a.t)
            tagAt(a.tag("shhamza2", 0, 0), Offset(w * 0.5f, h * 0.78f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.72f, h * 0.5f), w * 0.09f, a, "shhamza3", 0, f * seg(p, 0.05f, 0.2f))
            qIcon("cup", Offset(w * 0.72f, h * 0.76f), w * 0.07f, Dim145, f * seg(p, 0.1f, 0.25f), a.t)
            for (k in 0 until 3) qIcon("drop", Offset(w * (0.68f + 0.04f * k), h * (0.6f + 0.02f * k)), w * 0.02f, Qn.Lapis, f * seg(p, 0.6f + 0.05f * k, 0.7f + 0.05f * k), a.t)
            plain97(Offset(w * 0.3f, h * 0.5f), w * 0.09f, a, "shhamza0", 0, f * seg(p, 0.4f, 0.55f))
            tagAt(a.tag("shhamza3", 0, 1), Offset(w * 0.3f, h * 0.74f), f * seg(p, 0.45f, 0.6f))
        },
    )
}

// ═════════════ sh-jafar ═════════════
internal fun DrawScope.shjafarScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shjafar", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.68f, h * 0.55f), w * 0.12f, a, "shjafar0", 0, f * seg(p, 0.05f, 0.25f))
            close97(Offset(w * 0.3f, h * 0.55f), w * 0.09f, a, "shjafar0", 1, 3, f * seg(p, 0.45f, 0.65f))
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.7f, h * 0.5f), w * 0.011f, f, a.t, nameAt = Offset(w * 0.7f, h * 0.37f))
            plain97(Offset(w * 0.3f, h * 0.55f), w * 0.1f, a, "shjafar0", 0, f)
            for (k in 0 until 3) drawCircle(Qn.GoldLight, w * 0.008f, Offset(w * (0.44f + 0.06f * k), h * 0.52f), alpha = f * seg(p, 0.2f + 0.08f * k, 0.3f + 0.08f * k))
            tagAt(a.tag("shjafar1", 0, 0), Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            house86(Offset(w * 0.68f, h * 0.68f), w * 0.24f, Qn.ParchLow, f)
            softGlow(Offset(w * 0.68f, h * 0.68f), w * 0.18f, Qn.GoldLight, 0.5f * f)
            for (k in 0 until 4) figure(Offset(w * (0.42f - 0.08f * k), h * 0.88f), h * 0.12f, Qn.Person, f * seg(p, 0.1f + 0.06f * k, 0.2f + 0.06f * k), walk = a.t * 2f)
            qIcon("cup", Offset(w * 0.5f, h * 0.68f), w * 0.06f, Qn.Parch, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("shjafar2", 0, 0), Offset(w * 0.28f, h * 0.48f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shjafar2", 0, 1), Offset(w * 0.68f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.5f, h * 0.55f), w * 0.11f, a, "shjafar0", 0, f)
            val spread = seg(p, 0.6f, 0.9f)
            for (sx in listOf(-1f, 1f)) for (k in 0 until 4) drawOval(Qn.GoldLight, Offset(w * 0.5f + sx * w * (0.13f + 0.05f * k) - w * 0.04f, h * (0.5f - 0.03f * k)), Size(w * 0.08f, h * 0.03f), alpha = 0.7f * f * spread)
            tagAt(a.tag("shjafar3", 0, 0), Offset(w * 0.8f, h * 0.84f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shjafar3", 0, 1), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.25f, 0.4f))
            tagAt(a.tag("shjafar3", 0, 2), Offset(w * 0.2f, h * 0.84f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ sh-abbas ═════════════
internal fun DrawScope.shabbasScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shabbas", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.5f, h * 0.55f), w * 0.14f, a, "shabbas0", 0, f * seg(p, 0.05f, 0.3f))
        },
        { p, f ->
            veil131(f)
            qIcon("tree", Offset(w * 0.5f, h * 0.7f), w * 0.3f, Qn.Leaf, f, a.t)
            plain97(Offset(w * 0.4f, h * 0.36f), w * 0.06f, a, "shabbas0", 0, f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("shabbas1", 0, 0), Offset(w * 0.8f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("shabbas1", 0, 1), Offset(w * 0.22f, h * 0.6f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 6) figure(Offset(w * (0.1f + 0.06f * k), h * 0.9f), h * 0.1f, Dim145, f * (1f - 0.7f * seg(p, 0.2f, 0.6f)), walk = a.t * 3f)
            sirajMunir(Offset(w * 0.68f, h * 0.5f), w * 0.011f, f, a.t, named = false)
            bridle191(Offset(w * 0.6f, h * 0.62f), w * 0.1f, f * seg(p, 0.3f, 0.45f))
            plain97(Offset(w * 0.5f, h * 0.68f), w * 0.06f, a, "shabbas0", 0, f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("shabbas2", 0, 0), Offset(w * 0.82f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shabbas2", 0, 1), Offset(w * 0.4f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            land191(f, a)
            plain97(Offset(w * 0.5f, h * 0.68f), w * 0.07f, a, "shabbas0", 0, f * seg(p, 0.3f, 0.45f))
            dua153(Offset(w * 0.5f, h * 0.84f), w * 0.07f, Qn.Parch, f * seg(p, 0.35f, 0.5f), a.t)
            rain191(Offset(w * 0.5f, h * 0.3f), w * 0.18f, seg(p, 0.6f, 0.8f), f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("shabbas3", 0, 0), Offset(w * 0.82f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shabbas3", 0, 1), Offset(w * 0.2f, h * 0.5f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Jade)
        },
    )
}

/** Cracked dry ground along the bottom, greening as the rain comes. */
private fun DrawScope.land191(f: Float, a: ArtCtx) {
    val w = size.width
    val h = size.height
    drawRect(Color(0xFF8A6A48), Offset(0f, h * 0.9f), Size(w, h * 0.1f), alpha = f)
    for (k in 0 until 8) drawLine(Color(0xFF5A4028), Offset(w * (0.06f + 0.12f * k), h * 0.91f), Offset(w * (0.1f + 0.12f * k), h * 0.98f), w * 0.004f, alpha = f)
}
