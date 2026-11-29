package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 158 (2026-11-29): the last occasions of revelation in al-Wadi'i's OCR, al-Dukhan to al-Fath: the smoke of the
 * famine, the rain asked for Mudar, cursing time, 'Abdullah ibn Salam in the synagogue, the jinn at Batn Nakhla, and
 * «is it a victory?». Kit 153 vocabulary only: the jinn are never drawn as bodies, only as faint unseen lights that
 * listen; the Prophet ﷺ only his named light; companions roundels; time as the day and night cycle.
 */

private fun DrawScope.haze158(alpha: Float, t: Float) {
    if (alpha <= 0.01f) return
    val w = size.width
    val h = size.height
    for (k in 0 until 6) {
        val x = w * ((0.1f + 0.18f * k + 0.03f * t) % 1.1f)
        softGlow(Offset(x, h * (0.3f + 0.05f * (k % 3))), w * 0.22f, Color(0xFF8A8478), 0.45f * alpha)
    }
}

// ═════════════ as-dukhan: like smoke ═════════════
internal fun DrawScope.asdukhanScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "asdukhan", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            crowd145(w * 0.26f, h * 0.88f, 5, h * 0.14f, f)
            qIcon("cross", Offset(w * 0.26f, h * 0.56f), w * 0.06f, Qn.Rose, f * seg(p, 0.1f, 0.25f), a.t)
            tagAt(a.tag("asdukhan0", 0, 0), Offset(w * 0.26f, h * 0.36f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Ember)
            val light = Offset(w * 0.74f, h * 0.48f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            dua153(Offset(w * 0.74f, h * 0.6f), w * 0.06f, Qn.GoldLight, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("asdukhan0", 0, 1), Offset(w * 0.74f, h * 0.84f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            drawRect(Color(0xFF6A5A42), Offset.Zero, size, alpha = f)
            for (k in 0 until 5) drawLine(Color(0xFF4A3A28), Offset(w * (0.1f + 0.2f * k), h * 0.9f), Offset(w * (0.16f + 0.2f * k), h * 0.78f), w * 0.004f, alpha = f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("asdukhan1", 0, 0), Offset(w * 0.78f, h * 0.7f), f * seg(p, 0.05f, 0.2f))
            figure(Offset(w * 0.5f, h * 0.88f), h * 0.2f, Qn.Person, f, lean = 0.3f * (1f - seg(p, 0.45f, 0.6f)))
            haze158(f * seg(p, 0.45f, 0.75f), a.t)
            tagAt(a.tag("asdukhan1", 0, 1), Offset(w * 0.24f, h * 0.7f), f * seg(p, 0.25f, 0.4f), ink = ArtInk.Ember)
            tagAt(a.tag("asdukhan1", 0, 2), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("asdukhan2", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
            qIcon("book", Offset(w * 0.5f, h * 0.48f), w * 0.12f, Qn.Gold, f * seg(p, 0.05f, 0.2f), a.t)
            tagAt(a.tag("asdukhan2", 0, 1), Offset(w * 0.5f, h * 0.7f), f * seg(p, 0.05f, 0.2f))
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.68f, h * 0.86f), h * 0.2f, Qn.Person, f)
            speech153(Offset(w * 0.58f, h * 0.6f), w * 0.04f, V153.Wave, f * seg(p, 0.05f, 0.15f) * (1f - seg(p, 0.3f, 0.4f)), a.t, -1f)
            figure(Offset(w * 0.32f, h * 0.86f), h * 0.2f, Qn.Person, f, face = 1f)
            speech153(Offset(w * 0.42f, h * 0.6f), w * 0.04f, V153.Wave, f * seg(p, 0.35f, 0.45f), a.t, 1f)
            tagAt(a.tag("asdukhan3", 0, 0), Offset(w * 0.32f, h * 0.36f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
            qIcon("cross", Offset(w * 0.72f, h * 0.4f), w * 0.05f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("asdukhan3", 0, 1), Offset(w * 0.72f, h * 0.24f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ as-istisqa: «ask Allah for rain for Mudar» ═════════════
internal fun DrawScope.asistisqaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "asistisqa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            tagAt(a.tag("asistisqa0", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
            figure(Offset(w * 0.3f, h * 0.86f), h * 0.2f, Dim145, f, face = 1f)
            speech153(Offset(w * 0.4f, h * 0.62f), w * 0.05f, V153.Wave, f * seg(p, 0.05f, 0.15f), a.t, 1f)
            val light = Offset(w * 0.72f, h * 0.48f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            drawRect(Color(0xFF6A5A42), Offset(0f, h * 0.9f), Size(w, h * 0.1f), alpha = f)
            tagAt(a.tag("asistisqa0", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.72f, h * 0.6f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, h * 0.12f))
            tagAt(a.tag("asistisqa1", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            dua153(Offset(w * 0.72f, h * 0.56f), w * 0.06f, Qn.GoldLight, f * seg(p, 0.25f, 0.4f), a.t)
            val rain = seg(p, 0.45f, 0.6f)
            qIcon("cloud", Offset(w * 0.3f, h * 0.2f), w * 0.16f, Color(0xFFB8C4D4), f * rain, a.t)
            for (k in 0 until 10) {
                val ph = (a.t * 1.2f + k * 0.1f) % 1f
                val x = w * (0.18f + 0.025f * k)
                drawLine(Color(0xFF8AB4E0), Offset(x, h * (0.3f + 0.5f * ph)), Offset(x - w * 0.006f, h * (0.34f + 0.5f * ph)), w * 0.004f, alpha = f * rain)
            }
            tagAt(a.tag("asistisqa1", 0, 1), Offset(w * 0.3f, h * 0.88f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
            tagAt(a.tag("asistisqa1", 0, 2), Offset(w * 0.5f, h * 0.06f) + Offset(0f, h * 0.04f), f * seg(p, 0.75f, 0.9f), ink = ArtInk.Ember)
        },
        { p, f ->
            val back = seg(p, 0.3f, 0.6f)
            drawRect(lerpColor(Color(0xFF2E4A34), Color(0xFF14102A), back), Offset.Zero, size, alpha = f)
            crowd145(w * 0.5f, h * 0.88f, 6, h * 0.14f, f, gap = 0.1f)
            tagAt(a.tag("asistisqa2", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            qIcon("cross", Offset(w * 0.5f, h * 0.56f), w * 0.06f, Qn.Rose, f * seg(p, 0.3f, 0.45f), a.t)
            tagAt(a.tag("asistisqa2", 0, 1), Offset(w * 0.5f, h * 0.44f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
            tagAt(a.tag("asistisqa2", 0, 2), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val turn = seg(p, 0.3f, 0.6f)
            val cx = w * 0.5f
            drawArc(Color(0xFF6A5A42), 0f, 360f, false, Offset(cx - w * 0.2f, h * 0.3f), Size(w * 0.4f, w * 0.4f), alpha = f * 0.4f, style = Stroke(w * 0.01f))
            crowd145(cx, h * 0.88f, 4, h * 0.14f, f, lean = 0.12f * (1f - turn))
            dua153(Offset(cx, h * 0.62f), w * 0.05f, Qn.GoldLight, f * seg(p, 0.05f, 0.2f) * (1f - turn), a.t)
            tagAt(a.tag("asistisqa3", 0, 0), Offset(w * 0.78f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("asistisqa3", 0, 1), Offset(w * 0.22f, h * 0.24f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ as-dahr: «and I am time» ═════════════
internal fun DrawScope.asdahrScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "asdahr", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val cyc = (a.t * 0.15f) % 1f
            qIcon("sun", Offset(w * (0.2f + 0.6f * cyc), h * 0.2f), w * 0.06f, Qn.Gold, f * (if (cyc < 0.5f) 1f else 0.2f), a.t)
            qIcon("moon", Offset(w * (0.8f - 0.6f * cyc), h * 0.2f), w * 0.06f, Qn.GoldLight, f * (if (cyc >= 0.5f) 1f else 0.2f), a.t)
            crowd145(w * 0.5f, h * 0.88f, 5, h * 0.14f, f * seg(p, 0.05f, 0.2f))
            speech153(Offset(w * 0.5f, h * 0.6f), w * 0.05f, V153.Wave, f * seg(p, 0.3f, 0.4f), a.t, -1f)
            tagAt(a.tag("asdahr0", 0, 0), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("asdahr0", 0, 1), Offset(w * 0.5f, h * 0.48f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            crowd145(w * 0.5f, h * 0.88f, 5, h * 0.14f, f)
            for (k in 0 until 3) speech153(Offset(w * (0.36f + 0.14f * k), h * 0.62f), w * 0.03f, Qn.Rose, f * seg(p, 0.05f, 0.15f), a.t + k, -1f)
            qIcon("hourglass", Offset(w * 0.5f, h * 0.44f), w * 0.08f, Qn.GoldLight, f * seg(p, 0.1f, 0.25f), a.t)
            qIcon("cross", Offset(w * 0.5f, h * 0.44f), w * 0.1f, Qn.Rose, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("asdahr1", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
            tagAt(a.tag("asdahr1", 0, 1), Offset(w * 0.5f, h * 0.28f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Ember)
        },
        { p, f ->
            val cyc = seg(p, 0.1f, 0.9f)
            drawRect(lerpColor(Color(0xFF6FA0C8), Color(0xFF14102A), kotlin.math.abs(kotlin.math.sin(cyc * 3.1416f * 2f))), Offset.Zero, size, alpha = f)
            qIcon("sun", Offset(w * (0.15f + 0.7f * cyc), h * (0.5f - 0.3f * kotlin.math.sin(cyc * 3.1416f))), w * 0.08f, Qn.Gold, f, a.t)
            tagAt(a.tag("asdahr2", 0, 0), Offset(w * 0.5f, h * 0.12f), f * seg(p, 0.02f, 0.15f), ink = ArtInk.Gold)
            tagAt(a.tag("asdahr2", 0, 1), Offset(w * 0.5f, h * 0.76f), f * seg(p, 0.25f, 0.4f), ink = ArtInk.Gold)
            tagAt(a.tag("asdahr2", 0, 2), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.86f), h * 0.2f, Qn.Person, f)
            speech153(Offset(w * 0.62f, h * 0.6f), w * 0.04f, Qn.Rose, f * seg(p, 0.05f, 0.15f), a.t, -1f)
            qIcon("cross", Offset(w * 0.72f, h * 0.36f), w * 0.06f, Qn.Rose, f * seg(p, 0.15f, 0.3f), a.t)
            tagAt(a.tag("asdahr3", 0, 0), Offset(w * 0.72f, h * 0.22f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            qIcon("sun", Offset(w * 0.28f, h * 0.44f), w * 0.08f, Qn.Ember, f * seg(p, 0.45f, 0.6f), a.t)
            figure(Offset(w * 0.28f, h * 0.86f), h * 0.2f, Qn.Person, f * seg(p, 0.45f, 0.6f), face = 1f)
            qIcon("check", Offset(w * 0.28f, h * 0.24f), w * 0.05f, Qn.Leaf, f * seg(p, 0.6f, 0.75f), a.t)
            tagAt(a.tag("asdahr3", 0, 1), Offset(w * 0.4f, h * 0.62f), f * seg(p, 0.5f, 0.65f))
            tagAt(a.tag("asdahr3", 0, 2), Offset(w * 0.28f, h * 0.14f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ as-ibnsalam: «I am al-Hashir and al-'Aqib» ═════════════
internal fun DrawScope.asibnsalamScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "asibnsalam", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            tagAt(a.tag("asibnsalam0", 0, 0), Offset(w * 0.5f, h * 0.12f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
            drawRect(Color(0xFF4A4050), Offset(w * 0.08f, h * 0.3f), Size(w * 0.84f, h * 0.6f), alpha = f)
            tagAt(a.tag("asibnsalam0", 0, 1), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            crowd145(w * 0.36f, h * 0.88f, 6, h * 0.14f, f * seg(p, 0.1f, 0.25f), gap = 0.06f)
            val light = Offset(w * 0.78f, h * 0.6f)
            sirajMunir(light, w * 0.012f, f * seg(p, 0.2f, 0.35f), a.t, nameAt = light + Offset(0f, -h * 0.12f))
            dots145(12, w * 0.36f, h * 0.48f, 6, Qn.GoldLight, p, f, from = 0.6f)
            tagAt(a.tag("asibnsalam0", 0, 2), Offset(w * 0.36f, h * 0.62f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF4A4050), Offset(w * 0.08f, h * 0.3f), Size(w * 0.84f, h * 0.6f), alpha = f)
            crowd145(w * 0.36f, h * 0.88f, 6, h * 0.14f, f, gap = 0.06f)
            for (k in 0 until 3) qIcon("cross", Offset(w * (0.24f + 0.12f * k), h * 0.5f), w * 0.04f, Dim145, f * seg(p, 0.05f + 0.1f * k, 0.12f + 0.1f * k), a.t)
            tagAt(a.tag("asibnsalam1", 0, 0), Offset(w * 0.36f, h * 0.38f), f * seg(p, 0.05f, 0.2f))
            val light = Offset(w * 0.78f, h * 0.6f)
            sirajMunir(light, w * 0.014f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            speech153(Offset(w * 0.68f, h * 0.6f), w * 0.06f, V153.Wave, f * seg(p, 0.45f, 0.55f), a.t, -1f)
            tagAt(a.tag("asibnsalam1", 0, 1), Offset(w * 0.86f, h * 0.84f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
            tagAt(a.tag("asibnsalam1", 0, 2), Offset(w * 0.64f, h * 0.84f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("asibnsalam2", 0, 0), Offset(w * 0.5f, h * 0.12f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Gold)
            plain97(Offset(w * 0.5f, h * 0.36f), w * 0.08f, a, "asibnsalam2", 1, f * seg(p, 0.02f, 0.15f))
            qIcon("book", Offset(w * 0.5f, h * 0.58f), w * 0.1f, Qn.Parch, f * seg(p, 0.2f, 0.35f), a.t)
            tagAt(a.tag("asibnsalam2", 0, 2), Offset(w * 0.5f, h * 0.72f), f * seg(p, 0.2f, 0.35f))
            crowd145(w * 0.22f, h * 0.9f, 4, h * 0.12f, f * seg(p, 0.5f, 0.6f))
            for (k in 0 until 2) speech153(Offset(w * (0.26f + 0.08f * k), h * 0.7f), w * 0.03f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t + k, 1f)
            tagAt(a.tag("asibnsalam2", 0, 3), Offset(w * 0.2f, h * 0.56f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.72f, h * 0.36f), w * 0.07f, a, "asibnsalam2", 1, f * seg(p, 0.02f, 0.15f))
            qIcon("check", Offset(w * 0.72f, h * 0.56f), w * 0.05f, Qn.Leaf, f * seg(p, 0.05f, 0.2f), a.t)
            tagAt(a.tag("asibnsalam3", 0, 0), Offset(w * 0.72f, h * 0.72f), f * seg(p, 0.05f, 0.2f))
            crowd145(w * 0.3f, h * 0.88f, 4, h * 0.14f, f * seg(p, 0.4f, 0.55f))
            plain97(Offset(w * 0.3f, h * 0.48f), w * 0.06f, a, "asibnsalam2", 1, f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("asibnsalam3", 0, 1), Offset(w * 0.3f, h * 0.24f), f * seg(p, 0.5f, 0.65f))
        },
    )
}

// ═════════════ as-jinn: «they said: hush» ═════════════
internal fun DrawScope.asjinnScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun unseen(f: Float, q: Float, still: Float) {
        for (k in 0 until 9) {
            val c = Offset(w * (0.12f + 0.06f * k), h * (0.5f + 0.08f * kotlin.math.sin(k * 1.7f + a.t * (1f - still))))
            if (k / 9f > q) break
            softGlow(c, w * 0.025f, Color(0xFFB8C8D8), 0.6f * f)
        }
    }
    film98(a, "asjinn", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) qIcon("tree", Offset(w * (0.6f + 0.13f * k), h * 0.7f), w * 0.1f, Color(0xFF3A5A40), f, a.t)
            plain97(Offset(w * 0.22f, h * 0.24f), w * 0.06f, a, "asjinn0", 0, f * seg(p, 0.02f, 0.15f))
            val light = Offset(w * 0.72f, h * 0.5f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            speech153(Offset(w * 0.62f, h * 0.5f), w * 0.06f, V153.Wave, f * seg(p, 0.3f, 0.4f), a.t, -1f)
            tagAt(a.tag("asjinn0", 0, 1), Offset(w * 0.72f, h * 0.88f), f * seg(p, 0.3f, 0.45f))
        },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.78f, h * 0.5f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            speech153(Offset(w * 0.68f, h * 0.5f), w * 0.06f, V153.Wave, f, a.t, -1f)
            unseen(f, seg(p, 0.05f, 0.4f), seg(p, 0.4f, 0.5f))
            tagAt(a.tag("asjinn1", 0, 0), Offset(w * 0.36f, h * 0.24f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Gold)
            tagAt(a.tag("asjinn1", 0, 1), Offset(w * 0.36f, h * 0.74f), f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("asjinn1", 0, 2), Offset(w * 0.36f, h * 0.88f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            revelation153(Offset(w * 0.72f, h * 0.5f), f * seg(p, 0.02f, 0.2f), a.t)
            qIcon("scroll", Offset(w * 0.72f, h * 0.5f), w * 0.1f, Qn.Parch, f * seg(p, 0.05f, 0.2f), a.t)
            tagAt(a.tag("asjinn2", 0, 0), Offset(w * 0.72f, h * 0.74f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
            val go = seg(p, 0.4f, 0.95f)
            for (k in 0 until 9) softGlow(Offset(mix(w * 0.4f, w * -0.05f, go) + k * w * 0.025f, h * (0.5f + 0.04f * (k % 3))), w * 0.02f, Color(0xFFB8C8D8), 0.6f * f)
            tagAt(a.tag("asjinn2", 0, 1), Offset(w * 0.22f, h * 0.3f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) drawCircle(Qn.GoldLight, w * 0.02f, Offset(w * 0.72f, h * (0.22f + 0.12f * k)), alpha = f * seg(p, 0.05f, 0.2f), style = Stroke(w * 0.006f))
            tagAt(a.tag("asjinn3", 0, 0), Offset(w * 0.72f, h * 0.8f), f * seg(p, 0.05f, 0.2f))
            for (c in 0 until 4) for (k in 0 until 3) drawCircle(Qn.GoldLight, w * 0.016f, Offset(w * (0.18f + 0.07f * c), h * (0.3f + 0.12f * k)), alpha = f * seg(p, 0.3f, 0.45f), style = Stroke(w * 0.005f))
            tagAt(a.tag("asjinn3", 0, 1), Offset(w * 0.28f, h * 0.7f), f * seg(p, 0.3f, 0.45f))
            seal153(Offset(w * 0.28f, h * 0.84f), w * 0.04f, 2, f * seg(p, 0.55f, 0.7f))
            tagAt(a.tag("asjinn3", 0, 2), Offset(w * 0.5f, h * 0.12f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ as-fath: «is it a victory?» ═════════════
internal fun DrawScope.asfathScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "asfath", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.3f, h * 0.44f), w * 0.08f, a, "asfath0", 0, 1, f * seg(p, 0.02f, 0.15f))
            mood153(Offset(w * 0.3f, h * 0.44f), w * 0.12f, 2, 0.6f * f * seg(p, 0.2f, 0.4f))
            speech153(Offset(w * 0.42f, h * 0.44f), w * 0.05f, V153.Wave, f * seg(p, 0.15f, 0.25f), a.t, 1f)
            val light = Offset(w * 0.74f, h * 0.48f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            tagAt(a.tag("asfath0", 0, 1), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("asfath0", 0, 2), Offset(w * 0.3f, h * 0.7f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("asfath1", 0, 0), Offset(w * 0.5f, h * 0.12f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
            val light = Offset(w * 0.68f, h * 0.48f)
            sirajMunir(light, w * 0.014f, f, a.t, nameAt = light + Offset(0f, h * 0.12f))
            speech153(Offset(w * 0.58f, h * 0.48f), w * 0.06f, V153.Wave, f * seg(p, 0.05f, 0.15f), a.t, -1f)
            tagAt(a.tag("asfath1", 0, 1), Offset(w * 0.68f, h * 0.28f), f * seg(p, 0.05f, 0.2f))
            close97(Offset(w * 0.28f, h * 0.48f), w * 0.07f, a, "asfath0", 0, 1, f)
        },
        { p, f ->
            veil131(f)
            revelation153(Offset(w * 0.5f, h * 0.5f), f * seg(p, 0.02f, 0.2f), a.t)
            qIcon("scroll", Offset(w * 0.5f, h * 0.5f), w * 0.11f, Qn.Gold, f * seg(p, 0.05f, 0.2f), a.t)
            close97(Offset(w * 0.24f, h * 0.5f), w * 0.07f, a, "asfath0", 0, 1, f)
            speech153(Offset(w * 0.34f, h * 0.5f), w * 0.04f, V153.Wave, f * seg(p, 0.3f, 0.4f), a.t, 1f)
            tagAt(a.tag("asfath2", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.3f, 0.45f))
            mood153(Offset(w * 0.24f, h * 0.5f), w * 0.12f, 1, f * seg(p, 0.6f, 0.8f))
            tagAt(a.tag("asfath2", 0, 1), Offset(w * 0.24f, h * 0.76f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Gold)
        },
        { p, f ->
            battleMap153(f)
            val win = seg(p, 0.35f, 0.8f)
            army153(Offset(w * 0.5f, h * 0.7f), w * mix(0.16f, 0.3f, win), true, f)
            army153(Offset(w * 0.5f, h * 0.3f), w * 0.16f, false, f * (1f - win))
            arrow153(Offset(w * 0.5f, h * 0.62f), Offset(w * 0.5f, h * 0.38f), true, win, f)
            tagAt(a.tag("asfath3", 0, 0), Offset(w * 0.2f, h * 0.5f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("asfath3", 0, 1), Offset(w * 0.8f, h * 0.5f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
            tagAt(a.tag("asfath3", 0, 2), Offset(w * 0.5f, h * 0.9f), f * seg(p, 0.75f, 0.9f))
        },
    )
}
