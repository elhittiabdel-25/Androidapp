package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 159 (2026-11-29): «فضائل القرآن» of Muhammad ibn 'Abd al-Wahhab, part 1: the one skilled in the Quran and the
 * one who stumbles, the two radiant suras, a good deed for each letter, «recite and rise», the Quran meeting its
 * companion, the people of Allah, who leads the prayer, honouring the bearer of the Quran, the parable of the rain,
 * the questioning in the grave, and Ziyad ibn Labid. Kit 153 vocabulary: recitation is sound waves from an open
 * mushaf, angels a cool white light, Paradise a green-gold light with steps, the grave a mound, the Prophet ﷺ only
 * his named light, companions roundels.
 */

private fun DrawScope.reader159(foot: Offset, tall: Float, alpha: Float, t: Float, waves: Float = 1f) {
    if (alpha <= 0.01f) return
    figure(foot, tall, Qn.Person, alpha, lean = 0.12f, armsAlpha = 0f)
    qIcon("book", foot + Offset(-tall * 0.22f, -tall * 0.5f), tall * 0.32f, Qn.Parch, alpha, t)
    speech153(foot + Offset(-tall * 0.42f, -tall * 0.62f), tall * 0.22f, V153.Wave, alpha * waves, t, -1f)
}

private fun DrawScope.steps159(n: Int, lit: Float, alpha: Float) {
    if (alpha <= 0.01f) return
    val w = size.width
    val h = size.height
    for (k in 0 until n) {
        val x = w * (0.82f - 0.6f * k / (n - 1f))
        val y = h * (0.86f - 0.6f * k / (n - 1f))
        drawRect(lerpColor(Color(0xFF5A6A50), Qn.GoldLight, if (k / (n - 1f) <= lit) 1f else 0f), Offset(x - w * 0.05f, y), Size(w * 0.1f, h * 0.02f), alpha = alpha)
    }
}

