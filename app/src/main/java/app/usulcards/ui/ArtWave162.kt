package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap

import androidx.compose.ui.graphics.drawscope.DrawScope

/*
 * Wave 162 (2026-11-29): «فقه السنة» of al-Sayyid Sabiq, the occasion prayers: shortening, its distance, a long stay,
 * joining, the fear prayer, the two Eids, the eclipse, the rain prayer, and the plague. Kit 153 vocabulary only; the
 * Prophet ﷺ only his named light; companions roundels; women covered silhouettes; Allah never drawn.
 */

internal val DayInk = Color(0xFF3A3346)
private val Mat162 = Color(0xFF3F9A5C)
private val Sand162 = Color(0xFFCBB48A)

/** [n] prayer mats (rak'ahs) in a row centred on [c]; the last [fade] of them fade out by [gone]. */
private fun DrawScope.mats162(c: Offset, n: Int, s: Float, alpha: Float, t: Float, fade: Int = 0, gone: Float = 0f, color: Color = Mat162) {
    for (k in 0 until n) {
        val x = c.x + (k - (n - 1) / 2f) * s * 1.25f
        val al = if (k >= n - fade) alpha * (1f - gone) else alpha
        qIcon("mat", Offset(x, c.y), s, color, al, t)
    }
}

private fun DrawScope.road162(y: Float, alpha: Float) {
    drawLine(Color(0xFF7A6448), Offset(0f, y), Offset(size.width, y), size.height * 0.012f, alpha = alpha)
}

private fun DrawScope.day162() = daySky12(Qn.DayTop, Qn.DayLow, size.height * 0.8f, Sand162)

/** A small plane flying left, nose at [c]. */
private fun DrawScope.plane162(c: Offset, s: Float, alpha: Float) {
    if (alpha <= 0.01f) return
    val col = Color(0xFFF4F1EA)
    drawLine(col, c, c + Offset(s, 0f), s * 0.16f, StrokeCap.Round, alpha = alpha)
    drawLine(col, c + Offset(s * 0.45f, 0f), c + Offset(s * 0.65f, s * 0.35f), s * 0.1f, StrokeCap.Round, alpha = alpha)
    drawLine(col, c + Offset(s * 0.45f, 0f), c + Offset(s * 0.65f, -s * 0.35f), s * 0.1f, StrokeCap.Round, alpha = alpha)
    drawLine(col, c + Offset(s * 0.92f, 0f), c + Offset(s * 1.02f, -s * 0.2f), s * 0.08f, StrokeCap.Round, alpha = alpha)
}

/** A rank of [n] worshippers at [deep] of the prayer (0 stand, 0.5 bow, 1 prostrate), the first at [foot], facing left. */
private fun DrawScope.rank162(foot: Offset, n: Int, tall: Float, deep: Float, alpha: Float, color: Color = Qn.Person) {
    for (k in 0 until n) {
        val f = foot + Offset(k * tall * 0.55f, 0f)
        if (deep <= 0.01f) pray12(f, tall, color, alpha) else bow12(f, tall, color, alpha, deep)
    }
}

/** Soldiers standing guard, facing left toward the enemy. */
private fun DrawScope.guards162(foot: Offset, n: Int, tall: Float, alpha: Float) {
    for (k in 0 until n) {
        val f = foot + Offset(k * tall * 0.5f, 0f)
        figure(f, tall, Qn.Person, alpha, arms = 0.3f)
        drawCircle(V153.Muslim, tall * 0.1f, f + Offset(-tall * 0.16f, -tall * 0.5f), alpha = alpha)
    }
}

