package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 156 (2026-11-29): occasions of revelation from al-Wadi'i, al-Ahzab: the wives asking for maintenance, «women
 * are not mentioned», Zayd sent to propose to Zaynab, the women who gave themselves, and the hijab (the wedding feast,
 * Sawda, and the several causes). Kit 153 vocabulary only. The Mothers of the Believers are roundels (with a covered
 * silhouette when they act); companions are roundels; the Prophet ﷺ only his named light; Allah is never drawn, and
 * His being above the seven heavens is shown only by the heavens themselves and the tag.
 */

private val Woman156 = Color(0xFFB8AEC8)

private fun DrawScope.curtain156(x: Float, q: Float, alpha: Float) {
    if (alpha <= 0.01f || q <= 0f) return
    val h = size.height
    drawRect(Color(0xFF6B4A5A), Offset(x - size.width * 0.12f * q, h * 0.2f), Size(size.width * 0.24f * q, h * 0.68f), alpha = alpha)
    for (k in 0 until 4) drawLine(Color(0xFF4A3040), Offset(x + size.width * 0.12f * q * (k / 2f - 0.75f), h * 0.2f), Offset(x + size.width * 0.12f * q * (k / 2f - 0.75f), h * 0.88f), size.width * 0.004f, alpha = alpha)
}