// ═════════════ fq-mahir ═════════════
internal fun DrawScope.fqmahirScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqmahir", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            reader159(Offset(w * 0.62f, h * 0.86f), h * 0.24f, f, a.t)
            for (k in 0 until 3) angel98(Offset(w * (0.2f + 0.14f * k), h * 0.32f), w * 0.04f, f * seg(p, 0.3f + 0.08f * k, 0.4f + 0.08f * k))
            tagAt(a.tag("fqmahir0", 0, 0), Offset(w * 0.62f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqmahir0", 0, 1), Offset(w * 0.34f, h * 0.52f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val step = (a.t * 0.8f) % 1f
            reader159(Offset(w * 0.5f, h * 0.86f), h * 0.24f, f, a.t, waves = if (step < 0.6f) 1f else 0.2f)
            mood153(Offset(w * 0.5f, h * 0.7f), w * 0.12f, 0, 0.4f * f)
            tagAt(a.tag("fqmahir1", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            for (k in 0 until 2) seal153(Offset(w * (0.42f + 0.16f * k), h * 0.46f), w * 0.04f, 0, f * seg(p, 0.45f + 0.1f * k, 0.55f + 0.1f * k))
            tagAt(a.tag("fqmahir1", 0, 1), Offset(w * 0.5f, h * 0.58f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 2) {
                val c = Offset(w * (0.7f - 0.4f * k), h * 0.5f)
                seal153(c, w * 0.06f, 0, f * seg(p, 0.1f + 0.3f * k, 0.25f + 0.3f * k))
                tagAt(a.tag("fqmahir2", 0, k), c + Offset(0f, h * 0.18f), f * seg(p, 0.1f + 0.3f * k, 0.25f + 0.3f * k), ink = ArtInk.Gold)
            }
        },
        { p, f ->
            veil131(f)
            val prog = seg(p, 0.05f, 0.9f)
            reader159(Offset(w * 0.66f, h * 0.86f), h * 0.24f, f, a.t, waves = 0.5f + 0.5f * prog)
            tagAt(a.tag("fqmahir3", 0, 0), Offset(w * 0.66f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            qIcon("cross", Offset(w * 0.3f, h * 0.5f), w * 0.05f, Qn.Rose, f * seg(p, 0.25f, 0.35f) * (1f - seg(p, 0.45f, 0.55f)), a.t)
            qIcon("check", Offset(w * 0.3f, h * 0.5f), w * 0.06f, Qn.Leaf, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("fqmahir3", 0, 1), Offset(w * 0.3f, h * 0.66f), f * seg(p, 0.5f, 0.65f))
            tagAt(a.tag("fqmahir3", 0, 2), Offset(w * 0.3f, h * 0.24f), f * seg(p, 0.7f, 0.85f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-zahrawan ═════════════
internal fun DrawScope.fqzahrawanScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqzahrawan", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.5f, h * 0.5f), w * 0.16f, Qn.Parch, f * seg(p, 0.02f, 0.15f), a.t)
            softGlow(Offset(w * 0.5f, h * 0.5f), w * 0.15f, Qn.GoldLight, 0.4f * f * seg(p, 0.3f, 0.5f))
            figure(Offset(w * 0.22f, h * 0.86f), h * 0.2f, Qn.Person, f * seg(p, 0.4f, 0.55f), face = 1f)
            tagAt(a.tag("fqzahrawan0", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqzahrawan0", 0, 1), Offset(w * 0.62f, h * 0.76f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 2) {
                val c = Offset(w * (0.36f + 0.28f * k), h * 0.34f)
                qIcon("cloud", c, w * 0.18f, Color(0xFFF0E6C8), f * seg(p, 0.1f + 0.1f * k, 0.25f + 0.1f * k), a.t)
                softGlow(c, w * 0.12f, Qn.GoldLight, 0.5f * f * seg(p, 0.1f + 0.1f * k, 0.25f + 0.1f * k))
            }
            figure(Offset(w * 0.5f, h * 0.86f), h * 0.2f, Qn.Person, f)
            tagAt(a.tag("fqzahrawan1", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqzahrawan1", 0, 1), Offset(w * 0.22f, h * 0.56f), f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("fqzahrawan1", 0, 2), Offset(w * 0.78f, h * 0.56f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.72f, h * 0.5f), w * 0.12f, Qn.Parch, f, a.t)
            softGlow(Offset(w * 0.72f, h * 0.5f), w * 0.12f, Qn.GoldLight, 0.5f * f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqzahrawan2", 0, 0), Offset(w * 0.72f, h * 0.72f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            qIcon("book", Offset(w * 0.3f, h * 0.5f), w * 0.1f, Dim145, f * seg(p, 0.35f, 0.5f), a.t)
            mood153(Offset(w * 0.3f, h * 0.5f), w * 0.1f, 0, f * seg(p, 0.4f, 0.55f))
            tagAt(a.tag("fqzahrawan2", 0, 1), Offset(w * 0.3f, h * 0.72f), f * seg(p, 0.4f, 0.55f))
            qIcon("cross", Offset(w * 0.5f, h * 0.22f), w * 0.05f, Qn.Rose, f * seg(p, 0.7f, 0.8f), a.t)
            tagAt(a.tag("fqzahrawan2", 0, 2), Offset(w * 0.5f, h * 0.88f), f * seg(p, 0.7f, 0.85f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 7) {
                val c = Offset(w * (0.82f - 0.11f * k), h * 0.3f)
                drawCircle(Qn.GoldLight, w * 0.022f, c, alpha = f * seg(p, 0.05f + 0.06f * k, 0.12f + 0.06f * k), style = Stroke(w * 0.005f))
            }
            tagAt(a.tag("fqzahrawan3", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqzahrawan3", 0, 1), Offset(w * 0.5f, h * 0.44f), f * seg(p, 0.45f, 0.6f))
            reader159(Offset(w * 0.5f, h * 0.88f), h * 0.2f, f, a.t)
            softGlow(Offset(w * 0.5f, h * 0.74f), w * 0.14f, Color(0xFFEFF4FA), 0.4f * f * seg(p, 0.6f, 0.8f))
            tagAt(a.tag("fqzahrawan3", 0, 2), Offset(w * 0.2f, h * 0.66f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-alm ═════════════
internal fun DrawScope.fqalmScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqalm", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.72f, h * 0.5f), w * 0.14f, Qn.Parch, f, a.t)
            tagAt(a.tag("fqalm0", 0, 0), Offset(w * 0.72f, h * 0.74f), f * seg(p, 0.05f, 0.2f))
            seal153(Offset(w * 0.46f, h * 0.5f), w * 0.035f, 0, f * seg(p, 0.25f, 0.4f))
            tagAt(a.tag("fqalm0", 0, 1), Offset(w * 0.46f, h * 0.36f), f * seg(p, 0.25f, 0.4f), ink = ArtInk.Gold)
            dots145(10, w * 0.22f, h * 0.5f, 5, Qn.GoldLight, p, f, from = 0.5f)
            tagAt(a.tag("fqalm0", 0, 2), Offset(w * 0.22f, h * 0.7f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                val c = Offset(w * (0.75f - 0.25f * k), h * 0.44f)
                tagAt(a.tag("fqalm1", 0, k), c, f * seg(p, 0.1f + 0.25f * k, 0.22f + 0.25f * k), ink = ArtInk.Gold)
                seal153(c + Offset(0f, h * 0.16f), w * 0.03f, 0, f * seg(p, 0.15f + 0.25f * k, 0.27f + 0.25f * k))
            }
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.5f, h * 0.44f), w * 0.14f, Qn.Gold, f * seg(p, 0.02f, 0.15f), a.t)
            tagAt(a.tag("fqalm2", 0, 0), Offset(w * 0.5f, h * 0.68f), f * seg(p, 0.05f, 0.2f))
            seal153(Offset(w * 0.5f, h * 0.84f), w * 0.04f, 0, f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("fqalm2", 0, 1), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) seal153(Offset(w * (0.7f + 0.08f * (k - 1)), h * 0.36f), w * 0.03f, 0, f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqalm3", 0, 0), Offset(w * 0.7f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
            dots145(30, w * 0.32f, h * 0.44f, 10, Qn.GoldLight, p, f, from = 0.35f)
            tagAt(a.tag("fqalm3", 0, 1), Offset(w * 0.32f, h * 0.7f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-irtaq ═════════════
internal fun DrawScope.fqirtaqScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqirtaq", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            garden153(f * 0.6f, a.t)
            val lit = seg(p, 0.1f, 0.9f)
            steps159(8, lit, f)
            val k = (lit * 7f).toInt().coerceIn(0, 7)
            reader159(Offset(w * (0.82f - 0.6f * k / 7f), h * (0.86f - 0.6f * k / 7f)), h * 0.12f, f, a.t)
            tagAt(a.tag("fqirtaq0", 0, 0), Offset(w * 0.3f, h * 0.84f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("fqirtaq0", 0, 1), Offset(w * 0.78f, h * 0.2f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            garden153(f * 0.6f, a.t)
            steps159(8, 0.71f, f)
            softGlow(Offset(w * (0.82f - 0.6f * 5f / 7f), h * (0.86f - 0.6f * 5f / 7f)), w * 0.06f, Qn.GoldLight, f * seg(p, 0.3f, 0.5f))
            tagAt(a.tag("fqirtaq1", 0, 0), Offset(w * 0.78f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqirtaq1", 0, 1), Offset(w * 0.3f, h * 0.84f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
        },
        { p, f ->
            garden153(f * 0.7f, a.t)
            steps159(8, seg(p, 0.1f, 0.6f), f)
            tagAt(a.tag("fqirtaq2", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            qIcon("book", Offset(w * 0.24f, h * 0.84f), w * 0.08f, Qn.Parch, f * seg(p, 0.4f, 0.55f), a.t)
            qIcon("check", Offset(w * 0.34f, h * 0.84f), w * 0.05f, Qn.Leaf, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("fqirtaq2", 0, 1), Offset(w * 0.3f, h * 0.7f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.72f, h * 0.5f), w * 0.12f, Qn.Parch, f, a.t)
            tagAt(a.tag("fqirtaq3", 0, 0), Offset(w * 0.72f, h * 0.72f), f * seg(p, 0.05f, 0.2f))
            val lit = seg(p, 0.3f, 0.85f)
            for (k in 0 until 6) drawRect(lerpColor(Dim145, Qn.GoldLight, if (k / 5f <= lit) 1f else 0f), Offset(w * (0.42f - 0.06f * k), h * (0.8f - 0.08f * k)), Size(w * 0.06f, h * 0.02f), alpha = f)
            tagAt(a.tag("fqirtaq3", 0, 1), Offset(w * 0.22f, h * 0.24f), f * seg(p, 0.4f, 0.55f))
            tagAt(a.tag("fqirtaq3", 0, 2), Offset(w * 0.22f, h * 0.38f), f * seg(p, 0.7f, 0.85f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-sahib ═════════════
internal fun DrawScope.fqsahibScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqsahib", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            grave153(Offset(w * 0.3f, h * 0.86f), w * 0.14f, f * (1f - seg(p, 0.15f, 0.35f)))
            figure(Offset(w * 0.3f, h * 0.86f), h * 0.2f, Qn.Person, f * seg(p, 0.2f, 0.35f), face = 1f)
            figure(Offset(w * 0.66f, h * 0.86f), h * 0.22f, Color(0xFF8A8278), f * seg(p, 0.4f, 0.55f))
            qIcon("book", Offset(w * 0.66f, h * 0.48f), w * 0.07f, Qn.Parch, f * seg(p, 0.4f, 0.55f), a.t)
            tagAt(a.tag("fqsahib0", 0, 0), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqsahib0", 0, 1), Offset(w * 0.66f, h * 0.3f), f * seg(p, 0.45f, 0.6f))
            speech153(Offset(w * 0.56f, h * 0.6f), w * 0.04f, V153.Wave, f * seg(p, 0.7f, 0.8f), a.t, -1f)
            tagAt(a.tag("fqsahib0", 0, 2), Offset(w * 0.48f, h * 0.16f), f * seg(p, 0.75f, 0.9f))
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.66f, h * 0.86f), h * 0.22f, Color(0xFF8A8278), f)
            qIcon("book", Offset(w * 0.66f, h * 0.48f), w * 0.07f, Qn.Parch, f, a.t)
            speech153(Offset(w * 0.56f, h * 0.62f), w * 0.05f, V153.Wave, f * seg(p, 0.05f, 0.15f), a.t, -1f)
            tagAt(a.tag("fqsahib1", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            qIcon("sun", Offset(w * 0.22f, h * 0.36f), w * 0.08f, Qn.Ember, f * seg(p, 0.35f, 0.5f), a.t)
            tagAt(a.tag("fqsahib1", 0, 1), Offset(w * 0.22f, h * 0.56f), f * seg(p, 0.35f, 0.5f))
            qIcon("moon", Offset(w * 0.36f, h * 0.36f), w * 0.06f, Qn.GoldLight, f * seg(p, 0.6f, 0.75f), a.t)
            tagAt(a.tag("fqsahib1", 0, 2), Offset(w * 0.36f, h * 0.72f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            garden153(f * 0.5f, a.t)
            qIcon("crown", Offset(w * 0.5f, h * 0.24f), w * 0.08f, Qn.Gold, f * seg(p, 0.05f, 0.2f), a.t)
            tagAt(a.tag("fqsahib2", 0, 0), Offset(w * 0.66f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("fqsahib2", 0, 1), Offset(w * 0.34f, h * 0.24f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Gold)
            figure(Offset(w * 0.7f, h * 0.86f), h * 0.18f, Qn.Person, f * seg(p, 0.4f, 0.5f))
            woman153(Offset(w * 0.82f, h * 0.86f), h * 0.18f, Color(0xFFB8AEC8), f * seg(p, 0.4f, 0.5f))
            mood153(Offset(w * 0.76f, h * 0.76f), w * 0.12f, 1, f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("fqsahib2", 0, 2), Offset(w * 0.76f, h * 0.5f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
            reader159(Offset(w * 0.32f, h * 0.86f), h * 0.18f, f * seg(p, 0.65f, 0.75f), a.t)
            tagAt(a.tag("fqsahib2", 0, 3), Offset(w * 0.4f, h * 0.5f), f * seg(p, 0.7f, 0.85f))
        },
        { p, f ->
            garden153(f * 0.7f, a.t)
            val lit = seg(p, 0.15f, 0.9f)
            steps159(7, lit, f)
            val k = (lit * 6f).toInt().coerceIn(0, 6)
            reader159(Offset(w * (0.82f - 0.6f * k / 6f), h * (0.86f - 0.6f * k / 6f)), h * 0.12f, f, a.t)
            tagAt(a.tag("fqsahib3", 0, 0), Offset(w * 0.3f, h * 0.84f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("fqsahib3", 0, 1), Offset(w * 0.78f, h * 0.2f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-ahlullah ═════════════
internal fun DrawScope.fqahlullahScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqahlullah", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            tagAt(a.tag("fqahlullah0", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            crowd145(w * 0.5f, h * 0.88f, 7, h * 0.12f, f * seg(p, 0.02f, 0.15f), gap = 0.1f)
            for (k in 0 until 3) {
                val c = Offset(w * (0.3f + 0.2f * k), h * 0.62f)
                reader159(c + Offset(0f, h * 0.24f), h * 0.18f, f * seg(p, 0.2f, 0.35f), a.t + k)
                softGlow(c, w * 0.08f, Qn.GoldLight, 0.4f * f * seg(p, 0.3f, 0.5f))
            }
            tagAt(a.tag("fqahlullah0", 0, 1), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.1f, 0.25f))
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.72f, h * 0.46f), w * 0.12f, Qn.Parch, f, a.t)
            tagAt(a.tag("fqahlullah1", 0, 0), Offset(w * 0.72f, h * 0.68f), f * seg(p, 0.05f, 0.2f))
            qIcon("mat", Offset(w * 0.3f, h * 0.84f), w * 0.14f, Qn.GoldLight, f * seg(p, 0.4f, 0.55f), a.t)
            figure(Offset(w * 0.3f, h * 0.82f), h * 0.16f, Qn.Person, f * seg(p, 0.4f, 0.55f), lean = 0.4f)
            tagAt(a.tag("fqahlullah1", 0, 1), Offset(w * 0.3f, h * 0.5f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 2) {
                val c = Offset(w * (0.68f - 0.36f * k), h * 0.46f)
                qIcon("book", c, w * 0.12f, Qn.Gold, f * seg(p, 0.05f + 0.3f * k, 0.2f + 0.3f * k), a.t)
                tagAt(a.tag("fqahlullah2", 0, k), c + Offset(0f, h * 0.2f), f * seg(p, 0.05f + 0.3f * k, 0.2f + 0.3f * k))
            }
        },
        { p, f ->
            veil131(f)
            reader159(Offset(w * 0.7f, h * 0.86f), h * 0.22f, f, a.t)
            qIcon("mat", Offset(w * 0.58f, h * 0.86f), w * 0.1f, Dim145, f, a.t)
            qIcon("cross", Offset(w * 0.58f, h * 0.76f), w * 0.05f, Qn.Rose, f * seg(p, 0.1f, 0.25f), a.t)
            tagAt(a.tag("fqahlullah3", 0, 0), Offset(w * 0.7f, h * 0.34f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Ember)
            reader159(Offset(w * 0.3f, h * 0.86f), h * 0.16f, f * seg(p, 0.4f, 0.55f), a.t)
            mercy153(Offset(w * 0.3f, h * 0.72f), f * seg(p, 0.55f, 0.75f), a.t)
            tagAt(a.tag("fqahlullah3", 0, 1), Offset(w * 0.3f, h * 0.34f), f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("fqahlullah3", 0, 2), Offset(w * 0.3f, h * 0.48f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-yaummuhum ═════════════
internal fun DrawScope.fqyaummuhumScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqyaummuhum", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            drawArc(Qn.GoldLight, 180f, 180f, false, Offset(w * 0.4f, h * 0.36f), Size(w * 0.2f, h * 0.3f), alpha = 0.6f * f, style = Stroke(w * 0.006f))
            figure(Offset(w * 0.5f, h * 0.66f), h * 0.18f, Qn.Person, f * seg(p, 0.1f, 0.25f))
            qIcon("book", Offset(w * 0.5f, h * 0.38f), w * 0.05f, Qn.Parch, f * seg(p, 0.1f, 0.25f), a.t)
            for (k in 0 until 5) figure(Offset(w * (0.26f + 0.12f * k), h * 0.9f), h * 0.14f, Qn.Person, f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqyaummuhum0", 0, 0), Offset(w * 0.2f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqyaummuhum0", 0, 1), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Gold)
            tagAt(a.tag("fqyaummuhum0", 0, 2), Offset(w * 0.8f, h * 0.24f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 2) grave153(Offset(w * (0.36f + 0.28f * k), h * 0.86f), w * 0.1f, f * 0.6f)
            val light = Offset(w * 0.5f, h * 0.36f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            speech153(Offset(w * 0.5f, h * 0.46f), w * 0.04f, V153.Wave, f * seg(p, 0.3f, 0.4f), a.t, -1f)
            tagAt(a.tag("fqyaummuhum1", 0, 0), Offset(w * 0.5f, h * 0.66f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("fqyaummuhum1", 0, 1), Offset(w * 0.5f, h * 0.56f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            grave153(Offset(w * 0.5f, h * 0.84f), w * 0.2f, f)
            qIcon("book", Offset(w * 0.4f, h * 0.7f), w * 0.06f, Qn.Gold, f * seg(p, 0.1f, 0.25f), a.t)
            softGlow(Offset(w * 0.4f, h * 0.7f), w * 0.08f, Qn.GoldLight, 0.5f * f * seg(p, 0.1f, 0.3f))
            tagAt(a.tag("fqyaummuhum2", 0, 0), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val books = listOf(10, 2, 0)
            for (k in 0 until 3) {
                val x = w * (0.72f - 0.22f * k)
                figure(Offset(x, h * 0.86f), h * 0.18f, Qn.Person, f)
                for (b in 0 until books[k]) drawRect(Qn.GoldLight, Offset(x - w * 0.04f + w * 0.008f * b, h * 0.58f), Size(w * 0.006f, h * 0.04f), alpha = f * seg(p, 0.1f, 0.25f))
            }
            tagAt(a.tag("fqyaummuhum3", 0, 0), Offset(w * 0.72f, h * 0.44f), f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("fqyaummuhum3", 0, 1), Offset(w * 0.5f, h * 0.44f), f * seg(p, 0.25f, 0.4f))
            softGlow(Offset(w * 0.72f, h * 0.72f), w * 0.08f, Qn.GoldLight, 0.6f * f * seg(p, 0.55f, 0.7f))
            tagAt(a.tag("fqyaummuhum3", 0, 2), Offset(w * 0.72f, h * 0.24f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-ijlal ═════════════
internal fun DrawScope.fqijlalScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqijlal", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            tagAt(a.tag("fqijlal0", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            figure(Offset(w * 0.6f, h * 0.86f), h * 0.2f, Color(0xFFDADADF), f, lean = 0.1f)
            figure(Offset(w * 0.38f, h * 0.86f), h * 0.2f, Qn.Person, f * seg(p, 0.3f, 0.45f), arms = 0.4f, face = 1f)
            softGlow(Offset(w * 0.6f, h * 0.7f), w * 0.1f, Qn.GoldLight, 0.4f * f * seg(p, 0.4f, 0.6f))
            tagAt(a.tag("fqijlal0", 0, 1), Offset(w * 0.6f, h * 0.44f), f * seg(p, 0.3f, 0.45f))
        },
        { p, f ->
            veil131(f)
            reader159(Offset(w * 0.7f, h * 0.86f), h * 0.2f, f * seg(p, 0.05f, 0.2f), a.t)
            tagAt(a.tag("fqijlal1", 0, 0), Offset(w * 0.7f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            figure(Offset(w * 0.3f, h * 0.86f), h * 0.22f, Qn.Person, f * seg(p, 0.45f, 0.6f))
            qIcon("scale", Offset(w * 0.3f, h * 0.5f), w * 0.08f, Qn.GoldLight, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("fqijlal1", 0, 1), Offset(w * 0.3f, h * 0.34f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            drawLine(Dim145, Offset(w * 0.1f, h * 0.6f), Offset(w * 0.9f, h * 0.6f), w * 0.006f, alpha = f)
            for ((k, x) in listOf(0.8f, 0.5f, 0.2f).withIndex()) {
                drawCircle(if (k == 1) Qn.GoldLight else Qn.Rose, w * 0.025f, Offset(w * x, h * 0.6f), alpha = f * seg(p, 0.1f + 0.2f * k, 0.2f + 0.2f * k))
                tagAt(a.tag("fqijlal2", 0, k), Offset(w * x, h * 0.42f), f * seg(p, 0.1f + 0.2f * k, 0.2f + 0.2f * k), ink = if (k == 1) ArtInk.Gold else ArtInk.Ember)
            }
        },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.5f, h * 0.5f), w * 0.12f, Dim145, f, a.t)
            for (k in 0 until 3) drawLine(Color(0xFF6A6472), Offset(w * (0.38f + 0.12f * k), h * 0.38f), Offset(w * (0.42f + 0.12f * k), h * 0.36f), w * 0.004f, alpha = f * seg(p, 0.2f, 0.35f))
            figure(Offset(w * 0.8f, h * 0.86f), h * 0.2f, Qn.Person, f * seg(p, 0.3f, 0.45f), walk = a.t * 4f, face = 1f)
            tagAt(a.tag("fqijlal3", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("fqijlal3", 0, 1), Offset(w * 0.5f, h * 0.74f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ fq-ghayth ═════════════
internal fun DrawScope.fqghaythScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun lands(f: Float, grow: Float, pool: Float) {
        drawRect(Color(0xFF4A3A28), Offset(w * 0.66f, h * 0.82f), Size(w * 0.3f, h * 0.08f), alpha = f)
        for (k in 0 until 4) qIcon("sprout", Offset(w * (0.7f + 0.07f * k), h * 0.78f), w * 0.05f * (0.4f + 0.6f * grow), Qn.Leaf, f * grow, 0f)
        drawRect(Color(0xFF6A5A48), Offset(w * 0.35f, h * 0.82f), Size(w * 0.3f, h * 0.08f), alpha = f)
        drawOval(Color(0xFF4A7AAA), Offset(w * 0.4f, h * 0.8f), Size(w * 0.2f, h * 0.04f), alpha = f * pool)
        drawRect(Color(0xFF8A7A60), Offset(w * 0.04f, h * 0.82f), Size(w * 0.3f, h * 0.08f), alpha = f)
    }
    film98(a, "fqghayth", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.5f, h * 0.2f)
            sirajMunir(light, w * 0.01f, f, a.t, nameAt = light + Offset(0f, h * 0.08f))
            qIcon("cloud", Offset(w * 0.5f, h * 0.42f), w * 0.3f, Color(0xFFB8C4D4), f * seg(p, 0.2f, 0.35f), a.t)
            for (k in 0 until 16) {
                val ph = (a.t * 1.2f + k * 0.07f) % 1f
                val x = w * (0.1f + 0.05f * k)
                drawLine(Color(0xFF8AB4E0), Offset(x, h * (0.5f + 0.3f * ph)), Offset(x - w * 0.005f, h * (0.53f + 0.3f * ph)), w * 0.004f, alpha = f * seg(p, 0.35f, 0.5f))
            }
            lands(f, 0f, 0f)
            tagAt(a.tag("fqghayth0", 0, 0), Offset(w * 0.22f, h * 0.2f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
            tagAt(a.tag("fqghayth0", 0, 1), Offset(w * 0.78f, h * 0.2f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            veil131(f)
            lands(f, seg(p, 0.05f, 0.4f), seg(p, 0.4f, 0.6f))
            tagAt(a.tag("fqghayth1", 0, 0), Offset(w * 0.81f, h * 0.6f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            for (k in 0 until 2) figure(Offset(w * (0.42f + 0.14f * k), h * 0.8f), h * 0.12f, Qn.Person, f * seg(p, 0.55f, 0.7f))
            tagAt(a.tag("fqghayth1", 0, 1), Offset(w * 0.5f, h * 0.6f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            lands(f, 1f, 1f)
            for (k in 0 until 6) {
                val ph = (a.t * 1.2f + k * 0.15f) % 1f
                drawLine(Color(0xFF8AB4E0), Offset(w * (0.08f + 0.04f * k), h * (0.6f + 0.2f * ph)), Offset(w * (0.08f + 0.04f * k), h * (0.62f + 0.2f * ph)), w * 0.004f, alpha = f * 0.6f)
            }
            qIcon("cross", Offset(w * 0.19f, h * 0.7f), w * 0.05f, Qn.Rose, f * seg(p, 0.3f, 0.45f), a.t)
            tagAt(a.tag("fqghayth2", 0, 0), Offset(w * 0.19f, h * 0.5f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("fqghayth2", 0, 1), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            reader159(Offset(w * 0.78f, h * 0.86f), h * 0.18f, f * seg(p, 0.05f, 0.2f), a.t)
            tagAt(a.tag("fqghayth3", 0, 0), Offset(w * 0.78f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            figure(Offset(w * 0.5f, h * 0.86f), h * 0.18f, Qn.Person, f * seg(p, 0.35f, 0.5f), arms = 0.5f)
            speech153(Offset(w * 0.42f, h * 0.66f), w * 0.04f, V153.Wave, f * seg(p, 0.4f, 0.5f), a.t, -1f)
            tagAt(a.tag("fqghayth3", 0, 1), Offset(w * 0.5f, h * 0.5f), f * seg(p, 0.35f, 0.5f))
            figure(Offset(w * 0.2f, h * 0.86f), h * 0.18f, Dim145, f * seg(p, 0.6f, 0.75f), walk = a.t * 4f, face = -1f)
            tagAt(a.tag("fqghayth3", 0, 2), Offset(w * 0.2f, h * 0.36f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ fq-fahm ═════════════
internal fun DrawScope.fqfahmScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqfahm", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("book", Offset(w * 0.68f, h * 0.48f), w * 0.12f, Qn.Parch, f, a.t)
            qIcon("lock", Offset(w * 0.68f, h * 0.48f), w * 0.07f, Dim145, f * seg(p, 0.3f, 0.45f), a.t)
            tagAt(a.tag("fqfahm0", 0, 0), Offset(w * 0.68f, h * 0.72f), f * seg(p, 0.05f, 0.2f))
            mood153(Offset(w * 0.3f, h * 0.5f), w * 0.12f, 2, f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("fqfahm0", 0, 1), Offset(w * 0.3f, h * 0.72f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF2A221C), Offset(0f, h * 0.5f), Size(w, h * 0.5f), alpha = f)
            figure(Offset(w * 0.5f, h * 0.86f), h * 0.2f, Qn.Person, f, face = 1f)
            for (k in 0 until 2) angel98(Offset(w * (0.2f + 0.6f * k), h * 0.62f), w * 0.04f, f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqfahm1", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.1f, 0.25f))
            mood153(Offset(w * 0.5f, h * 0.74f), w * 0.1f, 1, f * seg(p, 0.5f, 0.65f))
            tagAt(a.tag("fqfahm1", 0, 1), Offset(w * 0.5f, h * 0.4f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF2A221C), Offset(0f, h * 0.5f), Size(w, h * 0.5f), alpha = f)
            figure(Offset(w * 0.5f, h * 0.86f), h * 0.18f, Dim145, f, lean = 0.3f)
            mood153(Offset(w * 0.5f, h * 0.74f), w * 0.1f, 2, f * seg(p, 0.1f, 0.3f))
            for (k in 0 until 3) speech153(Offset(w * (0.2f + 0.3f * k), h * 0.4f), w * 0.025f, Dim145, 0.5f * f * seg(p, 0.2f, 0.35f), a.t + k, if (k < 1) 1f else -1f)
            tagAt(a.tag("fqfahm2", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("fqfahm2", 0, 1), Offset(w * 0.5f, h * 0.56f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            reader159(Offset(w * 0.6f, h * 0.86f), h * 0.22f, f, a.t)
            mercy153(Offset(w * 0.6f, h * 0.7f), f * seg(p, 0.4f, 0.6f), a.t)
            tagAt(a.tag("fqfahm3", 0, 0), Offset(w * 0.4f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("fqfahm3", 0, 1), Offset(w * 0.4f, h * 0.4f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fq-ziyad ═════════════
internal fun DrawScope.fqziyadScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fqziyad", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.7f, h * 0.6f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, h * 0.12f))
            drawLine(Qn.GoldLight, light, Offset(w * 0.7f, h * 0.15f), w * 0.004f, alpha = 0.5f * f * seg(p, 0.05f, 0.2f))
            qIcon("book", Offset(w * 0.3f, h * 0.5f), w * 0.12f, Qn.Parch, f * (1f - 0.7f * seg(p, 0.4f, 0.8f)), a.t)
            tagAt(a.tag("fqziyad0", 0, 0), Offset(w * 0.3f, h * 0.74f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
            tagAt(a.tag("fqziyad0", 0, 1), Offset(w * 0.7f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.3f, h * 0.44f), w * 0.08f, a, "fqziyad1", 0, f * seg(p, 0.02f, 0.15f))
            speech153(Offset(w * 0.42f, h * 0.44f), w * 0.05f, V153.Wave, f * seg(p, 0.15f, 0.25f), a.t, 1f)
            for (k in 0 until 3) reader159(Offset(w * (0.56f + 0.13f * k), h * 0.88f), h * 0.14f, f * seg(p, 0.35f + 0.1f * k, 0.45f + 0.1f * k), a.t + k)
            tagAt(a.tag("fqziyad1", 0, 1), Offset(w * 0.68f, h * 0.36f), f * seg(p, 0.3f, 0.45f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 2) {
                val c = Offset(w * (0.36f + 0.28f * k), h * 0.46f)
                qIcon("book", c, w * 0.12f, Dim145, f * seg(p, 0.05f + 0.1f * k, 0.2f + 0.1f * k), a.t)
            }
            crowd145(w * 0.5f, h * 0.9f, 6, h * 0.12f, f * seg(p, 0.25f, 0.4f))
            tagAt(a.tag("fqziyad2", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            qIcon("cross", Offset(w * 0.5f, h * 0.66f), w * 0.05f, Qn.Rose, f * seg(p, 0.55f, 0.7f), a.t)
            tagAt(a.tag("fqziyad2", 0, 1), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.5f, h * 0.62f), w * 0.5f, Qn.Parch, 0.4f * f, a.t)
            drawRect(Color(0xFF6A5040), Offset(w * 0.56f, h * 0.44f), Size(w * 0.2f, h * 0.02f), alpha = f)
            qIcon("book", Offset(w * 0.66f, h * 0.4f), w * 0.06f, Qn.Parch, f, a.t)
            drawRect(Color(0xFFCFCFD6), Offset(w * 0.62f, h * 0.36f), Size(w * 0.08f, h * 0.01f), alpha = 0.5f * f * seg(p, 0.2f, 0.4f))
            crowd145(w * 0.34f, h * 0.88f, 3, h * 0.14f, f)
            tagAt(a.tag("fqziyad3", 0, 0), Offset(w * 0.66f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fqziyad3", 0, 1), Offset(w * 0.34f, h * 0.56f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
    )
}
