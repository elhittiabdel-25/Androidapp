package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 192 (2026-12-14): «أعلام الصحابة», part 4: Bilal, Ibn Mas'ud, Mu'adh, Ubayy, Abu Hurayra, Khalid, Sa'd ibn
 * Mu'adh. Rows read right to left. Codex: companions as plain roundels (Abu Bakr and Umar keep their own colours);
 * the Prophet ﷺ only as a named light; the Throne is never drawn (only its tag, at the top); no animals.
 */

/** A balance whose right pan sinks under a small weight while a mountain sits on the left. */
private fun DrawScope.scales192(c: Offset, s: Float, tip: Float, alpha: Float, t: Float) {
    if (alpha <= 0.01f) return
    drawLine(Qn.Gold, c, c + Offset(0f, s * 0.9f), s * 0.04f, alpha = alpha)
    val ang = 0.3f * tip
    val dx = s * kotlin.math.cos(ang)
    val dy = s * kotlin.math.sin(ang)
    val right = c + Offset(dx, dy)
    val left = c + Offset(-dx, -dy)
    drawLine(Qn.Gold, left, right, s * 0.04f, alpha = alpha)
    for (end in listOf(left, right)) drawArc(Qn.GoldLight, 0f, 180f, false, Offset(end.x - s * 0.25f, end.y + s * 0.2f), Size(s * 0.5f, s * 0.25f), style = Stroke(s * 0.03f), alpha = alpha)
    qIcon("mountain", left + Offset(0f, s * 0.2f), s * 0.4f, Qn.Soil, alpha, t)
    for (k in 0 until 2) drawLine(Qn.Parch, right + Offset(-s * 0.06f + k * s * 0.12f, s * 0.1f), right + Offset(-s * 0.04f + k * s * 0.1f, s * 0.32f), s * 0.03f, alpha = alpha)
}

/** A cloak spread flat, filling with light. */
private fun DrawScope.cloak192(c: Offset, s: Float, fill: Float, alpha: Float) {
    if (alpha <= 0.01f) return
    val p = Path().apply { moveTo(c.x - s, c.y - s * 0.3f); lineTo(c.x + s, c.y - s * 0.3f); lineTo(c.x + s * 0.8f, c.y + s * 0.4f); lineTo(c.x - s * 0.8f, c.y + s * 0.4f); close() }
    drawPath(p, Color(0xFF7A6A58), alpha = alpha)
    if (fill > 0f) for (k in 0 until 10) drawCircle(Qn.GoldLight, s * 0.05f, Offset(c.x - s * 0.7f + (k % 5) * s * 0.35f, c.y - s * 0.1f + (k / 5) * s * 0.25f), alpha = alpha * seg(fill, k / 12f, k / 12f + 0.2f))
}

private fun DrawScope.sun192(c: Offset, s: Float, alpha: Float) {
    if (alpha <= 0.01f) return
    softGlow(c, s * 2f, Qn.Ember, 0.5f * alpha)
    drawCircle(Color(0xFFF2A54A), s, c, alpha = alpha)
}

