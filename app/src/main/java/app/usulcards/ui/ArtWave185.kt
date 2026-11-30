package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 185 (2026-11-30): «المرأة بين الإسلام والإلحاد» of Dr Haitham Talaat, part 1: which honoured the woman, the
 * woman before Islam, her own wealth, qiwama as a duty, guardianship in marriage, inheritance as a whole system.
 * Rows read right to left. Codex: women only as covered silhouettes (woman153), Umar as his roundel, no burial shown
 * (only a dimming light), no animals.
 */

private fun DrawScope.shield185(c: Offset, s: Float, alpha: Float) {
    val p = Path().apply {
        moveTo(c.x, c.y - s * 0.5f)
        lineTo(c.x + s * 0.4f, c.y - s * 0.35f)
        quadraticBezierTo(c.x + s * 0.4f, c.y + s * 0.25f, c.x, c.y + s * 0.5f)
        quadraticBezierTo(c.x - s * 0.4f, c.y + s * 0.25f, c.x - s * 0.4f, c.y - s * 0.35f)
        close()
    }
    drawPath(p, Qn.Gold, alpha = alpha * 0.25f)
    drawPath(p, Qn.Gold, alpha = alpha, style = Stroke(s * 0.05f))
}

private fun DrawScope.boat185(c: Offset, s: Float, alpha: Float, t: Float) {
    val y = c.y + kotlin.math.sin(t * 1.5f) * s * 0.03f
    val hull = Path().apply {
        moveTo(c.x - s * 0.5f, y)
        lineTo(c.x + s * 0.5f, y)
        lineTo(c.x + s * 0.35f, y + s * 0.2f)
        lineTo(c.x - s * 0.35f, y + s * 0.2f)
        close()
    }
    drawPath(hull, Color(0xFF8A6A4A), alpha = alpha)
    drawLine(Qn.Parch, Offset(c.x, y), Offset(c.x, y - s * 0.6f), s * 0.03f, alpha = alpha)
    val sail = Path().apply { moveTo(c.x, y - s * 0.58f); lineTo(c.x + s * 0.32f, y - s * 0.08f); lineTo(c.x, y - s * 0.08f); close() }
    drawPath(sail, Qn.Parch, alpha = alpha * 0.85f)
}

private fun DrawScope.waves185(y: Float, alpha: Float, t: Float) {
    val w = size.width
    for (k in 0 until 3) {
        val p = Path()
        val yy = y + k * w * 0.03f
        p.moveTo(0f, yy)
        var x = 0f
        while (x < w) {
            p.quadraticBezierTo(x + w * 0.05f, yy - w * 0.02f * kotlin.math.sin(t + k), x + w * 0.1f, yy)
            x += w * 0.1f
        }
        drawPath(p, Color(0xFF3E6A8A), alpha = alpha * (0.7f - 0.2f * k), style = Stroke(w * 0.006f))
    }
}

