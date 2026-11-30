package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 173 (2026-11-30): «عيادة الملحدين» of Dr Haitham Talaat, part 3 (twenty proofs): physics, pairs, equality,
 * sanctity, providence, atheism as an anomaly, the beginning of the universe, no explanation. Kit 153 vocabulary
 * only; no animals drawn (the shark is only a fin, the cats stay in the tag); Allah never drawn.
 */

private fun DrawScope.fin173(c: Offset, s: Float, color: Color, alpha: Float) {
    val p = Path().apply { moveTo(c.x - s * 0.5f, c.y); lineTo(c.x + s * 0.2f, c.y - s); lineTo(c.x + s * 0.5f, c.y); close() }
    drawPath(p, color, alpha = alpha)
}

// ═════════════ ay-harara ═════════════
internal fun DrawScope.ayhararaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayharara", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val push = seg(p, 0.45f, 0.8f)
            drawRect(Color(0xFF5A6478), Offset(mix(w * 0.4f, w * 0.6f, push), h * 0.6f), Size(w * 0.16f, w * 0.16f), alpha = f)
            drawLine(Qn.Gold, Offset(w * 0.15f, h * 0.6f + w * 0.08f), Offset(mix(w * 0.3f, w * 0.5f, push), h * 0.6f + w * 0.08f), w * 0.012f, alpha = f * seg(p, 0.4f, 0.5f))
            tagAt(a.tag("ayharara0", 0, 0), Offset(w * 0.5f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayharara0", 0, 1), Offset(w * 0.25f, h * 0.84f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val burst = seg(p, 0.3f, 0.6f)
            softGlow(Offset(w * 0.5f, h * 0.58f), w * mix(0.02f, 0.3f, burst), Qn.GoldLight, f * burst * 0.7f)
            for (k in 0 until 12) {
                val an = k * 0.5236f
                drawCircle(Qn.Parch, w * 0.01f, Offset(w * 0.5f + kotlin.math.cos(an) * w * 0.3f * burst, h * 0.58f + kotlin.math.sin(an) * w * 0.3f * burst), alpha = f * burst)
            }
            tagAt(a.tag("ayharara1", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("ayharara1", 0, 1), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val cool = seg(p, 0.1f, 0.6f)
            for (k in 0 until 7) {
                val x = w * (0.2f + 0.1f * k) + kotlin.math.sin(a.t + k) * w * 0.05f * cool
                drawCircle(Color(0xFFE09A5A), w * 0.025f, Offset(x, h * (0.55f + 0.03f * (k % 3)) + cool * h * 0.08f * (k % 2)), alpha = f * (1f - cool * 0.7f))
                drawCircle(Color(0xFF6A8AB0), w * 0.025f, Offset(x, h * (0.55f + 0.03f * (k % 3)) + cool * h * 0.08f * (k % 2)), alpha = f * cool * 0.7f)
            }
            tagAt(a.tag("ayharara2", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("ayharara2", 0, 1), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
            qIcon("cross", Offset(w * 0.8f, h * 0.84f), w * 0.06f, Qn.Rose, f * seg(p, 0.7f, 0.8f), a.t)
        },
        { p, f ->
            veil131(f)
            qIcon("cup", Offset(w * 0.5f, h * 0.66f), w * 0.2f, Qn.Parch, f, a.t)
            val steam = 1f - seg(p, 0.3f, 0.8f)
            for (k in 0 until 3) drawLine(Qn.Parch, Offset(w * (0.45f + 0.05f * k), h * 0.52f), Offset(w * (0.45f + 0.05f * k) + kotlin.math.sin(a.t * 2f + k) * w * 0.02f, h * 0.42f), w * 0.008f, alpha = f * steam * 0.7f)
            tagAt(a.tag("ayharara3", 0, 0), Offset(w * 0.5f, h * 0.26f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayharara3", 0, 1), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ ay-zawj ═════════════
internal fun DrawScope.ayzawjScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayzawj", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.5f, h * 0.36f), w * 0.12f, Qn.Gold, f, a.t)
            figure(Offset(w * 0.38f, h * 0.88f), h * 0.17f, Qn.Person, f * seg(p, 0.35f, 0.45f))
            woman153(Offset(w * 0.62f, h * 0.88f), h * 0.17f, Qn.Person, f * seg(p, 0.4f, 0.5f))
            tagAt(a.tag("ayzawj0", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
            tagAt(a.tag("ayzawj0", 0, 1), Offset(w * 0.5f, h * 0.56f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            rtl172 {
                veil131(f)
                for (s in listOf(-1f, 1f)) qIcon("sprout", Offset(w * (0.3f + 0.06f * s), h * 0.7f), w * 0.1f, Qn.Jade, f * seg(p, 0.1f, 0.25f), a.t)
                val c = Offset(w * 0.7f, h * 0.62f)
                val an = a.t * 2f
                drawCircle(Qn.Gold, w * 0.02f, c + Offset(kotlin.math.cos(an) * w * 0.06f, kotlin.math.sin(an) * w * 0.06f), alpha = f * seg(p, 0.45f, 0.55f))
                drawCircle(Color(0xFF6A8AB0), w * 0.02f, c - Offset(kotlin.math.cos(an) * w * 0.06f, kotlin.math.sin(an) * w * 0.06f), alpha = f * seg(p, 0.45f, 0.55f))
                tagM172(a.tag("ayzawj1", 0, 0), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Jade)
                tagM172(a.tag("ayzawj1", 0, 1), Offset(w * 0.7f, h * 0.4f), f * seg(p, 0.45f, 0.6f))
            }
        },
        { p, f ->
            rtl172 {
                veil131(f)
                qIcon("point", Offset(w * 0.3f, h * 0.6f), w * 0.12f, Qn.Gold, f * seg(p, 0.05f, 0.2f), a.t)
                dice173(Offset(w * 0.72f, h * 0.6f), w * 0.1f, f * seg(p, 0.35f, 0.45f))
                qIcon("cross", Offset(w * 0.72f, h * 0.6f), w * 0.12f, Qn.Rose, f * seg(p, 0.5f, 0.6f), a.t)
                tagM172(a.tag("ayzawj2", 0, 0), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
                tagM172(a.tag("ayzawj2", 0, 1), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
            }
        },
        { p, f ->
            veil131(f)
            val fit = seg(p, 0.2f, 0.55f)
            qIcon("lock", Offset(w * 0.4f, h * 0.62f), w * 0.16f, Qn.Parch, f, a.t)
            qIcon("key", Offset(mix(w * 0.8f, w * 0.52f, fit), h * 0.62f), w * 0.12f, Qn.Gold, f, a.t)
            softGlow(Offset(w * 0.46f, h * 0.62f), w * 0.12f, Qn.GoldLight, f * seg(p, 0.55f, 0.65f) * 0.6f)
            tagAt(a.tag("ayzawj3", 0, 0), Offset(w * 0.5f, h * 0.32f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayzawj3", 0, 1), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
    )
}

private fun DrawScope.dice173(c: Offset, s: Float, alpha: Float) {
    drawRect(Qn.Parch, Offset(c.x - s / 2f, c.y - s / 2f), Size(s, s), alpha = alpha)
    for (k in listOf(Offset(-0.25f, -0.25f), Offset(0.25f, 0.25f), Offset(0f, 0f))) drawCircle(Qn.Ink, s * 0.08f, c + Offset(k.x * s, k.y * s), alpha = alpha)
}

// ═════════════ ay-musawat ═════════════
internal fun DrawScope.aymusawatScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aymusawat", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.5f, h * 0.5f), w * 0.2f, Qn.Parch, f, a.t)
            for (k in 0 until 5) figure(Offset(w * (0.2f + 0.15f * k), h * 0.88f), h * 0.13f, Qn.Person, f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("aymusawat0", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aymusawat0", 0, 1), Offset(w * 0.5f, h * 0.68f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val hs = listOf(0.2f, 0.12f, 0.17f, 0.09f)
            for (k in 0 until 4) figure(Offset(w * (0.2f + 0.2f * k), h * 0.88f), h * hs[k], if (k % 2 == 0) Qn.Person else Dim145, f)
            qIcon("coin", Offset(w * 0.2f, h * 0.56f), w * 0.05f, Qn.Gold, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("aymusawat1", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("aymusawat1", 0, 1), Offset(w * 0.2f, h * 0.44f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            rtl172 {
                veil131(f)
                figure(Offset(w * 0.3f, h * 0.88f), h * 0.12f, Dim145, f, lean = 0.2f)
                mosque12(Offset(w * 0.7f, h * 0.86f), w * 0.26f, Qn.Parch, Qn.Jade, f * seg(p, 0.4f, 0.5f))
                softGlow(Offset(w * 0.3f, h * 0.76f), w * 0.1f, Qn.GoldLight, f * seg(p, 0.55f, 0.7f) * 0.6f)
                tagM172(a.tag("aymusawat2", 0, 0), Offset(w * 0.3f, h * 0.56f), f * seg(p, 0.05f, 0.2f))
                tagM172(a.tag("aymusawat2", 0, 1), Offset(w * 0.7f, h * 0.36f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Jade)
            }
        },
        { p, f ->
            veil131(f)
            qIcon("mat", Offset(w * 0.5f, h * 0.9f), w * 0.7f, Qn.Jade, f * 0.6f, a.t)
            for (k in 0 until 4) figure(Offset(w * (0.26f + 0.16f * k), h * 0.88f), h * 0.16f, if (k == 1) Dim145 else Qn.Person, f * seg(p, 0.1f + 0.06f * k, 0.2f + 0.06f * k))
            tagAt(a.tag("aymusawat3", 0, 0), Offset(w * 0.5f, h * 0.44f), f * seg(p, 0.2f, 0.35f))
            tagAt(a.tag("aymusawat3", 0, 1), Offset(w * 0.5f, h * 0.26f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ay-qadasa ═════════════
internal fun DrawScope.ayqadasaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayqadasa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val fall = seg(p, 0.3f, 0.7f)
            for (k in 0 until 3) drawRect(Qn.Parch, Offset(w * (0.38f + 0.02f * k * fall), h * (0.66f - 0.06f * k) + fall * h * 0.04f * k), Size(w * 0.24f, h * 0.05f), alpha = f * (1f - fall * 0.5f))
            tagAt(a.tag("ayqadasa0", 0, 0), Offset(w * 0.5f, h * 0.34f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayqadasa0", 0, 1), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.6f, h * 0.88f), h * 0.18f, Qn.Person, f, walk = a.t * 2f)
            figure(Offset(w * 0.25f, h * 0.88f), h * 0.16f, Dim145, f * (1f - seg(p, 0.5f, 0.8f) * 0.6f))
            figure(Offset(w * 0.12f, h * 0.88f), h * 0.1f, Dim145, f * (1f - seg(p, 0.5f, 0.8f) * 0.6f))
            qIcon("coin", Offset(w * 0.72f, h * 0.62f), w * 0.05f, Qn.Gold, f * seg(p, 0.3f, 0.4f), a.t)
            tagAt(a.tag("ayqadasa1", 0, 0), Offset(w * 0.6f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayqadasa1", 0, 1), Offset(w * 0.2f, h * 0.56f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            rtl172 {
                veil131(f)
                qIcon("drop", Offset(w * 0.35f, h * 0.62f), w * 0.12f, Color(0xFF8FC6E0), f * seg(p, 0.05f, 0.2f), a.t)
                revelation153(Offset(w * 0.68f, h * 0.66f), f * seg(p, 0.45f, 0.6f), a.t)
                tagM172(a.tag("ayqadasa2", 0, 0), Offset(w * 0.35f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
                tagM172(a.tag("ayqadasa2", 0, 1), Offset(w * 0.68f, h * 0.84f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
            }
        },
        { p, f ->
            rtl172 {
                veil131(f)
                qIcon("grave", Offset(w * 0.35f, h * 0.76f), w * 0.2f, Qn.Parch, f, a.t)
                figure(Offset(w * 0.7f, h * 0.88f), h * 0.18f, Qn.Person, f, lean = 0.2f * seg(p, 0.4f, 0.6f))
                tagM172(a.tag("ayqadasa3", 0, 0), Offset(w * 0.35f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
                tagM172(a.tag("ayqadasa3", 0, 1), Offset(w * 0.7f, h * 0.5f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
            }
        },
    )
}

// ═════════════ ay-inaya ═════════════
internal fun DrawScope.ayinayaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayinaya", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.5f, h * 0.88f), h * 0.16f, Qn.Person, f)
            qIcon("sun", Offset(w * 0.25f, h * 0.3f), w * 0.1f, Qn.Gold, f * seg(p, 0.05f, 0.15f), a.t)
            qIcon("moon", Offset(w * 0.75f, h * 0.3f), w * 0.08f, Qn.Parch, f * seg(p, 0.1f, 0.2f), a.t)
            qIcon("tree", Offset(w * 0.2f, h * 0.76f), w * 0.14f, Qn.Jade, f * seg(p, 0.4f, 0.5f), a.t)
            qIcon("cloud", Offset(w * 0.8f, h * 0.6f), w * 0.12f, Qn.Parch, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("ayinaya0", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("ayinaya0", 0, 1), Offset(w * 0.2f, h * 0.56f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Jade)
            tagAt(a.tag("ayinaya0", 0, 2), Offset(w * 0.8f, h * 0.44f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            qIcon("lawbook", Offset(w * 0.5f, h * 0.6f), w * 0.2f, Qn.Parch, f, a.t)
            for (k in 0 until 4) qIcon("point", Offset(w * (0.2f + 0.2f * k), h * 0.84f), w * 0.04f, Qn.Gold, f * seg(p, 0.4f + 0.06f * k, 0.48f + 0.06f * k), a.t)
            tagAt(a.tag("ayinaya1", 0, 0), Offset(w * 0.5f, h * 0.28f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayinaya1", 0, 1), Offset(w * 0.5f, h * 0.4f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 6) {
                val an = a.t * 0.5f + k * 1.047f
                drawCircle(Qn.Jade, w * 0.015f, Offset(w * 0.5f + kotlin.math.cos(an) * w * 0.3f, h * 0.6f + kotlin.math.sin(an) * w * 0.2f), alpha = f)
            }
            figure(Offset(w * 0.5f, h * 0.72f), h * 0.16f, Qn.Person, f)
            qIcon("cross", Offset(w * 0.5f, h * 0.44f), w * 0.08f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("ayinaya2", 0, 0), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("ayinaya2", 0, 1), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            rtl172 {
                veil131(f)
                qIcon("house", Offset(w * 0.5f, h * 0.66f), w * 0.4f, Qn.Parch, f, a.t)
                qIcon("light", Offset(w * 0.5f, h * 0.6f), w * 0.08f, Qn.Gold, f * seg(p, 0.1f, 0.2f), a.t)
                figure(Offset(w * 0.82f, h * 0.88f), h * 0.16f, Qn.Person, f * seg(p, 0.5f, 0.6f))
                tagM172(a.tag("ayinaya3", 0, 0), Offset(w * 0.5f, h * 0.28f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
                tagM172(a.tag("ayinaya3", 0, 1), Offset(w * 0.78f, h * 0.52f), f * seg(p, 0.5f, 0.65f))
            }
        },
    )
}

// ═════════════ ay-shudhudh ═════════════
internal fun DrawScope.ayshudhudhScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayshudhudh", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 7) figure(Offset(w * (0.1f + 0.11f * k), h * 0.88f), h * 0.13f, if (k == 5) Dim145 else Qn.Person, f, lean = if (k == 5) -0.3f else 0f)
            tagAt(a.tag("ayshudhudh0", 0, 0), Offset(w * 0.65f, h * 0.5f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Ember)
        },
        { p, f ->
            rtl172 {
                veil131(f)
                for (k in 0 until 3) drawRect(Color(0xFF5A6478), Offset(w * (0.12f + 0.12f * k), h * (0.62f - 0.04f * k)), Size(w * 0.08f, h * (0.26f + 0.04f * k)), alpha = f * 0.8f)
                qIcon("cross", Offset(w * 0.25f, h * 0.48f), w * 0.07f, Qn.Rose, f * seg(p, 0.3f, 0.4f), a.t)
                mosque12(Offset(w * 0.72f, h * 0.88f), w * 0.3f, Qn.Parch, Qn.Jade, f * seg(p, 0.5f, 0.6f))
                tagM172(a.tag("ayshudhudh1", 0, 0), Offset(w * 0.25f, h * 0.3f), f * seg(p, 0.15f, 0.3f))
                tagM172(a.tag("ayshudhudh1", 0, 1), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
            }
        },
        { p, f ->
            veil131(f)
            val c = Offset(w * 0.5f, h * 0.58f)
            softGlow(c, w * 0.12f, Qn.GoldLight, f * 0.7f)
            drawCircle(Qn.Gold, w * 0.03f, c, alpha = f)
            for (k in 0 until 6) {
                val an = k * 1.047f
                val d = w * 0.12f * seg(p, 0.45f, 0.75f)
                drawCircle(Dim145, w * 0.02f, c + Offset(kotlin.math.cos(an) * (w * 0.08f + d), kotlin.math.sin(an) * (w * 0.08f + d)), alpha = f * seg(p, 0.45f, 0.55f))
            }
            tagAt(a.tag("ayshudhudh2", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("ayshudhudh2", 0, 1), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 6) {
                val y = h * (0.55f + 0.06f * k)
                drawLine(Color(0xFF3E6A8A), Offset(0f, y + kotlin.math.sin(a.t * 1.5f + k) * h * 0.01f), Offset(w, y - kotlin.math.sin(a.t * 1.5f + k) * h * 0.01f), w * 0.012f, alpha = f * 0.7f)
            }
            fin173(Offset(mix(w * 0.85f, w * 0.55f, seg(p, 0.1f, 0.6f)), h * 0.6f), w * 0.06f, Dim145, f * seg(p, 0.1f, 0.2f))
            tagAt(a.tag("ayshudhudh3", 0, 0), Offset(w * 0.6f, h * 0.38f), f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("ayshudhudh3", 0, 1), Offset(w * 0.3f, h * 0.24f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ ay-bidaya ═════════════
internal fun DrawScope.aybidayaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aybidaya", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val sat = Offset(mix(w * 0.2f, w * 0.75f, seg(p, 0.05f, 0.5f)), h * 0.3f)
            drawRect(Qn.Parch, Offset(sat.x - w * 0.02f, sat.y - w * 0.02f), Size(w * 0.04f, w * 0.04f), alpha = f)
            drawRect(Color(0xFF6A8AB0), Offset(sat.x - w * 0.08f, sat.y - w * 0.01f), Size(w * 0.16f, w * 0.02f), alpha = f)
            for (k in 0 until 3) drawCircle(Color(0xFFE0A060), w * (0.1f + 0.08f * k + 0.02f * kotlin.math.sin(a.t)), Offset(w * 0.5f, h * 0.75f), alpha = f * seg(p, 0.35f, 0.5f) * 0.4f, style = Stroke(w * 0.006f))
            tagAt(a.tag("aybidaya0", 0, 0), Offset(sat.x, h * 0.18f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aybidaya0", 0, 1), Offset(w * 0.5f, h * 0.55f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
            tagAt(a.tag("aybidaya0", 0, 2), Offset(w * 0.5f, h * 0.9f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            moodFigure153(Offset(w * 0.5f, h * 0.88f), h * 0.18f, 2, f)
            tagAt(a.tag("aybidaya1", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("aybidaya1", 0, 1), Offset(w * 0.5f, h * 0.44f), f * seg(p, 0.4f, 0.55f))
            qIcon("cross", Offset(w * 0.75f, h * 0.44f), w * 0.06f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.5f, h * 0.88f), h * 0.18f, Qn.Person, f, lean = 0.15f)
            heart12(Offset(w * 0.5f, h * 0.6f), w * 0.06f, Qn.Rose, f * seg(p, 0.5f, 0.6f))
            tagAt(a.tag("aybidaya2", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aybidaya2", 0, 1), Offset(w * 0.5f, h * 0.46f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 5) drawCircle(Color(0xFFE07040), w * 0.03f, Offset(w * (0.38f + 0.06f * k), h * 0.76f), alpha = f * (0.6f + 0.3f * kotlin.math.sin(a.t * 2f + k)))
            softGlow(Offset(w * 0.5f, h * 0.74f), w * 0.15f, Color(0xFFE07040), f * 0.4f)
            tagAt(a.tag("aybidaya3", 0, 0), Offset(w * 0.5f, h * 0.5f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("aybidaya3", 0, 1), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ay-shatat ═════════════
internal fun DrawScope.ayshatatScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayshatat", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("lock", Offset(w * 0.5f, h * 0.6f), w * 0.18f, Dim145, f, a.t)
            qIcon("cross", Offset(w * 0.5f, h * 0.6f), w * 0.1f, Qn.Rose, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("ayshatat0", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayshatat0", 0, 1), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val spread = seg(p, 0.3f, 0.8f)
            for (k in 0 until 6) {
                val an = k * 1.047f + 0.3f
                drawCircle(Dim145, w * 0.02f, Offset(w * 0.5f + kotlin.math.cos(an) * w * 0.32f * spread, h * 0.6f + kotlin.math.sin(an) * h * 0.18f * spread), alpha = f)
                drawLine(Dim145, Offset(w * 0.5f, h * 0.6f), Offset(w * 0.5f + kotlin.math.cos(an) * w * 0.32f * spread, h * 0.6f + kotlin.math.sin(an) * h * 0.18f * spread), w * 0.003f, alpha = f * 0.5f)
            }
            tagAt(a.tag("ayshatat1", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayshatat1", 0, 1), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 8) {
                val x = w * (0.15f + 0.1f * k)
                drawLine(Dim145, Offset(x, h * 0.75f), Offset(x + kotlin.math.sin(a.t * 2f + k * 1.7f) * w * 0.05f, h * 0.55f), w * 0.008f, alpha = f)
            }
            tagAt(a.tag("ayshatat2", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ayshatat2", 0, 1), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            rtl172 {
                veil131(f)
                figure(Offset(w * 0.3f, h * 0.88f), h * 0.18f, Qn.Person, f)
                qIcon("bed", Offset(w * 0.68f, h * 0.8f), w * 0.24f, Qn.Parch, f, a.t)
                qIconM172("speech", Offset(w * 0.4f, h * 0.5f), w * 0.1f, Qn.Parch, f * seg(p, 0.3f, 0.4f), a.t)
                tagM172(a.tag("ayshatat3", 0, 0), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
                tagM172(a.tag("ayshatat3", 0, 1), Offset(w * 0.68f, h * 0.5f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
            }
        },
    )
}
