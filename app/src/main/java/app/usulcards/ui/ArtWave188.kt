package app.usulcards.ui

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 188 (2026-12-14): «بدع منتشرة في زماننا», part 2 (Ibn Baz, «التحذير من البدع»): the Mawlid, the claim that the
 * Prophet ﷺ attends it, the night of al-Isra, mid-Sha'ban, the Raghaib prayer, the forged will that asks to be
 * forwarded. Rows read right to left. Codex: the Prophet ﷺ only as a named light; al-Nawawi as a plain roundel; tags
 * holding the Name of Allah sit at the top. The Sunnah gets the jade check, the innovation the rose cross.
 */

/** A festival garland: a sagging string with small coloured lamps. */
private fun DrawScope.garland188(y: Float, alpha: Float, t: Float) {
    if (alpha <= 0.01f) return
    val w = size.width
    for (k in 0 until 9) {
        val x = w * (0.08f + 0.105f * k)
        val sag = y + w * 0.04f * kotlin.math.sin(k / 8f * 3.1416f)
        if (k < 8) drawLine(Color(0xFF5A5060), Offset(x, sag), Offset(x + w * 0.105f, y + w * 0.04f * kotlin.math.sin((k + 1) / 8f * 3.1416f)), w * 0.004f, alpha = alpha)
        val col = listOf(Qn.Gold, Qn.Rose, Qn.Jade, Qn.Lapis)[k % 4]
        drawCircle(col, w * 0.014f, Offset(x, sag + w * 0.02f), alpha = alpha * (0.6f + 0.4f * kotlin.math.sin(t * 4f + k)))
    }
}

/** A phone showing a message bubble. */
private fun DrawScope.phone188(c: Offset, s: Float, alpha: Float, glow: Float = 0f) {
    if (alpha <= 0.01f) return
    drawRoundRect(Color(0xFF22222C), Offset(c.x - s * 0.3f, c.y - s * 0.55f), Size(s * 0.6f, s * 1.1f), CornerRadius(s * 0.08f), alpha = alpha)
    drawRoundRect(Color(0xFF3A4A66), Offset(c.x - s * 0.26f, c.y - s * 0.48f), Size(s * 0.52f, s * 0.9f), CornerRadius(s * 0.04f), alpha = alpha)
    drawRoundRect(Qn.Parch, Offset(c.x - s * 0.2f, c.y - s * 0.36f), Size(s * 0.4f, s * 0.22f), CornerRadius(s * 0.05f), alpha = alpha)
    for (k in 0 until 3) drawLine(Qn.Ink, Offset(c.x - s * 0.15f, c.y - s * (0.3f - 0.06f * k)), Offset(c.x + s * (0.12f - 0.05f * k), c.y - s * (0.3f - 0.06f * k)), s * 0.015f, alpha = alpha)
    if (glow > 0f) softGlow(c, s * 0.7f, Qn.Rose, 0.4f * glow * alpha)
}

/** A row of prayer mats, the count drawn small. */
private fun DrawScope.mats188(cx: Float, y: Float, n: Int, s: Float, color: Color, alpha: Float) {
    if (alpha <= 0.01f) return
    for (k in 0 until n) {
        val x = cx + (k - (n - 1) / 2f) * s * 1.2f
        drawRoundRect(color, Offset(x - s * 0.45f, y - s * 0.8f), Size(s * 0.9f, s * 1.6f), CornerRadius(s * 0.1f), alpha = alpha)
        drawRoundRect(Qn.GoldLight, Offset(x - s * 0.3f, y - s * 0.7f), Size(s * 0.6f, s * 0.4f), CornerRadius(s * 0.25f), style = Stroke(s * 0.06f), alpha = alpha)
    }
}