// ═════════════ sh-bilal ═════════════
internal fun DrawScope.shbilalScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shbilal", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.68f, h * 0.55f), w * 0.12f, a, "shbilal0", 0, f * seg(p, 0.05f, 0.25f))
            qIcon("check", Offset(w * 0.3f, h * 0.55f), w * 0.08f, Qn.Jade, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("shbilal0", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            sun192(Offset(w * 0.76f, h * 0.24f), w * 0.07f, f)
            drawRect(Color(0xFFC9A26A), Offset(0f, h * 0.84f), Size(w, h * 0.16f), alpha = f)
            plain97(Offset(w * 0.4f, h * 0.72f), w * 0.08f, a, "shbilal0", 0, f)
            for (k in 0 until 4) drawLine(Color(0xFF5A5A66), Offset(w * (0.33f + 0.035f * k), h * 0.64f), Offset(w * (0.33f + 0.035f * k), h * 0.8f), w * 0.012f, alpha = f * seg(p, 0.1f + 0.05f * k, 0.2f + 0.05f * k))
            tagAt(a.tag("shbilal1", 0, 0), Offset(w * 0.7f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shbilal1", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.5f, h * 0.62f), w * 0.11f, a, "shbilal0", 0, f)
            val pulse = 0.5f + 0.5f * kotlin.math.sin(a.t * 3f)
            softGlow(Offset(w * 0.5f, h * 0.62f), w * (0.18f + 0.04f * pulse), Qn.GoldLight, 0.5f * f)
            tagAt(a.tag("shbilal2", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            garden153(0.7f * f, a.t)
            for (k in 0 until 4) {
                val ph = (a.t * 0.5f + k / 4f) % 1f
                drawCircle(Qn.GoldLight, w * 0.01f, Offset(w * (0.3f + 0.4f * ph), h * 0.72f), alpha = f * seg(p, 0.1f, 0.3f) * (1f - ph))
            }
            tagAt(a.tag("shbilal3", 0, 0), Offset(w * 0.74f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            plain97(Offset(w * 0.3f, h * 0.44f), w * 0.08f, a, "shbilal0", 0, f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("shbilal3", 0, 1), Offset(w * 0.3f, h * 0.66f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ sh-masud ═════════════
internal fun DrawScope.shmasudScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shmasud", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("tree", Offset(w * 0.72f, h * 0.66f), w * 0.26f, Qn.Leaf, f, a.t)
            val sway = kotlin.math.sin(a.t * 2.5f) * 0.15f
            figure(Offset(w * 0.42f, h * 0.86f), h * 0.2f, Qn.Person, f * seg(p, 0.3f, 0.45f), lean = sway)
            for (k in 0 until 4) drawLine(Qn.ParchLow, Offset(w * (0.05f + 0.02f * k), h * (0.5f + 0.06f * k)), Offset(w * (0.2f + 0.02f * k), h * (0.5f + 0.06f * k)), w * 0.004f, alpha = 0.6f * f * seg(p, 0.4f, 0.55f))
            tagAt(a.tag("shmasud0", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shmasud0", 0, 1), Offset(w * 0.4f, h * 0.36f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            scales192(Offset(w * 0.5f, h * 0.42f), w * 0.26f, seg(p, 0.2f, 0.6f), f, a.t)
            tagAt(a.tag("shmasud1", 0, 0), Offset(w * 0.76f, h * 0.84f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            tagAt(a.tag("shmasud1", 0, 1), Offset(w * 0.26f, h * 0.84f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.68f, h * 0.62f), w * 0.16f, Qn.Gold, f, a.t)
            qIcon("sprout", Offset(w * 0.68f, h * 0.46f), w * 0.08f, Qn.Leaf, f * seg(p, 0.1f, 0.25f), a.t)
            plain97(Offset(w * 0.3f, h * 0.56f), w * 0.1f, a, "shmasud2", 1, f * seg(p, 0.5f, 0.7f))
            tagAt(a.tag("shmasud2", 0, 0), Offset(w * 0.68f, h * 0.3f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.72f, h * 0.55f), w * 0.09f, a, "shmasud3", 0, 0, f * seg(p, 0.05f, 0.25f))
            close97(Offset(w * 0.32f, h * 0.55f), w * 0.09f, a, "shmasud3", 1, 1, f * seg(p, 0.35f, 0.5f))
            for (k in 0 until 3) drawCircle(Qn.GoldLight, w * 0.008f, Offset(w * (0.6f - 0.08f * k), h * 0.55f), alpha = f * seg(p, 0.25f + 0.05f * k, 0.35f + 0.05f * k))
            tagAt(a.tag("shmasud3", 0, 2), Offset(w * 0.5f, h * 0.82f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ sh-muadh ═════════════
internal fun DrawScope.shmuadhScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shmuadh", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.7f, h * 0.5f), w * 0.011f, f, a.t, nameAt = Offset(w * 0.7f, h * 0.37f))
            plain97(Offset(w * 0.32f, h * 0.55f), w * 0.1f, a, "shmuadh0", 0, f * seg(p, 0.05f, 0.25f))
            qIcon("heart", Offset(w * 0.51f, h * 0.7f), w * 0.07f, Qn.Rose, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("shmuadh0", 0, 1), Offset(w * 0.51f, h * 0.84f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("mat", Offset(w * 0.5f, h * 0.82f), w * 0.14f, Qn.TealLight, f, a.t)
            tagAt(a.tag("shmuadh1", 0, 0), Offset(w * 0.5f, h * 0.62f), f * seg(p, 0.05f, 0.2f))
            for (k in 0 until 3) tagAt(a.tag("shmuadh1", 0, k + 1), Offset(w * (0.78f - 0.28f * k), h * 0.36f), f * seg(p, 0.35f + 0.15f * k, 0.45f + 0.15f * k), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.5f, h * 0.44f), w * 0.1f, a, "shmuadh0", 0, f)
            for (k in 0 until 5) figure(Offset(w * (0.2f + 0.15f * k), h * 0.88f), h * 0.12f, Qn.Person, f * seg(p, 0.05f + 0.04f * k, 0.15f + 0.04f * k))
            tagAt(a.tag("shmuadh2", 0, 0), Offset(w * 0.8f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shmuadh2", 0, 1), Offset(w * 0.5f, h * 0.68f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) {
                val x = w * (0.8f - 0.2f * k)
                figure(Offset(x, h * 0.86f), h * 0.14f, Qn.Person, f * seg(p, 0.05f + 0.08f * k, 0.15f + 0.08f * k))
            }
            qIcon("heart", Offset(w * 0.5f, h * 0.48f), w * 0.08f, Qn.Rose, f * seg(p, 0.4f, 0.55f), a.t)
            softGlow(Offset(w * 0.5f, h * 0.48f), w * 0.22f, Qn.GoldLight, 0.4f * f * seg(p, 0.5f, 0.7f))
            tagAt(a.tag("shmuadh3", 0, 0), Offset(w * 0.74f, h * 0.26f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shmuadh3", 0, 1), Offset(w * 0.28f, h * 0.26f), f * seg(p, 0.55f, 0.7f))
        },
    )
}

// ═════════════ sh-ubayy ═════════════
internal fun DrawScope.shubayyScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shubayy", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.68f, h * 0.55f), w * 0.12f, a, "shubayy0", 0, f * seg(p, 0.05f, 0.25f))
            qIcon("book", Offset(w * 0.3f, h * 0.6f), w * 0.14f, Qn.Gold, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("shubayy0", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.72f, h * 0.5f), w * 0.011f, f, a.t, named = false)
            plain97(Offset(w * 0.32f, h * 0.52f), w * 0.1f, a, "shubayy0", 0, f)
            for (k in 0 until 3) drawCircle(Color(0xFF8FC1E3), w * 0.008f, Offset(w * (0.3f + 0.03f * k), h * (0.66f + 0.05f * seg(p, 0.6f + 0.05f * k, 0.9f))), alpha = f * seg(p, 0.6f + 0.05f * k, 0.7f + 0.05f * k))
            tagAt(a.tag("shubayy1", 0, 0), Offset(w * 0.72f, h * 0.28f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("shubayy1", 0, 1), Offset(w * 0.32f, h * 0.3f), f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("shubayy1", 0, 2), Offset(w * 0.32f, h * 0.86f), f * seg(p, 0.65f, 0.8f))
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.5f, h * 0.6f), w * 0.2f, Qn.Gold, f, a.t)
            softGlow(Offset(w * 0.5f, h * 0.58f), w * 0.2f, Qn.GoldLight, 0.6f * f * seg(p, 0.35f, 0.55f))
            tagAt(a.tag("shubayy2", 0, 0), Offset(w * 0.78f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shubayy2", 0, 1), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
            tagAt(a.tag("shubayy2", 0, 2), Offset(w * 0.22f, h * 0.84f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            qIcon("mat", Offset(w * 0.72f, h * 0.7f), w * 0.14f, Qn.TealLight, f * seg(p, 0.05f, 0.2f), a.t)
            qIcon("bed", Offset(w * 0.3f, h * 0.7f), w * 0.2f, Qn.ParchLow, f * seg(p, 0.45f, 0.6f), a.t)
            qIcon("moon", Offset(w * 0.24f, h * 0.36f), w * 0.07f, Qn.GoldLight, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("shubayy3", 0, 0), Offset(w * 0.72f, h * 0.44f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shubayy3", 0, 1), Offset(w * 0.36f, h * 0.48f), f * seg(p, 0.5f, 0.65f))
        },
    )
}

// ═════════════ sh-hurayra ═════════════
internal fun DrawScope.shhurayraScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shhurayra", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.68f, h * 0.55f), w * 0.12f, a, "shhurayra0", 0, f * seg(p, 0.05f, 0.25f))
            for (k in 0 until 3) qIcon("scroll", Offset(w * (0.36f - 0.08f * k), h * (0.6f - 0.04f * k)), w * 0.08f, Qn.Parch, f * seg(p, 0.45f + 0.06f * k, 0.55f + 0.06f * k), a.t)
            tagAt(a.tag("shhurayra0", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.5f, h * 0.3f), w * 0.011f, f, a.t, named = false)
            cloak192(Offset(w * 0.5f, h * 0.66f), w * 0.22f, seg(p, 0.3f, 0.7f), f)
            tagAt(a.tag("shhurayra1", 0, 0), Offset(w * 0.78f, h * 0.44f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shhurayra1", 0, 1), Offset(w * 0.24f, h * 0.44f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            house86(Offset(w * 0.32f, h * 0.68f), w * 0.22f, Qn.ParchLow, f)
            dua153(Offset(w * 0.72f, h * 0.64f), w * 0.1f, Qn.Parch, f * seg(p, 0.05f, 0.2f), a.t)
            softGlow(Offset(w * 0.32f, h * 0.66f), w * 0.16f, Qn.GoldLight, 0.6f * f * seg(p, 0.5f, 0.7f))
            tagAt(a.tag("shhurayra2", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shhurayra2", 0, 1), Offset(w * 0.32f, h * 0.36f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.5f, h * 0.6f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.5f, h * 0.75f))
            qIcon("heart", Offset(w * 0.28f, h * 0.6f), w * 0.08f, Qn.Jade, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("shhurayra3", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("shhurayra3", 0, 1), Offset(w * 0.28f, h * 0.42f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ sh-khalid ═════════════
internal fun DrawScope.shkhalidScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shkhalid", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.5f, h * 0.55f), w * 0.14f, a, "shkhalid0", 0, f * seg(p, 0.05f, 0.3f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) {
                val x = w * (0.84f - 0.22f * k)
                val on = seg(p, 0.05f + 0.22f * k, 0.15f + 0.22f * k)
                val fall = if (k < 3) seg(p, 0.2f + 0.22f * k, 0.3f + 0.22f * k) else 0f
                plain97(Offset(x, h * 0.55f), w * 0.07f, a, "shkhalid1", k, f * on * (1f - 0.6f * fall))
                drawLine(Color(0xFF6A4A30), Offset(x, h * 0.7f), Offset(x, h * (0.88f - 0.16f * (1f - fall))), w * 0.006f, alpha = f * on)
            }
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.5f, h * 0.62f), w * 0.11f, a, "shkhalid0", 0, f)
            val shine = seg(p, 0.2f, 0.6f)
            drawLine(Color(0xFFD8DCE6), Offset(w * 0.3f, h * 0.86f), Offset(w * 0.7f, h * 0.38f), w * 0.012f, alpha = f * shine)
            softGlow(Offset(w * 0.6f, h * 0.5f), w * 0.1f, Color(0xFFFFFFFF), 0.4f * f * shine)
            tagAt(a.tag("shkhalid2", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.5f, h * 0.55f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.5f, h * 0.42f))
            for (k in 0 until 3) drawCircle(Qn.GoldLight, w * (0.08f + 0.06f * k), Offset(w * 0.5f, h * 0.55f), style = Stroke(w * 0.003f), alpha = 0.6f * f * seg(p, 0.2f + 0.1f * k, 0.35f + 0.1f * k))
            tagAt(a.tag("shkhalid3", 0, 0), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.15f, 0.3f))
        },
    )
}

// ═════════════ sh-muadh-saad ═════════════
internal fun DrawScope.shmuadhsaadScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shmuadhsaad", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.68f, h * 0.55f), w * 0.12f, a, "shmuadhsaad0", 0, f * seg(p, 0.05f, 0.25f))
            qIcon("people", Offset(w * 0.3f, h * 0.62f), w * 0.18f, Qn.Person, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("shmuadhsaad0", 0, 1), Offset(w * 0.3f, h * 0.38f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(0.6f * f)
            val q = (1f - seg(p, 0.5f, 0.9f)) * f * seg(p, 0.1f, 0.25f)
            for (k in 0 until 12) {
                val x = w * (0.08f + 0.075f * k) + kotlin.math.sin(a.t * 25f + k) * w * 0.006f * q
                qIcon("star", Offset(x, h * (0.35f + 0.08f * (k % 3))), w * 0.025f, Qn.GoldLight, f, a.t)
            }
            plain97(Offset(w * 0.5f, h * 0.74f), w * 0.07f, a, "shmuadhsaad0", 0, f)
            tagAt(a.tag("shmuadhsaad1", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val robe = Path().apply { moveTo(w * 0.64f, h * 0.44f); lineTo(w * 0.8f, h * 0.44f); lineTo(w * 0.86f, h * 0.84f); lineTo(w * 0.58f, h * 0.84f); close() }
            drawPath(robe, Color(0xFF4A8A6A), alpha = f * seg(p, 0.05f, 0.2f))
            drawPath(robe, Qn.GoldLight, style = Stroke(w * 0.004f), alpha = f * seg(p, 0.05f, 0.2f))
            garden153(0.5f * f * seg(p, 0.45f, 0.65f), a.t)
            drawRect(Qn.Parch, Offset(w * 0.22f, h * 0.56f), Size(w * 0.14f, w * 0.1f), alpha = f * seg(p, 0.5f, 0.65f))
            softGlow(Offset(w * 0.29f, h * 0.6f), w * 0.12f, Qn.GoldLight, 0.6f * f * seg(p, 0.55f, 0.75f))
            tagAt(a.tag("shmuadhsaad2", 0, 0), Offset(w * 0.72f, h * 0.32f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shmuadhsaad2", 0, 1), Offset(w * 0.29f, h * 0.4f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.7f, h * 0.55f), w * 0.1f, a, "shmuadhsaad0", 0, f)
            drawRect(Qn.Parch, Offset(w * 0.24f, h * 0.52f), Size(w * 0.14f, w * 0.1f), alpha = f * seg(p, 0.45f, 0.6f))
            softGlow(Offset(w * 0.31f, h * 0.56f), w * 0.12f, Qn.GoldLight, 0.6f * f * seg(p, 0.5f, 0.7f))
            tagAt(a.tag("shmuadhsaad3", 0, 0), Offset(w * 0.7f, h * 0.32f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shmuadhsaad3", 0, 1), Offset(w * 0.31f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
    )
}
