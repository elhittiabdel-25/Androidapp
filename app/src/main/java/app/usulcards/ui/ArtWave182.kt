package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 182 (2026-11-30): «رسول الأميين» of Dr Haitham Talaat, part 3: the false prophet, Abu Lahab and al-Walid, the
 * wish for death, conquests foretold, Amr ibn al-As and Pope Benjamin, the reliability of the hadith. Rows read right
 * to left. Codex: the Prophet ﷺ only as his named light; companions are roundels (Khalid, Amr, Ibn Abbas plain);
 * disbelievers and later people only as names or faceless figures; Allah never drawn.
 */

// ═════════════ ru-kadhib ═════════════
internal fun DrawScope.rukadhibScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "rukadhib", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                val x = w * (0.78f - 0.2f * k)
                drawCircle(Dim145, w * 0.025f, Offset(x, h * 0.55f), alpha = f * (1f - seg(p, 0.45f + 0.08f * k, 0.6f + 0.08f * k)))
            }
            tagAt(a.tag("rukadhib0", 0, 0), Offset(w * 0.6f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rukadhib0", 0, 1), Offset(w * 0.25f, h * 0.6f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.72f, h * 0.62f), w * 0.14f, Qn.Gold, f, a.t)
            figure(Offset(w * 0.3f, h * 0.88f), h * 0.16f, Dim145, f * (1f - seg(p, 0.5f, 0.75f) * 0.8f))
            tagAt(a.tag("rukadhib1", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("rukadhib1", 0, 1), Offset(w * 0.3f, h * 0.5f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.72f, h * 0.52f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            qIcon("book", Offset(w * 0.3f, h * 0.6f), w * 0.14f, Qn.Gold, f * seg(p, 0.35f, 0.45f), a.t)
            softGlow(Offset(w * 0.3f, h * 0.6f), w * 0.16f, Qn.GoldLight, f * seg(p, 0.4f, 0.6f) * 0.5f)
            tagAt(a.tag("rukadhib2", 0, 0), Offset(w * 0.72f, h * 0.82f), f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("rukadhib2", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.75f, h * 0.88f), h * 0.15f, Dim145, f * (1f - seg(p, 0.15f, 0.35f) * 0.8f))
            for (k in 0 until 6) {
                val an = k * 1.047f
                val r = w * 0.18f * seg(p, 0.4f, 0.8f)
                drawCircle(Qn.GoldLight, w * 0.012f, Offset(w * 0.3f + kotlin.math.cos(an) * r, h * 0.6f + kotlin.math.sin(an) * r), alpha = f * seg(p, 0.4f, 0.5f))
            }
            softGlow(Offset(w * 0.3f, h * 0.6f), w * 0.06f, Qn.GoldLight, f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("rukadhib3", 0, 0), Offset(w * 0.75f, h * 0.56f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("rukadhib3", 0, 1), Offset(w * 0.3f, h * 0.3f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ru-abulahab ═════════════
internal fun DrawScope.ruabulahabScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ruabulahab", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.88f), h * 0.17f, Dim145, f)
            qIcon("hourglass", Offset(w * 0.3f, h * 0.62f), w * 0.14f, Qn.Parch, f * seg(p, 0.35f, 0.45f), a.t)
            tagAt(a.tag("ruabulahab0", 0, 0), Offset(w * 0.72f, h * 0.52f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ruabulahab0", 0, 1), Offset(w * 0.3f, h * 0.38f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.88f), h * 0.17f, Dim145, f)
            qIcon("speech", Offset(w * 0.6f, h * 0.55f), w * 0.1f, Qn.Parch, f * seg(p, 0.1f, 0.2f) * 0.4f, a.t)
            qIcon("cross", Offset(w * 0.6f, h * 0.55f), w * 0.06f, Qn.Rose, f * seg(p, 0.3f, 0.4f), a.t)
            qIcon("scroll", Offset(w * 0.28f, h * 0.62f), w * 0.12f, Qn.Gold, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("ruabulahab1", 0, 0), Offset(w * 0.6f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ruabulahab1", 0, 1), Offset(w * 0.28f, h * 0.4f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.88f), h * 0.17f, Dim145, f)
            tagAt(a.tag("ruabulahab2", 0, 0), Offset(w * 0.72f, h * 0.52f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            plain97(Offset(w * 0.3f, h * 0.55f), w * 0.09f, a, "ruabulahab2", 1, f * seg(p, 0.45f, 0.65f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 7) figure(Offset(w * (0.88f - 0.06f * k), h * 0.88f), h * 0.11f, Dim145, f * seg(p, 0.05f + 0.03f * k, 0.15f + 0.03f * k))
            qIcon("cross", Offset(w * 0.3f, h * 0.7f), w * 0.1f, Qn.Rose, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("ruabulahab3", 0, 0), Offset(w * 0.7f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ruabulahab3", 0, 1), Offset(w * 0.3f, h * 0.5f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ru-tamanni ═════════════
internal fun DrawScope.rutamanniScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "rutamanni", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.72f, h * 0.62f), w * 0.14f, Qn.Gold, f, a.t)
            for (k in 0 until 4) figure(Offset(w * (0.38f - 0.07f * k), h * 0.88f), h * 0.14f, Dim145, f * seg(p, 0.2f, 0.3f))
            tagAt(a.tag("rutamanni0", 0, 0), Offset(w * 0.28f, h * 0.56f), f * seg(p, 0.15f, 0.3f))
            tagAt(a.tag("rutamanni0", 0, 1), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) figure(Offset(w * (0.62f - 0.08f * k), h * 0.88f), h * 0.14f, Dim145, f)
            qIcon("lock", Offset(w * 0.5f, h * 0.5f), w * 0.1f, Dim145, f * seg(p, 0.3f, 0.4f), a.t)
            tagAt(a.tag("rutamanni1", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("speech", Offset(w * 0.72f, h * 0.6f), w * 0.12f, Qn.Parch, f, a.t)
            qIcon("scale", Offset(w * 0.3f, h * 0.62f), w * 0.18f, Qn.Gold, f * seg(p, 0.4f, 0.5f), a.t)
            tagAt(a.tag("rutamanni2", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rutamanni2", 0, 1), Offset(w * 0.3f, h * 0.38f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.72f, h * 0.55f), w * 0.09f, a, "rutamanni3", 0, f * seg(p, 0.05f, 0.25f))
            qIcon("grave", Offset(w * 0.3f, h * 0.7f), w * 0.14f, Qn.Parch, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("rutamanni3", 0, 1), Offset(w * 0.3f, h * 0.48f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ru-fath ═════════════
internal fun DrawScope.rufathScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun dome(c: Offset, s: Float, color: Color, alpha: Float) {
        drawRect(Qn.Parch, Offset(c.x - s * 0.5f, c.y - s * 0.3f), Size(s, s * 0.3f), alpha = alpha * 0.8f)
        drawArc(color, 180f, 180f, true, Offset(c.x - s * 0.35f, c.y - s * 0.65f), Size(s * 0.7f, s * 0.7f), alpha = alpha)
    }
    film98(a, "rufath", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.75f, h * 0.45f), w * 0.012f, f * (1f - seg(p, 0.4f, 0.6f) * 0.6f), a.t, nameAt = Offset(w * 0.75f, h * 0.33f))
            dome(Offset(w * 0.3f, h * 0.82f), w * 0.22f, Qn.Gold, f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("rufath0", 0, 0), Offset(w * 0.3f, h * 0.5f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
            tagAt(a.tag("rufath0", 0, 1), Offset(w * 0.75f, h * 0.7f), f * seg(p, 0.25f, 0.4f))
        },
        { p, f ->
            veil131(f)
            dome(Offset(w * 0.75f, h * 0.82f), w * 0.2f, Qn.Jade, f * seg(p, 0.05f, 0.15f))
            dome(Offset(w * 0.3f, h * 0.82f), w * 0.2f, Dim145, f * seg(p, 0.2f, 0.3f))
            qIcon("check", Offset(w * 0.75f, h * 0.45f), w * 0.06f, Qn.Jade, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("rufath1", 0, 0), Offset(w * 0.75f, h * 0.58f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rufath1", 0, 1), Offset(w * 0.3f, h * 0.58f), f * seg(p, 0.2f, 0.35f))
            tagAt(a.tag("rufath1", 0, 2), Offset(w * 0.75f, h * 0.3f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
            tagAt(a.tag("rufath1", 0, 3), Offset(w * 0.45f, h * 0.18f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                val x = w * (0.2f + 0.08f * k)
                val path = androidx.compose.ui.graphics.Path().apply { moveTo(x - w * 0.05f, h * 0.86f); lineTo(x, h * (0.74f - 0.03f * k)); lineTo(x + w * 0.05f, h * 0.86f); close() }
                drawPath(path, Color(0xFFC9A46A), alpha = f * 0.8f)
            }
            plain97(Offset(w * 0.72f, h * 0.6f), w * 0.08f, a, "rufath2", 2, f * seg(p, 0.55f, 0.75f))
            tagAt(a.tag("rufath2", 0, 0), Offset(w * 0.26f, h * 0.6f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rufath2", 0, 1), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                val x = w * (0.78f - 0.28f * k)
                dome(Offset(x, h * 0.82f), w * 0.15f, Qn.Jade, f * seg(p, 0.1f + 0.2f * k, 0.2f + 0.2f * k))
                drawCircle(Qn.Gold, w * 0.02f, Offset(x, h * 0.5f), alpha = f * seg(p, 0.1f + 0.2f * k, 0.2f + 0.2f * k))
            }
            tagAt(a.tag("rufath3", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
        },
    )
}

// ═════════════ ru-binyamin ═════════════
internal fun DrawScope.rubinyaminScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "rubinyamin", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.72f, h * 0.62f), w * 0.14f, Qn.Parch, f, a.t)
            for (k in 0 until 3) figure(Offset(w * (0.4f - 0.08f * k), h * 0.88f), h * 0.14f, Dim145, f * seg(p, 0.3f, 0.4f), lean = 0.2f)
            qIcon("chain", Offset(w * 0.3f, h * 0.6f), w * 0.12f, Qn.Rose, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("rubinyamin0", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rubinyamin0", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Ember)
            tagAt(a.tag("rubinyamin0", 0, 2), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFFC9A46A), Offset(0f, h * 0.74f), Size(w, h * 0.26f), alpha = f * 0.7f)
            figure(Offset(mix(w * 0.8f, w * 0.3f, (a.t * 0.05f) % 1f), h * 0.9f), h * 0.15f, Dim145, f, walk = a.t * 2f)
            qIcon("hourglass", Offset(w * 0.25f, h * 0.45f), w * 0.1f, Qn.Parch, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("rubinyamin1", 0, 0), Offset(w * 0.7f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rubinyamin1", 0, 1), Offset(w * 0.25f, h * 0.26f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.78f, h * 0.5f), w * 0.08f, a, "rubinyamin2", 0, f * seg(p, 0.05f, 0.25f))
            qIcon("scroll", Offset(w * 0.55f, h * 0.6f), w * 0.09f, Qn.Gold, f * seg(p, 0.25f, 0.35f), a.t)
            qIcon("house", Offset(w * 0.25f, h * 0.72f), w * 0.2f, Qn.Parch, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("rubinyamin2", 0, 1), Offset(w * 0.55f, h * 0.42f), f * seg(p, 0.25f, 0.4f), ink = ArtInk.Gold)
            tagAt(a.tag("rubinyamin2", 0, 2), Offset(w * 0.25f, h * 0.48f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.5f, h * 0.5f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            for (k in 0 until 5) figure(Offset(w * (0.82f - 0.16f * k), h * 0.88f), h * 0.12f, Qn.Person, f * seg(p, 0.3f + 0.05f * k, 0.4f + 0.05f * k))
            tagAt(a.tag("rubinyamin3", 0, 0), Offset(w * 0.5f, h * 0.68f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ru-sunna ═════════════
internal fun DrawScope.rusunnaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "rusunna", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.88f), h * 0.17f, Dim145, f)
            qIcon("speech", Offset(w * 0.6f, h * 0.52f), w * 0.1f, Qn.Parch, f * seg(p, 0.1f, 0.2f), a.t)
            qIcon("book", Offset(w * 0.3f, h * 0.65f), w * 0.12f, Qn.Gold, f * seg(p, 0.25f, 0.35f), a.t)
            tagAt(a.tag("rusunna0", 0, 0), Offset(w * 0.3f, h * 0.42f), f * seg(p, 0.3f, 0.45f))
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF8A7A5A), Offset(w * 0.62f, h * 0.5f), Size(w * 0.2f, h * 0.3f), alpha = f)
            for (k in 0 until 5) drawLine(Color(0xFF5A4A3A), Offset(w * 0.65f, h * (0.55f + 0.05f * k)), Offset(w * 0.79f, h * (0.55f + 0.05f * k)), w * 0.004f, alpha = f)
            for (k in 0 until 5) drawCircle(Qn.Gold, w * 0.015f, Offset(w * (0.35f - 0.05f * k), h * (0.4f + 0.09f * k)), alpha = f * seg(p, 0.4f + 0.05f * k, 0.5f + 0.05f * k))
            for (k in 0 until 4) drawLine(Qn.Gold, Offset(w * (0.35f - 0.05f * k), h * (0.4f + 0.09f * k)), Offset(w * (0.3f - 0.05f * k), h * (0.49f + 0.09f * k)), w * 0.004f, alpha = f * seg(p, 0.5f, 0.7f))
            tagAt(a.tag("rusunna1", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rusunna1", 0, 1), Offset(w * 0.3f, h * 0.26f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 6) figure(Offset(w * (0.85f - 0.13f * k), h * 0.88f), h * 0.12f, Qn.Person, f)
            for (k in 0 until 5) drawLine(Qn.Gold, Offset(w * (0.85f - 0.13f * k), h * 0.74f), Offset(w * (0.72f - 0.13f * k), h * 0.74f), w * 0.004f, alpha = f * seg(p, 0.1f + 0.08f * k, 0.2f + 0.08f * k))
            tagAt(a.tag("rusunna2", 0, 0), Offset(w * 0.7f, h * 0.45f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("rusunna2", 0, 1), Offset(w * 0.3f, h * 0.45f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                figure(Offset(w * (0.85f - 0.12f * k), h * 0.88f), h * 0.12f, Qn.Person, f)
                if (k < 2) drawLine(Qn.Gold, Offset(w * (0.83f - 0.12f * k), h * 0.76f), Offset(w * (0.75f - 0.12f * k), h * 0.76f), w * 0.004f, alpha = f)
            }
            drawRect(Color(0xFF8A7A5A), Offset(w * 0.15f, h * 0.6f), Size(w * 0.2f, h * 0.25f), alpha = f * seg(p, 0.4f, 0.5f))
            tagAt(a.tag("rusunna3", 0, 0), Offset(w * 0.72f, h * 0.52f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("rusunna3", 0, 1), Offset(w * 0.25f, h * 0.48f), f * seg(p, 0.45f, 0.6f))
        },
    )
}
