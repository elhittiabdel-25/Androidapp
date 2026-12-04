package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 165 (2026-11-29): «الرد على أشهر شبهات الملحدين» of Dr Haitham Talaat, part 1: evil, the temperature fallacy,
 * knowing Allah, the rational rules, prophets, the unseen, the test, why worship, the regress, laws, «who created the
 * Creator», and science. Kit 153 vocabulary only; Allah never drawn; Jibril only a cool light; prophets never drawn
 * (revelation is a beam from above); ordinary people faceless.
 */

private val Water165 = Color(0xFF2E6B9A)
private val Steel165 = Color(0xFFB8C0CC)

private fun DrawScope.plane165(c: Offset, s: Float, alpha: Float, tilt: Float = 0f) {
    if (alpha <= 0.01f) return
    // A side view of an airliner flying left (nose at c), so it reads as a plane at once (owner feedback 2026-12-05).
    val body = Color(0xFFF4F1EA)
    val shade = Color(0xFFC9C4BA)
    val blue = Color(0xFF4A6A9A)
    val lift = s * tilt
    // far wing, behind the body
    drawPath(androidx.compose.ui.graphics.Path().apply {
        moveTo(c.x + s * 0.42f, c.y + lift * 0.42f - s * 0.02f); lineTo(c.x + s * 0.62f, c.y + lift * 0.6f - s * 0.2f)
        lineTo(c.x + s * 0.7f, c.y + lift * 0.6f - s * 0.2f); lineTo(c.x + s * 0.6f, c.y + lift * 0.5f - s * 0.02f); close()
    }, shade, alpha = alpha)
    // fuselage with a rounded nose and a tapered tail
    drawPath(androidx.compose.ui.graphics.Path().apply {
        moveTo(c.x, c.y)
        quadraticTo(c.x + s * 0.02f, c.y - s * 0.08f, c.x + s * 0.14f, c.y + lift * 0.14f - s * 0.08f)
        lineTo(c.x + s * 0.86f, c.y + lift * 0.86f - s * 0.08f)
        lineTo(c.x + s, c.y + lift - s * 0.14f)
        lineTo(c.x + s * 0.97f, c.y + lift - s * 0.02f)
        lineTo(c.x + s * 0.14f, c.y + lift * 0.14f + s * 0.07f)
        quadraticTo(c.x + s * 0.02f, c.y + s * 0.06f, c.x, c.y)
        close()
    }, body, alpha = alpha)
    // tail fin and stabiliser
    drawPath(androidx.compose.ui.graphics.Path().apply {
        moveTo(c.x + s * 0.8f, c.y + lift * 0.8f - s * 0.08f); lineTo(c.x + s * 0.93f, c.y + lift * 0.93f - s * 0.3f)
        lineTo(c.x + s * 1.0f, c.y + lift - s * 0.3f); lineTo(c.x + s * 0.97f, c.y + lift - s * 0.1f); close()
    }, blue, alpha = alpha)
    drawLine(shade, Offset(c.x + s * 0.84f, c.y + lift * 0.84f - s * 0.02f), Offset(c.x + s * 0.98f, c.y + lift * 0.98f + s * 0.03f), s * 0.035f, StrokeCap.Round, alpha = alpha)
    // cockpit and a row of windows
    drawLine(blue, Offset(c.x + s * 0.05f, c.y - s * 0.035f), Offset(c.x + s * 0.1f, c.y + lift * 0.1f - s * 0.05f), s * 0.03f, StrokeCap.Round, alpha = alpha)
    for (k in 0 until 11) {
        val x = s * (0.2f + 0.055f * k)
        drawCircle(blue, s * 0.013f, Offset(c.x + x, c.y + lift * x / s - s * 0.025f), alpha = alpha * 0.85f)
    }
    // a stripe along the body
    drawLine(blue, Offset(c.x + s * 0.12f, c.y + lift * 0.12f + s * 0.025f), Offset(c.x + s * 0.88f, c.y + lift * 0.88f + s * 0.005f), s * 0.012f, alpha = alpha * 0.7f)
    // near wing with its engine, in front of the body
    drawPath(androidx.compose.ui.graphics.Path().apply {
        moveTo(c.x + s * 0.36f, c.y + lift * 0.36f + s * 0.02f); lineTo(c.x + s * 0.56f, c.y + lift * 0.56f + s * 0.24f)
        lineTo(c.x + s * 0.66f, c.y + lift * 0.66f + s * 0.24f); lineTo(c.x + s * 0.58f, c.y + lift * 0.58f + s * 0.02f); close()
    }, shade, alpha = alpha)
    drawRoundRect(body, Offset(c.x + s * 0.42f, c.y + lift * 0.45f + s * 0.09f), Size(s * 0.13f, s * 0.06f),
        androidx.compose.ui.geometry.CornerRadius(s * 0.03f), alpha = alpha)
}

/** A clock with turning hands, centred on [c]. */
private fun DrawScope.clock165(c: Offset, r: Float, alpha: Float, t: Float) {
    drawCircle(Qn.Parch, r, c, alpha = alpha)
    drawCircle(Qn.Ink, r, c, alpha = alpha, style = Stroke(r * 0.08f))
    val a1 = t * 2f
    val a2 = t * 0.3f
    drawLine(Qn.Ink, c, c + Offset(kotlin.math.sin(a1) * r * 0.75f, -kotlin.math.cos(a1) * r * 0.75f), r * 0.07f, StrokeCap.Round, alpha = alpha)
    drawLine(Qn.Ink, c, c + Offset(kotlin.math.sin(a2) * r * 0.5f, -kotlin.math.cos(a2) * r * 0.5f), r * 0.1f, StrokeCap.Round, alpha = alpha)
}

