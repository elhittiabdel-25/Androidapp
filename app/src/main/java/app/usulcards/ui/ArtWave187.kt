package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 187 (2026-12-14): «بدع منتشرة في زماننا», part 1: reading at graves, condolence halls and feasts, the fortieth
 * day, what truly benefits the dead, talqin after burial, «صدق الله العظيم» as a habit. Rows read right to left.
 * Codex: the Prophet ﷺ only as a named light; Aisha as her roundel (k = 3); Ibn Masud, al-Shafi'i, Ibn Baz as plain
 * roundels; tags holding the Name of Allah sit at the top. What is the Sunnah gets the jade check, the innovation the
 * dim cross.
 */

private val Stone187 = Color(0xFF8A7A66)

/** A condolence tent: a striped canopy on two poles. */
private fun DrawScope.tent187(foot: Offset, s: Float, alpha: Float) {
    if (alpha <= 0.01f) return
    val roof = Path().apply {
        moveTo(foot.x - s, foot.y - s * 0.55f); lineTo(foot.x, foot.y - s * 0.95f); lineTo(foot.x + s, foot.y - s * 0.55f); close()
    }
    drawPath(roof, Color(0xFF7A3A3A), alpha = alpha)
    for (k in 0 until 4) drawLine(Color(0xFFD9B26A), Offset(foot.x - s + k * s * 0.5f + s * 0.25f, foot.y - s * 0.6f), Offset(foot.x, foot.y - s * 0.93f), s * 0.03f, alpha = alpha * 0.6f)
    drawRect(Color(0xFF5A2A2A), Offset(foot.x - s * 0.95f, foot.y - s * 0.55f), Size(s * 1.9f, s * 0.08f), alpha = alpha)
    for (x in listOf(-0.9f, 0.9f)) drawLine(Color(0xFF6A4A30), Offset(foot.x + x * s, foot.y - s * 0.55f), Offset(foot.x + x * s, foot.y), s * 0.04f, alpha = alpha)
}

/** A big cooking pot on a fire, with steam. */
private fun DrawScope.pot187(foot: Offset, s: Float, alpha: Float, t: Float) {
    if (alpha <= 0.01f) return
    for (k in 0 until 3) drawCircle(Qn.Ember, s * 0.12f, Offset(foot.x + (k - 1) * s * 0.18f, foot.y - s * 0.06f), alpha = alpha * (0.6f + 0.3f * kotlin.math.sin(t * 6f + k)))
    drawArc(Color(0xFF3A3A44), 0f, 180f, true, Offset(foot.x - s * 0.45f, foot.y - s * 0.75f), Size(s * 0.9f, s * 0.7f), alpha = alpha)
    drawRect(Color(0xFF4A4A56), Offset(foot.x - s * 0.5f, foot.y - s * 0.44f), Size(s, s * 0.06f), alpha = alpha)
    for (k in 0 until 3) {
        val ph = (t * 0.4f + k / 3f) % 1f
        drawCircle(Color(0xFFE8E4EE), s * (0.06f + 0.06f * ph), Offset(foot.x + (k - 1) * s * 0.2f, foot.y - s * (0.55f + 0.6f * ph)), alpha = alpha * 0.5f * (1f - ph))
    }
}

/** A dish carried to a neighbour: a covered bowl. */
private fun DrawScope.dish187(c: Offset, s: Float, alpha: Float) {
    if (alpha <= 0.01f) return
    drawArc(Qn.ParchLow, 0f, 180f, true, Offset(c.x - s * 0.5f, c.y - s * 0.3f), Size(s, s * 0.6f), alpha = alpha)
    drawArc(Qn.Gold, 180f, 180f, true, Offset(c.x - s * 0.45f, c.y - s * 0.28f), Size(s * 0.9f, s * 0.5f), alpha = alpha)
    drawCircle(Qn.GoldLight, s * 0.06f, Offset(c.x, c.y - s * 0.28f), alpha = alpha)
}

