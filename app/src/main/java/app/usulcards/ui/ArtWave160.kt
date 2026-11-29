package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 160 (2026-11-29): «فضائل القرآن» of Muhammad ibn 'Abd al-Wahhab, part 2: the funnels of speech, the Khawarij,
 * hiding knowledge, the three first judged, earning by the Quran, the man who slept from it, hard hearts, the two
 * weighty things, «tell us stories», 'Umar and the sunan, Mu'adh's warning, a khatma in seven, and the man on his
 * couch. Kit 153 vocabulary only. Punishments are never shown on a person: Hell only as flames along the bottom; the
 * dream of the rock is shown by the rock and the sleeper apart, never the blow; the Prophet ﷺ only his named light.
 */

private fun DrawScope.reader160(foot: Offset, tall: Float, alpha: Float, t: Float, waves: Float = 1f, color: Color = Qn.Person) {
    if (alpha <= 0.01f) return
    figure(foot, tall, color, alpha, lean = 0.12f, armsAlpha = 0f)
    qIcon("book", foot + Offset(-tall * 0.22f, -tall * 0.5f), tall * 0.32f, Qn.Parch, alpha, t)
    speech153(foot + Offset(-tall * 0.42f, -tall * 0.62f), tall * 0.22f, V153.Wave, alpha * waves, t, -1f)
}

private fun DrawScope.funnel160(c: Offset, s: Float, alpha: Float) {
    if (alpha <= 0.01f) return
    drawPath(androidx.compose.ui.graphics.Path().apply {
        moveTo(c.x - s * 0.5f, c.y - s * 0.4f); lineTo(c.x + s * 0.5f, c.y - s * 0.4f); lineTo(c.x + s * 0.08f, c.y + s * 0.1f)
        lineTo(c.x + s * 0.08f, c.y + s * 0.5f); lineTo(c.x - s * 0.08f, c.y + s * 0.5f); lineTo(c.x - s * 0.08f, c.y + s * 0.1f); close()
    }, Color(0xFF8A8296), alpha = alpha)
}

private fun DrawScope.chain160(top: Offset, n: Int, gap: Float, alpha: Float, q: Float, weak: Set<Int> = emptySet()) {
    for (k in 0 until n) {
        if (k / (n - 1f) > q) break
        val c = top + Offset(0f, gap * k)
        drawCircle(if (k in weak) V153.Weak else Qn.GoldLight, size.width * 0.018f, c, alpha = alpha, style = Stroke(size.width * 0.005f))
    }
}

