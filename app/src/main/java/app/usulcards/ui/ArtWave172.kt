package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 172 (2026-11-30): «عيادة الملحدين» of Dr Haitham Talaat, part 2: humanism without God, why faith, art,
 * consciousness, trusting reason, «if atheism were true», and original morals. Kit 153 vocabulary only; no animals
 * drawn (the quoted comparison stays in the tags); women are covered silhouettes; Allah never drawn.
 */

private fun DrawScope.frame172(c: Offset, s: Float, alpha: Float) {
    drawRect(Qn.Gold, Offset(c.x - s * 0.5f, c.y - s * 0.38f), Size(s, s * 0.76f), alpha = alpha, style = Stroke(s * 0.04f))
    drawRect(Color(0xFF1E2438), Offset(c.x - s * 0.46f, c.y - s * 0.34f), Size(s * 0.92f, s * 0.68f), alpha = alpha * 0.8f)
}

private fun DrawScope.screen172(c: Offset, s: Float, alpha: Float) {
    drawRect(Color(0xFF5A6478), Offset(c.x - s * 0.5f, c.y - s * 0.35f), Size(s, s * 0.6f), alpha = alpha)
    drawRect(Color(0xFF223040), Offset(c.x - s * 0.44f, c.y - s * 0.3f), Size(s * 0.88f, s * 0.5f), alpha = alpha)
    drawRect(Color(0xFF5A6478), Offset(c.x - s * 0.1f, c.y + s * 0.25f), Size(s * 0.2f, s * 0.12f), alpha = alpha)
}

/** Draws a beat mirrored so that its first item sits on the right (rows read right to left); tags stay readable. */
internal fun DrawScope.rtl172(block: DrawScope.() -> Unit) =
    withTransform({ scale(-1f, 1f, Offset(size.width / 2f, size.height / 2f)) }) { block() }

internal fun DrawScope.qIconM172(name: String, c: Offset, s: Float, color: Color, alpha: Float, t: Float = 0f) =
    withTransform({ scale(-1f, 1f, c) }) { qIcon(name, c, s, color, alpha, t) }

internal fun DrawScope.tagM172(tl: TextLayoutResult?, c: Offset, alpha: Float, ink: Color = Color.Unspecified) =
    withTransform({ scale(-1f, 1f, c) }) { tagAt(tl, c, alpha, ink = ink) }

