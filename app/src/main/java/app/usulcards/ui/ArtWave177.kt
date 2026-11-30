package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 177 (2026-11-30): «عيادة الملحدين» of Dr Haitham Talaat, part 7: why the Quran. Rows read right to left.
 * Codex: the Prophet ﷺ only as his named light; Jibril only as a cool light; companions are roundels (Jubayr plain);
 * Maryam and the Prophet's wives appear only as their names; Allah never drawn.
 */

private fun DrawScope.mushaf177(c: Offset, s: Float, alpha: Float) {
    drawRect(Color(0xFF2E5A4A), Offset(c.x - s * 0.5f, c.y - s * 0.35f), Size(s, s * 0.7f), alpha = alpha)
    drawRect(Qn.Gold, Offset(c.x - s * 0.42f, c.y - s * 0.28f), Size(s * 0.84f, s * 0.56f), alpha = alpha, style = Stroke(s * 0.03f))
    drawCircle(Qn.Gold, s * 0.1f, c, alpha = alpha, style = Stroke(s * 0.03f))
}

// ═════════════ ay-hifz ═════════════
internal fun DrawScope.ayhifzScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayhifz", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            mushaf177(Offset(w * 0.5f, h * 0.6f), w * 0.3f, f)
            softGlow(Offset(w * 0.5f, h * 0.6f), w * 0.25f, Qn.GoldLight, f * seg(p, 0.4f, 0.6f) * 0.4f)
            tagAt(a.tag("ayhifz0", 0, 0), Offset(w * 0.72f, h * 0.3f), f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("ayhifz0", 0, 1), Offset(w * 0.3f, h * 0.3f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            mushaf177(Offset(w * 0.3f, h * 0.6f), w * 0.22f, f)
            for (k in 0 until 6) {
                val fly = seg(p, 0.15f + 0.06f * k, 0.5f + 0.06f * k)
                qIcon("coin", Offset(mix(w * 0.85f, w * 0.42f, fly), h * (0.5f + 0.04f * (k % 3))), w * 0.04f, Qn.Gold, f * fly * (1f - seg(p, 0.75f, 0.9f)), a.t)
            }
            tagAt(a.tag("ayhifz1", 0, 0), Offset(w * 0.75f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("ayhifz1", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val c = Offset(w * 0.5f, h * 0.62f)
            mushaf177(c, w * 0.3f, f)
            softGlow(c, w * 0.3f, Qn.GoldLight, f * 0.5f)
            tagAt(a.tag("ayhifz2", 0, 0), Offset(w * 0.72f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("ayhifz2", 0, 1), Offset(w * 0.3f, h * 0.3f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 8) {
                val x = w * (0.88f - 0.1f * k)
                figure(Offset(x, h * 0.9f), h * 0.12f, Qn.Person, f)
                softGlow(Offset(x, h * 0.8f), w * 0.03f, Qn.GoldLight, f * seg(p, 0.15f + 0.05f * k, 0.25f + 0.05f * k) * 0.8f)
            }
            mushaf177(Offset(w * 0.5f, h * 0.48f), w * 0.16f, f * seg(p, 0.6f, 0.75f))
            tagAt(a.tag("ayhifz3", 0, 0), Offset(w * 0.72f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayhifz3", 0, 1), Offset(w * 0.28f, h * 0.24f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ay-mana ═════════════
internal fun DrawScope.aymanaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aymana", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            mushaf177(Offset(w * 0.5f, h * 0.7f), w * 0.22f, f)
            for (k in 0 until 3) {
                val x = w * (0.75f - 0.25f * k)
                drawLine(Qn.Gold, Offset(w * 0.5f, h * 0.62f), Offset(x, h * 0.42f), w * 0.004f, alpha = f * seg(p, 0.1f + 0.2f * k, 0.2f + 0.2f * k))
                tagAt(a.tag("aymana0", 0, k), Offset(x, h * 0.34f), f * seg(p, 0.1f + 0.2f * k, 0.25f + 0.2f * k), ink = ArtInk.Gold)
            }
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 5) figure(Offset(w * (0.9f - 0.08f * k), h * 0.88f), h * 0.12f, Qn.Person, f)
            qIcon("scale", Offset(w * 0.4f, h * 0.62f), w * 0.26f, Qn.Gold, f * seg(p, 0.3f, 0.4f), a.t)
            tagAt(a.tag("aymana1", 0, 0), Offset(w * 0.75f, h * 0.56f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aymana1", 0, 1), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
            tagAt(a.tag("aymana1", 0, 2), Offset(w * 0.22f, h * 0.4f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) figure(Offset(w * (0.85f - 0.08f * k), h * 0.88f), h * 0.14f, Dim145, f)
            mushaf177(Offset(w * 0.3f, h * 0.66f), w * 0.2f, f)
            qIcon("cross", Offset(w * 0.55f, h * 0.66f), w * 0.07f, Qn.Rose, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("aymana2", 0, 0), Offset(w * 0.72f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aymana2", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF6A5A4A), Offset(w * 0.46f, h * 0.5f), Size(w * 0.08f, h * 0.4f), alpha = f)
            qIcon("coin", Offset(w * 0.25f, h * 0.5f), w * 0.08f, Qn.Gold, f, a.t)
            for (k in 0 until 3) figure(Offset(w * (0.88f - 0.08f * k), h * 0.9f), h * 0.14f, Qn.Person, f)
            tagAt(a.tag("aymana3", 0, 0), Offset(w * 0.25f, h * 0.32f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("aymana3", 0, 1), Offset(w * 0.5f, h * 0.4f), f * seg(p, 0.3f, 0.45f))
        },
    )
}

// ═════════════ ay-lafza ═════════════
internal fun DrawScope.aylafzaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aylafza", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 20) drawCircle(Qn.Parch, w * 0.006f, Offset(w * (0.1f + 0.042f * k), h * (0.6f + 0.08f * kotlin.math.sin(k * 1.3f))), alpha = f * 0.5f)
            softGlow(Offset(w * 0.5f, h * 0.6f), w * 0.06f, Qn.GoldLight, f * seg(p, 0.3f, 0.5f))
            drawCircle(Qn.Gold, w * 0.015f, Offset(w * 0.5f, h * 0.6f), alpha = f * seg(p, 0.3f, 0.5f))
            tagAt(a.tag("aylafza0", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("aylafza1", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            for (k in 0 until 5) {
                val x = w * (0.82f - 0.16f * k)
                drawRect(listOf(Qn.Jade, Qn.Gold, Qn.Rose, Color(0xFF6A8AB0), Qn.Parch)[k], Offset(x - w * 0.06f, h * 0.55f), Size(w * 0.12f, h * 0.06f), alpha = f * seg(p, 0.2f + 0.08f * k, 0.3f + 0.08f * k))
            }
            tagAt(a.tag("aylafza1", 0, 1), Offset(w * 0.82f, h * 0.75f), f * seg(p, 0.25f, 0.4f))
            tagAt(a.tag("aylafza1", 0, 2), Offset(w * 0.18f, h * 0.75f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("aylafza2", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            val split = seg(p, 0.35f, 0.7f)
            for (k in 0 until 7) drawRect(Dim145, Offset(w * 0.5f + (k - 3) * w * 0.11f * split - w * 0.04f, h * 0.58f), Size(w * 0.08f, h * 0.04f), alpha = f * seg(p, 0.3f, 0.4f))
            tagAt(a.tag("aylafza2", 0, 1), Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            mushaf177(Offset(w * 0.72f, h * 0.62f), w * 0.2f, f)
            figure(Offset(w * 0.3f, h * 0.88f), h * 0.17f, Qn.Person, f, lean = 0.2f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("aylafza3", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("aylafza3", 0, 1), Offset(w * 0.3f, h * 0.5f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ay-jubayr ═════════════
internal fun DrawScope.ayjubayrScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun waves(c: Offset, alpha: Float) {
        for (k in 1..3) drawArc(Qn.GoldLight, 150f, 60f, false, Offset(c.x - w * 0.06f * k, c.y - w * 0.06f * k), Size(w * 0.12f * k, w * 0.12f * k), alpha = alpha * (1f - 0.25f * k), style = Stroke(w * 0.006f))
    }
    film98(a, "ayjubayr", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            waves(Offset(w * 0.75f, h * 0.55f), f * seg(p, 0.2f, 0.4f))
            for (k in 0 until 4) figure(Offset(w * (0.42f - 0.08f * k), h * 0.88f), h * 0.14f, Qn.Person, f, lean = -0.15f * seg(p, 0.4f, 0.6f))
            tagAt(a.tag("ayjubayr0", 0, 0), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.75f, h * 0.48f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            waves(light, f * seg(p, 0.3f, 0.5f))
            plain97(Offset(w * 0.3f, h * 0.6f), w * 0.09f, a, "ayjubayr1", 0, f * seg(p, 0.05f, 0.25f))
            tagAt(a.tag("ayjubayr1", 0, 1), Offset(w * 0.55f, h * 0.84f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val c = Offset(w * 0.5f, h * 0.62f)
            val beat = 1f + 0.12f * kotlin.math.sin(a.t * 10f) * seg(p, 0.2f, 0.4f)
            heart12(c, w * 0.12f * beat, Qn.Rose, f, fill = true)
            softGlow(c, w * 0.2f, Qn.GoldLight, f * seg(p, 0.3f, 0.5f) * 0.5f)
            tagAt(a.tag("ayjubayr2", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            moon12(Offset(w * 0.8f, h * 0.2f), w * 0.04f, f)
            for (k in 0 until 3) figure(Offset(w * (0.75f - 0.06f * k), h * 0.88f), h * 0.14f, Dim145, f)
            figure(Offset(w * 0.25f, h * 0.88f), h * 0.13f, Dim145, f * seg(p, 0.45f, 0.55f), lean = -0.2f)
            qIcon("house", Offset(w * 0.12f, h * 0.8f), w * 0.14f, Qn.Parch, f * seg(p, 0.4f, 0.5f), a.t)
            tagAt(a.tag("ayjubayr3", 0, 0), Offset(w * 0.7f, h * 0.5f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ayjubayr3", 0, 1), Offset(w * 0.28f, h * 0.56f), f * seg(p, 0.5f, 0.65f))
        },
    )
}

// ═════════════ ay-ummi ═════════════
internal fun DrawScope.ayummiScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayummi", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.75f, h * 0.48f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            qIcon("hands", Offset(w * 0.5f, h * 0.74f), w * 0.1f, Qn.Parch, f * seg(p, 0.35f, 0.45f), a.t)
            qIcon("coin", Offset(w * 0.25f, h * 0.74f), w * 0.07f, Qn.Gold, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("ayummi0", 0, 0), Offset(w * 0.75f, h * 0.7f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayummi0", 0, 1), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("ayummi0", 0, 2), Offset(w * 0.25f, h * 0.88f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            qIcon("hourglass", Offset(w * 0.72f, h * 0.62f), w * 0.14f, Qn.Parch, f, a.t)
            mushaf177(Offset(w * 0.28f, h * 0.62f), w * 0.2f, f * seg(p, 0.55f, 0.65f))
            softGlow(Offset(w * 0.28f, h * 0.62f), w * 0.16f, Qn.GoldLight, f * seg(p, 0.55f, 0.7f) * 0.5f)
            tagAt(a.tag("ayummi1", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayummi1", 0, 1), Offset(w * 0.28f, h * 0.36f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawCircle(Qn.Parch, w * 0.18f, Offset(w * 0.6f, h * 0.62f), alpha = f * 0.6f, style = Stroke(w * 0.005f))
            revelation153(Offset(w * 0.6f, h * 0.62f), f * seg(p, 0.35f, 0.55f), a.t)
            tagAt(a.tag("ayummi2", 0, 0), Offset(w * 0.6f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("ayummi2", 0, 1), Offset(w * 0.25f, h * 0.84f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            veil131(f)
            angel98(Offset(w * 0.72f, h * 0.42f), w * 0.09f, f)
            val light = Offset(w * 0.3f, h * 0.6f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            drawLine(Color(0xFF9FC4E0), Offset(w * 0.66f, h * 0.46f), Offset(w * 0.34f, h * 0.58f), w * 0.004f, alpha = f * seg(p, 0.3f, 0.5f) * 0.7f)
            tagAt(a.tag("ayummi3", 0, 0), Offset(w * 0.72f, h * 0.24f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ay-istiqlal ═════════════
internal fun DrawScope.ayistiqlalScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayistiqlal", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.5f, h * 0.5f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            mood153(light, w * 0.15f, 0, f * seg(p, 0.2f, 0.4f))
            tagAt(a.tag("ayistiqlal0", 0, 0), Offset(w * 0.75f, h * 0.7f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Ember)
            tagAt(a.tag("ayistiqlal0", 0, 1), Offset(w * 0.25f, h * 0.7f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            mushaf177(Offset(w * 0.5f, h * 0.62f), w * 0.3f, f)
            tagAt(a.tag("ayistiqlal1", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.1f, 0.25f))
            qIcon("cross", Offset(w * 0.5f, h * 0.42f), w * 0.06f, Qn.Rose, f * seg(p, 0.45f, 0.55f), a.t)
        },
        { p, f ->
            veil131(f)
            mushaf177(Offset(w * 0.5f, h * 0.66f), w * 0.3f, f)
            for (k in 0 until 6) {
                val an = k * 1.047f + a.t * 0.3f
                tagAt(a.tag("ayistiqlal2", 0, 0), Offset(w * 0.5f + kotlin.math.cos(an) * w * 0.32f, h * 0.42f + kotlin.math.sin(an) * h * 0.1f), f * seg(p, 0.1f + 0.08f * k, 0.2f + 0.08f * k) * (if (k == 0) 1f else 0.55f), ink = ArtInk.Gold)
            }
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.5f, h * 0.62f), w * 0.2f, Qn.Parch, f, a.t)
            tagAt(a.tag("ayistiqlal3", 0, 0), Offset(w * 0.72f, h * 0.34f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayistiqlal3", 0, 1), Offset(w * 0.3f, h * 0.34f), f * seg(p, 0.3f, 0.45f))
        },
    )
}

// ═════════════ ay-mualim ═════════════
internal fun DrawScope.aymualimScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aymualim", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.6f, h * 0.88f), h * 0.17f, Dim145, f, lean = 0.2f)
            val hit = kotlin.math.abs(kotlin.math.sin(a.t * 4f))
            drawRect(Color(0xFF5A5A60), Offset(w * 0.38f, h * 0.78f), Size(w * 0.12f, h * 0.05f), alpha = f)
            drawLine(Qn.Parch, Offset(w * 0.52f, h * (0.66f + 0.06f * hit)), Offset(w * 0.44f, h * (0.74f + 0.03f * hit)), w * 0.01f, alpha = f)
            tagAt(a.tag("aymualim0", 0, 0), Offset(w * 0.72f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aymualim0", 0, 1), Offset(w * 0.44f, h * 0.6f), f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("aymualim0", 0, 2), Offset(w * 0.25f, h * 0.36f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.72f, h * 0.88f), h * 0.17f, Dim145, f)
            qIcon("child", Offset(w * 0.4f, h * 0.8f), w * 0.08f, Qn.Parch, f * seg(p, 0.35f, 0.45f), a.t)
            tagAt(a.tag("aymualim1", 0, 0), Offset(w * 0.72f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aymualim1", 0, 1), Offset(w * 0.4f, h * 0.6f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            veil131(f)
            qIcon("lock", Offset(w * 0.5f, h * 0.62f), w * 0.14f, Dim145, f, a.t)
            tagAt(a.tag("aymualim2", 0, 0), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("speech", Offset(w * 0.75f, h * 0.62f), w * 0.12f, Dim145, f, a.t)
            mushaf177(Offset(w * 0.28f, h * 0.62f), w * 0.2f, f * seg(p, 0.45f, 0.55f))
            tagAt(a.tag("aymualim3", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("aymualim3", 0, 1), Offset(w * 0.28f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ay-arastu ═════════════
internal fun DrawScope.ayarastuScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayarastu", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            tagAt(a.tag("ayarastu0", 0, 0), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.05f, 0.2f))
            for (k in 0 until 3) {
                val x = w * (0.75f - 0.25f * k)
                qIcon("book", Offset(x, h * 0.62f), w * 0.12f, Qn.Parch, f * seg(p, 0.2f + 0.15f * k, 0.3f + 0.15f * k), a.t)
                tagAt(a.tag("ayarastu0", 0, k + 1), Offset(x, h * 0.84f), f * seg(p, 0.2f + 0.15f * k, 0.35f + 0.15f * k))
            }
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.5f, h * 0.62f), w * 0.16f, Qn.Parch, f, a.t)
            qIcon("cross", Offset(w * 0.75f, h * 0.5f), w * 0.06f, Qn.Rose, f * seg(p, 0.2f, 0.3f), a.t)
            qIcon("cross", Offset(w * 0.25f, h * 0.5f), w * 0.06f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("ayarastu1", 0, 0), Offset(w * 0.75f, h * 0.36f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Ember)
            tagAt(a.tag("ayarastu1", 0, 1), Offset(w * 0.25f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            mushaf177(Offset(w * 0.5f, h * 0.62f), w * 0.28f, f)
            qIcon("check", Offset(w * 0.5f, h * 0.84f), w * 0.07f, Qn.Jade, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("ayarastu2", 0, 0), Offset(w * 0.72f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("ayarastu2", 0, 1), Offset(w * 0.3f, h * 0.3f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF6A5A4A), Offset(0f, h * 0.7f), Size(w, h * 0.3f), alpha = f * 0.8f)
            drawRect(Color(0xFF3E6A8A), Offset(w * 0.6f, h * 0.7f), Size(w * 0.4f, h * 0.06f), alpha = f)
            drawLine(Qn.Rose, Offset(w * 0.75f, h * 0.76f), Offset(w * 0.6f, h * 0.92f), w * 0.01f, alpha = f * seg(p, 0.1f, 0.25f) * 0.7f)
            qIcon("cloud", Offset(w * 0.25f, h * 0.24f), w * 0.12f, Qn.Parch, f * seg(p, 0.45f, 0.55f), a.t)
            for (k in 0 until 4) drawLine(Color(0xFF8FC6E0), Offset(w * (0.2f + 0.03f * k), h * (0.32f + 0.1f * seg(p, 0.55f, 0.75f))), Offset(w * (0.2f + 0.03f * k), h * (0.36f + 0.1f * seg(p, 0.55f, 0.75f))), w * 0.005f, alpha = f * seg(p, 0.55f, 0.65f))
            drawLine(Color(0xFF8FC6E0), Offset(w * 0.25f, h * 0.72f), Offset(w * 0.3f, h * 0.9f), w * 0.012f, alpha = f * seg(p, 0.7f, 0.85f))
            tagAt(a.tag("ayarastu3", 0, 0), Offset(w * 0.72f, h * 0.5f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ayarastu3", 0, 1), Offset(w * 0.38f, h * 0.6f), f * seg(p, 0.7f, 0.85f), ink = ArtInk.Jade)
        },
    )
}