// ═════════════ fq-aqmaa ═════════════
internal fun DrawScope.fqaqmaaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqaqmaa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            tagAt(a.tag("fqaqmaa0", 0, 1), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
            figure(Offset(w * 0.62f, h * 0.86f), h * 0.2f, Qn.Person, f, arms = 0.5f)
            figure(Offset(w * 0.38f, h * 0.86f), h * 0.18f, Qn.Person, f, lean = 0.2f, face = 1f)
            mercy153(Offset(w * 0.5f, h * 0.7f), f * seg(p, 0.3f, 0.5f), a.t)
            tagAt(a.tag("fqaqmaa0", 0, 0), Offset(w * 0.5f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
        },
        { p, f ->
            veil131(f)
            funnel160(Offset(w * 0.5f, h * 0.5f), w * 0.2f, f * seg(p, 0.05f, 0.2f))
            for (k in 0 until 3) {
                val ph = (a.t * 0.6f + k / 3f) % 1f
                drawCircle(V153.Wave, w * 0.012f, Offset(w * 0.5f, h * (0.3f + 0.55f * ph)), alpha = f * seg(p, 0.15f, 0.3f))
            }
            tagAt(a.tag("fqaqmaa1", 0, 0), Offset(w * 0.24f, h * 0.36f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Ember)
            tagAt(a.tag("fqaqmaa1", 0, 1), Offset(w * 0.76f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.5f, h * 0.86f), h * 0.24f, Dim145, f)
            speech153(Offset(w * 0.72f, h * 0.62f), w * 0.05f, V153.Wave, f * seg(p, 0.05f, 0.2f), a.t, -1f)
            speech153(Offset(w * 0.3f, h * 0.62f), w * 0.05f, V153.Wave, 0.6f * f * seg(p, 0.4f, 0.55f), a.t, -1f)
            tagAt(a.tag("fqaqmaa2", 0, 0), Offset(w * 0.76f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqaqmaa2", 0, 1), Offset(w * 0.24f, h * 0.36f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) {
                val x = w * (0.82f - 0.18f * k)
                qIcon("mat", Offset(x, h * 0.84f), w * 0.1f, Dim145, f, a.t)
                figure(Offset(x, h * 0.8f), h * 0.12f, Qn.Person, f * (if (k == 3) seg(p, 0.1f, 0.2f) else 0.4f))
            }
            tagAt(a.tag("fqaqmaa3", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            qIcon("cross", Offset(w * 0.28f, h * 0.6f), w * 0.05f, Qn.Rose, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("fqaqmaa3", 0, 1), Offset(w * 0.28f, h * 0.46f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ fq-khawarij ═════════════
internal fun DrawScope.fqkhawarijScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqkhawarij", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 5) {
                val x = w * (0.82f - 0.14f * k)
                qIcon("mat", Offset(x, h * 0.86f), w * 0.1f, Qn.GoldLight, 0.5f * f, a.t)
                figure(Offset(x, h * 0.82f), h * 0.14f, Dim145, f * seg(p, 0.05f + 0.05f * k, 0.15f + 0.05f * k), lean = 0.6f)
            }
            tagAt(a.tag("fqkhawarij0", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqkhawarij0", 0, 1), Offset(w * 0.5f, h * 0.46f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            reader160(Offset(w * 0.66f, h * 0.86f), h * 0.24f, f, a.t, color = Dim145)
            drawLine(Qn.Rose, Offset(w * 0.6f, h * 0.62f), Offset(w * 0.72f, h * 0.62f), w * 0.006f, alpha = f * seg(p, 0.2f, 0.35f))
            tagAt(a.tag("fqkhawarij1", 0, 0), Offset(w * 0.66f, h * 0.3f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Ember)
            val fly = seg(p, 0.5f, 0.85f)
            drawLine(Color(0xFFDADCE6), Offset(mix(w * 0.4f, w * 0.05f, fly), h * 0.5f), Offset(mix(w * 0.46f, w * 0.11f, fly), h * 0.5f), w * 0.006f, StrokeCap.Round, alpha = f * seg(p, 0.45f, 0.5f))
            tagAt(a.tag("fqkhawarij1", 0, 1), Offset(w * 0.26f, h * 0.34f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.82f, h * 0.24f), w * 0.06f, a, "fqkhawarij2", 0, f * seg(p, 0.02f, 0.15f))
            qIcon("scroll", Offset(w * 0.62f, h * 0.5f), w * 0.1f, Qn.Parch, f, a.t)
            tagAt(a.tag("fqkhawarij2", 0, 1), Offset(w * 0.62f, h * 0.7f), f * seg(p, 0.1f, 0.25f))
            val mv = seg(p, 0.4f, 0.7f)
            drawLine(Qn.Rose, Offset(w * 0.56f, h * 0.5f), Offset(mix(w * 0.56f, w * 0.32f, mv), h * 0.5f), w * 0.008f, StrokeCap.Round, alpha = f)
            crowd145(w * 0.26f, h * 0.88f, 3, h * 0.14f, f * seg(p, 0.4f, 0.55f))
            tagAt(a.tag("fqkhawarij2", 0, 2), Offset(w * 0.26f, h * 0.5f) - Offset(0f, h * 0.14f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 6) qIcon("book", Offset(w * (0.72f + 0.04f * (k % 3)), h * (0.36f + 0.06f * (k / 3))), w * 0.05f, Dim145, f * seg(p, 0.05f, 0.2f), a.t)
            tagAt(a.tag("fqkhawarij3", 0, 0), Offset(w * 0.76f, h * 0.66f), f * seg(p, 0.05f, 0.2f))
            plain97(Offset(w * 0.28f, h * 0.44f), w * 0.06f, a, "fqkhawarij2", 0, f * seg(p, 0.35f, 0.5f))
            qIcon("book", Offset(w * 0.28f, h * 0.64f), w * 0.07f, Qn.Gold, f * seg(p, 0.4f, 0.55f), a.t)
            tagAt(a.tag("fqkhawarij3", 0, 1), Offset(w * 0.28f, h * 0.82f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-kitman ═════════════
internal fun DrawScope.fqkitmanScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqkitman", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.28f, h * 0.86f), h * 0.2f, Qn.Person, f, face = 1f)
            speech153(Offset(w * 0.38f, h * 0.62f), w * 0.04f, V153.Wave, f * seg(p, 0.05f, 0.15f), a.t, 1f)
            figure(Offset(w * 0.66f, h * 0.86f), h * 0.22f, Dim145, f)
            qIcon("lock", Offset(w * 0.66f, h * 0.44f), w * 0.07f, Dim145, f * seg(p, 0.3f, 0.45f), a.t)
            flames153(0.7f * f * seg(p, 0.6f, 0.8f), a.t)
            tagAt(a.tag("fqkitman0", 0, 0), Offset(w * 0.28f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqkitman0", 0, 1), Offset(w * 0.66f, h * 0.28f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
            tagAt(a.tag("fqkitman0", 0, 2), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.5f, h * 0.48f), w * 0.14f, Qn.Parch, f, a.t)
            drawRect(Color(0xFF2A2A30), Offset(w * 0.4f, h * 0.42f), Size(w * 0.2f, h * 0.12f), alpha = 0.8f * f * seg(p, 0.3f, 0.5f))
            tagAt(a.tag("fqkitman1", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("fqkitman1", 0, 1), Offset(w * 0.5f, h * 0.72f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) chain160(Offset(w * (0.2f + 0.2f * k), h * 0.24f), 4, h * 0.1f, f, seg(p, 0.05f + 0.1f * k, 0.3f + 0.1f * k), setOf(1 + k % 2))
            tagAt(a.tag("fqkitman2", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("fqkitman2", 0, 1), Offset(w * 0.5f, h * 0.7f), f * seg(p, 0.5f, 0.65f))
            seal153(Offset(w * 0.5f, h * 0.84f), w * 0.04f, 1, f * seg(p, 0.65f, 0.8f))
            tagAt(a.tag("fqkitman2", 0, 2), Offset(w * 0.8f, h * 0.84f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val q = seg(p, 0.3f, 0.7f)
            for (k in 0 until 3) {
                val x = w * (0.75f - 0.25f * k)
                chain160(Offset(mix(x, w * 0.5f, q), h * 0.24f), 4, h * 0.08f, f, 1f, setOf(2))
            }
            tagAt(a.tag("fqkitman3", 0, 0), Offset(w * 0.5f, h * 0.66f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqkitman3", 0, 1), Offset(w * 0.5f, h * 0.78f), f * seg(p, 0.15f, 0.3f))
            tagAt(a.tag("fqkitman3", 0, 2), Offset(w * 0.5f, h * 0.9f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-awwal ═════════════
internal fun DrawScope.fqawwalScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun eyes(f: Float) { for (k in 0 until 4) qIcon("eye", Offset(w * (0.2f + 0.2f * k), h * 0.18f), w * 0.05f, Dim145, f, a.t) }
    film98(a, "fqawwal", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            eyes(f * seg(p, 0.3f, 0.45f))
            army153(Offset(w * 0.5f, h * 0.62f), w * 0.2f, true, 0.5f * f)
            figure(Offset(w * 0.5f, h * 0.86f), h * 0.22f, Qn.Person, f)
            tagAt(a.tag("fqawwal0", 0, 0), Offset(w * 0.24f, h * 0.44f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqawwal0", 0, 1), Offset(w * 0.76f, h * 0.44f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            eyes(f * seg(p, 0.3f, 0.45f))
            reader160(Offset(w * 0.5f, h * 0.86f), h * 0.22f, f, a.t)
            tagAt(a.tag("fqawwal1", 0, 0), Offset(w * 0.76f, h * 0.44f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Ember)
            tagAt(a.tag("fqawwal1", 0, 1), Offset(w * 0.24f, h * 0.44f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) qIcon("coin", Offset(w * (0.6f + 0.06f * k), h * 0.56f), w * 0.04f, Qn.Gold, f * seg(p, 0.05f, 0.2f), a.t)
            figure(Offset(w * 0.5f, h * 0.86f), h * 0.22f, Qn.Person, f, arms = 0.5f)
            tagAt(a.tag("fqawwal2", 0, 0), Offset(w * 0.76f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            flames153(0.7f * f * seg(p, 0.45f, 0.65f), a.t)
            tagAt(a.tag("fqawwal2", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val many = seg(p, 0.05f, 0.25f)
            crowd145(w * 0.26f, h * 0.88f, 4, h * 0.12f, f * many)
            reader160(Offset(w * 0.6f, h * 0.86f), h * 0.22f, f, a.t, waves = 1f)
            tagAt(a.tag("fqawwal3", 0, 0), Offset(w * 0.6f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            softGlow(Offset(w * 0.6f, h * 0.7f), w * 0.1f, Qn.GoldLight, 0.4f * f * seg(p, 0.5f, 0.7f))
            tagAt(a.tag("fqawwal3", 0, 1), Offset(w * 0.6f, h * 0.44f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-qidh ═════════════
internal fun DrawScope.fqqidhScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqqidh", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            tagAt(a.tag("fqqidh0", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            reader160(Offset(w * 0.66f, h * 0.86f), h * 0.22f, f, a.t)
            mercy153(Offset(w * 0.66f, h * 0.7f), f * seg(p, 0.15f, 0.35f), a.t)
            val st = seg(p, 0.45f, 0.8f)
            drawLine(Color(0xFFC8A870), Offset(w * 0.18f, h * (0.56f + 0.06f * (1f - st))), Offset(w * 0.38f, h * 0.56f), w * 0.008f, StrokeCap.Round, alpha = f * seg(p, 0.4f, 0.5f))
            tagAt(a.tag("fqqidh0", 0, 1), Offset(w * 0.28f, h * 0.72f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            reader160(Offset(w * 0.5f, h * 0.86f), h * 0.22f, f, a.t, color = Dim145)
            for (k in 0 until 3) {
                val ph = (a.t * 0.3f + k / 3f) % 1f
                qIcon("coin", Offset(w * (0.3f + 0.05f * k), h * (0.4f + 0.3f * ph)), w * 0.035f, Qn.Gold, f * seg(p, 0.1f, 0.25f), a.t)
            }
            tagAt(a.tag("fqqidh1", 0, 0), Offset(w * 0.26f, h * 0.26f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Ember)
            garden153(0.25f * f * seg(p, 0.45f, 0.6f), a.t)
            qIcon("cross", Offset(w * 0.76f, h * 0.36f), w * 0.05f, Qn.Rose, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("fqqidh1", 0, 1), Offset(w * 0.76f, h * 0.22f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            reader160(Offset(w * 0.72f, h * 0.86f), h * 0.2f, f, a.t)
            dua153(Offset(w * 0.72f, h * 0.5f), w * 0.06f, Qn.GoldLight, f * seg(p, 0.15f, 0.3f), a.t)
            tagAt(a.tag("fqqidh2", 0, 0), Offset(w * 0.72f, h * 0.24f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Gold)
            reader160(Offset(w * 0.3f, h * 0.86f), h * 0.2f, f * seg(p, 0.45f, 0.6f), a.t, color = Dim145)
            figure(Offset(w * 0.12f, h * 0.86f), h * 0.18f, Qn.Person, f * seg(p, 0.5f, 0.65f), face = 1f)
            tagAt(a.tag("fqqidh2", 0, 1), Offset(w * 0.24f, h * 0.38f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            chain160(Offset(w * 0.72f, h * 0.24f), 4, h * 0.11f, f, seg(p, 0.05f, 0.25f), setOf(0))
            tagAt(a.tag("fqqidh3", 0, 0), Offset(w * 0.72f, h * 0.84f), f * seg(p, 0.05f, 0.2f))
            chain160(Offset(w * 0.3f, h * 0.35f), 3, h * 0.11f, f, seg(p, 0.3f, 0.45f))
            tagAt(a.tag("fqqidh3", 0, 1), Offset(w * 0.3f, h * 0.2f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            seal153(Offset(w * 0.3f, h * 0.78f), w * 0.04f, 1, f * seg(p, 0.6f, 0.75f))
            tagAt(a.tag("fqqidh3", 0, 2), Offset(w * 0.5f, h * 0.9f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-samura ═════════════
internal fun DrawScope.fqsamuraScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqsamura", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.8f, h * 0.3f)
            sirajMunir(light, w * 0.01f, f, a.t, nameAt = light + Offset(0f, -h * 0.1f))
            qIcon("bed", Offset(w * 0.4f, h * 0.8f), w * 0.2f, Dim145, f * seg(p, 0.1f, 0.25f), a.t)
            drawCircle(Color(0xFF6A6472), w * 0.05f, Offset(w * 0.18f, h * 0.5f), alpha = f * seg(p, 0.4f, 0.55f))
            tagAt(a.tag("fqsamura0", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqsamura0", 0, 1), Offset(w * 0.18f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val roll = (a.t * 0.4f) % 1f
            drawCircle(Color(0xFF6A6472), w * 0.05f, Offset(mix(w * 0.2f, w * 0.8f, roll), h * 0.86f), alpha = f)
            qIcon("hourglass", Offset(w * 0.5f, h * 0.44f), w * 0.07f, Qn.Ember, f * seg(p, 0.3f, 0.45f), a.t)
            tagAt(a.tag("fqsamura1", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("fqsamura1", 0, 1), Offset(w * 0.5f, h * 0.62f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("moon", Offset(w * 0.8f, h * 0.16f), w * 0.06f, Qn.GoldLight, f, a.t)
            qIcon("bed", Offset(w * 0.66f, h * 0.8f), w * 0.2f, Dim145, f, a.t)
            qIcon("book", Offset(w * 0.4f, h * 0.76f), w * 0.08f, Qn.Parch, f, a.t)
            qIcon("cross", Offset(w * 0.4f, h * 0.76f), w * 0.07f, Qn.Rose, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("fqsamura2", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqsamura2", 0, 1), Offset(w * 0.66f, h * 0.44f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
            tagAt(a.tag("fqsamura2", 0, 2), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val dawn = seg(p, 0.05f, 0.4f)
            drawRect(Color(0xFF6A5A7A), Offset(0f, 0f), Size(w, h * 0.3f), alpha = 0.5f * f * dawn)
            qIcon("bed", Offset(w * 0.66f, h * 0.8f), w * 0.2f, Dim145, f, a.t)
            qIcon("mat", Offset(w * 0.3f, h * 0.84f), w * 0.12f, Qn.GoldLight, 0.5f * f, a.t)
            tagAt(a.tag("fqsamura3", 0, 0), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Ember)
            qIcon("book", Offset(w * 0.3f, h * 0.6f), w * 0.07f, Qn.Parch, f * (1f - 0.7f * seg(p, 0.4f, 0.8f)), a.t)
            tagAt(a.tag("fqsamura3", 0, 1), Offset(w * 0.3f, h * 0.48f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ fq-qaswa ═════════════
internal fun DrawScope.fqqaswaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun heart(c: Offset, s: Float, hard: Float, f: Float) {
        qIcon("heart", c, s, lerpColor(Qn.Rose, Color(0xFF5A5A62), hard), f, a.t)
        if (hard > 0.3f) crack153(c, s * 1.2f, (hard - 0.3f) / 0.7f, f)
    }
    film98(a, "fqqaswa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.78f, h * 0.28f), w * 0.07f, a, "fqqaswa0", 0, f * seg(p, 0.02f, 0.15f))
            crowd145(w * 0.36f, h * 0.88f, 5, h * 0.14f, f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("fqqaswa0", 0, 1), Offset(w * 0.36f, h * 0.5f), f * seg(p, 0.15f, 0.3f))
            heart(Offset(w * 0.5f, h * 0.3f), w * 0.08f, seg(p, 0.45f, 0.8f), f * seg(p, 0.4f, 0.5f))
            tagAt(a.tag("fqqaswa0", 0, 2), Offset(w * 0.24f, h * 0.24f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("hourglass", Offset(w * 0.76f, h * 0.5f), w * 0.07f, Qn.GoldLight, f * seg(p, 0.05f, 0.2f), a.t)
            tagAt(a.tag("fqqaswa1", 0, 0), Offset(w * 0.76f, h * 0.7f), f * seg(p, 0.05f, 0.2f))
            qIcon("book", Offset(w * 0.32f, h * 0.5f), w * 0.1f, Dim145, f * seg(p, 0.4f, 0.55f), a.t)
            qIcon("cross", Offset(w * 0.32f, h * 0.5f), w * 0.08f, Qn.Rose, f * seg(p, 0.55f, 0.7f), a.t)
            tagAt(a.tag("fqqaswa1", 0, 1), Offset(w * 0.32f, h * 0.7f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) qIcon("cup", Offset(w * (0.62f + 0.07f * k), h * 0.4f), w * 0.04f, Qn.Gold, f * seg(p, 0.05f, 0.2f), a.t)
            tagAt(a.tag("fqqaswa2", 0, 0), Offset(w * 0.72f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            val toss = seg(p, 0.4f, 0.75f)
            qIcon("book", Offset(mix(w * 0.4f, w * 0.12f, toss), mix(h * 0.6f, h * 0.84f, toss)), w * 0.08f, Qn.Parch, f, a.t)
            figure(Offset(w * 0.44f, h * 0.86f), h * 0.2f, Dim145, f, face = 1f)
            tagAt(a.tag("fqqaswa2", 0, 1), Offset(w * 0.24f, h * 0.36f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val soft = seg(p, 0.45f, 0.85f)
            heart(Offset(w * 0.5f, h * 0.42f), w * 0.12f, 1f - soft, f)
            qIcon("book", Offset(w * 0.5f, h * 0.72f), w * 0.1f, Qn.Parch, f * seg(p, 0.4f, 0.55f), a.t)
            mercy153(Offset(w * 0.5f, h * 0.42f), f * seg(p, 0.5f, 0.7f), a.t)
            tagAt(a.tag("fqqaswa3", 0, 0), Offset(w * 0.22f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("fqqaswa3", 0, 1), Offset(w * 0.78f, h * 0.24f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ fq-thaqalayn ═════════════
internal fun DrawScope.fqthaqalaynScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqthaqalayn", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            drawOval(Color(0xFF3A6A8A), Offset(w * 0.1f, h * 0.82f), Size(w * 0.3f, h * 0.06f), alpha = f)
            tagAt(a.tag("fqthaqalayn0", 0, 0), Offset(w * 0.25f, h * 0.7f), f * seg(p, 0.05f, 0.2f))
            val light = Offset(w * 0.6f, h * 0.48f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            speech153(Offset(w * 0.5f, h * 0.48f), w * 0.06f, V153.Wave, f * seg(p, 0.2f, 0.3f), a.t, -1f)
            crowd145(w * 0.6f, h * 0.9f, 7, h * 0.12f, f * seg(p, 0.1f, 0.25f), gap = 0.07f)
            qIcon("hourglass", Offset(w * 0.82f, h * 0.3f), w * 0.05f, Qn.GoldLight, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("fqthaqalayn0", 0, 1), Offset(w * 0.82f, h * 0.46f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.68f, h * 0.48f), w * 0.16f, Qn.Gold, f * seg(p, 0.05f, 0.2f), a.t)
            softGlow(Offset(w * 0.68f, h * 0.48f), w * 0.16f, Qn.GoldLight, 0.5f * f * seg(p, 0.3f, 0.5f))
            tagAt(a.tag("fqthaqalayn1", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqthaqalayn1", 0, 1), Offset(w * 0.68f, h * 0.74f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            figure(Offset(w * 0.3f, h * 0.86f), h * 0.2f, Qn.Person, f * seg(p, 0.5f, 0.65f), arms = 0.7f, face = 1f)
            tagAt(a.tag("fqthaqalayn1", 0, 2), Offset(w * 0.3f, h * 0.5f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("fqthaqalayn2", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
            qIcon("book", Offset(w * 0.72f, h * 0.48f), w * 0.12f, Qn.Gold, f, a.t)
            qIcon("house", Offset(w * 0.3f, h * 0.52f), w * 0.2f, Qn.Parch, f * seg(p, 0.1f, 0.25f), a.t)
            qIcon("heart", Offset(w * 0.3f, h * 0.36f), w * 0.05f, Qn.Rose, f * seg(p, 0.3f, 0.45f), a.t)
            tagAt(a.tag("fqthaqalayn2", 0, 1), Offset(w * 0.3f, h * 0.76f), f * seg(p, 0.15f, 0.3f))
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.5f, h * 0.24f), w * 0.1f, Qn.Gold, f, a.t)
            val hold = seg(p, 0.1f, 0.5f)
            drawLine(Qn.GoldLight, Offset(w * 0.5f, h * 0.32f), Offset(w * 0.5f, mix(h * 0.32f, h * 0.7f, hold)), w * 0.008f, StrokeCap.Round, alpha = f)
            figure(Offset(w * 0.5f, h * 0.9f), h * 0.18f, Qn.Person, f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("fqthaqalayn3", 0, 0), Offset(w * 0.24f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqthaqalayn3", 0, 1), Offset(w * 0.76f, h * 0.56f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
            figure(Offset(w * 0.2f, h * 0.9f), h * 0.16f, Dim145, f * seg(p, 0.6f, 0.75f), walk = a.t * 4f, face = -1f)
            tagAt(a.tag("fqthaqalayn3", 0, 2), Offset(w * 0.2f, h * 0.56f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ fq-qasas ═════════════
internal fun DrawScope.fqqasasScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqqasas", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.72f, h * 0.48f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            crowd145(w * 0.3f, h * 0.88f, 4, h * 0.14f, f)
            speech153(Offset(w * 0.44f, h * 0.62f), w * 0.04f, V153.Wave, f * seg(p, 0.05f, 0.15f), a.t, 1f)
            tagAt(a.tag("fqqasas0", 0, 0), Offset(w * 0.3f, h * 0.48f), f * seg(p, 0.05f, 0.2f))
            revelation153(light, f * seg(p, 0.45f, 0.65f), a.t)
            tagAt(a.tag("fqqasas0", 0, 1), Offset(w * 0.72f, h * 0.74f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.72f, h * 0.48f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            crowd145(w * 0.3f, h * 0.88f, 4, h * 0.14f, f, lean = 0.1f)
            tagAt(a.tag("fqqasas1", 0, 0), Offset(w * 0.3f, h * 0.48f), f * seg(p, 0.05f, 0.2f))
            revelation153(light, f * seg(p, 0.45f, 0.65f), a.t)
            tagAt(a.tag("fqqasas1", 0, 1), Offset(w * 0.72f, h * 0.74f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) {
                val c = Offset(w * (0.2f + 0.2f * k), h * 0.66f)
                qIcon("heart", c, w * 0.05f, Qn.Rose, f, a.t)
                mercy153(c, f * seg(p, 0.15f + 0.1f * k, 0.3f + 0.1f * k), a.t)
            }
            tagAt(a.tag("fqqasas2", 0, 1), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("fqqasas2", 0, 0), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                val from = Offset(w * (0.2f + 0.3f * k), h * 0.26f)
                val q = seg(p, 0.15f + 0.1f * k, 0.5f + 0.1f * k)
                drawCircle(V153.Wave, w * 0.012f, from + (Offset(w * 0.5f, h * 0.6f) - from) * q, alpha = f)
            }
            qIcon("book", Offset(w * 0.5f, h * 0.62f), w * 0.14f, Qn.Gold, f * seg(p, 0.05f, 0.2f), a.t)
            tagAt(a.tag("fqqasas3", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqqasas3", 0, 1), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-sunan ═════════════
internal fun DrawScope.fqsunanScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqsunan", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.72f, h * 0.4f), w * 0.08f, a, "fqsunan0", 0, 1, f * seg(p, 0.02f, 0.15f))
            qIcon("pen", Offset(w * 0.5f, h * 0.5f), w * 0.07f, Qn.GoldLight, f * seg(p, 0.2f, 0.35f), a.t)
            for (k in 0 until 3) qIcon("scroll", Offset(w * (0.18f + 0.1f * k), h * 0.5f), w * 0.06f, Qn.Parch, 0.6f * f * seg(p, 0.3f + 0.05f * k, 0.4f + 0.05f * k), a.t)
            crowd145(w * 0.3f, h * 0.88f, 4, h * 0.12f, f * seg(p, 0.5f, 0.65f))
            tagAt(a.tag("fqsunan0", 0, 1), Offset(w * 0.3f, h * 0.26f), f * seg(p, 0.3f, 0.45f))
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("fqsunan1", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            close97(Offset(w * 0.72f, h * 0.44f), w * 0.08f, a, "fqsunan0", 0, 1, f)
            val days = seg(p, 0.1f, 0.6f)
            for (k in 0 until 30) drawCircle(Qn.GoldLight, w * 0.007f, Offset(w * (0.12f + 0.025f * k), h * 0.62f), alpha = f * seg(days, k / 30f, (k + 1) / 30f))
            qIcon("book", Offset(w * 0.3f, h * 0.4f), w * 0.08f, Dim145, f * seg(p, 0.6f, 0.75f), a.t)
            tagAt(a.tag("fqsunan1", 0, 1), Offset(w * 0.3f, h * 0.84f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.5f, h * 0.46f), w * 0.16f, Qn.Gold, f, a.t)
            softGlow(Offset(w * 0.5f, h * 0.46f), w * 0.14f, Qn.GoldLight, 0.5f * f * seg(p, 0.1f, 0.3f))
            for (k in 0 until 3) qIcon("scroll", Offset(w * (0.16f + 0.08f * k), h * 0.76f), w * 0.05f, Dim145, 0.5f * f, a.t)
            tagAt(a.tag("fqsunan2", 0, 0), Offset(w * 0.78f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqsunan2", 0, 1), Offset(w * 0.24f, h * 0.24f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.7f, h * 0.46f), w * 0.12f, Qn.Gold, f, a.t)
            for (k in 0 until 4) qIcon("book", Offset(w * (0.2f + 0.08f * k), h * 0.5f), w * 0.06f, Qn.Parch, f * seg(p, 0.1f + 0.08f * k, 0.2f + 0.08f * k), a.t)
            tagAt(a.tag("fqsunan3", 0, 0), Offset(w * 0.32f, h * 0.7f), f * seg(p, 0.15f, 0.3f))
            tagAt(a.tag("fqsunan3", 0, 1), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-muadh ═════════════
internal fun DrawScope.fqmuadhScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqmuadh", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.8f, h * 0.26f), w * 0.07f, a, "fqmuadh0", 0, f * seg(p, 0.02f, 0.15f))
            for (k in 0 until 5) qIcon("coin", Offset(w * (0.2f + 0.05f * k), h * 0.36f), w * 0.04f, Qn.Gold, f * seg(p, 0.15f, 0.3f), a.t)
            tagAt(a.tag("fqmuadh0", 0, 1), Offset(w * 0.3f, h * 0.22f), f * seg(p, 0.15f, 0.3f))
            reader160(Offset(w * 0.62f, h * 0.86f), h * 0.18f, f * seg(p, 0.45f, 0.6f), a.t)
            reader160(Offset(w * 0.36f, h * 0.86f), h * 0.18f, f * seg(p, 0.5f, 0.65f), a.t, color = Dim145)
            tagAt(a.tag("fqmuadh0", 0, 2), Offset(w * 0.5f, h * 0.52f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            reader160(Offset(w * 0.68f, h * 0.86f), h * 0.2f, f, a.t, color = Dim145)
            tagAt(a.tag("fqmuadh1", 0, 0), Offset(w * 0.68f, h * 0.36f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Ember)
            qIcon("scroll", Offset(w * 0.34f, h * 0.56f), w * 0.08f, Dim145, f * seg(p, 0.3f, 0.45f), a.t)
            qIcon("cross", Offset(w * 0.34f, h * 0.56f), w * 0.08f, Qn.Rose, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("fqmuadh1", 0, 1), Offset(w * 0.34f, h * 0.76f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.62f, h * 0.86f), h * 0.2f, Dim145, f)
            speech153(Offset(w * 0.52f, h * 0.62f), w * 0.05f, V153.Wave, f * seg(p, 0.05f, 0.15f), a.t, -1f)
            softGlow(Offset(w * 0.4f, h * 0.62f), w * 0.07f, Qn.GoldLight, f * seg(p, 0.3f, 0.5f))
            figure(Offset(w * 0.24f, h * 0.86f), h * 0.2f, Qn.Person, f * seg(p, 0.45f, 0.6f), arms = 0.5f, face = 1f)
            tagAt(a.tag("fqmuadh2", 0, 0), Offset(w * 0.62f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqmuadh2", 0, 1), Offset(w * 0.34f, h * 0.36f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.64f, h * 0.86f), h * 0.22f, Qn.Person, f)
            qIcon("book", Offset(w * 0.64f, h * 0.42f), w * 0.07f, Qn.Gold, f, a.t)
            softGlow(Offset(w * 0.64f, h * 0.66f), w * 0.08f, Qn.GoldLight, 0.4f * f)
            qIcon("cross", Offset(w * 0.4f, h * 0.56f), w * 0.05f, Qn.Rose, f * seg(p, 0.3f, 0.45f), a.t)
            tagAt(a.tag("fqmuadh3", 0, 0), Offset(w * 0.4f, h * 0.36f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Ember)
            tagAt(a.tag("fqmuadh3", 0, 1), Offset(w * 0.3f, h * 0.76f), f * seg(p, 0.45f, 0.6f))
        },
    )
}

// ═════════════ fq-sab ═════════════
internal fun DrawScope.fqsabScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqsab", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.72f, h * 0.34f), w * 0.07f, a, "fqsab0", 0, f * seg(p, 0.02f, 0.15f))
            reader160(Offset(w * 0.72f, h * 0.86f), h * 0.2f, f, a.t)
            for (k in 0 until 7) qIcon("sun", Offset(w * (0.14f + 0.06f * k), h * 0.3f), w * 0.03f, Qn.Gold, f * seg(p, 0.3f + 0.04f * k, 0.36f + 0.04f * k), a.t)
            tagAt(a.tag("fqsab0", 0, 1), Offset(w * 0.32f, h * 0.46f), f * seg(p, 0.3f, 0.45f))
            for (k in 0 until 7) qIcon("moon", Offset(w * (0.14f + 0.06f * k), h * 0.62f), w * 0.03f, Qn.GoldLight, f * seg(p, 0.6f + 0.03f * k, 0.66f + 0.03f * k), a.t)
            tagAt(a.tag("fqsab0", 0, 2), Offset(w * 0.32f, h * 0.78f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            val n = listOf(30, 20, 10, 7)
            val stage = (seg(p, 0.05f, 0.75f) * 3.99f).toInt().coerceIn(0, 3)
            for (k in 0 until n[stage]) drawCircle(if (stage == 3) Qn.GoldLight else Dim145, w * 0.012f, Offset(w * (0.12f + 0.026f * k), h * 0.5f), alpha = f)
            tagAt(a.tag("fqsab1", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqsab1", 0, 1), Offset(w * 0.3f, h * 0.7f), f * seg(p, 0.7f, 0.85f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawLine(Dim145, Offset(w * 0.1f, h * 0.6f), Offset(w * 0.9f, h * 0.6f), w * 0.006f, alpha = f)
            for ((k, x) in listOf(0.8f, 0.5f, 0.2f).withIndex()) {
                drawCircle(if (k == 1) Qn.GoldLight else Qn.Rose, w * 0.025f, Offset(w * x, h * 0.6f), alpha = f * seg(p, 0.1f + 0.2f * k, 0.2f + 0.2f * k))
                tagAt(a.tag("fqsab2", 0, k), Offset(w * x, h * 0.42f), f * seg(p, 0.1f + 0.2f * k, 0.2f + 0.2f * k), ink = if (k == 1) ArtInk.Gold else ArtInk.Ember)
            }
        },
        { p, f ->
            veil131(f)
            reader160(Offset(w * 0.72f, h * 0.86f), h * 0.2f, f, a.t, waves = 1f, color = Dim145)
            for (k in 0 until 4) speech153(Offset(w * (0.6f - 0.03f * k), h * 0.6f), w * 0.03f, V153.Wave, 0.4f * f * seg(p, 0.05f, 0.2f), a.t * 3f + k, -1f)
            tagAt(a.tag("fqsab3", 0, 0), Offset(w * 0.72f, h * 0.34f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            reader160(Offset(w * 0.3f, h * 0.86f), h * 0.2f, f * seg(p, 0.4f, 0.55f), a.t)
            softGlow(Offset(w * 0.3f, h * 0.7f), w * 0.1f, Qn.GoldLight, 0.4f * f * seg(p, 0.5f, 0.7f))
            tagAt(a.tag("fqsab3", 0, 1), Offset(w * 0.3f, h * 0.34f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-arika ═════════════
internal fun DrawScope.fqarikaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun couch(f: Float) {
        drawRoundRect(Color(0xFF6B2E3A), Offset(w * 0.5f, h * 0.7f), Size(w * 0.36f, h * 0.12f), androidx.compose.ui.geometry.CornerRadius(w * 0.03f), alpha = f)
        drawRoundRect(Color(0xFF8A3A4A), Offset(w * 0.5f, h * 0.6f), Size(w * 0.06f, h * 0.12f), androidx.compose.ui.geometry.CornerRadius(w * 0.02f), alpha = f)
    }
    film98(a, "fqarika", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            couch(f)
            figure(Offset(w * 0.7f, h * 0.72f), h * 0.18f, Dim145, f, lean = 0.9f)
            tagAt(a.tag("fqarika0", 0, 0), Offset(w * 0.68f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            qIcon("scroll", Offset(w * 0.24f, h * 0.5f), w * 0.08f, Qn.Gold, f * seg(p, 0.4f, 0.55f), a.t)
            tagAt(a.tag("fqarika0", 0, 1), Offset(w * 0.24f, h * 0.7f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            couch(f)
            figure(Offset(w * 0.7f, h * 0.72f), h * 0.18f, Dim145, f, lean = 0.9f)
            speech153(Offset(w * 0.58f, h * 0.56f), w * 0.04f, V153.Wave, f * seg(p, 0.05f, 0.15f), a.t, -1f)
            qIcon("scroll", Offset(w * 0.3f, h * 0.5f), w * 0.08f, Qn.Gold, f, a.t)
            qIcon("cross", Offset(w * 0.3f, h * 0.5f), w * 0.08f, Qn.Rose, f * seg(p, 0.2f, 0.35f), a.t)
            tagAt(a.tag("fqarika1", 0, 0), Offset(w * 0.68f, h * 0.36f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Ember)
            tagAt(a.tag("fqarika1", 0, 1), Offset(w * 0.3f, h * 0.24f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.68f, h * 0.44f), w * 0.12f, Qn.Gold, f, a.t)
            qIcon("scroll", Offset(w * 0.32f, h * 0.44f), w * 0.1f, Qn.Gold, f, a.t)
            drawLine(Qn.GoldLight, Offset(w * 0.6f, h * 0.44f), Offset(w * 0.4f, h * 0.44f), w * 0.008f, StrokeCap.Round, alpha = f * seg(p, 0.3f, 0.5f))
            tagAt(a.tag("fqarika2", 0, 0), Offset(w * 0.5f, h * 0.72f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("fqarika2", 0, 1), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("mat", Offset(w * 0.76f, h * 0.62f), w * 0.12f, Qn.GoldLight, f * seg(p, 0.05f, 0.2f), a.t)
            tagAt(a.tag("fqarika3", 0, 0), Offset(w * 0.76f, h * 0.8f), f * seg(p, 0.05f, 0.2f))
            qIcon("coin", Offset(w * 0.5f, h * 0.62f), w * 0.06f, Qn.Gold, f * seg(p, 0.3f, 0.45f), a.t)
            tagAt(a.tag("fqarika3", 0, 1), Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.3f, 0.45f))
            qIcon("scroll", Offset(w * 0.24f, h * 0.62f), w * 0.08f, Qn.Gold, f * seg(p, 0.55f, 0.7f), a.t)
            tagAt(a.tag("fqarika3", 0, 2), Offset(w * 0.24f, h * 0.8f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
    )
}