/** A fish swimming left. */
private fun DrawScope.fish165(c: Offset, s: Float, alpha: Float) {
    drawOval(Qn.Gold, Offset(c.x - s * 0.5f, c.y - s * 0.22f), Size(s, s * 0.44f), alpha = alpha)
    val tail = androidx.compose.ui.graphics.Path().apply {
        moveTo(c.x + s * 0.45f, c.y); lineTo(c.x + s * 0.75f, c.y - s * 0.25f); lineTo(c.x + s * 0.75f, c.y + s * 0.25f); close()
    }
    drawPath(tail, Qn.Gold, alpha = alpha)
}

/** A screen showing a rush of disasters. */
private fun DrawScope.screen165(c: Offset, wid: Float, alpha: Float, t: Float) {
    drawRect(Color(0xFF101018), Offset(c.x - wid / 2f, c.y - wid * 0.32f), Size(wid, wid * 0.64f), alpha = alpha)
    drawRect(Steel165, Offset(c.x - wid / 2f, c.y - wid * 0.32f), Size(wid, wid * 0.64f), alpha = alpha, style = Stroke(wid * 0.02f))
    val k = ((t * 1.5f).toInt()) % 4
    val ic = listOf("cloud", "drop", "cross", "mountain")[k]
    qIcon(ic, c, wid * 0.3f, Qn.Ember, alpha, t)
}

