package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 171 (2026-11-30): «عيادة الملحدين» of Dr Haitham Talaat, part 1: religion man-made, the genome catalogue,
 * causality, chance, fine-tuning, the multiverse, life, and the details. Kit 153 vocabulary only; prophets never
 * drawn (Ibrahim's answer is the sun itself); idols never drawn; Allah never drawn.
 */

private fun DrawScope.helix171(c: Offset, hgt: Float, alpha: Float, t: Float) {
    val n = 14
    for (k in 0 until n) {
        val y = c.y - hgt / 2f + hgt * k / (n - 1f)
        val ph = t * 2f + k * 0.55f
        val dx = kotlin.math.sin(ph) * hgt * 0.15f
        drawLine(Qn.Parch, Offset(c.x - dx, y), Offset(c.x + dx, y), hgt * 0.012f, alpha = alpha * 0.6f)
        drawCircle(Qn.Jade, hgt * 0.02f, Offset(c.x - dx, y), alpha = alpha)
        drawCircle(Qn.Gold, hgt * 0.02f, Offset(c.x + dx, y), alpha = alpha)
    }
}

private fun DrawScope.dice171(c: Offset, s: Float, alpha: Float) {
    drawRect(Qn.Parch, Offset(c.x - s / 2f, c.y - s / 2f), Size(s, s), alpha = alpha)
    for (k in listOf(Offset(-0.25f, -0.25f), Offset(0.25f, 0.25f), Offset(0f, 0f))) drawCircle(Qn.Ink, s * 0.08f, c + Offset(k.x * s, k.y * s), alpha = alpha)
}

// ═════════════ ay-mantaj ═════════════
internal fun DrawScope.aymantajScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aymantaj", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.7f, h * 0.84f), h * 0.18f, Dim145, f, lean = -0.1f)
            val flash = if (((a.t * 1.5f) % 1f) < 0.08f) 1f else 0f
            cloud38(Offset(w * 0.35f, h * 0.25f), w * 0.1f, Color(0xFF6C7788), f)
            softGlow(Offset(w * 0.35f, h * 0.35f), w * 0.12f, Qn.GoldLight, f * flash * 0.7f)
            tagAt(a.tag("aymantaj0", 0, 0), Offset(w * 0.7f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aymantaj0", 0, 1), Offset(w * 0.35f, h * 0.55f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            sun12(Offset(w * 0.5f, h * 0.24f), w * 0.04f, f)
            for (k in 0 until 6) figure(Offset(w * (0.12f + 0.15f * k), h * 0.86f), h * 0.12f, Qn.Person, f * seg(p, 0.3f + 0.04f * k, 0.38f + 0.04f * k))
            for (k in 0 until 6) softGlow(Offset(w * (0.12f + 0.15f * k), h * 0.72f), w * 0.04f, Qn.GoldLight, f * seg(p, 0.55f, 0.7f) * 0.7f)
            tagAt(a.tag("aymantaj1", 0, 0), Offset(w * 0.5f, h * 0.42f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aymantaj1", 0, 1), Offset(w * 0.5f, h * 0.58f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 5) figure(Offset(w * (0.55f + 0.08f * k), h * 0.84f), h * 0.13f, Dim145, f)
            tagAt(a.tag("aymantaj2", 0, 0), Offset(w * 0.7f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            drawOval(Qn.Parch, Offset(w * 0.15f, h * 0.5f), Size(w * 0.18f, h * 0.2f), alpha = f * seg(p, 0.35f, 0.45f) * 0.7f)
            tagAt(a.tag("aymantaj2", 0, 1), Offset(w * 0.24f, h * 0.4f), f * seg(p, 0.35f, 0.5f))
            bowl76(Offset(w * 0.24f, h * 0.84f), w * 0.08f, Qn.Parch, f * seg(p, 0.5f, 0.6f))
            tagAt(a.tag("aymantaj2", 0, 2), Offset(w * 0.24f, h * 0.92f), f * seg(p, 0.5f, 0.65f))
            qIcon("cross", Offset(w * 0.24f, h * 0.6f), w * 0.1f, Qn.Rose, f * seg(p, 0.7f, 0.8f), a.t)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.84f), h * 0.18f, Qn.Person, f)
            qIcon("cup", Offset(w * 0.55f, h * 0.7f), w * 0.07f, Qn.Parch, f * seg(p, 0.1f, 0.2f), a.t)
            tagAt(a.tag("aymantaj3", 0, 0), Offset(w * 0.72f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            qIcon("drop", Offset(w * 0.4f, h * 0.6f), w * 0.07f, Color(0xFF6FB8E8), f * seg(p, 0.25f, 0.35f), a.t)
            tagAt(a.tag("aymantaj3", 0, 1), Offset(w * 0.4f, h * 0.42f), f * seg(p, 0.25f, 0.4f))
            softGlow(Offset(w * 0.72f, h * 0.66f), w * 0.1f, Qn.GoldLight, f * seg(p, 0.55f, 0.7f) * 0.6f)
            tagAt(a.tag("aymantaj3", 0, 2), Offset(w * 0.2f, h * 0.3f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ay-katalog ═════════════
internal fun DrawScope.aykatalogScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aykatalog", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            helix171(Offset(w * 0.3f, h * 0.55f), h * 0.5f, f, a.t)
            qIcon("child", Offset(w * 0.72f, h * 0.7f), w * 0.12f, Qn.Person, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("aykatalog0", 0, 0), Offset(w * 0.3f, h * 0.18f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aykatalog0", 0, 1), Offset(w * 0.72f, h * 0.4f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.5f, h * 0.55f), w * 0.16f, Qn.Parch, f, a.t)
            for (k in 0 until 3) tagAt(a.tag("aykatalog1", 0, k), Offset(w * (0.8f - 0.3f * k), h * 0.24f), f * seg(p, 0.1f + 0.15f * k, 0.25f + 0.15f * k), ink = if (k == 2) ArtInk.Ember else ArtInk.Ivory)
        },
        { p, f ->
            veil131(f)
            helix171(Offset(w * 0.5f, h * 0.55f), h * 0.4f, f * 0.5f, a.t)
            figure(Offset(w * 0.75f, h * 0.84f), h * 0.18f, Qn.Person, f, face = -1f)
            tagAt(a.tag("aykatalog2", 0, 0), Offset(w * 0.75f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            softGlow(Offset(w * 0.5f, h * 0.2f), w * 0.2f, Qn.GoldLight, f * seg(p, 0.45f, 0.6f) * 0.5f)
            tagAt(a.tag("aykatalog2", 0, 1), Offset(w * 0.4f, h * 0.18f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF2A2A30), Offset(w * 0.62f, h * 0.4f), Size(w * 0.18f, h * 0.36f), alpha = f)
            for (k in 0 until 6) drawLine(Qn.Jade, Offset(w * 0.65f, h * (0.46f + 0.045f * k)), Offset(w * (0.7f + 0.02f * (k % 3)), h * (0.46f + 0.045f * k)), w * 0.008f, alpha = f * seg(p, 0.1f + 0.04f * k, 0.15f + 0.04f * k))
            tagAt(a.tag("aykatalog3", 0, 0), Offset(w * 0.71f, h * 0.28f), f * seg(p, 0.05f, 0.2f))
            dice171(Offset(w * 0.3f, h * 0.6f), w * 0.08f, f * seg(p, 0.4f, 0.5f))
            qIcon("cross", Offset(w * 0.3f, h * 0.6f), w * 0.12f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("aykatalog3", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ay-sababiyya ═════════════
internal fun DrawScope.aysababiyyaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aysababiyya", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val fall = ((a.t * 0.6f) % 1f)
            drawCircle(Qn.Ember, w * 0.035f, Offset(w * 0.5f, mix(h * 0.25f, h * 0.78f, fall * fall)), alpha = f)
            tagAt(a.tag("aysababiyya0", 0, 0), Offset(w * 0.25f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aysababiyya0", 0, 1), Offset(w * 0.75f, h * 0.6f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 6) figure(Offset(w * (0.12f + 0.15f * k), h * 0.86f), h * 0.12f, Qn.Person, f * seg(p, 0.35f, 0.5f))
            softGlow(Offset(w * 0.5f, h * 0.6f), w * 0.4f, Qn.GoldLight, f * seg(p, 0.4f, 0.55f) * 0.3f)
            tagAt(a.tag("aysababiyya1", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("aysababiyya1", 0, 1), Offset(w * 0.5f, h * 0.56f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.5f, h * 0.5f), w * 0.16f, Qn.Parch, f * (1f - 0.6f * seg(p, 0.5f, 0.7f)), a.t)
            tagAt(a.tag("aysababiyya2", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aysababiyya2", 0, 1), Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            drawLine(Qn.Parch, Offset(w * 0.15f, h * 0.7f), Offset(w * 0.65f, h * 0.7f), w * 0.008f, alpha = f)
            val on = seg(p, 0.3f, 0.4f)
            drawCircle(Qn.GoldLight, w * 0.05f, Offset(w * 0.72f, h * 0.62f), alpha = f * (0.2f + 0.8f * on))
            softGlow(Offset(w * 0.72f, h * 0.62f), w * 0.14f, Qn.GoldLight, f * on * 0.7f)
            tagAt(a.tag("aysababiyya3", 0, 0), Offset(w * 0.35f, h * 0.84f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aysababiyya3", 0, 1), Offset(w * 0.72f, h * 0.4f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            tagAt(a.tag("aysababiyya3", 0, 2), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ay-sudfa ═════════════
internal fun DrawScope.aysudfaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aysudfa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            dice171(Offset(w * 0.3f, h * 0.55f), w * 0.08f, f)
            tagAt(a.tag("aysudfa0", 0, 0), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            qIcon("hourglass", Offset(w * 0.7f, h * 0.55f), w * 0.1f, Qn.Parch, f * seg(p, 0.3f, 0.4f), a.t)
            tagAt(a.tag("aysudfa0", 0, 1), Offset(w * 0.7f, h * 0.36f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            arrow153(Offset(w * 0.62f, h * 0.55f), Offset(w * 0.38f, h * 0.55f), false, seg(p, 0.55f, 0.7f), f)
        },
        { p, f ->
            veil131(f)
            dice171(Offset(w * 0.3f, h * 0.55f), w * 0.08f, f)
            for (k in 0 until 5) drawCircle(Qn.Parch, w * 0.015f, Offset(w * (0.6f + 0.06f * k), h * (0.5f + 0.04f * (k % 2))), alpha = f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("aysudfa1", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aysudfa1", 0, 1), Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val bang = seg(p, 0.35f, 0.6f)
            softGlow(Offset(w * 0.5f, h * 0.55f), w * (0.02f + 0.3f * bang), Qn.GoldLight, f * (0.3f + 0.7f * bang))
            tagAt(a.tag("aysudfa2", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            qIcon("cross", Offset(w * 0.5f, h * 0.2f), w * 0.18f, Qn.Rose, f * seg(p, 0.25f, 0.35f) * 0.7f, a.t)
            tagAt(a.tag("aysudfa2", 0, 1), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            dice171(Offset(w * 0.68f, h * 0.55f), w * 0.1f, f)
            tagAt(a.tag("aysudfa3", 0, 0), Offset(w * 0.68f, h * 0.34f), f * seg(p, 0.05f, 0.2f))
            arrow153(Offset(w * 0.4f, h * 0.55f), Offset(w * 0.6f, h * 0.55f), false, seg(p, 0.35f, 0.5f), f)
            qIcon("cross", Offset(w * 0.5f, h * 0.55f), w * 0.08f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("aysudfa3", 0, 1), Offset(w * 0.35f, h * 0.8f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ay-muayara ═════════════
internal fun DrawScope.aymuayaraScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun dial(c: Offset, r: Float, ang: Float, alpha: Float) {
        drawCircle(Qn.Parch, r, c, alpha = alpha, style = Stroke(r * 0.12f))
        drawLine(Qn.Gold, c, c + Offset(kotlin.math.cos(ang) * r * 0.8f, kotlin.math.sin(ang) * r * 0.8f), r * 0.14f, StrokeCap.Round, alpha = alpha)
    }
    film98(a, "aymuayara", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 8) dial(Offset(w * (0.15f + 0.1f * k), h * 0.55f), w * 0.035f, -1.57f, f * seg(p, 0.05f + 0.04f * k, 0.1f + 0.04f * k))
            tagAt(a.tag("aymuayara0", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aymuayara0", 0, 1), Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val grow = seg(p, 0.1f, 0.5f)
            val col = seg(p, 0.55f, 0.75f)
            drawCircle(Qn.GoldLight, w * (0.05f + 0.2f * grow) * (1f - 0.8f * col), Offset(w * 0.5f, h * 0.55f), alpha = f * 0.5f)
            tagAt(a.tag("aymuayara1", 0, 0), Offset(w * 0.2f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aymuayara1", 0, 1), Offset(w * 0.6f, h * 0.2f), f * seg(p, 0.2f, 0.35f))
            tagAt(a.tag("aymuayara1", 0, 2), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            drawLine(Steel171, Offset(w * 0.2f, h * 0.6f), Offset(w * 0.8f, h * 0.6f), w * 0.01f, alpha = f)
            drawCircle(Qn.GoldLight, w * 0.03f, Offset(w * 0.5f + kotlin.math.sin(a.t * 3f) * w * 0.01f, h * 0.57f), alpha = f)
            tagAt(a.tag("aymuayara2", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aymuayara2", 0, 1), Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF5A6478), Offset(w * 0.3f, h * 0.38f), Size(w * 0.4f, h * 0.42f), alpha = f)
            for (k in 0 until 12) {
                val x = w * (0.36f + 0.1f * (k % 4))
                val y = h * (0.46f + 0.11f * (k / 4))
                dial(Offset(x, y), w * 0.025f, mix(0.5f, -1.57f, seg(p, 0.1f + 0.04f * k, 0.15f + 0.04f * k)), f)
            }
            tagAt(a.tag("aymuayara3", 0, 0), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aymuayara3", 0, 1), Offset(w * 0.5f, h * 0.9f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Ember)
        },
    )
}

private val Steel171 = Color(0xFFB8C0CC)

// ═════════════ ay-akwan ═════════════
internal fun DrawScope.ayakwanScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayakwan", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 9) drawCircle(Qn.Parch, w * 0.05f, Offset(w * (0.2f + 0.3f * (k % 3)), h * (0.35f + 0.2f * (k / 3))), alpha = f * seg(p, 0.05f + 0.05f * k, 0.1f + 0.05f * k) * 0.5f, style = Stroke(w * 0.004f))
            tagAt(a.tag("ayakwan0", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ayakwan0", 0, 1), Offset(w * 0.5f, h * 0.92f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            drawCircle(Qn.GoldLight, w * 0.08f, Offset(w * 0.3f, h * 0.55f), alpha = f * 0.3f)
            drawCircle(Qn.Parch, w * 0.06f, Offset(w * 0.8f, h * 0.55f), alpha = f * 0.2f, style = Stroke(w * 0.004f))
            drawLine(Qn.Rose, Offset(w * 0.55f, h * 0.3f), Offset(w * 0.55f, h * 0.8f), w * 0.006f, alpha = f * seg(p, 0.3f, 0.4f))
            tagAt(a.tag("ayakwan1", 0, 0), Offset(w * 0.75f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayakwan1", 0, 1), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) dice171(Offset(w * (0.2f + 0.15f * k), h * (0.6f + 0.05f * kotlin.math.sin(a.t * 4f + k))), w * 0.06f, f)
            tagAt(a.tag("ayakwan2", 0, 0), Offset(w * 0.4f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayakwan2", 0, 1), Offset(w * 0.75f, h * 0.24f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFFCBB48A), Offset(0f, h * 0.7f), Size(w, h * 0.3f), alpha = f)
            for (k in 0 until 5) drawLine(Qn.Soil, Offset(w * (0.2f + 0.05f * k), h * 0.8f), Offset(w * (0.23f + 0.05f * k), h * 0.76f), w * 0.008f, StrokeCap.Round, alpha = f)
            tagAt(a.tag("ayakwan3", 0, 0), Offset(w * 0.3f, h * 0.6f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayakwan3", 0, 1), Offset(w * 0.3f, h * 0.9f), f * seg(p, 0.1f, 0.25f))
            figure(Offset(w * 0.75f, h * 0.78f), h * 0.16f, Dim145, f, walk = a.t * seg(p, 0.4f, 0.5f), face = 1f)
            tagAt(a.tag("ayakwan3", 0, 2), Offset(w * 0.7f, h * 0.4f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ay-hayat ═════════════
internal fun DrawScope.ayhayatScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayhayat", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            drawOval(Qn.Jade, Offset(w * 0.25f, h * 0.4f), Size(w * 0.5f, h * 0.3f), alpha = f * 0.25f)
            helix171(Offset(w * 0.5f, h * 0.55f), h * 0.24f, f, a.t)
            tagAt(a.tag("ayhayat0", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayhayat0", 0, 1), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("hourglass", Offset(w * 0.7f, h * 0.55f), w * 0.1f, Qn.Parch, f, a.t)
            tagAt(a.tag("ayhayat1", 0, 0), Offset(w * 0.7f, h * 0.34f), f * seg(p, 0.05f, 0.2f))
            dice171(Offset(w * 0.3f, h * 0.55f), w * 0.07f, f * seg(p, 0.35f, 0.45f))
            qIcon("cross", Offset(w * 0.3f, h * 0.55f), w * 0.1f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("ayhayat1", 0, 1), Offset(w * 0.3f, h * 0.34f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                val x = w * (0.2f + 0.3f * k)
                drawRect(Cloth171, Offset(x - w * 0.08f, h * 0.5f), Size(w * 0.16f, h * 0.2f), alpha = f * seg(p, 0.05f + 0.08f * k, 0.12f + 0.08f * k))
                figure(Offset(x, h * 0.86f), h * 0.13f, Cloth171, f * seg(p, 0.05f + 0.08f * k, 0.12f + 0.08f * k))
            }
            tagAt(a.tag("ayhayat2", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            qIcon("cross", Offset(w * 0.5f, h * 0.6f), w * 0.1f, Qn.Rose, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("ayhayat2", 0, 1), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val c = Offset(w * 0.5f, h * 0.52f)
            drawOval(Color(0xFF5A5A62), Offset(c.x - w * 0.06f, c.y - h * 0.02f), Size(w * 0.12f, h * 0.04f), alpha = f)
            drawLine(Color(0xFF5A5A62), c + Offset(-w * 0.06f, 0f), c + Offset(-w * 0.14f, h * 0.01f), w * 0.004f, alpha = f)
            for (k in 0 until 3) drawLine(Color(0xFF5A5A62), c + Offset(w * (-0.03f + 0.03f * k), h * 0.02f), c + Offset(w * (-0.05f + 0.04f * k), h * 0.07f), w * 0.003f, alpha = f)
            val flap = kotlin.math.sin(a.t * 30f) * h * 0.02f
            drawOval(Color(0xFFBFE6FF), Offset(c.x - w * 0.02f, c.y - h * 0.06f + flap), Size(w * 0.06f, h * 0.04f), alpha = f * 0.5f)
            tagAt(a.tag("ayhayat3", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayhayat3", 0, 1), Offset(w * 0.25f, h * 0.76f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            tagAt(a.tag("ayhayat3", 0, 2), Offset(w * 0.75f, h * 0.76f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
    )
}

private val Cloth171 = Color(0xFFF4F1EA)

// ═════════════ ay-tafasil ═════════════
internal fun DrawScope.aytafasilScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aytafasil", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 7) {
                val ang = k * 0.9f + a.t * 0.5f
                drawLine(Dim145, Offset(w * 0.5f, h * 0.55f), Offset(w * 0.5f + kotlin.math.cos(ang) * w * 0.3f, h * 0.55f + kotlin.math.sin(ang) * h * 0.25f), w * 0.004f, alpha = f * seg(p, 0.1f, 0.3f))
            }
            tagAt(a.tag("aytafasil0", 0, 0), Offset(w * 0.25f, h * 0.2f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("aytafasil0", 0, 1), Offset(w * 0.75f, h * 0.2f), f * seg(p, 0.3f, 0.45f))
        },
        { p, f ->
            veil131(f)
            val pull = seg(p, 0.2f, 0.6f)
            figure(Offset(mix(w * 0.8f, w * 0.55f, pull), h * 0.84f), h * 0.17f, Dim145, f)
            drawCircle(Qn.GoldLight, w * 0.05f, Offset(w * 0.3f, h * 0.6f), alpha = f)
            softGlow(Offset(w * 0.3f, h * 0.6f), w * 0.12f, Qn.GoldLight, f * 0.5f)
            tagAt(a.tag("aytafasil1", 0, 0), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("aytafasil1", 0, 1), Offset(w * 0.7f, h * 0.5f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.25f, h * 0.84f), h * 0.18f, Dim145, f, face = 1f)
            qIcon("crown", Offset(w * 0.25f, h * 0.56f), w * 0.05f, Qn.Gold, f, a.t)
            tagAt(a.tag("aytafasil2", 0, 0), Offset(w * 0.25f, h * 0.42f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("aytafasil2", 0, 1), Offset(w * 0.25f, h * 0.24f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Ember)
            val q = seg(p, 0.45f, 0.85f)
            sun12(Offset(mix(w * 0.95f, w * 0.65f, q), mix(h * 0.6f, h * 0.3f, q)), w * 0.05f, f * seg(p, 0.4f, 0.5f))
            tagAt(a.tag("aytafasil2", 0, 2), Offset(w * 0.7f, h * 0.6f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
            mood153(Offset(w * 0.25f, h * 0.7f), w * 0.08f, 2, f * seg(p, 0.75f, 0.9f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 20) drawCircle(Qn.Parch, w * 0.006f, Offset(w * (0.15f + 0.35f * ((k * 0.37f) % 1f)), h * (0.35f + 0.4f * ((k * 0.61f) % 1f))), alpha = f * 0.6f)
            tagAt(a.tag("aytafasil3", 0, 0), Offset(w * 0.32f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
            arrow153(Offset(w * 0.52f, h * 0.55f), Offset(w * 0.72f, h * 0.55f), true, seg(p, 0.35f, 0.5f), f)
            softGlow(Offset(w * 0.82f, h * 0.55f), w * 0.08f, Qn.GoldLight, f * seg(p, 0.5f, 0.65f))
            tagAt(a.tag("aytafasil3", 0, 1), Offset(w * 0.8f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}
