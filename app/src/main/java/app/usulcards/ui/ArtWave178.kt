package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 178 (2026-11-30): «عيادة الملحدين» of Dr Haitham Talaat, part 8: the Prophet's ﷺ testimony, exceptions made
 * rules, evil as a trial, darkness and light, Musa and al-Khidr, philosophers against idols, the word «ilhad». Rows
 * read right to left. Codex: the Prophet ﷺ only as his named light; prophets never drawn (Musa is his name only;
 * al-Khidr his name only); idols never drawn; Allah never drawn.
 */

private fun DrawScope.boat178(c: Offset, s: Float, alpha: Float, hole: Float) {
    val hull = Path().apply { moveTo(c.x - s, c.y); lineTo(c.x + s, c.y); lineTo(c.x + s * 0.7f, c.y + s * 0.3f); lineTo(c.x - s * 0.7f, c.y + s * 0.3f); close() }
    drawPath(hull, Color(0xFF8A6A4A), alpha = alpha)
    drawLine(Qn.Parch, c, c + Offset(0f, -s * 1.1f), s * 0.05f, alpha = alpha)
    if (hole > 0f) drawCircle(Color(0xFF1A1426), s * 0.08f, c + Offset(s * 0.2f, s * 0.15f), alpha = alpha * hole)
}