// ═════════════ ht-sharr ═════════════
internal fun DrawScope.htsharrScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htsharr", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            cloud38(Offset(w * 0.6f, h * 0.3f), w * 0.09f, Color(0xFF6C7788), f)
            rain12(w * 0.5f, w * 0.7f, h * 0.36f, h * 0.8f, a.t, Color(0xFFBFE6FF), f * seg(p, 0.05f, 0.2f))
            walker153(Offset(mix(w * 0.85f, w * 0.3f, seg(p, 0.1f, 0.8f)), h * 0.8f), h * 0.17f, Qn.Person, f, a.t * 0.7f, -1f)
            tagAt(a.tag("htsharr0", 0, 0), Offset(w * 0.3f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("htsharr0", 0, 1), Offset(w * 0.5f, h * 0.9f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
            mercy153(Offset(w * 0.3f, h * 0.8f), f * seg(p, 0.75f, 0.9f), a.t)
            tagAt(a.tag("htsharr0", 0, 2), Offset(w * 0.22f, h * 0.5f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.5f, h * 0.84f), h * 0.17f, Qn.Person, f)
            drawLine(Qn.Parch, Offset(w * 0.5f, h * 0.84f), Offset(w * 0.15f, h * 0.6f), w * 0.01f, alpha = f * seg(p, 0.1f, 0.25f))
            drawLine(Qn.Parch, Offset(w * 0.5f, h * 0.84f), Offset(w * 0.85f, h * 0.6f), w * 0.01f, alpha = f * seg(p, 0.1f, 0.25f))
            softGlow(Offset(w * 0.15f, h * 0.58f), w * 0.08f, Qn.GoldLight, f * seg(p, 0.2f, 0.35f))
            softGlow(Offset(w * 0.85f, h * 0.58f), w * 0.08f, V153.Fear, f * seg(p, 0.2f, 0.35f))
            tagAt(a.tag("htsharr1", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("htsharr1", 0, 1), Offset(w * 0.2f, h * 0.4f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Jade)
            tagAt(a.tag("htsharr1", 0, 2), Offset(w * 0.8f, h * 0.4f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.7f, h * 0.84f), h * 0.2f, Qn.Person, f, arms = 0.5f)
            qIcon("child", Offset(w * 0.45f, h * 0.76f), w * 0.1f, Qn.Person, f, a.t)
            drawLine(Steel165, Offset(w * 0.58f, h * 0.62f), Offset(w * 0.5f, h * 0.68f), w * 0.012f, StrokeCap.Round, alpha = f * seg(p, 0.1f, 0.2f) * (1f - seg(p, 0.35f, 0.45f)))
            mood153(Offset(w * 0.45f, h * 0.7f), w * 0.08f, 0, f * seg(p, 0.2f, 0.3f) * (1f - seg(p, 0.4f, 0.5f)))
            mood153(Offset(w * 0.45f, h * 0.7f), w * 0.08f, 1, f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("htsharr2", 0, 0), Offset(w * 0.55f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            qIcon("cross", Offset(w * 0.2f, h * 0.56f), w * 0.08f, Qn.Rose, f * seg(p, 0.7f, 0.8f), a.t)
            tagAt(a.tag("htsharr2", 0, 1), Offset(w * 0.2f, h * 0.4f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            drawRect(Water165, Offset(0f, h * 0.62f), Size(w, h * 0.38f), alpha = f * 0.8f)
            figure(Offset(w * 0.7f, h * 0.78f), h * 0.18f, Qn.Person, f, arms = 0.8f)
            for (k in 0 until 3) drawCircle(Color(0xFFBFE6FF), w * 0.008f, Offset(w * (0.66f + 0.03f * k), h * (0.58f - 0.02f * k)), alpha = f * seg(p, 0.1f, 0.2f))
            tagAt(a.tag("htsharr3", 0, 0), Offset(w * 0.7f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htsharr3", 0, 1), Offset(w * 0.7f, h * 0.44f), f * seg(p, 0.3f, 0.45f))
            fish165(Offset(mix(w * 0.4f, w * 0.2f, seg(p, 0.5f, 0.9f)), h * 0.8f), w * 0.1f, f * seg(p, 0.5f, 0.6f))
            tagAt(a.tag("htsharr3", 0, 2), Offset(w * 0.28f, h * 0.4f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ht-hararah ═════════════
internal fun DrawScope.hthararahScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun thermo(c: Offset, hgt: Float, lvl: Float, alpha: Float) {
        drawLine(Qn.Parch, c, c - Offset(0f, hgt), w * 0.03f, StrokeCap.Round, alpha = alpha)
        drawLine(Qn.Ember, c, c - Offset(0f, hgt * lvl), w * 0.016f, StrokeCap.Round, alpha = alpha)
        drawCircle(Qn.Ember, w * 0.025f, c, alpha = alpha)
    }
    film98(a, "hthararah", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            screen165(Offset(w * 0.5f, h * 0.5f), w * 0.5f, f, a.t)
            tagAt(a.tag("hthararah0", 0, 0), Offset(w * 0.8f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("hthararah0", 0, 1), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.25f, 0.4f), ink = ArtInk.Ember)
            hourglassIcon(f * seg(p, 0.55f, 0.65f), Offset(w * 0.18f, h * 0.5f), a.t)
            tagAt(a.tag("hthararah0", 0, 2), Offset(w * 0.2f, h * 0.24f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.5f, h * 0.8f), h * 0.18f, Qn.Person, f)
            cloud38(Offset(w * 0.5f, h * 0.4f), w * 0.05f, Color(0xFF6C7788), f)
            tagAt(a.tag("hthararah1", 0, 0), Offset(w * 0.5f, h * 0.26f), f * seg(p, 0.05f, 0.2f))
            val icons = listOf("sun", "tree", "house", "heart", "cup", "people")
            for (k in icons.indices) {
                val x = w * (0.12f + 0.15f * k)
                qIcon(icons[k], Offset(x, h * 0.6f + (if (k % 2 == 0) 0f else -h * 0.08f)), w * 0.07f, Qn.Gold, f * seg(p, 0.3f + 0.05f * k, 0.38f + 0.05f * k), a.t)
            }
            tagAt(a.tag("hthararah1", 0, 1), Offset(w * 0.5f, h * 0.92f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                val x = w * (0.78f - 0.25f * k)
                thermo(Offset(x, h * 0.7f), h * 0.3f, 0.6f + 0.05f * k, f * seg(p, 0.05f + 0.15f * k, 0.15f + 0.15f * k))
                tagAt(a.tag("hthararah2", 0, k), Offset(x, h * 0.82f), f * seg(p, 0.05f + 0.15f * k, 0.2f + 0.15f * k))
            }
            tagAt(a.tag("hthararah2", 0, 3), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
            qIcon("cross", Offset(w * 0.5f, h * 0.2f), w * 0.2f, Qn.Rose, f * seg(p, 0.75f, 0.85f) * 0.8f, a.t)
        },
        { p, f ->
            veil131(f)
            screen165(Offset(w * 0.75f, h * 0.4f), w * 0.3f, f * (1f - 0.7f * seg(p, 0.3f, 0.45f)), a.t)
            tagAt(a.tag("hthararah3", 0, 0), Offset(w * 0.75f, h * 0.18f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            figure(Offset(w * 0.4f, h * 0.84f), h * 0.18f, Qn.Person, f)
            val icons = listOf("heart", "house", "cup", "people")
            for (k in icons.indices) qIcon(icons[k], Offset(w * (0.18f + 0.12f * k), h * 0.5f), w * 0.07f, Qn.Gold, f * seg(p, 0.4f + 0.08f * k, 0.48f + 0.08f * k), a.t)
            tagAt(a.tag("hthararah3", 0, 1), Offset(w * 0.36f, h * 0.32f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

private fun DrawScope.hourglassIcon(alpha: Float, c: Offset, t: Float) = qIcon("hourglass", c, size.width * 0.08f, Qn.Parch, alpha, t)

// ═════════════ ht-marifa ═════════════
internal fun DrawScope.htmarifaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htmarifa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("child", Offset(w * 0.5f, h * 0.68f), w * 0.14f, Qn.Person, f, a.t)
            softGlow(Offset(w * 0.5f, h * 0.6f), w * 0.16f, Qn.GoldLight, f * seg(p, 0.2f, 0.4f) * 0.6f)
            tagAt(a.tag("htmarifa0", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("htmarifa0", 0, 1), Offset(w * 0.5f, h * 0.9f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.75f, h * 0.84f), h * 0.18f, Qn.Person, f)
            softGlow(Offset(w * 0.75f, h * 0.58f), w * 0.05f, Qn.GoldLight, f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htmarifa1", 0, 0), Offset(w * 0.75f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            val icons = listOf("star", "mountain", "tree", "drop")
            for (k in icons.indices) qIcon(icons[k], Offset(w * (0.15f + 0.13f * k), h * (0.5f + 0.08f * (k % 2))), w * 0.08f, Qn.Gold, f * seg(p, 0.3f + 0.06f * k, 0.4f + 0.06f * k), a.t)
            tagAt(a.tag("htmarifa1", 0, 1), Offset(w * 0.35f, h * 0.26f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            revelation153(Offset(w * 0.5f, h * 0.6f), f * seg(p, 0.05f, 0.2f), a.t)
            qIcon("scroll", Offset(w * 0.5f, h * 0.62f), w * 0.12f, Qn.Parch, f * seg(p, 0.15f, 0.3f), a.t)
            tagAt(a.tag("htmarifa2", 0, 0), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Gold)
            for (k in 0 until 4) figure(Offset(w * (0.15f + 0.1f * k), h * 0.86f), h * 0.12f, Qn.Person, f * seg(p, 0.4f, 0.55f))
            tagAt(a.tag("htmarifa2", 0, 1), Offset(w * 0.25f, h * 0.3f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            val shake = kotlin.math.sin(a.t * 18f) * h * 0.01f * seg(p, 0.1f, 0.3f)
            plane165(Offset(w * 0.4f, h * 0.36f + shake), w * 0.3f, f, 0.1f)
            cloud38(Offset(w * 0.75f, h * 0.24f), w * 0.07f, Color(0xFF6C7788), f)
            tagAt(a.tag("htmarifa3", 0, 0), Offset(w * 0.55f, h * 0.18f), f * seg(p, 0.05f, 0.2f))
            dua153(Offset(w * 0.55f, h * 0.64f), w * 0.2f, Qn.Person, f * seg(p, 0.4f, 0.5f), a.t)
            tagAt(a.tag("htmarifa3", 0, 1), Offset(w * 0.55f, h * 0.88f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ht-qawaid ═════════════
internal fun DrawScope.htqawaidScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htqawaid", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            drawCircle(Qn.Parch, w * 0.1f, Offset(w * 0.3f, h * 0.5f), alpha = f * 0.6f, style = Stroke(w * 0.006f))
            qIcon("cross", Offset(w * 0.3f, h * 0.5f), w * 0.08f, Qn.Rose, f * seg(p, 0.15f, 0.25f), a.t)
            tagAt(a.tag("htqawaid0", 0, 0), Offset(w * 0.3f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            for (k in 0 until 9) qIcon("star", Offset(w * (0.6f + 0.08f * (k % 3)), h * (0.38f + 0.1f * (k / 3))), w * 0.04f, Qn.GoldLight, f * seg(p, 0.4f + 0.02f * k, 0.45f + 0.02f * k), a.t)
            tagAt(a.tag("htqawaid0", 0, 1), Offset(w * 0.68f, h * 0.24f), f * seg(p, 0.4f, 0.55f))
            tagAt(a.tag("htqawaid0", 0, 2), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            clock165(Offset(w * 0.5f, h * 0.52f), w * 0.14f, f, a.t)
            tagAt(a.tag("htqawaid1", 0, 0), Offset(w * 0.5f, h * 0.26f), f * seg(p, 0.05f, 0.2f))
            softGlow(Offset(w * 0.5f, h * 0.52f), w * 0.22f, Qn.GoldLight, f * seg(p, 0.4f, 0.55f) * 0.4f)
            tagAt(a.tag("htqawaid1", 0, 1), Offset(w * 0.5f, h * 0.82f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF7A7480), Offset(w * 0.22f, h * 0.56f), Size(w * 0.12f, h * 0.24f), alpha = f)
            qIcon("mountain", Offset(w * 0.68f, h * 0.68f), w * 0.2f, Color(0xFF7A7480), f, a.t)
            qIcon("cross", Offset(w * 0.28f, h * 0.5f), w * 0.07f, Qn.Rose, f * seg(p, 0.35f, 0.45f), a.t)
            qIcon("cross", Offset(w * 0.68f, h * 0.5f), w * 0.07f, Qn.Rose, f * seg(p, 0.4f, 0.5f), a.t)
            tagAt(a.tag("htqawaid2", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("htqawaid2", 0, 1), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            drawCircle(Color(0xFF7A3A4A), w * 0.16f, Offset(w * 0.5f, h * 0.55f), alpha = f * 0.5f)
            qIcon("child", Offset(w * 0.5f, h * 0.58f), w * 0.12f, Qn.Person, f, a.t)
            tagAt(a.tag("htqawaid3", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
            softGlow(Offset(w * 0.5f, h * 0.5f), w * 0.05f, Qn.GoldLight, f * seg(p, 0.35f, 0.5f))
            qIcon("eye", Offset(w * 0.8f, h * 0.5f), w * 0.08f, Qn.Gold, f * seg(p, 0.4f, 0.5f), a.t)
            tagAt(a.tag("htqawaid3", 0, 1), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ht-anbiya ═════════════
internal fun DrawScope.htanbiyaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htanbiya", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.6f, h * 0.84f), h * 0.18f, Qn.Person, f, face = if (p > 0.4f) 1f else -1f)
            tagAt(a.tag("htanbiya0", 0, 0), Offset(w * 0.6f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            qIcon("scroll", Offset(w * 0.25f, h * 0.6f), w * 0.1f, Qn.Parch, f, a.t)
            qIcon("cross", Offset(w * 0.25f, h * 0.6f), w * 0.1f, Qn.Rose, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("htanbiya0", 0, 1), Offset(w * 0.25f, h * 0.42f), f * seg(p, 0.4f, 0.55f))
            tagAt(a.tag("htanbiya0", 0, 2), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            revelation153(Offset(w * 0.35f, h * 0.6f), f, a.t)
            qIcon("book", Offset(w * 0.35f, h * 0.62f), w * 0.1f, Qn.Gold, f, a.t)
            figure(Offset(w * 0.68f, h * 0.84f), h * 0.18f, Dim145, f, arms = 0.6f * seg(p, 0.2f, 0.35f))
            tagAt(a.tag("htanbiya1", 0, 0), Offset(w * 0.68f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htanbiya1", 0, 1), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                val x = w * (0.25f + 0.25f * k)
                revelation153(Offset(x, h * 0.66f), f * seg(p, 0.05f + 0.1f * k, 0.15f + 0.1f * k), a.t + k)
                qIcon("scroll", Offset(x, h * 0.68f), w * 0.07f, Qn.Parch, f * seg(p, 0.05f + 0.1f * k, 0.15f + 0.1f * k), a.t)
            }
            tagAt(a.tag("htanbiya2", 0, 0), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
            qIcon("child", Offset(w * 0.12f, h * 0.36f), w * 0.07f, Qn.Person, f * seg(p, 0.5f, 0.6f), a.t)
            softGlow(Offset(w * 0.12f, h * 0.32f), w * 0.06f, Qn.GoldLight, f * seg(p, 0.5f, 0.6f) * 0.6f)
            tagAt(a.tag("htanbiya2", 0, 1), Offset(w * 0.3f, h * 0.24f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.75f, h * 0.84f), h * 0.18f, Qn.Person, f)
            speech153(Offset(w * 0.68f, h * 0.6f), w * 0.05f, V153.Wave, f * seg(p, 0.05f, 0.15f), a.t, -1f)
            tagAt(a.tag("htanbiya3", 0, 0), Offset(w * 0.7f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            qIcon("mat", Offset(w * 0.32f, h * 0.76f), w * 0.14f, Color(0xFF3F9A5C), f * seg(p, 0.45f, 0.55f), a.t)
            softGlow(Offset(w * 0.32f, h * 0.7f), w * 0.12f, Qn.GoldLight, f * seg(p, 0.5f, 0.65f) * 0.5f)
            tagAt(a.tag("htanbiya3", 0, 1), Offset(w * 0.32f, h * 0.5f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ht-ghayb ═════════════
internal fun DrawScope.htghaybScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun flask(c: Offset, s: Float, alpha: Float) {
        val path = androidx.compose.ui.graphics.Path().apply {
            moveTo(c.x - s * 0.12f, c.y - s * 0.5f); lineTo(c.x - s * 0.12f, c.y - s * 0.1f); lineTo(c.x - s * 0.4f, c.y + s * 0.4f)
            lineTo(c.x + s * 0.4f, c.y + s * 0.4f); lineTo(c.x + s * 0.12f, c.y - s * 0.1f); lineTo(c.x + s * 0.12f, c.y - s * 0.5f)
        }
        drawPath(path, Steel165, alpha = alpha, style = Stroke(s * 0.05f))
        drawRect(Color(0xFF6FCB9A), Offset(c.x - s * 0.3f, c.y + s * 0.2f), Size(s * 0.6f, s * 0.2f), alpha = alpha * 0.7f)
    }
    film98(a, "htghayb", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            flask(Offset(w * 0.3f, h * 0.66f), w * 0.16f, f)
            tagAt(a.tag("htghayb0", 0, 0), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.05f, 0.2f))
            angel98(Offset(w * 0.7f, h * 0.24f), w * 0.05f, f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("htghayb0", 0, 1), Offset(w * 0.7f, h * 0.42f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("hourglass", Offset(w * 0.3f, h * 0.55f), w * 0.1f, Qn.Parch, f, a.t)
            drawLine(Qn.Parch, Offset(w * 0.55f, h * 0.6f), Offset(w * 0.85f, h * 0.6f), w * 0.012f, alpha = f)
            for (k in 0 until 6) drawLine(Qn.Parch, Offset(w * (0.55f + 0.06f * k), h * 0.6f), Offset(w * (0.55f + 0.06f * k), h * 0.57f), w * 0.006f, alpha = f)
            tagAt(a.tag("htghayb1", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            angel98(Offset(w * 0.5f, h * 0.14f), w * 0.04f, f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("htghayb1", 0, 1), Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.5f, h * 0.52f), w * 0.16f, Qn.Parch, f, a.t)
            seal153(Offset(w * 0.6f, h * 0.6f), w * 0.04f, 0, f * seg(p, 0.15f, 0.3f))
            tagAt(a.tag("htghayb2", 0, 0), Offset(w * 0.5f, h * 0.26f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            angel98(Offset(w * 0.2f, h * 0.3f), w * 0.04f, f * seg(p, 0.5f, 0.6f))
            qIcon("light", Offset(w * 0.8f, h * 0.3f), w * 0.06f, Qn.GoldLight, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("htghayb2", 0, 1), Offset(w * 0.5f, h * 0.82f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 5) qIcon("house", Offset(w * (0.08f + 0.07f * k), h * 0.64f), w * 0.05f, Dim145, f * 0.7f, a.t)
            tagAt(a.tag("htghayb3", 0, 0), Offset(w * 0.22f, h * 0.48f), f * seg(p, 0.05f, 0.2f))
            figure(Offset(w * 0.8f, h * 0.84f), h * 0.17f, Qn.Person, f)
            figure(Offset(w * 0.6f, h * 0.84f), h * 0.17f, Qn.Person, f, face = 1f)
            speech153(Offset(w * 0.72f, h * 0.62f), w * 0.04f, V153.Wave, f * seg(p, 0.3f, 0.4f), a.t, -1f)
            seal153(Offset(w * 0.8f, h * 0.5f), w * 0.03f, 0, f * seg(p, 0.45f, 0.55f))
            tagAt(a.tag("htghayb3", 0, 1), Offset(w * 0.8f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ht-taklif ═════════════
internal fun DrawScope.httaklifScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "httaklif", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) {
                val x = w * (0.2f + 0.18f * k)
                val y = h * (0.82f - 0.1f * k)
                drawRect(Qn.Parch, Offset(x - w * 0.08f, y), Size(w * 0.16f, h * 0.02f), alpha = f * 0.6f)
                figure(Offset(x, y), h * 0.12f, Qn.Person, f * seg(p, 0.3f + 0.08f * k, 0.38f + 0.08f * k))
            }
            row131(a, "httaklif0", 3, h * 0.2f, p, f, from = 0.05f, step = 0.25f)
        },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.5f, mix(h * 0.2f, h * 0.55f, seg(p, 0.1f, 0.4f))), w * 0.1f, Qn.Gold, f, a.t)
            figure(Offset(w * 0.5f, h * 0.86f), h * 0.18f, Qn.Person, f, arms = 0.5f * seg(p, 0.3f, 0.4f))
            tagAt(a.tag("httaklif1", 0, 0), Offset(w * 0.75f, h * 0.36f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
            tagAt(a.tag("httaklif1", 0, 1), Offset(w * 0.25f, h * 0.36f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            drawRect(Qn.Soil, Offset(w * 0.25f, h * 0.66f), Size(w * 0.5f, h * 0.04f), alpha = f)
            drawRect(Qn.Parch, Offset(w * 0.32f, h * 0.56f), Size(w * 0.14f, h * 0.1f), alpha = f)
            tagAt(a.tag("httaklif2", 0, 0), Offset(w * 0.39f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            drawRect(Qn.Parch, Offset(w * 0.54f, h * 0.56f), Size(w * 0.14f, h * 0.1f), alpha = f * seg(p, 0.3f, 0.4f))
            qIcon("check", Offset(w * 0.61f, h * 0.61f), w * 0.05f, Qn.Jade, f * seg(p, 0.3f, 0.4f), a.t)
            qIcon("cross", Offset(w * 0.61f, h * 0.61f), w * 0.12f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("httaklif2", 0, 1), Offset(w * 0.61f, h * 0.4f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val x = mix(w * 0.95f, w * 0.1f, seg(p, 0.0f, 1f))
            for (k in 0 until 3) drawRect(Color(0xFF5A6478), Offset(x + k * w * 0.2f, h * 0.62f), Size(w * 0.18f, h * 0.14f), alpha = f)
            for (k in 0 until 3) drawCircle(Qn.GoldLight, w * 0.012f, Offset(x + k * w * 0.2f + w * 0.09f, h * 0.68f), alpha = f)
            drawLine(Qn.Parch, Offset(0f, h * 0.78f), Offset(w, h * 0.78f), h * 0.008f, alpha = f)
            tagAt(a.tag("httaklif3", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("httaklif3", 0, 1), Offset(w * 0.5f, h * 0.46f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ ht-ghina ═════════════
internal fun DrawScope.htghinaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htghina", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            tagAt(a.tag("htghina0", 0, 0), Offset(w * 0.75f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htghina0", 0, 1), Offset(w * 0.25f, h * 0.4f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Ember)
            qIcon("cross", Offset(w * 0.25f, h * 0.4f), w * 0.12f, Qn.Rose, f * seg(p, 0.45f, 0.55f), a.t)
            softGlow(Offset(w * 0.5f, h * 0.66f), w * 0.15f, Qn.GoldLight, f * seg(p, 0.5f, 0.65f) * 0.5f)
            tagAt(a.tag("htghina0", 0, 2), Offset(w * 0.5f, h * 0.66f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("htghina1", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            for (k in 0 until 12) figure(Offset(w * (0.1f + 0.075f * k), h * (0.82f - 0.06f * (k % 2))), h * 0.1f, Qn.Person, f * seg(p, 0.1f + 0.02f * k, 0.15f + 0.02f * k))
            qIcon("crown", Offset(w * 0.5f, h * 0.42f), w * 0.1f, Qn.Gold, f * seg(p, 0.4f, 0.5f), a.t)
            tagAt(a.tag("htghina1", 0, 1), Offset(w * 0.5f, h * 0.58f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("bed", Offset(w * 0.3f, h * 0.72f), w * 0.2f, Qn.Parch, f, a.t)
            figure(Offset(w * 0.65f, h * 0.84f), h * 0.18f, Cloth165, f, arms = 0.5f)
            drawRect(Qn.Ink, Offset(w * 0.72f, h * 0.72f), Size(w * 0.06f, h * 0.05f), alpha = f)
            tagAt(a.tag("htghina2", 0, 0), Offset(w * 0.68f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            mood153(Offset(w * 0.3f, h * 0.66f), w * 0.1f, 1, f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("htghina2", 0, 1), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            drawRect(Water165, Offset(0f, h * 0.66f), Size(w * 0.5f, h * 0.34f), alpha = f * 0.8f)
            val pull = seg(p, 0.15f, 0.45f)
            qIcon("child", Offset(mix(w * 0.25f, w * 0.6f, pull), h * mix(0.72f, 0.76f, pull)), w * 0.08f, Qn.Person, f, a.t)
            val leave = seg(p, 0.6f, 0.95f)
            figure(Offset(mix(w * 0.55f, w * 0.95f, leave), h * 0.84f), h * 0.18f, Qn.Person, f, walk = a.t * 0.7f * leave, face = if (leave > 0f) 1f else -1f)
            tagAt(a.tag("htghina3", 0, 0), Offset(w * 0.75f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htghina3", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.2f, 0.35f))
            tagAt(a.tag("htghina3", 0, 2), Offset(w * 0.6f, h * 0.18f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
    )
}

private val Cloth165 = Color(0xFFF4F1EA)

// ═════════════ ht-tasalsul ═════════════
internal fun DrawScope.httasalsulScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "httasalsul", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) {
                val y = h * (0.78f - 0.14f * k)
                drawRect(Color(0xFF5A6478), Offset(w * 0.4f, y), Size(w * 0.2f, h * 0.12f), alpha = f * seg(p, 0.1f + 0.1f * k, 0.2f + 0.1f * k) * (1f - 0.2f * k))
            }
            tagAt(a.tag("httasalsul0", 0, 0), Offset(w * 0.2f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("httasalsul0", 0, 1), Offset(w * 0.8f, h * 0.3f), f * seg(p, 0.3f, 0.45f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 6) {
                val x = w * (0.85f - 0.13f * k)
                drawCircle(Qn.Parch, w * 0.025f, Offset(x, h * 0.55f), alpha = f * seg(p, 0.05f + 0.06f * k, 0.1f + 0.06f * k) * (1f - 0.13f * k))
                if (k > 0) drawLine(Qn.Parch, Offset(x + w * 0.03f, h * 0.55f), Offset(x + w * 0.1f, h * 0.55f), w * 0.006f, alpha = f * seg(p, 0.05f + 0.06f * k, 0.1f + 0.06f * k) * (1f - 0.13f * k))
            }
            tagAt(a.tag("httasalsul1", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            qIcon("cross", Offset(w * 0.5f, h * 0.8f), w * 0.08f, Qn.Rose, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("httasalsul1", 0, 1), Offset(w * 0.5f, h * 0.68f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 6) figure(Offset(w * (0.85f - 0.13f * k), h * 0.84f), h * 0.14f, Qn.Person, f * (1f - 0.13f * k))
            for (k in 0 until 5) speech153(Offset(w * (0.8f - 0.13f * k), h * 0.66f), w * 0.025f, V153.Wave, f * seg(p, 0.1f + 0.06f * k, 0.16f + 0.06f * k) * (1f - 0.15f * k), a.t, -1f)
            tagAt(a.tag("httasalsul2", 0, 0), Offset(w * 0.85f, h * 0.44f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("httasalsul2", 0, 1), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.25f, 0.4f))
            tagAt(a.tag("httasalsul2", 0, 2), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            softGlow(Offset(w * 0.1f, h * 0.6f), w * 0.1f, Qn.GoldLight, f)
            for (k in 0 until 5) drawCircle(Qn.Parch, w * 0.022f, Offset(w * (0.25f + 0.14f * k), h * 0.6f), alpha = f * seg(p, 0.1f + 0.08f * k, 0.15f + 0.08f * k))
            val b = seg(p, 0.55f, 0.8f)
            drawLine(Qn.GoldLight, Offset(w * 0.85f, h * 0.84f), Offset(mix(w * 0.85f, w * 0.05f, b), h * 0.84f), w * 0.006f, alpha = f * b)
            tagAt(a.tag("httasalsul3", 0, 0), Offset(w * 0.5f, h * 0.92f), f * seg(p, 0.6f, 0.75f))
            tagAt(a.tag("httasalsul3", 0, 1), Offset(w * 0.15f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("httasalsul3", 0, 2), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.75f, 0.9f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ht-qanun ═════════════
internal fun DrawScope.htqanunScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htqanun", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            crack153(Offset(w * 0.5f, h * 0.86f), w * 0.4f, seg(p, 0.1f, 0.4f), f)
            qIcon("scroll", Offset(w * 0.75f, h * 0.5f), w * 0.12f, Qn.Parch, f, a.t)
            tagAt(a.tag("htqanun0", 0, 0), Offset(w * 0.75f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htqanun0", 0, 1), Offset(w * 0.3f, h * 0.6f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.5f, h * 0.5f), w * 0.16f, Qn.Parch, f, a.t)
            tagAt(a.tag("htqanun1", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            drawCircle(Qn.Parch, w * 0.06f, Offset(w * 0.5f, h * 0.8f), alpha = f * 0.6f, style = Stroke(w * 0.006f))
            tagAt(a.tag("htqanun1", 0, 1), Offset(w * 0.8f, h * 0.8f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF2F6B44), Offset(w * 0.1f, h * 0.6f), Size(w * 0.8f, h * 0.24f), alpha = f)
            tagAt(a.tag("htqanun2", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
            val hit = seg(p, 0.55f, 0.65f)
            val roll = seg(p, 0.65f, 0.95f)
            drawCircle(Color.White, w * 0.025f, Offset(mix(w * 0.6f, w * 0.2f, roll), h * 0.72f), alpha = f * seg(p, 0.25f, 0.35f))
            tagAt(a.tag("htqanun2", 0, 1), Offset(w * 0.6f, h * 0.5f), f * seg(p, 0.25f, 0.4f))
            drawLine(Color(0xFFC9A46A), Offset(mix(w * 0.95f, w * 0.66f, hit), h * 0.68f), Offset(mix(w * 1.2f, w * 0.91f, hit), h * 0.6f), w * 0.012f, StrokeCap.Round, alpha = f * seg(p, 0.45f, 0.55f))
            tagAt(a.tag("htqanun2", 0, 2), Offset(w * 0.85f, h * 0.44f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            clock165(Offset(w * 0.5f, h * 0.5f), w * 0.15f, f, a.t)
            tagAt(a.tag("htqanun3", 0, 0), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htqanun3", 0, 1), Offset(w * 0.5f, h * 0.82f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ht-khaliq ═════════════
internal fun DrawScope.htkhaliqScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htkhaliq", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) qIcon(listOf("tree", "house", "star", "mountain")[k], Offset(w * (0.2f + 0.2f * k), h * 0.7f), w * 0.08f, Qn.Parch, f, a.t)
            tagAt(a.tag("htkhaliq0", 0, 0), Offset(w * 0.5f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htkhaliq0", 0, 1), Offset(w * 0.5f, h * 0.26f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.75f, h * 0.84f), h * 0.18f, Qn.Person, f, arms = 0.5f)
            drawRect(Color(0xFF8A6A40), Offset(w * 0.62f, h * 0.72f), Size(w * 0.08f, h * 0.06f), alpha = f)
            tagAt(a.tag("htkhaliq1", 0, 1), Offset(w * 0.72f, h * 0.44f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
            figure(Offset(w * 0.3f, h * 0.84f), h * 0.18f, Qn.Person, f * seg(p, 0.5f, 0.6f), arms = 0.6f, face = 1f)
            drawLine(Qn.Gold, Offset(w * 0.36f, h * 0.68f), Offset(w * 0.44f, h * 0.6f), w * 0.012f, StrokeCap.Round, alpha = f * seg(p, 0.5f, 0.6f))
            tagAt(a.tag("htkhaliq1", 0, 2), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
            tagAt(a.tag("htkhaliq1", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            softGlow(Offset(w * 0.5f, h * 0.4f), w * 0.3f, Qn.GoldLight, f * 0.25f)
            tagAt(a.tag("htkhaliq2", 0, 0), Offset(w * 0.5f, h * 0.76f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htkhaliq2", 0, 1), Offset(w * 0.5f, h * 0.46f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            tagAt(a.tag("htkhaliq2", 0, 2), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawRect(Qn.Parch, Offset(w * 0.15f, h * 0.38f), Size(w * 0.45f, h * 0.34f), alpha = f)
            drawRect(Color(0xFF8FC1E3), Offset(w * 0.17f, h * 0.4f), Size(w * 0.41f, h * 0.18f), alpha = f)
            qIcon("tree", Offset(w * 0.3f, h * 0.62f), w * 0.08f, Qn.Leaf, f, a.t)
            qIcon("house", Offset(w * 0.46f, h * 0.62f), w * 0.07f, Color(0xFFC9A46A), f, a.t)
            figure(Offset(w * 0.8f, h * 0.84f), h * 0.18f, Qn.Person, f, arms = 0.6f)
            tagAt(a.tag("htkhaliq3", 0, 0), Offset(w * 0.4f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("htkhaliq3", 0, 1), Offset(w * 0.6f, h * 0.9f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ ht-ilm ═════════════
internal fun DrawScope.htilmScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htilm", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            tagAt(a.tag("htilm0", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            for (k in 0 until 12) qIcon("star", Offset(w * (0.2f + 0.2f * (k % 4)), h * (0.34f + 0.1f * (k / 4))), w * 0.04f, Qn.GoldLight, f * seg(p, 0.25f + 0.02f * k, 0.3f + 0.02f * k), a.t)
            tagAt(a.tag("htilm0", 0, 1), Offset(w * 0.3f, h * 0.7f), f * seg(p, 0.35f, 0.5f))
            qIcon("book", Offset(w * 0.72f, h * 0.74f), w * 0.1f, Qn.Parch, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("htilm0", 0, 2), Offset(w * 0.72f, h * 0.9f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            qIcon("cup", Offset(w * 0.78f, h * 0.56f), w * 0.1f, Qn.Parch, f * seg(p, 0.05f, 0.15f), a.t)
            plane165(Offset(w * 0.42f, h * 0.56f), w * 0.16f, f * seg(p, 0.3f, 0.4f))
            qIcon("drop", Offset(w * 0.2f, h * 0.56f), w * 0.08f, Qn.Jade, f * seg(p, 0.55f, 0.65f), a.t)
            row131(a, "htilm1", 3, h * 0.3f, p, f, from = 0.05f, step = 0.25f)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.5f, h * 0.84f), h * 0.18f, Qn.Person, f, lean = -0.1f)
            row131(a, "htilm2", 3, h * 0.3f, p, f, from = 0.05f, step = 0.25f)
            qIcon("check", Offset(w * 0.5f, h * 0.52f), w * 0.06f, Qn.Jade, f * seg(p, 0.8f, 0.9f), a.t)
        },
        { p, f ->
            veil131(f)
            qIcon("child", Offset(w * 0.82f, h * 0.76f), w * 0.08f, Qn.Person, f, a.t)
            figure(Offset(w * 0.55f, h * 0.84f), h * 0.18f, Qn.Person, f)
            qIcon("mat", Offset(w * 0.45f, h * 0.86f), w * 0.08f, Color(0xFF3F9A5C), f * seg(p, 0.35f, 0.45f), a.t)
            grave153(Offset(w * 0.25f, h * 0.76f), w * 0.09f, f * seg(p, 0.6f, 0.7f))
            softGlow(Offset(w * 0.12f, h * 0.5f), w * 0.08f, Qn.GoldLight, f * seg(p, 0.7f, 0.8f))
            tagAt(a.tag("htilm3", 0, 0), Offset(w * 0.82f, h * 0.5f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("htilm3", 0, 1), Offset(w * 0.5f, h * 0.5f), f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("htilm3", 0, 2), Offset(w * 0.2f, h * 0.3f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Gold)
        },
    )
}
