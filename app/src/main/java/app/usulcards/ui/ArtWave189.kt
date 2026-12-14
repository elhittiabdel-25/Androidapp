package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 189 (2026-12-14): «أعلام الصحابة», part 1: the four caliphs. Rows read right to left. Codex: the Prophet ﷺ only
 * as a named light; companions as roundels (Abu Bakr k = 0, Umar k = 1, Uthman k = 2, Ali and Aisha k = 3); angels
 * only as angel98; prophets (Harun, Musa) only as tags; tags holding the Name of Allah sit at the top.
 */

/** A cave mouth in a rock face, dark inside. */
private fun DrawScope.cave189(c: Offset, s: Float, alpha: Float) {
    if (alpha <= 0.01f) return
    val rock = Path().apply {
        moveTo(c.x - s * 1.3f, c.y + s * 0.6f); lineTo(c.x - s * 1.0f, c.y - s * 0.5f); lineTo(c.x - s * 0.3f, c.y - s * 0.95f)
        lineTo(c.x + s * 0.5f, c.y - s * 0.8f); lineTo(c.x + s * 1.2f, c.y - s * 0.2f); lineTo(c.x + s * 1.35f, c.y + s * 0.6f); close()
    }
    drawPath(rock, Color(0xFF5A4A3E), alpha = alpha)
    drawPath(archPath26(c.x, c.y - s * 0.45f, c.y + s * 0.6f, s * 0.55f), Color(0xFF0E0A12), alpha = alpha)
}

/** A plain door; [open] lets light out. */
private fun DrawScope.door189(c: Offset, s: Float, open: Float, alpha: Float) {
    if (alpha <= 0.01f) return
    drawRect(Color(0xFF3A2A1E), Offset(c.x - s * 0.3f, c.y - s * 0.6f), Size(s * 0.6f, s * 1.2f), alpha = alpha)
    if (open > 0f) {
        drawRect(Qn.GoldLight, Offset(c.x - s * 0.26f, c.y - s * 0.56f), Size(s * 0.52f * open, s * 1.12f), alpha = alpha * 0.9f)
        softGlow(c, s * 0.8f, Qn.GoldLight, 0.4f * open * alpha)
    } else {
        drawRect(Color(0xFF6A4A30), Offset(c.x - s * 0.26f, c.y - s * 0.56f), Size(s * 0.52f, s * 1.12f), alpha = alpha)
        drawLine(Color(0xFF3A2A1E), Offset(c.x - s * 0.26f, c.y), Offset(c.x + s * 0.26f, c.y), s * 0.06f, alpha = alpha)
    }
}

/** A banner on a pole. */
private fun DrawScope.banner189(foot: Offset, s: Float, alpha: Float, t: Float) {
    if (alpha <= 0.01f) return
    drawLine(Color(0xFF6A4A30), foot, foot + Offset(0f, -s * 1.6f), s * 0.05f, alpha = alpha)
    val wave = kotlin.math.sin(t * 3f) * s * 0.05f
    val flag = Path().apply {
        moveTo(foot.x, foot.y - s * 1.6f); lineTo(foot.x - s * 0.8f, foot.y - s * 1.5f + wave); lineTo(foot.x - s * 0.8f, foot.y - s * 1.1f + wave); lineTo(foot.x, foot.y - s * 1.15f); close()
    }
    drawPath(flag, Color(0xFF1E1E26), alpha = alpha)
    drawPath(flag, Qn.GoldLight, style = Stroke(s * 0.02f), alpha = alpha)
}

/** A long robe shown flat: [len] sets how far it reaches. */
private fun DrawScope.robe189(top: Offset, s: Float, len: Float, color: Color, alpha: Float) {
    if (alpha <= 0.01f) return
    val p = Path().apply {
        moveTo(top.x - s * 0.18f, top.y); lineTo(top.x + s * 0.18f, top.y)
        lineTo(top.x + s * 0.3f, top.y + s * len); lineTo(top.x - s * 0.3f, top.y + s * len); close()
    }
    drawPath(p, color, alpha = alpha)
    drawLine(color, top + Offset(-s * 0.18f, s * 0.04f), top + Offset(-s * 0.42f, s * 0.4f), s * 0.1f, alpha = alpha)
    drawLine(color, top + Offset(s * 0.18f, s * 0.04f), top + Offset(s * 0.42f, s * 0.4f), s * 0.1f, alpha = alpha)
}