// ═════════════ mr-karama ═════════════
internal fun DrawScope.mrkaramaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "mrkarama", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val tx = w * 0.72f
            drawLine(Dim145, Offset(tx, h * 0.86f), Offset(tx, h * 0.5f), w * 0.01f, alpha = f)
            for (k in 0 until 3) {
                val y = h * (0.72f - 0.1f * k)
                drawLine(Dim145, Offset(tx, y), Offset(tx + w * (0.08f - 0.02f * k), y - h * 0.06f), w * 0.006f, alpha = f)
                drawLine(Dim145, Offset(tx, y), Offset(tx - w * (0.08f - 0.02f * k), y - h * 0.06f), w * 0.006f, alpha = f)
            }
            woman153(Offset(w * 0.3f, h * 0.86f), h * 0.22f, Dim145, f * (1f - 0.6f * seg(p, 0.5f, 0.8f)))
            tagAt(a.tag("mrkarama0", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("mrkarama0", 0, 1), Offset(w * 0.3f, h * 0.5f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                val x = w * (0.78f - 0.28f * k)
                val on = seg(p, 0.05f + 0.25f * k, 0.18f + 0.25f * k)
                if (k == 0) {
                    drawCircle(Qn.GoldLight, w * 0.03f, Offset(x, h * 0.74f), alpha = f * on)
                    softGlow(Offset(x, h * 0.74f), w * 0.07f, Qn.GoldLight, f * on * 0.5f)
                } else woman153(Offset(x, h * 0.86f), h * (0.2f + 0.02f * k), Qn.Parch, f * on, lean = if (k == 2) 0.15f else 0f)
                softGlow(Offset(x, h * 0.6f), w * 0.1f, Qn.Gold, f * on * 0.25f)
                tagAt(a.tag("mrkarama1", 0, k), Offset(x, h * 0.4f), f * on, ink = ArtInk.Gold)
            }
        },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.6f, h * 0.84f), h * 0.24f, Qn.Parch, f, sit = 0.6f)
            for (k in 0 until 3) qIcon("tree", Offset(w * (0.45f + 0.12f * k), h * 0.92f), w * 0.06f, Qn.Jade, f * seg(p, 0.4f + 0.08f * k, 0.5f + 0.08f * k), a.t)
            softGlow(Offset(w * 0.55f, h * 0.9f), w * 0.2f, Qn.GoldLight, f * seg(p, 0.45f, 0.7f) * 0.5f)
            tagAt(a.tag("mrkarama2", 0, 0), Offset(w * 0.6f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("mrkarama2", 0, 1), Offset(w * 0.25f, h * 0.7f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) {
                val x = w * (0.82f - 0.18f * k)
                val on = seg(p, 0.05f + 0.15f * k, 0.15f + 0.15f * k)
                qIcon("heart", Offset(x, h * 0.62f), w * (if (k < 3) 0.12f else 0.08f), if (k < 3) Qn.Rose else Qn.Parch, f * on, a.t)
            }
            tagAt(a.tag("mrkarama3", 0, 0), Offset(w * 0.64f, h * 0.42f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("mrkarama3", 0, 1), Offset(w * 0.28f, h * 0.42f), f * seg(p, 0.5f, 0.65f))
        },
    )
}