/** A calendar leaf; [crossed] marks a date the Sunnah never fixed. */
private fun DrawScope.leaf188(c: Offset, s: Float, alpha: Float) {
    if (alpha <= 0.01f) return
    drawRect(Qn.Parch, Offset(c.x - s * 0.4f, c.y - s * 0.5f), Size(s * 0.8f, s), alpha = alpha)
    drawRect(Qn.Rose, Offset(c.x - s * 0.4f, c.y - s * 0.5f), Size(s * 0.8f, s * 0.22f), alpha = alpha)
    for (r in 0 until 3) for (q in 0 until 4) drawCircle(Qn.ParchLow, s * 0.04f, Offset(c.x - s * 0.27f + q * s * 0.18f, c.y - s * 0.1f + r * s * 0.18f), alpha = alpha)
}

// ═════════════ bd-mawlid ═════════════
internal fun DrawScope.bdmawlidScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "bdmawlid", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            garland188(h * 0.2f, f * seg(p, 0.05f, 0.2f), a.t)
            qIcon("cross", Offset(w * 0.7f, h * 0.5f), w * 0.08f, Qn.Rose, f * seg(p, 0.15f, 0.25f), a.t)
            qIcon("people", Offset(w * 0.3f, h * 0.66f), w * 0.2f, Qn.Person, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("bdmawlid0", 0, 0), Offset(w * 0.7f, h * 0.68f), f * seg(p, 0.15f, 0.3f))
            tagAt(a.tag("bdmawlid0", 0, 1), Offset(w * 0.3f, h * 0.42f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.7f, h * 0.62f), w * 0.16f, Qn.Gold, f * seg(p, 0.05f, 0.2f), a.t)
            qIcon("heart", Offset(w * 0.3f, h * 0.62f), w * 0.14f, Qn.Rose, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("bdmawlid1", 0, 0), Offset(w * 0.7f, h * 0.38f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("bdmawlid1", 0, 1), Offset(w * 0.3f, h * 0.38f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 6) figure(Offset(w * (0.88f - 0.065f * k), h * 0.86f), h * 0.12f, Dim145, f * seg(p, 0.03f * k, 0.1f + 0.03f * k))
            val tip = seg(p, 0.45f, 0.75f)
            qIcon("scale", Offset(w * 0.32f, h * 0.66f), w * 0.26f, Qn.Gold, f * seg(p, 0.35f, 0.5f), a.t)
            qIcon("book", Offset(w * 0.24f, h * (0.62f + 0.03f * tip)), w * 0.07f, Qn.GoldLight, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("bdmawlid2", 0, 0), Offset(w * 0.72f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdmawlid2", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            garland188(h * 0.16f, 0.6f * f, a.t)
            figure(Offset(w * 0.72f, h * 0.86f), h * 0.2f, Dim145, f)
            qIcon("cross", Offset(w * 0.72f, h * 0.5f), w * 0.06f, Qn.Rose, f * seg(p, 0.2f, 0.3f), a.t)
            mats188(w * 0.3f, h * 0.88f, 1, w * 0.08f, Qn.TealLight, f * seg(p, 0.45f, 0.55f))
            figure(Offset(w * 0.3f, h * 0.8f), h * 0.18f, Qn.Person, f * seg(p, 0.45f, 0.55f))
            qIcon("check", Offset(w * 0.3f, h * 0.5f), w * 0.06f, Qn.Jade, f * seg(p, 0.65f, 0.75f), a.t)
            tagAt(a.tag("bdmawlid3", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdmawlid3", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ bd-hudur ═════════════
internal fun DrawScope.bdhudurScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "bdhudur", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            garland188(h * 0.16f, f, a.t)
            for (k in 0 until 5) figure(Offset(w * (0.82f - 0.1f * k), h * 0.86f), h * 0.15f, Qn.Person, f * seg(p, 0.03f * k, 0.12f + 0.03f * k))
            drawCircle(Dim145, w * 0.06f, Offset(w * 0.26f, h * 0.72f), style = Stroke(w * 0.006f), alpha = 0.6f * f * seg(p, 0.35f, 0.5f))
            qIcon("cross", Offset(w * 0.26f, h * 0.72f), w * 0.06f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("bdhudur0", 0, 0), Offset(w * 0.66f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdhudur0", 0, 1), Offset(w * 0.26f, h * 0.48f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.5f, h * 0.3f), w * 0.014f, f * seg(p, 0.05f, 0.25f), a.t, nameAt = Offset(w * 0.5f, h * 0.16f))
            tagAt(a.tag("bdhudur1", 0, 0), Offset(w * 0.7f, h * 0.62f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdhudur1", 0, 1), Offset(w * 0.3f, h * 0.48f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val rise = seg(p, 0.05f, 0.5f)
            softGlow(Offset(w * 0.5f, h * (0.9f - 0.3f * rise)), w * 0.4f, Qn.GoldLight, 0.5f * f * rise)
            drawRect(Color(0xFF2A2236), Offset(0f, h * 0.84f), Size(w, h * 0.16f), alpha = f)
            sirajMunir(Offset(w * 0.5f, h * (0.8f - 0.25f * rise)), w * 0.012f, f * rise, a.t, nameAt = Offset(w * 0.5f, h * (0.66f - 0.25f * rise)))
            tagAt(a.tag("bdhudur2", 0, 0), Offset(w * 0.7f, h * 0.24f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
            tagAt(a.tag("bdhudur2", 0, 1), Offset(w * 0.3f, h * 0.24f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("moon", Offset(w * 0.72f, h * 0.3f), w * 0.1f, Qn.GoldLight, f, a.t)
            qIcon("bed", Offset(w * 0.72f, h * 0.72f), w * 0.24f, Qn.ParchLow, f * seg(p, 0.05f, 0.2f), a.t)
            qIcon("scroll", Offset(w * 0.3f, h * 0.66f), w * 0.14f, Qn.Parch, f * seg(p, 0.45f, 0.6f), a.t)
            qIcon("cross", Offset(w * 0.3f, h * 0.66f), w * 0.08f, Qn.Rose, f * seg(p, 0.65f, 0.75f), a.t)
            tagAt(a.tag("bdhudur3", 0, 0), Offset(w * 0.72f, h * 0.48f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdhudur3", 0, 1), Offset(w * 0.3f, h * 0.42f), f * seg(p, 0.5f, 0.65f))
        },
    )
}

// ═════════════ bd-isra ═════════════
internal fun DrawScope.bdisraScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "bdisra", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(0.6f * f)
            for (k in 0 until 7) qIcon("star", Offset(w * (0.12f + 0.13f * k), h * (0.32f + 0.06f * (k % 3))), w * 0.03f, Qn.GoldLight, f * seg(p, 0.05f + 0.03f * k, 0.15f + 0.03f * k), a.t)
            mats188(w * 0.5f, h * 0.84f, 5, w * 0.07f, Qn.TealLight, f * seg(p, 0.5f, 0.65f))
            tagAt(a.tag("bdisra0", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("bdisra0", 0, 1), Offset(w * 0.5f, h * 0.62f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            leaf188(Offset(w * 0.5f, h * 0.62f), w * 0.26f, f)
            drawCircle(Qn.Rose, w * 0.05f, Offset(w * 0.5f, h * 0.66f), style = Stroke(w * 0.008f), alpha = f * seg(p, 0.1f, 0.25f))
            qIcon("cross", Offset(w * 0.5f, h * 0.66f), w * 0.07f, Qn.Rose, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("bdisra1", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdisra1", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            val fade = 1f - 0.85f * seg(p, 0.2f, 0.8f)
            leaf188(Offset(w * 0.5f, h * 0.64f), w * 0.26f, f * fade)
            for (k in 0 until 6) drawCircle(Qn.ParchLow, w * 0.008f, Offset(w * (0.42f + 0.03f * k), h * (0.6f - 0.25f * seg(p, 0.2f + 0.05f * k, 0.8f))), alpha = f * seg(p, 0.2f, 0.4f) * (1f - seg(p, 0.7f, 1f)))
            tagAt(a.tag("bdisra2", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.1f, 0.25f))
        },
        { p, f ->
            veil131(f)
            garland188(h * 0.2f, 0.6f * f, a.t)
            qIcon("people", Offset(w * 0.72f, h * 0.7f), w * 0.18f, Dim145, f, a.t)
            qIcon("cross", Offset(w * 0.72f, h * 0.46f), w * 0.06f, Qn.Rose, f * seg(p, 0.2f, 0.3f), a.t)
            mats188(w * 0.3f, h * 0.84f, 5, w * 0.05f, Qn.TealLight, f * seg(p, 0.45f, 0.6f))
            qIcon("check", Offset(w * 0.3f, h * 0.62f), w * 0.06f, Qn.Jade, f * seg(p, 0.65f, 0.75f), a.t)
            tagAt(a.tag("bdisra3", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdisra3", 0, 1), Offset(w * 0.3f, h * 0.42f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ bd-shaban ═════════════
internal fun DrawScope.bdshabanScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "bdshaban", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            drawCircle(Qn.GoldLight, w * 0.09f, Offset(w * 0.7f, h * 0.36f), alpha = f * seg(p, 0.05f, 0.2f))
            qIcon("sun", Offset(w * 0.3f, h * 0.62f), w * 0.12f, Qn.Gold, f * seg(p, 0.45f, 0.6f), a.t)
            qIcon("cross", Offset(w * 0.5f, h * 0.82f), w * 0.07f, Qn.Rose, f * seg(p, 0.75f, 0.85f), a.t)
            tagAt(a.tag("bdshaban0", 0, 0), Offset(w * 0.7f, h * 0.6f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdshaban0", 0, 1), Offset(w * 0.3f, h * 0.42f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.7f, h * 0.62f), w * 0.15f, Dim145, f * seg(p, 0.05f, 0.2f), a.t)
            qIcon("scroll", Offset(w * 0.3f, h * 0.62f), w * 0.15f, Dim145, f * seg(p, 0.4f, 0.55f), a.t)
            qIcon("cross", Offset(w * 0.3f, h * 0.62f), w * 0.09f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("bdshaban1", 0, 0), Offset(w * 0.7f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdshaban1", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            veil131(f)
            qIcon("sun", Offset(w * 0.5f, h * 0.36f), w * 0.16f, Qn.Gold, f * seg(p, 0.3f, 0.5f), a.t)
            mats188(w * 0.5f, h * 0.84f, 1, w * 0.08f, Qn.TealLight, f)
            qIcon("lock", Offset(w * 0.5f, h * 0.62f), w * 0.07f, Dim145, f * seg(p, 0.1f, 0.25f), a.t)
            tagAt(a.tag("bdshaban2", 0, 0), Offset(w * 0.74f, h * 0.62f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdshaban2", 0, 1), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            mats188(w * 0.72f, h * 0.84f, 3, w * 0.05f, Dim145, f)
            qIcon("cross", Offset(w * 0.72f, h * 0.58f), w * 0.06f, Qn.Rose, f * seg(p, 0.2f, 0.3f), a.t)
            for (k in 0 until 4) qIcon("moon", Offset(w * (0.2f + 0.065f * k), h * 0.6f), w * 0.04f, Qn.GoldLight, f * seg(p, 0.45f + 0.05f * k, 0.55f + 0.05f * k), a.t)
            mats188(w * 0.3f, h * 0.84f, 1, w * 0.06f, Qn.TealLight, f * seg(p, 0.45f, 0.55f))
            tagAt(a.tag("bdshaban3", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdshaban3", 0, 1), Offset(w * 0.3f, h * 0.38f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ bd-raghaib ═════════════
internal fun DrawScope.bdraghaibScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "bdraghaib", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 12) {
                val x = w * (0.86f - 0.05f * (k % 6))
                val y = h * (0.66f + 0.1f * (k / 6))
                drawRoundRect(Dim145, Offset(x - w * 0.018f, y - w * 0.03f), Size(w * 0.036f, w * 0.06f), CornerRadius(w * 0.006f), alpha = f * seg(p, 0.02f * k, 0.08f + 0.02f * k))
            }
            leaf188(Offset(w * 0.3f, h * 0.66f), w * 0.2f, f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("bdraghaib0", 0, 0), Offset(w * 0.72f, h * 0.44f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdraghaib0", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.7f, h * 0.52f), w * 0.1f, a, "bdraghaib1", 0, f * seg(p, 0.05f, 0.25f))
            qIcon("cross", Offset(w * 0.3f, h * 0.62f), w * 0.1f, Qn.Rose, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("bdraghaib1", 0, 1), Offset(w * 0.3f, h * 0.38f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(0.6f * f)
            qIcon("crescent", Offset(w * 0.7f, h * 0.4f), w * 0.14f, Qn.GoldLight, f * seg(p, 0.05f, 0.2f), a.t)
            softGlow(Offset(w * 0.7f, h * 0.4f), w * 0.16f, Qn.GoldLight, 0.5f * f * seg(p, 0.05f, 0.3f))
            mats188(w * 0.3f, h * 0.84f, 3, w * 0.05f, Qn.TealLight, f * seg(p, 0.45f, 0.6f))
            qIcon("check", Offset(w * 0.3f, h * 0.6f), w * 0.06f, Qn.Jade, f * seg(p, 0.65f, 0.75f), a.t)
            tagAt(a.tag("bdraghaib2", 0, 0), Offset(w * 0.7f, h * 0.66f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("bdraghaib2", 0, 1), Offset(w * 0.3f, h * 0.38f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            phone188(Offset(w * 0.72f, h * 0.64f), w * 0.2f, f, glow = seg(p, 0.05f, 0.2f))
            qIcon("cross", Offset(w * 0.72f, h * 0.64f), w * 0.08f, Qn.Rose, f * seg(p, 0.3f, 0.4f), a.t)
            qIcon("crescent", Offset(w * 0.3f, h * 0.6f), w * 0.12f, Qn.GoldLight, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("bdraghaib3", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdraghaib3", 0, 1), Offset(w * 0.3f, h * 0.38f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ bd-wasiyya ═════════════
internal fun DrawScope.bdwasiyyaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "bdwasiyya", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.72f, h * 0.62f), w * 0.16f, Qn.Parch, f * seg(p, 0.05f, 0.2f), a.t)
            for (k in 0 until 3) phone188(Offset(w * (0.42f - 0.12f * k), h * (0.66f - 0.04f * k)), w * 0.1f, f * seg(p, 0.35f + 0.08f * k, 0.45f + 0.08f * k))
            tagAt(a.tag("bdwasiyya0", 0, 0), Offset(w * 0.72f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdwasiyya0", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            phone188(Offset(w * 0.5f, h * 0.66f), w * 0.22f, f, glow = seg(p, 0.4f, 0.6f))
            tagAt(a.tag("bdwasiyya1", 0, 0), Offset(w * 0.74f, h * 0.38f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("bdwasiyya1", 0, 1), Offset(w * 0.28f, h * 0.38f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.5f, h * 0.64f), w * 0.2f, Qn.Parch, f, a.t)
            qIcon("cross", Offset(w * 0.5f, h * 0.64f), w * 0.12f, Qn.Rose, f * seg(p, 0.1f, 0.25f), a.t)
            tagAt(a.tag("bdwasiyya2", 0, 1), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
            tagAt(a.tag("bdwasiyya2", 0, 0), Offset(w * 0.5f, h * 0.4f), f * seg(p, 0.1f, 0.25f))
        },
        { p, f ->
            veil131(f)
            phone188(Offset(w * 0.72f, h * 0.64f), w * 0.2f, f)
            qIcon("cross", Offset(w * 0.72f, h * 0.64f), w * 0.08f, Qn.Rose, f * seg(p, 0.1f, 0.2f), a.t)
            figure(Offset(w * 0.32f, h * 0.86f), h * 0.2f, Qn.Person, f * seg(p, 0.4f, 0.55f))
            qIcon("speech", Offset(w * 0.4f, h * 0.56f), w * 0.07f, Qn.Gold, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("bdwasiyya3", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("bdwasiyya3", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
    )
}
