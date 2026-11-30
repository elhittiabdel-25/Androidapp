package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 169 (2026-11-30): «الرد على أشهر شبهات الملحدين» of Dr Haitham Talaat, part 5: the angel over the clouds, the
 * muddy spring, the sun's prostration, the Ka'ba claim, delayed dua, Paradise and Hell. Kit 153 vocabulary only:
 * angels only a cool light; the Throne never drawn; Hell only flames along the bottom; prophets never drawn;
 * companions roundels; Allah never drawn.
 */

// ═════════════ ht-sahab ═════════════
internal fun DrawScope.htsahabScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htsahab", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) cloud38(Offset(w * (0.25f + 0.25f * k), h * 0.3f), w * 0.08f, Color(0xFF6C7788), f)
            angel98(Offset(w * 0.5f, h * 0.18f), w * 0.04f, f * seg(p, 0.2f, 0.35f))
            tagAt(a.tag("htsahab0", 0, 0), Offset(w * 0.5f, h * 0.5f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Gold)
            rain12(w * 0.15f, w * 0.85f, h * 0.38f, h * 0.8f, a.t, Color(0xFFBFE6FF), f * seg(p, 0.4f, 0.55f))
            tagAt(a.tag("htsahab0", 0, 1), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            cloud38(Offset(w * 0.5f, h * 0.28f), w * 0.12f, Color(0xFF6C7788), f)
            val flash = if (((a.t * 2f) % 1f) < 0.1f) 1f else 0f
            softGlow(Offset(w * 0.5f, h * 0.4f), w * 0.2f, Qn.GoldLight, f * flash * 0.6f)
            tagAt(a.tag("htsahab1", 0, 0), Offset(w * 0.28f, h * 0.62f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htsahab1", 0, 1), Offset(w * 0.72f, h * 0.62f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) {
                val y = h * (0.78f - 0.14f * k)
                drawCircle(Qn.Parch, w * 0.025f, Offset(w * 0.5f, y), alpha = f * seg(p, 0.05f + 0.1f * k, 0.12f + 0.1f * k))
                if (k > 0) drawLine(Qn.Parch, Offset(w * 0.5f, y + h * 0.03f), Offset(w * 0.5f, y + h * 0.11f), w * 0.004f, alpha = f * seg(p, 0.05f + 0.1f * k, 0.12f + 0.1f * k))
            }
            tagAt(a.tag("htsahab2", 0, 0), Offset(w * 0.25f, h * 0.6f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htsahab2", 0, 1), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF2A2A30), Offset(w * 0.18f, h * 0.5f), Size(w * 0.12f, h * 0.22f), alpha = f)
            drawRect(Color(0xFF8FC1E3), Offset(w * 0.19f, h * 0.52f), Size(w * 0.1f, h * 0.17f), alpha = f * 0.6f)
            for (k in 0 until 3) drawArc(Qn.Parch, 200f, 140f, false, Offset(w * (0.42f - 0.05f * k), h * (0.46f - 0.04f * k)), Size(w * (0.1f + 0.1f * k), h * (0.1f + 0.08f * k)), alpha = f * seg(p, 0.1f + 0.1f * k, 0.2f + 0.1f * k), style = Stroke(w * 0.006f))
            tagAt(a.tag("htsahab3", 0, 0), Offset(w * 0.3f, h * 0.84f), f * seg(p, 0.05f, 0.2f))
            figure(Offset(w * 0.78f, h * 0.84f), h * 0.18f, Qn.Person, f * seg(p, 0.45f, 0.55f), arms = 0.4f)
            tagAt(a.tag("htsahab3", 0, 1), Offset(w * 0.75f, h * 0.4f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ht-hamia ═════════════
internal fun DrawScope.hthamiaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "hthamia", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF3A2E24), Offset(0f, h * 0.7f), Size(w, h * 0.3f), alpha = f)
            drawOval(Color(0xFF2A2420), Offset(w * 0.1f, h * 0.68f), Size(w * 0.5f, h * 0.08f), alpha = f)
            val down = seg(p, 0.2f, 0.8f)
            drawCircle(Qn.Ember, w * 0.06f, Offset(w * 0.35f, mix(h * 0.5f, h * 0.72f, down)), alpha = f * (1f - 0.5f * down))
            tagAt(a.tag("hthamia0", 0, 0), Offset(w * 0.75f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("hthamia0", 0, 1), Offset(w * 0.35f, h * 0.88f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            veil131(f)
            qIcon("mountain", Offset(w * 0.4f, h * 0.68f), w * 0.3f, Color(0xFF4A3A2A), f, a.t)
            val down = seg(p, 0.2f, 0.7f)
            drawCircle(Qn.Ember, w * 0.05f, Offset(w * 0.4f, mix(h * 0.3f, h * 0.6f, down)), alpha = f * (1f - down))
            figure(Offset(w * 0.82f, h * 0.84f), h * 0.18f, Qn.Person, f)
            qIcon("eye", Offset(w * 0.82f, h * 0.58f), w * 0.05f, Qn.Parch, f * seg(p, 0.05f, 0.15f), a.t)
            tagAt(a.tag("hthamia1", 0, 0), Offset(w * 0.82f, h * 0.44f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("hthamia1", 0, 1), Offset(w * 0.4f, h * 0.2f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawCircle(Qn.Ember, w * 0.05f, Offset(w * 0.5f, h * 0.5f), alpha = f)
            drawOval(Qn.Parch, Offset(w * 0.2f, h * 0.34f), Size(w * 0.6f, h * 0.32f), alpha = f * 0.5f, style = Stroke(w * 0.005f))
            val ang = a.t * 1.2f
            drawCircle(Qn.GoldLight, w * 0.02f, Offset(w * 0.5f + kotlin.math.cos(ang) * w * 0.3f, h * 0.5f + kotlin.math.sin(ang) * h * 0.16f), alpha = f)
            tagAt(a.tag("hthamia2", 0, 0), Offset(w * 0.25f, h * 0.2f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("hthamia2", 0, 1), Offset(w * 0.75f, h * 0.2f), f * seg(p, 0.25f, 0.4f), ink = ArtInk.Gold)
            tagAt(a.tag("hthamia2", 0, 2), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF2E6B9A), Offset(0f, h * 0.62f), Size(w, h * 0.12f), alpha = f * 0.8f)
            drawRect(Color(0xFFCBB48A), Offset(0f, h * 0.74f), Size(w, h * 0.26f), alpha = f)
            val down = seg(p, 0.1f, 0.6f)
            drawCircle(Qn.Ember, w * 0.06f, Offset(w * 0.3f, mix(h * 0.4f, h * 0.64f, down)), alpha = f * (1f - 0.6f * down))
            figure(Offset(w * 0.75f, h * 0.88f), h * 0.18f, Qn.Person, f)
            tagAt(a.tag("hthamia3", 0, 0), Offset(w * 0.75f, h * 0.48f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("hthamia3", 0, 1), Offset(w * 0.3f, h * 0.24f), f * seg(p, 0.45f, 0.6f))
        },
    )
}

// ═════════════ ht-sujud ═════════════
internal fun DrawScope.htsujudScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htsujud", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            sun12(Offset(w * 0.5f, h * 0.55f), w * 0.06f, f)
            tagAt(a.tag("htsujud0", 0, 0), Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.05f, 0.2f))
            softGlow(Offset(w * 0.5f, h * 0.1f), w * 0.4f, Qn.GoldLight, f * seg(p, 0.3f, 0.5f) * 0.25f)
            tagAt(a.tag("htsujud0", 0, 1), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            softGlow(Offset(w * 0.5f, 0f), w * 0.7f, Qn.GoldLight, f * 0.2f)
            drawArc(Qn.GoldLight, 180f, 180f, false, Offset(w * 0.05f, h * 0.1f), Size(w * 0.9f, h * 0.8f), alpha = f * 0.3f, style = Stroke(w * 0.006f))
            val ang = 3.4f + 2.6f * ((a.t * 0.15f) % 1f)
            sun12(Offset(w * 0.5f + kotlin.math.cos(ang) * w * 0.3f, h * 0.6f + kotlin.math.sin(ang) * h * 0.25f), w * 0.04f, f)
            tagAt(a.tag("htsujud1", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("htsujud1", 0, 1), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            veil131(f)
            drawOval(Qn.Parch, Offset(w * 0.2f, h * 0.36f), Size(w * 0.6f, h * 0.32f), alpha = f * 0.5f, style = Stroke(w * 0.005f))
            val ang = a.t * 1.2f
            sun12(Offset(w * 0.5f + kotlin.math.cos(ang) * w * 0.3f, h * 0.52f + kotlin.math.sin(ang) * h * 0.16f), w * 0.035f, f)
            tagAt(a.tag("htsujud2", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("htsujud2", 0, 1), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            veil131(f)
            walker153(Offset(mix(w * 0.85f, w * 0.2f, seg(p, 0.05f, 0.9f)), h * 0.84f), h * 0.18f, Qn.Person, f, a.t * 0.7f, -1f)
            speech153(Offset(mix(w * 0.8f, w * 0.15f, seg(p, 0.05f, 0.9f)), h * 0.6f), w * 0.03f, V153.Wave, f * seg(p, 0.1f, 0.2f), a.t, -1f)
            tagAt(a.tag("htsujud3", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
            tagAt(a.tag("htsujud3", 0, 1), Offset(w * 0.5f, h * 0.4f), f * seg(p, 0.35f, 0.5f))
        },
    )
}

// ═════════════ ht-kaba ═════════════
internal fun DrawScope.htkabaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htkaba", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("kaaba", Offset(w * 0.3f, h * 0.6f), w * 0.14f, Qn.Ink, f, a.t)
            tagAt(a.tag("htkaba0", 0, 0), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("htkaba0", 0, 2), Offset(w * 0.3f, h * 0.84f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
            drawCircle(Dim145, w * 0.04f, Offset(w * 0.75f, h * 0.6f), alpha = f * seg(p, 0.35f, 0.45f), style = Stroke(w * 0.006f))
            arrow153(Offset(w * 0.7f, h * 0.6f), Offset(w * 0.38f, h * 0.6f), false, seg(p, 0.45f, 0.6f), f * 0.6f)
            tagAt(a.tag("htkaba0", 0, 1), Offset(w * 0.75f, h * 0.84f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Ember)
            qIcon("cross", Offset(w * 0.55f, h * 0.5f), w * 0.07f, Qn.Rose, f * seg(p, 0.65f, 0.75f), a.t)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) {
                figure(Offset(w * (0.2f + 0.2f * k), h * 0.84f), h * 0.15f, Dim145, f * seg(p, 0.05f + 0.06f * k, 0.12f + 0.06f * k))
                qIcon("book", Offset(w * (0.2f + 0.2f * k), h * 0.58f), w * 0.05f, Qn.Parch, f * seg(p, 0.05f + 0.06f * k, 0.12f + 0.06f * k), a.t)
            }
            tagAt(a.tag("htkaba1", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htkaba1", 0, 1), Offset(w * 0.5f, h * 0.4f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 7) {
                val x = w * (0.9f - 0.13f * k)
                figure(Offset(x, h * 0.84f), h * (0.15f - 0.008f * k), Qn.Person, f * seg(p, 0.05f + 0.06f * k, 0.1f + 0.06f * k))
                if (k < 6) speech153(Offset(x - w * 0.05f, h * 0.68f), w * 0.025f, V153.Wave, f * seg(p, 0.1f + 0.06f * k, 0.15f + 0.06f * k), a.t, -1f)
            }
            tagAt(a.tag("htkaba2", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
            tagAt(a.tag("htkaba2", 0, 1), Offset(w * 0.5f, h * 0.42f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            qIcon("kaaba", Offset(w * 0.5f, h * 0.58f), w * 0.14f, Qn.Ink, f, a.t)
            for (k in 0 until 10) {
                val ang = a.t * 0.6f + k * 0.628f
                figure(Offset(w * 0.5f + kotlin.math.cos(ang) * w * 0.28f, h * 0.74f + kotlin.math.sin(ang) * h * 0.06f), h * 0.1f, Qn.Person, f * seg(p, 0.1f, 0.25f))
            }
            tagAt(a.tag("htkaba3", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("htkaba3", 0, 1), Offset(w * 0.2f, h * 0.36f), f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("htkaba3", 0, 2), Offset(w * 0.8f, h * 0.36f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ ht-dua ═════════════
internal fun DrawScope.htduaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htdua", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            drawArc(Color(0xFF4A3A2A), 180f, 180f, true, Offset(w * 0.15f, h * 0.36f), Size(w * 0.7f, h * 0.9f), alpha = f)
            drawArc(Color(0xFF14102A), 180f, 180f, true, Offset(w * 0.3f, h * 0.56f), Size(w * 0.4f, h * 0.6f), alpha = f)
            val open = (seg(p, 0.2f, 0.35f) + seg(p, 0.4f, 0.55f) + seg(p, 0.6f, 0.75f)) / 3f
            drawCircle(Color(0xFF7A7480), w * 0.12f, Offset(w * 0.5f + w * 0.25f * open, h * 0.78f), alpha = f)
            for (k in 0 until 3) dua153(Offset(w * (0.4f + 0.1f * k), h * 0.7f), w * 0.04f, Qn.Person, f * seg(p, 0.15f + 0.2f * k, 0.25f + 0.2f * k), a.t)
            tagAt(a.tag("htdua0", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htdua0", 0, 1), Offset(w * 0.8f, h * 0.6f), f * seg(p, 0.2f, 0.35f))
            tagAt(a.tag("htdua0", 0, 2), Offset(w * 0.2f, h * 0.6f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.5f, h * 0.84f), h * 0.18f, Qn.Person, f)
            dua153(Offset(w * 0.75f, h * 0.5f), w * 0.1f, Qn.Person, f * seg(p, 0.05f, 0.15f), a.t)
            tagAt(a.tag("htdua1", 0, 0), Offset(w * 0.75f, h * 0.28f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            qIcon("book", Offset(w * 0.25f, h * 0.5f), w * 0.08f, Qn.Parch, f * seg(p, 0.4f, 0.5f), a.t)
            qIcon("hourglass", Offset(w * 0.35f, h * 0.5f), w * 0.06f, Qn.Parch, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("htdua1", 0, 1), Offset(w * 0.28f, h * 0.28f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            dua153(Offset(w * 0.75f, h * 0.5f), w * 0.1f, Qn.Person, f, a.t)
            tagAt(a.tag("htdua2", 0, 0), Offset(w * 0.75f, h * 0.28f), f * seg(p, 0.05f, 0.2f))
            qIcon("crown", Offset(w * 0.28f, h * 0.5f), w * 0.08f, Dim145, f * (1f - seg(p, 0.6f, 0.8f)), a.t)
            tagAt(a.tag("htdua2", 0, 1), Offset(w * 0.28f, h * 0.28f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Ember)
            qIcon("hourglass", Offset(w * 0.5f, h * 0.7f), w * 0.07f, Qn.Parch, f * seg(p, 0.4f, 0.5f), a.t)
            tagAt(a.tag("htdua2", 0, 2), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.8f, h * 0.84f), h * 0.17f, Dim145, f)
            dua153(Offset(w * 0.8f, h * 0.56f), w * 0.06f, Qn.Person, f, a.t)
            tagAt(a.tag("htdua3", 0, 0), Offset(w * 0.8f, h * 0.38f), f * seg(p, 0.05f, 0.2f))
            qIcon("bed", Offset(w * 0.8f, h * 0.92f), w * 0.1f, Dim145, f * seg(p, 0.2f, 0.3f), a.t)
            tagAt(a.tag("htdua3", 0, 1), Offset(w * 0.8f, h * 0.2f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Ember)
            kneel80(Offset(w * 0.3f, h * 0.8f), h * 0.17f, Qn.Person, f * seg(p, 0.45f, 0.55f))
            qIcon("book", Offset(w * 0.4f, h * 0.76f), w * 0.06f, Qn.Parch, f * seg(p, 0.45f, 0.55f), a.t)
            dua153(Offset(w * 0.3f, h * 0.52f), w * 0.06f, Qn.Person, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("htdua3", 0, 2), Offset(w * 0.3f, h * 0.34f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ht-janna ═════════════
internal fun DrawScope.htjannaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htjanna", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            garden153(f * seg(p, 0.1f, 0.3f), a.t)
            qIcon("eye", Offset(w * 0.72f, h * 0.3f), w * 0.06f, Qn.Parch, f, a.t)
            qIcon("ear", Offset(w * 0.28f, h * 0.3f), w * 0.06f, Qn.Parch, f, a.t)
            tagAt(a.tag("htjanna0", 0, 0), Offset(w * 0.72f, h * 0.44f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("htjanna0", 0, 1), Offset(w * 0.28f, h * 0.44f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.72f, h * 0.38f), w * 0.07f, a, "htjanna1", 0, f * seg(p, 0.02f, 0.15f))
            garden153(f * 0.4f, a.t)
            speech153(Offset(w * 0.62f, h * 0.38f), w * 0.04f, V153.Wave, f * seg(p, 0.2f, 0.3f), a.t, -1f)
            tagAt(a.tag("htjanna1", 0, 1), Offset(w * 0.35f, h * 0.38f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            garden153(f * 0.5f, a.t)
            softGlow(Offset(w * 0.5f, h * 0.2f), w * 0.4f, Qn.GoldLight, f * seg(p, 0.1f, 0.4f) * 0.5f)
            tagAt(a.tag("htjanna2", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
            tagAt(a.tag("htjanna2", 0, 1), Offset(w * 0.5f, h * 0.48f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("child", Offset(w * 0.75f, h * 0.76f), w * 0.1f, Qn.Person, f, a.t)
            tagAt(a.tag("htjanna3", 0, 0), Offset(w * 0.75f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            drawCircle(Color(0xFF2E6B9A), w * 0.06f, Offset(w * 0.45f, h * 0.5f), alpha = f * seg(p, 0.2f, 0.3f) * 0.7f)
            val big = seg(p, 0.45f, 0.75f)
            drawRect(Color(0xFF2E6B9A), Offset(0f, mix(h * 1f, h * 0.6f, big)), Size(w * 0.6f, h * 0.4f), alpha = f * big * 0.8f)
            tagAt(a.tag("htjanna3", 0, 1), Offset(w * 0.45f, h * 0.36f), f * seg(p, 0.2f, 0.35f))
            tagAt(a.tag("htjanna3", 0, 2), Offset(w * 0.3f, h * 0.18f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ht-nar ═════════════
internal fun DrawScope.htnarScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htnar", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            flames153(f * seg(p, 0.05f, 0.2f) * 0.8f, a.t)
            tagAt(a.tag("htnar0", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            qIcon("hourglass", Offset(w * 0.5f, h * 0.48f), w * 0.08f, Qn.Parch, f * seg(p, 0.35f, 0.45f), a.t)
            tagAt(a.tag("htnar0", 0, 1), Offset(w * 0.5f, h * 0.64f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            veil131(f)
            qIcon("scale", Offset(w * 0.5f, h * 0.5f), w * 0.2f, Qn.Gold, f, a.t)
            tagAt(a.tag("htnar1", 0, 0), Offset(w * 0.2f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htnar1", 0, 1), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            tagAt(a.tag("htnar1", 0, 2), Offset(w * 0.5f, h * 0.82f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            flames153(f * 0.5f, a.t)
            figure(Offset(w * 0.5f, h * 0.62f), h * 0.15f, Dim145, f, lean = 0.2f)
            tagAt(a.tag("htnar2", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
            tagAt(a.tag("htnar2", 0, 1), Offset(w * 0.5f, h * 0.4f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("hourglass", Offset(w * 0.75f, h * 0.5f), w * 0.07f, Qn.Parch, f, a.t)
            tagAt(a.tag("htnar3", 0, 0), Offset(w * 0.75f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            lawBook153(Offset(w * 0.35f, h * 0.5f), w * 0.12f, f * seg(p, 0.3f, 0.4f))
            tagAt(a.tag("htnar3", 0, 1), Offset(w * 0.35f, h * 0.3f), f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("htnar3", 0, 2), Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
    )
}
