package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 186 (2026-11-30): «المرأة بين الإسلام والإلحاد» of Dr Haitham Talaat, part 2: testimony, responsible plural
 * marriage, Ali and Fatima, feminism takes the man as its measure, female reference against revelation, the measure of
 * success. Rows read right to left. Codex: Ali as his roundel (k = 3); the honoured women only as named lights; women
 * otherwise covered silhouettes; tags holding the Name of Allah sit at the top.
 */

private fun DrawScope.rose186(c: Offset, s: Float, alpha: Float) {
    drawLine(Qn.Leaf, c, c + Offset(0f, s * 0.9f), s * 0.06f, alpha = alpha)
    drawOval(Qn.Leaf, Offset(c.x, c.y + s * 0.4f), Size(s * 0.3f, s * 0.14f), alpha = alpha)
    for (k in 0 until 5) {
        val an = k * 1.2566f
        drawCircle(Qn.Rose, s * 0.16f, c + Offset(kotlin.math.cos(an) * s * 0.13f, kotlin.math.sin(an) * s * 0.13f), alpha = alpha)
    }
    drawCircle(Color(0xFFB04060), s * 0.1f, c, alpha = alpha)
}

private fun DrawScope.oak186(foot: Offset, s: Float, alpha: Float) {
    drawRect(Color(0xFF6A4A30), topLeft = Offset(foot.x - s * 0.08f, foot.y - s * 0.6f), size = Size(s * 0.16f, s * 0.6f), alpha = alpha)
    for (k in 0 until 4) drawCircle(Color(0xFF3E6A3E), s * 0.3f, Offset(foot.x + (k - 1.5f) * s * 0.2f, foot.y - s * (0.8f + 0.1f * (k % 2))), alpha = alpha * 0.9f)
}

// ═════════════ mr-shahada ═════════════
internal fun DrawScope.mrshahadaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "mrshahada", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) qIcon(listOf("sack", "coin", "dates")[k], Offset(w * (0.78f - 0.1f * k), h * 0.72f), w * 0.08f, Qn.Gold, f * seg(p, 0.05f + 0.06f * k, 0.15f + 0.06f * k), a.t)
            qIcon("scroll", Offset(w * 0.3f, h * 0.66f), w * 0.12f, Qn.Parch, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("mrshahada0", 0, 0), Offset(w * 0.68f, h * 0.44f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("mrshahada0", 0, 1), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.62f, h * 0.86f), h * 0.22f, Qn.Parch, f)
            woman153(Offset(w * 0.38f, h * 0.86f), h * 0.22f, Qn.Parch, f * seg(p, 0.15f, 0.3f))
            qIcon("speech", Offset(w * 0.5f, h * 0.5f), w * 0.08f, Qn.Gold, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("mrshahada1", 0, 0), Offset(w * 0.32f, h * 0.38f), f * seg(p, 0.15f, 0.3f))
            tagAt(a.tag("mrshahada1", 0, 1), Offset(w * 0.68f, h * 0.38f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("scale", Offset(w * 0.5f, h * 0.64f), w * 0.32f, Qn.Gold, f, a.t)
            tagAt(a.tag("mrshahada2", 0, 0), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.72f, h * 0.86f), h * 0.22f, Qn.Parch, f)
            qIcon("check", Offset(w * 0.72f, h * 0.48f), w * 0.07f, Qn.Jade, f * seg(p, 0.2f, 0.3f), a.t)
            figure(Offset(w * 0.3f, h * 0.86f), h * 0.22f, Dim145, f * seg(p, 0.4f, 0.5f))
            qIcon("cross", Offset(w * 0.3f, h * 0.48f), w * 0.06f, Dim145, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("mrshahada3", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("mrshahada3", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.45f, 0.6f))
        },
    )
}

