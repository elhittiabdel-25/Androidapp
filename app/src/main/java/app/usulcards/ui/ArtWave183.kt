package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 183 (2026-11-30): «رسول الأميين» of Dr Haitham Talaat, part 4: Utba hears the Quran, al-Tufayl's cotton, the
 * imitators, revealed in pieces yet whole, the Sira, the Jahiliyya, daily reflection. Rows read right to left.
 * Codex: the Prophet ﷺ only as his named light; companions are roundels (Abu Bakr k=0, al-Tufayl and Sa'sa'a plain);
 * idols never drawn (an empty plinth and plain stones); the buried girls never drawn; Allah never drawn.
 */

private fun DrawScope.mushaf183(c: Offset, s: Float, alpha: Float) {
    drawRect(Color(0xFF2E5A4A), Offset(c.x - s * 0.5f, c.y - s * 0.35f), Size(s, s * 0.7f), alpha = alpha)
    drawRect(Qn.Gold, Offset(c.x - s * 0.42f, c.y - s * 0.28f), Size(s * 0.84f, s * 0.56f), alpha = alpha, style = Stroke(s * 0.03f))
}

// ═════════════ ru-utba ═════════════
internal fun DrawScope.ruutbaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ruutba", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.3f, h * 0.5f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            figure(Offset(mix(w * 0.9f, w * 0.65f, seg(p, 0.1f, 0.5f)), h * 0.88f), h * 0.17f, Dim145, f, walk = a.t * 2f * (1f - seg(p, 0.5f, 0.55f)))
            qIcon("coin", Offset(w * 0.55f, h * 0.68f), w * 0.05f, Qn.Gold, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("ruutba0", 0, 0), Offset(w * 0.72f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ruutba0", 0, 1), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.3f, 0.45f))
        },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.3f, h * 0.5f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            for (k in 1..3) drawArc(Qn.GoldLight, -30f, 60f, false, Offset(light.x - w * 0.06f * k, light.y - w * 0.06f * k), Size(w * 0.12f * k, w * 0.12f * k), alpha = f * seg(p, 0.1f, 0.3f) * (1f - 0.25f * k), style = Stroke(w * 0.006f))
            figure(Offset(w * 0.72f, h * 0.88f), h * 0.17f, Dim145, f, lean = -0.2f * seg(p, 0.35f, 0.55f))
            tagAt(a.tag("ruutba1", 0, 0), Offset(w * 0.3f, h * 0.78f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
            tagAt(a.tag("ruutba1", 0, 1), Offset(w * 0.72f, h * 0.5f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) figure(Offset(w * (0.42f - 0.08f * k), h * 0.88f), h * 0.14f, Dim145, f)
            figure(Offset(w * 0.75f, h * 0.88f), h * 0.17f, Dim145, f)
            tagAt(a.tag("ruutba2", 0, 0), Offset(w * 0.6f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("ruutba2", 0, 1), Offset(w * 0.75f, h * 0.56f), f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("ruutba2", 0, 2), Offset(w * 0.3f, h * 0.56f), f * seg(p, 0.55f, 0.7f))
            qIcon("cross", Offset(w * 0.5f, h * 0.66f), w * 0.05f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
        },
        { p, f ->
            veil131(f)
            cloud38(Offset(w * 0.3f, h * 0.25f), w * 0.1f, Color(0xFF6C7788), f)
            val flash = if (((a.t * 1.2f) % 1f) < 0.06f) 1f else 0f
            softGlow(Offset(w * 0.3f, h * 0.35f), w * 0.12f, Qn.GoldLight, f * flash * 0.7f)
            figure(Offset(w * 0.72f, h * 0.88f), h * 0.17f, Dim145, f, lean = 0.3f)
            tagAt(a.tag("ruutba3", 0, 0), Offset(w * 0.3f, h * 0.5f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ruutba3", 0, 1), Offset(w * 0.72f, h * 0.5f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ru-tufayl ═════════════
internal fun DrawScope.rutufaylScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "rutufayl", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.72f, h * 0.5f), w * 0.09f, a, "rutufayl0", 0, f * seg(p, 0.05f, 0.25f))
            qIcon("scroll", Offset(w * 0.3f, h * 0.62f), w * 0.12f, Qn.Parch, f * seg(p, 0.4f, 0.5f), a.t)
            tagAt(a.tag("rutufayl0", 0, 1), Offset(w * 0.3f, h * 0.42f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            val c = Offset(w * 0.72f, h * 0.6f)
            qIcon("ear", c, w * 0.16f, Qn.Parch, f, a.t)
            for (k in 0 until 3) drawCircle(Color(0xFFF2EEE6), w * 0.025f, c + Offset(w * (0.02f * k - 0.02f), h * 0.01f * k), alpha = f * seg(p, 0.1f, 0.25f))
            qIcon("light", Offset(w * 0.3f, h * 0.6f), w * 0.1f, Qn.Gold, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("rutufayl1", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("rutufayl1", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val c = Offset(w * 0.72f, h * 0.6f)
            qIcon("ear", c, w * 0.16f, Qn.Parch, f, a.t)
            for (k in 0 until 3) drawCircle(Color(0xFFF2EEE6), w * 0.025f, c + Offset(w * (0.02f * k - 0.02f) + w * 0.2f * seg(p, 0.05f, 0.3f), h * 0.01f * k + h * 0.1f * seg(p, 0.05f, 0.3f)), alpha = f * (1f - seg(p, 0.25f, 0.35f)))
            for (k in 1..3) drawArc(Qn.GoldLight, 150f, 60f, false, Offset(c.x - w * 0.06f * k, c.y - w * 0.06f * k), Size(w * 0.12f * k, w * 0.12f * k), alpha = f * seg(p, 0.3f, 0.45f) * (1f - 0.25f * k), style = Stroke(w * 0.006f))
            softGlow(Offset(w * 0.3f, h * 0.6f), w * 0.12f, Qn.GoldLight, f * seg(p, 0.55f, 0.7f) * 0.6f)
            tagAt(a.tag("rutufayl2", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rutufayl2", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.72f, h * 0.7f), w * 0.26f, Qn.Parch, f, a.t)
            close97(Offset(w * 0.72f, h * 0.38f), w * 0.07f, a, "rutufayl3", 0, 0, f * seg(p, 0.05f, 0.25f))
            for (k in 0 until 5) woman153(Offset(w * (0.45f - 0.07f * k), h * 0.88f), h * 0.12f, Qn.Person, f * seg(p, 0.35f + 0.05f * k, 0.45f + 0.05f * k))
            tagAt(a.tag("rutufayl3", 0, 1), Offset(w * 0.3f, h * 0.6f), f * seg(p, 0.45f, 0.6f))
        },
    )
}

// ═════════════ ru-monalisa ═════════════
internal fun DrawScope.rumonalisaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun frame(c: Offset, s: Float, alpha: Float) {
        drawRect(Qn.Gold, Offset(c.x - s * 0.4f, c.y - s * 0.5f), Size(s * 0.8f, s), alpha = alpha, style = Stroke(s * 0.04f))
        drawRect(Color(0xFF4A5A40), Offset(c.x - s * 0.36f, c.y - s * 0.46f), Size(s * 0.72f, s * 0.92f), alpha = alpha * 0.8f)
    }
    film98(a, "rumonalisa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            mushaf183(Offset(w * 0.72f, h * 0.6f), w * 0.2f, f)
            figure(Offset(w * 0.3f, h * 0.88f), h * 0.16f, Dim145, f)
            qIcon("scroll", Offset(w * 0.42f, h * 0.62f), w * 0.08f, Dim145, f * seg(p, 0.4f, 0.5f), a.t)
            tagAt(a.tag("rumonalisa0", 0, 0), Offset(w * 0.3f, h * 0.48f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rumonalisa0", 0, 1), Offset(w * 0.45f, h * 0.36f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            frame(Offset(w * 0.72f, h * 0.6f), w * 0.3f, f)
            frame(Offset(w * 0.3f, h * 0.6f), w * 0.3f, f * seg(p, 0.3f, 0.4f))
            drawCircle(Qn.Rose, w * 0.05f, Offset(w * 0.3f, h * 0.5f), alpha = f * seg(p, 0.5f, 0.6f) * 0.8f)
            tagAt(a.tag("rumonalisa1", 0, 0), Offset(w * 0.72f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rumonalisa1", 0, 1), Offset(w * 0.3f, h * 0.3f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            softGlow(Offset(w * 0.72f, h * 0.6f), w * 0.12f, Qn.GoldLight, f * 0.5f)
            qIcon("light", Offset(w * 0.72f, h * 0.6f), w * 0.1f, Qn.Gold, f, a.t)
            qIcon("cross", Offset(w * 0.3f, h * 0.6f), w * 0.08f, Qn.Rose, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("rumonalisa2", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("rumonalisa2", 0, 1), Offset(w * 0.3f, h * 0.38f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) qIcon(listOf("scroll", "book", "book")[k], Offset(w * (0.78f - 0.2f * k), h * 0.62f), w * 0.09f, if (k == 2) Qn.Gold else Qn.Parch, f * seg(p, 0.05f + 0.1f * k, 0.15f + 0.1f * k), a.t)
            figure(Offset(w * 0.2f, h * 0.88f), h * 0.14f, Dim145, f * seg(p, 0.5f, 0.6f))
            tagAt(a.tag("rumonalisa3", 0, 0), Offset(w * 0.58f, h * 0.38f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rumonalisa3", 0, 1), Offset(w * 0.2f, h * 0.56f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ru-tartib ═════════════
internal fun DrawScope.rutartibScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "rutartib", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 23) {
                val on = seg(p, 0.05f + 0.025f * k, 0.1f + 0.025f * k)
                drawRect(Qn.Parch, Offset(w * (0.88f - 0.034f * k), h * (0.55f + 0.04f * ((k * 7) % 5))), Size(w * 0.025f, h * 0.025f), alpha = f * on)
            }
            tagAt(a.tag("rutartib0", 0, 0), Offset(w * 0.6f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rutartib0", 0, 1), Offset(w * 0.3f, h * 0.88f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.75f, h * 0.48f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            for (k in 0 until 3) figure(Offset(w * (0.45f - 0.1f * k), h * 0.88f), h * 0.13f, Qn.Person, f * seg(p, 0.2f, 0.3f))
            qIcon("pen", Offset(w * 0.3f, h * 0.62f), w * 0.08f, Qn.Gold, f * seg(p, 0.35f, 0.45f), a.t)
            tagAt(a.tag("rutartib1", 0, 0), Offset(w * 0.35f, h * 0.48f), f * seg(p, 0.2f, 0.35f))
            tagAt(a.tag("rutartib1", 0, 1), Offset(w * 0.3f, h * 0.3f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) {
                val x = w * (0.78f - 0.18f * k)
                drawRect(Qn.Parch, Offset(x - w * 0.07f, h * 0.5f), Size(w * 0.14f, h * 0.24f), alpha = f * seg(p, 0.05f + 0.1f * k, 0.15f + 0.1f * k) * 0.8f)
                for (r in 0 until 4) drawLine(Qn.Gold, Offset(x - w * 0.05f, h * (0.54f + 0.05f * r)), Offset(x + w * 0.05f, h * (0.54f + 0.05f * r)), w * 0.004f, alpha = f * seg(p, 0.5f, 0.65f))
            }
            tagAt(a.tag("rutartib2", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val join = seg(p, 0.35f, 0.75f)
            for (k in 0 until 9) {
                val tx = w * (0.38f + 0.08f * (k % 3)); val ty = h * (0.5f + 0.08f * (k / 3))
                val sx = w * (0.1f + 0.1f * k); val sy = h * (0.3f + 0.06f * ((k * 5) % 7))
                drawRect(Qn.Parch, Offset(mix(sx, tx, join), mix(sy, ty, join)), Size(w * 0.075f, h * 0.075f), alpha = f * 0.8f)
            }
            tagAt(a.tag("rutartib3", 0, 0), Offset(w * 0.75f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rutartib3", 0, 1), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.7f, 0.85f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ru-sira ═════════════
internal fun DrawScope.rusiraScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "rusira", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.5f, h * 0.62f)
            sirajMunir(light, w * 0.014f, f, a.t, nameAt = light + Offset(0f, -h * 0.13f))
            for (k in 0 until 3) tagAt(a.tag("rusira0", 0, k), Offset(w * (0.78f - 0.28f * k), h * 0.86f), f * seg(p, 0.15f + 0.15f * k, 0.3f + 0.15f * k), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.75f, h * 0.88f), h * 0.16f, Qn.Person, f)
            drawCircle(Dim145, w * 0.05f, Offset(w * 0.75f, h * 0.55f), alpha = f * 0.4f, style = Stroke(w * 0.004f))
            qIcon("mat", Offset(w * 0.3f, h * 0.88f), w * 0.3f, Qn.Jade, f * seg(p, 0.4f, 0.5f) * 0.6f, a.t)
            qIcon("ear", Offset(w * 0.3f, h * 0.6f), w * 0.1f, Qn.Parch, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("rusira1", 0, 0), Offset(w * 0.75f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rusira1", 0, 1), Offset(w * 0.3f, h * 0.42f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 6) {
                figure(Offset(w * (0.88f - 0.15f * k), h * 0.88f), h * 0.12f, Qn.Person, f)
                if (k < 5) drawLine(Qn.Gold, Offset(w * (0.86f - 0.15f * k), h * 0.76f), Offset(w * (0.75f - 0.15f * k), h * 0.76f), w * 0.004f, alpha = f * seg(p, 0.1f + 0.08f * k, 0.2f + 0.08f * k))
            }
            tagAt(a.tag("rusira2", 0, 0), Offset(w * 0.7f, h * 0.5f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("rusira2", 0, 1), Offset(w * 0.3f, h * 0.5f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.72f, h * 0.62f), w * 0.14f, Qn.Parch, f, a.t)
            for (k in 0 until 5) drawRect(Dim145, Offset(w * (0.18f + 0.05f * k), h * (0.75f - 0.08f * (4 - k))), Size(w * 0.04f, h * 0.08f * (4 - k) + h * 0.03f), alpha = f * seg(p, 0.35f, 0.5f))
            drawRect(Qn.Gold, Offset(w * 0.38f, h * 0.38f), Size(w * 0.04f, h * 0.4f), alpha = f * seg(p, 0.5f, 0.6f))
            tagAt(a.tag("rusira3", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rusira3", 0, 1), Offset(w * 0.3f, h * 0.28f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ru-jahiliyya ═════════════
internal fun DrawScope.rujahiliyyaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "rujahiliyya", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFFC9A46A), Offset(0f, h * 0.76f), Size(w, h * 0.24f), alpha = f * 0.7f)
            figure(Offset(w * 0.72f, h * 0.88f), h * 0.17f, Dim145, f)
            qIcon("grave", Offset(w * 0.3f, h * 0.78f), w * 0.1f, Qn.Parch, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("rujahiliyya0", 0, 0), Offset(w * 0.72f, h * 0.5f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("rujahiliyya0", 0, 1), Offset(w * 0.3f, h * 0.56f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("cup", Offset(w * 0.75f, h * 0.62f), w * 0.1f, Qn.Rose, f, a.t)
            qIcon("coin", Offset(w * 0.58f, h * 0.64f), w * 0.06f, Qn.Gold, f * seg(p, 0.1f, 0.2f), a.t)
            qIcon("flame", Offset(w * 0.28f, h * 0.68f), w * 0.1f, Qn.Rose, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("rujahiliyya1", 0, 0), Offset(w * 0.66f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("rujahiliyya1", 0, 1), Offset(w * 0.28f, h * 0.48f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            plinth183(Offset(w * 0.72f, h * 0.74f), w * 0.12f, f)
            val swap = seg(p, 0.5f, 0.7f)
            drawOval(Color(0xFF7A7480), Offset(w * 0.67f, h * (0.66f + 0.15f * swap)), Size(w * 0.1f, h * 0.06f), alpha = f * (1f - swap * 0.5f))
            drawOval(Color(0xFF9A94A0), Offset(w * mix(0.3f, 0.67f, swap), h * mix(0.8f, 0.66f, swap)), Size(w * 0.1f, h * 0.06f), alpha = f * seg(p, 0.35f, 0.45f))
            tagAt(a.tag("rujahiliyya2", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rujahiliyya2", 0, 1), Offset(w * 0.72f, h * 0.5f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Ember)
            tagAt(a.tag("rujahiliyya2", 0, 2), Offset(w * 0.3f, h * 0.6f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.72f, h * 0.5f), w * 0.09f, a, "rujahiliyya3", 0, f * seg(p, 0.05f, 0.25f))
            for (k in 0 until 3) qIcon("coin", Offset(w * (0.38f - 0.08f * k), h * 0.7f), w * 0.05f, Qn.Gold, f * seg(p, 0.35f + 0.08f * k, 0.45f + 0.08f * k), a.t)
            softGlow(Offset(w * 0.3f, h * 0.6f), w * 0.15f, Qn.GoldLight, f * seg(p, 0.55f, 0.7f) * 0.4f)
            tagAt(a.tag("rujahiliyya3", 0, 1), Offset(w * 0.3f, h * 0.45f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

private fun DrawScope.plinth183(c: Offset, s: Float, alpha: Float) {
    drawRect(Color(0xFF5A5460), Offset(c.x - s * 0.5f, c.y - s * 0.15f), Size(s, s * 0.3f), alpha = alpha)
}

// ═════════════ ru-tadabbur ═════════════
internal fun DrawScope.rutadabburScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "rutadabbur", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            mushaf183(Offset(w * 0.5f, h * 0.66f), w * 0.26f, f)
            sun12(Offset(w * 0.82f, h * 0.24f), w * 0.03f, f * seg(p, 0.3f, 0.4f))
            tagAt(a.tag("rutadabbur0", 0, 0), Offset(w * 0.75f, h * 0.44f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("rutadabbur0", 0, 1), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("rutadabbur0", 0, 2), Offset(w * 0.25f, h * 0.44f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            val icons = listOf("eye", "book", "speech")
            for (k in 0 until 3) {
                val x = w * (0.78f - 0.28f * k)
                qIcon(icons[k], Offset(x, h * 0.62f), w * 0.1f, Qn.Gold, f * seg(p, 0.05f + 0.25f * k, 0.15f + 0.25f * k), a.t)
                tagAt(a.tag("rutadabbur1", 0, k), Offset(x, h * 0.42f), f * seg(p, 0.05f + 0.25f * k, 0.2f + 0.25f * k))
            }
        },
        { p, f ->
            veil131(f)
            mushaf183(Offset(w * 0.72f, h * 0.62f), w * 0.2f, f)
            softGlow(Offset(w * 0.72f, h * 0.62f), w * 0.15f, Qn.GoldLight, f * 0.5f)
            for (k in 0 until 4) drawCircle(Dim145, w * 0.015f, Offset(w * (0.38f - 0.06f * k), h * (0.6f + 0.04f * (k % 2))), alpha = f * (1f - seg(p, 0.4f + 0.06f * k, 0.55f + 0.06f * k)))
            tagAt(a.tag("rutadabbur2", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("rutadabbur2", 0, 1), Offset(w * 0.3f, h * 0.42f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.75f, h * 0.88f), h * 0.16f, Qn.Person, f)
            for (k in 0 until 3) drawRect(Dim145, Offset(w * (0.2f + 0.09f * k), h * (0.7f + 0.03f * k)), Size(w * 0.06f, h * (0.15f - 0.03f * k)), alpha = f * (1f - seg(p, 0.5f, 0.8f) * 0.7f))
            tagAt(a.tag("rutadabbur3", 0, 0), Offset(w * 0.75f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rutadabbur3", 0, 1), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            tagAt(a.tag("rutadabbur3", 0, 2), Offset(w * 0.28f, h * 0.5f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
    )
}