// ═════════════ mr-jahiliyya ═════════════
internal fun DrawScope.mrjahiliyyaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "mrjahiliyya", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val mv = seg(p, 0.3f, 0.8f)
            woman153(Offset(mix(w * 0.75f, w * 0.35f, mv), h * 0.86f), h * 0.2f, Dim145, f)
            qIcon("sack", Offset(mix(w * 0.62f, w * 0.22f, mv), h * 0.8f), w * 0.1f, Dim145, f, a.t)
            tagAt(a.tag("mrjahiliyya0", 0, 0), Offset(w * 0.72f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("mrjahiliyya0", 0, 1), Offset(w * 0.28f, h * 0.5f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.5f, h * 0.55f), w * 0.11f, a, "mrjahiliyya1", 0, 1, f * seg(p, 0.05f, 0.25f))
            tagAt(a.tag("mrjahiliyya1", 0, 1), Offset(w * 0.5f, h * 0.82f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawArc(Color(0xFF6A5A48), 180f, 180f, true, Offset(w * 0.3f, h * 0.72f), Size(w * 0.4f, h * 0.2f), alpha = f)
            val dim = 1f - 0.7f * seg(p, 0.45f, 0.8f)
            softGlow(Offset(w * 0.5f, h * 0.76f), w * 0.08f, Qn.GoldLight, f * dim * 0.7f)
            drawCircle(Qn.GoldLight, w * 0.015f, Offset(w * 0.5f, h * 0.76f), alpha = f * dim)
            tagAt(a.tag("mrjahiliyya2", 0, 0), Offset(w * 0.72f, h * 0.42f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("mrjahiliyya2", 0, 1), Offset(w * 0.3f, h * 0.42f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            veil131(f)
            drawCircle(Qn.Rose, w * 0.05f, Offset(w * 0.72f, h * 0.64f), alpha = f * 0.6f * (1f - 0.5f * seg(p, 0.2f, 0.4f)))
            qIcon("cross", Offset(w * 0.72f, h * 0.64f), w * 0.06f, Qn.Rose, f * seg(p, 0.15f, 0.25f), a.t)
            drawRect(Qn.Parch, topLeft = Offset(w * 0.12f, h * 0.5f), size = Size(w * 0.34f, h * 0.24f), alpha = f * seg(p, 0.45f, 0.55f) * 0.25f)
            woman153(Offset(w * 0.24f, h * 0.73f), h * 0.18f, Dim145, f * seg(p, 0.5f, 0.6f))
            qIcon("coin", Offset(w * 0.38f, h * 0.6f), w * 0.07f, Qn.Gold, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("mrjahiliyya3", 0, 0), Offset(w * 0.72f, h * 0.42f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("mrjahiliyya3", 0, 1), Offset(w * 0.29f, h * 0.42f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ mr-dhimma ═════════════
internal fun DrawScope.mrdhimmaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "mrdhimma", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.68f, h * 0.86f), h * 0.24f, Qn.Parch, f)
            qIcon("sack", Offset(w * 0.4f, h * 0.76f), w * 0.14f, Qn.Gold, f * seg(p, 0.3f, 0.45f), a.t)
            qIcon("pen", Offset(w * 0.28f, h * 0.66f), w * 0.07f, Qn.Parch, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("mrdhimma0", 0, 0), Offset(w * 0.68f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("mrdhimma0", 0, 1), Offset(w * 0.34f, h * 0.48f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            qIcon("lock", Offset(w * 0.5f, h * 0.84f), w * 0.1f, Qn.Gold, f, a.t)
            for (k in 0 until 3) {
                val x = w * (0.78f - 0.28f * k)
                val on = seg(p, 0.05f + 0.25f * k, 0.18f + 0.25f * k)
                qIcon("hands", Offset(x, h * 0.62f), w * 0.1f, Dim145, f * on, a.t)
                qIcon("cross", Offset(x, h * 0.62f), w * 0.06f, Qn.Rose, f * seg(p, 0.12f + 0.25f * k, 0.22f + 0.25f * k), a.t)
                tagAt(a.tag("mrdhimma1", 0, k), Offset(x, h * 0.44f), f * on)
            }
        },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.7f, h * 0.86f), h * 0.22f, Qn.Parch, f)
            for (k in 0 until 5) {
                val on = seg(p, 0.2f + 0.08f * k, 0.3f + 0.08f * k)
                qIcon("coin", Offset(mix(w * 0.3f, w * 0.55f, on), h * (0.7f - 0.04f * k)), w * 0.06f, Qn.Gold, f * (0.4f + 0.6f * on), a.t)
            }
            tagAt(a.tag("mrdhimma2", 0, 0), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.75f, h * 0.86f), h * 0.22f, Qn.Parch, f)
            for (k in 0 until 4) qIcon("coin", Offset(w * (0.55f - 0.05f * k), h * (0.75f - 0.05f * k)), w * 0.06f, Qn.Gold, f * seg(p, 0.1f + 0.08f * k, 0.2f + 0.08f * k), a.t)
            qIcon("hands", Offset(w * 0.22f, h * 0.66f), w * 0.1f, Dim145, f * seg(p, 0.45f, 0.55f), a.t)
            qIcon("heart", Offset(w * 0.22f, h * 0.52f), w * 0.06f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("mrdhimma3", 0, 0), Offset(w * 0.55f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("mrdhimma3", 0, 1), Offset(w * 0.22f, h * 0.38f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ mr-qiwama ═════════════
internal fun DrawScope.mrqiwamaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "mrqiwama", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.7f, h * 0.86f), h * 0.22f, Qn.Parch, f, walk = a.t * 0.5f)
            val built = seg(p, 0.3f, 0.8f)
            for (k in 0 until 4) drawRect(Color(0xFF8A6A4A), topLeft = Offset(w * 0.2f, h * (0.82f - 0.07f * k)), size = Size(w * 0.24f, h * 0.06f), alpha = f * seg(built, k * 0.25f, k * 0.25f + 0.2f))
            tagAt(a.tag("mrqiwama0", 0, 0), Offset(w * 0.7f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("mrqiwama0", 0, 1), Offset(w * 0.32f, h * 0.44f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.4f, h * 0.86f), h * 0.22f, Qn.Parch, f)
            shield185(Offset(w * 0.62f, h * 0.68f), w * 0.2f, f * seg(p, 0.1f, 0.3f))
            for (k in 0 until 3) drawLine(Qn.Rose, Offset(w * (0.92f - 0.02f * k), h * (0.55f + 0.08f * k)), Offset(w * 0.76f, h * (0.62f + 0.04f * k)), w * 0.006f, alpha = f * seg(p, 0.45f, 0.55f) * (1f - seg(p, 0.6f, 0.75f)))
            tagAt(a.tag("mrqiwama1", 0, 0), Offset(w * 0.7f, h * 0.38f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("mrqiwama1", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.5f, h * 0.72f), w * 0.2f, Qn.Parch, f, a.t)
            for (side in 0 until 2) {
                val x = if (side == 0) w * 0.8f else w * 0.2f
                figure(Offset(x, h * 0.86f), h * 0.2f, Dim145, f * seg(p, 0.05f + 0.35f * side, 0.15f + 0.35f * side))
                for (k in 0 until 3) {
                    val on = seg(p, 0.15f + 0.35f * side + 0.05f * k, 0.3f + 0.35f * side + 0.05f * k)
                    qIcon("coin", Offset(mix(x, w * 0.5f, on), h * 0.7f - h * 0.08f * kotlin.math.sin(on * 3.14f)), w * 0.05f, Qn.Gold, f * on * (1f - seg(on, 0.9f, 1f)), a.t)
                }
                tagAt(a.tag("mrqiwama2", 0, side), Offset(x, h * 0.5f), f * seg(p, 0.05f + 0.35f * side, 0.2f + 0.35f * side))
            }
        },
        { p, f ->
            veil131(f)
            waves185(h * 0.78f, f, a.t)
            boat185(Offset(mix(w * 0.75f, w * 0.35f, seg(p, 0.2f, 0.9f)), h * 0.72f), w * 0.25f, f, a.t)
            tagAt(a.tag("mrqiwama3", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("mrqiwama3", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ mr-wilaya ═════════════
internal fun DrawScope.mrwilayaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "mrwilaya", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.86f), h * 0.22f, Qn.Parch, f)
            woman153(Offset(w * 0.56f, h * 0.86f), h * 0.2f, Qn.Parch, f)
            qIcon("lock", Offset(w * 0.28f, h * 0.7f), w * 0.1f, Dim145, f * seg(p, 0.45f, 0.55f) * (1f - seg(p, 0.7f, 0.85f)), a.t)
            tagAt(a.tag("mrwilaya0", 0, 0), Offset(w * 0.68f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("mrwilaya0", 0, 1), Offset(w * 0.28f, h * 0.5f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.5f, h * 0.86f), h * 0.22f, Qn.Parch, f)
            shield185(Offset(w * 0.66f, h * 0.7f), w * 0.16f, f * seg(p, 0.05f, 0.2f))
            figure(Offset(w * 0.2f, h * 0.86f), h * 0.2f, Dim145, f * seg(p, 0.2f, 0.3f) * (1f - seg(p, 0.4f, 0.6f)), face = 1f)
            qIcon("heart", Offset(w * 0.5f, h * 0.48f), w * 0.07f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
            qIcon("scroll", Offset(w * 0.68f, h * 0.48f), w * 0.07f, Qn.Parch, f * seg(p, 0.65f, 0.75f), a.t)
            tagAt(a.tag("mrwilaya1", 0, 0), Offset(w * 0.22f, h * 0.5f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Ember)
            tagAt(a.tag("mrwilaya1", 0, 1), Offset(w * 0.5f, h * 0.34f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.86f), h * 0.22f, Qn.Parch, f)
            qIcon("scroll", Offset(w * 0.55f, h * 0.68f), w * 0.09f, Qn.Gold, f * seg(p, 0.15f, 0.3f), a.t)
            woman153(Offset(w * 0.28f, h * 0.86f), h * 0.2f, Qn.Parch, f)
            qIcon("check", Offset(w * 0.28f, h * 0.5f), w * 0.07f, Qn.Jade, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("mrwilaya2", 0, 0), Offset(w * 0.72f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("mrwilaya2", 0, 1), Offset(w * 0.28f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.5f, h * 0.86f), h * 0.24f, Qn.Parch, f)
            qIcon("check", Offset(w * 0.72f, h * 0.6f), w * 0.09f, Qn.Jade, f * seg(p, 0.1f, 0.25f), a.t)
            qIcon("cross", Offset(w * 0.28f, h * 0.6f), w * 0.09f, Dim145, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("mrwilaya3", 0, 0), Offset(w * 0.72f, h * 0.42f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("mrwilaya3", 0, 1), Offset(w * 0.28f, h * 0.42f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ mr-mirath ═════════════
internal fun DrawScope.mrmirathScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "mrmirath", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val pull = seg(p, 0.45f, 0.7f)
            for (r in 0 until 4) for (c in 0 until 4) {
                val hi = r == 2 && c == 1
                val o = if (hi) Offset(-w * 0.25f * pull, 0f) else Offset.Zero
                drawRect(if (hi) Qn.Gold else Color(0xFF8A6A4A), topLeft = Offset(w * (0.5f + 0.08f * c), h * (0.82f - 0.07f * r)) + o, size = Size(w * 0.075f, h * 0.06f), alpha = f * seg(p, 0.05f + 0.02f * (r * 4 + c), 0.1f + 0.02f * (r * 4 + c)))
            }
            tagAt(a.tag("mrmirath0", 0, 0), Offset(w * 0.66f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("mrmirath0", 0, 1), Offset(w * 0.3f, h * 0.48f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val icons = listOf("coin", "dates", "mat")
            for (k in 0 until 3) {
                val x = w * (0.78f - 0.28f * k)
                val on = seg(p, 0.05f + 0.25f * k, 0.18f + 0.25f * k)
                qIcon(icons[k], Offset(x, h * 0.64f), w * 0.11f, Qn.Gold, f * on, a.t)
                tagAt(a.tag("mrmirath1", 0, k), Offset(x, h * 0.44f), f * on)
            }
        },
        { p, f ->
            veil131(f)
            qIcon("scale", Offset(w * 0.5f, h * 0.66f), w * 0.3f, Qn.Gold, f, a.t)
            figure(Offset(w * 0.75f, h * 0.9f), h * 0.18f, Qn.Parch, f * seg(p, 0.4f, 0.5f))
            for (k in 0 until 3) qIcon("sack", Offset(w * (0.68f + 0.06f * k), h * 0.78f), w * 0.05f, Dim145, f * seg(p, 0.5f + 0.05f * k, 0.6f + 0.05f * k), a.t)
            tagAt(a.tag("mrmirath2", 0, 0), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("mrmirath2", 0, 1), Offset(w * 0.25f, h * 0.84f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.86f), h * 0.2f, Qn.Parch, f * seg(p, 0.05f, 0.15f))
            woman153(Offset(w * 0.3f, h * 0.86f), h * 0.2f, Qn.Parch, f * seg(p, 0.4f, 0.5f))
            for (side in 0 until 2) {
                val x = if (side == 0) w * 0.72f else w * 0.3f
                qIcon("coin", Offset(x, h * 0.56f), w * 0.07f, Qn.Gold, f * seg(p, 0.15f + 0.35f * side, 0.25f + 0.35f * side), a.t)
                tagAt(a.tag("mrmirath3", 0, side), Offset(x, h * 0.4f), f * seg(p, 0.1f + 0.35f * side, 0.25f + 0.35f * side), ink = ArtInk.Gold)
            }
            drawLine(Qn.GoldLight, Offset(w * 0.4f, h * 0.56f), Offset(w * 0.62f, h * 0.56f), w * 0.004f, alpha = f * seg(p, 0.7f, 0.8f))
            drawLine(Qn.GoldLight, Offset(w * 0.4f, h * 0.58f), Offset(w * 0.62f, h * 0.58f), w * 0.004f, alpha = f * seg(p, 0.7f, 0.8f))
        },
    )
}
