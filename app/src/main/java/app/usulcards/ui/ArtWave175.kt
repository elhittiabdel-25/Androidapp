package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 175 (2026-11-30): «عيادة الملحدين» of Dr Haitham Talaat, part 5: proofs of prophethood. Rows read right to
 * left (first item on the right). Codex: the Prophet ﷺ only as his named light; prophets never drawn (their names are
 * tags); companions are roundels (Abu Bakr k=0, Ali k=3, others plain); Allah never drawn.
 */

// ═════════════ ay-tuma ═════════════
internal fun DrawScope.aytumaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun armour(c: Offset, s: Float, alpha: Float) {
        drawRect(Color(0xFF8A8F9A), Offset(c.x - s * 0.3f, c.y - s * 0.4f), Size(s * 0.6f, s * 0.8f), alpha = alpha)
        for (k in 0 until 4) drawLine(Color(0xFF5A606A), Offset(c.x - s * 0.3f, c.y - s * 0.25f + k * s * 0.18f), Offset(c.x + s * 0.3f, c.y - s * 0.25f + k * s * 0.18f), s * 0.03f, alpha = alpha)
    }
    film98(a, "aytuma", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val carry = seg(p, 0.35f, 0.7f)
            figure(Offset(mix(w * 0.75f, w * 0.45f, carry), h * 0.88f), h * 0.17f, Qn.Person, f, walk = a.t * 3f * carry)
            armour(Offset(mix(w * 0.78f, w * 0.4f, carry), h * 0.72f), w * 0.1f, f * seg(p, 0.2f, 0.3f))
            qIcon("house", Offset(w * 0.22f, h * 0.76f), w * 0.2f, Qn.Parch, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("aytuma0", 0, 0), Offset(w * 0.75f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aytuma0", 0, 1), Offset(w * 0.55f, h * 0.36f), f * seg(p, 0.25f, 0.4f))
            tagAt(a.tag("aytuma0", 0, 2), Offset(w * 0.22f, h * 0.5f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            armour(Offset(w * 0.25f, h * 0.7f), w * 0.1f, f)
            figure(Offset(w * 0.25f, h * 0.9f), h * 0.12f, Dim145, f)
            for (k in 0 until 4) figure(Offset(w * (0.55f + 0.1f * k), h * 0.88f), h * 0.15f, Qn.Person, f, lean = -0.15f)
            tagAt(a.tag("aytuma1", 0, 0), Offset(w * 0.68f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aytuma1", 0, 1), Offset(w * 0.4f, h * 0.24f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            revelation153(Offset(w * 0.5f, h * 0.6f), f * seg(p, 0.05f, 0.2f), a.t)
            figure(Offset(w * 0.72f, h * 0.88f), h * 0.16f, Qn.Person, f, lean = 0.3f * seg(p, 0.3f, 0.5f))
            figure(Offset(w * 0.28f, h * 0.88f), h * 0.16f, Qn.Person, f)
            softGlow(Offset(w * 0.28f, h * 0.76f), w * 0.1f, Qn.GoldLight, f * seg(p, 0.55f, 0.7f) * 0.6f)
            tagAt(a.tag("aytuma2", 0, 0), Offset(w * 0.72f, h * 0.44f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Ember)
            tagAt(a.tag("aytuma2", 0, 1), Offset(w * 0.28f, h * 0.44f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            qIcon("scale", Offset(w * 0.5f, h * 0.6f), w * 0.28f, Qn.Gold, f, a.t)
            tagAt(a.tag("aytuma3", 0, 0), Offset(w * 0.72f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aytuma3", 0, 1), Offset(w * 0.28f, h * 0.3f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
            qIcon("cross", Offset(w * 0.28f, h * 0.44f), w * 0.06f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
        },
    )
}

// ═════════════ ay-hatib ═════════════
internal fun DrawScope.ayhatibScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayhatib", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.75f, h * 0.55f), w * 0.09f, a, "ayhatib0", 0, f * seg(p, 0.05f, 0.25f))
            val fly = seg(p, 0.35f, 0.75f)
            qIcon("scroll", Offset(mix(w * 0.65f, w * 0.3f, fly), h * 0.6f), w * 0.07f, Qn.Parch, f * seg(p, 0.3f, 0.4f), a.t)
            qIcon("kaaba", Offset(w * 0.22f, h * 0.76f), w * 0.14f, Qn.Parch, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("ayhatib0", 0, 1), Offset(w * 0.22f, h * 0.52f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.8f, h * 0.55f), w * 0.08f, a, "ayhatib1", 0, 3, f * seg(p, 0.1f, 0.25f))
            plain97(Offset(w * 0.6f, h * 0.62f), w * 0.07f, a, "ayhatib1", 1, f * seg(p, 0.25f, 0.4f))
            plain97(Offset(w * 0.42f, h * 0.55f), w * 0.07f, a, "ayhatib1", 2, f * seg(p, 0.35f, 0.5f))
            qIcon("tree", Offset(w * 0.18f, h * 0.74f), w * 0.14f, Qn.Jade, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("ayhatib1", 0, 3), Offset(w * 0.18f, h * 0.5f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.6f, h * 0.88f), h * 0.18f, Qn.Person, f)
            val give = seg(p, 0.4f, 0.7f)
            qIcon("scroll", Offset(mix(w * 0.6f, w * 0.3f, give), h * 0.66f), w * 0.08f, Qn.Parch, f, a.t)
            tagAt(a.tag("ayhatib2", 0, 0), Offset(w * 0.68f, h * 0.44f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayhatib2", 0, 1), Offset(w * 0.3f, h * 0.48f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val go = seg(p, 0.2f, 0.6f)
            figure(Offset(mix(w * 0.85f, w * 0.45f, go), h * 0.88f), h * 0.16f, Qn.Person, f, walk = a.t * 3f * (1f - seg(p, 0.6f, 0.65f)))
            qIcon("scroll", Offset(w * 0.3f, h * 0.8f), w * 0.07f, Qn.Parch, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("ayhatib3", 0, 0), Offset(w * 0.3f, h * 0.6f), f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("ayhatib3", 0, 1), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ay-zuwiya ═════════════
internal fun DrawScope.ayzuwiyaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayzuwiya", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            mosque12(Offset(w * 0.5f, h * 0.86f), w * 0.2f, Qn.Parch, Qn.Jade, f)
            softGlow(Offset(w * 0.5f, h * 0.75f), w * 0.3f * seg(p, 0.2f, 0.7f), Qn.GoldLight, f * 0.4f)
            tagAt(a.tag("ayzuwiya0", 0, 0), Offset(w * 0.5f, h * 0.34f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val g = seg(p, 0.15f, 0.6f)
            val c = Offset(w * 0.5f, h * 0.6f)
            drawCircle(Color(0xFF2E5A6A), w * mix(0.3f, 0.18f, g), c, alpha = f)
            drawCircle(Color(0xFF4E7A4A), w * mix(0.3f, 0.18f, g) * 0.7f, c + Offset(w * 0.03f, -h * 0.02f), alpha = f * 0.7f)
            sun12(Offset(w * 0.82f, h * 0.3f), w * 0.03f, f * seg(p, 0.5f, 0.6f))
            moon12(Offset(w * 0.18f, h * 0.3f), w * 0.03f, f * seg(p, 0.55f, 0.65f))
            tagAt(a.tag("ayzuwiya1", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayzuwiya1", 0, 1), Offset(w * 0.5f, h * 0.92f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawLine(Qn.Parch, Offset(w * 0.12f, h * 0.66f), Offset(w * 0.88f, h * 0.66f), w * 0.004f, alpha = f * 0.5f)
            val spread = seg(p, 0.1f, 0.7f)
            softGlow(Offset(w * 0.5f, h * 0.66f), w * 0.05f, Qn.GoldLight, f)
            for (s in listOf(-1f, 1f)) for (k in 1..4) drawCircle(Qn.GoldLight, w * 0.012f, Offset(w * 0.5f + s * w * 0.09f * k * spread, h * 0.66f), alpha = f * spread)
            tagAt(a.tag("ayzuwiya2", 0, 0), Offset(w * 0.85f, h * 0.5f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Gold)
            tagAt(a.tag("ayzuwiya2", 0, 1), Offset(w * 0.15f, h * 0.5f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) figure(Offset(w * (0.42f + 0.08f * k), h * 0.88f), h * 0.12f, Qn.Person, f)
            qIcon("crown", Offset(w * 0.15f, h * 0.5f), w * 0.09f, Dim145, f * seg(p, 0.45f, 0.55f), a.t)
            qIcon("crown", Offset(w * 0.85f, h * 0.5f), w * 0.09f, Dim145, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("ayzuwiya3", 0, 0), Offset(w * 0.5f, h * 0.6f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayzuwiya3", 0, 1), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ay-qilas ═════════════
internal fun DrawScope.ayqilasScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayqilas", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val fold = seg(p, 0.3f, 0.7f)
            val c = Offset(w * 0.5f, h * 0.62f)
            drawArc(Qn.Parch, 180f, 180f, false, Offset(c.x - w * mix(0.35f, 0.15f, fold), c.y - h * 0.1f), Size(w * mix(0.7f, 0.3f, fold), h * 0.2f), alpha = f, style = Stroke(w * 0.008f))
            drawCircle(Qn.Gold, w * 0.015f, Offset(c.x + w * mix(0.35f, 0.15f, fold), c.y), alpha = f)
            drawCircle(Qn.Gold, w * 0.015f, Offset(c.x - w * mix(0.35f, 0.15f, fold), c.y), alpha = f)
            tagAt(a.tag("ayqilas0", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayqilas0", 0, 1), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val x = (a.t * 0.4f) % 1f
            drawRect(Qn.Parch, Offset(w * (1.1f - 1.3f * x), h * 0.3f), Size(w * 0.18f, h * 0.03f), alpha = f * 0.8f)
            drawLine(Qn.Gold, Offset(w * 0.1f, h * 0.8f), Offset(w * 0.9f, h * 0.8f), w * 0.006f, alpha = f * 0.6f)
            drawRect(Qn.Gold, Offset(w * (1.0f - 1.2f * ((a.t * 0.3f) % 1f)), h * 0.74f), Size(w * 0.2f, h * 0.05f), alpha = f)
            tagAt(a.tag("ayqilas1", 0, 0), Offset(w * 0.5f, h * 0.52f), f * seg(p, 0.1f, 0.25f))
        },
        { p, f ->
            veil131(f)
            qIcon("tree", Offset(w * 0.25f, h * 0.76f), w * 0.16f, Qn.Jade, f, a.t)
            qIcon("hourglass", Offset(w * 0.68f, h * 0.7f), w * 0.1f, Qn.Parch, f * seg(p, 0.3f, 0.4f), a.t)
            tagAt(a.tag("ayqilas2", 0, 0), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("hourglass", Offset(w * 0.72f, h * 0.66f), w * 0.14f, Qn.Parch, f, a.t)
            val fly = seg(p, 0.45f, 0.8f)
            drawRect(Qn.Gold, Offset(mix(w * 0.45f, w * 0.15f, fly), mix(h * 0.7f, h * 0.45f, fly)), Size(w * 0.14f, h * 0.03f), alpha = f * seg(p, 0.4f, 0.5f))
            tagAt(a.tag("ayqilas3", 0, 0), Offset(w * 0.72f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayqilas3", 0, 1), Offset(w * 0.25f, h * 0.3f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ay-rum ═════════════
internal fun DrawScope.ayrumScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayrum", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            drawOval(Color(0xFF2E5A6A), Offset(w * 0.35f, h * 0.78f), Size(w * 0.3f, h * 0.08f), alpha = f)
            qIcon("flame", Offset(w * 0.78f, h * 0.66f), w * 0.1f, Qn.Rose, f * seg(p, 0.05f, 0.15f), a.t)
            qIcon("crown", Offset(w * 0.22f, h * 0.6f), w * 0.1f, Qn.Gold, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("ayrum0", 0, 0), Offset(w * 0.78f, h * 0.44f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ayrum0", 0, 1), Offset(w * 0.5f, h * 0.66f), f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("ayrum0", 0, 2), Offset(w * 0.22f, h * 0.4f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.68f, h * 0.6f), w * 0.1f, a, "ayrum1", 0, 0, f * seg(p, 0.05f, 0.25f))
            qIcon("hourglass", Offset(w * 0.3f, h * 0.62f), w * 0.12f, Qn.Parch, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("ayrum1", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 5) {
                val fall = seg(p, 0.05f + 0.08f * k, 0.15f + 0.08f * k) * (1f - seg(p, 0.7f, 0.85f))
                drawRect(Color(0xFF5A6478), Offset(w * (0.12f + 0.16f * k), h * (0.55f + 0.2f * fall)), Size(w * 0.1f, h * (0.25f - 0.2f * fall)), alpha = f)
            }
            qIcon("check", Offset(w * 0.5f, h * 0.36f), w * 0.1f, Qn.Jade, f * seg(p, 0.75f, 0.85f), a.t)
            tagAt(a.tag("ayrum2", 0, 0), Offset(w * 0.7f, h * 0.22f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ayrum2", 0, 1), Offset(w * 0.3f, h * 0.22f), f * seg(p, 0.7f, 0.85f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.5f, h * 0.66f), w * 0.16f, Qn.Parch, f, a.t)
            tagAt(a.tag("ayrum3", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayrum3", 0, 1), Offset(w * 0.5f, h * 0.44f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ay-milla ═════════════
internal fun DrawScope.aymillaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aymilla", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            drawLine(Qn.Gold, Offset(w * 0.88f, h * 0.7f), Offset(w * 0.12f, h * 0.7f), w * 0.006f, alpha = f * seg(p, 0.05f, 0.7f))
            for (k in 0 until 5) {
                val x = w * (0.82f - 0.16f * k)
                val on = seg(p, 0.08f + 0.12f * k, 0.18f + 0.12f * k)
                drawCircle(Qn.GoldLight, w * 0.015f, Offset(x, h * 0.7f), alpha = f * on)
                tagAt(a.tag("aymilla0", 0, k), Offset(x, h * (if (k % 2 == 0) 0.56f else 0.84f)), f * on, ink = ArtInk.Gold)
            }
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 5) drawCircle(Qn.GoldLight, w * 0.015f, Offset(w * (0.82f - 0.16f * k), h * 0.7f), alpha = f)
            softGlow(Offset(w * 0.5f, h * 0.5f), w * 0.2f, Qn.GoldLight, f * seg(p, 0.2f, 0.4f) * 0.5f)
            for (k in 0 until 5) drawLine(Qn.Gold, Offset(w * (0.82f - 0.16f * k), h * 0.7f), Offset(w * 0.5f, h * 0.5f), w * 0.003f, alpha = f * seg(p, 0.2f, 0.4f) * 0.6f)
            tagAt(a.tag("aymilla1", 0, 0), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("tree", Offset(w * 0.5f, h * 0.7f), w * 0.3f, Qn.Jade, f, a.t)
            tagAt(a.tag("aymilla2", 0, 0), Offset(w * 0.68f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("aymilla2", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) qIcon("book", Offset(w * (0.75f - 0.12f * k), h * 0.7f), w * 0.07f, Dim145, f * seg(p, 0.05f, 0.15f), a.t)
            qIcon("book", Offset(w * 0.2f, h * 0.66f), w * 0.12f, Qn.Gold, f * seg(p, 0.45f, 0.55f), a.t)
            softGlow(Offset(w * 0.2f, h * 0.66f), w * 0.1f, Qn.GoldLight, f * seg(p, 0.5f, 0.6f) * 0.6f)
            tagAt(a.tag("aymilla3", 0, 0), Offset(w * 0.6f, h * 0.44f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aymilla3", 0, 1), Offset(w * 0.22f, h * 0.44f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}
