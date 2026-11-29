package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 157 (2026-11-29): occasions of revelation from al-Wadi'i, al-Ahzab to al-Zukhruf: «if only you told the
 * Mothers to veil», the footsteps of Banu Salima, the crumbled bone, the letter to Hisham ibn al-'As, the fingers,
 * «does Allah hear what we say?», the kinship, the people who wished for the world, and the example of 'Isa. Kit 153
 * vocabulary only. Allah is never drawn: the verse on the fingers shows the creation that is carried (the heavens,
 * the earth, the trees, the soil) and never a hand; the Prophet ﷺ is only his named light; 'Isa is only named.
 */

private val Woman157 = Color(0xFFB8AEC8)

private fun DrawScope.bone157(c: Offset, s: Float, crumble: Float, alpha: Float) {
    if (alpha <= 0.01f) return
    val col = Color(0xFFE8DCC4)
    if (crumble < 0.5f) {
        drawLine(col, c + Offset(-s * 0.4f, 0f), c + Offset(s * 0.4f, 0f), s * 0.14f, StrokeCap.Round, alpha = alpha)
        for (sx in listOf(-1f, 1f)) for (sy in listOf(-1f, 1f)) drawCircle(col, s * 0.1f, c + Offset(sx * s * 0.42f, sy * s * 0.07f), alpha = alpha)
    }
    if (crumble > 0f) for (k in 0 until 14) {
        val ox = s * (-0.4f + 0.06f * k)
        drawCircle(col, s * 0.03f, c + Offset(ox, s * 0.3f * crumble * ((k * 7) % 5) / 5f), alpha = alpha * crumble)
    }
}

// ═════════════ as-ihjib: «the righteous and the wicked come in to you» ═════════════
internal fun DrawScope.asihjibScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "asihjib", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.78f, h * 0.36f), w * 0.07f, a, "asihjib0", 0, 1, f * seg(p, 0.02f, 0.15f))
            qIcon("house", Offset(w * 0.36f, h * 0.62f), w * 0.3f, Qn.Parch, f, a.t)
            for (k in 0 until 4) {
                val q = (a.t * 0.2f + k * 0.25f) % 1f
                figure(Offset(mix(w * 0.95f, w * 0.5f, q), h * 0.9f), h * 0.12f, if (k % 2 == 0) Qn.Person else Dim145, f * seg(p, 0.15f, 0.3f) * (1f - q), walk = a.t * 5f + k, lean = 0.06f)
            }
            tagAt(a.tag("asihjib0", 0, 1), Offset(w * 0.66f, h * 0.56f), f * seg(p, 0.15f, 0.3f))
            speech153(Offset(w * 0.68f, h * 0.36f), w * 0.05f, V153.Wave, f * seg(p, 0.5f, 0.6f), a.t, -1f)
            tagAt(a.tag("asihjib0", 0, 2), Offset(w * 0.36f, h * 0.24f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.72f, h * 0.44f), w * 0.07f, a, "asihjib0", 0, 1, f)
            revelation153(Offset(w * 0.32f, h * 0.5f), f * seg(p, 0.05f, 0.25f), a.t)
            qIcon("scroll", Offset(w * 0.32f, h * 0.5f), w * 0.1f, Qn.Parch, f * seg(p, 0.1f, 0.25f), a.t)
            tagAt(a.tag("asihjib1", 0, 0), Offset(w * 0.32f, h * 0.72f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Gold)
            qIcon("check", Offset(w * 0.52f, h * 0.46f), w * 0.06f, Qn.Leaf, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("asihjib1", 0, 1), Offset(w * 0.52f, h * 0.84f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                val c = Offset(w * (0.78f - 0.28f * k), h * 0.4f)
                drawCircle(Qn.GoldLight, w * 0.035f, c, alpha = f * seg(p, 0.05f + 0.12f * k, 0.15f + 0.12f * k), style = Stroke(w * 0.006f))
                drawLine(Qn.GoldLight, c + Offset(0f, h * 0.05f), Offset(w * 0.5f, h * 0.62f), w * 0.005f, alpha = f * seg(p, 0.1f + 0.12f * k, 0.2f + 0.12f * k))
            }
            qIcon("scroll", Offset(w * 0.5f, h * 0.68f), w * 0.1f, Qn.Gold, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("asihjib2", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("asihjib2", 0, 1), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.74f, h * 0.56f), w * 0.24f, Qn.Parch, f * seg(p, 0.02f, 0.15f), a.t)
            tagAt(a.tag("asihjib3", 0, 0), Offset(w * 0.74f, h * 0.84f), f * seg(p, 0.05f, 0.2f))
            woman153(Offset(w * 0.28f, h * 0.74f), h * 0.26f, Woman157, f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("asihjib3", 0, 1), Offset(w * 0.28f, h * 0.86f), f * seg(p, 0.5f, 0.65f))
        },
    )
}