/** A well dug as an ongoing charity: a stone ring, a beam and a bucket, water glinting. */
private fun DrawScope.well187(foot: Offset, s: Float, alpha: Float, t: Float) {
    if (alpha <= 0.01f) return
    drawRect(Stone187, Offset(foot.x - s * 0.5f, foot.y - s * 0.4f), Size(s, s * 0.4f), alpha = alpha)
    for (k in 0 until 4) drawLine(Color(0xFF6A5A48), Offset(foot.x - s * 0.5f + k * s * 0.33f, foot.y - s * 0.4f), Offset(foot.x - s * 0.5f + k * s * 0.33f, foot.y), s * 0.02f, alpha = alpha)
    drawOval(Color(0xFF4A8AB8), Offset(foot.x - s * 0.45f, foot.y - s * 0.48f), Size(s * 0.9f, s * 0.16f), alpha = alpha * (0.7f + 0.2f * kotlin.math.sin(t * 3f)))
    for (x in listOf(-0.42f, 0.42f)) drawLine(Color(0xFF6A4A30), Offset(foot.x + x * s, foot.y - s * 0.4f), Offset(foot.x + x * s, foot.y - s * 1.05f), s * 0.05f, alpha = alpha)
    drawLine(Color(0xFF6A4A30), Offset(foot.x - s * 0.5f, foot.y - s * 1.05f), Offset(foot.x + s * 0.5f, foot.y - s * 1.05f), s * 0.06f, alpha = alpha)
    drawLine(Color(0xFFB8A888), Offset(foot.x, foot.y - s * 1.05f), Offset(foot.x, foot.y - s * 0.75f), s * 0.015f, alpha = alpha)
    drawRect(Color(0xFF8A6A40), Offset(foot.x - s * 0.08f, foot.y - s * 0.75f), Size(s * 0.16f, s * 0.14f), alpha = alpha)
}

/** A calendar leaf with a day mark. */
private fun DrawScope.leaf187(c: Offset, s: Float, mark: Color, alpha: Float) {
    if (alpha <= 0.01f) return
    drawRect(Qn.Parch, Offset(c.x - s * 0.4f, c.y - s * 0.5f), Size(s * 0.8f, s), alpha = alpha)
    drawRect(Qn.Rose, Offset(c.x - s * 0.4f, c.y - s * 0.5f), Size(s * 0.8f, s * 0.22f), alpha = alpha)
    drawCircle(mark, s * 0.18f, Offset(c.x, c.y + s * 0.1f), style = Stroke(s * 0.05f), alpha = alpha)
}

private fun DrawScope.grave187(c: Offset, s: Float, alpha: Float) = grave153(c, s, alpha)

