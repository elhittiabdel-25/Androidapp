package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 161 (2026-11-29): «فضائل القرآن» of Muhammad ibn 'Abd al-Wahhab, part 3, the end of the book: the ambiguous
 * verses, the slip of a scholar, opinion, disputing, differing, «rise and leave it», pride, the three in the circle,
 * idle talk, and beautifying the voice. Kit 153 vocabulary only; the Prophet ﷺ only his named light; companions
 * roundels; Allah never drawn.
 */

private fun DrawScope.reader161(foot: Offset, tall: Float, alpha: Float, t: Float, waves: Float = 1f, color: Color = Qn.Person) {
    if (alpha <= 0.01f) return
    figure(foot, tall, color, alpha, lean = 0.12f, armsAlpha = 0f)
    qIcon("book", foot + Offset(-tall * 0.22f, -tall * 0.5f), tall * 0.32f, Qn.Parch, alpha, t)
    speech153(foot + Offset(-tall * 0.42f, -tall * 0.62f), tall * 0.22f, V153.Wave, alpha * waves, t, -1f)
}

private fun DrawScope.circle161(c: Offset, r: Float, n: Int, gap: Int, alpha: Float) {
    for (k in 0 until n) {
        if (k == gap) continue
        val ang = 3.4f + 2.6f * k / (n - 1f)
        figure(Offset(c.x + r * kotlin.math.cos(ang), c.y + r * 0.25f * kotlin.math.sin(ang) + r * 0.3f), r * 0.5f, Qn.Person, alpha)
    }
}