// ═════════════ as-athar: your footsteps are written ═════════════
internal fun DrawScope.asatharScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun prints(q: Float, f: Float) {
        for (k in 0 until 12) {
            val u = k / 11f
            if (u > q) break
            val c = Offset(mix(w * 0.86f, w * 0.22f, u), h * (0.84f + 0.025f * (k % 2)))
            drawOval(Qn.GoldLight, Offset(c.x - w * 0.012f, c.y - h * 0.008f), Size(w * 0.024f, h * 0.016f), alpha = f * 0.9f)
        }
    }
    film98(a, "asathar", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.86f, h * 0.66f), w * 0.16f, Qn.Parch, f, a.t)
            qIcon("crescent", Offset(w * 0.18f, h * 0.5f), w * 0.1f, Qn.GoldLight, f, a.t)
            qIcon("house", Offset(w * 0.18f, h * 0.66f), w * 0.2f, Qn.Parch, f, a.t)
            drawLine(Dim145, Offset(w * 0.3f, h * 0.84f), Offset(w * 0.76f, h * 0.84f), w * 0.004f, alpha = f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("asathar0", 0, 0), Offset(w * 0.86f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("asathar0", 0, 1), Offset(w * 0.52f, h * 0.7f), f * seg(p, 0.25f, 0.4f))
            val mv = seg(p, 0.55f, 0.9f)
            qIcon("house", Offset(mix(w * 0.86f, w * 0.4f, mv), h * 0.66f), w * 0.14f, Qn.Parch, 0.5f * f * seg(p, 0.55f, 0.6f), a.t)
            tagAt(a.tag("asathar0", 0, 2), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.86f, h * 0.66f), w * 0.16f, Qn.Parch, f, a.t)
            qIcon("house", Offset(w * 0.18f, h * 0.66f), w * 0.2f, Qn.Parch, f, a.t)
            revelation153(Offset(w * 0.5f, h * 0.5f), f * seg(p, 0.02f, 0.2f), a.t)
            prints(seg(p, 0.2f, 0.8f), f)
            tagAt(a.tag("asathar1", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Gold)
            tagAt(a.tag("asathar1", 0, 1), Offset(w * 0.86f, h * 0.42f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.18f, h * 0.66f), w * 0.2f, Qn.Parch, f, a.t)
            val go = seg(p, 0.05f, 0.95f)
            figure(Offset(mix(w * 0.86f, w * 0.3f, go), h * 0.86f), h * 0.18f, Qn.Person, f, walk = if (go < 1f) a.t * 5f else 0f, lean = 0.06f)
            prints(go, f)
            tagAt(a.tag("asathar2", 0, 0), Offset(w * 0.6f, h * 0.4f), f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("asathar2", 0, 1), Offset(w * 0.6f, h * 0.56f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.72f, h * 0.44f), w * 0.1f, Qn.Parch, f * seg(p, 0.02f, 0.15f), a.t)
            qIcon("scroll", Offset(w * 0.72f, h * 0.44f) + Offset(-w * 0.04f, h * 0.04f), w * 0.1f, Qn.Parch, f * seg(p, 0.2f, 0.35f), a.t)
            tagAt(a.tag("asathar3", 0, 0), Offset(w * 0.72f, h * 0.7f), f * seg(p, 0.2f, 0.35f))
            qIcon("kaaba", Offset(w * 0.28f, h * 0.44f), w * 0.1f, Qn.Ink, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("asathar3", 0, 1), Offset(w * 0.28f, h * 0.7f), f * seg(p, 0.55f, 0.7f))
        },
    )
}