// ═════════════ ay-insaniyya ═════════════
internal fun DrawScope.ayinsaniyyaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayinsaniyya", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val grow = seg(p, 0.35f, 0.7f)
            drawCircle(Color(0xFF3E5A4A), w * mix(0.08f, 0.22f, grow), Offset(w * 0.5f, h * 0.5f), alpha = f * 0.8f)
            for (k in 0 until 8) {
                val an = a.t * 0.6f + k * 0.785f
                drawCircle(Qn.Jade, w * 0.012f, Offset(w * 0.5f + kotlin.math.cos(an) * w * 0.28f, h * 0.5f + kotlin.math.sin(an) * w * 0.28f), alpha = f * grow)
            }
            figure(Offset(w * 0.8f, h * 0.86f), h * mix(0.2f, 0.12f, grow), Qn.Person, f)
            tagAt(a.tag("ayinsaniyya0", 0, 0), Offset(w * 0.8f, h * 0.56f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayinsaniyya0", 0, 1), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            val drop = seg(p, 0.4f, 0.75f)
            for (k in 0 until 4) figure(Offset(w * (0.2f + 0.14f * k), h * 0.86f), h * 0.15f, Qn.Person, f, walk = a.t * 2f)
            figure(Offset(w * 0.82f, h * 0.86f), h * 0.12f, Dim145, f * (1f - drop * 0.7f), lean = 0.4f * drop)
            tagAt(a.tag("ayinsaniyya1", 0, 0), Offset(w * 0.82f, h * 0.56f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ayinsaniyya1", 0, 1), Offset(w * 0.4f, h * 0.3f), f * seg(p, 0.35f, 0.5f))
        },
        { p, f ->
            rtl172 {
                veil131(f)
                qIcon("scale", Offset(w * 0.5f, h * 0.62f), w * 0.3f, Qn.Gold, f, a.t)
                qIcon("child", Offset(w * 0.38f, h * 0.66f), w * 0.07f, Qn.Parch, f * seg(p, 0.2f, 0.3f), a.t)
                tagM172(a.tag("ayinsaniyya2", 0, 0), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Ember)
                tagM172(a.tag("ayinsaniyya2", 0, 1), Offset(w * 0.65f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
                qIcon("cross", Offset(w * 0.5f, h * 0.46f), w * 0.08f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
            }
        },
        { p, f ->
            veil131(f)
            qIcon("bed", Offset(w * 0.35f, h * 0.78f), w * 0.26f, Qn.Parch, f, a.t)
            woman153(Offset(w * 0.68f, h * 0.88f), h * 0.2f, Qn.Person, f, lean = -0.15f)
            softGlow(Offset(w * 0.5f, h * 0.68f), w * 0.22f, Qn.GoldLight, f * seg(p, 0.45f, 0.65f) * 0.5f)
            tagAt(a.tag("ayinsaniyya3", 0, 0), Offset(w * 0.68f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayinsaniyya3", 0, 1), Offset(w * 0.4f, h * 0.3f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ay-ama ═════════════
internal fun DrawScope.ayamaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayama", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            rtl172 {
                veil131(f)
                val see = seg(p, 0.45f, 0.65f)
                qIcon("eye", Offset(w * 0.5f, h * 0.56f), w * 0.22f, if (see > 0.5f) Qn.Gold else Dim145, f, a.t)
                qIcon("cross", Offset(w * 0.5f, h * 0.56f), w * 0.1f, Qn.Rose, f * (1f - see) * seg(p, 0.1f, 0.2f), a.t)
                softGlow(Offset(w * 0.5f, h * 0.56f), w * 0.2f, Qn.GoldLight, f * see * 0.6f)
                tagM172(a.tag("ayama0", 0, 0), Offset(w * 0.3f, h * 0.26f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
                tagM172(a.tag("ayama0", 0, 1), Offset(w * 0.7f, h * 0.26f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
            }
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.5f, h * 0.86f), h * 0.18f, Dim145, f)
            for (k in 0 until 18) {
                val x = w * (0.1f + 0.8f * ((k * 0.37f + a.t * 0.05f * (1 + k % 3)) % 1f))
                val y = h * (0.25f + 0.4f * ((k * 0.61f + a.t * 0.03f * (1 + k % 2)) % 1f))
                drawCircle(Qn.Parch, w * 0.008f, Offset(x, y), alpha = f * seg(p, 0.3f, 0.45f) * 0.7f)
            }
            tagAt(a.tag("ayama1", 0, 0), Offset(w * 0.5f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayama1", 0, 1), Offset(w * 0.3f, h * 0.2f), f * seg(p, 0.35f, 0.5f))
        },
        { p, f ->
            rtl172 {
                veil131(f)
                figure(Offset(w * 0.3f, h * 0.86f), h * 0.18f, Qn.Person, f)
                qIcon("lock", Offset(w * 0.3f, h * 0.5f), w * 0.1f, Qn.Jade, f * seg(p, 0.1f, 0.25f), a.t)
                qIcon("flame", Offset(w * 0.72f, h * 0.72f), w * 0.12f, Qn.Rose, f * seg(p, 0.5f, 0.6f), a.t)
                tagM172(a.tag("ayama2", 0, 0), Offset(w * 0.3f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
                tagM172(a.tag("ayama2", 0, 1), Offset(w * 0.72f, h * 0.5f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
            }
        },
        { p, f ->
            veil131(f)
            val c = Offset(w * 0.5f, h * 0.55f)
            for (s in listOf(-1f, 1f)) drawCircle(Qn.Gold, w * 0.08f, c + Offset(s * w * 0.1f, 0f), alpha = f, style = Stroke(w * 0.012f))
            drawLine(Qn.Gold, c + Offset(-w * 0.02f, 0f), c + Offset(w * 0.02f, 0f), w * 0.012f, alpha = f)
            for (s in listOf(-1f, 1f)) drawLine(Dim145, c + Offset(s * w * 0.1f - w * 0.04f, 0f), c + Offset(s * w * 0.1f + w * 0.04f, 0f), w * 0.01f, alpha = f * seg(p, 0.45f, 0.55f))
            tagAt(a.tag("ayama3", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("ayama3", 0, 1), Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.45f, 0.6f))
        },
    )
}

// ═════════════ ay-fann ═════════════
internal fun DrawScope.ayfannScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayfann", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.72f, h * 0.6f), w * 0.14f, Dim145, f * seg(p, 0.1f, 0.2f), a.t)
            frame172(Offset(w * 0.3f, h * 0.6f), w * 0.26f, f * seg(p, 0.3f, 0.4f))
            softGlow(Offset(w * 0.3f, h * 0.6f), w * 0.1f, Qn.GoldLight, f * seg(p, 0.6f, 0.75f) * 0.7f)
            tagAt(a.tag("ayfann0", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayfann0", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            tagAt(a.tag("ayfann0", 0, 2), Offset(w * 0.3f, h * 0.84f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            frame172(Offset(w * 0.5f, h * 0.55f), w * 0.4f, f)
            val o = seg(p, 0.3f, 0.6f)
            drawRect(Qn.GoldLight, Offset(w * 0.5f - w * 0.06f * o, h * 0.45f), Size(w * 0.12f * o, h * 0.2f), alpha = f * 0.7f)
            softGlow(Offset(w * 0.5f, h * 0.55f), w * 0.15f, Qn.GoldLight, f * o * 0.6f)
            tagAt(a.tag("ayfann1", 0, 0), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            frame172(Offset(w * 0.5f, h * 0.7f), w * 0.3f, f)
            val up = seg(p, 0.2f, 0.8f)
            for (k in 0 until 5) drawCircle(Qn.GoldLight, w * 0.01f, Offset(w * (0.42f + 0.04f * k), mix(h * 0.66f, h * 0.15f, (up + k * 0.15f) % 1f)), alpha = f * up)
            softGlow(Offset(w * 0.5f, h * 0.15f), w * 0.18f, Qn.GoldLight, f * up * 0.5f)
            tagAt(a.tag("ayfann2", 0, 0), Offset(w * 0.5f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
        },
        { p, f ->
            rtl172 {
                veil131(f)
                val unroll = seg(p, 0.5f, 0.75f)
                for (k in 0 until 4) drawOval(Color(0xFF8A3E3E), Offset(w * (0.36f + 0.03f * k), h * (0.7f - 0.03f * k)), Size(w * 0.14f, h * 0.06f), alpha = f * (1f - unroll))
                drawRect(Color(0xFF8A3E3E), Offset(w * 0.2f, h * 0.76f), Size(w * 0.5f * unroll, h * 0.05f), alpha = f)
                for (k in 0 until 3) figure(Offset(w * (0.12f + 0.08f * k), h * 0.86f), h * 0.14f, Dim145, f * (1f - unroll * 0.6f))
                figure(Offset(w * 0.82f, h * 0.86f), h * 0.15f, Qn.Person, f * seg(p, 0.4f, 0.5f), lean = 0.3f)
                tagM172(a.tag("ayfann3", 0, 0), Offset(w * 0.45f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
                tagM172(a.tag("ayfann3", 0, 1), Offset(w * 0.78f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
            }
        },
    )
}

// ═════════════ ay-wai ═════════════
internal fun DrawScope.aywaiScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun cell(c: Offset, r: Float, alpha: Float) {
        drawCircle(Color(0xFF6FA68A), r, c, alpha = alpha * 0.5f)
        drawCircle(Qn.Jade, r * 0.3f, c, alpha = alpha)
    }
    film98(a, "aywai", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val go = seg(p, 0.2f, 0.8f)
            qIcon("point", Offset(w * 0.25f, h * 0.6f), w * 0.08f, Qn.Gold, f, a.t)
            for (k in 0 until 3) cell(Offset(mix(w * 0.8f, w * 0.35f, go * (0.6f + 0.15f * k)), h * (0.5f + 0.08f * k)), w * 0.04f, f)
            tagAt(a.tag("aywai0", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Jade)
        },
        { p, f ->
            rtl172 {
                veil131(f)
                val c = Offset(w * 0.45f, h * 0.6f)
                val wrap = seg(p, 0.45f, 0.75f)
                val food = Offset(mix(w * 0.8f, w * 0.6f, seg(p, 0.2f, 0.45f)), h * 0.6f + kotlin.math.sin(a.t * 3f) * h * 0.02f)
                drawCircle(Color(0xFF6FA68A), w * 0.1f, c, alpha = f * 0.5f)
                drawCircle(Qn.Jade, w * 0.03f, c, alpha = f)
                drawCircle(Qn.Gold, w * 0.025f, food, alpha = f * seg(p, 0.15f, 0.25f))
                for (s in listOf(-1f, 1f)) drawArc(Color(0xFF6FA68A), if (s < 0) 200f else 100f, 60f, false, Offset(food.x - w * 0.06f, food.y - w * 0.06f), Size(w * 0.12f, w * 0.12f), alpha = f * wrap, style = Stroke(w * 0.02f))
                tagM172(a.tag("aywai1", 0, 0), Offset(w * 0.4f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
                tagM172(a.tag("aywai1", 0, 1), Offset(w * 0.72f, h * 0.8f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
            }
        },
        { p, f ->
            rtl172 {
                veil131(f)
                screen172(Offset(w * 0.3f, h * 0.6f), w * 0.3f, f)
                cell(Offset(w * 0.75f, h * 0.6f), w * 0.07f, f * seg(p, 0.4f, 0.5f))
                softGlow(Offset(w * 0.75f, h * 0.6f), w * 0.1f, Qn.GoldLight, f * seg(p, 0.5f, 0.65f) * 0.5f)
                tagM172(a.tag("aywai2", 0, 0), Offset(w * 0.3f, h * 0.34f), f * seg(p, 0.05f, 0.2f))
                tagM172(a.tag("aywai2", 0, 1), Offset(w * 0.75f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Jade)
            }
        },
        { p, f ->
            veil131(f)
            qIcon("speech", Offset(w * 0.5f, h * 0.36f), w * 0.12f, Qn.Parch, f, a.t)
            figure(Offset(w * 0.3f, h * 0.88f), h * 0.15f, Qn.Person, f)
            figure(Offset(w * 0.7f, h * 0.88f), h * 0.15f, Qn.Person, f)
            heart12(Offset(w * 0.3f, h * 0.6f), w * 0.07f, Qn.Gold, f * seg(p, 0.25f, 0.35f), fill = true)
            heart12(Offset(w * 0.7f, h * 0.6f), w * 0.07f, Qn.Rose, f * seg(p, 0.55f, 0.65f))
            tagAt(a.tag("aywai3", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aywai3", 0, 1), Offset(w * 0.3f, h * 0.48f), f * seg(p, 0.25f, 0.4f), ink = ArtInk.Gold)
            tagAt(a.tag("aywai3", 0, 2), Offset(w * 0.7f, h * 0.48f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ay-aql ═════════════
internal fun DrawScope.ayaqlScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayaql", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.5f, h * 0.88f), h * 0.22f, Qn.Person, f)
            val crack = seg(p, 0.35f, 0.6f)
            softGlow(Offset(w * 0.5f, h * 0.6f), w * 0.07f, Qn.GoldLight, f * (1f - crack) * 0.7f)
            drawLine(Qn.Rose, Offset(w * 0.49f, h * 0.55f), Offset(w * 0.52f, h * 0.62f), w * 0.006f, alpha = f * crack)
            tagAt(a.tag("ayaql0", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ayaql0", 0, 1), Offset(w * 0.5f, h * 0.45f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.5f, h * 0.6f), w * 0.2f, Qn.Parch, f, a.t)
            tagAt(a.tag("ayaql1", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayaql1", 0, 1), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("sprout", Offset(w * 0.3f, h * 0.7f), w * 0.14f, Qn.Jade, f * seg(p, 0.35f, 0.5f), a.t)
            qIcon("scale", Offset(w * 0.7f, h * 0.65f), w * 0.18f, Dim145, f * seg(p, 0.5f, 0.6f), a.t)
            qIcon("cross", Offset(w * 0.7f, h * 0.6f), w * 0.07f, Qn.Rose, f * seg(p, 0.65f, 0.75f), a.t)
            tagAt(a.tag("ayaql2", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayaql2", 0, 1), Offset(w * 0.3f, h * 0.46f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            val c = Offset(w * 0.5f, h * 0.62f)
            drawRect(Color(0xFF5A6478), Offset(c.x - w * 0.13f, c.y - h * 0.16f), Size(w * 0.26f, h * 0.32f), alpha = f)
            drawRect(Color(0xFF223040), Offset(c.x - w * 0.1f, c.y - h * 0.13f), Size(w * 0.2f, h * 0.06f), alpha = f)
            for (r in 0 until 3) for (q in 0 until 3) drawRect(Qn.Parch, Offset(c.x - w * 0.1f + q * w * 0.07f, c.y - h * 0.04f + r * h * 0.06f), Size(w * 0.05f, h * 0.04f), alpha = f * 0.7f)
            val flick = ((a.t * 4f).toInt() % 3)
            drawCircle(Qn.Gold, w * 0.01f, Offset(c.x - w * 0.06f + flick * w * 0.05f, c.y - h * 0.1f), alpha = f * seg(p, 0.4f, 0.5f))
            qIcon("cross", Offset(c.x + w * 0.2f, c.y - h * 0.14f), w * 0.07f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("ayaql3", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayaql3", 0, 1), Offset(w * 0.25f, h * 0.36f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ay-law ═════════════
internal fun DrawScope.aylawScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aylaw", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val c = Offset(w * 0.5f, h * 0.6f)
            for (r in 1..3) {
                drawCircle(Dim145, w * 0.08f * r, c, alpha = f * 0.4f, style = Stroke(w * 0.003f))
                val an = a.t * (1.2f / r)
                drawCircle(Qn.Parch, w * 0.015f, c + Offset(kotlin.math.cos(an) * w * 0.08f * r, kotlin.math.sin(an) * w * 0.08f * r), alpha = f)
            }
            tagAt(a.tag("aylaw0", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aylaw0", 0, 1), Offset(w * 0.5f, h * 0.92f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            rtl172 {
                veil131(f)
                qIcon("scale", Offset(w * 0.5f, h * 0.62f), w * 0.26f, Dim145, f, a.t)
                qIcon("cross", Offset(w * 0.5f, h * 0.48f), w * 0.08f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
                tagM172(a.tag("aylaw1", 0, 0), Offset(w * 0.3f, h * 0.3f), f * seg(p, 0.2f, 0.35f))
                tagM172(a.tag("aylaw1", 0, 1), Offset(w * 0.7f, h * 0.3f), f * seg(p, 0.4f, 0.55f))
            }
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.5f, h * 0.88f), h * 0.2f, Qn.Person, f)
            qIcon("check", Offset(w * 0.5f, h * 0.48f), w * 0.1f, Qn.Gold, f * seg(p, 0.3f, 0.45f), a.t)
            softGlow(Offset(w * 0.5f, h * 0.48f), w * 0.12f, Qn.GoldLight, f * seg(p, 0.3f, 0.45f) * 0.5f)
            tagAt(a.tag("aylaw2", 0, 0), Offset(w * 0.5f, h * 0.26f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.32f, h * 0.88f), h * 0.18f, Qn.Person, f)
            qIcon("speech", Offset(w * 0.45f, h * 0.5f), w * 0.1f, Qn.Parch, f * seg(p, 0.05f, 0.15f), a.t)
            qIcon("flame", Offset(w * 0.32f, h * 0.58f), w * 0.08f, Qn.Rose, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("aylaw3", 0, 0), Offset(w * 0.6f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aylaw3", 0, 1), Offset(w * 0.7f, h * 0.62f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ay-asila ═════════════
internal fun DrawScope.ayasilaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayasila", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.6f, h * 0.88f), h * 0.15f, Dim145, f)
            figure(Offset(w * 0.85f, h * 0.88f), h * 0.15f, Dim145, f)
            qIcon("coin", Offset(w * 0.72f, h * 0.66f), w * 0.05f, Qn.Gold, f, a.t)
            heart12(Offset(w * 0.25f, h * 0.62f), w * 0.1f, Qn.Gold, f * seg(p, 0.45f, 0.55f), fill = true)
            tagAt(a.tag("ayasila0", 0, 0), Offset(w * 0.72f, h * 0.44f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayasila0", 0, 1), Offset(w * 0.25f, h * 0.4f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val give = seg(p, 0.3f, 0.6f)
            figure(Offset(w * 0.35f, h * 0.88f), h * 0.18f, Qn.Person, f, lean = 0.15f)
            figure(Offset(w * 0.68f, h * 0.88f), h * 0.15f, Dim145, f)
            qIcon("sack", Offset(mix(w * 0.4f, w * 0.6f, give), h * 0.7f), w * 0.07f, Qn.Parch, f, a.t)
            tagAt(a.tag("ayasila1", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("chain", Offset(w * 0.5f, h * 0.6f), w * 0.24f, Dim145, f * (1f - seg(p, 0.45f, 0.6f)), a.t)
            softGlow(Offset(w * 0.5f, h * 0.6f), w * 0.18f, Qn.GoldLight, f * seg(p, 0.45f, 0.6f) * 0.6f)
            qIcon("light", Offset(w * 0.5f, h * 0.6f), w * 0.1f, Qn.Gold, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("ayasila2", 0, 0), Offset(w * 0.5f, h * 0.26f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.3f, h * 0.7f), w * 0.26f, Qn.Parch, f, a.t)
            val walk = seg(p, 0.15f, 0.45f)
            figure(Offset(mix(w * 0.85f, w * 0.52f, walk), h * 0.88f), h * 0.17f, Qn.Person, f, walk = a.t * 3f * (1f - seg(p, 0.45f, 0.5f)))
            qIcon("sack", Offset(w * 0.46f, h * 0.84f), w * 0.05f, Qn.Gold, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("ayasila3", 0, 0), Offset(w * 0.6f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayasila3", 0, 1), Offset(w * 0.72f, h * 0.56f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
    )
}
