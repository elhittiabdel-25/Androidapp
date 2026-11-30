package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 179 (2026-11-30): «عيادة الملحدين» of Dr Haitham Talaat, part 9 (last): Muslim philosophers, Hayy ibn Yaqzan,
 * the size of the universe, the human zoos, Izetbegovic, science and religion. Rows read right to left; tags with the
 * Name of Allah sit at the top. Codex: prophets never drawn (names only); no animals drawn; Allah never drawn.
 */

private fun DrawScope.cage179(c: Offset, s: Float, alpha: Float) {
    drawRect(Color(0xFF5A5A60), Offset(c.x - s * 0.5f, c.y - s * 0.6f), Size(s, s * 0.06f), alpha = alpha)
    drawRect(Color(0xFF5A5A60), Offset(c.x - s * 0.5f, c.y + s * 0.4f), Size(s, s * 0.06f), alpha = alpha)
    for (k in 0..6) {
        val x = c.x - s * 0.5f + s * k / 6f
        drawLine(Color(0xFF8A8A90), Offset(x, c.y - s * 0.57f), Offset(x, c.y + s * 0.43f), s * 0.025f, alpha = alpha)
    }
}

// ═════════════ ay-falasifa ═════════════
internal fun DrawScope.ayfalasifaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayfalasifa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) qIcon("book", Offset(w * (0.75f - 0.25f * k), h * 0.66f), w * 0.1f, Qn.Parch, f, a.t)
            for (k in 0 until 2) drawLine(Qn.Rose, Offset(w * (0.68f - 0.25f * k), h * 0.6f), Offset(w * (0.57f - 0.25f * k), h * 0.72f), w * 0.005f, alpha = f * seg(p, 0.45f, 0.55f))
            tagAt(a.tag("ayfalasifa0", 0, 0), Offset(w * 0.6f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayfalasifa0", 0, 1), Offset(w * 0.3f, h * 0.84f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.75f, h * 0.5f), w * 0.09f, a, "ayfalasifa1", 0, f * seg(p, 0.05f, 0.25f))
            qIcon("scroll", Offset(w * 0.45f, h * 0.7f), w * 0.1f, Qn.Parch, f * seg(p, 0.3f, 0.4f), a.t)
            qIcon("lawbook", Offset(w * 0.22f, h * 0.7f), w * 0.1f, Qn.Gold, f * seg(p, 0.5f, 0.6f), a.t)
            drawLine(Qn.Gold, Offset(w * 0.5f, h * 0.7f), Offset(w * 0.28f, h * 0.7f), w * 0.004f, alpha = f * seg(p, 0.6f, 0.7f))
            tagAt(a.tag("ayfalasifa1", 0, 1), Offset(w * 0.45f, h * 0.88f), f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("ayfalasifa1", 0, 2), Offset(w * 0.22f, h * 0.5f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.75f, h * 0.5f), w * 0.09f, a, "ayfalasifa2", 0, f * seg(p, 0.05f, 0.25f))
            qIcon("grave", Offset(w * 0.45f, h * 0.74f), w * 0.12f, Qn.Parch, f * seg(p, 0.25f, 0.35f), a.t)
            qIcon("cross", Offset(w * 0.45f, h * 0.6f), w * 0.06f, Qn.Rose, f * seg(p, 0.35f, 0.45f), a.t)
            tagAt(a.tag("ayfalasifa2", 0, 1), Offset(w * 0.45f, h * 0.88f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
            tagAt(a.tag("ayfalasifa2", 0, 2), Offset(w * 0.2f, h * 0.36f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.88f), h * 0.17f, Qn.Person, f)
            qIcon("cup", Offset(w * 0.35f, h * 0.7f), w * 0.1f, Qn.Parch, f * seg(p, 0.35f, 0.45f), a.t)
            tagAt(a.tag("ayfalasifa3", 0, 0), Offset(w * 0.72f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayfalasifa3", 0, 1), Offset(w * 0.35f, h * 0.5f), f * seg(p, 0.4f, 0.55f))
        },
    )
}

// ═════════════ ay-hayy ═════════════
internal fun DrawScope.ayhayyScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun island(alpha: Float) {
        for (k in 0 until 5) drawLine(Color(0xFF3E6A8A), Offset(0f, h * (0.8f + 0.04f * k)), Offset(w, h * (0.8f + 0.04f * k)), w * 0.012f, alpha = alpha * 0.7f)
        drawOval(Color(0xFF7A6A4A), Offset(w * 0.25f, h * 0.76f), Size(w * 0.5f, h * 0.1f), alpha = alpha)
        qIcon("tree", Offset(w * 0.62f, h * 0.7f), w * 0.12f, Qn.Jade, alpha, 0f)
    }
    film98(a, "ayhayy", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.72f, h * 0.5f), w * 0.09f, a, "ayhayy0", 0, f * seg(p, 0.05f, 0.25f))
            qIcon("book", Offset(w * 0.3f, h * 0.6f), w * 0.14f, Qn.Parch, f * seg(p, 0.4f, 0.5f), a.t)
            tagAt(a.tag("ayhayy0", 0, 1), Offset(w * 0.3f, h * 0.38f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("ayhayy1", 0, 1), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
            island(f)
            figure(Offset(w * 0.45f, h * 0.78f), h * 0.14f, Qn.Person, f, lean = -0.2f * seg(p, 0.4f, 0.6f))
            for (k in 0 until 12) drawCircle(Qn.GoldLight, w * 0.005f, Offset(w * (0.08f + 0.075f * k), h * (0.25f + 0.06f * ((k * 7) % 4))), alpha = f * seg(p, 0.3f, 0.5f) * (0.5f + 0.5f * kotlin.math.sin(a.t * 2f + k)))
            tagAt(a.tag("ayhayy1", 0, 0), Offset(w * 0.75f, h * 0.6f), f * seg(p, 0.05f, 0.2f))
        },
        { p, f ->
            veil131(f)
            island(f)
            figure(Offset(w * 0.45f, h * 0.78f), h * 0.14f, Qn.Person, f)
            softGlow(Offset(w * 0.45f, h * 0.68f), w * 0.08f, Qn.GoldLight, f * 0.6f)
            qIcon("cross", Offset(w * 0.5f, h * 0.36f), w * 0.07f, Qn.Rose, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("ayhayy2", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFFB09A70), Offset(0f, h * 0.74f), Size(w, h * 0.26f), alpha = f * 0.7f)
            for (k in 0 until 4) drawOval(Color(0xFF6A5A40), Offset(w * (0.82f - 0.14f * k), h * (0.8f + 0.03f * (k % 2))), Size(w * 0.04f, h * 0.025f), alpha = f * seg(p, 0.1f + 0.08f * k, 0.2f + 0.08f * k))
            qIcon("child", Offset(w * 0.22f, h * 0.7f), w * 0.1f, Qn.Parch, f, a.t)
            tagAt(a.tag("ayhayy3", 0, 0), Offset(w * 0.7f, h * 0.6f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayhayy3", 0, 1), Offset(w * 0.25f, h * 0.44f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ay-hajm ═════════════
internal fun DrawScope.ayhajmScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayhajm", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 30) drawCircle(Qn.Parch, w * 0.004f, Offset(w * ((k * 0.37f) % 1f), h * (0.15f + 0.55f * ((k * 0.61f) % 1f))), alpha = f * 0.6f)
            softGlow(Offset(w * 0.7f, h * 0.35f), w * 0.25f, Color(0xFF7A6AB0), f * 0.4f)
            drawCircle(Color(0xFF3E7A9A), w * 0.015f, Offset(w * 0.25f, h * 0.72f), alpha = f * seg(p, 0.45f, 0.55f))
            tagAt(a.tag("ayhajm0", 0, 0), Offset(w * 0.7f, h * 0.18f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayhajm0", 0, 1), Offset(w * 0.25f, h * 0.86f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            qIcon("scale", Offset(w * 0.5f, h * 0.62f), w * 0.3f, Qn.Gold, f, a.t)
            drawCircle(Color(0xFF7A6AB0), w * 0.08f, Offset(w * 0.62f, h * 0.6f), alpha = f * 0.6f)
            qIcon("cross", Offset(w * 0.5f, h * 0.4f), w * 0.07f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("ayhajm1", 0, 0), Offset(w * 0.72f, h * 0.28f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayhajm1", 0, 1), Offset(w * 0.3f, h * 0.28f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            heart12(Offset(w * 0.75f, h * 0.6f), w * 0.08f, Qn.Gold, f, fill = true)
            qIcon("mountain", Offset(w * 0.45f, h * 0.7f), w * 0.2f, Dim145, f * seg(p, 0.3f, 0.4f), a.t)
            qIcon("key", Offset(w * 0.18f, h * 0.62f), w * 0.08f, Qn.Gold, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("ayhajm2", 0, 0), Offset(w * 0.75f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("ayhajm2", 0, 1), Offset(w * 0.45f, h * 0.42f), f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("ayhajm2", 0, 2), Offset(w * 0.18f, h * 0.44f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 5) drawRect(Qn.Parch, Offset(w * (0.12f + 0.16f * k), h * (0.48f - 0.04f * (k % 2))), Size(w * 0.12f, h * (0.4f + 0.04f * (k % 2))), alpha = f * 0.35f)
            qIcon("child", Offset(w * 0.5f, h * 0.76f), w * 0.08f, Qn.Parch, f * seg(p, 0.45f, 0.55f), a.t)
            softGlow(Offset(w * 0.5f, h * 0.76f), w * 0.1f, Qn.GoldLight, f * seg(p, 0.5f, 0.65f) * 0.6f)
            tagAt(a.tag("ayhajm3", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayhajm3", 0, 1), Offset(w * 0.5f, h * 0.6f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ay-hadiqa ═════════════
internal fun DrawScope.ayhadiqaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayhadiqa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                val c = Offset(w * (0.75f - 0.25f * k), h * 0.66f)
                figure(c + Offset(0f, h * 0.18f), h * 0.13f, Dim145, f * seg(p, 0.1f + 0.1f * k, 0.2f + 0.1f * k))
                cage179(c, w * 0.2f, f * seg(p, 0.35f + 0.08f * k, 0.45f + 0.08f * k))
            }
            tagAt(a.tag("ayhadiqa0", 0, 0), Offset(w * 0.6f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ayhadiqa0", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 5) drawCircle(Dim145, w * 0.02f, Offset(w * (0.85f - 0.17f * k), h * 0.62f), alpha = f * seg(p, 0.1f + 0.06f * k, 0.2f + 0.06f * k))
            for (k in 0 until 4) drawLine(Dim145, Offset(w * (0.83f - 0.17f * k), h * 0.62f), Offset(w * (0.7f - 0.17f * k), h * 0.62f), w * 0.004f, alpha = f * seg(p, 0.3f, 0.5f))
            qIcon("cross", Offset(w * 0.5f, h * 0.8f), w * 0.07f, Qn.Rose, f * seg(p, 0.65f, 0.75f), a.t)
            tagAt(a.tag("ayhadiqa1", 0, 0), Offset(w * 0.68f, h * 0.4f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Ember)
            tagAt(a.tag("ayhadiqa1", 0, 1), Offset(w * 0.35f, h * 0.26f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.78f, h * 0.76f), w * 0.16f, Qn.Parch, f * seg(p, 0.05f, 0.15f), a.t)
            val go = seg(p, 0.2f, 0.6f)
            figure(Offset(mix(w * 0.7f, w * 0.35f, go), h * 0.88f), h * 0.14f, Dim145, f, walk = a.t * 2f * (1f - seg(p, 0.6f, 0.65f)))
            cage179(Offset(w * 0.3f, h * 0.7f), w * 0.22f, f * seg(p, 0.6f, 0.7f))
            tagAt(a.tag("ayhadiqa2", 0, 0), Offset(w * 0.4f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayhadiqa2", 0, 1), Offset(w * 0.78f, h * 0.52f), f * seg(p, 0.15f, 0.3f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 7) figure(Offset(w * (0.85f - 0.11f * k), h * 0.88f), h * 0.14f, listOf(Qn.Person, Color(0xFF8A6A4A), Color(0xFFC9A46A), Qn.Person, Color(0xFF6A4A3A), Color(0xFFB08A60), Qn.Person)[k], f * seg(p, 0.05f + 0.04f * k, 0.15f + 0.04f * k))
            drawLine(Qn.Gold, Offset(w * 0.15f, h * 0.68f), Offset(w * 0.85f, h * 0.68f), w * 0.004f, alpha = f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("ayhadiqa3", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Jade)
            tagAt(a.tag("ayhadiqa3", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ay-bijovich ═════════════
internal fun DrawScope.aybijovichScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aybijovich", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            tagAt(a.tag("aybijovich0", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            plain97(Offset(w * 0.72f, h * 0.55f), w * 0.09f, a, "aybijovich0", 2, f * seg(p, 0.55f, 0.75f))
            moodFigure153(Offset(w * 0.3f, h * 0.88f), h * 0.17f, 0, f * seg(p, 0.25f, 0.35f))
            tagAt(a.tag("aybijovich0", 0, 1), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.25f, 0.4f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                val x = w * (0.78f - 0.28f * k)
                softGlow(Offset(x, h * 0.6f), w * 0.07f, Qn.GoldLight, f * seg(p, 0.1f + 0.15f * k, 0.25f + 0.15f * k) * 0.7f)
                tagAt(a.tag("aybijovich1", 0, k), Offset(x, h * 0.44f), f * seg(p, 0.1f + 0.15f * k, 0.25f + 0.15f * k), ink = ArtInk.Gold)
            }
            tagAt(a.tag("aybijovich1", 0, 3), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.72f, h * 0.62f), w * 0.14f, Qn.Parch, f, a.t)
            qIcon("scale", Offset(w * 0.3f, h * 0.64f), w * 0.2f, Qn.Gold, f * seg(p, 0.3f, 0.4f), a.t)
            tagAt(a.tag("aybijovich2", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aybijovich2", 0, 1), Offset(w * 0.3f, h * 0.38f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            tagAt(a.tag("aybijovich2", 0, 2), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            drawLine(Qn.Parch, Offset(w * 0.05f, h * 0.78f), Offset(w * 0.95f, h * 0.78f), w * 0.005f, alpha = f * 0.6f)
            val x = mix(w * 0.95f, w * 0.05f, (a.t * 0.2f) % 1f)
            drawRect(Dim145, Offset(x, h * 0.72f), Size(w * 0.2f, h * 0.05f), alpha = f)
            qIcon("cross", Offset(w * 0.5f, h * 0.5f), w * 0.07f, Qn.Rose, f * seg(p, 0.3f, 0.4f), a.t)
            tagAt(a.tag("aybijovich3", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aybijovich3", 0, 1), Offset(w * 0.28f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ay-ilmdin ═════════════
internal fun DrawScope.ayilmdinScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayilmdin", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            drawCircle(Qn.Parch, w * 0.16f, Offset(w * 0.68f, h * 0.62f), alpha = f * 0.6f, style = Stroke(w * 0.005f))
            qIcon("light", Offset(w * 0.68f, h * 0.62f), w * 0.1f, Qn.Parch, f, a.t)
            softGlow(Offset(w * 0.25f, h * 0.5f), w * 0.1f, Qn.GoldLight, f * seg(p, 0.45f, 0.6f) * 0.6f)
            tagAt(a.tag("ayilmdin0", 0, 0), Offset(w * 0.68f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayilmdin0", 0, 1), Offset(w * 0.25f, h * 0.32f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.72f, h * 0.62f), w * 0.14f, Qn.Gold, f * seg(p, 0.05f, 0.2f), a.t)
            qIcon("eye", Offset(w * 0.28f, h * 0.62f), w * 0.14f, Qn.Parch, f * seg(p, 0.35f, 0.5f), a.t)
            tagAt(a.tag("ayilmdin1", 0, 0), Offset(w * 0.72f, h * 0.38f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("ayilmdin1", 0, 1), Offset(w * 0.28f, h * 0.38f), f * seg(p, 0.35f, 0.5f))
        },
        { p, f ->
            veil131(f)
            val c = Offset(w * 0.5f, h * 0.64f)
            for (r in 1..3) {
                drawCircle(Dim145, w * 0.07f * r, c, alpha = f * 0.5f, style = Stroke(w * 0.003f))
                val an = a.t * (1f / r)
                drawCircle(Qn.Parch, w * 0.012f, c + Offset(kotlin.math.cos(an) * w * 0.07f * r, kotlin.math.sin(an) * w * 0.07f * r), alpha = f)
            }
            tagAt(a.tag("ayilmdin2", 0, 0), Offset(w * 0.72f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayilmdin2", 0, 1), Offset(w * 0.3f, h * 0.3f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val c = Offset(w * 0.6f, h * 0.62f)
            drawCircle(Qn.Parch, w * 0.12f, c, alpha = f, style = Stroke(w * 0.01f))
            drawLine(Qn.Parch, c, c + Offset(kotlin.math.cos(a.t) * w * 0.08f, kotlin.math.sin(a.t) * w * 0.08f), w * 0.008f, alpha = f)
            drawLine(Qn.Parch, c, c + Offset(kotlin.math.cos(a.t / 12f) * w * 0.05f, kotlin.math.sin(a.t / 12f) * w * 0.05f), w * 0.012f, alpha = f)
            qIcon("heart", Offset(w * 0.22f, h * 0.62f), w * 0.1f, Qn.Rose, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("ayilmdin3", 0, 0), Offset(w * 0.6f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayilmdin3", 0, 1), Offset(w * 0.25f, h * 0.4f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}