// ═════════════ as-azm: the crumbled bone ═════════════
internal fun DrawScope.asazmScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "asazm", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.7f, h * 0.3f), w * 0.07f, a, "asazm0", 0, f * seg(p, 0.02f, 0.15f))
            figure(Offset(w * 0.7f, h * 0.86f), h * 0.22f, Dim145, f, arms = 0.5f * seg(p, 0.2f, 0.35f))
            bone157(Offset(w * 0.5f, h * 0.62f), w * 0.12f, seg(p, 0.55f, 0.8f), f * seg(p, 0.15f, 0.3f))
            tagAt(a.tag("asazm0", 0, 1), Offset(w * 0.5f, h * 0.46f), f * seg(p, 0.25f, 0.4f))
            tagAt(a.tag("asazm0", 0, 2), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("asazm1", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Ember)
            figure(Offset(w * 0.72f, h * 0.86f), h * 0.22f, Dim145, f)
            speech153(Offset(w * 0.62f, h * 0.6f), w * 0.05f, V153.Wave, f * seg(p, 0.05f, 0.15f), a.t, -1f)
            bone157(Offset(w * 0.5f, h * 0.7f), w * 0.12f, 1f, f)
            val light = Offset(w * 0.24f, h * 0.48f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            tagAt(a.tag("asazm1", 0, 1), Offset(w * 0.5f, h * 0.4f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("asazm2", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            val light = Offset(w * 0.24f, h * 0.48f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            speech153(Offset(w * 0.34f, h * 0.48f), w * 0.06f, V153.Wave, f * seg(p, 0.05f, 0.15f), a.t, 1f)
            grave153(Offset(w * 0.66f, h * 0.84f), w * 0.12f, f * seg(p, 0.25f, 0.4f))
            revelation153(Offset(w * 0.66f, h * 0.7f), f * seg(p, 0.6f, 0.8f), a.t)
        },
        { p, f ->
            veil131(f)
            val re = seg(p, 0.3f, 0.7f)
            bone157(Offset(w * 0.5f, h * 0.56f), w * 0.14f, 1f - re, f)
            softGlow(Offset(w * 0.5f, h * 0.56f), w * 0.14f, Qn.GoldLight, 0.4f * f * re)
            tagAt(a.tag("asazm3", 0, 0), Offset(w * 0.72f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("asazm3", 0, 1), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ as-hisham: «O Allah, make me understand it» ═════════════
internal fun DrawScope.ashishamScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ashisham", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.72f, h * 0.38f), w * 0.07f, a, "ashisham0", 1, 1, f * seg(p, 0.02f, 0.15f))
            speech153(Offset(w * 0.62f, h * 0.38f), w * 0.05f, V153.Wave, f * seg(p, 0.1f, 0.2f), a.t, -1f)
            qIcon("lock", Offset(w * 0.34f, h * 0.5f), w * 0.1f, Dim145, f * seg(p, 0.2f, 0.35f), a.t)
            mood153(Offset(w * 0.34f, h * 0.5f), w * 0.12f, 0, f * seg(p, 0.3f, 0.5f))
            tagAt(a.tag("ashisham0", 0, 0), Offset(w * 0.4f, h * 0.76f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.78f, h * 0.38f), w * 0.07f, a, "ashisham0", 1, 1, f)
            qIcon("scroll", Offset(w * 0.66f, h * 0.6f), w * 0.08f, Qn.Parch, f * seg(p, 0.05f, 0.2f), a.t)
            val go = seg(p, 0.3f, 0.85f)
            qIcon("scroll", Offset(mix(w * 0.66f, w * 0.26f, go), h * 0.6f - h * 0.1f * kotlin.math.sin(go * 3.14f)), w * 0.06f, Qn.Parch, f * seg(p, 0.25f, 0.35f), a.t)
            plain97(Offset(w * 0.22f, h * 0.36f), w * 0.07f, a, "ashisham1", 1, f * seg(p, 0.6f, 0.75f))
            tagAt(a.tag("ashisham1", 0, 0), Offset(w * 0.6f, h * 0.84f), f * seg(p, 0.05f, 0.2f))
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("ashisham2", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
            for (k in 0 until 2) {
                val c = Offset(w * (0.2f + 0.6f * k), h * 0.9f)
                drawArc(Color(0xFF3A3040), 180f, 180f, true, Offset(c.x - w * 0.22f, c.y - h * 0.24f), Size(w * 0.44f, h * 0.48f), alpha = f)
            }
            plain97(Offset(w * 0.5f, h * 0.5f), w * 0.07f, a, "ashisham1", 1, f)
            dua153(Offset(w * 0.5f, h * 0.7f), w * 0.07f, Qn.GoldLight, f * seg(p, 0.35f, 0.5f), a.t)
            mercy153(Offset(w * 0.5f, h * 0.5f), f * seg(p, 0.6f, 0.8f), a.t)
            tagAt(a.tag("ashisham2", 0, 1), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.1f, 0.25f))
        },
        { p, f ->
            veil131(f)
            val go = seg(p, 0.1f, 0.9f)
            camelFar153(Offset(mix(w * 0.86f, w * 0.3f, go), h * 0.86f), h * 0.18f, -1f, f, if (go < 1f) a.t * 4f else 0f)
            qIcon("house", Offset(w * 0.14f, h * 0.68f), w * 0.18f, Qn.Parch, f, a.t)
            tagAt(a.tag("ashisham3", 0, 0), Offset(w * 0.6f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ashisham3", 0, 1), Offset(w * 0.14f, h * 0.36f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ as-isba: on a finger ═════════════
internal fun DrawScope.asisbaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "asisba", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.86f), h * 0.22f, Dim145, f * seg(p, 0.02f, 0.15f))
            qIcon("book", Offset(w * 0.72f, h * 0.4f), w * 0.08f, Qn.Parch, f * seg(p, 0.05f, 0.2f), a.t)
            tagAt(a.tag("asisba0", 0, 0), Offset(w * 0.72f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            val light = Offset(w * 0.26f, h * 0.48f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            speech153(Offset(w * 0.62f, h * 0.6f), w * 0.05f, V153.Wave, f * seg(p, 0.3f, 0.4f), a.t, -1f)
            tagAt(a.tag("asisba0", 0, 1), Offset(w * 0.5f, h * 0.72f), f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("asisba0", 0, 2), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val y = h * 0.42f
            for (k in 0 until 5) drawArc(Qn.GoldLight, 200f, 140f, false, Offset(w * 0.8f - w * (0.06f + 0.025f * k), y - w * (0.06f + 0.025f * k)), Size(w * (0.12f + 0.05f * k), w * (0.12f + 0.05f * k)), alpha = f * 0.7f * seg(p, 0.05f, 0.2f), style = Stroke(w * 0.004f))
            tagAt(a.tag("asisba1", 0, 0), Offset(w * 0.8f, h * 0.62f), f * seg(p, 0.05f, 0.2f))
            drawCircle(Color(0xFF5A8A6A), w * 0.06f, Offset(w * 0.6f, y), alpha = f * seg(p, 0.25f, 0.4f))
            tagAt(a.tag("asisba1", 0, 1), Offset(w * 0.6f, h * 0.62f), f * seg(p, 0.25f, 0.4f))
            qIcon("tree", Offset(w * 0.4f, y), w * 0.1f, Qn.Leaf, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("asisba1", 0, 2), Offset(w * 0.4f, h * 0.62f), f * seg(p, 0.45f, 0.6f))
            drawOval(Color(0xFF8A6A48), Offset(w * 0.14f, y - h * 0.03f), Size(w * 0.12f, h * 0.06f), alpha = f * seg(p, 0.65f, 0.8f))
            tagAt(a.tag("asisba1", 0, 3), Offset(w * 0.2f, h * 0.62f), f * seg(p, 0.65f, 0.8f))
        },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.5f, h * 0.46f)
            sirajMunir(light, w * 0.014f, f, a.t, nameAt = light + Offset(0f, h * 0.12f))
            mood153(light, w * 0.12f, 1, f * seg(p, 0.05f, 0.25f))
            qIcon("check", Offset(w * 0.72f, h * 0.46f), w * 0.06f, Qn.Leaf, f * seg(p, 0.15f, 0.3f), a.t)
            tagAt(a.tag("asisba2", 0, 1), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
            tagAt(a.tag("asisba2", 0, 0), Offset(w * 0.72f, h * 0.64f), f * seg(p, 0.15f, 0.3f))
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.5f, h * 0.42f), w * 0.14f, Qn.Gold, f * seg(p, 0.02f, 0.15f), a.t)
            tagAt(a.tag("asisba3", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("asisba3", 0, 1), Offset(w * 0.7f, h * 0.74f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
            tagAt(a.tag("asisba3", 0, 2), Offset(w * 0.3f, h * 0.74f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ as-yasma: «do you think Allah hears what we say?» ═════════════
internal fun DrawScope.asyasmaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "asyasma", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.5f, h * 0.62f), w * 0.5f, Qn.Parch, 0.5f * f, a.t)
            for (k in 0 until 3) figure(Offset(w * (0.36f + 0.14f * k), h * 0.86f), h * 0.18f, Dim145, f * seg(p, 0.05f + 0.08f * k, 0.15f + 0.08f * k), face = if (k == 0) 1f else -1f)
            tagAt(a.tag("asyasma0", 0, 0), Offset(w * 0.64f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("asyasma0", 0, 1), Offset(w * 0.36f, h * 0.24f), f * seg(p, 0.3f, 0.45f))
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("asyasma1", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            for (k in 0 until 3) figure(Offset(w * (0.36f + 0.14f * k), h * 0.86f), h * 0.18f, Dim145, f, face = if (k == 0) 1f else -1f)
            speech153(Offset(w * 0.64f, h * 0.6f), w * 0.07f, V153.Wave, f * seg(p, 0.4f, 0.5f), a.t, 1f)
            speech153(Offset(w * 0.36f, h * 0.6f), w * 0.02f, V153.Wave, 0.4f * f * seg(p, 0.55f, 0.65f), a.t, -1f)
            tagAt(a.tag("asyasma1", 0, 1), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) figure(Offset(w * (0.36f + 0.14f * k), h * 0.86f), h * 0.18f, Dim145, f, face = if (k == 0) 1f else -1f)
            speech153(Offset(w * 0.5f, h * 0.6f), w * 0.05f, V153.Wave, f * seg(p, 0.05f, 0.15f), a.t, -1f)
            tagAt(a.tag("asyasma2", 0, 0), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            for (k in 0 until 3) {
                val c = Offset(w * (0.36f + 0.14f * k), h * 0.62f)
                softGlow(c, w * 0.05f, Color(0xFFEFE6D0), f * seg(p, 0.5f + 0.06f * k, 0.6f + 0.06f * k))
            }
            tagAt(a.tag("asyasma2", 0, 1), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) speech153(Offset(w * (0.75f - 0.25f * k), h * 0.5f), w * (0.02f + 0.03f * k), V153.Wave, f * seg(p, 0.05f + 0.1f * k, 0.15f + 0.1f * k), a.t, -1f)
            tagAt(a.tag("asyasma3", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("asyasma3", 0, 1), Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.45f, 0.6f))
        },
    )
}

// ═════════════ as-qurba: «unless you keep the kinship between us» ═════════════
internal fun DrawScope.asqurbaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "asqurba", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.72f, h * 0.4f), w * 0.08f, a, "asqurba0", 0, f * seg(p, 0.02f, 0.15f))
            plain97(Offset(w * 0.28f, h * 0.4f), w * 0.07f, a, "asqurba0", 1, f * seg(p, 0.3f, 0.45f))
            speech153(Offset(w * 0.38f, h * 0.4f), w * 0.05f, V153.Wave, f * seg(p, 0.4f, 0.5f), a.t, 1f)
            tagAt(a.tag("asqurba0", 0, 2), Offset(w * 0.28f, h * 0.66f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.5f, h * 0.18f), w * 0.06f, a, "asqurba0", 0, f)
            tagAt(a.tag("asqurba1", 0, 0), Offset(w * 0.5f, h * 0.32f), f * seg(p, 0.02f, 0.15f), ink = ArtInk.Ember)
            val c = Offset(w * 0.5f, h * 0.62f)
            sirajMunir(c, w * 0.011f, f, a.t, nameAt = c + Offset(0f, h * 0.1f))
            for (k in 0 until 8) {
                val ang = k / 8f * 6.2832f
                val o = c + Offset(w * 0.32f * kotlin.math.cos(ang), h * 0.2f * kotlin.math.sin(ang))
                drawCircle(Dim145, w * 0.02f, o, alpha = f * seg(p, 0.2f + 0.04f * k, 0.3f + 0.04f * k))
                drawLine(Qn.GoldLight, c + (o - c) * 0.15f, c + (o - c) * 0.85f, w * 0.004f, alpha = 0.7f * f * seg(p, 0.4f + 0.04f * k, 0.5f + 0.04f * k))
            }
            tagAt(a.tag("asqurba1", 0, 1), Offset(w * 0.82f, h * 0.9f), f * seg(p, 0.25f, 0.4f))
            tagAt(a.tag("asqurba1", 0, 2), Offset(w * 0.18f, h * 0.9f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val c = Offset(w * 0.72f, h * 0.5f)
            sirajMunir(c, w * 0.012f, f, a.t, nameAt = c + Offset(0f, -h * 0.12f))
            qIcon("coin", Offset(w * 0.5f, h * 0.36f), w * 0.05f, Qn.Gold, f * seg(p, 0.05f, 0.2f), a.t)
            qIcon("cross", Offset(w * 0.5f, h * 0.36f), w * 0.07f, Qn.Rose, f * seg(p, 0.1f, 0.25f), a.t)
            tagAt(a.tag("asqurba2", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f))
            crowd145(w * 0.26f, h * 0.86f, 4, h * 0.14f, f)
            drawLine(Qn.GoldLight, Offset(w * 0.4f, h * 0.7f), Offset(mix(w * 0.4f, w * 0.64f, seg(p, 0.45f, 0.65f)), mix(h * 0.7f, h * 0.54f, seg(p, 0.45f, 0.65f))), w * 0.008f, StrokeCap.Round, alpha = f)
            tagAt(a.tag("asqurba2", 0, 1), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val c = Offset(w * 0.72f, h * 0.5f)
            sirajMunir(c, w * 0.012f, f, a.t, nameAt = c + Offset(0f, -h * 0.12f))
            crowd145(w * 0.28f, h * 0.86f, 4, h * 0.16f, f)
            qIcon("heart", Offset(w * 0.5f, h * 0.4f), w * 0.06f, Qn.Rose, f * seg(p, 0.05f, 0.2f), a.t)
            tagAt(a.tag("asqurba3", 0, 0), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("asqurba3", 0, 1), Offset(w * 0.28f, h * 0.5f), f * seg(p, 0.45f, 0.6f))
        },
    )
}

// ═════════════ as-tamannaw: «if only we had» ═════════════
internal fun DrawScope.astamannawScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "astamannaw", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.78f, h * 0.28f), w * 0.06f, a, "astamannaw0", 0, f * seg(p, 0.02f, 0.15f))
            drawRect(Color(0xFF5A4A3A), Offset(w * 0.16f, h * 0.5f), Size(w * 0.56f, h * 0.04f), alpha = f * seg(p, 0.1f, 0.25f))
            for (k in 0 until 4) drawLine(Color(0xFF5A4A3A), Offset(w * (0.2f + 0.16f * k), h * 0.54f), Offset(w * (0.2f + 0.16f * k), h * 0.88f), w * 0.01f, alpha = f * seg(p, 0.1f, 0.25f))
            for (k in 0 until 5) figure(Offset(w * (0.2f + 0.11f * k), h * 0.88f), h * 0.14f, Qn.Person, f * seg(p, 0.25f, 0.4f), lean = 0.15f)
            tagAt(a.tag("astamannaw0", 0, 1), Offset(w * 0.44f, h * 0.38f), f * seg(p, 0.3f, 0.45f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 5) figure(Offset(w * (0.2f + 0.11f * k), h * 0.88f), h * 0.14f, Qn.Person, f, lean = 0.15f)
            for (k in 0 until 4) {
                val ph = (a.t * 0.3f + k * 0.25f) % 1f
                val c = Offset(w * (0.3f + 0.12f * k), h * (0.6f - 0.3f * ph))
                if (k % 2 == 0) qIcon("coin", c, w * 0.04f, Qn.Gold, f * seg(p, 0.3f, 0.45f) * (1f - ph), a.t) else sack153(c, w * 0.05f, f * seg(p, 0.3f, 0.45f) * (1f - ph))
            }
            tagAt(a.tag("astamannaw1", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("astamannaw1", 0, 1), Offset(w * 0.82f, h * 0.5f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            revelation153(Offset(w * 0.5f, h * 0.6f), f * seg(p, 0.02f, 0.2f), a.t)
            qIcon("scale", Offset(w * 0.5f, h * 0.56f), w * 0.14f, Qn.GoldLight, f * seg(p, 0.1f, 0.25f), a.t)
            for (k in 0 until 6) qIcon("coin", Offset(w * (0.2f + 0.04f * k), h * 0.3f), w * 0.035f, Qn.Gold, 0.6f * f * seg(p, 0.15f, 0.3f), a.t)
            qIcon("cross", Offset(w * 0.3f, h * 0.3f), w * 0.08f, Qn.Rose, f * seg(p, 0.3f, 0.45f), a.t)
            tagAt(a.tag("astamannaw2", 0, 0), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
            tagAt(a.tag("astamannaw2", 0, 1), Offset(w * 0.7f, h * 0.84f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) {
                val c = Offset(w * 0.72f, h * (0.24f + 0.12f * k))
                drawCircle(if (k == 1) V153.Weak else Qn.GoldLight, w * 0.02f, c, alpha = f * seg(p, 0.05f, 0.2f), style = Stroke(w * 0.006f))
            }
            qIcon("cross", Offset(w * 0.72f, h * 0.36f), w * 0.06f, Qn.Rose, f * seg(p, 0.2f, 0.35f), a.t)
            tagAt(a.tag("astamannaw3", 0, 0), Offset(w * 0.72f, h * 0.84f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Ember)
            for (k in 0 until 4) drawCircle(Qn.GoldLight, w * 0.02f, Offset(w * 0.3f, h * (0.24f + 0.12f * k)), alpha = f * seg(p, 0.45f, 0.6f), style = Stroke(w * 0.006f))
            seal153(Offset(w * 0.3f, h * 0.76f), w * 0.04f, 0, f * seg(p, 0.55f, 0.7f))
            tagAt(a.tag("astamannaw3", 0, 1), Offset(w * 0.3f, h * 0.9f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ as-yasiddun: none worshipped besides Allah has good in it ═════════════
internal fun DrawScope.asyasiddunScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "asyasiddun", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.74f, h * 0.48f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            speech153(Offset(w * 0.64f, h * 0.48f), w * 0.06f, V153.Wave, f * seg(p, 0.05f, 0.15f), a.t, -1f)
            crowd145(w * 0.3f, h * 0.88f, 5, h * 0.14f, f * seg(p, 0.05f, 0.2f))
            for (k in 0 until 3) drawRect(Color(0xFF6A6A72), Offset(w * (0.12f + 0.12f * k), h * 0.42f), Size(w * 0.05f, h * 0.12f), alpha = f * seg(p, 0.3f, 0.45f))
            qIcon("cross", Offset(w * 0.26f, h * 0.48f), w * 0.1f, Qn.Rose, f * seg(p, 0.55f, 0.7f), a.t)
            tagAt(a.tag("asyasiddun0", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("asyasiddun0", 0, 1), Offset(w * 0.3f, h * 0.28f), f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("asyasiddun0", 0, 2), Offset(w * 0.3f, h * 0.66f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            crowd145(w * 0.3f, h * 0.88f, 5, h * 0.14f, f)
            speech153(Offset(w * 0.46f, h * 0.64f), w * 0.06f, V153.Wave, f * seg(p, 0.05f, 0.15f), a.t, 1f)
            plain97(Offset(w * 0.7f, h * 0.4f), w * 0.08f, a, "asyasiddun1", 0, f * seg(p, 0.15f, 0.3f))
            softGlow(Offset(w * 0.7f, h * 0.4f), w * 0.12f, Qn.GoldLight, 0.5f * f * seg(p, 0.15f, 0.3f))
            tagAt(a.tag("asyasiddun1", 0, 1), Offset(w * 0.7f, h * 0.64f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("asyasiddun2", 0, 1), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
            crowd145(w * 0.3f, h * 0.88f, 5, h * 0.14f, f, lean = 0.1f * kotlin.math.sin(a.t * 8f) * seg(p, 0.05f, 0.2f))
            for (k in 0 until 3) speech153(Offset(w * (0.2f + 0.1f * k), h * 0.62f), w * 0.03f, Qn.Rose, f * seg(p, 0.05f, 0.15f), a.t + k, 1f)
            tagAt(a.tag("asyasiddun2", 0, 0), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Ember)
            plain97(Offset(w * 0.72f, h * 0.48f), w * 0.08f, a, "asyasiddun1", 0, f)
            revelation153(Offset(w * 0.72f, h * 0.48f), f * seg(p, 0.45f, 0.65f), a.t)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.72f, h * 0.3f), w * 0.07f, a, "asyasiddun3", 0, f * seg(p, 0.02f, 0.15f))
            tagAt(a.tag("asyasiddun3", 0, 1), Offset(w * 0.72f, h * 0.52f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Ember)
            seal153(Offset(w * 0.3f, h * 0.44f), w * 0.06f, 1, f * seg(p, 0.5f, 0.65f))
            tagAt(a.tag("asyasiddun3", 0, 2), Offset(w * 0.3f, h * 0.66f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
    )
}