// ═════════════ fs-qasr ═════════════
internal fun DrawScope.fsqasrScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fsqasr", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            tagAt(a.tag("fsqasr0", 0, 0), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.05f, 0.2f))
            mats162(Offset(w * 0.5f, h * 0.48f), 4, w * 0.12f, f * seg(p, 0.05f, 0.25f), a.t, fade = 2, gone = seg(p, 0.4f, 0.6f))
            softGlow(Offset(w * 0.5f, h * 0.48f), w * 0.18f, Qn.GoldLight, f * seg(p, 0.55f, 0.7f) * 0.6f)
            tagAt(a.tag("fsqasr0", 0, 1), Offset(w * 0.5f, h * 0.7f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("fsqasr1", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
            tagAt(a.tag("fsqasr1", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.05f, 0.2f) * (1f - 0.5f * seg(p, 0.35f, 0.5f)))
            sirajMunir(Offset(w * 0.68f, h * 0.5f), w * 0.013f, f, a.t, nameAt = Offset(w * 0.68f, h * 0.36f))
            for (k in 0 until 3) walker153(Offset(w * (0.2f + 0.1f * k), h * 0.8f), h * 0.16f, Qn.Person, f, a.t * 0.6f, -1f)
            mercy153(Offset(w * 0.3f, h * 0.8f), f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("fsqasr1", 0, 2), Offset(w * 0.5f, h * 0.9f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            road162(h * 0.62f, f)
            qIcon("house", Offset(w * 0.86f, h * 0.55f), w * 0.1f, Qn.Parch, f, a.t)
            val out = seg(p, 0.1f, 0.45f)
            val back = seg(p, 0.6f, 0.9f)
            val x = mix(mix(w * 0.8f, w * 0.18f, out), w * 0.8f, back)
            sirajMunir(Offset(x, h * 0.55f), w * 0.012f, f, a.t, nameAt = Offset(x, h * 0.44f))
            mats162(Offset(x, h * 0.72f), 2, w * 0.06f, f * seg(p, 0.1f, 0.2f), a.t)
            tagAt(a.tag("fsqasr2", 0, 0), Offset(w * 0.68f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fsqasr2", 0, 1), Offset(w * 0.32f, h * 0.24f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            row131(a, "fsqasr3", 3, h * 0.24f, p, f, from = 0.05f, step = 0.25f)
            val xs = floatArrayOf(0.8f, 0.5f, 0.2f)
            val ns = intArrayOf(2, 3, 2)
            for (k in 0 until 3) {
                val g = f * seg(p, 0.05f + 0.25f * k, 0.2f + 0.25f * k)
                when (k) {
                    0 -> sun12(Offset(w * xs[k], h * 0.42f), w * 0.04f, g)
                    1 -> drawCircle(Qn.Ember, w * 0.04f, Offset(w * xs[k], h * 0.46f), alpha = g)
                    else -> drawCircle(Qn.GoldLight, w * 0.03f, Offset(w * xs[k], h * 0.48f), alpha = g * 0.8f)
                }
                mats162(Offset(w * xs[k], h * 0.62f), ns[k], w * 0.05f, g, a.t)
            }
        },
    )
}

// ═════════════ fs-masafa ═════════════
internal fun DrawScope.fsmasafaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fsmasafa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            road162(h * 0.8f, f)
            val x = mix(w * 0.85f, w * 0.3f, seg(p, 0.05f, 0.9f))
            walker153(Offset(x, h * 0.8f), h * 0.18f, Qn.Person, f, a.t * 0.7f, -1f)
            sack153(Offset(x + h * 0.06f, h * 0.68f), w * 0.04f, f)
            tagAt(a.tag("fsmasafa0", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            lawBook153(Offset(w * 0.5f, h * 0.46f), w * 0.1f, f * seg(p, 0.45f, 0.6f))
            qIcon("cross", Offset(w * 0.5f, h * 0.46f), w * 0.07f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("fsmasafa0", 0, 1), Offset(w * 0.5f, h * 0.6f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            road162(h * 0.7f, f)
            for (k in 0 until 3) {
                val mx = w * (0.75f - 0.2f * k)
                drawLine(Qn.Parch, Offset(mx, h * 0.7f), Offset(mx, h * 0.63f), w * 0.012f, StrokeCap.Round, alpha = f * seg(p, 0.15f + 0.1f * k, 0.25f + 0.1f * k))
            }
            val x = mix(w * 0.88f, w * 0.18f, seg(p, 0.1f, 0.55f))
            sirajMunir(Offset(x, h * 0.6f), w * 0.012f, f, a.t, nameAt = Offset(x, h * 0.5f))
            tagAt(a.tag("fsmasafa1", 0, 0), Offset(w * 0.55f, h * 0.24f), f * seg(p, 0.2f, 0.35f))
            mats162(Offset(w * 0.22f, h * 0.82f), 2, w * 0.07f, f * seg(p, 0.6f, 0.75f), a.t)
            tagAt(a.tag("fsmasafa1", 0, 1), Offset(w * 0.5f, h * 0.9f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            road162(h * 0.7f, f)
            val n = (seg(p, 0.1f, 0.6f) * 8f).toInt()
            for (k in 0 until n) {
                val mx = w * (0.92f - 0.11f * k)
                drawLine(Qn.Parch, Offset(mx, h * 0.7f), Offset(mx, h * 0.64f), w * 0.01f, StrokeCap.Round, alpha = f)
            }
            camelFar153(Offset(mix(w * 0.9f, w * 0.2f, seg(p, 0.1f, 0.7f)), h * 0.68f), w * 0.1f, -1f, f, a.t)
            tagAt(a.tag("fsmasafa2", 0, 0), Offset(w * 0.65f, h * 0.26f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fsmasafa2", 0, 1), Offset(w * 0.35f, h * 0.4f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) qIcon("house", Offset(w * (0.62f + 0.1f * k), h * 0.62f), w * 0.09f, Qn.Parch, f * 0.8f, a.t)
            drawLine(Qn.Rose, Offset(w * 0.55f, h * 0.45f), Offset(w * 0.55f, h * 0.8f), w * 0.006f, alpha = f * 0.6f)
            val go = seg(p, 0.1f, 0.4f)
            val back = seg(p, 0.5f, 0.8f)
            val x = mix(mix(w * 0.75f, w * 0.5f, go), w * 0.75f, back)
            if (back > 0f) figure(Offset(x, h * 0.8f), h * 0.16f, Qn.Person, f, walk = a.t * 0.7f, face = 1f)
            else walker153(Offset(x, h * 0.8f), h * 0.16f, Qn.Person, f, a.t * 0.7f, -1f)
            tagAt(a.tag("fsmasafa3", 0, 0), Offset(w * 0.6f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            mats162(Offset(w * 0.3f, h * 0.5f), 4, w * 0.06f, f * seg(p, 0.55f, 0.7f), a.t)
            tagAt(a.tag("fsmasafa3", 0, 1), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ fs-mudda ═════════════
internal fun DrawScope.fsmuddaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun ticks(n: Int, y: Float, alpha: Float, col: Color = Qn.Parch) {
        for (k in 0 until n) {
            val x = w * (0.85f - 0.035f * (k % 20))
            val yy = y + h * 0.06f * (k / 20)
            drawLine(col, Offset(x, yy), Offset(x, yy + h * 0.04f), w * 0.006f, StrokeCap.Round, alpha = alpha)
        }
    }
    film98(a, "fsmudda", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            qIcon("house", Offset(w * 0.3f, h * 0.66f), w * 0.12f, Color(0xFFC9A46A), f, a.t)
            sirajMunir(Offset(w * 0.5f, h * 0.62f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.5f, h * 0.52f))
            ticks((seg(p, 0.1f, 0.6f) * 20f).toInt(), h * 0.3f, f)
            tagAt(a.tag("fsmudda0", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
            mats162(Offset(w * 0.7f, h * 0.84f), 2, w * 0.06f, f * seg(p, 0.3f, 0.45f), a.t)
            tagAt(a.tag("fsmudda0", 0, 1), Offset(w * 0.5f, h * 0.44f), f * seg(p, 0.65f, 0.8f))
        },
        { p, f ->
            veil131(f)
            val cyc = seg(p, 0.05f, 0.85f) * 4f
            val ph = cyc - cyc.toInt()
            if (cyc.toInt() % 2 == 0) sun12(Offset(mix(w * 0.85f, w * 0.15f, ph), h * 0.3f), w * 0.035f, f)
            else moon12(Offset(mix(w * 0.85f, w * 0.15f, ph), h * 0.3f), w * 0.03f, f)
            figure(Offset(w * 0.5f, h * 0.8f), h * 0.18f, Qn.Person, f)
            sack153(Offset(w * 0.58f, h * 0.76f), w * 0.045f, f)
            mats162(Offset(w * 0.5f, h * 0.88f), 2, w * 0.06f, f, a.t)
            tagAt(a.tag("fsmudda1", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("fsmudda1", 0, 1), Offset(w * 0.5f, h * 0.5f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            val n = (seg(p, 0.05f, 0.5f) * 5f).toInt()
            for (k in 0 until 5) {
                val c = Offset(w * (0.82f - 0.16f * k), h * 0.36f)
                drawCircle(if (k < 4) Qn.Parch else Qn.Ember, w * 0.04f, c, alpha = f * (if (k < n) 1f else 0.15f))
            }
            tagAt(a.tag("fsmudda2", 0, 0), Offset(w * 0.58f, h * 0.22f), f * seg(p, 0.05f, 0.2f))
            val full = seg(p, 0.55f, 0.7f)
            mats162(Offset(w * 0.5f, h * 0.62f), 4, w * 0.08f, f, a.t, fade = 2, gone = 1f - full)
            tagAt(a.tag("fsmudda2", 0, 1), Offset(w * 0.5f, h * 0.8f), f * full, ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val mtn = Path162.mountain(w, h)
            drawPath(mtn, Color(0xFF5A6478), alpha = f)
            for (k in 0 until 26) {
                val x = w * ((k * 0.137f) % 1f)
                val y = h * (((k * 0.29f) + a.t * 0.15f) % 0.7f) + h * 0.1f
                drawCircle(Color.White, w * 0.006f, Offset(x, y), alpha = f * 0.8f)
            }
            for (k in 0 until 6) crescent12(Offset(w * (0.8f - 0.12f * k), h * 0.62f), w * 0.03f, Qn.GoldLight, Qn.Night, f * seg(p, 0.15f + 0.08f * k, 0.22f + 0.08f * k))
            row131(a, "fsmudda3", 3, h * 0.22f, p, f, from = 0.05f, step = 0.2f)
            mats162(Offset(w * 0.5f, h * 0.84f), 2, w * 0.06f, f * seg(p, 0.7f, 0.8f), a.t)
        },
    )
}

private object Path162 {
    fun mountain(w: Float, h: Float) = androidx.compose.ui.graphics.Path().apply {
        moveTo(0f, h * 0.8f); lineTo(w * 0.25f, h * 0.42f); lineTo(w * 0.42f, h * 0.6f); lineTo(w * 0.62f, h * 0.36f)
        lineTo(w, h * 0.8f); close()
    }
}

// ═════════════ fs-jam ═════════════
internal fun DrawScope.fsjamScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fsjam", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            row131(a, "fsjam0", 3, h * 0.2f, p, f, from = 0.05f, step = 0.2f)
            val m = seg(p, 0.55f, 0.75f)
            sun12(Offset(w * 0.72f, h * 0.38f), w * 0.035f, f)
            mats162(Offset(w * 0.72f - w * 0.06f * (1f - m), h * 0.56f), 1, w * 0.07f, f, a.t)
            mats162(Offset(w * 0.72f + w * 0.06f * (1f - m), h * 0.56f), 1, w * 0.07f, f, a.t)
            moon12(Offset(w * 0.28f, h * 0.38f), w * 0.03f, f)
            mats162(Offset(w * 0.28f - w * 0.06f * (1f - m), h * 0.56f), 1, w * 0.07f, f, a.t)
            mats162(Offset(w * 0.28f + w * 0.06f * (1f - m), h * 0.56f), 1, w * 0.07f, f, a.t)
            softGlow(Offset(w * 0.5f, h * 0.56f), w * 0.3f, Qn.GoldLight, f * m * 0.3f)
        },
        { p, f ->
            veil131(f)
            val sx = mix(w * 0.85f, w * 0.35f, seg(p, 0.05f, 0.4f))
            sun12(Offset(sx, h * 0.26f), w * 0.035f, f)
            drawLine(Qn.Parch, Offset(w * 0.5f, h * 0.15f), Offset(w * 0.5f, h * 0.36f), w * 0.004f, alpha = f * 0.4f)
            tagAt(a.tag("fsjam1", 0, 0), Offset(w * 0.5f, h * 0.44f), f * seg(p, 0.25f, 0.4f), ink = ArtInk.Gold)
            sirajMunir(Offset(w * 0.6f, h * 0.68f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.6f, h * 0.58f))
            mats162(Offset(w * 0.4f, h * 0.84f), 2, w * 0.06f, f * seg(p, 0.35f, 0.5f), a.t)
            camelFar153(Offset(mix(w * 0.8f, w * 0.15f, seg(p, 0.55f, 0.95f)), h * 0.78f), w * 0.09f, -1f, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("fsjam1", 0, 1), Offset(w * 0.5f, h * 0.92f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            mosque12(Offset(w * 0.5f, h * 0.8f), w * 0.28f, Qn.Parch, Qn.Jade, f)
            sirajMunir(Offset(w * 0.5f, h * 0.48f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.5f, h * 0.38f))
            cloud38(Offset(w * 0.2f, h * 0.3f), w * 0.06f, Color(0xFF8A8296), f * seg(p, 0.05f, 0.15f))
            qIcon("cross", Offset(w * 0.2f, h * 0.3f), w * 0.06f, Qn.Rose, f * seg(p, 0.15f, 0.25f), a.t)
            army153(Offset(w * 0.82f, h * 0.3f), w * 0.12f, false, f * seg(p, 0.05f, 0.15f))
            qIcon("cross", Offset(w * 0.82f, h * 0.3f), w * 0.06f, Qn.Rose, f * seg(p, 0.15f, 0.25f), a.t)
            tagAt(a.tag("fsjam2", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.05f, 0.2f))
            mercy153(Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("fsjam2", 0, 1), Offset(w * 0.5f, h * 0.92f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Jade)
        },
        { p, f ->
            day162()
            val q = seg(p, 0.05f, 0.85f)
            sun12(Offset(mix(w * 0.8f, w * 0.15f, q), h * mix(0.2f, 0.6f, q)), w * 0.04f, f)
            plane162(Offset(mix(w * 0.85f, w * 0.15f, q), h * 0.36f), w * 0.14f, f)
            tagAt(a.tag("fsjam3", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f))
            mats162(Offset(w * 0.5f, h * 0.88f), 2, w * 0.07f, f * seg(p, 0.6f, 0.75f), a.t)
            tagAt(a.tag("fsjam3", 0, 1), Offset(w * 0.5f, h * 0.7f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fs-khawf ═════════════
internal fun DrawScope.fskhawfScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    val g = h * 0.8f
    film98(a, "fskhawf", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            army153(Offset(w * 0.12f, h * 0.62f), w * 0.16f, false, f)
            guards162(Offset(w * 0.32f, g), 3, h * 0.16f, f * seg(p, 0.35f, 0.5f))
            pray12(Offset(w * 0.68f, g), h * 0.18f, Qn.GoldLight, f)
            rank162(Offset(w * 0.76f, g), 3, h * 0.15f, 0f, f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fskhawf0", 0, 0), Offset(w * 0.75f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fskhawf0", 0, 1), Offset(w * 0.4f, h * 0.36f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            army153(Offset(w * 0.12f, h * 0.62f), w * 0.16f, false, f)
            sirajMunir(Offset(w * 0.62f, h * 0.66f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.62f, h * 0.56f))
            val d = if (p < 0.4f) mix(0f, 0.5f, seg(p, 0.05f, 0.15f)) * (1f - seg(p, 0.2f, 0.3f)) + seg(p, 0.3f, 0.38f) else 0f
            val leave = seg(p, 0.6f, 0.9f)
            rank162(Offset(mix(w * 0.72f, w * 0.3f, leave), g), 3, h * 0.15f, d, f)
            tagAt(a.tag("fskhawf1", 0, 0), Offset(w * 0.8f, h * 0.3f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("fskhawf1", 0, 1), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.4f, 0.55f))
            tagAt(a.tag("fskhawf1", 0, 2), Offset(w * 0.28f, h * 0.4f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            army153(Offset(w * 0.12f, h * 0.62f), w * 0.16f, false, f)
            sirajMunir(Offset(w * 0.62f, h * 0.66f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.62f, h * 0.56f))
            val come = seg(p, 0.05f, 0.3f)
            rank162(Offset(mix(w * 0.3f, w * 0.72f, come), g), 3, h * 0.15f, if (come < 1f) 0f else 0.5f * seg(p, 0.32f, 0.4f) * (1f - seg(p, 0.42f, 0.5f)), f)
            for (k in 0 until 3) kneel80(Offset(w * 0.72f + k * h * 0.08f, g - h * 0.05f), h * 0.15f, Qn.Person, f * seg(p, 0.55f, 0.6f))
            tagAt(a.tag("fskhawf2", 0, 0), Offset(w * 0.45f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fskhawf2", 0, 1), Offset(w * 0.75f, h * 0.36f), f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("fskhawf2", 0, 2), Offset(w * 0.5f, h * 0.9f), f * seg(p, 0.75f, 0.9f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            army153(Offset(w * 0.12f, h * 0.62f), w * 0.16f, false, f)
            val sw = seg(p, 0.3f, 0.6f)
            guards162(Offset(mix(w * 0.32f, w * 0.68f, sw), g), 3, h * 0.15f, f)
            rank162(Offset(mix(w * 0.68f, w * 0.32f, sw), g - h * 0.12f), 3, h * 0.13f, 0.5f * (1f - sw), f * 0.9f)
            tagAt(a.tag("fskhawf3", 0, 0), Offset(w * 0.7f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("fskhawf3", 0, 1), Offset(w * 0.35f, h * 0.24f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fs-id ═════════════
internal fun DrawScope.fsidScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "fsid", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { day162() },
        { p, f ->
            sun12(Offset(w * 0.82f, h * 0.2f), w * 0.04f, f)
            mosque12(Offset(w * 0.25f, h * 0.8f), w * 0.2f, Qn.Parch, Qn.Jade, f * 0.8f)
            speech153(Offset(w * 0.25f, h * 0.44f), w * 0.06f, V153.Wave, f * seg(p, 0.35f, 0.45f) * (1f - seg(p, 0.6f, 0.7f)), a.t)
            qIcon("cross", Offset(w * 0.2f, h * 0.44f), w * 0.07f, Qn.Rose, f * seg(p, 0.55f, 0.65f), a.t)
            mats162(Offset(w * 0.65f, h * 0.72f), 2, w * 0.1f, f * seg(p, 0.05f, 0.2f), a.t)
            tagAt(a.tag("fsid0", 0, 0), Offset(w * 0.65f, h * 0.52f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("fsid0", 0, 1), Offset(w * 0.4f, h * 0.24f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            val a7 = (seg(p, 0.1f, 0.45f) * 7f).toInt()
            val a5 = (seg(p, 0.55f, 0.85f) * 5f).toInt()
            for (k in 0 until 7) drawCircle(Qn.Gold, w * 0.025f, Offset(w * (0.84f - 0.065f * k), h * 0.42f), alpha = f * (if (k < a7) 1f else 0.15f))
            for (k in 0 until 5) drawCircle(Qn.Gold, w * 0.025f, Offset(w * (0.78f - 0.065f * k), h * 0.66f), alpha = f * (if (k < a5) 1f else 0.15f))
            tagAt(a.tag("fsid1", 0, 0), Offset(w * 0.35f, h * 0.3f), f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("fsid1", 0, 1), Offset(w * 0.35f, h * 0.8f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            sun12(Offset(w * 0.82f, h * 0.2f), w * 0.04f, f)
            val q = seg(p, 0.05f, 0.5f)
            for (k in 0 until 4) woman153(Offset(mix(w * 0.95f, w * 0.5f, q) + k * w * 0.07f, h * 0.8f), h * 0.17f, Color(0xFF3C3550), f)
            mats162(Offset(w * 0.22f, h * 0.84f), 2, w * 0.07f, f, a.t)
            tagAt(a.tag("fsid2", 0, 0), Offset(w * 0.7f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            softGlow(Offset(w * 0.6f, h * 0.6f), w * 0.3f, Qn.GoldLight, f * seg(p, 0.55f, 0.7f) * 0.35f)
            tagAt(a.tag("fsid2", 0, 1), Offset(w * 0.4f, h * 0.24f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            sun12(Offset(w * 0.82f, h * 0.2f), w * 0.04f, f)
            qIcon("house", Offset(w * 0.82f, h * 0.68f), w * 0.12f, Qn.Parch, f, a.t)
            mats162(Offset(w * 0.15f, h * 0.7f), 2, w * 0.06f, f, a.t)
            drawLine(Qn.Soil, Offset(w * 0.75f, h * 0.58f), Offset(w * 0.2f, h * 0.58f), w * 0.01f, alpha = f * 0.8f)
            drawLine(Qn.Soil, Offset(w * 0.75f, h * 0.84f), Offset(w * 0.2f, h * 0.84f), w * 0.01f, alpha = f * 0.8f)
            val go = seg(p, 0.3f, 0.6f)
            val back = seg(p, 0.65f, 0.95f)
            if (back <= 0f) walker153(Offset(mix(w * 0.75f, w * 0.25f, go), h * 0.58f), h * 0.14f, DayInk, f, a.t * 0.7f, -1f)
            else figure(Offset(mix(w * 0.25f, w * 0.75f, back), h * 0.84f), h * 0.14f, DayInk, f, walk = a.t * 0.7f, face = 1f)
            tagAt(a.tag("fsid3", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fsid3", 0, 1), Offset(w * 0.5f, h * 0.94f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fs-kusuf ═════════════
internal fun DrawScope.fskusufScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun eclipse(c: Offset, r: Float, q: Float, alpha: Float) {
        drawCircle(Qn.Gold, r, c, alpha = alpha)
        drawCircle(Color(0xFF14102A), r * 0.98f, c + Offset(mix(r * 2.2f, 0f, q), 0f), alpha = alpha)
    }
    film98(a, "fskusuf", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            eclipse(Offset(w * 0.7f, h * 0.28f), w * 0.07f, seg(p, 0.05f, 0.4f), f)
            mosque12(Offset(w * 0.3f, h * 0.8f), w * 0.22f, Qn.Parch, Qn.Jade, f)
            speech153(Offset(w * 0.24f, h * 0.42f), w * 0.07f, V153.Wave, f * seg(p, 0.4f, 0.5f), a.t)
            tagAt(a.tag("fskusuf0", 0, 1), Offset(w * 0.35f, h * 0.24f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
            tagAt(a.tag("fskusuf0", 0, 0), Offset(w * 0.7f, h * 0.5f), f * seg(p, 0.1f, 0.25f))
        },
        { p, f ->
            veil131(f)
            val st = intArrayOf(0, 1, 0, 1, 0, 2)
            val q = seg(p, 0.05f, 0.9f) * 5f
            val i = q.toInt().coerceAtMost(4)
            val fr = q - i
            val d0 = st[i] * 0.5f
            val d1 = st[i + 1] * 0.5f
            bow12(Offset(w * 0.5f, h * 0.8f), h * 0.22f, Qn.Person, f, mix(d0, d1, seg(fr, 0.3f, 0.7f)))
            val nq = ((q + 1f) / 2f).toInt().coerceAtMost(2)
            val nr = ((q) / 2f + 0.25f).toInt().coerceAtMost(2)
            for (k in 0 until 2) drawCircle(Qn.Parch, w * 0.025f, Offset(w * (0.78f - 0.07f * k), h * 0.4f), alpha = f * (if (k < nq) 1f else 0.15f))
            for (k in 0 until 2) drawCircle(Qn.Jade, w * 0.025f, Offset(w * (0.29f - 0.07f * k), h * 0.4f), alpha = f * (if (k < nr) 1f else 0.15f))
            tagAt(a.tag("fskusuf1", 0, 0), Offset(w * 0.75f, h * 0.26f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("fskusuf1", 0, 1), Offset(w * 0.25f, h * 0.26f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            sun12(Offset(w * 0.68f, h * 0.36f), w * 0.05f, f)
            moon12(Offset(w * 0.32f, h * 0.36f), w * 0.045f, f)
            tagAt(a.tag("fskusuf2", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            sirajMunir(Offset(w * 0.5f, h * 0.62f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.5f, h * 0.72f))
            tagAt(a.tag("fskusuf2", 0, 1), Offset(w * 0.5f, h * 0.5f), f * seg(p, 0.3f, 0.45f))
            mats162(Offset(w * 0.5f, h * 0.84f), 2, w * 0.07f, f * seg(p, 0.65f, 0.75f), a.t)
            tagAt(a.tag("fskusuf2", 0, 2), Offset(w * 0.5f, h * 0.94f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            eclipse(Offset(w * 0.7f, h * 0.3f), w * 0.06f, 0.8f, f)
            grave153(Offset(w * 0.3f, h * 0.74f), w * 0.12f, f)
            tagAt(a.tag("fskusuf3", 0, 0), Offset(w * 0.3f, h * 0.52f), f * seg(p, 0.05f, 0.2f))
            drawLine(Qn.Parch, Offset(w * 0.38f, h * 0.62f), Offset(w * 0.62f, h * 0.38f), w * 0.006f, alpha = f * seg(p, 0.3f, 0.4f) * 0.6f)
            qIcon("cross", Offset(w * 0.5f, h * 0.5f), w * 0.08f, Qn.Rose, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("fskusuf3", 0, 1), Offset(w * 0.7f, h * 0.56f), f * seg(p, 0.3f, 0.45f))
        },
    )
}

// ═════════════ fs-istisqa ═════════════
internal fun DrawScope.fsistisqaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun dry(f: Float) {
        drawRect(Color(0xFF9A7A50), Offset(0f, h * 0.8f), Size(w, h * 0.2f), alpha = f)
        for (k in 0 until 4) crack153(Offset(w * (0.15f + 0.23f * k), h * 0.88f), w * 0.14f, 1f, f)
    }
    film98(a, "fsistisqa", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { day162() },
        { p, f ->
            sun12(Offset(w * 0.8f, h * 0.2f), w * 0.05f, f)
            dry(f)
            qIcon("tree", Offset(w * 0.75f, h * 0.68f), w * 0.14f, Color(0xFF8A7058), f, a.t)
            dua153(Offset(w * 0.35f, h * 0.6f), w * 0.12f, DayInk, f * seg(p, 0.3f, 0.45f), a.t)
            tagAt(a.tag("fsistisqa0", 0, 0), Offset(w * 0.45f, h * 0.18f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            tagAt(a.tag("fsistisqa0", 0, 1), Offset(w * 0.6f, h * 0.94f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
        },
        { p, f ->
            val wet = seg(p, 0.4f, 0.8f)
            dry(f * (1f - wet))
            drawRect(Qn.Leaf, Offset(0f, h * 0.8f), Size(w, h * 0.2f), alpha = f * wet * 0.7f)
            sirajMunir(Offset(w * 0.5f, h * 0.66f), w * 0.012f, f, a.t, nameAt = Offset(w * 0.5f, h * 0.76f))
            speech153(Offset(w * 0.5f, h * 0.56f), w * 0.06f, V153.Wave, f * seg(p, 0.05f, 0.2f), a.t)
            for (k in 0 until 3) cloud38(Offset(w * (0.25f + 0.25f * k), mix(h * 0.05f, h * 0.22f, seg(p, 0.2f, 0.45f))), w * 0.08f, Color(0xFF8C97A8), f * seg(p, 0.2f, 0.4f))
            rain12(w * 0.1f, w * 0.9f, h * 0.28f, h * 0.8f, a.t, Color(0xFFBFE6FF), f * seg(p, 0.4f, 0.55f))
            tagAt(a.tag("fsistisqa1", 0, 0), Offset(w * 0.5f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("fsistisqa1", 0, 1), Offset(w * 0.5f, h * 0.92f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Jade)
        },
        { p, f ->
            drawRect(Qn.Leaf, Offset(0f, h * 0.8f), Size(w, h * 0.2f), alpha = f * 0.7f)
            for (k in 0 until 4) qIcon("house", Offset(w * (0.36f + 0.09f * k), h * 0.74f), w * 0.08f, Qn.Parch, f, a.t)
            val split = seg(p, 0.4f, 0.8f)
            cloud38(Offset(w * 0.5f - w * 0.32f * split, h * 0.26f), w * 0.1f, Color(0xFF6C7788), f)
            cloud38(Offset(w * 0.5f + w * 0.32f * split, h * 0.26f), w * 0.1f, Color(0xFF6C7788), f)
            rain12(w * 0.32f - w * 0.25f * split, w * 0.68f - w * 0.25f * split * 0f, h * 0.32f, h * 0.8f, a.t, Color(0xFFBFE6FF), f * (1f - split))
            rain12(w * 0.02f, w * 0.26f, h * 0.32f, h * 0.8f, a.t, Color(0xFFBFE6FF), f * split)
            rain12(w * 0.74f, w * 0.98f, h * 0.32f, h * 0.8f, a.t + 0.5f, Color(0xFFBFE6FF), f * split)
            tagAt(a.tag("fsistisqa2", 0, 0), Offset(w * 0.5f, h * 0.12f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Gold)
            tagAt(a.tag("fsistisqa2", 0, 1), Offset(w * 0.5f, h * 0.46f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            dry(f * (1f - seg(p, 0.6f, 0.9f)))
            close97(Offset(w * 0.7f, h * 0.5f), w * 0.08f, a, "fsistisqa3", 0, 1, f * seg(p, 0.02f, 0.15f))
            speech153(Offset(w * 0.7f, h * 0.36f), w * 0.06f, V153.Wave, f * seg(p, 0.2f, 0.3f), a.t)
            tagAt(a.tag("fsistisqa3", 0, 1), Offset(w * 0.32f, h * 0.5f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Jade)
            for (k in 0 until 3) cloud38(Offset(w * (0.25f + 0.25f * k), h * 0.16f), w * 0.07f, Color(0xFF8C97A8), f * seg(p, 0.5f, 0.65f))
            rain12(w * 0.1f, w * 0.9f, h * 0.22f, h * 0.8f, a.t, Color(0xFFBFE6FF), f * seg(p, 0.6f, 0.75f))
            tagAt(a.tag("fsistisqa3", 0, 2), Offset(w * 0.5f, h * 0.9f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ fs-taun ═════════════
internal fun DrawScope.fstaunScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun town(c: Offset, r: Float, sick: Float, alpha: Float) {
        drawCircle(Qn.Parch, r, c, alpha = alpha * 0.15f)
        drawCircle(Qn.Parch, r, c, alpha = alpha * 0.6f, style = androidx.compose.ui.graphics.drawscope.Stroke(r * 0.04f))
        for (k in 0 until 3) qIcon("house", c + Offset((k - 1) * r * 0.5f, r * 0.1f), r * 0.4f, Qn.Parch, alpha)
        for (k in 0 until 7) drawCircle(V153.Enemy, r * 0.06f, c + Offset(r * (((k * 0.37f) % 1f) - 0.5f) * 1.4f, r * (((k * 0.61f) % 1f) - 0.5f) * 1.2f), alpha = alpha * sick)
    }
    film98(a, "fstaun", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            town(Offset(w * 0.5f, h * 0.52f), w * 0.2f, seg(p, 0.05f, 0.2f), f)
            tagAt(a.tag("fstaun0", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            arrow153(Offset(w * 0.42f, h * 0.6f), Offset(w * 0.12f, h * 0.6f), true, seg(p, 0.25f, 0.4f), f)
            qIcon("cross", Offset(w * 0.2f, h * 0.6f), w * 0.07f, Qn.Rose, f * seg(p, 0.4f, 0.5f), a.t)
            tagAt(a.tag("fstaun0", 0, 1), Offset(w * 0.2f, h * 0.8f), f * seg(p, 0.35f, 0.5f))
            arrow153(Offset(w * 0.95f, h * 0.44f), Offset(w * 0.72f, h * 0.44f), true, seg(p, 0.6f, 0.75f), f)
            qIcon("cross", Offset(w * 0.84f, h * 0.44f), w * 0.07f, Qn.Rose, f * seg(p, 0.75f, 0.85f), a.t)
            tagAt(a.tag("fstaun0", 0, 2), Offset(w * 0.8f, h * 0.8f), f * seg(p, 0.7f, 0.85f))
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("fstaun1", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
            close97(Offset(w * 0.68f, h * 0.4f), w * 0.08f, a, "fstaun1", 1, 1, f * seg(p, 0.02f, 0.15f))
            plain97(Offset(w * 0.32f, h * 0.4f), w * 0.07f, a, "fstaun1", 2, f * seg(p, 0.3f, 0.45f))
            speech153(Offset(w * 0.4f, h * 0.4f), w * 0.04f, V153.Wave, f * seg(p, 0.45f, 0.6f), a.t, 1f)
            val turn = seg(p, 0.15f, 0.35f)
            for (k in 0 until 3) camelFar153(Offset(w * (0.62f + 0.12f * k), h * 0.78f), w * 0.08f, if (turn > 0.5f) 1f else -1f, f, a.t)
        },
        { p, f ->
            veil131(f)
            drawCircle(V153.Enemy, w * 0.14f, Offset(w * 0.25f, h * 0.55f), alpha = f * 0.25f)
            drawCircle(V153.Muslim, w * 0.14f, Offset(w * 0.75f, h * 0.55f), alpha = f * 0.25f)
            val q = seg(p, 0.3f, 0.75f)
            figure(Offset(mix(w * 0.25f, w * 0.75f, q), h * 0.66f), h * 0.18f, Qn.Person, f, walk = a.t * 0.7f, face = 1f)
            tagAt(a.tag("fstaun2", 0, 0), Offset(w * 0.25f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("fstaun2", 0, 1), Offset(w * 0.75f, h * 0.24f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawRect(Qn.Leaf, Offset(w * 0.5f, h * 0.7f), Size(w * 0.5f, h * 0.3f), alpha = f * 0.7f)
            drawRect(Color(0xFF9A7A50), Offset(0f, h * 0.7f), Size(w * 0.5f, h * 0.3f), alpha = f * 0.8f)
            crack153(Offset(w * 0.25f, h * 0.85f), w * 0.2f, 1f, f)
            for (k in 0 until 3) qIcon("sprout", Offset(w * (0.6f + 0.12f * k), h * 0.8f), w * 0.06f, Qn.Leaf, f, a.t)
            camelFar153(Offset(w * 0.75f, h * 0.76f), w * 0.09f, -1f, f * seg(p, 0.35f, 0.5f), a.t)
            camelFar153(Offset(w * 0.25f, h * 0.76f), w * 0.09f, -1f, f * seg(p, 0.35f, 0.5f) * 0.6f, a.t)
            tagAt(a.tag("fstaun3", 0, 0), Offset(w * 0.75f, h * 0.5f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("fstaun3", 0, 1), Offset(w * 0.25f, h * 0.5f), f * seg(p, 0.2f, 0.35f))
            tagAt(a.tag("fstaun3", 0, 2), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
    )
}
