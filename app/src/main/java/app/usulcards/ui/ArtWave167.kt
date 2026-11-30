package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 167 (2026-11-30): «الرد على أشهر شبهات الملحدين» of Dr Haitham Talaat, part 3: miracles and laws, angels'
 * wings, Dhul-Qarnayn and the Syriac legend, the Syriac word claims, the readings, and the Quran as a spoken book.
 * Kit 153 vocabulary only; angels only a cool light, never wings or figures; the Prophet ﷺ only his named light;
 * 'Uthman a roundel; Allah never drawn.
 */

private fun DrawScope.page167(c: Offset, wid: Float, alpha: Float, lines: Int = 5, ink: Color = Qn.Ink) {
    drawRect(Qn.Parch, Offset(c.x - wid / 2f, c.y - wid * 0.65f), Size(wid, wid * 1.3f), alpha = alpha)
    for (k in 0 until lines) drawLine(ink, Offset(c.x - wid * 0.38f, c.y - wid * 0.45f + k * wid * 0.22f), Offset(c.x + wid * 0.38f, c.y - wid * 0.45f + k * wid * 0.22f), wid * 0.03f, alpha = alpha * 0.6f)
}

// ═════════════ ht-mujiza ═════════════
internal fun DrawScope.htmujizaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htmujiza", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.3f, h * 0.55f), w * 0.12f, Qn.Parch, f, a.t)
            tagAt(a.tag("htmujiza0", 0, 0), Offset(w * 0.3f, h * 0.32f), f * seg(p, 0.05f, 0.2f))
            softGlow(Offset(w * 0.72f, h * 0.5f), w * 0.12f, Qn.GoldLight, f * seg(p, 0.4f, 0.55f))
            qIcon("light", Offset(w * 0.72f, h * 0.5f), w * 0.08f, Qn.GoldLight, f * seg(p, 0.4f, 0.55f), a.t)
            tagAt(a.tag("htmujiza0", 0, 1), Offset(w * 0.72f, h * 0.76f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawRect(Qn.Parch, Offset(w * 0.3f, h * 0.38f), Size(w * 0.4f, h * 0.36f), alpha = f * 0.6f, style = Stroke(w * 0.008f))
            for (k in 0 until 3) drawCircle(Qn.Parch, w * 0.02f, Offset(w * (0.4f + 0.1f * k), h * 0.56f), alpha = f)
            tagAt(a.tag("htmujiza1", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            softGlow(Offset(w * 0.5f, h * 0.56f), w * 0.35f, Qn.GoldLight, f * seg(p, 0.45f, 0.6f) * 0.35f)
            tagAt(a.tag("htmujiza1", 0, 1), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawRect(Qn.Soil, Offset(w * 0.15f, h * 0.66f), Size(w * 0.7f, h * 0.04f), alpha = f)
            val push = seg(p, 0.45f, 0.8f)
            drawCircle(Qn.Gold, w * 0.04f, Offset(mix(w * 0.6f, w * 0.25f, push), h * 0.62f), alpha = f)
            figure(Offset(w * 0.8f, h * 0.84f), h * 0.18f, Qn.Person, f, arms = 0.6f * seg(p, 0.35f, 0.45f))
            tagAt(a.tag("htmujiza2", 0, 0), Offset(w * 0.5f, h * 0.26f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htmujiza2", 0, 1), Offset(w * 0.75f, h * 0.44f), f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("htmujiza2", 0, 2), Offset(w * 0.3f, h * 0.84f), f * seg(p, 0.7f, 0.85f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.7f, h * 0.56f), w * 0.013f, f, a.t, nameAt = Offset(w * 0.7f, h * 0.44f))
            for (k in 0 until 3) figure(Offset(w * (0.12f + 0.08f * k), h * 0.84f), h * 0.14f, Dim145, f, face = 1f)
            tagAt(a.tag("htmujiza3", 0, 0), Offset(w * 0.2f, h * 0.56f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            mosque12(Offset(w * 0.5f, h * 0.32f), w * 0.14f, Qn.Parch, Qn.Gold, f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("htmujiza3", 0, 1), Offset(w * 0.5f, h * 0.12f), f * seg(p, 0.3f, 0.45f))
            softGlow(Offset(w * 0.5f, h * 0.26f), w * 0.12f, Qn.GoldLight, f * seg(p, 0.55f, 0.7f) * 0.6f)
            tagAt(a.tag("htmujiza3", 0, 2), Offset(w * 0.7f, h * 0.8f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ht-ajniha ═════════════
internal fun DrawScope.htajnihaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htajniha", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 20) drawCircle(Color.White, w * 0.004f, Offset(w * ((k * 0.173f) % 1f), h * ((k * 0.311f) % 0.6f)), alpha = f * 0.7f)
            angel98(Offset(w * 0.5f, h * 0.36f), w * 0.05f, f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("htajniha0", 0, 0), Offset(w * 0.5f, h * 0.56f), f * seg(p, 0.05f, 0.2f))
            figure(Offset(w * 0.25f, h * 0.84f), h * 0.17f, Dim145, f, face = 1f)
            tagAt(a.tag("htajniha0", 0, 1), Offset(w * 0.5f, h * 0.74f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.5f, h * 0.55f), w * 0.12f, Qn.Gold, f, a.t)
            tagAt(a.tag("htajniha1", 0, 0), Offset(w * 0.25f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            qIcon("cross", Offset(w * 0.25f, h * 0.44f), w * 0.05f, Qn.Rose, f * seg(p, 0.25f, 0.35f), a.t)
            tagAt(a.tag("htajniha1", 0, 1), Offset(w * 0.75f, h * 0.3f), f * seg(p, 0.4f, 0.55f))
            qIcon("cross", Offset(w * 0.75f, h * 0.44f), w * 0.05f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
        },
        { p, f ->
            veil131(f)
            angel98(Offset(w * 0.5f, h * 0.42f), w * 0.07f, f)
            tagAt(a.tag("htajniha2", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("htajniha2", 0, 1), Offset(w * 0.5f, h * 0.76f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            val flap = kotlin.math.sin(a.t * 9f) * w * 0.03f
            drawLine(Qn.Parch, Offset(w * 0.75f, h * 0.45f), Offset(w * 0.68f, h * 0.4f - flap), w * 0.012f, StrokeCap.Round, alpha = f)
            drawLine(Qn.Parch, Offset(w * 0.75f, h * 0.45f), Offset(w * 0.82f, h * 0.4f - flap), w * 0.012f, StrokeCap.Round, alpha = f)
            tagAt(a.tag("htajniha3", 0, 0), Offset(w * 0.75f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            softGlow(Offset(w * 0.4f, h * 0.45f), w * 0.1f, Qn.GoldLight, f * seg(p, 0.3f, 0.45f))
            for (k in 0 until 3) drawLine(Qn.GoldLight, Offset(w * 0.4f, h * 0.45f), Offset(w * (0.2f + 0.05f * k), h * (0.6f + 0.05f * k)), w * 0.004f, alpha = f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("htajniha3", 0, 1), Offset(w * 0.4f, h * 0.24f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            speech153(Offset(w * 0.2f, h * 0.8f), w * 0.05f, V153.Wave, f * seg(p, 0.6f, 0.7f), a.t, 1f)
            tagAt(a.tag("htajniha3", 0, 2), Offset(w * 0.35f, h * 0.84f), f * seg(p, 0.6f, 0.75f))
        },
    )
}

// ═════════════ ht-dhulqarnayn ═════════════
internal fun DrawScope.htdhulqarnaynScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htdhulqarnayn", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.72f, h * 0.55f), w * 0.12f, Qn.Gold, f, a.t)
            tagAt(a.tag("htdhulqarnayn0", 0, 0), Offset(w * 0.72f, h * 0.32f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            page167(Offset(w * 0.28f, h * 0.58f), w * 0.14f, f * seg(p, 0.25f, 0.4f), ink = Qn.Soil)
            tagAt(a.tag("htdhulqarnayn0", 0, 1), Offset(w * 0.28f, h * 0.32f), f * seg(p, 0.25f, 0.4f))
            arrow153(Offset(w * 0.36f, h * 0.55f), Offset(w * 0.62f, h * 0.55f), false, seg(p, 0.45f, 0.6f), f)
            tagAt(a.tag("htdhulqarnayn0", 0, 2), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            battleMap153(f)
            army153(Offset(w * 0.6f, h * 0.35f), w * 0.15f, false, f * seg(p, 0.05f, 0.2f))
            arrow153(Offset(w * 0.6f, h * 0.4f), Offset(w * 0.45f, h * 0.6f), false, seg(p, 0.2f, 0.4f), f)
            tagAt(a.tag("htdhulqarnayn1", 0, 0), Offset(w * 0.75f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("htdhulqarnayn1", 0, 1), Offset(w * 0.4f, h * 0.7f), f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("htdhulqarnayn1", 0, 2), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawLine(Qn.Parch, Offset(w * 0.1f, h * 0.6f), Offset(w * 0.9f, h * 0.6f), w * 0.008f, alpha = f)
            qIcon("kaaba", Offset(w * 0.78f, h * 0.5f), w * 0.08f, Qn.Ink, f, a.t)
            qIcon("book", Offset(w * 0.78f, h * 0.36f), w * 0.07f, Qn.Gold, f * seg(p, 0.05f, 0.15f), a.t)
            tagAt(a.tag("htdhulqarnayn2", 0, 0), Offset(w * 0.78f, h * 0.76f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            page167(Offset(w * 0.22f, h * 0.44f), w * 0.1f, f * seg(p, 0.35f, 0.45f), ink = Qn.Soil)
            arrow153(Offset(w * 0.3f, h * 0.45f), Offset(w * 0.7f, h * 0.38f), false, seg(p, 0.5f, 0.65f), f)
            qIcon("cross", Offset(w * 0.5f, h * 0.4f), w * 0.08f, Qn.Rose, f * seg(p, 0.65f, 0.75f), a.t)
            tagAt(a.tag("htdhulqarnayn2", 0, 1), Offset(w * 0.4f, h * 0.84f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            page167(Offset(w * 0.72f, h * 0.55f), w * 0.16f, f)
            tagAt(a.tag("htdhulqarnayn3", 0, 0), Offset(w * 0.72f, h * 0.26f), f * seg(p, 0.05f, 0.2f))
            page167(Offset(w * 0.28f, h * 0.55f), w * 0.16f, f * seg(p, 0.3f, 0.4f))
            tagAt(a.tag("htdhulqarnayn3", 0, 1), Offset(w * 0.28f, h * 0.26f), f * seg(p, 0.3f, 0.45f))
            arrow153(Offset(w * 0.62f, h * 0.55f), Offset(w * 0.38f, h * 0.55f), false, seg(p, 0.5f, 0.6f), f)
            qIcon("cross", Offset(w * 0.5f, h * 0.55f), w * 0.08f, Qn.Rose, f * seg(p, 0.65f, 0.75f), a.t)
        },
    )
}

// ═════════════ ht-suryani ═════════════
internal fun DrawScope.htsuryaniScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htsuryani", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.5f, h * 0.55f), w * 0.14f, Qn.Gold, f, a.t)
            figure(Offset(w * 0.8f, h * 0.84f), h * 0.17f, Dim145, f, arms = 0.5f)
            qIcon("pen", Offset(w * 0.66f, h * 0.56f), w * 0.06f, Qn.Rose, f * seg(p, 0.2f, 0.3f), a.t)
            tagAt(a.tag("htsuryani0", 0, 0), Offset(w * 0.8f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("htsuryani0", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.3f, 0.45f))
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("htsuryani1", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("htsuryani1", 0, 1), Offset(w * 0.72f, h * 0.56f), f * seg(p, 0.25f, 0.4f), ink = ArtInk.Gold)
            page167(Offset(w * 0.28f, h * 0.56f), w * 0.14f, f * seg(p, 0.4f, 0.5f), ink = Qn.Soil)
            qIcon("cross", Offset(w * 0.28f, h * 0.56f), w * 0.1f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("htsuryani1", 0, 2), Offset(w * 0.28f, h * 0.84f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("htsuryani2", 0, 0), Offset(w * 0.72f, h * 0.44f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            arrow153(Offset(w * 0.62f, h * 0.44f), Offset(w * 0.38f, h * 0.44f), false, seg(p, 0.3f, 0.45f), f)
            tagAt(a.tag("htsuryani2", 0, 1), Offset(w * 0.28f, h * 0.44f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
            qIcon("cross", Offset(w * 0.28f, h * 0.62f), w * 0.05f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("htsuryani3", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htsuryani3", 0, 1), Offset(w * 0.5f, h * 0.38f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            drawOval(Qn.Parch, Offset(w * 0.38f, h * 0.56f), Size(w * 0.24f, h * 0.2f), alpha = f * seg(p, 0.5f, 0.6f) * 0.6f, style = Stroke(w * 0.008f))
            tagAt(a.tag("htsuryani3", 0, 2), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.55f, 0.7f))
        },
    )
}

// ═════════════ ht-qiraat ═════════════
internal fun DrawScope.htqiraatScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htqiraat", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.5f, h * 0.36f), w * 0.013f, f, a.t, nameAt = Offset(w * 0.5f, h * 0.24f))
            for (k in 0 until 7) {
                val ang = 3.4f + 2.6f * k / 6f
                val c = Offset(w * 0.5f + kotlin.math.cos(ang) * w * 0.3f, h * 0.55f - kotlin.math.sin(ang) * h * 0.25f)
                drawCircle(Qn.GoldLight, w * 0.02f, c, alpha = f * seg(p, 0.1f + 0.05f * k, 0.15f + 0.05f * k))
            }
            tagAt(a.tag("htqiraat0", 0, 0), Offset(w * 0.5f, h * 0.68f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
            tagAt(a.tag("htqiraat0", 0, 1), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 2) drawCircle(Qn.GoldLight, w * 0.05f, Offset(w * (0.25f + 0.5f * k), h * 0.36f), alpha = f * 0.3f)
            for (k in 0 until 2) qIcon("book", Offset(w * (0.25f + 0.5f * k), h * 0.36f), w * 0.06f, Qn.Gold, f, a.t)
            figure(Offset(w * 0.5f, h * 0.84f), h * 0.18f, Qn.Person, f)
            arrow153(Offset(w * 0.28f, h * 0.44f), Offset(w * 0.46f, h * 0.62f), true, seg(p, 0.2f, 0.35f), f)
            arrow153(Offset(w * 0.72f, h * 0.44f), Offset(w * 0.54f, h * 0.62f), true, seg(p, 0.35f, 0.5f), f)
            tagAt(a.tag("htqiraat1", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htqiraat1", 0, 1), Offset(w * 0.25f, h * 0.56f), f * seg(p, 0.2f, 0.35f))
            tagAt(a.tag("htqiraat1", 0, 2), Offset(w * 0.5f, h * 0.94f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.75f, h * 0.36f), w * 0.08f, a, "htqiraat2", 0, 2, f * seg(p, 0.02f, 0.15f))
            page167(Offset(w * 0.35f, h * 0.56f), w * 0.18f, f * seg(p, 0.2f, 0.3f))
            for (k in 0 until 5) drawCircle(Qn.Ink, w * 0.008f, Offset(w * (0.29f + 0.03f * k), h * 0.5f), alpha = f * seg(p, 0.55f, 0.65f) * 0.6f)
            tagAt(a.tag("htqiraat2", 0, 1), Offset(w * 0.35f, h * 0.88f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            page167(Offset(w * 0.72f, h * 0.55f), w * 0.16f, f)
            page167(Offset(w * 0.28f, h * 0.55f), w * 0.16f, f * seg(p, 0.35f, 0.45f))
            tagAt(a.tag("htqiraat3", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("htqiraat3", 0, 1), Offset(w * 0.72f, h * 0.86f), f * seg(p, 0.2f, 0.35f))
            tagAt(a.tag("htqiraat3", 0, 2), Offset(w * 0.28f, h * 0.86f), f * seg(p, 0.45f, 0.6f))
            qIcon("check", Offset(w * 0.5f, h * 0.55f), w * 0.06f, Qn.Jade, f * seg(p, 0.65f, 0.75f), a.t)
        },
    )
}

// ═════════════ ht-sawti ═════════════
internal fun DrawScope.htsawtiScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "htsawti", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.75f, h * 0.84f), h * 0.18f, Qn.Person, f)
            kneel80(Offset(w * 0.32f, h * 0.8f), h * 0.16f, Qn.Person, f)
            speech153(Offset(w * 0.66f, h * 0.6f), w * 0.06f, V153.Wave, f * seg(p, 0.1f, 0.2f), a.t, -1f)
            tagAt(a.tag("htsawti0", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("htsawti0", 0, 1), Offset(w * 0.5f, h * 0.42f), f * seg(p, 0.35f, 0.5f))
        },
        { p, f ->
            veil131(f)
            sirajMunir(Offset(w * 0.1f, h * 0.5f), w * 0.012f, f * seg(p, 0.55f, 0.7f), a.t, nameAt = Offset(w * 0.1f, h * 0.38f))
            for (k in 0 until 5) {
                val x = w * (0.9f - 0.16f * k)
                figure(Offset(x, h * 0.84f), h * 0.14f, Qn.Person, f * seg(p, 0.05f + 0.08f * k, 0.12f + 0.08f * k) * (1f - 0.1f * k))
                if (k < 4) speech153(Offset(x - w * 0.06f, h * 0.68f), w * 0.03f, V153.Wave, f * seg(p, 0.1f + 0.08f * k, 0.18f + 0.08f * k), a.t, -1f)
            }
            tagAt(a.tag("htsawti1", 0, 0), Offset(w * 0.86f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("htsawti1", 0, 1), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            tagAt(a.tag("htsawti1", 0, 2), Offset(w * 0.12f, h * 0.24f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) page167(Offset(w * (0.2f + 0.08f * k), h * 0.5f), w * 0.1f, f * (1f - seg(p, 0.2f, 0.4f)))
            tagAt(a.tag("htsawti2", 0, 0), Offset(w * 0.25f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            for (k in 0 until 4) figure(Offset(w * (0.55f + 0.1f * k), h * 0.84f), h * 0.14f, Qn.Person, f)
            softGlow(Offset(w * 0.7f, h * 0.62f), w * 0.2f, Qn.GoldLight, f * seg(p, 0.4f, 0.55f) * 0.5f)
            tagAt(a.tag("htsawti2", 0, 1), Offset(w * 0.7f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            page167(Offset(w * 0.3f, h * 0.55f), w * 0.2f, f)
            qIcon("cross", Offset(w * 0.3f, h * 0.5f), w * 0.04f, Qn.Rose, f * seg(p, 0.15f, 0.25f), a.t)
            tagAt(a.tag("htsawti3", 0, 0), Offset(w * 0.3f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            qIcon("book", Offset(w * 0.72f, h * 0.55f), w * 0.14f, Qn.Gold, f * seg(p, 0.35f, 0.45f), a.t)
            qIcon("check", Offset(w * 0.72f, h * 0.76f), w * 0.06f, Qn.Jade, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("htsawti3", 0, 1), Offset(w * 0.3f, h * 0.86f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
        },
    )
}
