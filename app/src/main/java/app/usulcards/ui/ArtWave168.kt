package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope

/*
 * Wave 168 (2026-11-30): «الرد على أشهر شبهات الملحدين» of Dr Haitham Talaat, part 4: the hadd of theft, zina and
 * repentance, the Prophet's ﷺ poverty, his marriages, good deeds without faith, and whether morals are relative.
 * Kit 153 vocabulary only; the Prophet ﷺ only his named light; Mothers of the Believers and companions roundels; no
 * punishment is ever drawn on a person; Allah never drawn.
 */

private fun DrawScope.coins168(foot: Offset, n: Int, s: Float, alpha: Float) {
    for (k in 0 until n) {
        val c = foot + Offset(0f, -s * 0.28f * k - s * 0.15f)
        drawOval(Qn.Gold, Offset(c.x - s * 0.5f, c.y - s * 0.15f), Size(s, s * 0.3f), alpha = alpha)
    }
}

// ═════════════ ht-sariqa ═════════════
internal fun DrawScope.htsariqaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htsariqa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            lawBook153(Offset(w * 0.5f, h * 0.5f), w * 0.16f, f)
            tagAt(a.tag("htsariqa0", 0, 0), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            for (k in 0 until 3) coins168(Offset(w * (0.2f + 0.3f * k), h * 0.86f), 2 + k, w * 0.05f, f * seg(p, 0.35f + 0.05f * k, 0.45f + 0.05f * k))
            tagAt(a.tag("htsariqa0", 0, 1), Offset(w * 0.5f, h * 0.7f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                val x = w * (0.78f - 0.28f * k)
                figure(Offset(x, h * 0.84f), h * 0.16f, Dim145, f * seg(p, 0.05f + 0.2f * k, 0.15f + 0.2f * k))
                tagAt(a.tag("htsariqa1", 0, k), Offset(x, h * 0.4f), f * seg(p, 0.05f + 0.2f * k, 0.2f + 0.2f * k))
            }
            sirajMunir(Offset(w * 0.5f, h * 0.18f), w * 0.012f, f * seg(p, 0.6f, 0.7f), a.t, named = false)
            qIcon("lawbook", Offset(w * 0.5f, h * 0.58f), w * 0.1f, Qn.Parch, f * seg(p, 0.65f, 0.75f), a.t)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.72f, h * 0.4f), w * 0.07f, a, "htsariqa2", 0, f * seg(p, 0.02f, 0.15f))
            woman153(Offset(w * 0.3f, h * 0.84f), h * 0.18f, Color(0xFF3C3550), f)
            speech153(Offset(w * 0.62f, h * 0.44f), w * 0.04f, V153.Wave, f * seg(p, 0.2f, 0.3f), a.t, -1f)
            tagAt(a.tag("htsariqa2", 0, 1), Offset(w * 0.45f, h * 0.24f), f * seg(p, 0.2f, 0.35f))
            tagAt(a.tag("htsariqa2", 0, 2), Offset(w * 0.45f, h * 0.6f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
            mercy153(Offset(w * 0.3f, h * 0.84f), f * seg(p, 0.6f, 0.75f), a.t)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.78f, h * 0.84f), h * 0.17f, Qn.Person, f)
            sack153(Offset(w * 0.68f, h * 0.76f), w * 0.05f, f)
            tagAt(a.tag("htsariqa3", 0, 0), Offset(w * 0.75f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            qIcon("scale", Offset(w * 0.75f, h * 0.56f), w * 0.07f, Qn.Gold, f * seg(p, 0.25f, 0.35f), a.t)
            qIcon("house", Offset(w * 0.3f, h * 0.68f), w * 0.18f, Qn.Parch, f * seg(p, 0.45f, 0.55f), a.t)
            moon12(Offset(w * 0.15f, h * 0.2f), w * 0.03f, f * seg(p, 0.45f, 0.55f))
            figure(Offset(w * 0.44f, h * 0.84f), h * 0.15f, V153.Enemy, f * seg(p, 0.55f, 0.65f), lean = 0.3f)
            tagAt(a.tag("htsariqa3", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ht-zina ═════════════
internal fun DrawScope.htzinaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htzina", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) {
                figure(Offset(w * (0.2f + 0.2f * k), h * 0.84f), h * 0.15f, Qn.Person, f * seg(p, 0.05f + 0.08f * k, 0.12f + 0.08f * k))
                qIcon("eye", Offset(w * (0.2f + 0.2f * k), h * 0.56f), w * 0.05f, Qn.Parch, f * seg(p, 0.05f + 0.08f * k, 0.12f + 0.08f * k), a.t)
            }
            tagAt(a.tag("htzina0", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htzina0", 0, 1), Offset(w * 0.5f, h * 0.4f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.5f, h * 0.36f), w * 0.013f, f, a.t, nameAt = Offset(w * 0.5f, h * 0.24f))
            row131(a, "htzina1", 3, h * 0.6f, p, f, from = 0.1f, step = 0.22f, ink = ArtInk.Gold)
            figure(Offset(w * 0.5f, h * 0.9f), h * 0.12f, Qn.Person, f * seg(p, 0.5f, 0.6f))
            mercy153(Offset(w * 0.5f, h * 0.9f), f * seg(p, 0.6f, 0.75f), a.t)
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.5f, h * 0.36f), w * 0.013f, f, a.t, nameAt = Offset(w * 0.5f, h * 0.24f))
            val back = seg(p, 0.25f, 0.5f)
            figure(Offset(mix(w * 0.65f, w * 0.88f, back), h * 0.84f), h * 0.16f, Qn.Person, f, walk = a.t * 0.6f * back, face = if (back > 0f) 1f else -1f)
            tagAt(a.tag("htzina2", 0, 0), Offset(w * 0.78f, h * 0.56f), f * seg(p, 0.05f, 0.2f))
            woman153(Offset(mix(w * 0.35f, w * 0.12f, seg(p, 0.6f, 0.85f)), h * 0.84f), h * 0.17f, Color(0xFF3C3550), f * seg(p, 0.45f, 0.55f))
            tagAt(a.tag("htzina2", 0, 1), Offset(w * 0.28f, h * 0.56f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            kneel80(Offset(w * 0.5f, h * 0.8f), h * 0.18f, Qn.Person, f)
            dua153(Offset(w * 0.5f, h * 0.56f), w * 0.1f, Qn.Person, f * seg(p, 0.15f, 0.25f), a.t)
            tagAt(a.tag("htzina3", 0, 0), Offset(w * 0.8f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            drawRect(Color(0xFF14102A), Offset(w * 0.3f, h * 0.4f), Size(w * 0.4f, h * 0.46f), alpha = f * seg(p, 0.35f, 0.5f) * 0.4f)
            tagAt(a.tag("htzina3", 0, 1), Offset(w * 0.2f, h * 0.4f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Jade)
            mercy153(Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.55f, 0.75f), a.t)
            tagAt(a.tag("htzina3", 0, 2), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ht-faqr ═════════════
internal fun DrawScope.htfaqrScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htfaqr", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.72f, h * 0.5f), w * 0.013f, f, a.t, nameAt = Offset(w * 0.72f, h * 0.38f))
            val go = seg(p, 0.35f, 0.75f)
            for (k in 0 until 5) coins168(Offset(mix(w * 0.62f, w * (0.1f + 0.08f * k), go), h * 0.8f), 2, w * 0.045f, f)
            for (k in 0 until 4) figure(Offset(w * (0.12f + 0.09f * k), h * 0.86f), h * 0.12f, Qn.Person, f * seg(p, 0.3f, 0.4f), face = 1f)
            tagAt(a.tag("htfaqr0", 0, 0), Offset(w * 0.6f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("htfaqr0", 0, 1), Offset(w * 0.3f, h * 0.5f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.5f, h * 0.62f), w * 0.22f, Qn.Parch, f, a.t)
            drawCircle(Qn.Parch, w * 0.08f, Offset(w * 0.5f, h * 0.36f), alpha = f * 0.6f, style = androidx.compose.ui.graphics.drawscope.Stroke(w * 0.006f))
            tagAt(a.tag("htfaqr1", 0, 0), Offset(w * 0.8f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htfaqr1", 0, 1), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.5f, h * 0.62f), w * 0.2f, Qn.Parch, f, a.t)
            for (k in 0 until 3) {
                qIcon("moon", Offset(w * (0.3f + 0.2f * k), h * 0.24f), w * 0.05f, Qn.GoldLight, f * seg(p, 0.3f + 0.1f * k, 0.38f + 0.1f * k), a.t)
                drawCircle(Color(0xFFC9A46A), w * 0.025f, Offset(w * (0.3f + 0.2f * k), h * 0.84f), alpha = f * seg(p, 0.3f + 0.1f * k, 0.38f + 0.1f * k) * (if (k == 2) 0.2f else 1f))
            }
            tagAt(a.tag("htfaqr2", 0, 0), Offset(w * 0.5f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("htfaqr2", 0, 1), Offset(w * 0.5f, h * 0.94f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF9AA4B0), Offset(w * 0.6f, h * 0.48f), Size(w * 0.14f, h * 0.18f), alpha = f)
            for (k in 0 until 4) drawLine(Color(0xFF6A7480), Offset(w * 0.6f, h * (0.51f + 0.04f * k)), Offset(w * 0.74f, h * (0.51f + 0.04f * k)), w * 0.004f, alpha = f)
            tagAt(a.tag("htfaqr3", 0, 0), Offset(w * 0.67f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            arrow153(Offset(w * 0.58f, h * 0.6f), Offset(w * 0.4f, h * 0.6f), true, seg(p, 0.3f, 0.45f), f)
            sack153(Offset(w * 0.3f, h * 0.62f), w * 0.07f, f * seg(p, 0.4f, 0.5f))
            tagAt(a.tag("htfaqr3", 0, 1), Offset(w * 0.3f, h * 0.84f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ht-zawjat ═════════════
internal fun DrawScope.htzawjatScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htzawjat", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.72f, h * 0.44f), w * 0.013f, f, a.t, nameAt = Offset(w * 0.72f, h * 0.32f))
            tagAt(a.tag("htzawjat0", 0, 0), Offset(w * 0.72f, h * 0.64f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("htzawjat0", 0, 1), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.3f, 0.45f))
            close97(Offset(w * 0.3f, h * 0.44f), w * 0.08f, a, "htzawjat0", 2, 3, f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.7f, h * 0.42f), w * 0.08f, a, "htzawjat1", 0, 3, f * seg(p, 0.02f, 0.15f))
            tagAt(a.tag("htzawjat1", 0, 1), Offset(w * 0.7f, h * 0.66f), f * seg(p, 0.2f, 0.35f))
            for (k in 0 until 3) drawCircle(V153.Sad, w * 0.035f, Offset(w * (0.2f + 0.1f * k), h * 0.5f), alpha = f * seg(p, 0.45f + 0.05f * k, 0.55f + 0.05f * k) * 0.5f)
            tagAt(a.tag("htzawjat1", 0, 2), Offset(w * 0.3f, h * 0.7f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.72f, h * 0.34f), w * 0.08f, a, "htzawjat2", 0, 3, f * seg(p, 0.02f, 0.15f))
            val free = seg(p, 0.3f, 0.6f)
            for (k in 0 until 6) {
                val x = w * (0.12f + 0.08f * k)
                figure(Offset(x, h * 0.84f), h * 0.12f, Qn.Person, f)
                qIcon("chain", Offset(x, h * 0.7f), w * 0.04f, Dim145, f * (1f - free), a.t)
            }
            tagAt(a.tag("htzawjat2", 0, 1), Offset(w * 0.32f, h * 0.5f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Jade)
            mercy153(Offset(w * 0.32f, h * 0.84f), f * seg(p, 0.6f, 0.75f), a.t)
            tagAt(a.tag("htzawjat2", 0, 2), Offset(w * 0.32f, h * 0.36f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("htzawjat3", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            close97(Offset(w * 0.5f, h * 0.4f), w * 0.08f, a, "htzawjat3", 2, 3, f * seg(p, 0.35f, 0.5f))
            for (k in 0 until 5) {
                val x = w * (0.15f + 0.175f * k)
                figure(Offset(x, h * 0.86f), h * 0.12f, Qn.Person, f * seg(p, 0.2f + 0.05f * k, 0.3f + 0.05f * k))
                arrow153(Offset(w * 0.5f, h * 0.48f), Offset(x, h * 0.7f), true, seg(p, 0.5f, 0.7f), f * 0.6f)
            }
            tagAt(a.tag("htzawjat3", 0, 1), Offset(w * 0.8f, h * 0.36f), f * seg(p, 0.3f, 0.45f))
        },
    )
}

// ═════════════ ht-khayriyya ═════════════
internal fun DrawScope.htkhayriyyaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htkhayriyya", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) qIcon("house", Offset(w * (0.2f + 0.14f * k), h * 0.7f), w * 0.1f, Qn.Parch, f * seg(p, 0.05f + 0.06f * k, 0.12f + 0.06f * k), a.t)
            figure(Offset(w * 0.75f, h * 0.84f), h * 0.18f, Qn.Person, f)
            tagAt(a.tag("htkhayriyya0", 0, 0), Offset(w * 0.34f, h * 0.44f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htkhayriyya0", 0, 1), Offset(w * 0.75f, h * 0.44f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.8f, h * 0.84f), h * 0.17f, Qn.Person, f)
            figure(Offset(w * 0.45f, h * 0.84f), h * 0.17f, Dim145, f, face = 1f)
            coins168(Offset(mix(w * 0.42f, w * 0.72f, seg(p, 0.25f, 0.45f)), h * 0.7f), 2, w * 0.04f, f * seg(p, 0.2f, 0.3f))
            tagAt(a.tag("htkhayriyya1", 0, 0), Offset(w * 0.45f, h * 0.44f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htkhayriyya1", 0, 1), Offset(w * 0.75f, h * 0.44f), f * seg(p, 0.25f, 0.4f))
            softGlow(Offset(w * 0.2f, h * 0.36f), w * 0.07f, Qn.GoldLight, f * seg(p, 0.55f, 0.7f))
            tagAt(a.tag("htkhayriyya1", 0, 2), Offset(w * 0.2f, h * 0.2f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.75f, h * 0.84f), h * 0.18f, Qn.Person, f)
            qIcon("heart", Offset(w * 0.75f, h * 0.52f), w * 0.06f, Qn.Rose, f * seg(p, 0.1f, 0.2f), a.t)
            tagAt(a.tag("htkhayriyya2", 0, 0), Offset(w * 0.75f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            drawRect(Qn.Parch, Offset(w * 0.2f, h * 0.5f), Size(w * 0.2f, h * 0.26f), alpha = f * seg(p, 0.35f, 0.45f))
            qIcon("cross", Offset(w * 0.3f, h * 0.63f), w * 0.1f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("htkhayriyya2", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.7f, h * 0.84f), h * 0.17f, Dim145, f)
            bowl76(Offset(w * 0.55f, h * 0.8f), w * 0.07f, Qn.Parch, f)
            for (k in 0 until 3) figure(Offset(w * (0.18f + 0.08f * k), h * 0.86f), h * 0.12f, Qn.Person, f * seg(p, 0.15f, 0.25f), face = 1f)
            tagAt(a.tag("htkhayriyya3", 0, 0), Offset(w * 0.7f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htkhayriyya3", 0, 1), Offset(w * 0.3f, h * 0.5f), f * seg(p, 0.2f, 0.35f))
            tagAt(a.tag("htkhayriyya3", 0, 2), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
            qIcon("cross", Offset(w * 0.5f, h * 0.3f), w * 0.05f, Qn.Rose, f * seg(p, 0.7f, 0.8f) * 0.7f, a.t)
        },
    )
}

// ═════════════ ht-akhlaq ═════════════
internal fun DrawScope.htakhlaqScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htakhlaq", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("scale", Offset(w * 0.5f, h * 0.5f), w * 0.16f, Qn.Parch, f, a.t)
            val tilt = kotlin.math.sin(a.t * 2f) * 0.5f
            tagAt(a.tag("htakhlaq0", 0, 0), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            for (k in 0 until 2) figure(Offset(w * (0.2f + 0.6f * k), h * (0.84f + 0.02f * tilt * (if (k == 0) 1f else -1f))), h * 0.15f, Dim145, f * seg(p, 0.3f, 0.4f), face = if (k == 0) 1f else -1f)
            tagAt(a.tag("htakhlaq0", 0, 1), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.35f, 0.5f))
        },
        { p, f ->
            veil131(f)
            lawBook153(Offset(w * 0.7f, h * 0.48f), w * 0.14f, f)
            tagAt(a.tag("htakhlaq1", 0, 0), Offset(w * 0.7f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            figure(Offset(w * 0.3f, h * 0.84f), h * 0.17f, Dim145, f, face = 1f)
            speech153(Offset(w * 0.38f, h * 0.62f), w * 0.04f, V153.Wave, f * seg(p, 0.35f, 0.45f), a.t, 1f)
            tagAt(a.tag("htakhlaq1", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
            qIcon("cross", Offset(w * 0.7f, h * 0.48f), w * 0.12f, Qn.Rose, f * seg(p, 0.65f, 0.75f) * 0.7f, a.t)
        },
        { p, f ->
            veil131(f)
            qIcon("scale", Offset(w * 0.5f, h * 0.5f), w * 0.18f, Qn.Gold, f, a.t)
            softGlow(Offset(w * 0.5f, h * 0.5f), w * 0.2f, Qn.GoldLight, f * seg(p, 0.4f, 0.55f) * 0.4f)
            tagAt(a.tag("htakhlaq2", 0, 0), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("htakhlaq2", 0, 1), Offset(w * 0.5f, h * 0.82f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.84f), h * 0.18f, Qn.Person, f, arms = 0.5f * seg(p, 0.2f, 0.3f))
            val run = seg(p, 0.1f, 0.4f)
            figure(Offset(mix(w * 0.6f, w * 0.15f, run), h * 0.84f), h * 0.15f, Dim145, f, walk = a.t * run)
            drawRect(Color(0xFF2A2A30), Offset(mix(w * 0.58f, w * 0.13f, run), h * 0.66f), Size(w * 0.03f, h * 0.05f), alpha = f)
            tagAt(a.tag("htakhlaq3", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            mood153(Offset(w * 0.72f, h * 0.66f), w * 0.08f, 2, f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("htakhlaq3", 0, 1), Offset(w * 0.72f, h * 0.44f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
            qIcon("cross", Offset(w * 0.72f, h * 0.44f), w * 0.14f, Qn.Rose, f * seg(p, 0.7f, 0.8f) * 0.7f, a.t)
        },
    )
}
