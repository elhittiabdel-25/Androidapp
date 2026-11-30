package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 180 (2026-11-30): «رسول الأميين» of Dr Haitham Talaat, part 1: how religion appeared, monotheism first, idols
 * as intermediaries, the blind men and the elephant (the elephant is only a large grey shape, never an animal
 * drawing), values no atom carries, reason that excuses crimes. Rows read right to left; tags with the Name of Allah
 * at the top. Codex: idols never drawn (an empty plinth); Allah never drawn.
 */

private fun DrawScope.plinth180(c: Offset, s: Float, alpha: Float) {
    drawRect(Color(0xFF5A5460), Offset(c.x - s * 0.5f, c.y - s * 0.15f), Size(s, s * 0.3f), alpha = alpha)
    drawRect(Color(0xFF6A6470), Offset(c.x - s * 0.6f, c.y + s * 0.15f), Size(s * 1.2f, s * 0.1f), alpha = alpha)
}

// ═════════════ ru-nashaa ═════════════
internal fun DrawScope.runashaaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun sea(alpha: Float, rough: Float) {
        for (k in 0 until 5) drawLine(Color(0xFF3E6A8A), Offset(0f, h * (0.78f + 0.05f * k) + kotlin.math.sin(a.t * (1f + 2f * rough) + k) * h * 0.02f * rough), Offset(w, h * (0.78f + 0.05f * k) - kotlin.math.sin(a.t + k) * h * 0.02f * rough), w * 0.012f, alpha = alpha * 0.7f)
    }
    film98(a, "runashaa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            moodFigure153(Offset(w * 0.7f, h * 0.88f), h * 0.17f, 2, f)
            cloud38(Offset(w * 0.3f, h * 0.25f), w * 0.1f, Color(0xFF6C7788), f)
            val flash = if (((a.t * 1.3f) % 1f) < 0.07f) 1f else 0f
            softGlow(Offset(w * 0.3f, h * 0.35f), w * 0.12f, Qn.GoldLight, f * flash * 0.7f)
            tagAt(a.tag("runashaa0", 0, 0), Offset(w * 0.7f, h * 0.52f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("runashaa0", 0, 1), Offset(w * 0.3f, h * 0.55f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            cloud38(Offset(w * 0.75f, h * 0.3f), w * 0.08f, Color(0xFF6C7788), f)
            mosque12(Offset(w * 0.3f, h * 0.86f), w * 0.26f, Qn.Parch, Qn.Jade, f * seg(p, 0.4f, 0.5f))
            qIcon("lawbook", Offset(w * 0.3f, h * 0.48f), w * 0.08f, Qn.Gold, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("runashaa1", 0, 0), Offset(w * 0.75f, h * 0.48f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("runashaa1", 0, 1), Offset(w * 0.3f, h * 0.3f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            sun12(Offset(w * mix(0.85f, 0.15f, (a.t * 0.1f) % 1f), h * 0.3f), w * 0.04f, f)
            for (k in 0 until 4) figure(Offset(w * (0.75f - 0.15f * k), h * 0.88f), h * 0.14f, Qn.Person, f, walk = a.t * 2f)
            tagAt(a.tag("runashaa2", 0, 0), Offset(w * 0.72f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("runashaa2", 0, 1), Offset(w * 0.3f, h * 0.5f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            val calm = seg(p, 0.35f, 0.7f)
            sea(f, 1f - calm)
            moodFigure153(Offset(w * 0.72f, h * 0.76f), h * 0.15f, if (calm > 0.5f) 1 else 2, f)
            tagAt(a.tag("runashaa3", 0, 0), Offset(w * 0.3f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("runashaa3", 0, 1), Offset(w * 0.72f, h * 0.42f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ ru-tawhid ═════════════
internal fun DrawScope.rutawhidScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "rutawhid", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val c = Offset(w * 0.75f, h * 0.62f)
            softGlow(c, w * 0.1f, Qn.GoldLight, f * 0.7f)
            drawCircle(Qn.Gold, w * 0.02f, c, alpha = f)
            drawLine(Qn.Parch, Offset(w * 0.68f, h * 0.62f), Offset(w * 0.45f, h * 0.62f), w * 0.004f, alpha = f * seg(p, 0.35f, 0.5f) * 0.6f)
            for (k in 0 until 4) drawCircle(Dim145, w * 0.015f, Offset(w * (0.38f - 0.07f * k), h * (0.58f + 0.03f * (k % 2))), alpha = f * seg(p, 0.45f + 0.05f * k, 0.55f + 0.05f * k))
            tagAt(a.tag("rutawhid0", 0, 0), Offset(w * 0.75f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("rutawhid0", 0, 1), Offset(w * 0.28f, h * 0.4f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("rutawhid1", 0, 2), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
            plain97(Offset(w * 0.78f, h * 0.45f), w * 0.08f, a, "rutawhid1", 0, f * seg(p, 0.05f, 0.25f))
            for (k in 0 until 5) figure(Offset(w * (0.6f - 0.09f * k), h * 0.88f), h * 0.1f, Qn.Person, f * seg(p, 0.3f + 0.04f * k, 0.4f + 0.04f * k))
            softGlow(Offset(w * 0.42f, h * 0.36f), w * 0.1f, Qn.GoldLight, f * seg(p, 0.6f, 0.75f) * 0.5f)
            tagAt(a.tag("rutawhid1", 0, 1), Offset(w * 0.4f, h * 0.62f), f * seg(p, 0.3f, 0.45f))
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.78f, h * 0.45f), w * 0.08f, a, "rutawhid2", 0, f * seg(p, 0.05f, 0.25f))
            drawCircle(Color(0xFF2E5A6A), w * 0.18f, Offset(w * 0.35f, h * 0.6f), alpha = f * 0.8f)
            drawOval(Color(0xFF4E7A4A), Offset(w * 0.3f, h * 0.5f), Size(w * 0.12f, h * 0.18f), alpha = f * 0.8f)
            for (k in 0 until 4) softGlow(Offset(w * (0.25f + 0.07f * k), h * (0.5f + 0.06f * (k % 2))), w * 0.02f, Qn.GoldLight, f * seg(p, 0.4f + 0.06f * k, 0.5f + 0.06f * k))
            tagAt(a.tag("rutawhid2", 0, 1), Offset(w * 0.35f, h * 0.86f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            veil131(f)
            val path = Path().apply { moveTo(w * 0.9f, h * 0.55f); cubicTo(w * 0.7f, h * 0.65f, w * 0.4f, h * 0.55f, w * 0.1f, h * 0.7f) }
            drawPath(path, Color(0xFF8FC6E0), alpha = f, style = Stroke(w * 0.04f))
            for (k in 0 until 8) drawCircle(Color(0xFF6A5A40), w * 0.01f, Offset(w * (0.12f + 0.04f * k), h * (0.66f + 0.01f * (k % 2))), alpha = f * seg(p, 0.45f, 0.65f))
            tagAt(a.tag("rutawhid3", 0, 0), Offset(w * 0.78f, h * 0.38f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("rutawhid3", 0, 1), Offset(w * 0.25f, h * 0.48f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ru-wasait ═════════════
internal fun DrawScope.ruwasaitScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ruwasait", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain180(Offset(w * 0.72f, h * 0.72f), w * 0.16f, f)
            figure(Offset(w * 0.4f, h * 0.88f), h * 0.15f, Dim145, f, lean = 0.3f)
            drawLine(Dim145, Offset(w * 0.45f, h * 0.7f), Offset(w * 0.68f, h * 0.68f), w * 0.004f, alpha = f * seg(p, 0.4f, 0.55f))
            drawLine(Dim145, Offset(w * 0.72f, h * 0.62f), Offset(w * 0.72f, h * 0.3f), w * 0.004f, alpha = f * seg(p, 0.5f, 0.65f))
            tagAt(a.tag("ruwasait0", 0, 0), Offset(w * 0.72f, h * 0.52f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ruwasait0", 0, 1), Offset(w * 0.4f, h * 0.4f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.75f, h * 0.5f), w * 0.09f, a, "ruwasait1", 0, f * seg(p, 0.05f, 0.25f))
            plain180(Offset(w * 0.32f, h * 0.72f), w * 0.14f, f * seg(p, 0.3f, 0.4f))
            qIcon("cross", Offset(w * 0.32f, h * 0.5f), w * 0.07f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("ruwasait1", 0, 1), Offset(w * 0.32f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            mosque12(Offset(w * 0.72f, h * 0.86f), w * 0.26f, Qn.Parch, Qn.Jade, f)
            qIcon("mat", Offset(w * 0.72f, h * 0.9f), w * 0.3f, Qn.Jade, f * 0.6f, a.t)
            for (k in 0 until 4) figure(Offset(w * (0.38f - 0.07f * k), h * 0.88f), h * 0.13f, Qn.Person, f * seg(p, 0.45f, 0.55f))
            tagAt(a.tag("ruwasait2", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("ruwasait2", 0, 1), Offset(w * 0.28f, h * 0.5f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.75f, h * 0.7f), w * 0.3f, Qn.Parch, f, a.t)
            softGlow(Offset(w * 0.75f, h * 0.66f), w * 0.1f, Qn.GoldLight, f * 0.5f)
            figure(Offset(w * 0.5f, h * 0.88f), h * 0.15f, Dim145, f)
            figure(Offset(w * 0.25f, h * 0.88f), h * 0.15f, Qn.Person, f, lean = -0.2f)
            tagAt(a.tag("ruwasait3", 0, 0), Offset(w * 0.45f, h * 0.5f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ruwasait3", 0, 1), Offset(w * 0.75f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
    )
}

private fun DrawScope.plain180(c: Offset, s: Float, alpha: Float) = plinth180(c, s, alpha)

// ═════════════ ru-fil ═════════════
internal fun DrawScope.rufilScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun bulk(alpha: Float) {
        drawOval(Color(0xFF6A6A74), Offset(w * 0.25f, h * 0.42f), Size(w * 0.5f, h * 0.3f), alpha = alpha)
        for (k in 0 until 4) drawRect(Color(0xFF6A6A74), Offset(w * (0.3f + 0.12f * k), h * 0.66f), Size(w * 0.06f, h * 0.2f), alpha = alpha)
    }
    film98(a, "rufil", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            bulk(f * 0.35f)
            for (k in 0 until 3) figure(Offset(w * (0.85f - 0.3f * k), h * 0.88f), h * 0.14f, Dim145, f, lean = -0.2f)
            tagAt(a.tag("rufil0", 0, 0), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rufil0", 0, 1), Offset(w * 0.8f, h * 0.36f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
            tagAt(a.tag("rufil0", 0, 2), Offset(w * 0.25f, h * 0.36f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val show = seg(p, 0.1f, 0.5f)
            bulk(f * mix(0.35f, 1f, show))
            for (k in 0 until 3) figure(Offset(w * (0.85f - 0.3f * k), h * 0.88f), h * 0.14f, Dim145, f)
            tagAt(a.tag("rufil1", 0, 0), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) {
                val x = w * (0.82f - 0.16f * k)
                tagAt(a.tag("rufil2", 0, k), Offset(x, h * 0.7f), f * seg(p, 0.05f + 0.1f * k, 0.15f + 0.1f * k))
            }
            revelation153(Offset(w * 0.5f, h * 0.46f), f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("rufil2", 0, 4), Offset(w * 0.5f, h * 0.28f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.88f), h * 0.17f, Qn.Person, f)
            qIcon("point", Offset(w * 0.3f, h * 0.55f), w * 0.1f, Qn.Gold, f * seg(p, 0.35f, 0.45f), a.t)
            tagAt(a.tag("rufil3", 0, 0), Offset(w * 0.72f, h * 0.52f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rufil3", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ru-qiyam ═════════════
internal fun DrawScope.ruqiyamScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ruqiyam", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val c = Offset(w * 0.75f, h * 0.6f)
            drawCircle(Qn.Gold, w * 0.025f, c, alpha = f)
            for (k in 0 until 3) drawOval(Qn.Parch, Offset(c.x - w * 0.1f, c.y - w * 0.035f), Size(w * 0.2f, w * 0.07f), alpha = f * 0.5f, style = Stroke(w * 0.004f))
            qIcon("cross", Offset(w * 0.45f, h * 0.6f), w * 0.06f, Qn.Rose, f * seg(p, 0.35f, 0.45f), a.t)
            qIcon("cross", Offset(w * 0.22f, h * 0.6f), w * 0.06f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("ruqiyam0", 0, 0), Offset(w * 0.75f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ruqiyam0", 0, 1), Offset(w * 0.45f, h * 0.44f), f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("ruqiyam0", 0, 2), Offset(w * 0.22f, h * 0.44f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.75f, h * 0.5f), w * 0.09f, a, "ruqiyam1", 0, f * seg(p, 0.05f, 0.25f))
            moodFigure153(Offset(w * 0.3f, h * 0.88f), h * 0.16f, 1, f * seg(p, 0.5f, 0.6f))
            tagAt(a.tag("ruqiyam1", 0, 1), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("scale", Offset(w * 0.72f, h * 0.64f), w * 0.22f, Qn.Parch, f, a.t)
            revelation153(Offset(w * 0.3f, h * 0.64f), f * seg(p, 0.45f, 0.6f), a.t)
            qIcon("light", Offset(w * 0.3f, h * 0.62f), w * 0.08f, Qn.Gold, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("ruqiyam2", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ruqiyam2", 0, 1), Offset(w * 0.3f, h * 0.38f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.75f, h * 0.7f), w * 0.1f, Qn.Rose, f, a.t)
            qIcon("scroll", Offset(w * 0.5f, h * 0.7f), w * 0.1f, Qn.Parch, f * seg(p, 0.25f, 0.35f), a.t)
            drawCircle(Qn.Parch, w * 0.08f, Offset(w * 0.22f, h * 0.62f), alpha = f * seg(p, 0.55f, 0.65f), style = Stroke(w * 0.01f))
            drawLine(Qn.Parch, Offset(w * 0.28f, h * 0.68f), Offset(w * 0.34f, h * 0.76f), w * 0.015f, alpha = f * seg(p, 0.55f, 0.65f))
            tagAt(a.tag("ruqiyam3", 0, 0), Offset(w * 0.75f, h * 0.48f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("ruqiyam3", 0, 1), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.25f, 0.4f), ink = ArtInk.Ember)
            tagAt(a.tag("ruqiyam3", 0, 2), Offset(w * 0.22f, h * 0.42f), f * seg(p, 0.55f, 0.7f))
        },
    )
}

// ═════════════ ru-aqlana ═════════════
internal fun DrawScope.ruaqlanaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ruaqlana", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.88f), h * 0.17f, Qn.Person, f)
            softGlow(Offset(w * 0.72f, h * 0.7f), w * 0.08f, Qn.GoldLight, f * (1f - seg(p, 0.3f, 0.5f)) * 0.6f)
            qIcon("flame", Offset(w * 0.3f, h * 0.72f), w * 0.1f, Qn.Rose, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("ruaqlana0", 0, 0), Offset(w * 0.72f, h * 0.48f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("ruaqlana0", 0, 1), Offset(w * 0.3f, h * 0.5f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) figure(Offset(w * (0.85f - 0.08f * k), h * 0.88f), h * 0.15f, Dim145, f)
            for (k in 0 until 4) figure(Offset(w * (0.38f - 0.08f * k), h * 0.88f), h * 0.11f, Qn.Person, f * seg(p, 0.4f, 0.5f))
            drawLine(Qn.Rose, Offset(w * 0.5f, h * 0.6f), Offset(w * 0.5f, h * 0.92f), w * 0.006f, alpha = f * seg(p, 0.45f, 0.55f))
            tagAt(a.tag("ruaqlana1", 0, 0), Offset(w * 0.72f, h * 0.5f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ruaqlana1", 0, 1), Offset(w * 0.28f, h * 0.56f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            qIcon("bed", Offset(w * 0.72f, h * 0.76f), w * 0.22f, Qn.Parch, f, a.t)
            qIcon("scroll", Offset(w * 0.35f, h * 0.66f), w * 0.1f, Qn.Rose, f * seg(p, 0.3f, 0.4f), a.t)
            tagAt(a.tag("ruaqlana2", 0, 0), Offset(w * 0.72f, h * 0.48f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ruaqlana2", 0, 1), Offset(w * 0.35f, h * 0.44f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val c = Offset(w * 0.72f, h * 0.62f)
            drawRect(Color(0xFF5A6478), Offset(c.x - w * 0.1f, c.y - h * 0.14f), Size(w * 0.2f, h * 0.28f), alpha = f)
            drawRect(Color(0xFF223040), Offset(c.x - w * 0.08f, c.y - h * 0.11f), Size(w * 0.16f, h * 0.05f), alpha = f)
            for (r in 0 until 3) for (q in 0 until 3) drawRect(Qn.Parch, Offset(c.x - w * 0.08f + q * w * 0.055f, c.y - h * 0.03f + r * h * 0.05f), Size(w * 0.04f, h * 0.035f), alpha = f * 0.7f)
            qIcon("cross", Offset(w * 0.3f, h * 0.62f), w * 0.1f, Qn.Rose, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("ruaqlana3", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ruaqlana3", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
    )
}