// ═════════════ mr-taaddud ═════════════
internal fun DrawScope.mrtaaddudScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "mrtaaddud", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.72f, h * 0.64f), w * 0.14f, Qn.Gold, f * seg(p, 0.05f, 0.15f), a.t)
            qIcon("lawbook", Offset(w * 0.3f, h * 0.64f), w * 0.14f, Dim145, f * seg(p, 0.4f, 0.5f), a.t)
            tagAt(a.tag("mrtaaddud0", 0, 0), Offset(w * 0.72f, h * 0.42f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("mrtaaddud0", 0, 1), Offset(w * 0.3f, h * 0.42f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.72f, h * 0.7f), w * 0.2f, Qn.Parch, f * seg(p, 0.05f, 0.15f), a.t)
            qIcon("chain", Offset(w * 0.72f, h * 0.48f), w * 0.07f, Qn.Gold, f * seg(p, 0.15f, 0.25f), a.t)
            for (k in 0 until 5) drawCircle(Dim145, w * 0.012f, Offset(w * (0.18f + 0.06f * k) + kotlin.math.sin(a.t + k) * w * 0.02f, h * (0.66f + 0.05f * (k % 2))), alpha = f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("mrtaaddud1", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("mrtaaddud1", 0, 1), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.72f, h * 0.7f), w * 0.2f, Qn.Parch, f, a.t)
            qIcon("scale", Offset(w * 0.3f, h * 0.66f), w * 0.2f, Qn.Gold, f * seg(p, 0.4f, 0.5f), a.t)
            tagAt(a.tag("mrtaaddud2", 0, 0), Offset(w * 0.72f, h * 0.42f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("mrtaaddud2", 0, 1), Offset(w * 0.3f, h * 0.42f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val tilt = seg(p, 0.2f, 0.5f)
            qIcon("scale", Offset(w * 0.5f, h * 0.62f), w * 0.34f, Qn.Gold, f, a.t + tilt * 2f)
            figure(Offset(w * 0.5f, h * 0.92f), h * 0.16f, Dim145, f * seg(p, 0.5f, 0.6f), lean = 0.35f * seg(p, 0.55f, 0.75f))
            tagAt(a.tag("mrtaaddud3", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("mrtaaddud3", 0, 1), Offset(w * 0.28f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ mr-fatima ═════════════
internal fun DrawScope.mrfatimaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "mrfatima", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.5f, h * 0.76f), w * 0.22f, Qn.Parch, f, a.t)
            softGlow(Offset(w * 0.68f, h * 0.48f), w * 0.07f, Qn.GoldLight, f * seg(p, 0.05f, 0.2f))
            drawCircle(Dim145, w * 0.04f, Offset(w * 0.32f, h * 0.48f), alpha = f * seg(p, 0.4f, 0.5f))
            qIcon("cross", Offset(w * 0.5f, h * 0.5f), w * 0.06f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("mrfatima0", 0, 0), Offset(w * 0.72f, h * 0.22f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("mrfatima0", 0, 1), Offset(w * 0.28f, h * 0.22f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.68f, h * 0.55f), w * 0.11f, a, "mrfatima1", 0, 3, f * seg(p, 0.05f, 0.25f))
            drawCircle(Dim145, w * 0.04f, Offset(w * 0.28f, h * 0.55f), alpha = f * seg(p, 0.45f, 0.55f))
            tagAt(a.tag("mrfatima1", 0, 1), Offset(w * 0.28f, h * 0.4f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val c = Offset(w * 0.5f, h * 0.6f)
            softGlow(c, w * 0.14f, Qn.GoldLight, f * seg(p, 0.05f, 0.25f))
            drawCircle(Qn.GoldLight, w * 0.03f, c, alpha = f * seg(p, 0.05f, 0.25f))
            tagAt(a.tag("mrfatima2", 0, 0), Offset(w * 0.5f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("mrfatima2", 0, 1), Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) {
                val x = w * (0.82f - 0.21f * k)
                val on = seg(p, 0.1f + 0.15f * k, 0.2f + 0.15f * k)
                softGlow(Offset(x, h * 0.6f), w * 0.07f, Qn.GoldLight, f * on * 0.8f)
                drawCircle(Qn.GoldLight, w * 0.018f, Offset(x, h * 0.6f), alpha = f * on)
                tagAt(a.tag("mrfatima3", 0, k), Offset(x, h * 0.44f), f * on, ink = ArtInk.Gold)
            }
        },
    )
}

// ═════════════ mr-niswiyya ═════════════
internal fun DrawScope.mrniswiyyaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "mrniswiyya", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val c = Offset(w * 0.5f, h * 0.66f)
            drawCircle(Qn.Parch, w * 0.16f, c, alpha = f * 0.6f, style = Stroke(w * 0.006f))
            for (k in 0 until 4) drawLine(Qn.Rose, c, c + Offset(kotlin.math.cos(k * 1.57f + a.t * 0.3f) * w * 0.16f, kotlin.math.sin(k * 1.57f + a.t * 0.3f) * w * 0.16f), w * 0.005f, alpha = f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("mrniswiyya0", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("mrniswiyya0", 0, 1), Offset(w * 0.3f, h * 0.38f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.86f), h * 0.24f, Dim145, f)
            drawLine(Qn.Gold, Offset(w * 0.6f, h * 0.62f), Offset(w * 0.84f, h * 0.62f), w * 0.005f, alpha = f * seg(p, 0.1f, 0.2f))
            woman153(Offset(w * 0.3f, h * 0.86f), h * 0.22f, Qn.Parch, f * (1f - 0.6f * seg(p, 0.5f, 0.8f)))
            tagAt(a.tag("mrniswiyya1", 0, 0), Offset(w * 0.72f, h * 0.44f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("mrniswiyya1", 0, 1), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.5f, h * 0.7f), w * 0.24f, Qn.Parch, f * (1f - 0.5f * seg(p, 0.45f, 0.7f)), a.t)
            for (k in 0 until 6) drawLine(Qn.Rose, Offset(w * (0.4f + 0.04f * k), h * 0.62f), Offset(w * (0.42f + 0.04f * k), h * 0.74f), w * 0.004f, alpha = f * seg(p, 0.45f + 0.03f * k, 0.55f + 0.03f * k))
            tagAt(a.tag("mrniswiyya2", 0, 0), Offset(w * 0.72f, h * 0.42f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("mrniswiyya2", 0, 1), Offset(w * 0.3f, h * 0.42f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            rose186(Offset(w * 0.72f, h * 0.66f), w * 0.14f, f * (1f - 0.5f * seg(p, 0.55f, 0.8f)))
            oak186(Offset(w * 0.3f, h * 0.88f), w * 0.22f, f * seg(p, 0.4f, 0.5f) * 0.6f)
            tagAt(a.tag("mrniswiyya3", 0, 0), Offset(w * 0.72f, h * 0.44f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("mrniswiyya3", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.45f, 0.6f))
        },
    )
}

// ═════════════ mr-marjiiyya ═════════════
internal fun DrawScope.mrmarjiiyyaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "mrmarjiiyya", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.72f, h * 0.86f), h * 0.2f, Dim145, f * seg(p, 0.05f, 0.15f))
            qIcon("book", Offset(w * 0.3f, h * 0.66f), w * 0.16f, Qn.Gold, f * seg(p, 0.35f, 0.45f), a.t)
            softGlow(Offset(w * 0.3f, h * 0.66f), w * 0.12f, Qn.GoldLight, f * seg(p, 0.4f, 0.6f) * 0.5f)
            tagAt(a.tag("mrmarjiiyya0", 0, 0), Offset(w * 0.72f, h * 0.42f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("mrmarjiiyya0", 0, 1), Offset(w * 0.3f, h * 0.42f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.72f, h * 0.66f), w * 0.14f, Qn.Gold, f, a.t)
            qIcon("cross", Offset(w * 0.72f, h * 0.5f), w * 0.05f, Dim145, f * seg(p, 0.15f, 0.25f), a.t)
            qIcon("crown", Offset(w * 0.3f, h * 0.62f), w * 0.12f, Qn.Rose, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("mrmarjiiyya1", 0, 0), Offset(w * 0.72f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("mrmarjiiyya1", 0, 1), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 2) figure(Offset(w * (0.78f - 0.1f * k), h * 0.86f), h * 0.2f, Dim145, f)
            for (k in 0 until 3) figure(Offset(w * (0.2f + 0.08f * k), h * 0.88f), h * 0.15f, Dim145, f * seg(p, 0.4f, 0.5f), lean = -0.2f)
            qIcon("check", Offset(w * 0.5f, h * 0.6f), w * 0.06f, Qn.Jade, f * seg(p, 0.5f, 0.6f), a.t)
            qIcon("cross", Offset(w * 0.58f, h * 0.6f), w * 0.06f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("mrmarjiiyya2", 0, 0), Offset(w * 0.74f, h * 0.42f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("mrmarjiiyya2", 0, 1), Offset(w * 0.3f, h * 0.42f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.72f, h * 0.86f), h * 0.22f, Dim145, f)
            woman153(Offset(w * 0.3f, h * 0.86f), h * 0.22f, Qn.Parch, f * seg(p, 0.4f, 0.5f))
            qIcon("book", Offset(w * 0.3f, h * 0.52f), w * 0.08f, Qn.Gold, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("mrmarjiiyya3", 0, 1), Offset(w * 0.3f, h * 0.22f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
            tagAt(a.tag("mrmarjiiyya3", 0, 0), Offset(w * 0.72f, h * 0.42f), f * seg(p, 0.05f, 0.2f))
        },
    )
}

// ═════════════ mr-miyar ═════════════
internal fun DrawScope.mrmiyarScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "mrmiyar", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val icons = listOf("sun", "hourglass", "scale")
            for (k in 0 until 3) {
                val x = w * (0.78f - 0.28f * k)
                val on = seg(p, 0.05f + 0.25f * k, 0.18f + 0.25f * k)
                qIcon(icons[k], Offset(x, h * 0.64f), w * 0.12f, Qn.Gold, f * on, a.t)
                tagAt(a.tag("mrmiyar0", 0, k), Offset(x, h * 0.44f), f * on)
            }
        },
        { p, f ->
            veil131(f)
            qIcon("heart", Offset(w * 0.72f, h * 0.64f), w * 0.14f, Qn.Jade, f * seg(p, 0.05f, 0.2f), a.t)
            softGlow(Offset(w * 0.72f, h * 0.64f), w * 0.12f, Qn.GoldLight, f * seg(p, 0.1f, 0.3f) * 0.5f)
            qIcon("coin", Offset(w * 0.3f, h * 0.64f), w * 0.1f, Dim145, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("mrmiyar1", 0, 0), Offset(w * 0.72f, h * 0.42f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("mrmiyar1", 0, 1), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            val c = Offset(w * 0.72f, h * 0.64f)
            drawCircle(Color(0xFF3E6A8A), w * 0.1f, c, alpha = f * 0.7f)
            drawCircle(Qn.Parch, w * 0.1f, c, alpha = f * 0.5f, style = Stroke(w * 0.005f))
            qIcon("book", Offset(w * 0.3f, h * 0.64f), w * 0.12f, Qn.Gold, f * (1f - 0.8f * seg(p, 0.5f, 0.8f)), a.t)
            tagAt(a.tag("mrmiyar2", 0, 0), Offset(w * 0.72f, h * 0.42f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("mrmiyar2", 0, 1), Offset(w * 0.3f, h * 0.42f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.86f), h * 0.22f, Qn.Parch, f)
            woman153(Offset(w * 0.3f, h * 0.86f), h * 0.22f, Qn.Parch, f)
            val mid = Offset(w * 0.51f, h * 0.62f)
            qIcon("heart", mid, w * 0.08f, Qn.Rose, f * seg(p, 0.6f, 0.75f), a.t)
            tagAt(a.tag("mrmiyar3", 0, 0), Offset(w * 0.72f, h * 0.44f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("mrmiyar3", 0, 1), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
    )
}
