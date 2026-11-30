package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope

/*
 * Wave 170 (2026-11-30): «الرد على أشهر شبهات الملحدين» of Dr Haitham Talaat, part 6: why Muslims fell behind, and
 * the archaeology of the prophets. Kit 153 vocabulary only; prophets never drawn; no statues or idols drawn.
 */

// ═════════════ ht-takhalluf ═════════════
internal fun DrawScope.httakhallufScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "httakhalluf", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) drawRect(Color(0xFF5A6478), Offset(w * (0.55f + 0.09f * k), h * (0.5f - 0.05f * k)), Size(w * 0.07f, h * (0.3f + 0.05f * k)), alpha = f)
            tagAt(a.tag("httakhalluf0", 0, 0), Offset(w * 0.3f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("httakhalluf0", 0, 1), Offset(w * 0.7f, h * 0.2f), f * seg(p, 0.35f, 0.5f))
            qIcon("scale", Offset(w * 0.3f, h * 0.6f), w * 0.12f, Qn.Gold, f * seg(p, 0.55f, 0.7f), a.t)
        },
        { p, f ->
            veil131(f)
            mosque12(Offset(w * 0.5f, h * 0.82f), w * 0.3f, Qn.Parch, Qn.Jade, f)
            for (k in 0 until 5) qIcon("book", Offset(w * (0.15f + 0.175f * k), h * 0.36f), w * 0.06f, Qn.Gold, f * seg(p, 0.2f + 0.06f * k, 0.28f + 0.06f * k), a.t)
            tagAt(a.tag("httakhalluf1", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("httakhalluf1", 0, 1), Offset(w * 0.3f, h * 0.52f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
            tagAt(a.tag("httakhalluf1", 0, 2), Offset(w * 0.72f, h * 0.52f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            moodFigure153(Offset(w * 0.5f, h * 0.84f), h * 0.18f, 0, f)
            tagAt(a.tag("httakhalluf2", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("httakhalluf2", 0, 1), Offset(w * 0.25f, h * 0.44f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
            qIcon("book", Offset(w * 0.78f, h * 0.56f), w * 0.08f, Qn.Gold, f * seg(p, 0.55f, 0.65f), a.t)
            qIcon("check", Offset(w * 0.78f, h * 0.7f), w * 0.05f, Qn.Jade, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("httakhalluf2", 0, 2), Offset(w * 0.78f, h * 0.38f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            val drop = seg(p, 0.35f, 0.7f)
            for (k in 0 until 3) {
                val y = if (k == 0) mix(h * 0.5f, h * 0.7f, drop) else h * (0.6f - 0.05f * k + 0.05f * drop)
                figure(Offset(w * (0.3f + 0.2f * k), y + h * 0.2f), h * 0.13f, Qn.Person, f)
            }
            qIcon("crown", Offset(w * 0.3f, mix(h * 0.42f, h * 0.62f, drop)), w * 0.05f, Qn.Gold, f * (1f - drop), a.t)
            tagAt(a.tag("httakhalluf3", 0, 0), Offset(w * 0.3f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("httakhalluf3", 0, 1), Offset(w * 0.7f, h * 0.24f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ht-athar ═════════════
internal fun DrawScope.htatharScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun stele(c: Offset, s: Float, alpha: Float) {
        drawRect(Color(0xFF4A4650), Offset(c.x - s * 0.35f, c.y - s * 0.5f), Size(s * 0.7f, s), alpha = alpha)
        drawOval(Color(0xFF4A4650), Offset(c.x - s * 0.35f, c.y - s * 0.65f), Size(s * 0.7f, s * 0.3f), alpha = alpha)
        for (k in 0 until 6) drawLine(Qn.Parch, Offset(c.x - s * 0.25f, c.y - s * 0.4f + k * s * 0.14f), Offset(c.x + s * 0.25f, c.y - s * 0.4f + k * s * 0.14f), s * 0.02f, alpha = alpha * 0.6f)
    }
    film98(a, "htathar", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.75f, h * 0.84f), h * 0.17f, Dim145, f, lean = 0.3f)
            for (k in 0 until 3) drawCircle(Qn.Soil, w * 0.03f, Offset(w * (0.3f + 0.1f * k), h * 0.86f), alpha = f * seg(p, 0.2f + 0.1f * k, 0.3f + 0.1f * k))
            tagAt(a.tag("htathar0", 0, 0), Offset(w * 0.4f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htathar0", 0, 1), Offset(w * 0.6f, h * 0.2f), f * seg(p, 0.35f, 0.5f))
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF7A7480), Offset(w * 0.25f, h * 0.5f), Size(w * 0.12f, h * 0.3f), alpha = f * 0.7f)
            qIcon("cross", Offset(w * 0.31f, h * 0.62f), w * 0.1f, Qn.Rose, f * seg(p, 0.3f, 0.4f), a.t)
            tagAt(a.tag("htathar1", 0, 0), Offset(w * 0.31f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            revelation153(Offset(w * 0.72f, h * 0.66f), f * seg(p, 0.45f, 0.6f), a.t)
            qIcon("scroll", Offset(w * 0.72f, h * 0.68f), w * 0.1f, Qn.Parch, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("htathar1", 0, 1), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFFC9A46A), Offset(w * 0.2f, h * 0.4f), Size(w * 0.6f, h * 0.44f), alpha = f * 0.8f)
            for (k in 0 until 3) qIcon("crown", Offset(w * (0.3f + 0.2f * k), h * 0.58f), w * 0.06f, Qn.Gold, f * seg(p, 0.3f + 0.08f * k, 0.38f + 0.08f * k), a.t)
            tagAt(a.tag("htathar2", 0, 0), Offset(w * 0.5f, h * 0.26f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htathar2", 0, 1), Offset(w * 0.5f, h * 0.76f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            stele(Offset(w * 0.4f, h * 0.6f), w * 0.22f, f * seg(p, 0.05f, 0.2f))
            stele(Offset(w * 0.7f, h * 0.64f), w * 0.16f, f * seg(p, 0.45f, 0.55f))
            tagAt(a.tag("htathar3", 0, 0), Offset(w * 0.4f, h * 0.26f), f * seg(p, 0.05f, 0.2f))
            softGlow(Offset(w * 0.4f, h * 0.56f), w * 0.15f, Qn.GoldLight, f * seg(p, 0.25f, 0.4f) * 0.4f)
            tagAt(a.tag("htathar3", 0, 1), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.25f, 0.4f), ink = ArtInk.Gold)
        },
    )
}
