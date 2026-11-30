package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 181 (2026-11-30): «رسول الأميين» of Dr Haitham Talaat, part 2: first principles, the trenches, Ja'far before
 * the Negus, no impossibility in revelation, mass-reported miracles, God's support to the end, Deuteronomy's prophet.
 * Rows read right to left; tags with the Name of Allah at the top. Codex: the Prophet ﷺ only as his light (named by
 * the light or its tag); other prophets only as names; Ja'far a plain roundel; Allah never drawn.
 */

// ═════════════ ru-awwaliyyat ═════════════
internal fun DrawScope.ruawwaliyyatScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ruawwaliyyat", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            drawRect(Qn.Gold, Offset(w * 0.6f, h * 0.55f), Size(w * 0.25f, h * 0.18f), alpha = f, style = Stroke(w * 0.008f))
            for (k in 0 until 6) drawCircle(Dim145, w * 0.01f, Offset(w * (0.15f + 0.05f * k), h * (0.6f + 0.05f * kotlin.math.sin(k * 1.9f + a.t))), alpha = f * seg(p, 0.45f, 0.55f))
            tagAt(a.tag("ruawwaliyyat0", 0, 0), Offset(w * 0.72f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("ruawwaliyyat0", 0, 1), Offset(w * 0.28f, h * 0.4f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("ruawwaliyyat1", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
            qIcon("scale", Offset(w * 0.72f, h * 0.62f), w * 0.18f, Qn.Gold, f * seg(p, 0.1f, 0.2f), a.t)
            qIcon("chain", Offset(w * 0.3f, h * 0.62f), w * 0.16f, Qn.Parch, f * seg(p, 0.3f, 0.4f), a.t)
            tagAt(a.tag("ruawwaliyyat1", 0, 1), Offset(w * 0.72f, h * 0.84f), f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("ruawwaliyyat1", 0, 2), Offset(w * 0.3f, h * 0.84f), f * seg(p, 0.3f, 0.45f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) figure(Offset(w * (0.85f - 0.08f * k), h * 0.88f), h * 0.14f, Qn.Person, f)
            qIcon("cloud", Offset(w * 0.5f, h * 0.48f), w * 0.12f, Dim145, f * seg(p, 0.3f, 0.4f), a.t)
            qIcon("flame", Offset(w * 0.22f, h * 0.7f), w * 0.1f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("ruawwaliyyat2", 0, 0), Offset(w * 0.75f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ruawwaliyyat2", 0, 1), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
            tagAt(a.tag("ruawwaliyyat2", 0, 2), Offset(w * 0.22f, h * 0.5f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val on = seg(p, 0.45f, 0.6f)
            drawRect(Color(0xFF05040A), alpha = f * (1f - on) * 0.6f)
            qIcon("eye", Offset(w * 0.72f, h * 0.6f), w * 0.16f, if (on > 0.5f) Qn.Gold else Dim145, f, a.t)
            qIcon("light", Offset(w * 0.28f, h * 0.5f), w * 0.12f, Qn.Gold, f * on, a.t)
            softGlow(Offset(w * 0.28f, h * 0.5f), w * 0.2f, Qn.GoldLight, f * on * 0.5f)
            tagAt(a.tag("ruawwaliyyat3", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ruawwaliyyat3", 0, 1), Offset(w * 0.28f, h * 0.3f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ru-khanadiq ═════════════
internal fun DrawScope.rukhanadiqScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "rukhanadiq", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            tagAt(a.tag("rukhanadiq0", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
            moodFigure153(Offset(w * 0.5f, h * 0.88f), h * 0.18f, 2, f)
            softGlow(Offset(w * 0.5f, h * 0.3f), w * 0.15f, Qn.GoldLight, f * seg(p, 0.45f, 0.65f) * 0.4f)
            tagAt(a.tag("rukhanadiq0", 0, 1), Offset(w * 0.75f, h * 0.5f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF4A3E30), Offset(0f, h * 0.78f), Size(w, h * 0.22f), alpha = f)
            drawRect(Color(0xFF2A2018), Offset(w * 0.15f, h * 0.78f), Size(w * 0.7f, h * 0.08f), alpha = f)
            for (k in 0 until 4) figure(Offset(w * (0.75f - 0.15f * k), h * 0.86f), h * 0.1f, Qn.Person, f, lean = 0.3f)
            for (k in 0 until 4) softGlow(Offset(w * (0.2f + 0.2f * k), h * 0.3f), w * 0.04f, Color(0xFFE07040), f * (0.4f + 0.4f * kotlin.math.sin(a.t * 3f + k)))
            tagAt(a.tag("rukhanadiq1", 0, 0), Offset(w * 0.72f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rukhanadiq1", 0, 1), Offset(w * 0.3f, h * 0.6f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 5) drawLine(Color(0xFF3E6A8A), Offset(0f, h * (0.76f + 0.05f * k) + kotlin.math.sin(a.t * 3f + k) * h * 0.03f), Offset(w, h * (0.76f + 0.05f * k) - kotlin.math.sin(a.t * 3f + k) * h * 0.03f), w * 0.012f, alpha = f * 0.7f)
            val hull = Path().apply { moveTo(w * 0.35f, h * 0.74f); lineTo(w * 0.65f, h * 0.74f); lineTo(w * 0.6f, h * 0.8f); lineTo(w * 0.4f, h * 0.8f); close() }
            drawPath(hull, Color(0xFF8A6A4A), alpha = f)
            for (k in 0 until 3) figure(Offset(w * (0.43f + 0.07f * k), h * 0.74f), h * 0.08f, Qn.Person, f)
            softGlow(Offset(w * 0.5f, h * 0.55f), w * 0.1f, Qn.GoldLight, f * seg(p, 0.45f, 0.6f) * 0.5f)
            tagAt(a.tag("rukhanadiq2", 0, 0), Offset(w * 0.75f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rukhanadiq2", 0, 1), Offset(w * 0.25f, h * 0.36f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 9) figure(Offset(w * (0.9f - 0.09f * k), h * 0.88f), h * 0.15f, Dim145, f)
            qIcon("child", Offset(w * 0.45f, h * 0.84f), w * 0.07f, Qn.Parch, f, a.t)
            qIcon("speech", Offset(w * 0.45f, h * 0.62f), w * 0.08f, Qn.Gold, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("rukhanadiq3", 0, 0), Offset(w * 0.72f, h * 0.42f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rukhanadiq3", 0, 1), Offset(w * 0.25f, h * 0.5f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ru-jafar ═════════════
internal fun DrawScope.rujafarScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "rujafar", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            heart12(Offset(w * 0.72f, h * 0.6f), w * 0.09f, Qn.Gold, f, fill = true)
            qIcon("scale", Offset(w * 0.3f, h * 0.62f), w * 0.2f, Qn.Gold, f * seg(p, 0.35f, 0.45f), a.t)
            tagAt(a.tag("rujafar0", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("rujafar0", 0, 1), Offset(w * 0.3f, h * 0.38f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.75f, h * 0.55f), w * 0.09f, a, "rujafar1", 0, f * seg(p, 0.05f, 0.25f))
            qIcon("crown", Offset(w * 0.3f, h * 0.5f), w * 0.09f, Qn.Gold, f * seg(p, 0.25f, 0.35f), a.t)
            tagAt(a.tag("rujafar1", 0, 1), Offset(w * 0.3f, h * 0.34f), f * seg(p, 0.25f, 0.4f))
            drawRect(Color(0xFF5A5460), Offset(w * 0.48f, h * 0.76f), Size(w * 0.08f, h * 0.06f), alpha = f * seg(p, 0.55f, 0.65f))
            qIcon("cross", Offset(w * 0.52f, h * 0.68f), w * 0.05f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("rujafar1", 0, 2), Offset(w * 0.52f, h * 0.9f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.72f, h * 0.52f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            tagAt(a.tag("rujafar2", 0, 0), Offset(w * 0.72f, h * 0.84f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("rujafar2", 0, 1), Offset(w * 0.3f, h * 0.55f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val icons = listOf("speech", "key", "hands")
            for (k in 0 until 3) {
                val x = w * (0.78f - 0.28f * k)
                qIcon(icons[k], Offset(x, h * 0.66f), w * 0.1f, Qn.Gold, f * seg(p, 0.05f + 0.2f * k, 0.15f + 0.2f * k), a.t)
                tagAt(a.tag("rujafar3", 0, k), Offset(x, h * 0.44f), f * seg(p, 0.05f + 0.2f * k, 0.2f + 0.2f * k))
            }
        },
    )
}

// ═════════════ ru-muhal ═════════════
internal fun DrawScope.rumuhalScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "rumuhal", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.72f, h * 0.62f), w * 0.14f, Qn.Gold, f, a.t)
            qIcon("scale", Offset(w * 0.3f, h * 0.62f), w * 0.18f, Qn.Parch, f * seg(p, 0.3f, 0.4f), a.t)
            qIcon("check", Offset(w * 0.5f, h * 0.82f), w * 0.06f, Qn.Jade, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("rumuhal0", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("rumuhal0", 0, 1), Offset(w * 0.3f, h * 0.38f), f * seg(p, 0.35f, 0.5f))
        },
        { p, f ->
            veil131(f)
            val c1 = Offset(w * 0.72f, h * 0.62f)
            drawCircle(Qn.Rose, w * 0.08f, c1, alpha = f, style = Stroke(w * 0.008f))
            drawRect(Qn.Rose, Offset(c1.x - w * 0.055f, c1.y - w * 0.055f), Size(w * 0.11f, w * 0.11f), alpha = f, style = Stroke(w * 0.008f))
            qIcon("cross", c1, w * 0.12f, Qn.Rose, f * seg(p, 0.25f, 0.35f), a.t)
            val c2 = Offset(w * 0.28f, h * 0.62f)
            val path = Path().apply { moveTo(c2.x, c2.y); for (k in 1..30) { val an = k * 0.5f; lineTo(c2.x + kotlin.math.cos(an) * k * w * 0.003f, c2.y + kotlin.math.sin(an) * k * w * 0.003f) } }
            drawPath(path, Qn.Gold, alpha = f * seg(p, 0.45f, 0.6f), style = Stroke(w * 0.005f))
            tagAt(a.tag("rumuhal1", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("rumuhal1", 0, 1), Offset(w * 0.28f, h * 0.38f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val back = seg(p, 0.45f, 0.75f)
            drawCircle(Dim145, w * 0.05f, Offset(mix(w * 0.75f, w * 0.38f, back), h * 0.62f), alpha = f)
            drawRect(Qn.Gold, Offset(w * 0.15f, h * 0.56f), Size(w * 0.18f, h * 0.12f), alpha = f, style = Stroke(w * 0.008f))
            tagAt(a.tag("rumuhal2", 0, 0), Offset(w * 0.75f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rumuhal2", 0, 1), Offset(w * 0.24f, h * 0.4f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("lawbook", Offset(w * 0.72f, h * 0.62f), w * 0.16f, Qn.Gold, f, a.t)
            qIcon("check", Offset(w * 0.3f, h * 0.62f), w * 0.1f, Qn.Jade, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("rumuhal3", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("rumuhal3", 0, 1), Offset(w * 0.3f, h * 0.38f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ ru-tawatur ═════════════
internal fun DrawScope.rutawaturScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "rutawatur", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.72f, h * 0.5f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            for (k in 0 until 5) figure(Offset(w * (0.42f - 0.07f * k), h * 0.88f), h * 0.12f, Qn.Person, f * seg(p, 0.45f, 0.55f))
            tagAt(a.tag("rutawatur0", 0, 0), Offset(w * 0.72f, h * 0.76f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("rutawatur0", 0, 1), Offset(w * 0.28f, h * 0.6f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            for (r in 0 until 3) for (k in 0 until 10) figure(Offset(w * (0.9f - 0.085f * k), h * (0.66f + 0.1f * r)), h * 0.07f, Qn.Person, f * seg(p, 0.05f + 0.02f * (k + r), 0.15f + 0.02f * (k + r)))
            tagAt(a.tag("rutawatur1", 0, 0), Offset(w * 0.72f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rutawatur1", 0, 1), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
            tagAt(a.tag("rutawatur1", 0, 2), Offset(w * 0.28f, h * 0.3f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("cup", Offset(w * 0.72f, h * 0.62f), w * 0.14f, Qn.Parch, f, a.t)
            softGlow(Offset(w * 0.72f, h * 0.6f), w * 0.12f, Qn.GoldLight, f * seg(p, 0.3f, 0.5f) * 0.5f)
            for (k in 0 until 12) figure(Offset(w * (0.5f - 0.035f * k), h * 0.88f), h * 0.09f, Qn.Person, f * seg(p, 0.4f + 0.02f * k, 0.5f + 0.02f * k))
            tagAt(a.tag("rutawatur2", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rutawatur2", 0, 1), Offset(w * 0.3f, h * 0.6f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("kaaba", Offset(w * 0.25f, h * 0.66f), w * 0.14f, Qn.Parch, f * seg(p, 0.4f, 0.5f), a.t)
            for (k in 0 until 8) {
                val an = 2.2f + k * 0.25f
                val c = Offset(w * 0.25f + kotlin.math.cos(an) * w * 0.55f, h * 0.66f - kotlin.math.sin(an) * h * 0.3f)
                drawCircle(Qn.Parch, w * 0.012f, c, alpha = f)
                drawLine(Qn.Gold, c, Offset(w * 0.25f, h * 0.66f), w * 0.002f, alpha = f * seg(p, 0.3f, 0.5f) * 0.6f)
            }
            tagAt(a.tag("rutawatur3", 0, 0), Offset(w * 0.72f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rutawatur3", 0, 1), Offset(w * 0.25f, h * 0.88f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ru-taeed ═════════════
internal fun DrawScope.rutaeedScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "rutaeed", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            tagAt(a.tag("rutaeed0", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            val light = Offset(w * 0.5f, h * 0.55f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            qIcon("check", Offset(w * 0.5f, h * 0.8f), w * 0.07f, Qn.Jade, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("rutaeed0", 0, 1), Offset(w * 0.25f, h * 0.7f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            qIcon("crown", Offset(w * 0.78f, h * 0.5f), w * 0.08f, Qn.Gold, f * (1f - seg(p, 0.3f, 0.5f) * 0.6f), a.t)
            qIcon("crown", Offset(w * 0.6f, h * 0.5f), w * 0.08f, Qn.Gold, f * (1f - seg(p, 0.3f, 0.5f) * 0.6f), a.t)
            qIcon("book", Offset(w * 0.25f, h * 0.62f), w * 0.14f, Qn.Gold, f * seg(p, 0.5f, 0.6f), a.t)
            softGlow(Offset(w * 0.25f, h * 0.62f), w * 0.15f, Qn.GoldLight, f * seg(p, 0.55f, 0.7f) * 0.5f)
            tagAt(a.tag("rutaeed1", 0, 0), Offset(w * 0.7f, h * 0.32f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rutaeed1", 0, 1), Offset(w * 0.25f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 9) figure(Offset(w * (0.9f - 0.07f * k), h * 0.88f), h * 0.1f, Qn.Person, f * seg(p, 0.05f + 0.03f * k, 0.15f + 0.03f * k))
            sirajMunir(Offset(w * 0.25f, h * 0.45f), w * 0.01f, f * seg(p, 0.4f, 0.55f), a.t, named = false)
            drawLine(Qn.GoldLight, Offset(w * 0.25f, h * 0.45f), Offset(w * 0.25f, h * 0.15f), w * 0.004f, alpha = f * seg(p, 0.6f, 0.8f) * 0.6f)
            tagAt(a.tag("rutaeed2", 0, 0), Offset(w * 0.68f, h * 0.5f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("rutaeed2", 0, 1), Offset(w * 0.25f, h * 0.3f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF8A8F9A), Offset(w * 0.66f, h * 0.58f), Size(w * 0.12f, h * 0.16f), alpha = f)
            for (k in 0 until 3) drawLine(Color(0xFF5A606A), Offset(w * 0.66f, h * (0.62f + 0.04f * k)), Offset(w * 0.78f, h * (0.62f + 0.04f * k)), w * 0.004f, alpha = f)
            qIcon("wheat", Offset(w * 0.55f, h * 0.7f), w * 0.07f, Qn.Gold, f * seg(p, 0.15f, 0.25f), a.t)
            softGlow(Offset(w * 0.25f, h * 0.35f), w * 0.15f, Qn.GoldLight, f * seg(p, 0.45f, 0.7f) * 0.6f)
            tagAt(a.tag("rutaeed3", 0, 0), Offset(w * 0.72f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rutaeed3", 0, 1), Offset(w * 0.25f, h * 0.55f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ru-tathniya ═════════════
internal fun DrawScope.rutathniyaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "rutathniya", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.5f, h * 0.62f), w * 0.22f, Qn.Parch, f, a.t)
            tagAt(a.tag("rutathniya0", 0, 0), Offset(w * 0.72f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("rutathniya0", 0, 1), Offset(w * 0.5f, h * 0.44f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
            tagAt(a.tag("rutathniya0", 0, 2), Offset(w * 0.28f, h * 0.84f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val top = Offset(w * 0.5f, h * 0.3f)
            drawCircle(Qn.GoldLight, w * 0.015f, top, alpha = f)
            drawLine(Qn.Parch, top, Offset(w * 0.75f, h * 0.55f), w * 0.004f, alpha = f * seg(p, 0.05f, 0.2f))
            drawLine(Qn.Parch, top, Offset(w * 0.25f, h * 0.55f), w * 0.004f, alpha = f * seg(p, 0.25f, 0.4f))
            drawLine(Qn.Parch, Offset(w * 0.25f, h * 0.6f), Offset(w * 0.25f, h * 0.72f), w * 0.004f, alpha = f * seg(p, 0.5f, 0.6f))
            tagAt(a.tag("rutathniya1", 0, 0), Offset(w * 0.75f, h * 0.6f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("rutathniya1", 0, 1), Offset(w * 0.25f, h * 0.6f), f * seg(p, 0.25f, 0.4f))
            tagAt(a.tag("rutathniya1", 0, 2), Offset(w * 0.25f, h * 0.78f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("rutathniya2", 0, 0), Offset(w * 0.75f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            qIcon("cross", Offset(w * 0.75f, h * 0.66f), w * 0.06f, Qn.Rose, f * seg(p, 0.3f, 0.4f), a.t)
            sirajMunir(Offset(w * 0.28f, h * 0.6f), w * 0.012f, f * seg(p, 0.45f, 0.6f), a.t, named = false)
            tagAt(a.tag("rutathniya2", 0, 1), Offset(w * 0.28f, h * 0.44f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.5f, h * 0.88f), h * 0.18f, Qn.Person, f, lean = 0.1f)
            for (k in 0 until 2) figure(Offset(w * (0.75f + 0.08f * k), h * 0.88f), h * 0.12f, Dim145, f * seg(p, 0.45f, 0.55f))
            for (k in 0 until 2) figure(Offset(w * (0.25f - 0.08f * k), h * 0.88f), h * 0.12f, Qn.Person, f * seg(p, 0.1f, 0.2f))
            tagAt(a.tag("rutathniya3", 0, 0), Offset(w * 0.25f, h * 0.6f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
            tagAt(a.tag("rutathniya3", 0, 1), Offset(w * 0.78f, h * 0.6f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
    )
}