// ═════════════ fq-mutashabih ═════════════
internal fun DrawScope.fqmutashabihScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqmutashabih", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.5f, h * 0.42f), w * 0.16f, Qn.Gold, f, a.t)
            softGlow(Offset(w * 0.42f, h * 0.42f), w * 0.06f, Qn.GoldLight, f * seg(p, 0.1f, 0.25f))
            drawCircle(Color(0xFF8A8296), w * 0.025f, Offset(w * 0.58f, h * 0.42f), alpha = f * seg(p, 0.25f, 0.4f))
            tagAt(a.tag("fqmutashabih0", 0, 0), Offset(w * 0.3f, h * 0.24f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
            tagAt(a.tag("fqmutashabih0", 0, 1), Offset(w * 0.7f, h * 0.24f), f * seg(p, 0.25f, 0.4f))
            figure(Offset(w * 0.78f, h * 0.86f), h * 0.18f, Dim145, f * seg(p, 0.5f, 0.6f), arms = 0.6f)
            qIcon("cross", Offset(w * 0.78f, h * 0.56f), w * 0.05f, Qn.Rose, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("fqmutashabih0", 0, 2), Offset(w * 0.4f, h * 0.76f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.72f, h * 0.4f), w * 0.08f, a, "fqmutashabih1", 2, 1, f * seg(p, 0.02f, 0.15f))
            plain97(Offset(w * 0.3f, h * 0.4f), w * 0.07f, a, "fqmutashabih1", 0, f * seg(p, 0.1f, 0.25f))
            for (k in 0 until 3) speech153(Offset(w * (0.38f + 0.02f * k), h * 0.4f), w * 0.03f, Qn.Rose, f * seg(p, 0.2f, 0.3f), a.t + k, 1f)
            tagAt(a.tag("fqmutashabih1", 0, 1), Offset(w * 0.3f, h * 0.62f), f * seg(p, 0.25f, 0.4f), ink = ArtInk.Ember)
            mood153(Offset(w * 0.3f, h * 0.4f), w * 0.1f, 0, f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            softGlow(Offset(w * 0.72f, h * 0.44f), w * 0.1f, Qn.GoldLight, f)
            drawCircle(Qn.GoldLight, w * 0.04f, Offset(w * 0.72f, h * 0.44f), alpha = f)
            tagAt(a.tag("fqmutashabih2", 0, 0), Offset(w * 0.72f, h * 0.66f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            val mv = seg(p, 0.35f, 0.7f)
            drawCircle(lerpColor(Color(0xFF8A8296), Qn.GoldLight, mv), w * 0.025f, Offset(mix(w * 0.28f, w * 0.62f, mv), h * 0.44f), alpha = f)
            tagAt(a.tag("fqmutashabih2", 0, 1), Offset(w * 0.3f, h * 0.66f), f * seg(p, 0.35f, 0.5f))
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("fqmutashabih3", 0, 1), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
            drawCircle(Qn.GoldLight, w * 0.05f, Offset(w * 0.5f, h * 0.42f), alpha = f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("fqmutashabih3", 0, 0), Offset(w * 0.5f, h * 0.7f), f * seg(p, 0.05f, 0.2f))
            for (k in 0 until 3) drawCircle(Color(0xFF8A8296), w * 0.025f, Offset(w * (0.36f + 0.14f * k), h * 0.56f), alpha = f * seg(p, 0.1f, 0.25f) * (1f - seg(p, 0.5f, 0.65f)))
        },
    )
}

// ═════════════ fq-zalla ═════════════
internal fun DrawScope.fqzallaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun pillars(f: Float, broken: Float) {
        for (k in 0 until 3) {
            val x = w * (0.75f - 0.25f * k)
            val crack = seg(broken, k / 3f, (k + 1) / 3f)
            drawRect(Color(0xFFCFC6B0), Offset(x - w * 0.04f, h * 0.36f), Size(w * 0.08f, h * 0.44f), alpha = f * (1f - 0.5f * crack))
            if (crack > 0f) drawLine(Color(0xFF2A2A30), Offset(x - w * 0.04f, h * 0.5f), Offset(x + w * 0.04f * crack, h * 0.6f), w * 0.006f, alpha = f)
        }
        drawRect(Color(0xFFCFC6B0), Offset(w * 0.15f, h * 0.3f), Size(w * 0.7f, h * 0.06f), alpha = f)
    }
    film98(a, "fqzalla", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            pillars(f, seg(p, 0.2f, 0.9f))
            for (k in 0 until 3) tagAt(a.tag("fqzalla0", 0, k), Offset(w * (0.75f - 0.25f * k), h * 0.88f), f * seg(p, 0.2f + 0.25f * k, 0.3f + 0.25f * k), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.5f, h * 0.6f), h * 0.2f, Qn.Person, f)
            crack153(Offset(w * 0.5f, h * 0.3f), w * 0.2f, seg(p, 0.1f, 0.3f), f)
            for (k in 0 until 8) figure(Offset(w * (0.12f + 0.1f * k + (if (k >= 4) 0.04f else 0f)), h * 0.9f), h * 0.12f, Qn.Person, f * seg(p, 0.3f + 0.04f * k, 0.4f + 0.04f * k), face = if (k < 4) 1f else -1f)
            tagAt(a.tag("fqzalla1", 0, 0), Offset(w * 0.2f, h * 0.36f), f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("fqzalla1", 0, 1), Offset(w * 0.8f, h * 0.36f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            reader161(Offset(w * 0.7f, h * 0.86f), h * 0.2f, f, a.t, color = Dim145)
            for (k in 0 until 3) speech153(Offset(w * (0.5f - 0.04f * k), h * 0.6f), w * 0.03f, Qn.Rose, f * seg(p, 0.1f, 0.2f), a.t + k, -1f)
            tagAt(a.tag("fqzalla2", 0, 0), Offset(w * 0.68f, h * 0.34f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Ember)
            qIcon("crown", Offset(w * 0.26f, h * 0.5f), w * 0.07f, Dim145, f * seg(p, 0.45f, 0.6f), a.t)
            crowd145(w * 0.26f, h * 0.9f, 3, h * 0.12f, f * seg(p, 0.5f, 0.65f), lean = 0.1f)
            tagAt(a.tag("fqzalla2", 0, 1), Offset(w * 0.26f, h * 0.32f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.5f, h * 0.86f), h * 0.22f, Qn.Person, f)
            softGlow(Offset(w * 0.5f, h * 0.7f), w * 0.1f, Qn.GoldLight, 0.4f * f)
            qIcon("cross", Offset(w * 0.24f, h * 0.56f), w * 0.05f, Qn.Rose, f * seg(p, 0.1f, 0.25f), a.t)
            tagAt(a.tag("fqzalla3", 0, 0), Offset(w * 0.24f, h * 0.36f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Ember)
            qIcon("check", Offset(w * 0.76f, h * 0.56f), w * 0.05f, Qn.Leaf, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("fqzalla3", 0, 1), Offset(w * 0.76f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-ray ═════════════
internal fun DrawScope.fqrayScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqray", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            reader161(Offset(w * 0.62f, h * 0.8f), h * 0.2f, f, a.t, color = Dim145)
            qIcon("lock", Offset(w * 0.4f, h * 0.36f), w * 0.07f, Dim145, f * seg(p, 0.1f, 0.25f), a.t)
            tagAt(a.tag("fqray0", 0, 0), Offset(w * 0.66f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("fqray0", 0, 1), Offset(w * 0.3f, h * 0.24f), f * seg(p, 0.25f, 0.4f), ink = ArtInk.Ember)
            flames153(0.6f * f * seg(p, 0.6f, 0.8f), a.t)
            tagAt(a.tag("fqray0", 0, 2), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            drawCircle(Qn.GoldLight, w * 0.06f, Offset(w * 0.24f, h * 0.44f), alpha = f, style = Stroke(w * 0.006f))
            drawCircle(Qn.GoldLight, w * 0.02f, Offset(w * 0.24f, h * 0.44f), alpha = f)
            val fly = seg(p, 0.1f, 0.4f)
            drawLine(Color(0xFFDADCE6), Offset(mix(w * 0.8f, w * 0.3f, fly), mix(h * 0.7f, h * 0.44f, fly)), Offset(mix(w * 0.86f, w * 0.36f, fly), mix(h * 0.74f, h * 0.46f, fly)), w * 0.006f, StrokeCap.Round, alpha = f)
            figure(Offset(w * 0.86f, h * 0.88f), h * 0.18f, Dim145, f, face = -1f)
            qIcon("cross", Offset(w * 0.86f, h * 0.5f), w * 0.05f, Qn.Rose, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("fqray1", 0, 0), Offset(w * 0.24f, h * 0.66f), f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("fqray1", 0, 1), Offset(w * 0.68f, h * 0.3f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            drawLine(Dim145, Offset(w * 0.86f, h * 0.84f), Offset(w * 0.5f, h * 0.84f), w * 0.004f, alpha = f)
            for (k in 0 until 5) drawLine(Dim145, Offset(w * (0.5f - 0.06f * k), h * (0.84f - 0.06f * (k % 2))), Offset(w * (0.44f - 0.06f * k), h * (0.84f - 0.06f * ((k + 1) % 2))), w * 0.004f, alpha = f * seg(p, 0.05f + 0.05f * k, 0.15f + 0.05f * k))
            drawLine(Qn.GoldLight, Offset(w * 0.86f, h * 0.6f), Offset(w * 0.14f, h * 0.6f), w * 0.006f, alpha = f * seg(p, 0.4f, 0.55f))
            tagAt(a.tag("fqray2", 0, 0), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("fqray2", 0, 1), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) {
                val x = w * (0.8f - 0.2f * k)
                drawRect(lerpColor(Qn.GoldLight, Qn.Parch, k / 3f), Offset(x - w * 0.06f, h * (0.66f - 0.1f * k)), Size(w * 0.12f, h * 0.02f), alpha = f * seg(p, 0.05f + 0.18f * k, 0.15f + 0.18f * k))
                tagAt(a.tag("fqray3", 0, k), Offset(x, h * (0.76f - 0.1f * k)), f * seg(p, 0.05f + 0.18f * k, 0.15f + 0.18f * k), ink = ArtInk.Gold)
            }
        },
    )
}

// ═════════════ fq-jidal ═════════════
internal fun DrawScope.fqjidalScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqjidal", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 2) figure(Offset(w * (0.36f + 0.28f * k), h * 0.86f), h * 0.2f, Dim145, f, arms = 0.6f, face = if (k == 0) 1f else -1f)
            for (k in 0 until 2) speech153(Offset(w * (0.44f + 0.12f * k), h * 0.62f), w * 0.04f, Qn.Rose, f * seg(p, 0.05f, 0.15f), a.t + k, if (k == 0) 1f else -1f)
            tagAt(a.tag("fqjidal0", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            seal153(Offset(w * 0.5f, h * 0.48f), w * 0.035f, 0, f * seg(p, 0.5f, 0.65f))
            tagAt(a.tag("fqjidal0", 0, 1), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 2) {
                val c = Offset(w * (0.38f + 0.24f * k), h * 0.44f)
                qIcon("scroll", c + Offset(0f, -h * 0.06f * kotlin.math.sin(a.t * 4f + k * 3f) * seg(p, 0.3f, 0.4f)), w * 0.08f, Qn.Parch, f, a.t)
            }
            crack153(Offset(w * 0.5f, h * 0.44f), w * 0.36f, seg(p, 0.35f, 0.6f), f)
            tagAt(a.tag("fqjidal1", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqjidal1", 0, 1), Offset(w * 0.5f, h * 0.72f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.4f, h * 0.44f), w * 0.08f, Qn.Gold, f, a.t)
            qIcon("scroll", Offset(w * 0.6f, h * 0.44f), w * 0.08f, Qn.Gold, f, a.t)
            drawLine(Qn.GoldLight, Offset(w * 0.46f, h * 0.44f), Offset(w * 0.54f, h * 0.44f), w * 0.008f, alpha = f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqjidal2", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            figure(Offset(w * 0.78f, h * 0.88f), h * 0.16f, Qn.Person, f * seg(p, 0.4f, 0.55f))
            figure(Offset(w * 0.22f, h * 0.88f), h * 0.2f, Qn.Person, f * seg(p, 0.4f, 0.55f), face = 1f)
            qIcon("book", Offset(w * 0.22f, h * 0.6f), w * 0.06f, Qn.Gold, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("fqjidal2", 0, 1), Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.72f, h * 0.44f), w * 0.08f, Qn.Parch, f, a.t)
            tagAt(a.tag("fqjidal3", 0, 0), Offset(w * 0.72f, h * 0.64f), f * seg(p, 0.05f, 0.2f))
            qIcon("scroll", Offset(w * 0.28f, h * 0.44f), w * 0.08f, Qn.Parch, f, a.t)
            val j = seg(p, 0.45f, 0.7f)
            drawArc(Qn.GoldLight, 180f, 180f, false, Offset(w * 0.28f, h * 0.3f), Size(w * 0.44f, h * 0.24f), alpha = f * j, style = Stroke(w * 0.006f))
            tagAt(a.tag("fqjidal3", 0, 1), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-ikhtilaf ═════════════
internal fun DrawScope.fqikhtilafScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqikhtilaf", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.72f, h * 0.4f), w * 0.08f, a, "fqikhtilaf0", 0, f * seg(p, 0.02f, 0.15f))
            reader161(Offset(w * 0.32f, h * 0.86f), h * 0.2f, f * seg(p, 0.15f, 0.3f), a.t, color = Dim145)
            tagAt(a.tag("fqikhtilaf0", 0, 1), Offset(w * 0.32f, h * 0.36f), f * seg(p, 0.35f, 0.5f))
            val go = seg(p, 0.6f, 0.95f)
            drawLine(Qn.GoldLight, Offset(w * 0.5f, h * 0.7f), Offset(mix(w * 0.5f, w * 0.88f, go), h * 0.7f), w * 0.005f, alpha = f * seg(p, 0.6f, 0.7f))
        },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.5f, h * 0.36f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            plain97(Offset(w * 0.76f, h * 0.66f), w * 0.07f, a, "fqikhtilaf0", 0, f)
            reader161(Offset(w * 0.24f, h * 0.88f), h * 0.18f, f, a.t, color = Qn.Person)
            for (k in 0 until 2) seal153(Offset(w * (0.38f + 0.24f * k), h * 0.56f), w * 0.03f, 0, f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("fqikhtilaf1", 0, 0), Offset(w * 0.5f, h * 0.68f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            tagAt(a.tag("fqikhtilaf1", 0, 1), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) figure(Offset(w * (0.2f + 0.12f * k), h * 0.86f), h * 0.16f, Qn.Person, f, arms = 0.5f * kotlin.math.sin(a.t * 3f + k), face = if (k % 2 == 0) 1f else -1f)
            for (k in 0 until 3) speech153(Offset(w * (0.26f + 0.12f * k), h * 0.66f), w * 0.03f, Qn.Rose, f * seg(p, 0.05f, 0.15f), a.t + k, if (k % 2 == 0) 1f else -1f)
            tagAt(a.tag("fqikhtilaf2", 0, 0), Offset(w * 0.38f, h * 0.44f), f * seg(p, 0.05f, 0.2f))
            val light = Offset(w * 0.82f, h * 0.5f)
            sirajMunir(light, w * 0.012f, f * seg(p, 0.35f, 0.5f), a.t, nameAt = light + Offset(0f, -h * 0.12f))
            softGlow(light, w * 0.1f, Color(0xFFB8403A), 0.5f * f * seg(p, 0.5f, 0.7f))
            tagAt(a.tag("fqikhtilaf2", 0, 1), Offset(w * 0.82f, h * 0.76f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 2) {
                val x = w * (0.7f - 0.4f * k)
                reader161(Offset(x, h * 0.86f), h * 0.2f, f * seg(p, 0.05f + 0.2f * k, 0.15f + 0.2f * k), a.t + k)
                qIcon("check", Offset(x, h * 0.36f), w * 0.05f, Qn.Leaf, f * seg(p, 0.5f, 0.65f), a.t)
            }
            tagAt(a.tag("fqikhtilaf3", 0, 0), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqikhtilaf3", 0, 1), Offset(w * 0.5f, h * 0.5f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-qumu ═════════════
internal fun DrawScope.fqqumuScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqqumu", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            circle161(Offset(w * 0.5f, h * 0.72f), w * 0.26f, 6, -1, f)
            qIcon("heart", Offset(w * 0.5f, h * 0.5f), w * 0.06f, Qn.Rose, f * seg(p, 0.05f, 0.2f), a.t)
            tagAt(a.tag("fqqumu0", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("fqqumu0", 0, 1), Offset(w * 0.5f, h * 0.38f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            qIcon("bed", Offset(w * 0.5f, h * 0.66f), w * 0.24f, Qn.Parch, f, a.t)
            val light = Offset(w * 0.5f, h * 0.52f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.14f))
            tagAt(a.tag("fqqumu1", 0, 0), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.05f, 0.2f))
            mood153(light, w * 0.1f, 0, f * seg(p, 0.4f, 0.6f))
            tagAt(a.tag("fqqumu1", 0, 1), Offset(w * 0.18f, h * 0.3f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            val leave = seg(p, 0.3f, 0.9f)
            for (k in 0 until 4) figure(Offset(mix(w * (0.3f + 0.12f * k), w * (-0.1f + 0.06f * k), leave), h * 0.88f), h * 0.14f, Qn.Person, f, walk = if (leave in 0.01f..0.99f) a.t * 5f + k else 0f, lean = 0.06f)
            tagAt(a.tag("fqqumu2", 0, 0), Offset(w * 0.7f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqqumu2", 0, 1), Offset(w * 0.7f, h * 0.46f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val apart = seg(p, 0.4f, 0.8f)
            for (k in 0 until 4) {
                val base = w * (0.38f + 0.08f * k)
                figure(Offset(base + (base - w * 0.5f) * 2f * apart, h * 0.88f), h * 0.14f, Qn.Person, f, face = if (k < 2) -1f else 1f)
            }
            for (k in 0 until 3) speech153(Offset(w * (0.42f + 0.08f * k), h * 0.66f), w * 0.03f, Qn.Rose, f * (1f - apart), a.t + k, 1f)
            tagAt(a.tag("fqqumu3", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("fqqumu3", 0, 1), Offset(w * 0.5f, h * 0.46f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-kibr ═════════════
internal fun DrawScope.fqkibrScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqkibr", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.62f, h * 0.86f), h * 0.26f, Dim145, f, lean = -0.15f)
            tagAt(a.tag("fqkibr0", 0, 0), Offset(w * 0.62f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            qIcon("scroll", Offset(mix(w * 0.4f, w * 0.18f, seg(p, 0.3f, 0.5f)), h * 0.56f), w * 0.06f, Qn.Gold, f, a.t)
            tagAt(a.tag("fqkibr0", 0, 1), Offset(w * 0.24f, h * 0.38f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
            figure(Offset(w * 0.36f, h * 0.86f), h * 0.14f, Qn.Person, f * seg(p, 0.6f, 0.7f), face = 1f)
            tagAt(a.tag("fqkibr0", 0, 2), Offset(w * 0.36f, h * 0.6f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.72f, h * 0.46f), w * 0.08f, Qn.Gold, f, a.t)
            qIcon("cross", Offset(w * 0.72f, h * 0.46f), w * 0.07f, Qn.Rose, f * seg(p, 0.1f, 0.25f), a.t)
            tagAt(a.tag("fqkibr1", 0, 0), Offset(w * 0.72f, h * 0.66f), f * seg(p, 0.1f, 0.25f))
            figure(Offset(w * 0.3f, h * 0.86f), h * 0.14f, Qn.Person, f * seg(p, 0.4f, 0.55f))
            qIcon("cross", Offset(w * 0.3f, h * 0.56f), w * 0.05f, Qn.Rose, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("fqkibr1", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.32f, h * 0.86f), h * 0.2f, Qn.Person, f, face = 1f)
            speech153(Offset(w * 0.42f, h * 0.62f), w * 0.04f, V153.Wave, f * seg(p, 0.05f, 0.15f), a.t, 1f)
            tagAt(a.tag("fqkibr2", 0, 0), Offset(w * 0.32f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            figure(Offset(w * 0.66f, h * 0.86f), h * 0.24f, Dim145, f, lean = -0.15f)
            speech153(Offset(w * 0.56f, h * 0.6f), w * 0.04f, Qn.Rose, f * seg(p, 0.45f, 0.55f), a.t, -1f)
            tagAt(a.tag("fqkibr2", 0, 1), Offset(w * 0.66f, h * 0.3f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.66f, h * 0.86f), h * 0.22f, Qn.Person, f, lean = 0.2f)
            figure(Offset(w * 0.36f, h * 0.86f), h * 0.15f, Qn.Person, f, face = 1f)
            speech153(Offset(w * 0.44f, h * 0.66f), w * 0.04f, V153.Wave, f * seg(p, 0.1f, 0.2f), a.t, 1f)
            mercy153(Offset(w * 0.66f, h * 0.7f), f * seg(p, 0.4f, 0.6f), a.t)
            tagAt(a.tag("fqkibr3", 0, 0), Offset(w * 0.66f, h * 0.34f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
            tagAt(a.tag("fqkibr3", 0, 1), Offset(w * 0.36f, h * 0.44f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-thalatha ═════════════
internal fun DrawScope.fqthalathaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqthalatha", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.6f, h * 0.48f)
            sirajMunir(light, w * 0.011f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            circle161(Offset(w * 0.6f, h * 0.68f), w * 0.2f, 7, 3, f)
            val go = seg(p, 0.2f, 0.7f)
            for (k in 0 until 3) figure(Offset(mix(w * 0.05f, w * 0.22f, go) + k * w * 0.05f, h * 0.9f), h * 0.14f, Qn.Person, f * seg(p, 0.1f, 0.2f), walk = if (go < 1f) a.t * 5f + k else 0f, lean = -0.06f, face = 1f)
            tagAt(a.tag("fqthalatha0", 0, 0), Offset(w * 0.22f, h * 0.36f), f * seg(p, 0.2f, 0.35f))
        },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.6f, h * 0.48f)
            sirajMunir(light, w * 0.011f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            circle161(Offset(w * 0.6f, h * 0.68f), w * 0.2f, 7, 3, f)
            val sit = seg(p, 0.05f, 0.3f)
            figure(Offset(mix(w * 0.26f, w * 0.6f, sit), mix(h * 0.9f, h * 0.84f, sit)), h * 0.1f, Qn.GoldLight, f)
            figure(Offset(w * 0.6f, h * 0.98f), h * 0.1f, Qn.Person, f * seg(p, 0.35f, 0.5f))
            figure(Offset(mix(w * 0.2f, w * -0.1f, seg(p, 0.6f, 0.95f)), h * 0.9f), h * 0.12f, Dim145, f, walk = a.t * 5f, lean = 0.06f)
            tagAt(a.tag("fqthalatha1", 0, 0), Offset(w * 0.62f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("fqthalatha1", 0, 1), Offset(w * 0.86f, h * 0.9f), f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("fqthalatha1", 0, 2), Offset(w * 0.2f, h * 0.36f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for ((k, x) in listOf(0.78f, 0.5f, 0.22f).withIndex()) {
                val c = Offset(w * x, h * 0.6f)
                when (k) {
                    0 -> mercy153(c, f * seg(p, 0.05f, 0.25f), a.t)
                    1 -> softGlow(c, w * 0.06f, Qn.GoldLight, 0.4f * f * seg(p, 0.35f, 0.5f))
                    else -> softGlow(c, w * 0.06f, Color(0xFF3A3040), f * seg(p, 0.65f, 0.8f))
                }
                figure(Offset(c.x, h * 0.86f), h * 0.16f, if (k == 2) Dim145 else Qn.Person, f, walk = if (k == 2) a.t * 4f else 0f, lean = if (k == 2) 0.06f else 0f)
                tagAt(a.tag("fqthalatha2", 0, k), Offset(c.x, h * 0.3f), f * seg(p, 0.05f + 0.3f * k, 0.2f + 0.3f * k), ink = if (k == 2) ArtInk.Ember else ArtInk.Gold)
            }
        },
        { p, f ->
            veil131(f)
            qIcon("scale", Offset(w * 0.5f, h * 0.56f), w * 0.16f, Qn.GoldLight, f * seg(p, 0.05f, 0.2f), a.t)
            tagAt(a.tag("fqthalatha3", 0, 0), Offset(w * 0.72f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqthalatha3", 0, 1), Offset(w * 0.28f, h * 0.3f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-lahw ═════════════
internal fun DrawScope.fqlahwScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun phone(c: Offset, s: Float, alpha: Float) {
        drawRoundRect(Color(0xFF2A2A30), Offset(c.x - s * 0.3f, c.y - s * 0.55f), Size(s * 0.6f, s * 1.1f), androidx.compose.ui.geometry.CornerRadius(s * 0.1f), alpha = alpha)
        drawRect(Color(0xFF6A8AB0), Offset(c.x - s * 0.24f, c.y - s * 0.45f), Size(s * 0.48f, s * 0.86f), alpha = alpha * (0.6f + 0.3f * kotlin.math.sin(a.t * 6f)))
    }
    film98(a, "fqlahw", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.72f, h * 0.36f), w * 0.07f, a, "fqlahw0", 0, f * seg(p, 0.02f, 0.15f))
            for (k in 0 until 3) qIcon("coin", Offset(w * (0.24f + 0.05f * k), h * 0.5f), w * 0.04f, Qn.Gold, f * seg(p, 0.3f, 0.45f), a.t)
            speech153(Offset(w * 0.34f, h * 0.36f), w * 0.04f, Qn.Rose, f * seg(p, 0.35f, 0.45f), a.t, -1f)
            tagAt(a.tag("fqlahw0", 0, 1), Offset(w * 0.3f, h * 0.7f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.72f, h * 0.46f), w * 0.12f, Qn.Gold, f, a.t)
            tagAt(a.tag("fqlahw1", 0, 1), Offset(w * 0.72f, h * 0.68f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            for (k in 0 until 3) speech153(Offset(w * (0.24f + 0.03f * k), h * 0.46f), w * 0.03f, Qn.Rose, f, a.t + k, 1f)
            tagAt(a.tag("fqlahw1", 0, 0), Offset(w * 0.28f, h * 0.68f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Ember)
            figure(Offset(w * 0.5f, h * 0.88f), h * 0.16f, Qn.Person, f * seg(p, 0.45f, 0.6f), face = -1f)
        },
        { p, f ->
            veil131(f)
            qIcon("coin", Offset(w * 0.72f, h * 0.46f), w * 0.06f, Qn.Gold, f * seg(p, 0.05f, 0.2f), a.t)
            qIcon("cross", Offset(w * 0.72f, h * 0.46f), w * 0.06f, Dim145, f * seg(p, 0.25f, 0.35f), a.t)
            tagAt(a.tag("fqlahw2", 0, 0), Offset(w * 0.72f, h * 0.64f), f * seg(p, 0.05f, 0.2f))
            qIcon("scale", Offset(w * 0.3f, h * 0.5f), w * 0.14f, Qn.GoldLight, f * seg(p, 0.4f, 0.55f), a.t)
            tagAt(a.tag("fqlahw2", 0, 1), Offset(w * 0.3f, h * 0.72f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("moon", Offset(w * 0.84f, h * 0.14f), w * 0.05f, Qn.GoldLight, f, a.t)
            figure(Offset(w * 0.64f, h * 0.86f), h * 0.2f, Qn.Person, f, lean = 0.2f, armsAlpha = 0f)
            phone(Offset(w * 0.56f, h * 0.68f), w * 0.07f, f * (1f - seg(p, 0.55f, 0.7f)))
            tagAt(a.tag("fqlahw3", 0, 0), Offset(w * 0.64f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            qIcon("book", Offset(w * 0.56f, h * 0.68f), w * 0.07f, Qn.Parch, f * seg(p, 0.6f, 0.75f), a.t)
            softGlow(Offset(w * 0.56f, h * 0.68f), w * 0.06f, Qn.GoldLight, 0.5f * f * seg(p, 0.65f, 0.8f))
            tagAt(a.tag("fqlahw3", 0, 1), Offset(w * 0.28f, h * 0.5f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-taghanni ═════════════
internal fun DrawScope.fqtaghanniScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqtaghanni", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            tagAt(a.tag("fqtaghanni0", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            reader161(Offset(w * 0.56f, h * 0.86f), h * 0.24f, f, a.t)
            for (k in 0 until 3) speech153(Offset(w * (0.42f - 0.02f * k), h * 0.6f), w * (0.04f + 0.02f * k), V153.Wave, f * seg(p, 0.15f, 0.3f), a.t + k * 0.3f, -1f)
            tagAt(a.tag("fqtaghanni0", 0, 1), Offset(w * 0.24f, h * 0.4f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            tagAt(a.tag("fqtaghanni0", 0, 2), Offset(w * 0.24f, h * 0.54f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            reader161(Offset(w * 0.68f, h * 0.86f), h * 0.22f, f, a.t)
            tagAt(a.tag("fqtaghanni1", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
            reader161(Offset(w * 0.3f, h * 0.86f), h * 0.2f, f * seg(p, 0.35f, 0.5f), a.t, waves = 0.2f, color = Dim145)
            tagAt(a.tag("fqtaghanni1", 0, 1), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("ear", Offset(w * 0.72f, h * 0.4f), w * 0.08f, Qn.GoldLight, f * seg(p, 0.05f, 0.2f), a.t)
            tagAt(a.tag("fqtaghanni2", 0, 0), Offset(w * 0.72f, h * 0.6f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            reader161(Offset(w * 0.34f, h * 0.86f), h * 0.22f, f * seg(p, 0.35f, 0.5f), a.t)
            mood153(Offset(w * 0.34f, h * 0.7f), w * 0.08f, 0, 0.6f * f * seg(p, 0.5f, 0.65f))
            tagAt(a.tag("fqtaghanni2", 0, 1), Offset(w * 0.34f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            reader161(Offset(w * 0.7f, h * 0.86f), h * 0.22f, f, a.t)
            mercy153(Offset(w * 0.7f, h * 0.7f), f * seg(p, 0.1f, 0.3f), a.t)
            tagAt(a.tag("fqtaghanni3", 0, 0), Offset(w * 0.7f, h * 0.34f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqtaghanni3", 0, 1), Offset(w * 0.7f, h * 0.48f), f * seg(p, 0.25f, 0.4f), ink = ArtInk.Gold)
            for (k in 0 until 5) drawLine(Qn.Rose, Offset(w * (0.16f + 0.05f * k), h * (0.6f + 0.05f * kotlin.math.sin(k * 1.3f))), Offset(w * (0.2f + 0.05f * k), h * (0.6f + 0.05f * kotlin.math.sin(k * 1.3f + 1f))), w * 0.006f, StrokeCap.Round, alpha = f * seg(p, 0.5f, 0.65f))
            qIcon("cross", Offset(w * 0.28f, h * 0.6f), w * 0.07f, Qn.Rose, f * seg(p, 0.6f, 0.75f), a.t)
            tagAt(a.tag("fqtaghanni3", 0, 2), Offset(w * 0.28f, h * 0.4f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
    )
}