// ═════════════ ay-shahid ═════════════
internal fun DrawScope.ayshahidScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayshahid", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.72f, h * 0.55f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            revelation153(Offset(w * 0.3f, h * 0.66f), f * seg(p, 0.4f, 0.55f), a.t)
            qIcon("book", Offset(w * 0.3f, h * 0.64f), w * 0.1f, Qn.Gold, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("ayshahid0", 0, 0), Offset(w * 0.72f, h * 0.84f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Ember)
            tagAt(a.tag("ayshahid0", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("crown", Offset(w * 0.72f, h * 0.55f), w * 0.1f, Qn.Gold, f * seg(p, 0.05f, 0.2f), a.t)
            val give = seg(p, 0.35f, 0.7f)
            qIcon("sack", Offset(mix(w * 0.6f, w * 0.3f, give), h * 0.7f), w * 0.07f, Qn.Parch, f * seg(p, 0.3f, 0.4f), a.t)
            qIcon("cross", Offset(w * 0.3f, h * 0.55f), w * 0.07f, Qn.Rose, f * seg(p, 0.7f, 0.8f), a.t)
            tagAt(a.tag("ayshahid1", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayshahid1", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.5f, h * 0.62f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            revelation153(light, f * seg(p, 0.4f, 0.6f), a.t)
            tagAt(a.tag("ayshahid2", 0, 0), Offset(w * 0.75f, h * 0.84f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayshahid2", 0, 1), Offset(w * 0.3f, h * 0.3f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.88f), h * 0.17f, Qn.Person, f)
            drawCircle(Qn.Parch, w * 0.06f, Offset(w * 0.4f, h * 0.7f), alpha = f, style = Stroke(w * 0.01f))
            for (k in 0 until 6) {
                val an = a.t * 2f + k * 1.047f
                drawLine(Qn.Parch, Offset(w * 0.4f, h * 0.7f), Offset(w * 0.4f + kotlin.math.cos(an) * w * 0.05f, h * 0.7f + kotlin.math.sin(an) * w * 0.05f), w * 0.004f, alpha = f)
            }
            softGlow(Offset(w * 0.4f, h * 0.7f), w * 0.12f, Qn.GoldLight, f * seg(p, 0.45f, 0.6f) * 0.5f)
            tagAt(a.tag("ayshahid3", 0, 0), Offset(w * 0.72f, h * 0.52f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayshahid3", 0, 1), Offset(w * 0.4f, h * 0.44f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ay-istithna ═════════════
internal fun DrawScope.ayistithnaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayistithna", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 12) drawCircle(Qn.Jade, w * 0.02f, Offset(w * (0.15f + 0.065f * k), h * 0.62f), alpha = f)
            val grow = seg(p, 0.35f, 0.75f)
            drawCircle(Qn.Rose, w * mix(0.02f, 0.3f, grow), Offset(w * 0.54f, h * 0.62f), alpha = f * 0.8f)
            tagAt(a.tag("ayistithna0", 0, 0), Offset(w * 0.5f, h * 0.26f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayistithna0", 0, 1), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            moodFigure153(Offset(w * 0.8f, h * 0.88f), h * 0.15f, 0, f)
            for (k in 0 until 8) figure(Offset(w * (0.62f - 0.07f * k), h * 0.88f), h * 0.14f, Qn.Person, f * seg(p, 0.4f + 0.03f * k, 0.5f + 0.03f * k))
            tagAt(a.tag("ayistithna1", 0, 0), Offset(w * 0.8f, h * 0.56f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ayistithna1", 0, 1), Offset(w * 0.35f, h * 0.5f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            qIcon("lawbook", Offset(w * 0.3f, h * 0.62f), w * 0.18f, Qn.Gold, f, a.t)
            figure(Offset(w * 0.72f, h * 0.88f), h * 0.16f, Dim145, f, lean = 0.3f * seg(p, 0.1f, 0.3f))
            qIcon("point", Offset(w * 0.6f, h * 0.55f), w * 0.06f, Qn.Rose, f * seg(p, 0.15f, 0.25f), a.t)
            tagAt(a.tag("ayistithna2", 0, 0), Offset(w * 0.68f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ayistithna2", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            fun plane(c: Offset, s: Float, color: Color, alpha: Float) {
                drawLine(color, c - Offset(s, 0f), c + Offset(s, 0f), s * 0.18f, alpha = alpha)
                drawLine(color, c + Offset(-s * 0.1f, -s * 0.5f), c + Offset(s * 0.1f, s * 0.5f), s * 0.14f, alpha = alpha)
            }
            plane(Offset(w * 0.78f, mix(h * 0.3f, h * 0.8f, seg(p, 0.1f, 0.35f))), w * 0.05f, Qn.Rose, f)
            for (k in 0 until 10) plane(Offset(w * (0.12f + 0.055f * k), h * (0.3f + 0.05f * (k % 3))), w * 0.025f, Qn.Jade, f * seg(p, 0.45f + 0.02f * k, 0.55f + 0.02f * k))
            tagAt(a.tag("ayistithna3", 0, 0), Offset(w * 0.78f, h * 0.2f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ayistithna3", 0, 1), Offset(w * 0.35f, h * 0.6f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ ay-ibtila ═════════════
internal fun DrawScope.ayibtilaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayibtila", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.5f, h * 0.6f), w * 0.18f, Dim145, f, a.t)
            tagAt(a.tag("ayibtila0", 0, 0), Offset(w * 0.5f, h * 0.34f), f * seg(p, 0.2f, 0.35f))
        },
        { p, f ->
            veil131(f)
            heart12(Offset(w * 0.7f, h * 0.6f), w * 0.1f, Qn.Rose, f, fill = true)
            qIcon("flame", Offset(w * 0.3f, h * 0.68f), w * 0.1f, Qn.Rose, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("ayibtila1", 0, 0), Offset(w * 0.7f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayibtila1", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("scale", Offset(w * 0.5f, h * 0.66f), w * 0.3f, Qn.Gold, f, a.t)
            tagAt(a.tag("ayibtila2", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("ayibtila2", 0, 1), Offset(w * 0.75f, h * 0.44f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Jade)
            tagAt(a.tag("ayibtila2", 0, 2), Offset(w * 0.25f, h * 0.44f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            for (r in 0 until 2) for (k in 0 until 4) {
                val c = Offset(w * (0.78f - 0.17f * k), h * (0.7f + 0.13f * r))
                drawRect(Color(0xFF6A5A4A), Offset(c.x - w * 0.06f, c.y - h * 0.01f), Size(w * 0.12f, h * 0.02f), alpha = f)
                figure(c, h * 0.09f, Qn.Person, f)
            }
            qIcon("hourglass", Offset(w * 0.5f, h * 0.38f), w * 0.08f, Qn.Parch, f * seg(p, 0.2f, 0.3f), a.t)
            tagAt(a.tag("ayibtila3", 0, 0), Offset(w * 0.75f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayibtila3", 0, 1), Offset(w * 0.25f, h * 0.24f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ay-zalam ═════════════
internal fun DrawScope.ayzalamScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayzalam", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF05040A), alpha = f * seg(p, 0.3f, 0.6f) * 0.6f)
            tagAt(a.tag("ayzalam0", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayzalam0", 0, 1), Offset(w * 0.5f, h * 0.6f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.5f, h * 0.88f), h * 0.18f, Dim145, f)
            qIcon("scale", Offset(w * 0.75f, h * 0.5f), w * 0.14f, Dim145, f * seg(p, 0.05f, 0.2f), a.t)
            qIcon("cross", Offset(w * 0.75f, h * 0.5f), w * 0.07f, Qn.Rose, f * seg(p, 0.25f, 0.35f), a.t)
            tagAt(a.tag("ayzalam1", 0, 0), Offset(w * 0.75f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayzalam1", 0, 1), Offset(w * 0.25f, h * 0.4f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val path = Path().apply {
                moveTo(w * 0.55f, h * 0.7f)
                for (k in 1..8) lineTo(w * (0.55f + 0.04f * k), h * (0.7f + 0.03f * kotlin.math.sin(k * 1.7f)))
            }
            drawPath(path, Qn.Rose, alpha = f, style = Stroke(w * 0.008f))
            drawLine(Qn.Gold, Offset(w * 0.1f, h * 0.7f), Offset(w * 0.45f, h * 0.7f), w * 0.008f, alpha = f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("ayzalam2", 0, 0), Offset(w * 0.72f, h * 0.48f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ayzalam2", 0, 1), Offset(w * 0.27f, h * 0.48f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 6) {
                val x = w * (0.62f + 0.05f * k)
                drawCircle(Qn.Rose, w * 0.012f, Offset(x, h * (0.6f + 0.06f * kotlin.math.sin(k * 2.3f))), alpha = f)
            }
            for (k in 0 until 6) {
                val x = w * (0.12f + 0.05f * k)
                drawCircle(Qn.Gold, w * 0.012f, Offset(x, h * (0.66f - 0.02f * k)), alpha = f * seg(p, 0.45f, 0.6f))
            }
            qIcon("ear", Offset(w * 0.5f, h * 0.8f), w * 0.08f, Qn.Parch, f, a.t)
            tagAt(a.tag("ayzalam3", 0, 0), Offset(w * 0.75f, h * 0.38f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ayzalam3", 0, 1), Offset(w * 0.25f, h * 0.38f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ay-khadir ═════════════
internal fun DrawScope.aykhadirScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun sea(alpha: Float) {
        for (k in 0 until 5) drawLine(Color(0xFF3E6A8A), Offset(0f, h * (0.78f + 0.05f * k) + kotlin.math.sin(a.t + k) * h * 0.006f), Offset(w, h * (0.78f + 0.05f * k) - kotlin.math.sin(a.t + k) * h * 0.006f), w * 0.012f, alpha = alpha * 0.7f)
    }
    film98(a, "aykhadir", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            sea(f)
            boat178(Offset(w * 0.5f, h * 0.76f), w * 0.14f, f, seg(p, 0.6f, 0.7f))
            tagAt(a.tag("aykhadir0", 0, 0), Offset(w * 0.75f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("aykhadir0", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Gold)
            tagAt(a.tag("aykhadir0", 0, 2), Offset(w * 0.5f, h * 0.52f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.72f, h * 0.62f), w * 0.14f, Qn.Gold, f, a.t)
            figure(Offset(w * 0.3f, h * 0.88f), h * 0.17f, Qn.Person, f, lean = 0.2f)
            drawCircle(Qn.Parch, w * 0.05f, Offset(w * 0.3f, h * 0.55f), alpha = f * seg(p, 0.45f, 0.6f) * 0.5f, style = Stroke(w * 0.005f))
            tagAt(a.tag("aykhadir1", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("aykhadir1", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.88f), h * 0.17f, Dim145, f)
            drawRect(Color(0xFF14102A), Offset(w * 0.1f, h * 0.45f), Size(w * 0.35f, h * 0.35f), alpha = f * 0.9f)
            drawRect(Qn.Parch, Offset(w * 0.1f, h * 0.45f), Size(w * 0.35f, h * 0.35f), alpha = f * 0.4f, style = Stroke(w * 0.004f))
            qIcon("hourglass", Offset(w * 0.27f, h * 0.62f), w * 0.08f, Dim145, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("aykhadir2", 0, 0), Offset(w * 0.6f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("aykhadir2", 0, 1), Offset(w * 0.27f, h * 0.36f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            sea(f)
            val pass = seg(p, 0.3f, 0.8f)
            boat178(Offset(w * 0.28f, h * 0.76f), w * 0.11f, f, 1f)
            qIcon("crown", Offset(mix(w * 0.85f, w * 0.6f, pass), h * 0.5f), w * 0.08f, Qn.Gold, f * seg(p, 0.3f, 0.4f), a.t)
            qIcon("check", Offset(w * 0.28f, h * 0.48f), w * 0.06f, Qn.Jade, f * seg(p, 0.75f, 0.85f), a.t)
            tagAt(a.tag("aykhadir3", 0, 0), Offset(w * 0.28f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aykhadir3", 0, 1), Offset(w * 0.75f, h * 0.36f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ay-falsafa ═════════════
internal fun DrawScope.ayfalsafaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun column(x: Float, alpha: Float) {
        drawRect(Qn.Parch, Offset(x - w * 0.025f, h * 0.45f), Size(w * 0.05f, h * 0.4f), alpha = alpha * 0.7f)
        drawRect(Qn.Parch, Offset(x - w * 0.04f, h * 0.43f), Size(w * 0.08f, h * 0.03f), alpha = alpha * 0.7f)
    }
    film98(a, "ayfalsafa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) column(w * (0.2f + 0.2f * k), f)
            figure(Offset(w * 0.72f, h * 0.88f), h * 0.16f, Qn.Person, f, lean = 0.2f)
            qIcon("cross", Offset(w * 0.3f, h * 0.36f), w * 0.07f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("ayfalsafa0", 0, 0), Offset(w * 0.72f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayfalsafa0", 0, 1), Offset(w * 0.3f, h * 0.24f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 2) figure(Offset(w * (0.78f - 0.2f * k), h * 0.88f), h * 0.16f, Qn.Person, f * seg(p, 0.05f + 0.2f * k, 0.15f + 0.2f * k))
            qIcon("scroll", Offset(w * 0.25f, h * 0.66f), w * 0.12f, Qn.Parch, f * seg(p, 0.5f, 0.6f), a.t)
            qIcon("cross", Offset(w * 0.25f, h * 0.66f), w * 0.08f, Qn.Rose, f * seg(p, 0.65f, 0.75f), a.t)
            tagAt(a.tag("ayfalsafa1", 0, 0), Offset(w * 0.78f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayfalsafa1", 0, 1), Offset(w * 0.58f, h * 0.38f), f * seg(p, 0.25f, 0.4f))
            tagAt(a.tag("ayfalsafa1", 0, 2), Offset(w * 0.25f, h * 0.44f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) column(w * (0.6f + 0.12f * k), f)
            val go = seg(p, 0.1f, 0.5f)
            figure(Offset(mix(w * 0.6f, w * 0.15f, go), h * 0.88f), h * 0.15f, Qn.Person, f, walk = a.t * 3f * (1f - seg(p, 0.5f, 0.55f)))
            figure(Offset(w * 0.45f, h * 0.88f), h * 0.16f, Qn.Person, f * seg(p, 0.5f, 0.6f))
            tagAt(a.tag("ayfalsafa2", 0, 0), Offset(w * 0.2f, h * 0.56f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayfalsafa2", 0, 1), Offset(w * 0.45f, h * 0.52f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            revelation153(Offset(w * 0.72f, h * 0.62f), f, a.t)
            figure(Offset(w * 0.3f, h * 0.88f), h * 0.17f, Dim145, f)
            drawRect(Color(0xFF6A5A4A), Offset(w * 0.4f, h * 0.84f), Size(w * 0.1f, h * 0.05f), alpha = f * seg(p, 0.45f, 0.55f))
            tagAt(a.tag("ayfalsafa3", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("ayfalsafa3", 0, 1), Offset(w * 0.4f, h * 0.6f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ay-lugha ═════════════
internal fun DrawScope.aylughaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aylugha", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.72f, h * 0.62f), w * 0.14f, Qn.Parch, f * seg(p, 0.05f, 0.2f), a.t)
            qIcon("lawbook", Offset(w * 0.28f, h * 0.62f), w * 0.14f, Qn.Parch, f * seg(p, 0.4f, 0.55f), a.t)
            tagAt(a.tag("aylugha0", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aylugha0", 0, 1), Offset(w * 0.28f, h * 0.36f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            veil131(f)
            drawLine(Qn.Gold, Offset(w * 0.72f, h * 0.88f), Offset(w * 0.72f, h * 0.5f), w * 0.006f, alpha = f * 0.6f)
            figure(Offset(w * 0.72f, h * 0.88f), h * 0.16f, Qn.Person, f, lean = 0.3f * seg(p, 0.1f, 0.3f))
            figure(Offset(w * 0.28f, h * 0.88f), h * 0.16f, Dim145, f * seg(p, 0.45f, 0.55f))
            qIcon("cross", Offset(w * 0.28f, h * 0.5f), w * 0.07f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("aylugha1", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aylugha1", 0, 1), Offset(w * 0.28f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 5) figure(Offset(w * (0.82f - 0.15f * k), h * 0.88f), h * 0.14f, Qn.Person, f)
            tagAt(a.tag("aylugha2", 0, 0), Offset(w * 0.7f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            qIcon("point", Offset(w * 0.5f, h * 0.62f), w * 0.05f, Qn.Rose, f * seg(p, 0.35f, 0.45f), a.t)
            tagAt(a.tag("aylugha2", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.72f, h * 0.62f), w * 0.14f, Qn.Parch, f, a.t)
            qIcon("cross", Offset(w * 0.3f, h * 0.62f), w * 0.1f, Qn.Rose, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("aylugha3", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aylugha3", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.5f, 0.65f))
        },
    )
}
