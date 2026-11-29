package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 166 (2026-11-29): «الرد على أشهر شبهات الملحدين» of Dr Haitham Talaat, part 2: the meaning of man, religion and
 * wars, relativism, «He leads astray whom He wills», knowledge is not compulsion, and the epilepsy claim. Kit 153
 * vocabulary only; the Prophet ﷺ only his named light; Jibril only a cool light, never a figure; Allah never drawn.
 */

// ═════════════ ht-insan ═════════════
internal fun DrawScope.htinsanScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htinsan", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            pray12(Offset(w * 0.5f, h * 0.84f), h * 0.2f, Qn.Person, f)
            qIcon("mat", Offset(w * 0.5f, h * 0.88f), w * 0.16f, Color(0xFF3F9A5C), f * 0.7f, a.t)
            softGlow(Offset(w * 0.5f, h * 0.66f), w * 0.14f, Qn.GoldLight, f * seg(p, 0.4f, 0.55f) * 0.6f)
            row131(a, "htinsan0", 3, h * 0.24f, p, f, from = 0.05f, step = 0.22f, ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            revelation153(Offset(w * 0.75f, h * 0.7f), f, a.t)
            qIcon("book", Offset(w * 0.75f, h * 0.7f), w * 0.08f, Qn.Gold, f, a.t)
            tagAt(a.tag("htinsan1", 0, 0), Offset(w * 0.75f, h * 0.44f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            walker153(Offset(mix(w * 0.6f, w * 0.15f, seg(p, 0.2f, 0.7f)), h * 0.84f), h * 0.17f, Dim145, f, a.t * 0.7f, -1f)
            mood153(Offset(mix(w * 0.6f, w * 0.15f, seg(p, 0.2f, 0.7f)), h * 0.74f), w * 0.1f, 0, f * seg(p, 0.5f, 0.7f))
            tagAt(a.tag("htinsan1", 0, 1), Offset(w * 0.25f, h * 0.4f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.68f, h * 0.84f), h * 0.18f, Dim145, f)
            for (k in 0 until 3) drawOval(Color(0xFF7A7480), Offset(w * (0.15f + 0.12f * k), h * 0.78f), Size(w * 0.09f, h * 0.06f), alpha = f * seg(p, 0.3f + 0.05f * k, 0.4f + 0.05f * k))
            tagAt(a.tag("htinsan2", 0, 0), Offset(w * 0.68f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htinsan2", 0, 1), Offset(w * 0.27f, h * 0.6f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF6B6470), Offset(w * 0.1f, h * 0.36f), Size(w * 0.3f, h * 0.48f), alpha = f)
            for (k in 0 until 4) drawLine(Color(0xFF55505A), Offset(w * 0.1f, h * (0.46f + 0.1f * k)), Offset(w * 0.4f, h * (0.46f + 0.1f * k)), w * 0.004f, alpha = f)
            tagAt(a.tag("htinsan3", 0, 0), Offset(w * 0.25f, h * 0.26f), f * seg(p, 0.05f, 0.2f))
            figure(Offset(w * 0.65f, h * 0.84f), h * 0.2f, Qn.Person, f)
            softGlow(Offset(w * 0.65f, h * 0.66f), w * 0.12f, Qn.GoldLight, f * seg(p, 0.45f, 0.6f) * 0.6f)
            tagAt(a.tag("htinsan3", 0, 1), Offset(w * 0.65f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ht-hurub ═════════════
internal fun DrawScope.hthurubScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "hthurub", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            tagAt(a.tag("hthurub0", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            for (k in 0 until 6) qIcon("house", Offset(w * (0.12f + 0.15f * k), h * 0.72f), w * 0.08f, Qn.Parch, f * seg(p, 0.25f + 0.04f * k, 0.32f + 0.04f * k), a.t)
            qIcon("mat", Offset(w * 0.5f, h * 0.86f), w * 0.12f, Color(0xFF3F9A5C), f * seg(p, 0.3f, 0.4f), a.t)
            tagAt(a.tag("hthurub0", 0, 1), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Jade)
            tagAt(a.tag("hthurub0", 0, 2), Offset(w * 0.72f, h * 0.44f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("scale", Offset(w * 0.3f, h * 0.55f), w * 0.14f, Qn.Gold, f, a.t)
            for (k in 0 until 5) qIcon("scroll", Offset(w * (0.6f + 0.06f * k), h * (0.6f - 0.03f * k)), w * 0.06f, Qn.Parch, f * (1f - seg(p, 0.15f + 0.06f * k, 0.25f + 0.06f * k)), a.t)
            tagAt(a.tag("hthurub1", 0, 0), Offset(w * 0.3f, h * 0.32f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("hthurub1", 0, 1), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            battleMap153(f)
            army153(Offset(w * 0.3f, h * 0.5f), w * 0.2f, false, f * seg(p, 0.1f, 0.2f))
            army153(Offset(w * 0.7f, h * 0.5f), w * 0.2f, false, f * seg(p, 0.15f, 0.25f))
            arrow153(Offset(w * 0.4f, h * 0.5f), Offset(w * 0.6f, h * 0.5f), false, seg(p, 0.3f, 0.5f), f)
            tagAt(a.tag("hthurub2", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("hthurub2", 0, 1), Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.75f, h * 0.84f), h * 0.18f, Dim145, f, arms = 0.4f)
            drawRect(Color(0xFFB98FC8), Offset(w * 0.64f, h * 0.68f), Size(w * 0.03f, h * 0.06f), alpha = f)
            tagAt(a.tag("hthurub3", 0, 0), Offset(w * 0.75f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            qIcon("lawbook", Offset(w * 0.4f, h * 0.6f), w * 0.12f, Qn.Parch, f * seg(p, 0.3f, 0.4f), a.t)
            tagAt(a.tag("hthurub3", 0, 1), Offset(w * 0.4f, h * 0.4f), f * seg(p, 0.3f, 0.45f))
            qIcon("book", Offset(w * 0.15f, h * 0.6f), w * 0.1f, Qn.Gold, f * seg(p, 0.55f, 0.65f), a.t)
            qIcon("check", Offset(w * 0.15f, h * 0.76f), w * 0.06f, Qn.Jade, f * seg(p, 0.65f, 0.75f), a.t)
            tagAt(a.tag("hthurub3", 0, 2), Offset(w * 0.15f, h * 0.4f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ht-nisbiyya ═════════════
internal fun DrawScope.htnisbiyyaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun island(alpha: Float) {
        drawRect(Color(0xFF2E6B9A), Offset(0f, h * 0.7f), Size(w, h * 0.3f), alpha = alpha * 0.7f)
        drawOval(Color(0xFFCBB48A), Offset(w * 0.5f, h * 0.64f), Size(w * 0.4f, h * 0.12f), alpha = alpha)
    }
    film98(a, "htnisbiyya", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            island(f)
            figure(Offset(w * 0.7f, h * 0.68f), h * 0.16f, Qn.Person, f)
            speech153(Offset(w * 0.62f, h * 0.5f), w * 0.05f, V153.Wave, f * seg(p, 0.35f, 0.45f), a.t, -1f)
            tagAt(a.tag("htnisbiyya0", 0, 0), Offset(w * 0.3f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htnisbiyya0", 0, 1), Offset(w * 0.4f, h * 0.4f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            drawLine(Qn.Parch, Offset(w * 0.5f, h * 0.36f), Offset(w * 0.5f, h * 0.84f), w * 0.006f, alpha = f * 0.6f)
            tagAt(a.tag("htnisbiyya1", 0, 0), Offset(w * 0.75f, h * 0.5f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("htnisbiyya1", 0, 1), Offset(w * 0.25f, h * 0.5f), f * seg(p, 0.3f, 0.45f))
            val spin = seg(p, 0.55f, 0.85f)
            drawArc(Qn.Rose, 0f, 330f * spin, false, Offset(w * 0.38f, h * 0.12f), Size(w * 0.24f, w * 0.24f), alpha = f, style = Stroke(w * 0.012f))
            tagAt(a.tag("htnisbiyya1", 0, 2), Offset(w * 0.5f, h * 0.9f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) {
                val fall = seg(p, 0.35f + 0.08f * k, 0.5f + 0.08f * k)
                drawRect(Qn.Parch, Offset(w * 0.42f, h * (0.74f - 0.1f * k) + h * 0.3f * fall), Size(w * 0.16f, h * 0.08f), alpha = f * (1f - fall))
            }
            tagAt(a.tag("htnisbiyya2", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("htnisbiyya2", 0, 1), Offset(w * 0.8f, h * 0.5f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.84f), h * 0.18f, Dim145, f)
            speech153(Offset(w * 0.64f, h * 0.62f), w * 0.05f, V153.Wave, f * seg(p, 0.05f, 0.15f), a.t, -1f)
            tagAt(a.tag("htnisbiyya3", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            figure(Offset(w * 0.3f, h * 0.84f), h * 0.18f, Qn.Person, f, face = 1f)
            qIcon("point", Offset(w * 0.3f, h * 0.5f), w * 0.07f, Qn.Gold, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("htnisbiyya3", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ht-idlal ═════════════
internal fun DrawScope.htidlalScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htidlal", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            tagAt(a.tag("htidlal0", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            figure(Offset(w * 0.5f, h * 0.84f), h * 0.18f, Qn.Person, f)
            drawLine(Qn.Parch, Offset(w * 0.5f, h * 0.84f), Offset(w * 0.18f, h * 0.6f), w * 0.01f, alpha = f * 0.6f)
            drawLine(Qn.Parch, Offset(w * 0.5f, h * 0.84f), Offset(w * 0.82f, h * 0.6f), w * 0.01f, alpha = f * 0.6f)
            tagAt(a.tag("htidlal0", 0, 1), Offset(w * 0.5f, h * 0.44f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("htidlal1", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            qIcon("scale", Offset(w * 0.5f, h * 0.55f), w * 0.2f, Qn.Gold, f * seg(p, 0.35f, 0.5f), a.t)
            tagAt(a.tag("htidlal1", 0, 1), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            val q = seg(p, 0.1f, 0.8f)
            figure(Offset(mix(w * 0.8f, w * 0.3f, q), h * 0.84f), h * 0.18f, lerpColor(Qn.Person, Dim145, q), f, lean = 0.3f * q)
            qIcon("chain", Offset(mix(w * 0.8f, w * 0.3f, q), h * 0.62f), w * 0.06f + w * 0.06f * q, Dim145, f * seg(p, 0.4f, 0.7f), a.t)
            tagAt(a.tag("htidlal2", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("htidlal2", 0, 1), Offset(w * 0.75f, h * 0.4f), f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("htidlal2", 0, 2), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val step = seg(p, 0.1f, 0.4f)
            walker153(Offset(mix(w * 0.8f, w * 0.7f, step), h * 0.84f), h * 0.18f, Qn.Person, f, a.t * 0.5f, -1f)
            drawLine(Qn.Gold, Offset(w * 0.8f, h * 0.9f), Offset(mix(w * 0.8f, w * 0.7f, step), h * 0.9f), w * 0.01f, alpha = f)
            val big = seg(p, 0.45f, 0.75f)
            drawLine(Qn.GoldLight, Offset(w * 0.15f, h * 0.9f), Offset(mix(w * 0.15f, w * 0.55f, big), h * 0.9f), w * 0.014f, alpha = f * big)
            mercy153(Offset(w * 0.72f, h * 0.84f), f * seg(p, 0.6f, 0.8f), a.t)
            tagAt(a.tag("htidlal3", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htidlal3", 0, 1), Offset(w * 0.3f, h * 0.6f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ht-ilmallah ═════════════
internal fun DrawScope.htilmallahScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htilmallah", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.5f, h * 0.84f), h * 0.18f, Qn.Person, f)
            tagAt(a.tag("htilmallah0", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            qIcon("chain", Offset(w * 0.5f, h * 0.6f), w * 0.08f, Dim145, f * seg(p, 0.3f, 0.4f), a.t)
            tagAt(a.tag("htilmallah0", 0, 1), Offset(w * 0.5f, h * 0.42f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.5f, h * 0.84f), h * 0.18f, Qn.Person, f)
            drawLine(Qn.Parch, Offset(w * 0.5f, h * 0.84f), Offset(w * 0.15f, h * 0.6f), w * 0.01f, alpha = f * seg(p, 0.3f, 0.4f))
            drawLine(Qn.Parch, Offset(w * 0.5f, h * 0.84f), Offset(w * 0.85f, h * 0.6f), w * 0.01f, alpha = f * seg(p, 0.3f, 0.4f))
            softGlow(Offset(w * 0.15f, h * 0.58f), w * 0.07f, Qn.GoldLight, f * seg(p, 0.35f, 0.45f))
            softGlow(Offset(w * 0.85f, h * 0.58f), w * 0.07f, V153.Fear, f * seg(p, 0.35f, 0.45f))
            tagAt(a.tag("htilmallah1", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("htilmallah1", 0, 1), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("htilmallah1", 0, 2), Offset(w * 0.5f, h * 0.52f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.82f, h * 0.84f), h * 0.2f, Qn.Person, f)
            tagAt(a.tag("htilmallah2", 0, 0), Offset(w * 0.82f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            figure(Offset(w * 0.5f, h * 0.86f), h * 0.14f, Qn.Person, f, face = 1f)
            qIcon("book", Offset(w * 0.44f, h * 0.76f), w * 0.05f, Qn.Parch, f, a.t)
            qIcon("check", Offset(w * 0.5f, h * 0.58f), w * 0.05f, Qn.Jade, f * seg(p, 0.35f, 0.45f), a.t)
            tagAt(a.tag("htilmallah2", 0, 1), Offset(w * 0.5f, h * 0.44f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Jade)
            kneel80(Offset(w * 0.22f, h * 0.84f), h * 0.14f, Dim145, f)
            qIcon("cross", Offset(w * 0.22f, h * 0.58f), w * 0.05f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("htilmallah2", 0, 2), Offset(w * 0.22f, h * 0.44f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val rise = seg(p, 0.35f, 0.8f)
            sun12(Offset(w * 0.75f, mix(h * 0.8f, h * 0.4f, rise)), w * 0.05f, f * seg(p, 0.35f, 0.45f))
            tagAt(a.tag("htilmallah3", 0, 0), Offset(w * 0.75f, h * 0.2f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            figure(Offset(w * 0.3f, h * 0.84f), h * 0.18f, Qn.Person, f, face = 1f)
            softGlow(Offset(w * 0.3f, h * 0.62f), w * 0.05f, Qn.Parch, f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("htilmallah3", 0, 1), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.5f, 0.65f))
        },
    )
}

// ═════════════ ht-sar ═════════════
internal fun DrawScope.htsarScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htsar", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.72f, h * 0.5f), w * 0.014f, f, a.t, nameAt = Offset(w * 0.72f, h * 0.38f))
            tagAt(a.tag("htsar0", 0, 0), Offset(w * 0.72f, h * 0.7f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            figure(Offset(w * 0.25f, h * 0.84f), h * 0.17f, Dim145, f, face = 1f)
            speech153(Offset(w * 0.33f, h * 0.62f), w * 0.04f, V153.Wave, f * seg(p, 0.35f, 0.45f), a.t, 1f)
            tagAt(a.tag("htsar0", 0, 1), Offset(w * 0.25f, h * 0.4f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
            tagAt(a.tag("htsar0", 0, 2), Offset(w * 0.25f, h * 0.24f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            drawCircle(Qn.Parch, w * 0.12f, Offset(w * 0.5f, h * 0.5f), alpha = f * 0.3f)
            for (k in 0 until 6) {
                val ang = k * 1.05f + a.t
                drawCircle(Qn.Parch, w * 0.015f, Offset(w * 0.5f + kotlin.math.cos(ang) * w * 0.08f, h * 0.5f + kotlin.math.sin(ang) * w * 0.08f), alpha = f * (1f - seg(p, 0.3f + 0.05f * k, 0.4f + 0.05f * k)))
            }
            tagAt(a.tag("htsar1", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("htsar1", 0, 1), Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.75f, h * 0.44f), w * 0.013f, f, a.t, nameAt = Offset(w * 0.75f, h * 0.32f))
            revelation153(Offset(w * 0.75f, h * 0.44f), f * seg(p, 0.05f, 0.2f), a.t)
            qIcon("book", Offset(w * 0.75f, h * 0.66f), w * 0.1f, Qn.Gold, f * seg(p, 0.2f, 0.3f), a.t)
            tagAt(a.tag("htsar2", 0, 0), Offset(w * 0.75f, h * 0.84f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Gold)
            for (k in 0 until 3) figure(Offset(w * (0.15f + 0.12f * k), h * 0.84f), h * 0.14f, Qn.Person, f * seg(p, 0.45f, 0.55f), face = 1f)
            speech153(Offset(w * 0.6f, h * 0.6f), w * 0.04f, V153.Wave, f * seg(p, 0.5f, 0.6f), a.t, -1f)
            tagAt(a.tag("htsar2", 0, 1), Offset(w * 0.3f, h * 0.5f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.7f, h * 0.46f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.7f, h * 0.34f))
            angel98(Offset(w * 0.48f, h * 0.5f), w * 0.05f, f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("htsar3", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("htsar3", 0, 1), Offset(w * 0.48f, h * 0.66f), f * seg(p, 0.25f, 0.4f))
            for (k in 0 until 4) figure(Offset(w * (0.12f + 0.07f * k), h * 0.84f), h * 0.13f, Qn.Person, f * seg(p, 0.45f, 0.55f), face = 1f)
            tagAt(a.tag("htsar3", 0, 2), Offset(w * 0.22f, h * 0.5f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Jade)
        },
    )
}
