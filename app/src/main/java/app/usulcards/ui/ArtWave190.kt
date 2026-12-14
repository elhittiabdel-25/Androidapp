package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 190 (2026-12-14): «أعلام الصحابة», part 2: the ten promised Paradise, then Talha, al-Zubayr, Sa'd, Abd
 * al-Rahman ibn Awf, Abu Ubayda, Sa'id ibn Zayd. Rows read right to left. Codex: the four caliphs as their own
 * roundels (k = 0..3), the other six as plain roundels; the Prophet ﷺ only as a named light; women only as covered
 * silhouettes; tags holding the Name of Allah sit at the top.
 */

/** An arrow in flight along [from]→[to] at progress [p]. */
private fun DrawScope.arrow190(from: Offset, to: Offset, p: Float, alpha: Float) {
    if (alpha <= 0.01f || p <= 0f) return
    val head = from + (to - from) * p
    val dir = (to - from) / (to - from).getDistance()
    val tail = head - dir * size.width * 0.08f
    drawLine(Color(0xFF8A6A40), tail, head, size.width * 0.006f, alpha = alpha)
    val n = Offset(-dir.y, dir.x) * size.width * 0.012f
    val back = head - dir * size.width * 0.02f
    drawPath(Path().apply { moveTo(head.x, head.y); lineTo(back.x + n.x, back.y + n.y); lineTo(back.x - n.x, back.y - n.y); close() }, Qn.GoldLight, alpha = alpha)
}

/** A small walled garden with palms, given away. */
private fun DrawScope.orchard190(foot: Offset, s: Float, alpha: Float, t: Float) {
    if (alpha <= 0.01f) return
    drawRect(Color(0xFF8A7A66), Offset(foot.x - s, foot.y - s * 0.25f), Size(s * 2f, s * 0.25f), alpha = alpha)
    for (k in 0 until 3) qIcon("tree", Offset(foot.x + (k - 1) * s * 0.6f, foot.y - s * 0.55f), s * 0.6f, Qn.Leaf, alpha, t)
}

/** A plot of land with a pit in it. */
private fun DrawScope.land190(c: Offset, s: Float, pit: Float, alpha: Float) {
    if (alpha <= 0.01f) return
    drawOval(Color(0xFF6B4F35), Offset(c.x - s, c.y - s * 0.25f), Size(s * 2f, s * 0.5f), alpha = alpha)
    for (k in 0 until 5) drawLine(Color(0xFF5A4028), Offset(c.x - s * 0.8f + k * s * 0.4f, c.y - s * 0.18f), Offset(c.x - s * 0.7f + k * s * 0.4f, c.y + s * 0.18f), s * 0.02f, alpha = alpha * 0.7f)
    if (pit > 0f) drawOval(Color(0xFF120E0A), Offset(c.x + s * 0.3f - s * 0.25f * pit, c.y - s * 0.1f * pit), Size(s * 0.5f * pit, s * 0.2f * pit), alpha = alpha)
}

private fun DrawScope.shake190(a: ArtCtx, p: Float): Float = kotlin.math.sin(a.t * 30f) * size.width * 0.004f * (1f - seg(p, 0.25f, 0.4f))

