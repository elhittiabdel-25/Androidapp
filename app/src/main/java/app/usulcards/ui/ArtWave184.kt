package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 184 (2026-11-30): «رسول الأميين» of Dr Haitham Talaat, part 5 (last): the Quran free of its age's myths, the
 * rules for scientific readings, smoke not primordial water, the mingled drop, alaqa and mudgha. Rows read right to
 * left. Codex: the stages of the embryo are only abstract shapes (a cluster, a curved form, a notched lump); no
 * animal drawn; women only as covered silhouettes; Allah never drawn.
 */

private fun DrawScope.mushaf184(c: Offset, s: Float, alpha: Float) {
    drawRect(Color(0xFF2E5A4A), Offset(c.x - s * 0.5f, c.y - s * 0.35f), Size(s, s * 0.7f), alpha = alpha)
    drawRect(Qn.Gold, Offset(c.x - s * 0.42f, c.y - s * 0.28f), Size(s * 0.84f, s * 0.56f), alpha = alpha, style = Stroke(s * 0.03f))
}

private fun DrawScope.cluster184(c: Offset, r: Float, alpha: Float) {
    drawCircle(Color(0xFFE8C9B0), r, c, alpha = alpha * 0.4f)
    for (k in 0 until 6) {
        val an = k * 1.047f
        drawCircle(Color(0xFFE8C9B0), r * 0.35f, c + Offset(kotlin.math.cos(an) * r * 0.45f, kotlin.math.sin(an) * r * 0.45f), alpha = alpha * 0.8f)
    }
}

private fun DrawScope.curve184(c: Offset, s: Float, alpha: Float) {
    val p = Path().apply {
        moveTo(c.x + s * 0.3f, c.y - s * 0.4f)
        cubicTo(c.x - s * 0.4f, c.y - s * 0.4f, c.x - s * 0.5f, c.y + s * 0.4f, c.x + s * 0.1f, c.y + s * 0.45f)
    }
    drawPath(p, Color(0xFFB0605A), alpha = alpha, style = Stroke(s * 0.22f, cap = androidx.compose.ui.graphics.StrokeCap.Round))
}

private fun DrawScope.lump184(c: Offset, s: Float, alpha: Float) {
    drawOval(Color(0xFFC08070), Offset(c.x - s * 0.5f, c.y - s * 0.35f), Size(s, s * 0.7f), alpha = alpha)
    for (k in 0 until 5) drawArc(Color(0xFF8A5048), 200f, 140f, false, Offset(c.x - s * 0.4f + k * s * 0.16f, c.y - s * 0.12f), Size(s * 0.14f, s * 0.14f), alpha = alpha, style = Stroke(s * 0.03f))
}