// ═════════════ as-nafaqa: «they ask me for maintenance» ═════════════
internal fun DrawScope.asnafaqaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "asnafaqa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.5f, h * 0.5f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, h * 0.12f))
            for (k in 0 until 6) {
                val ang = 3.4f + 2.6f * k / 5f
                woman153(Offset(w * 0.5f + w * 0.3f * kotlin.math.cos(ang), h * 0.78f + h * 0.05f * kotlin.math.sin(ang)), h * 0.14f, Woman156, f * seg(p, 0.05f, 0.2f), sit = 1f)
            }
            mood153(light, w * 0.1f, 0, f * seg(p, 0.5f, 0.7f))
            close97(Offset(w * 0.85f, h * 0.24f), w * 0.06f, a, "asnafaqa0", 0, 0, f * seg(p, 0.2f, 0.35f))
            close97(Offset(w * 0.15f, h * 0.24f), w * 0.06f, a, "asnafaqa0", 1, 1, f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("asnafaqa0", 0, 2), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.5f, h * 0.36f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            speech153(Offset(w * 0.5f, h * 0.46f), w * 0.05f, V153.Wave, f * seg(p, 0.02f, 0.12f), a.t, -1f)
            for (k in 0 until 3) sack153(Offset(w * (0.4f + 0.1f * k), h * 0.56f), w * 0.04f, 0.5f * f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("asnafaqa1", 0, 0), Offset(w * 0.5f, h * 0.66f), f * seg(p, 0.05f, 0.2f))
            close97(Offset(w * 0.78f, h * 0.78f), w * 0.06f, a, "asnafaqa1", 1, 3, f * seg(p, 0.45f, 0.6f))
            close97(Offset(w * 0.22f, h * 0.78f), w * 0.06f, a, "asnafaqa1", 2, 3, f * seg(p, 0.55f, 0.7f))
            close97(Offset(w * 0.86f, h * 0.56f), w * 0.05f, a, "asnafaqa0", 0, 0, f * seg(p, 0.45f, 0.6f))
            close97(Offset(w * 0.14f, h * 0.56f), w * 0.05f, a, "asnafaqa0", 1, 1, f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 6) {
                val x = w * (0.15f + 0.14f * k)
                woman153(Offset(x, h * 0.84f), h * 0.14f, Woman156, f, sit = 1f)
                speech153(Offset(x, h * 0.62f), w * 0.025f, V153.Wave, f * seg(p, 0.05f, 0.15f) * (1f - seg(p, 0.3f, 0.4f)), a.t, -1f)
            }
            qIcon("cross", Offset(w * 0.5f, h * 0.38f), w * 0.06f, Qn.Rose, f * seg(p, 0.1f, 0.25f), a.t)
            tagAt(a.tag("asnafaqa2", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.1f, 0.25f))
            val days = seg(p, 0.45f, 0.9f)
            for (k in 0 until 29) drawCircle(Qn.GoldLight, w * 0.008f, Offset(w * (0.1f + 0.028f * k), h * 0.5f), alpha = f * seg(days, k / 29f, (k + 1) / 29f))
            tagAt(a.tag("asnafaqa2", 0, 1), Offset(w * 0.5f, h * 0.62f) - Offset(0f, h * 0.02f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.5f, h * 0.42f)
            sirajMunir(light, w * 0.014f, f, a.t, nameAt = light + Offset(0f, -h * 0.13f))
            qIcon("cross", Offset(w * 0.75f, h * 0.7f), w * 0.06f, Qn.Rose, f * seg(p, 0.05f, 0.2f), a.t)
            tagAt(a.tag("asnafaqa3", 0, 0), Offset(w * 0.75f, h * 0.86f), f * seg(p, 0.05f, 0.2f))
            qIcon("book", Offset(w * 0.25f, h * 0.7f), w * 0.1f, Qn.Gold, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("asnafaqa3", 0, 1), Offset(w * 0.25f, h * 0.86f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ as-ummumara: «I see women are not mentioned» ═════════════
internal fun DrawScope.asummumaraScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "asummumara", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.72f, h * 0.3f), w * 0.07f, a, "asummumara0", 0, f * seg(p, 0.02f, 0.15f))
            woman153(Offset(w * 0.72f, h * 0.86f), h * 0.2f, Woman156, f * seg(p, 0.05f, 0.2f))
            val light = Offset(w * 0.26f, h * 0.5f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.13f))
            speech153(Offset(w * 0.6f, h * 0.62f), w * 0.05f, V153.Wave, f * seg(p, 0.15f, 0.25f), a.t, -1f)
            tagAt(a.tag("asummumara0", 0, 1), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("asummumara0", 0, 2), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            revelation153(Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.02f, 0.2f), a.t)
            for (k in 0 until 5) figure(Offset(w * (0.56f + 0.08f * k), h * 0.86f), h * 0.14f, Qn.Person, f * seg(p, 0.1f + 0.04f * k, 0.2f + 0.04f * k))
            for (k in 0 until 5) woman153(Offset(w * (0.12f + 0.08f * k), h * 0.86f), h * 0.14f, Woman156, f * seg(p, 0.1f + 0.04f * k, 0.2f + 0.04f * k))
            tagAt(a.tag("asummumara1", 0, 0), Offset(w * 0.5f, h * 0.48f), f * seg(p, 0.15f, 0.3f))
            tagAt(a.tag("asummumara1", 0, 1), Offset(w * 0.5f, h * 0.6f), f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("asummumara1", 0, 2), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 5) figure(Offset(w * (0.56f + 0.08f * k), h * 0.86f), h * 0.14f, Qn.Person, f)
            for (k in 0 until 5) woman153(Offset(w * (0.12f + 0.08f * k), h * 0.86f), h * 0.14f, Woman156, f)
            mercy153(Offset(w * 0.26f, h * 0.76f), f * seg(p, 0.1f, 0.3f), a.t)
            mercy153(Offset(w * 0.74f, h * 0.76f), f * seg(p, 0.1f, 0.3f), a.t)
            tagAt(a.tag("asummumara2", 0, 0), Offset(w * 0.74f, h * 0.36f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Gold)
            tagAt(a.tag("asummumara2", 0, 1), Offset(w * 0.26f, h * 0.36f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            drawLine(Qn.GoldLight, Offset(w * 0.3f, h * 0.56f), Offset(w * 0.7f, h * 0.56f), w * 0.008f, alpha = f * seg(p, 0.6f, 0.75f))
            tagAt(a.tag("asummumara2", 0, 2), Offset(w * 0.5f, h * 0.48f), f * seg(p, 0.65f, 0.8f))
        },
        { p, f ->
            veil131(f)
            drawLine(Qn.GoldLight, Offset(w * 0.8f, h * 0.5f), Offset(mix(w * 0.8f, w * 0.5f, seg(p, 0.05f, 0.25f)), h * 0.5f), w * 0.01f, StrokeCap.Round, alpha = f)
            tagAt(a.tag("asummumara3", 0, 0), Offset(w * 0.75f, h * 0.32f), f * seg(p, 0.05f, 0.2f))
            drawLine(Qn.GoldLight, Offset(w * 0.5f, h * 0.7f), Offset(w * 0.5f, mix(h * 0.7f, h * 0.52f, seg(p, 0.35f, 0.5f))), w * 0.01f, StrokeCap.Round, alpha = f)
            tagAt(a.tag("asummumara3", 0, 1), Offset(w * 0.5f, h * 0.82f), f * seg(p, 0.35f, 0.5f))
            seal153(Offset(w * 0.3f, h * 0.5f), w * 0.05f, 1, f * seg(p, 0.6f, 0.75f))
            tagAt(a.tag("asummumara3", 0, 2), Offset(w * 0.3f, h * 0.32f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ as-zaydkhitba: «until I consult my Lord» ═════════════
internal fun DrawScope.aszaydkhitbaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aszaydkhitba", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.78f, h * 0.48f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            speech153(Offset(w * 0.68f, h * 0.48f), w * 0.05f, V153.Wave, f * seg(p, 0.05f, 0.15f), a.t, -1f)
            val go = seg(p, 0.35f, 0.9f)
            plain97(Offset(mix(w * 0.56f, w * 0.38f, go), h * 0.5f), w * 0.07f, a, "aszaydkhitba0", 0, f * seg(p, 0.05f, 0.2f))
            close97(Offset(w * 0.16f, h * 0.34f), w * 0.07f, a, "aszaydkhitba0", 1, 3, f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("aszaydkhitba0", 0, 2), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.15f, 0.3f))
        },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.24f, h * 0.86f), h * 0.2f, Woman156, f, sit = 1f)
            figure(Offset(w * 0.62f, h * 0.86f), h * 0.22f, Qn.Person, f)
            plain97(Offset(w * 0.62f, h * 0.36f), w * 0.07f, a, "aszaydkhitba0", 0, f)
            speech153(Offset(w * 0.52f, h * 0.62f), w * 0.05f, V153.Wave, f * seg(p, 0.4f, 0.5f), a.t, -1f)
            tagAt(a.tag("aszaydkhitba1", 0, 0), Offset(w * 0.78f, h * 0.6f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aszaydkhitba1", 0, 1), Offset(w * 0.38f, h * 0.46f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val go = seg(p, 0.3f, 0.7f)
            qIcon("mat", Offset(w * 0.3f, h * 0.86f), w * 0.16f, Qn.GoldLight, f * seg(p, 0.2f, 0.35f), a.t)
            woman153(Offset(mix(w * 0.7f, w * 0.3f, go), h * 0.86f), h * mix(0.2f, 0.16f, seg(p, 0.7f, 0.8f)), Woman156, f, sit = seg(p, 0.7f, 0.8f), lean = 0.06f * (1f - seg(p, 0.7f, 0.8f)))
            dua153(Offset(w * 0.3f, h * 0.6f), w * 0.06f, Qn.GoldLight, f * seg(p, 0.8f, 0.9f), a.t)
            tagAt(a.tag("aszaydkhitba2", 0, 0), Offset(w * 0.6f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("aszaydkhitba2", 0, 1), Offset(w * 0.3f, h * 0.36f) - Offset(0f, h * 0.1f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 7) {
                val r = w * (0.12f + 0.06f * k)
                drawArc(Qn.GoldLight, 200f, 140f, false, Offset(w * 0.5f - r, h * 0.92f - r), Size(r * 2f, r * 2f), alpha = f * 0.6f * seg(p, 0.05f + 0.06f * k, 0.12f + 0.06f * k), style = Stroke(w * 0.005f))
            }
            close97(Offset(w * 0.5f, h * 0.8f), w * 0.07f, a, "aszaydkhitba0", 1, 3, f)
            tagAt(a.tag("aszaydkhitba3", 0, 0), Offset(w * 0.5f, h * 0.1f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
            tagAt(a.tag("aszaydkhitba3", 0, 1), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ as-wahabna: «does a woman give herself?» ═════════════
internal fun DrawScope.aswahabnaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aswahabna", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.72f, h * 0.4f), w * 0.08f, a, "aswahabna0", 0, 3, f * seg(p, 0.02f, 0.15f))
            mood153(Offset(w * 0.72f, h * 0.4f), w * 0.12f, 2, 0.6f * f * seg(p, 0.2f, 0.4f))
            tagAt(a.tag("aswahabna0", 0, 1), Offset(w * 0.72f, h * 0.62f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Ember)
            for (k in 0 until 2) woman153(Offset(w * (0.2f + 0.12f * k), h * 0.86f), h * 0.18f, Woman156, f * seg(p, 0.4f, 0.55f))
            tagAt(a.tag("aswahabna0", 0, 2), Offset(w * 0.28f, h * 0.36f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            revelation153(Offset(w * 0.5f, h * 0.5f), f * seg(p, 0.02f, 0.2f), a.t)
            val light = Offset(w * 0.5f, h * 0.5f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, h * 0.12f))
            tagAt(a.tag("aswahabna1", 0, 0), Offset(w * 0.78f, h * 0.36f), f * seg(p, 0.15f, 0.3f))
            tagAt(a.tag("aswahabna1", 0, 1), Offset(w * 0.22f, h * 0.36f), f * seg(p, 0.3f, 0.45f))
            qIcon("check", Offset(w * 0.5f, h * 0.78f), w * 0.06f, Qn.Leaf, f * seg(p, 0.55f, 0.7f), a.t)
            tagAt(a.tag("aswahabna1", 0, 2), Offset(w * 0.5f, h * 0.9f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.68f, h * 0.44f), w * 0.08f, a, "aswahabna0", 0, 3, f)
            speech153(Offset(w * 0.56f, h * 0.44f), w * 0.06f, V153.Wave, f * seg(p, 0.05f, 0.15f), a.t, -1f)
            val light = Offset(w * 0.26f, h * 0.44f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            tagAt(a.tag("aswahabna2", 0, 0), Offset(w * 0.5f, h * 0.76f), f * seg(p, 0.1f, 0.25f))
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.72f, h * 0.4f), w * 0.12f, Qn.Gold, f * seg(p, 0.02f, 0.15f), a.t)
            tagAt(a.tag("aswahabna3", 0, 0), Offset(w * 0.72f, h * 0.66f), f * seg(p, 0.05f, 0.2f))
            for (k in 0 until 4) {
                val c = Offset(w * 0.3f, h * (0.24f + 0.12f * k))
                drawCircle(if (k == 2) V153.Weak else Qn.GoldLight, w * 0.02f, c, alpha = f * seg(p, 0.25f + 0.05f * k, 0.35f + 0.05f * k), style = Stroke(w * 0.006f))
            }
            tagAt(a.tag("aswahabna3", 0, 1), Offset(w * 0.46f, h * 0.48f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
            tagAt(a.tag("aswahabna3", 0, 2), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ as-hijab: «and he let down the curtain» ═════════════
internal fun DrawScope.ashijabScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ashijab", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.5f, h * 0.6f), w * 0.4f, Qn.Parch, f, a.t)
            val leave = seg(p, 0.1f, 0.6f)
            for (k in 0 until 4) figure(Offset(mix(w * 0.44f, w * -0.1f, leave) - k * w * 0.06f, h * 0.9f), h * 0.12f, Qn.Person, f * (1f - leave), walk = a.t * 5f + k, lean = 0.06f)
            tagAt(a.tag("ashijab0", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
            for (k in 0 until 2) figure(Offset(w * (0.54f + 0.08f * k), h * 0.78f), h * 0.12f, Dim145, f * seg(p, 0.5f, 0.65f), face = if (k == 0) 1f else -1f)
            speech153(Offset(w * 0.58f, h * 0.66f), w * 0.03f, V153.Wave, f * seg(p, 0.6f, 0.7f), a.t, 1f)
            tagAt(a.tag("ashijab0", 0, 1), Offset(w * 0.58f, h * 0.38f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) qIcon("house", Offset(w * (0.14f + 0.24f * k), h * 0.62f), w * 0.16f, Qn.Parch, f, a.t)
            val tour = seg(p, 0.05f, 0.7f)
            val light = Offset(mix(w * 0.14f, w * 0.86f, tour), h * 0.4f)
            sirajMunir(light, w * 0.01f, f, a.t, nameAt = light + Offset(0f, -h * 0.1f))
            tagAt(a.tag("ashijab1", 0, 0), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ashijab1", 0, 1), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.7f, 0.85f))
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.6f, h * 0.6f), w * 0.4f, Qn.Parch, f, a.t)
            val out = seg(p, 0.05f, 0.35f)
            for (k in 0 until 2) figure(Offset(mix(w * 0.58f, w * 0.1f, out) - k * w * 0.06f, h * 0.9f), h * 0.12f, Dim145, f * (1f - seg(p, 0.3f, 0.4f)), walk = a.t * 8f + k, lean = 0.1f)
            tagAt(a.tag("ashijab2", 0, 0), Offset(w * 0.24f, h * 0.36f), f * seg(p, 0.05f, 0.2f) * (1f - seg(p, 0.4f, 0.5f)))
            curtain156(w * 0.6f, seg(p, 0.4f, 0.65f), f)
            tagAt(a.tag("ashijab2", 0, 1), Offset(w * 0.6f, h * 0.14f), f * seg(p, 0.45f, 0.6f))
            revelation153(Offset(w * 0.3f, h * 0.6f), f * seg(p, 0.6f, 0.8f), a.t)
            qIcon("scroll", Offset(w * 0.3f, h * 0.62f), w * 0.1f, Qn.Parch, f * seg(p, 0.65f, 0.8f), a.t)
            tagAt(a.tag("ashijab2", 0, 2), Offset(w * 0.3f, h * 0.82f), f * seg(p, 0.7f, 0.85f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            dates153(Offset(w * 0.5f, h * 0.7f), w * 0.07f, f * seg(p, 0.02f, 0.15f))
            figure(Offset(w * 0.7f, h * 0.86f), h * 0.18f, Qn.Person, f, face = -1f)
            val go = seg(p, 0.35f, 0.75f)
            figure(Offset(mix(w * 0.62f, w * 1.05f, go), h * 0.86f), h * 0.18f, Qn.Person, f * seg(p, 0.3f, 0.35f), walk = if (go in 0.01f..0.99f) a.t * 5f else 0f, lean = 0.06f, face = 1f)
            tagAt(a.tag("ashijab3", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            qIcon("hourglass", Offset(w * 0.3f, h * 0.6f), w * 0.07f, Qn.GoldLight, f * seg(p, 0.15f, 0.3f), a.t)
            tagAt(a.tag("ashijab3", 0, 1), Offset(w * 0.3f, h * 0.42f), f * seg(p, 0.15f, 0.3f))
        },
    )
}

// ═════════════ as-sawda: «we have recognised you, Sawda» ═════════════
internal fun DrawScope.assawdaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "assawda", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("moon", Offset(w * 0.82f, h * 0.16f), w * 0.06f, Qn.GoldLight, f, a.t)
            drawRect(Color(0xFF3A3028), Offset(0f, h * 0.82f), Size(w, h * 0.18f), alpha = f)
            tagAt(a.tag("assawda0", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            val go = seg(p, 0.2f, 0.9f)
            for (k in 0 until 2) woman153(Offset(mix(w * 0.8f, w * 0.3f, go) + k * w * 0.08f, h * 0.86f), h * 0.16f, Woman156, f, lean = 0.05f)
            tagAt(a.tag("assawda0", 0, 1), Offset(w * 0.2f, h * 0.5f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            qIcon("moon", Offset(w * 0.82f, h * 0.16f), w * 0.06f, Qn.GoldLight, f, a.t)
            woman153(Offset(w * 0.32f, h * 0.88f), h * 0.26f, Woman156, f, lean = 0.05f)
            close97(Offset(w * 0.32f, h * 0.36f), w * 0.06f, a, "assawda1", 0, 3, f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("assawda1", 0, 1), Offset(w * 0.12f, h * 0.56f), f * seg(p, 0.2f, 0.35f))
            close97(Offset(w * 0.76f, h * 0.6f), w * 0.07f, a, "assawda3", 0, 1, f * seg(p, 0.4f, 0.55f))
            speech153(Offset(w * 0.66f, h * 0.6f), w * 0.05f, V153.Wave, f * seg(p, 0.5f, 0.6f), a.t, -1f)
            tagAt(a.tag("assawda1", 0, 2), Offset(w * 0.6f, h * 0.36f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("assawda2", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
            close97(Offset(w * 0.5f, h * 0.44f), w * 0.07f, a, "assawda3", 0, 1, f)
            tagAt(a.tag("assawda2", 0, 1), Offset(w * 0.5f, h * 0.64f), f * seg(p, 0.05f, 0.2f))
            revelation153(Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.45f, 0.65f), a.t)
            for (k in 0 until 3) woman153(Offset(w * (0.36f + 0.14f * k), h * 0.9f), h * 0.14f, Woman156, f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.72f, h * 0.44f), w * 0.08f, a, "assawda3", 0, 1, f * seg(p, 0.02f, 0.15f))
            speech153(Offset(w * 0.6f, h * 0.44f), w * 0.05f, V153.Wave, f * seg(p, 0.1f, 0.2f), a.t, -1f)
            qIcon("scroll", Offset(w * 0.32f, h * 0.44f), w * 0.11f, Qn.Parch, f * seg(p, 0.35f, 0.5f), a.t)
            revelation153(Offset(w * 0.32f, h * 0.44f), f * seg(p, 0.3f, 0.5f), a.t)
            qIcon("check", Offset(w * 0.5f, h * 0.62f), w * 0.06f, Qn.Leaf, f * seg(p, 0.55f, 0.7f), a.t)
            tagAt(a.tag("assawda3", 0, 1), Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ as-hays: the causes of the hijab were several ═════════════
internal fun DrawScope.ashaysScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ashays", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.72f, h * 0.48f)
            sirajMunir(light, w * 0.011f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            qIcon("cup", Offset(w * 0.5f, h * 0.66f), w * 0.08f, Qn.Parch, f * seg(p, 0.05f, 0.2f), a.t)
            dates153(Offset(w * 0.5f, h * 0.62f), w * 0.04f, f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("ashays0", 0, 0), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.1f, 0.25f))
            close97(Offset(w * 0.2f, h * 0.48f), w * 0.07f, a, "ashays0", 1, 1, f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.3f, h * 0.44f), w * 0.08f, a, "ashays0", 1, 1, f)
            speech153(Offset(w * 0.42f, h * 0.44f), w * 0.05f, V153.Wave, f * seg(p, 0.1f, 0.2f), a.t, 1f)
            tagAt(a.tag("ashays1", 0, 0), Offset(w * 0.62f, h * 0.3f), f * seg(p, 0.1f, 0.25f))
            revelation153(Offset(w * 0.64f, h * 0.6f), f * seg(p, 0.5f, 0.7f), a.t)
            qIcon("scroll", Offset(w * 0.64f, h * 0.6f), w * 0.1f, Qn.Parch, f * seg(p, 0.55f, 0.7f), a.t)
            tagAt(a.tag("ashays1", 0, 1), Offset(w * 0.64f, h * 0.8f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                val c = Offset(w * (0.78f - 0.28f * k), h * 0.5f)
                drawCircle(Qn.GoldLight, w * 0.04f, c, alpha = f * seg(p, 0.1f + 0.15f * k, 0.2f + 0.15f * k), style = Stroke(w * 0.007f))
                if (k < 2) drawLine(Qn.GoldLight, c + Offset(-w * 0.05f, 0f), c + Offset(-w * 0.23f, 0f), w * 0.006f, alpha = f * seg(p, 0.2f + 0.15f * k, 0.3f + 0.15f * k))
            }
            drawCircle(Qn.Gold, w * 0.03f, Offset(w * 0.22f, h * 0.5f), alpha = f * seg(p, 0.45f, 0.55f))
            tagAt(a.tag("ashays2", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.15f, 0.3f))
            tagAt(a.tag("ashays2", 0, 1), Offset(w * 0.22f, h * 0.7f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                val c = Offset(w * (0.78f - 0.28f * k), h * 0.38f)
                tagAt(a.tag("ashays3", 0, k), c, f * seg(p, 0.05f + 0.2f * k, 0.15f + 0.2f * k))
                drawLine(Qn.GoldLight, c + Offset(0f, h * 0.06f), Offset(w * 0.5f, h * 0.66f), w * 0.006f, alpha = f * seg(p, 0.1f + 0.2f * k, 0.2f + 0.2f * k))
            }
            qIcon("scroll", Offset(w * 0.5f, h * 0.72f), w * 0.11f, Qn.Gold, f * seg(p, 0.65f, 0.8f), a.t)
        },
    )
}