private fun DrawScope.well189(foot: Offset, s: Float, alpha: Float) {
    if (alpha <= 0.01f) return
    drawRect(Color(0xFF8A7A66), Offset(foot.x - s * 0.5f, foot.y - s * 0.4f), Size(s, s * 0.4f), alpha = alpha)
    drawOval(Color(0xFF4A8AB8), Offset(foot.x - s * 0.45f, foot.y - s * 0.48f), Size(s * 0.9f, s * 0.16f), alpha = alpha)
    for (x in listOf(-0.42f, 0.42f)) drawLine(Color(0xFF6A4A30), Offset(foot.x + x * s, foot.y - s * 0.4f), Offset(foot.x + x * s, foot.y - s * 1.0f), s * 0.05f, alpha = alpha)
    drawLine(Color(0xFF6A4A30), Offset(foot.x - s * 0.5f, foot.y - s * 1.0f), Offset(foot.x + s * 0.5f, foot.y - s * 1.0f), s * 0.06f, alpha = alpha)
}

// ═════════════ sh-abubakr-ghar ═════════════
internal fun DrawScope.shabubakrgharScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shabubakrghar", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.68f, h * 0.52f), w * 0.12f, a, "shabubakrghar0", 0, 0, f * seg(p, 0.05f, 0.25f))
            for (k in 0 until 4) drawCircle(Qn.ParchLow, w * 0.008f, Offset(w * (0.44f - 0.07f * k), h * (0.74f - 0.02f * k)), alpha = f * seg(p, 0.4f + 0.06f * k, 0.5f + 0.06f * k))
            qIcon("mountain", Offset(w * 0.2f, h * 0.7f), w * 0.16f, Qn.Soil, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("shabubakrghar0", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            cave189(Offset(w * 0.5f, h * 0.68f), w * 0.26f, f)
            sirajMunir(Offset(w * 0.56f, h * 0.7f), w * 0.01f, f * seg(p, 0.1f, 0.3f), a.t, named = false)
            close97(Offset(w * 0.44f, h * 0.72f), w * 0.05f, a, "shabubakrghar0", 0, 0, f * seg(p, 0.1f, 0.3f))
            tagAt(a.tag("shabubakrghar1", 0, 0), Offset(w * 0.78f, h * 0.44f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shabubakrghar1", 0, 1), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.7f, h * 0.55f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.7f, h * 0.42f))
            close97(Offset(w * 0.32f, h * 0.55f), w * 0.1f, a, "shabubakrghar0", 0, 0, f)
            qIcon("heart", Offset(w * 0.51f, h * 0.7f), w * 0.08f, Qn.Rose, f * seg(p, 0.3f, 0.45f), a.t)
            tagAt(a.tag("shabubakrghar2", 0, 0), Offset(w * 0.68f, h * 0.28f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shabubakrghar2", 0, 1), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 5) {
                val x = w * (0.84f - 0.17f * k)
                door189(Offset(x, h * 0.7f), w * 0.14f, if (k == 2) seg(p, 0.3f, 0.6f) else 0f, f * seg(p, 0.03f * k, 0.12f + 0.03f * k))
            }
            tagAt(a.tag("shabubakrghar3", 0, 0), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ sh-abubakr-sabiq ═════════════
internal fun DrawScope.shabubakrsabiqScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shabubakrsabiq", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val icons = listOf("dates", "grave", "cup", "bed")
            for (k in 0 until 4) {
                val x = w * (0.82f - 0.21f * k)
                val fk = f * seg(p, 0.05f + 0.2f * k, 0.15f + 0.2f * k)
                if (icons[k] == "grave") grave153(Offset(x, h * 0.68f), w * 0.08f, fk) else qIcon(icons[k], Offset(x, h * 0.64f), w * 0.1f, Qn.ParchLow, fk, a.t)
                tagAt(a.tag("shabubakrsabiq0", 0, k), Offset(x, h * 0.44f), fk)
            }
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.7f, h * 0.5f), w * 0.1f, a, "shabubakrsabiq0", 0, 0, 0f)
            for (k in 0 until 4) qIcon("check", Offset(w * (0.82f - 0.08f * k), h * 0.72f), w * 0.05f, Qn.Jade, f * seg(p, 0.05f + 0.08f * k, 0.12f + 0.08f * k), a.t)
            garden153(f * seg(p, 0.55f, 0.8f) * 0.7f, a.t)
            tagAt(a.tag("shabubakrsabiq1", 0, 0), Offset(w * 0.7f, h * 0.5f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("shabubakrsabiq1", 0, 1), Offset(w * 0.3f, h * 0.3f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("sack", Offset(w * 0.72f, h * 0.74f), w * 0.12f, Qn.Gold, f * seg(p, 0.05f, 0.2f), a.t)
            tagAt(a.tag("shabubakrsabiq2", 0, 0), Offset(w * 0.72f, h * 0.5f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            close97(Offset(w * 0.32f, h * 0.6f), w * 0.1f, a, "shabubakrsabiq2", 1, 1, f * seg(p, 0.4f, 0.6f))
            tagAt(a.tag("shabubakrsabiq2", 0, 2), Offset(w * 0.32f, h * 0.36f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.5f, h * 0.3f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.5f, h * 0.17f))
            close97(Offset(w * 0.7f, h * 0.64f), w * 0.1f, a, "shabubakrsabiq3", 0, 3, f * seg(p, 0.1f, 0.3f))
            tagAt(a.tag("shabubakrsabiq3", 0, 1), Offset(w * 0.3f, h * 0.64f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ sh-umar-fajj ═════════════
internal fun DrawScope.shumarfajjScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shumarfajj", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.5f, h * 0.58f), w * 0.13f, a, "shumarfajj0", 0, 1, f * seg(p, 0.05f, 0.25f))
            tagAt(a.tag("shumarfajj0", 0, 1), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawLine(Qn.ParchLow, Offset(w * 0.95f, h * 0.9f), Offset(w * 0.55f, h * 0.55f), w * 0.05f, alpha = 0.5f * f)
            drawLine(Dim145, Offset(w * 0.55f, h * 0.55f), Offset(w * 0.15f, h * 0.9f), w * 0.04f, alpha = 0.5f * f * seg(p, 0.3f, 0.5f))
            val go = seg(p, 0.1f, 0.5f)
            close97(Offset(w * (0.9f - 0.3f * go), h * (0.86f - 0.26f * go)), w * 0.06f, a, "shumarfajj0", 0, 1, f)
            qSmoke(Offset(w * 0.5f, h * 0.58f), Offset(w * 0.18f, h * 0.88f), seg(p, 0.45f, 0.9f), a.t, f * seg(p, 0.45f, 0.55f), w * 0.05f)
            tagAt(a.tag("shumarfajj1", 0, 0), Offset(w * 0.74f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shumarfajj1", 0, 1), Offset(w * 0.26f, h * 0.5f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.32f, h * 0.6f), w * 0.11f, a, "shumarfajj0", 0, 1, f)
            for (k in 0 until 5) {
                val ph = (a.t * 0.3f + k / 5f) % 1f
                drawCircle(Qn.GoldLight, w * 0.008f, Offset(w * (0.32f + 0.04f * (k - 2)), h * (0.2f + 0.3f * ph)), alpha = f * seg(p, 0.3f, 0.5f) * (1f - ph))
            }
            tagAt(a.tag("shumarfajj2", 0, 0), Offset(w * 0.72f, h * 0.44f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shumarfajj2", 0, 1), Offset(w * 0.32f, h * 0.84f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            garden153(0.5f * f, a.t)
            house86(Offset(w * 0.62f, h * 0.62f), w * 0.3f, Qn.GoldLight, f * seg(p, 0.05f, 0.2f))
            close97(Offset(w * 0.28f, h * 0.6f), w * 0.08f, a, "shumarfajj0", 0, 1, f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("shumarfajj3", 0, 0), Offset(w * 0.62f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("shumarfajj3", 0, 1), Offset(w * 0.28f, h * 0.4f), f * seg(p, 0.55f, 0.7f))
        },
    )
}

// ═════════════ sh-umar-ilm ═════════════
internal fun DrawScope.shumarilmScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shumarilm", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("moon", Offset(w * 0.86f, h * 0.18f), w * 0.07f, Qn.GoldLight, f, a.t)
            qIcon("cup", Offset(w * 0.7f, h * 0.64f), w * 0.14f, Qn.Parch, f * seg(p, 0.05f, 0.2f), a.t)
            qIcon("book", Offset(w * 0.3f, h * 0.64f), w * 0.15f, Qn.Gold, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("shumarilm0", 0, 0), Offset(w * 0.7f, h * 0.42f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shumarilm0", 0, 1), Offset(w * 0.3f, h * 0.42f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) robe189(Offset(w * (0.82f - 0.13f * k), h * 0.5f), w * 0.12f, 1.2f + 0.3f * k, Dim145, f * seg(p, 0.05f + 0.06f * k, 0.15f + 0.06f * k))
            robe189(Offset(w * 0.3f, h * 0.44f), w * 0.13f, 3.4f * (0.5f + 0.5f * seg(p, 0.4f, 0.7f)), Qn.Parch, f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("shumarilm1", 0, 0), Offset(w * 0.7f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shumarilm1", 0, 1), Offset(w * 0.3f, h * 0.3f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("kaaba", Offset(w * 0.72f, h * 0.66f), w * 0.14f, Qn.Night, f * seg(p, 0.2f, 0.35f), a.t)
            house86(Offset(w * 0.3f, h * 0.68f), w * 0.2f, Qn.ParchLow, f * seg(p, 0.55f, 0.7f))
            tagAt(a.tag("shumarilm2", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("shumarilm2", 0, 1), Offset(w * 0.72f, h * 0.44f), f * seg(p, 0.2f, 0.35f))
            tagAt(a.tag("shumarilm2", 0, 2), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.5f, h * 0.36f), w * 0.09f, a, "shumarilm2", 0, 1, 0f)
            qIcon("cup", Offset(w * 0.8f, h * 0.7f), w * 0.1f, Qn.Parch, f * seg(p, 0.05f, 0.15f), a.t)
            robe189(Offset(w * 0.5f, h * 0.6f), w * 0.07f, 3f, Qn.Parch, f * seg(p, 0.3f, 0.4f))
            for (k in 0 until 3) qIcon("check", Offset(w * (0.26f - 0.06f * k), h * 0.72f), w * 0.04f, Qn.Jade, f * seg(p, 0.6f + 0.06f * k, 0.66f + 0.06f * k), a.t)
            tagAt(a.tag("shumarilm3", 0, 0), Offset(w * 0.8f, h * 0.46f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shumarilm3", 0, 1), Offset(w * 0.5f, h * 0.46f), f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("shumarilm3", 0, 2), Offset(w * 0.2f, h * 0.5f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ sh-uthman ═════════════
internal fun DrawScope.shuthmanScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shuthman", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.72f, h * 0.55f), w * 0.11f, a, "shuthman0", 0, 2, f * seg(p, 0.05f, 0.25f))
            garden153(0.5f * f * seg(p, 0.35f, 0.55f), a.t)
            tagAt(a.tag("shuthman0", 0, 1), Offset(w * 0.4f, h * 0.3f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Jade)
            tagAt(a.tag("shuthman0", 0, 2), Offset(w * 0.22f, h * 0.55f), f * seg(p, 0.65f, 0.8f))
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.7f, h * 0.62f), w * 0.1f, a, "shuthman0", 0, 2, f)
            angel98(Offset(w * 0.3f, h * 0.42f), w * 0.09f, f * seg(p, 0.45f, 0.65f))
            tagAt(a.tag("shuthman1", 0, 0), Offset(w * 0.7f, h * 0.38f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shuthman1", 0, 1), Offset(w * 0.3f, h * 0.72f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) qIcon("sack", Offset(w * (0.82f - 0.09f * k), h * 0.74f), w * 0.09f, Qn.Gold, f * seg(p, 0.05f + 0.06f * k, 0.15f + 0.06f * k), a.t)
            qIcon("people", Offset(w * 0.7f, h * 0.56f), w * 0.14f, Qn.Person, f * seg(p, 0.2f, 0.35f), a.t)
            well189(Offset(w * 0.3f, h * 0.84f), w * 0.18f, f * seg(p, 0.5f, 0.65f))
            tagAt(a.tag("shuthman2", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shuthman2", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            val shake = kotlin.math.sin(a.t * 30f) * w * 0.004f * (1f - seg(p, 0.3f, 0.45f))
            qIcon("mountain", Offset(w * 0.5f + shake, h * 0.74f), w * 0.5f, Qn.Soil, f, a.t)
            sirajMunir(Offset(w * 0.5f, h * 0.44f), w * 0.01f, f, a.t, named = false)
            for (k in 0 until 3) close97(Offset(w * (0.74f - 0.08f * k - if (k > 0) 0.24f else 0f), h * 0.44f), w * 0.045f, a, "shuthman3", k, k, f * seg(p, 0.1f + 0.08f * k, 0.25f + 0.08f * k))
            tagAt(a.tag("shuthman3", 0, 3), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ sh-ali ═════════════
internal fun DrawScope.shaliScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "shali", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.68f, h * 0.55f), w * 0.12f, a, "shali0", 0, 3, f * seg(p, 0.05f, 0.25f))
            softGlow(Offset(w * 0.3f, h * 0.55f), w * 0.1f, Qn.GoldLight, 0.6f * f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("shali0", 0, 1), Offset(w * 0.3f, h * 0.55f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            banner189(Offset(w * 0.66f, h * 0.88f), w * 0.22f, f * seg(p, 0.05f, 0.2f), a.t)
            close97(Offset(w * 0.4f, h * 0.7f), w * 0.07f, a, "shali0", 0, 3, f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("shali1", 0, 0), Offset(w * 0.8f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shali1", 0, 1), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            house86(Offset(w * 0.74f, h * 0.68f), w * 0.2f, Qn.ParchLow, f)
            close97(Offset(w * 0.74f, h * 0.4f), w * 0.07f, a, "shali0", 0, 3, f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shali2", 0, 0), Offset(w * 0.74f, h * 0.88f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("shali2", 0, 1), Offset(w * 0.32f, h * 0.52f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("heart", Offset(w * 0.7f, h * 0.64f), w * 0.14f, Qn.Jade, f * seg(p, 0.05f, 0.2f), a.t)
            qIcon("heart", Offset(w * 0.3f, h * 0.64f), w * 0.14f, Dim145, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("shali3", 0, 0), Offset(w * 0.7f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("shali3", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.45f, 0.6f))
        },
    )
}