// ═════════════ bd-qiraa-qubur ═════════════
internal fun DrawScope.bdqiraaquburScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "bdqiraaqubur", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.7f, h * 0.5f), w * 0.1f, a, "bdqiraaqubur0", 0, 3, f * seg(p, 0.05f, 0.25f))
            grave187(Offset(w * 0.32f, h * 0.8f), w * 0.14f, f * seg(p, 0.3f, 0.45f))
            dua153(Offset(w * 0.32f, h * 0.62f), w * 0.1f, Qn.Parch, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("bdqiraaqubur0", 0, 1), Offset(w * 0.32f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            grave187(Offset(w * 0.5f, h * 0.82f), w * 0.18f, f)
            qIcon("book", Offset(w * 0.5f, h * 0.58f), w * 0.14f, Dim145, f * seg(p, 0.1f, 0.25f), a.t)
            qIcon("cross", Offset(w * 0.5f, h * 0.58f), w * 0.1f, Qn.Rose, f * seg(p, 0.4f, 0.55f), a.t)
            tagAt(a.tag("bdqiraaqubur1", 0, 0), Offset(w * 0.5f, h * 0.34f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            veil131(f)
            house86(Offset(w * 0.5f, h * 0.66f), w * 0.32f, Qn.ParchLow, f)
            softGlow(Offset(w * 0.5f, h * 0.66f), w * 0.22f, Qn.GoldLight, 0.6f * f * seg(p, 0.4f, 0.6f))
            qIcon("book", Offset(w * 0.5f, h * 0.7f), w * 0.1f, Qn.Gold, f * seg(p, 0.4f, 0.55f), a.t)
            tagAt(a.tag("bdqiraaqubur2", 0, 0), Offset(w * 0.7f, h * 0.34f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdqiraaqubur2", 0, 1), Offset(w * 0.32f, h * 0.34f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            grave187(Offset(w * 0.72f, h * 0.84f), w * 0.12f, f)
            figure(Offset(w * 0.58f, h * 0.86f), h * 0.2f, Qn.Person, f)
            dua153(Offset(w * 0.58f, h * 0.58f), w * 0.08f, Qn.Parch, f * seg(p, 0.1f, 0.25f), a.t)
            house86(Offset(w * 0.28f, h * 0.7f), w * 0.22f, Qn.ParchLow, f * seg(p, 0.5f, 0.65f))
            qIcon("check", Offset(w * 0.28f, h * 0.46f), w * 0.07f, Qn.Jade, f * seg(p, 0.7f, 0.8f), a.t)
            tagAt(a.tag("bdqiraaqubur3", 0, 0), Offset(w * 0.66f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("bdqiraaqubur3", 0, 1), Offset(w * 0.28f, h * 0.32f), f * seg(p, 0.5f, 0.65f))
        },
    )
}

// ═════════════ bd-maatim ═════════════
internal fun DrawScope.bdmaatimScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "bdmaatim", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            tent187(Offset(w * 0.68f, h * 0.84f), w * 0.2f, f * seg(p, 0.05f, 0.2f))
            for (k in 0 until 3) figure(Offset(w * (0.6f + 0.08f * k), h * 0.84f), h * 0.1f, Qn.Person, f * seg(p, 0.1f + 0.05f * k, 0.2f + 0.05f * k), armsAlpha = 1f)
            pot187(Offset(w * 0.3f, h * 0.84f), w * 0.16f, f * seg(p, 0.45f, 0.6f), a.t)
            qIcon("cross", Offset(w * 0.5f, h * 0.5f), w * 0.07f, Qn.Rose, f * seg(p, 0.75f, 0.85f), a.t)
            tagAt(a.tag("bdmaatim0", 0, 0), Offset(w * 0.68f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdmaatim0", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.7f, h * 0.52f), w * 0.1f, a, "bdmaatim1", 0, f * seg(p, 0.05f, 0.25f))
            tent187(Offset(w * 0.32f, h * 0.84f), w * 0.18f, f * seg(p, 0.35f, 0.5f))
            for (k in 0 until 3) qIcon("drop", Offset(w * (0.26f + 0.06f * k), h * (0.56f + 0.03f * k)), w * 0.03f, Qn.Lapis, f * seg(p, 0.5f + 0.05f * k, 0.6f + 0.05f * k), a.t)
            tagAt(a.tag("bdmaatim1", 0, 1), Offset(w * 0.32f, h * 0.34f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            house86(Offset(w * 0.28f, h * 0.7f), w * 0.24f, Qn.ParchLow, f)
            val go = seg(p, 0.15f, 0.7f)
            val x = w * (0.74f - 0.3f * go)
            figure(Offset(x, h * 0.86f), h * 0.2f, Qn.Person, f, walk = a.t * 2f * (1f - seg(p, 0.7f, 0.72f)))
            dish187(Offset(x - w * 0.05f, h * 0.68f), w * 0.07f, f)
            tagAt(a.tag("bdmaatim2", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdmaatim2", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.62f, h * 0.86f), h * 0.2f, Qn.Person, f, lean = -0.1f)
            figure(Offset(w * 0.4f, h * 0.86f), h * 0.2f, Qn.Person, f * seg(p, 0.1f, 0.25f), lean = 0.1f)
            qIcon("speech", Offset(w * 0.51f, h * 0.56f), w * 0.07f, Qn.Gold, f * seg(p, 0.3f, 0.4f), a.t)
            qIcon("check", Offset(w * 0.51f, h * 0.42f), w * 0.06f, Qn.Jade, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("bdmaatim3", 0, 0), Offset(w * 0.5f, h * 0.28f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ bd-arbain ═════════════
internal fun DrawScope.bdarbainScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "bdarbain", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) {
                val x = w * (0.8f - 0.2f * k)
                val fk = f * seg(p, 0.05f + 0.18f * k, 0.15f + 0.18f * k)
                leaf187(Offset(x, h * 0.62f), w * 0.12f, Qn.Rose, fk)
                pot187(Offset(x, h * 0.88f), w * 0.07f, fk, a.t)
                tagAt(a.tag("bdarbain0", 0, k), Offset(x, h * 0.42f), fk)
            }
            qIcon("cross", Offset(w * 0.5f, h * 0.24f), w * 0.07f, Qn.Rose, f * seg(p, 0.8f, 0.9f), a.t)
        },
        { p, f ->
            veil131(f)
            tent187(Offset(w * 0.5f, h * 0.84f), w * 0.24f, f)
            qIcon("hourglass", Offset(w * 0.5f, h * 0.66f), w * 0.08f, Qn.GoldLight, f * seg(p, 0.15f, 0.3f), a.t)
            qIcon("cross", Offset(w * 0.72f, h * 0.48f), w * 0.07f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("bdarbain1", 0, 0), Offset(w * 0.5f, h * 0.34f), f * seg(p, 0.15f, 0.3f))
        },
        { p, f ->
            veil131(f)
            qIcon("hourglass", Offset(w * 0.7f, h * 0.62f), w * 0.12f, Qn.GoldLight, f * seg(p, 0.05f, 0.2f), a.t)
            qIcon("lock", Offset(w * 0.5f, h * 0.62f), w * 0.1f, Dim145, f * seg(p, 0.3f, 0.45f), a.t)
            qIcon("cross", Offset(w * 0.3f, h * 0.62f), w * 0.1f, Qn.Rose, f * seg(p, 0.6f, 0.75f), a.t)
            tagAt(a.tag("bdarbain2", 0, 0), Offset(w * 0.7f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdarbain2", 0, 1), Offset(w * 0.5f, h * 0.4f), f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("bdarbain2", 0, 2), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            house86(Offset(w * 0.72f, h * 0.72f), w * 0.22f, Qn.ParchLow, f)
            dua153(Offset(w * 0.72f, h * 0.5f), w * 0.07f, Qn.Parch, f * seg(p, 0.1f, 0.25f), a.t)
            qIcon("check", Offset(w * 0.72f, h * 0.3f), w * 0.06f, Qn.Jade, f * seg(p, 0.3f, 0.4f), a.t)
            house86(Offset(w * 0.28f, h * 0.72f), w * 0.22f, Dim145, f * seg(p, 0.45f, 0.55f))
            pot187(Offset(w * 0.28f, h * 0.9f), w * 0.08f, f * seg(p, 0.5f, 0.6f), a.t)
            qIcon("cross", Offset(w * 0.28f, h * 0.3f), w * 0.06f, Qn.Rose, f * seg(p, 0.7f, 0.8f), a.t)
            tagAt(a.tag("bdarbain3", 0, 0), Offset(w * 0.72f, h * 0.2f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("bdarbain3", 0, 1), Offset(w * 0.28f, h * 0.2f), f * seg(p, 0.45f, 0.6f))
        },
    )
}

// ═════════════ bd-intifa ═════════════
internal fun DrawScope.bdintifaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "bdintifa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            dua153(Offset(w * 0.7f, h * 0.62f), w * 0.12f, Qn.Parch, f * seg(p, 0.05f, 0.2f), a.t)
            grave187(Offset(w * 0.3f, h * 0.84f), w * 0.14f, f)
            softGlow(Offset(w * 0.3f, h * 0.76f), w * 0.12f, Qn.GoldLight, 0.7f * f * seg(p, 0.25f, 0.5f))
            for (k in 0 until 5) figure(Offset(w * (0.62f - 0.07f * k), h * 0.9f), h * 0.08f, Qn.Person, f * seg(p, 0.5f + 0.04f * k, 0.6f + 0.04f * k))
            tagAt(a.tag("bdintifa0", 0, 0), Offset(w * 0.7f, h * 0.34f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("bdintifa0", 0, 1), Offset(w * 0.3f, h * 0.34f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) qIcon("coin", Offset(w * (0.76f - 0.07f * k), h * 0.64f), w * 0.07f, Qn.Gold, f * seg(p, 0.05f + 0.06f * k, 0.15f + 0.06f * k), a.t)
            qIcon("check", Offset(w * 0.69f, h * 0.48f), w * 0.06f, Qn.Jade, f * seg(p, 0.3f, 0.4f), a.t)
            qIcon("crescent", Offset(w * 0.3f, h * 0.62f), w * 0.12f, Qn.GoldLight, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("bdintifa1", 0, 0), Offset(w * 0.7f, h * 0.34f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdintifa1", 0, 1), Offset(w * 0.3f, h * 0.34f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            qIcon("child", Offset(w * 0.7f, h * 0.66f), w * 0.14f, Qn.Person, f * seg(p, 0.05f, 0.2f), a.t)
            dua153(Offset(w * 0.7f, h * 0.48f), w * 0.06f, Qn.Parch, f * seg(p, 0.2f, 0.35f), a.t)
            well187(Offset(w * 0.3f, h * 0.84f), w * 0.18f, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("bdintifa2", 0, 0), Offset(w * 0.7f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdintifa2", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            qIcon("coin", Offset(w * 0.8f, h * 0.64f), w * 0.08f, Qn.Gold, f * seg(p, 0.05f, 0.2f), a.t)
            well187(Offset(w * 0.52f, h * 0.84f), w * 0.16f, f * seg(p, 0.35f, 0.5f), a.t)
            dua153(Offset(w * 0.24f, h * 0.62f), w * 0.09f, Qn.Parch, f * seg(p, 0.65f, 0.8f), a.t)
            tagAt(a.tag("bdintifa3", 0, 0), Offset(w * 0.8f, h * 0.42f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdintifa3", 0, 1), Offset(w * 0.52f, h * 0.42f), f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("bdintifa3", 0, 2), Offset(w * 0.24f, h * 0.36f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ bd-talqin ═════════════
internal fun DrawScope.bdtalqinScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "bdtalqin", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            grave187(Offset(w * 0.6f, h * 0.84f), w * 0.16f, f)
            figure(Offset(w * 0.36f, h * 0.86f), h * 0.2f, Dim145, f * seg(p, 0.1f, 0.25f))
            qIcon("speech", Offset(w * 0.45f, h * 0.58f), w * 0.07f, Dim145, f * seg(p, 0.25f, 0.35f), a.t)
            qIcon("cross", Offset(w * 0.45f, h * 0.58f), w * 0.06f, Qn.Rose, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("bdtalqin0", 0, 0), Offset(w * 0.5f, h * 0.34f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            grave187(Offset(w * 0.5f, h * 0.84f), w * 0.16f, f)
            for (k in 0 until 4) {
                val x = w * (0.78f - 0.18f * k + if (k > 1) -0.12f else 0f)
                figure(Offset(x, h * 0.86f), h * 0.15f, Qn.Person, f * seg(p, 0.05f + 0.05f * k, 0.15f + 0.05f * k))
            }
            dua153(Offset(w * 0.5f, h * 0.6f), w * 0.08f, Qn.Parch, f * seg(p, 0.3f, 0.45f), a.t)
            tagAt(a.tag("bdtalqin1", 0, 0), Offset(w * 0.7f, h * 0.34f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("bdtalqin1", 0, 1), Offset(w * 0.3f, h * 0.34f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            grave187(Offset(w * 0.32f, h * 0.84f), w * 0.14f, f)
            sirajMunir(Offset(w * 0.68f, h * 0.6f), w * 0.012f, f * seg(p, 0.05f, 0.2f), a.t, nameAt = Offset(w * 0.68f, h * 0.46f))
            tagAt(a.tag("bdtalqin2", 0, 0), Offset(w * 0.66f, h * 0.28f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Gold)
            tagAt(a.tag("bdtalqin2", 0, 1), Offset(w * 0.32f, h * 0.38f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("bed", Offset(w * 0.5f, h * 0.74f), w * 0.3f, Qn.ParchLow, f, a.t)
            softGlow(Offset(w * 0.5f, h * 0.5f), w * 0.2f, Qn.GoldLight, 0.5f * f * seg(p, 0.2f, 0.4f))
            tagAt(a.tag("bdtalqin3", 0, 0), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Gold)
            tagAt(a.tag("bdtalqin3", 0, 1), Offset(w * 0.5f, h * 0.46f), f * seg(p, 0.55f, 0.7f))
        },
    )
}

// ═════════════ bd-sadaqa ═════════════
internal fun DrawScope.bdsadaqaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "bdsadaqa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.7f, h * 0.52f), w * 0.1f, a, "bdsadaqa0", 0, f * seg(p, 0.05f, 0.25f))
            qIcon("book", Offset(w * 0.3f, h * 0.62f), w * 0.14f, Qn.Gold, f * seg(p, 0.3f, 0.45f), a.t)
            qIcon("cross", Offset(w * 0.3f, h * 0.44f), w * 0.06f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("bdsadaqa0", 0, 1), Offset(w * 0.3f, h * 0.3f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.7f, h * 0.62f), w * 0.14f, Qn.Gold, f, a.t)
            for (k in 0 until 4) qIcon("star", Offset(w * (0.62f + 0.05f * k), h * (0.42f + 0.03f * (k % 2))), w * 0.03f, Qn.GoldLight, f * seg(p, 0.1f + 0.05f * k, 0.2f + 0.05f * k), a.t)
            qIcon("hourglass", Offset(w * 0.3f, h * 0.62f), w * 0.1f, Dim145, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("bdsadaqa1", 0, 0), Offset(w * 0.7f, h * 0.3f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Jade)
            tagAt(a.tag("bdsadaqa1", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.7f, h * 0.58f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.7f, h * 0.44f))
            plain97(Offset(w * 0.32f, h * 0.58f), w * 0.09f, a, "bdsadaqa2", 0, f * seg(p, 0.05f, 0.25f))
            qIcon("book", Offset(w * 0.32f, h * 0.8f), w * 0.1f, Qn.Gold, f * seg(p, 0.2f, 0.35f), a.t)
            tagAt(a.tag("bdsadaqa2", 0, 1), Offset(w * 0.6f, h * 0.28f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.86f), h * 0.2f, Dim145, f)
            qIcon("book", Offset(w * 0.72f, h * 0.62f), w * 0.08f, Dim145, f, a.t)
            qIcon("cross", Offset(w * 0.72f, h * 0.48f), w * 0.06f, Qn.Rose, f * seg(p, 0.2f, 0.3f), a.t)
            figure(Offset(w * 0.3f, h * 0.86f), h * 0.2f, Qn.Person, f * seg(p, 0.45f, 0.55f))
            qIcon("book", Offset(w * 0.3f, h * 0.62f), w * 0.08f, Qn.Gold, f * seg(p, 0.45f, 0.55f), a.t)
            qIcon("check", Offset(w * 0.3f, h * 0.48f), w * 0.06f, Qn.Jade, f * seg(p, 0.65f, 0.75f), a.t)
            tagAt(a.tag("bdsadaqa3", 0, 0), Offset(w * 0.72f, h * 0.34f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdsadaqa3", 0, 1), Offset(w * 0.3f, h * 0.34f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
    )
}