// ═════════════ sh-ashara ═════════════
internal fun DrawScope.shasharaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shashara", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) close97(Offset(w * (0.83f - 0.22f * k), h * 0.55f), w * 0.09f, a, "shashara0", k, k, f * seg(p, 0.05f + 0.2f * k, 0.2f + 0.2f * k))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) close97(Offset(w * (0.83f - 0.22f * k), h * 0.3f), w * 0.05f, a, "shashara0", k, k, 0.6f * f)
            for (k in 0 until 3) plain97(Offset(w * (0.78f - 0.28f * k), h * 0.66f), w * 0.09f, a, "shashara1", k, f * seg(p, 0.05f + 0.25f * k, 0.2f + 0.25f * k))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) close97(Offset(w * (0.83f - 0.22f * k), h * 0.2f), w * 0.04f, a, "shashara0", k, k, 0.5f * f)
            for (k in 0 until 3) plain97(Offset(w * (0.78f - 0.28f * k), h * 0.4f), w * 0.05f, a, "shashara1", k, 0.5f * f)
            for (k in 0 until 3) plain97(Offset(w * (0.78f - 0.28f * k), h * 0.7f), w * 0.09f, a, "shashara2", k, f * seg(p, 0.05f + 0.25f * k, 0.2f + 0.25f * k))
        },
        { p, f ->
            veil131(f)
            qIcon("mountain", Offset(w * 0.5f + shake190(a, p), h * 0.78f), w * 0.5f, Qn.Soil, f, a.t)
            sirajMunir(Offset(w * 0.5f, h * 0.5f), w * 0.011f, f, a.t, named = false)
            garden153(0.4f * f * seg(p, 0.5f, 0.8f), a.t)
            tagAt(a.tag("shashara3", 0, 0), Offset(w * 0.78f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shashara3", 0, 1), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ sh-talha ═════════════
internal fun DrawScope.shtalhaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shtalha", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.5f, h * 0.55f), w * 0.14f, a, "shtalha0", 0, f * seg(p, 0.05f, 0.3f))
        },
        { p, f ->
            veil131(f)
            qIcon("mountain", Offset(w * 0.5f, h * 0.84f), w * 0.6f, Qn.Soil, 0.7f * f, a.t)
            sirajMunir(Offset(w * 0.5f, h * 0.5f), w * 0.011f, f, a.t, nameAt = Offset(w * 0.5f, h * 0.37f))
            plain97(Offset(w * 0.68f, h * 0.56f), w * 0.06f, a, "shtalha1", 1, f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("shtalha1", 0, 0), Offset(w * 0.24f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            for (k in 0 until 4) arrow190(Offset(w * (0.05f + 0.02f * k), h * (0.3f + 0.12f * k)), Offset(w * 0.42f, h * 0.52f), seg(p, 0.6f + 0.06f * k, 0.8f + 0.06f * k), f)
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.7f, h * 0.55f), w * 0.011f, f, a.t, named = false)
            hands12(Offset(w * 0.5f, h * 0.6f), w * 0.12f, Qn.Person, f * seg(p, 0.05f, 0.2f))
            for (k in 0 until 3) arrow190(Offset(w * 0.05f, h * (0.4f + 0.1f * k)), Offset(w * 0.46f, h * (0.55f + 0.03f * k)), seg(p, 0.2f + 0.08f * k, 0.4f + 0.08f * k), f)
            tagAt(a.tag("shtalha2", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("shtalha2", 0, 1), Offset(w * 0.3f, h * 0.82f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            garden153(0.55f * f * seg(p, 0.4f, 0.7f), a.t)
            plain97(Offset(w * 0.68f, h * 0.56f), w * 0.1f, a, "shtalha0", 0, f)
            tagAt(a.tag("shtalha3", 0, 0), Offset(w * 0.68f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("shtalha3", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ sh-zubayr ═════════════
internal fun DrawScope.shzubayrScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shzubayr", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.68f, h * 0.55f), w * 0.12f, a, "shzubayr0", 0, f * seg(p, 0.05f, 0.25f))
            woman153(Offset(w * 0.3f, h * 0.86f), h * 0.22f, Qn.Parch, f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("shzubayr0", 0, 1), Offset(w * 0.3f, h * 0.48f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 5) qIcon("flame", Offset(w * (0.12f + 0.08f * k), h * 0.86f), w * 0.04f, Qn.Ember, 0.7f * f, a.t)
            sirajMunir(Offset(w * 0.74f, h * 0.5f), w * 0.011f, f, a.t, nameAt = Offset(w * 0.74f, h * 0.37f))
            for (k in 0 until 3) {
                val fk = f * seg(p, 0.25f + 0.2f * k, 0.35f + 0.2f * k)
                qIcon("speech", Offset(w * (0.56f - 0.12f * k), h * 0.58f), w * 0.06f, Qn.Gold, fk, a.t)
            }
            tagAt(a.tag("shzubayr1", 0, 0), Offset(w * 0.26f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shzubayr1", 0, 1), Offset(w * 0.4f, h * 0.72f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.32f, h * 0.58f), w * 0.11f, a, "shzubayr0", 0, f)
            sirajMunir(Offset(w * 0.7f, h * 0.55f), w * 0.011f, f, a.t, named = false)
            tagAt(a.tag("shzubayr2", 0, 0), Offset(w * 0.7f, h * 0.32f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shzubayr2", 0, 1), Offset(w * 0.32f, h * 0.84f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) qIcon("check", Offset(w * (0.82f - 0.08f * k), h * 0.6f), w * 0.05f, Qn.Jade, f * seg(p, 0.05f + 0.08f * k, 0.12f + 0.08f * k), a.t)
            qIcon("people", Offset(w * 0.3f, h * 0.6f), w * 0.14f, Qn.Gold, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("shzubayr3", 0, 0), Offset(w * 0.74f, h * 0.38f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shzubayr3", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ sh-saad ═════════════
internal fun DrawScope.shsaadScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shsaad", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.68f, h * 0.55f), w * 0.12f, a, "shsaad0", 0, f * seg(p, 0.05f, 0.25f))
            qIcon("hourglass", Offset(w * 0.3f, h * 0.58f), w * 0.1f, Qn.GoldLight, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("shsaad0", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.8f, h * 0.6f), w * 0.07f, a, "shsaad0", 0, f)
            arrow190(Offset(w * 0.72f, h * 0.6f), Offset(w * 0.12f, h * 0.5f), seg(p, 0.4f, 0.8f), f)
            tagAt(a.tag("shsaad1", 0, 0), Offset(w * 0.66f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shsaad1", 0, 1), Offset(w * 0.3f, h * 0.72f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.72f, h * 0.52f), w * 0.011f, f, a.t, nameAt = Offset(w * 0.72f, h * 0.39f))
            plain97(Offset(w * 0.3f, h * 0.6f), w * 0.09f, a, "shsaad0", 0, f)
            for (k in 0 until 2) arrow190(Offset(w * 0.24f, h * (0.62f + 0.03f * k)), Offset(w * 0.02f, h * (0.4f + 0.1f * k)), seg(p, 0.3f + 0.2f * k, 0.55f + 0.2f * k), f)
            tagAt(a.tag("shsaad2", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            dua153(Offset(w * 0.5f, h * 0.7f), w * 0.12f, Qn.Parch, f, a.t)
            softGlow(Offset(w * 0.5f, h * 0.3f), w * 0.16f, Qn.GoldLight, 0.5f * f * seg(p, 0.4f, 0.6f))
            tagAt(a.tag("shsaad3", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("shsaad3", 0, 1), Offset(w * 0.5f, h * 0.44f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ sh-awf ═════════════
internal fun DrawScope.shawfScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shawf", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.68f, h * 0.55f), w * 0.12f, a, "shawf0", 0, f * seg(p, 0.05f, 0.25f))
            sirajMunir(Offset(w * 0.3f, h * 0.5f), w * 0.011f, f * seg(p, 0.45f, 0.6f), a.t, named = false)
            tagAt(a.tag("shawf0", 0, 1), Offset(w * 0.3f, h * 0.74f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 6) qIcon("mat", Offset(w * (0.2f + 0.12f * k), h * 0.8f), w * 0.08f, Qn.TealLight, 0.8f * f, a.t)
            plain97(Offset(w * 0.5f, h * 0.48f), w * 0.07f, a, "shawf0", 0, f)
            sirajMunir(Offset(w * 0.5f, h * 0.66f), w * 0.009f, f * seg(p, 0.45f, 0.6f), a.t, named = false)
            tagAt(a.tag("shawf1", 0, 0), Offset(w * 0.8f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shawf1", 0, 1), Offset(w * 0.24f, h * 0.56f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            orchard190(Offset(w * 0.7f, h * 0.84f), w * 0.18f, f * seg(p, 0.05f, 0.2f), a.t)
            for (k in 0 until 4) woman153(Offset(w * (0.36f - 0.08f * k), h * 0.86f), h * 0.16f, Qn.Parch, f * seg(p, 0.45f + 0.05f * k, 0.55f + 0.05f * k))
            for (k in 0 until 4) qIcon("coin", Offset(w * (0.36f - 0.08f * k), h * 0.62f), w * 0.04f, Qn.Gold, f * seg(p, 0.55f + 0.05f * k, 0.65f + 0.05f * k), a.t)
            tagAt(a.tag("shawf2", 0, 0), Offset(w * 0.7f, h * 0.42f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shawf2", 0, 1), Offset(w * 0.24f, h * 0.42f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            qIcon("mountain", Offset(w * 0.7f, h * 0.76f), w * 0.3f, Qn.Gold, f * seg(p, 0.05f, 0.25f), a.t)
            qIcon("cup", Offset(w * 0.28f, h * 0.7f), w * 0.07f, Qn.Parch, f * seg(p, 0.45f, 0.6f), a.t)
            softGlow(Offset(w * 0.28f, h * 0.7f), w * 0.1f, Qn.GoldLight, 0.6f * f * seg(p, 0.6f, 0.8f))
            tagAt(a.tag("shawf3", 0, 0), Offset(w * 0.7f, h * 0.38f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("shawf3", 0, 1), Offset(w * 0.28f, h * 0.46f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ sh-ubayda ═════════════
internal fun DrawScope.shubaydaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shubayda", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.5f, h * 0.55f), w * 0.14f, a, "shubayda0", 0, f * seg(p, 0.05f, 0.3f))
        },
        { p, f ->
            veil131(f)
            qIcon("key", Offset(w * 0.7f, h * 0.6f), w * 0.14f, Qn.Gold, f * seg(p, 0.05f, 0.2f), a.t)
            plain97(Offset(w * 0.3f, h * 0.58f), w * 0.1f, a, "shubayda1", 1, f * seg(p, 0.45f, 0.65f))
            tagAt(a.tag("shubayda1", 0, 0), Offset(w * 0.7f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) figure(Offset(w * (0.88f - 0.07f * k), h * 0.86f), h * 0.14f, Dim145, f)
            val go = seg(p, 0.45f, 0.9f)
            plain97(Offset(w * (0.5f - 0.25f * go), h * 0.6f), w * 0.07f, a, "shubayda0", 0, f * seg(p, 0.4f, 0.55f))
            qIcon("key", Offset(w * (0.5f - 0.25f * go), h * 0.75f), w * 0.06f, Qn.Gold, f * seg(p, 0.4f, 0.55f), a.t)
            tagAt(a.tag("shubayda2", 0, 0), Offset(w * 0.2f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shubayda2", 0, 1), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.78f, h * 0.55f), w * 0.08f, a, "shubayda3", 0, 0, f * seg(p, 0.05f, 0.2f))
            close97(Offset(w * 0.5f, h * 0.55f), w * 0.08f, a, "shubayda3", 1, 1, f * seg(p, 0.3f, 0.45f))
            plain97(Offset(w * 0.22f, h * 0.55f), w * 0.08f, a, "shubayda3", 2, f * seg(p, 0.6f, 0.75f))
        },
    )
}

// ═════════════ sh-saeed ═════════════
internal fun DrawScope.shsaeedScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shsaeed", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.68f, h * 0.55f), w * 0.12f, a, "shsaeed0", 0, f * seg(p, 0.05f, 0.25f))
            woman153(Offset(w * 0.3f, h * 0.86f), h * 0.22f, Qn.Parch, f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("shsaeed0", 0, 1), Offset(w * 0.3f, h * 0.48f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            land190(Offset(w * 0.5f, h * 0.78f), w * 0.3f, 0f, f)
            drawRect(Qn.Rose, Offset(w * 0.46f, h * 0.74f), Size(w * 0.08f, h * 0.06f), style = Stroke(w * 0.006f), alpha = f * seg(p, 0.05f, 0.2f))
            for (k in 0 until 7) drawCircle(Dim145, w * (0.04f + 0.035f * k), Offset(w * 0.5f, h * 0.42f), style = Stroke(w * 0.004f), alpha = 0.6f * f * seg(p, 0.45f + 0.05f * k, 0.5f + 0.05f * k))
            tagAt(a.tag("shsaeed1", 0, 0), Offset(w * 0.78f, h * 0.62f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shsaeed1", 0, 1), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            land190(Offset(w * 0.5f, h * 0.84f), w * 0.34f, seg(p, 0.6f, 0.8f), f)
            woman153(Offset(w * 0.4f, h * 0.84f), h * 0.2f, Dim145, f * (1f - seg(p, 0.8f, 0.95f)))
            qIcon("eye", Offset(w * 0.4f, h * 0.48f), w * 0.07f, Dim145, f * seg(p, 0.2f, 0.3f) * (1f - seg(p, 0.45f, 0.6f)), a.t)
            tagAt(a.tag("shsaeed2", 0, 0), Offset(w * 0.74f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shsaeed2", 0, 1), Offset(w * 0.3f, h * 0.3f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.5f, h * 0.6f), w * 0.2f, Qn.Parch, f, a.t)
            for (k in 0 until 10) drawCircle(Qn.Gold, w * 0.012f, Offset(w * (0.27f + 0.05f * k), h * 0.82f), alpha = f * seg(p, 0.2f + 0.05f * k, 0.25f + 0.05f * k))
            tagAt(a.tag("shsaeed3", 0, 0), Offset(w * 0.5f, h * 0.34f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
        },
    )
}