// ═════════════ ru-thaqafa ═════════════
internal fun DrawScope.ruthaqafaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ruthaqafa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            mushaf184(Offset(w * 0.72f, h * 0.62f), w * 0.22f, f)
            for (k in 0 until 8) drawCircle(Dim145, w * 0.012f, Offset(w * (0.12f + 0.04f * k), h * (0.45f + 0.08f * kotlin.math.sin(k * 1.7f + a.t))), alpha = f * seg(p, 0.4f, 0.5f))
            tagAt(a.tag("ruthaqafa0", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("ruthaqafa0", 0, 1), Offset(w * 0.28f, h * 0.3f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("scale", Offset(w * 0.5f, h * 0.64f), w * 0.3f, Qn.Gold, f, a.t)
            tagAt(a.tag("ruthaqafa1", 0, 0), Offset(w * 0.75f, h * 0.38f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ruthaqafa1", 0, 1), Offset(w * 0.25f, h * 0.38f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            mushaf184(Offset(w * 0.72f, h * 0.62f), w * 0.22f, f)
            softGlow(Offset(w * 0.72f, h * 0.62f), w * 0.15f, Qn.GoldLight, f * 0.5f)
            for (k in 0 until 6) drawCircle(Dim145, w * 0.012f, Offset(w * (0.15f + 0.05f * k) - w * 0.05f * seg(p, 0.45f, 0.8f), h * (0.6f + 0.05f * (k % 2))), alpha = f * (1f - seg(p, 0.45f, 0.8f)))
            tagAt(a.tag("ruthaqafa2", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("ruthaqafa2", 0, 1), Offset(w * 0.28f, h * 0.4f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 2) {
                val x = w * (0.72f - 0.42f * k)
                qIcon("book", Offset(x, h * 0.62f), w * 0.12f, Qn.Parch, f * seg(p, 0.05f + 0.3f * k, 0.15f + 0.3f * k), a.t)
                qIcon("cross", Offset(x, h * 0.8f), w * 0.05f, Qn.Rose, f * seg(p, 0.2f + 0.3f * k, 0.3f + 0.3f * k), a.t)
                tagAt(a.tag("ruthaqafa3", 0, k), Offset(x, h * 0.4f), f * seg(p, 0.05f + 0.3f * k, 0.2f + 0.3f * k))
            }
        },
    )
}

// ═════════════ ru-dawabit ═════════════
internal fun DrawScope.rudawabitScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "rudawabit", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            mushaf184(Offset(w * 0.72f, h * 0.62f), w * 0.22f, f)
            qIcon("light", Offset(w * 0.3f, h * 0.6f), w * 0.1f, Qn.Gold, f * seg(p, 0.4f, 0.5f), a.t)
            tagAt(a.tag("rudawabit0", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("rudawabit0", 0, 1), Offset(w * 0.3f, h * 0.38f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            qIcon("check", Offset(w * 0.72f, h * 0.6f), w * 0.1f, Qn.Jade, f * seg(p, 0.05f, 0.2f), a.t)
            qIcon("eye", Offset(w * 0.3f, h * 0.6f), w * 0.12f, Qn.Gold, f * seg(p, 0.4f, 0.55f), a.t)
            tagAt(a.tag("rudawabit1", 0, 0), Offset(w * 0.72f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("rudawabit1", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val c = Offset(w * 0.5f, h * 0.66f)
            mushaf184(c, w * 0.18f, f)
            for (k in 0 until 3) drawLine(Qn.Parch, c, Offset(w * (0.2f + 0.3f * k), h * 0.4f), w * 0.004f, alpha = f * seg(p, 0.4f, 0.55f) * 0.6f)
            tagAt(a.tag("rudawabit2", 0, 0), Offset(w * 0.78f, h * 0.88f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("rudawabit2", 0, 1), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 6) drawCircle(Color(0xFFC9A46A), w * 0.012f, Offset(w * (0.62f + 0.04f * k) + kotlin.math.sin(a.t * 2f + k) * w * 0.01f, h * 0.86f), alpha = f)
            qIcon("house", Offset(w * 0.72f, mix(h * 0.72f, h * 0.8f, seg(p, 0.2f, 0.4f))), w * 0.18f, Dim145, f * (1f - seg(p, 0.3f, 0.45f) * 0.5f), a.t)
            drawRect(Color(0xFF6A6470), topLeft = Offset(w * 0.15f, h * 0.84f), size = Size(w * 0.3f, h * 0.06f), alpha = f * seg(p, 0.45f, 0.55f))
            qIcon("house", Offset(w * 0.3f, h * 0.72f), w * 0.18f, Qn.Parch, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("rudawabit3", 0, 0), Offset(w * 0.72f, h * 0.42f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("rudawabit3", 0, 1), Offset(w * 0.3f, h * 0.42f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ ru-dukhan ═════════════
internal fun DrawScope.rudukhanScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun smoke(c: Offset, s: Float, alpha: Float) {
        for (k in 0 until 7) {
            val o = Offset(kotlin.math.sin(a.t * 0.5f + k) * s * 0.4f, kotlin.math.cos(a.t * 0.4f + k * 1.3f) * s * 0.25f)
            drawCircle(Color(0xFF8A7A9A), s * (0.3f + 0.05f * (k % 3)), c + o, alpha = alpha * 0.25f)
        }
    }
    film98(a, "rudukhan", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.72f, h * 0.6f), w * 0.12f, Qn.Parch, f, a.t)
            for (k in 0 until 4) drawLine(Color(0xFF3E6A8A), Offset(w * 0.1f, h * (0.62f + 0.05f * k)), Offset(w * 0.5f, h * (0.62f + 0.05f * k)), w * 0.01f, alpha = f * seg(p, 0.4f, 0.55f) * 0.7f)
            tagAt(a.tag("rudukhan0", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rudukhan0", 0, 1), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) drawRect(Qn.Parch, topLeft = Offset(w * (0.6f + 0.1f * k), h * 0.45f), size = Size(w * 0.05f, h * 0.35f), alpha = f * 0.6f)
            figure(Offset(w * 0.35f, h * 0.88f), h * 0.16f, Dim145, f)
            for (k in 0 until 3) drawLine(Color(0xFF3E6A8A), Offset(w * 0.15f, h * (0.5f + 0.04f * k)), Offset(w * 0.45f, h * (0.5f + 0.04f * k)), w * 0.008f, alpha = f * seg(p, 0.3f, 0.45f) * 0.7f)
            tagAt(a.tag("rudukhan1", 0, 0), Offset(w * 0.35f, h * 0.36f), f * seg(p, 0.1f, 0.25f))
        },
        { p, f ->
            veil131(f)
            smoke(Offset(w * 0.6f, h * 0.45f), w * 0.3f, f * seg(p, 0.1f, 0.4f))
            for (k in 0 until 4) drawLine(Color(0xFF3E6A8A), Offset(w * 0.12f, h * (0.78f + 0.04f * k)), Offset(w * 0.4f, h * (0.78f + 0.04f * k)), w * 0.008f, alpha = f * 0.5f)
            qIcon("cross", Offset(w * 0.26f, h * 0.7f), w * 0.06f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("rudukhan2", 0, 0), Offset(w * 0.65f, h * 0.2f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Gold)
            tagAt(a.tag("rudukhan2", 0, 1), Offset(w * 0.26f, h * 0.56f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            smoke(Offset(w * 0.5f, h * 0.55f), w * 0.35f, f)
            for (k in 0 until 6) {
                val on = seg(p, 0.3f + 0.08f * k, 0.4f + 0.08f * k)
                val c = Offset(w * (0.25f + 0.1f * k), h * (0.45f + 0.08f * ((k * 3) % 4)))
                drawCircle(Qn.GoldLight, w * 0.01f, c, alpha = f * on)
                softGlow(c, w * 0.03f, Qn.GoldLight, f * on * 0.6f)
            }
            tagAt(a.tag("rudukhan3", 0, 0), Offset(w * 0.72f, h * 0.22f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rudukhan3", 0, 1), Offset(w * 0.3f, h * 0.22f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ru-amshaj ═════════════
internal fun DrawScope.ruamshajScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ruamshaj", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.75f, h * 0.6f), w * 0.1f, Qn.Parch, f * seg(p, 0.05f, 0.15f), a.t)
            qIcon("scroll", Offset(w * 0.5f, h * 0.6f), w * 0.1f, Qn.Parch, f * seg(p, 0.3f, 0.4f), a.t)
            figure(Offset(w * 0.22f, h * 0.7f), h * 0.06f, Dim145, f * seg(p, 0.55f, 0.65f))
            tagAt(a.tag("ruamshaj0", 0, 0), Offset(w * 0.75f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ruamshaj0", 0, 1), Offset(w * 0.5f, h * 0.4f), f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("ruamshaj0", 0, 2), Offset(w * 0.22f, h * 0.5f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.5f, h * 0.88f), h * 0.2f, Dim145, f)
            drawOval(Qn.Parch, Offset(w * 0.4f, h * 0.35f), Size(w * 0.2f, h * 0.1f), alpha = f * seg(p, 0.3f, 0.4f) * 0.3f, style = Stroke(w * 0.006f))
            tagAt(a.tag("ruamshaj1", 0, 0), Offset(w * 0.5f, h * 0.26f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val join = seg(p, 0.35f, 0.7f)
            drawCircle(Color(0xFF6A8AB0), w * 0.03f, Offset(mix(w * 0.75f, w * 0.52f, join), h * 0.6f), alpha = f)
            drawCircle(Color(0xFFE09A8A), w * 0.04f, Offset(mix(w * 0.25f, w * 0.48f, join), h * 0.6f), alpha = f)
            softGlow(Offset(w * 0.5f, h * 0.6f), w * 0.1f, Qn.GoldLight, f * seg(p, 0.65f, 0.8f) * 0.7f)
            tagAt(a.tag("ruamshaj2", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
            tagAt(a.tag("ruamshaj2", 0, 1), Offset(w * 0.75f, h * 0.76f), f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("ruamshaj2", 0, 2), Offset(w * 0.25f, h * 0.76f), f * seg(p, 0.25f, 0.4f))
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.72f, h * 0.55f), w * 0.09f, a, "ruamshaj3", 0, f * seg(p, 0.05f, 0.25f))
            plain97(Offset(w * 0.3f, h * 0.55f), w * 0.09f, a, "ruamshaj3", 1, f * seg(p, 0.4f, 0.6f))
        },
    )
}

// ═════════════ ru-alaqa ═════════════
internal fun DrawScope.rualaqaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "rualaqa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            cluster184(Offset(w * 0.78f, h * 0.62f), w * 0.05f, f * seg(p, 0.05f, 0.15f))
            curve184(Offset(w * 0.5f, h * 0.62f), w * 0.1f, f * seg(p, 0.3f, 0.4f))
            lump184(Offset(w * 0.22f, h * 0.62f), w * 0.12f, f * seg(p, 0.55f, 0.65f))
            tagAt(a.tag("rualaqa0", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rualaqa0", 0, 1), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawArc(Color(0xFF8A4A4A), 90f, 180f, false, Offset(w * 0.55f, h * 0.35f), Size(w * 0.5f, h * 0.5f), alpha = f, style = Stroke(w * 0.04f))
            curve184(Offset(w * 0.62f, h * 0.6f), w * 0.09f, f)
            for (k in 0 until 4) drawCircle(Qn.Rose, w * 0.006f, Offset(w * (0.57f - 0.004f * k), h * (0.6f + 0.02f * k) + ((a.t * 0.05f) % 0.05f) * h), alpha = f * 0.7f)
            tagAt(a.tag("rualaqa1", 0, 0), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("rualaqa1", 0, 1), Offset(w * 0.3f, h * 0.7f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            lump184(Offset(w * 0.6f, h * 0.6f), w * 0.22f, f)
            tagAt(a.tag("rualaqa2", 0, 0), Offset(w * 0.6f, h * 0.34f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("rualaqa2", 0, 1), Offset(w * 0.25f, h * 0.6f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            cluster184(Offset(w * 0.8f, h * 0.6f), w * 0.04f, f)
            drawLine(Qn.Gold, Offset(w * 0.74f, h * 0.6f), Offset(w * 0.6f, h * 0.6f), w * 0.004f, alpha = f * seg(p, 0.1f, 0.2f))
            curve184(Offset(w * 0.54f, h * 0.6f), w * 0.07f, f * seg(p, 0.15f, 0.25f))
            drawLine(Qn.Gold, Offset(w * 0.47f, h * 0.6f), Offset(w * 0.4f, h * 0.6f), w * 0.004f, alpha = f * seg(p, 0.25f, 0.35f))
            lump184(Offset(w * 0.32f, h * 0.6f), w * 0.1f, f * seg(p, 0.3f, 0.4f))
            drawCircle(Dim145, w * 0.02f, Offset(w * 0.15f, h * 0.6f), alpha = f * seg(p, 0.55f, 0.65f))
            qIcon("cross", Offset(w * 0.15f, h * 0.6f), w * 0.05f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("rualaqa3", 0, 0), Offset(w * 0.55f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("rualaqa3", 0, 1), Offset(w * 0.15f, h * 0.42f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
    )
}
