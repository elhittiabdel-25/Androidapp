package app.usulcards.ui

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/*
 * Wave 210 (2026-12-23): the four scenes the November review asked to redraw (bs-hawa, khawf-raja, bs-dakhama,
 * dhabh-nadhr). Same beats and tags; each beat now fills the frame, stays inside it, and shows one thing.
 */

private const val HALF = 1.5707964f
private val Back210 = Color(0xE6121A24)
private val Warn210 = Color(0xFFFFB0A0)

/** How much beat [k] is on screen: in over its start, out as the next one begins. */
private fun on210(a: ArtCtx, k: String, next: String?): Float =
    easeOut(seg(a.b(k), 0f, BEAT_IN)) * (if (next == null) 1f else 1f - seg(a.b(next), 0f, BEAT_OUT))

// ═════════════ 1. desire, the postman of doubt (bs-hawa) ═════════════

/** A sealed letter: a dark envelope, its flap, a red seal. [torn] 0..1 parts it in two. */
private fun DrawScope.letter210(c: Offset, s: Float, rot: Float, torn: Float, alpha: Float) {
    if (alpha <= 0.01f) return
    for (k in listOf(-1f, 1f)) {
        val o = c + Offset(k * s * 0.5f * torn, 0f)
        withTransform({ rotate(rot + k * 28f * torn, o) }) {
            val x0 = if (k < 0f) o.x - s * 0.5f else o.x
            drawRect(Color(0xFF4A4458), Offset(x0, o.y - s * 0.32f), Size(s * 0.5f, s * 0.64f), alpha = alpha)
            drawLine(Color(0xFFA8A0BC), Offset(o.x + k * s * 0.5f, o.y - s * 0.32f), Offset(o.x, o.y + s * 0.06f), s * 0.035f, StrokeCap.Round, alpha = alpha)
            drawLine(Color(0xFFA8A0BC), Offset(x0, o.y - s * 0.32f), Offset(x0 + s * 0.5f, o.y - s * 0.32f), s * 0.03f, alpha = alpha)
            drawLine(Color(0xFFA8A0BC), Offset(x0, o.y + s * 0.32f), Offset(x0 + s * 0.5f, o.y + s * 0.32f), s * 0.03f, alpha = alpha)
        }
    }
    drawCircle(Color(0xFFC8404E), s * 0.12f, c + Offset(0f, s * 0.06f), alpha = alpha * (1f - torn))
}

/**
 * Beats: pillarhawa (a house stands on one crooked pillar, «الْهَوَى»; where its other pillars should be, only outlines),
 * dimheart (sealed letters fly to a heart and it dims), doubtsfall (he seeks forgiveness: the letters tear and drop,
 * and the heart shines), twodoors (two doors: the first is locked, and with it the second).
 */
internal fun DrawScope.postmanScene(a: ArtCtx) {
    val c = Offset(size.width * 0.5f, size.height * 0.5f)
    val s = Shot(c, 1f)
    followBeats(a, shotsFor(a, mapOf("pillarhawa" to Shot(c, 1.06f), "dimheart" to s, "doubtsfall" to Shot(c, 1.05f), "twodoors" to s)), s, dim = 0.08f) { hawa210(a) }
}

private fun DrawScope.hawa210(a: ArtCtx) {
    val w = size.width
    val h = size.height
    val dp = density
    val t = a.t
    val g = h * 0.86f
    worldNo(1, t, g)
    val ph = a.b("pillarhawa")
    val dh = a.b("dimheart")
    val df = a.b("doubtsfall")
    val td = a.b("twodoors")

    // the house is there from the start: the scene never opens empty
    val house = 1f - seg(dh, 0f, BEAT_OUT)
    if (house > 0f) {
        val top = h * 0.46f
        val lean = 2.2f * sin(t * 1.1f) * seg(ph, 0.2f, 0.6f)
        withTransform({ rotate(lean, Offset(w * 0.5f, g)) }) {
            for (x in listOf(0.27f, 0.73f)) drawRoundRect(ArtInk.Ivory, Offset(w * x - w * 0.028f, top), Size(w * 0.056f, g - top), CornerRadius(3f * dp), alpha = 0.55f * house * seg(ph, 0.05f, 0.3f), style = Stroke(1.6f * dp, pathEffect = PathEffect.dashPathEffect(floatArrayOf(5f * dp, 5f * dp))))
            // the one pillar, cracked
            drawPath(Path().apply { moveTo(w * 0.455f, g); lineTo(w * 0.47f, top); lineTo(w * 0.545f, top); lineTo(w * 0.55f, g); close() }, Brush.horizontalGradient(listOf(Color(0xFFD0605A), Color(0xFF8A3040)), w * 0.45f, w * 0.55f), alpha = house)
            drawPath(Path().apply { moveTo(w * 0.50f, top + h * 0.02f); lineTo(w * 0.485f, h * 0.55f); lineTo(w * 0.515f, h * 0.60f); lineTo(w * 0.495f, h * 0.70f); lineTo(w * 0.52f, h * 0.80f) }, Color(0xFF3A1420), alpha = house * seg(ph, 0.35f, 0.75f), style = Stroke(2.2f * dp, cap = StrokeCap.Round))
            // what it carries
            drawRect(Color(0xFF3E3348), Offset(w * 0.2f, h * 0.27f), Size(w * 0.6f, h * 0.19f), alpha = house)
            drawRect(Color(0xFF2C2436), Offset(w * 0.17f, h * 0.445f), Size(w * 0.66f, h * 0.03f), alpha = house)
            drawPath(Path().apply { moveTo(w * 0.15f, h * 0.27f); lineTo(w * 0.5f, h * 0.10f); lineTo(w * 0.85f, h * 0.27f); close() }, Color(0xFF57425F), alpha = house)
            for (x in listOf(0.29f, 0.45f, 0.61f)) drawRect(Color(0xFF191322), Offset(w * x, h * 0.32f), Size(w * 0.09f, h * 0.09f), alpha = house)
        }
        tagAt(a.tag("pillarhawa"), Offset(w * 0.5f, h * 0.665f), house * seg(ph, 0.25f, 0.45f), back = Back210, ink = Warn210)
    }

    // the heart, dimmed by the letters, bright again after seeking forgiveness
    val heart = easeOut(seg(dh, 0f, BEAT_IN)) * (1f - seg(td, 0f, BEAT_OUT))
    if (heart > 0f) {
        val c = Offset(w * 0.5f, h * 0.46f)
        val clean = easeInOut(seg(df, 0.35f, 0.8f))
        val dim = seg(dh, 0.35f, 0.9f) * (1f - clean)
        val beat = 1f + 0.03f * sin(t * 4f)
        lightShafts(c, 0f, 4f * HALF, w * 0.42f, Color(0xFFFFDC90), clean * heart, t, 14)
        softGlow(c, w * 0.30f, ArtInk.Gold, (0.75f - 0.65f * dim) * heart)
        drawPath(w8Heart(c, w * 0.115f * beat), lerpColor(Color(0xFFF6C75E), Color(0xFF6E5A60), dim), alpha = heart)
        drawPath(w8Heart(c, w * 0.115f * beat), lerpColor(Color(0xFFFFEBB0), Color(0xFF9A8A92), dim), alpha = heart * 0.9f, style = Stroke(1.8f * dp))
        for (k in 0 until 6) {
            val u = easeInOut(seg(dh, 0.08f + 0.07f * k, 0.5f + 0.07f * k))
            val side = if (k % 2 == 0) -1f else 1f
            val from = Offset(w * (0.5f + side * 0.62f), h * (0.14f + 0.12f * k))
            val to = c + Offset(side * w * (0.13f + 0.05f * (k / 2)), h * (-0.17f + 0.11f * (k / 2)))
            val fall = seg(df, 0.15f + 0.05f * k, 0.6f + 0.05f * k)
            val at = from + (to - from) * u + Offset(side * w * 0.05f * fall, -h * 0.07f * sin(PI.toFloat() * u) + (g + h * 0.03f - to.y) * fall * fall)
            letter210(at, w * 0.12f, side * (10f + 5f * k) + 50f * side * fall, easeOut(seg(fall, 0.05f, 0.4f)), heart * seg(dh, 0.05f + 0.07f * k, 0.15f + 0.07f * k) * (1f - 0.55f * seg(fall, 0.7f, 1f)))
        }
    }

    // two doors: lock the first and the second is locked with it
    val doors = easeOut(seg(td, 0f, BEAT_IN))
    if (doors > 0f) {
        for (k in 0 until 2) {
            val x = w * (0.73f - 0.46f * k)          // read right to left
            val shut = easeInOut(seg(td, 0.2f + 0.35f * k, 0.4f + 0.35f * k))
            val top = h * 0.27f
            val arch = archPath26(x, top, g, w * 0.135f)
            drawPath(arch, Color(0xFF160F1C), alpha = doors)
            softGlow(Offset(x, h * 0.6f), w * 0.12f, Color(0xFFE0584A), 0.5f * doors * (1f - shut))
            // the leaf swings to
            val lw = w * 0.25f * mix(0.22f, 1f, shut)
            drawPath(archPath26(x + w * 0.125f - lw / 2f, top + h * 0.012f, g, lw / 2f), Brush.horizontalGradient(listOf(Color(0xFF6E4A30), Color(0xFF9A6C44)), x - w * 0.12f, x + w * 0.12f), alpha = doors)
            drawPath(arch, ArtInk.Brass, alpha = doors, style = Stroke(2.4f * dp))
            val lock = seg(td, 0.36f + 0.35f * k, 0.5f + 0.35f * k)
            padlock21(Offset(x, h * 0.62f), w * 0.075f, ArtInk.BrassLight, 1f - lock, doors * seg(td, 0.3f + 0.35f * k, 0.4f + 0.35f * k))
            tagAt(a.tag("twodoors", 0, k), Offset(x, h * 0.17f), doors * seg(td, 0.08f + 0.35f * k, 0.2f + 0.35f * k), back = Back210, ink = ArtInk.Gold)
        }
        val go = seg(td, 0.45f, 0.6f)
        drawLine(ArtInk.BrassLight, Offset(w * 0.56f, h * 0.6f), Offset(w * (0.56f - 0.12f * go), h * 0.6f), 3f * dp, StrokeCap.Round, alpha = doors * go)
        if (go > 0.8f) arrowHead(Offset(w * 0.435f, h * 0.6f), Offset(-1f, 0f), w * 0.03f, ArtInk.BrassLight, 3f * dp, doors)
    }
}

// ═════════════ 2. fear, hope and love: a bird (khawf-raja) ═════════════

private val Fear210 = Color(0xFF3558A8)
private val Hope210 = Color(0xFF2F9A66)
private val Love210 = Color(0xFFD8533F)

/** One wing of three rows of feathers, out to [side]; an outline of dashes when it is missing. */
private fun DrawScope.wing210(root: Offset, s: Float, side: Float, flap: Float, color: Color, grow: Float, alpha: Float) {
    fun line(k: Float) = Path().apply {
        val lift = -s * (0.34f + 0.26f * flap)
        val tip = root + Offset(side * s * 1.02f * k, lift * k)
        moveTo(root.x, root.y - s * 0.10f)
        quadraticTo(root.x + side * s * 0.45f * k, root.y + lift * 1.35f * k, tip.x, tip.y)
        for (j in 1..5) {
            val f = 1f - j / 5.6f
            val e = root + Offset(side * s * f * k, (lift * f * 0.75f + s * (0.17f + 0.10f * (1f - f))) * k)
            quadraticTo(e.x + side * s * 0.13f * k, e.y - s * 0.03f, e.x, e.y)
        }
        lineTo(root.x, root.y + s * 0.20f); close()
    }
    if (grow <= 0.02f) {
        drawPath(line(1f), Color.White, alpha = alpha * 0.8f, style = Stroke(1.8f * density, pathEffect = PathEffect.dashPathEffect(floatArrayOf(5f * density, 5f * density))))
        return
    }
    drawPath(line(grow), color, alpha = alpha)
    drawPath(line(grow * 0.68f), lerpColor(color, Color.White, 0.22f), alpha = alpha)
    drawPath(line(grow * 0.38f), lerpColor(color, Color.White, 0.42f), alpha = alpha)
}

private fun DrawScope.bird210(c: Offset, s: Float, tilt: Float, flap: Float, fear: Float, hope: Float, love: Float, alpha: Float) {
    if (alpha <= 0.01f) return
    withTransform({ rotate(tilt, c) }) {
        val tail = Path().apply {
            moveTo(c.x - s * 0.07f, c.y + s * 0.30f); lineTo(c.x - s * 0.17f, c.y + s * 0.66f); lineTo(c.x, c.y + s * 0.58f); lineTo(c.x + s * 0.17f, c.y + s * 0.66f); lineTo(c.x + s * 0.07f, c.y + s * 0.30f); close()
        }
        drawPath(tail, Color(0xFFE2D6BC), alpha = alpha)
        wing210(c + Offset(s * 0.10f, 0f), s, 1f, flap, Fear210, fear, alpha)
        wing210(c + Offset(-s * 0.10f, 0f), s, -1f, flap, Hope210, hope, alpha)
        drawOval(Color(0xFFF8F1E0), c - Offset(s * 0.17f, s * 0.22f), Size(s * 0.34f, s * 0.62f), alpha = alpha)
        val head = c - Offset(0f, s * 0.33f)
        if (love > 0.02f) {
            softGlow(head, s * 0.42f, Color(0xFFFF9A78), 0.5f * love * alpha)
            drawPath(Path().apply { moveTo(head.x - s * 0.055f, head.y - s * 0.10f); lineTo(head.x, head.y - s * 0.27f); lineTo(head.x + s * 0.055f, head.y - s * 0.10f); close() }, Color(0xFFEDB04A), alpha = alpha * love)
            drawCircle(Love210, s * 0.15f * mix(0.6f, 1f, love), head, alpha = alpha * love)
        } else drawCircle(Color.White, s * 0.15f, head, alpha = alpha * 0.8f, style = Stroke(1.8f * density, pathEffect = PathEffect.dashPathEffect(floatArrayOf(5f * density, 5f * density))))
    }
}

/**
 * A wide sky by day. Beats: wingfear, winghope, headlove (a bird is made: its right wing fear, its left hope, its head
 * love), loveonly, fearonly, hopeonly (made of one alone, it flutters down and ends on the ground, the missing parts
 * dashed), soar (all three: it climbs into the light).
 */
internal fun DrawScope.birdScene(a: ArtCtx) {
    val c = Offset(size.width * 0.5f, size.height * 0.5f)
    val s = Shot(c, 1f)
    followBeats(a, shotsFor(a, mapOf("headlove" to Shot(c, 1.06f), "loveonly" to s, "soar" to s)), s, dim = 0.05f) { bird210(a) }
}

private fun DrawScope.bird210(a: ArtCtx) {
    val w = size.width
    val h = size.height
    val t = a.t
    val g = h * 0.86f
    drawRect(Brush.verticalGradient(listOf(Color(0xFF3F86C6), Color(0xFF9CCBE8), Color(0xFFF3E6C6)), endY = g), size = Size(w, g))
    for (k in 0 until 4) {
        val o = Offset(w * (fract(0.12f + 0.27f * k + t * 0.004f) * 1.2f - 0.1f), h * (0.12f + 0.16f * ((k * 2) % 3)))
        for ((dx, r) in listOf(-0.055f to 0.030f, 0f to 0.045f, 0.055f to 0.032f, 0.1f to 0.022f)) drawCircle(Color.White, w * r, o + Offset(w * dx, -w * r * 0.5f), alpha = 0.55f)
        drawRoundRect(Color.White, o + Offset(-w * 0.085f, -w * 0.012f), Size(w * 0.21f, w * 0.026f), CornerRadius(w * 0.013f), alpha = 0.55f)
    }
    drawPath(Path().apply { moveTo(0f, g - h * 0.05f); cubicTo(w * 0.3f, g - h * 0.14f, w * 0.6f, g - h * 0.01f, w, g - h * 0.09f); lineTo(w, h); lineTo(0f, h); close() }, Color(0xFF8DB48A))
    drawPath(Path().apply { moveTo(0f, g); cubicTo(w * 0.35f, g - h * 0.05f, w * 0.65f, g + h * 0.03f, w, g - h * 0.02f); lineTo(w, h); lineTo(0f, h); close() }, Color(0xFF5F9468))

    val s = h * 0.40f
    val home = Offset(w * 0.5f, h * 0.46f)
    val whole = 1f - seg(a.b("loveonly"), 0f, BEAT_OUT)
    if (whole > 0f) {
        val hl = a.b("headlove")
        val fly = seg(hl, 0.35f, 0.7f)
        val pos = home + Offset(0f, h * 0.012f * sin(t * 5f) * fly)
        bird210(pos, s, 0f, 0.5f * sin(t * 5f) * fly, easeOut(seg(a.b("wingfear"), 0f, 0.5f)), easeOut(seg(a.b("winghope"), 0f, 0.5f)), easeOut(seg(hl, 0f, 0.35f)), whole)
        tagAt(a.tag("wingfear"), home + Offset(s * 0.86f, s * 0.34f), whole * seg(a.b("wingfear"), 0.2f, 0.5f), back = Back210, ink = Color(0xFFBCD0FF))
        tagAt(a.tag("winghope"), home + Offset(-s * 0.86f, s * 0.34f), whole * seg(a.b("winghope"), 0.2f, 0.5f), back = Back210, ink = Color(0xFFA8F0C8))
        tagAt(a.tag("headlove"), home + Offset(0f, -s * 0.80f), whole * seg(hl, 0.15f, 0.4f), back = Back210, ink = Color(0xFFFFC4B4))
    }
    // made of one part alone, it cannot stay up
    for ((i, k) in listOf("loveonly", "fearonly", "hopeonly").withIndex()) {
        val p = a.b(k)
        val f = on210(a, k, listOf("fearonly", "hopeonly", "soar")[i])
        if (f <= 0f) continue
        val drop = seg(p, 0.22f, 0.75f).let { it * it }
        val side = listOf(0f, -1f, 1f)[i]
        val struggle = (1f - drop) * seg(p, 0.05f, 0.2f)
        val pos = Offset(w * (0.5f + side * 0.10f * drop), mix(h * 0.36f, g - s * 0.20f, drop) + h * 0.02f * sin(t * 9f) * struggle)
        drawOval(Color(0xFF24402C), Offset(pos.x - s * 0.7f, g + h * 0.015f), Size(s * 1.4f, h * 0.045f), alpha = 0.35f * f * drop)
        bird210(pos, s * 0.92f, mix(8f * sin(t * 7f) * struggle, if (i == 0) 76f else side * 112f, drop), 0.8f * sin(t * 11f) * struggle, if (i == 1) 1f else 0f, if (i == 2) 1f else 0f, if (i == 0) 1f else 0f, f)
        val name = listOf("headlove", "wingfear", "winghope")[i]
        tagAt(a.tag(name), Offset(w * 0.5f, h * 0.12f), f * seg(p, 0.05f, 0.2f), back = Back210, ink = listOf(Color(0xFFFFC4B4), Color(0xFFBCD0FF), Color(0xFFA8F0C8))[i])
        cross14(Offset(w * 0.5f, h * 0.24f), w * 0.028f, f * seg(p, 0.7f, 0.85f))
    }
    // the three together: up, into the light
    val so = a.b("soar")
    if (so > 0f) {
        val f = easeOut(seg(so, 0f, BEAT_IN))
        val up = easeInOut(seg(so, 0.05f, 0.7f))
        val light = Offset(w * 0.5f, -h * 0.04f)
        softGlow(light, w * 0.55f, Color(0xFFFFF0C0), f * up)
        lightShafts(light, HALF, 2.2f, h * 1.1f, Color(0xFFFFF4D0), 1.3f * f * up, t, 11)
        val pos = Offset(w * 0.5f, mix(h * 0.66f, h * 0.47f, up))
        bird210(pos, s * mix(0.85f, 1.05f, up), 3f * sin(t * 1.3f), 0.7f * sin(t * 4.5f), 1f, 1f, 1f, f)
        for (k in 0 until 6) {
            val q = fract(t * 0.6f + k / 6f)
            drawLine(Color.White, Offset(w * (0.38f + 0.048f * k), pos.y + s * (0.75f + 0.5f * q)), Offset(w * (0.38f + 0.048f * k), pos.y + s * (0.90f + 0.5f * q)), 2f * density, StrokeCap.Round, alpha = 0.7f * f * (1f - q) * (1f - seg(so, 0.8f, 1f)))
        }
    }
}

// ═════════════ 3. why the universe is so vast (bs-dakhama) ═════════════

/**
 * Beats: thrift (a man weighs out his few coins for one small house: so a needy maker spends), vast (galaxy after galaxy
 * appears, near and far, and there is no end to them), forgeiron (iron forged in a star travels down to a man: it runs in
 * his blood, «الْحَدِيدِ» — a use he had not known).
 */
internal fun DrawScope.forgeScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    val c = Offset(w * 0.5f, h * 0.5f)
    val va = a.b("vast")
    followBeats(a, shotsFor(a, mapOf("thrift" to Shot(c, 1.04f), "vast" to Shot(c, mix(1.35f, 1f, easeInOut(va))), "forgeiron" to Shot(c, 1f))), Shot(c, 1f), dim = 0.08f) { dakhama210(a) }
}

private fun DrawScope.dakhama210(a: ArtCtx) {
    val w = size.width
    val h = size.height
    val dp = density
    val t = a.t
    val th = a.b("thrift")
    val va = a.b("vast")
    val fi = a.b("forgeiron")
    val room = 1f - seg(va, 0f, BEAT_OUT)
    if (room < 1f || fi > 0f) {
        drawRect(Brush.verticalGradient(listOf(Color(0xFF060A1E), Color(0xFF16204A), Color(0xFF38285E))))
        val back = 1f - 0.65f * seg(fi, 0f, 0.15f)
        for (s in DEEP_STARS) drawCircle(Color.White, s.r * dp * 1.2f, Offset(s.x * w, s.y * h), alpha = back * (0.35f + 0.3f * sin(t + s.p)))
        for (k in 0 until 30) {
            val f = easeOut(seg(va, 0.04f + 0.026f * k, 0.18f + 0.026f * k))
            if (f <= 0f) continue
            // spread over the sky without lining up (a low-discrepancy pair)
            val x = fract(0.5f + 0.7548777f * k)
            val y = fract(0.42f + 0.5698403f * k)
            val r = w * (if (k % 7 == 0) 0.105f else 0.030f + 0.012f * (k % 4))
            val tint = listOf(Color(0xFFCFD8FF), Color(0xFFFFDDB0), Color(0xFFE6C4FF), Color(0xFFB8E8F4))[k % 4]
            softGlow(Offset(w * x, h * y), r * 1.2f, tint, 0.35f * f * back)
            galaxy22(Offset(w * x, h * y), r, t * 0.15f + k * 1.3f, f * back, tint)
        }
    }
    if (room > 0f) {
        val g = h * 0.86f
        worldNo(3, t, g)
        val top = h * 0.60f
        // the table, and the house he can afford, drawn on his sheet first
        drawRect(Color(0xFF3A2618), Offset(w * 0.20f, top), Size(w * 0.60f, h * 0.035f), alpha = room)
        for (x in listOf(0.24f, 0.74f)) drawRect(Color(0xFF3A2618), Offset(w * x, top), Size(w * 0.022f, g - top), alpha = room)
        figure(Offset(w * 0.88f, g + h * 0.04f), h * 0.60f, Color(0xFFE9DFC8), room, arms = 0.55f)
        val n = 6
        for (k in 0 until n) {
            val f = easeOut(seg(th, 0.10f + 0.07f * k, 0.18f + 0.07f * k))
            val slot = Offset(w * (0.66f - 0.035f * (k % 3)), top - h * 0.018f - h * 0.026f * (k / 3))
            drawOval(Color(0xFF9A7020), slot - Offset(w * 0.021f, h * 0.008f - h * 0.08f * (f - 1f)), Size(w * 0.042f, h * 0.026f), alpha = f * room)
            drawOval(ArtInk.Gold, slot - Offset(w * 0.021f, h * 0.014f - h * 0.08f * (f - 1f)), Size(w * 0.042f, h * 0.024f), alpha = f * room)
        }
        // a small house, brick by brick, and he stops at just enough
        for (r in 0 until 3) for (c in 0 until 4) {
            val f = easeOut(seg(th, 0.35f + 0.035f * (r * 4 + c), 0.42f + 0.035f * (r * 4 + c)))
            drawRect(Color(0xFFD08A5C), Offset(w * (0.28f + 0.042f * c), top - h * 0.045f * (r + 1)), Size(w * 0.039f, h * 0.040f), alpha = f * room)
        }
        val roof = easeOut(seg(th, 0.8f, 0.92f))
        drawPath(Path().apply { moveTo(w * 0.265f, top - h * 0.137f); lineTo(w * 0.363f, top - h * 0.215f); lineTo(w * 0.462f, top - h * 0.137f); close() }, Color(0xFF9A4A3A), alpha = roof * room)
        // the empty purse
        drawOval(Color(0xFF6E4A2E), Offset(w * 0.515f, top - h * 0.062f), Size(w * 0.07f, h * 0.064f), alpha = room)
        drawLine(Color(0xFFE0C080), Offset(w * 0.528f, top - h * 0.058f), Offset(w * 0.572f, top - h * 0.058f), 2f * dp, StrokeCap.Round, alpha = room)
    }
    if (fi > 0f) {
        val f = easeOut(seg(fi, 0f, BEAT_IN))
        val star = Offset(w * 0.20f, h * 0.27f)
        for (k in 0 until 14) {
            val an = k * 0.4488f + t * 0.12f
            val r = w * (0.125f + 0.022f * sin(t * 2.4f + k * 1.9f))
            drawLine(Color(0xFFFFB050), star + Offset(cos(an), sin(an)) * (w * 0.09f), star + Offset(cos(an), sin(an)) * r, 4f * dp, StrokeCap.Round, alpha = 0.6f * f)
        }
        softGlow(star, w * 0.24f, Color(0xFFFF9A3A), 0.9f * f)
        drawCircle(Brush.radialGradient(listOf(Color(0xFFFFF6D8), Color(0xFFFFC04A), Color(0xFFE8702A)), star, w * 0.09f), w * 0.09f, star, alpha = f)
        val foot = Offset(w * 0.76f, h * 0.97f)
        figure(foot, h * 0.66f, Color(0xFFE6DDF0), f, arms = 0.2f)
        val chest = foot - Offset(0f, h * 0.44f)
        val go = seg(fi, 0.15f, 0.75f)
        fun way(q: Float) = cubic(star, Offset(w * 0.42f, h * 0.02f), Offset(w * 0.66f, h * 0.14f), chest, q)
        for (k in 0 until 26) {
            val q = k / 26f
            if (q < go) drawCircle(Color(0xFFE8E2EC), w * (0.0045f + 0.003f * (k % 3)), way(fract(q + t * 0.03f)) + Offset(0f, w * 0.008f * sin(k * 2.1f)), alpha = 0.8f * f)
        }
        tagAt(a.tag("forgeiron"), Offset(w * 0.47f, h * 0.36f), f * seg(fi, 0.3f, 0.45f), back = Back210, ink = ArtInk.BrassLight)
        // a drop of his blood, with the iron in it
        val dr = easeOut(seg(fi, 0.7f, 0.9f)) * f
        val d = Offset(w * 0.40f, h * 0.70f)
        drawLine(Color(0xFFE88A8A), chest, d + Offset(w * 0.08f, -h * 0.03f), 1.6f * dp, StrokeCap.Round, alpha = 0.6f * dr)
        fqDrop(d, w * 0.105f, Color(0xFFC03040), dr)
        for (k in 0 until 5) drawCircle(Color(0xFFF0EAF4), w * 0.010f, d + Offset(w * 0.036f * cos(k * 1.257f + t * 0.4f), h * 0.02f + w * 0.036f * sin(k * 1.257f + t * 0.4f)), alpha = dr)
    }
}

// ═════════════ 4. slaughter and vows are for Allah alone (dhabh-nadhr) ═════════════

/** A slip of paper with ruled lines; [torn] 0..1 parts it. */
private fun DrawScope.slip210(c: Offset, s: Float, torn: Float, fall: Float, alpha: Float) {
    for (k in listOf(-1f, 1f)) {
        val o = c + Offset(k * s * (0.22f * torn + 0.25f * fall), s * 1.1f * fall * fall)
        withTransform({ rotate(k * (18f * torn + 50f * fall), o) }) {
            val x0 = if (k < 0f) o.x - s * 0.5f else o.x
            drawRect(Color(0xFFFBF3DC), Offset(x0, o.y - s * 0.62f), Size(s * 0.5f, s * 1.24f), alpha = alpha)
            for (j in 0 until 5) drawLine(Color(0xFFA8987A), Offset(x0 + s * 0.07f, o.y - s * 0.4f + s * 0.2f * j), Offset(x0 + s * 0.43f, o.y - s * 0.4f + s * 0.2f * j), s * 0.03f, StrokeCap.Round, alpha = alpha)
        }
    }
}

/**
 * Beats: twopaths (a man with his sheep between two ways: «لِلَّهِ» and «لِغَيْرِ اللَّهِ», a tomb; the way to the tomb is
 * crossed out), cursed (the words of the hadith over the tomb, which darkens; he turns away from it), vowkeep (a vow to
 * obey: he gives bread to a poor man, a tick), vowbreak (a vow to disobey: the slip is torn, never carried out).
 */
internal fun DrawScope.offeringScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    val c = Offset(w * 0.5f, h * 0.5f)
    followBeats(a, shotsFor(a, mapOf("twopaths" to Shot(c, 1f), "cursed" to Shot(Offset(w * 0.12f, h * 0.62f), 1.22f), "vowkeep" to Shot(c, 1f), "vowbreak" to Shot(c, 1.03f))), Shot(c, 1f), dim = 0.06f) { offering210(a) }
}

private fun DrawScope.offering210(a: ArtCtx) {
    val w = size.width
    val h = size.height
    val dp = density
    val t = a.t
    val g = h * 0.70f
    val tp = a.b("twopaths")
    val cu = a.b("cursed")
    val vk = a.b("vowkeep")
    val vb = a.b("vowbreak")
    drawRect(Brush.verticalGradient(listOf(Color(0xFF7FB4D6), Color(0xFFF4E4C0)), endY = g), size = Size(w, g))
    drawPath(Path().apply { moveTo(0f, g - h * 0.08f); cubicTo(w * 0.3f, g - h * 0.17f, w * 0.65f, g - h * 0.03f, w, g - h * 0.13f); lineTo(w, g + 1f); lineTo(0f, g + 1f); close() }, Color(0xFFD2B685))
    drawRect(Brush.verticalGradient(listOf(Color(0xFFDCC08E), Color(0xFFB9966A)), startY = g, endY = h), Offset(0f, g), Size(w, h - g))

    val ways = 1f - seg(vk, 0f, BEAT_OUT)
    if (ways > 0f) {
        val dark = easeOut(seg(cu, 0.15f, 0.6f))
        val fork = Offset(w * 0.5f, h * 0.98f)
        for ((x, al) in listOf(0.84f to 1f, 0.17f to 1f - 0.6f * dark)) drawPath(Path().apply {
            moveTo(fork.x - w * 0.05f, h); quadraticTo(w * 0.5f, h * 0.84f, w * x - w * 0.025f, g + h * 0.02f); lineTo(w * x + w * 0.025f, g + h * 0.02f); quadraticTo(w * 0.5f + (x - 0.5f) * w * 0.35f, h * 0.90f, fork.x + w * 0.05f, h); close()
        }, Color(0xFFF3E2B8), alpha = ways * al)
        // to Allah: an open way, a light on it
        softGlow(Offset(w * 0.84f, g - h * 0.16f), w * 0.2f, Color(0xFFFFF0B8), 0.8f * ways)
        val arch = archPath26(w * 0.84f, g - h * 0.38f, g + h * 0.02f, w * 0.10f)
        drawPath(arch, Color(0xFF2F6E58), alpha = ways)
        drawPath(arch, Color(0xFFC79A55), alpha = ways, style = Stroke(3.2f * dp))
        // the tomb, with its dome
        val tb = lerpColor(Color(0xFF9A8E80), Color(0xFF4A4248), dark)
        drawRect(tb, Offset(w * 0.05f, g - h * 0.17f), Size(w * 0.24f, h * 0.19f), alpha = ways)
        drawArc(lerpColor(Color(0xFF74946E), Color(0xFF3E4A44), dark), 180f, 180f, true, Offset(w * 0.07f, g - h * 0.31f), Size(w * 0.20f, h * 0.28f), alpha = ways)
        drawPath(archPath26(w * 0.17f, g - h * 0.12f, g + h * 0.02f, w * 0.035f), Color(0xFF241C22), alpha = ways)
        tagAt(a.tag("twopaths", 0, 0), Offset(w * 0.84f, g - h * 0.48f), ways * seg(tp, 0.08f, 0.22f), back = Back210, ink = ArtInk.BrassLight)
        tagAt(a.tag("twopaths", 0, 1), Offset(w * 0.17f, g - h * 0.40f), ways * seg(tp, 0.25f, 0.4f), back = Back210, ink = Warn210)
        // he starts toward the tomb, and turns back
        val to = easeInOut(seg(tp, 0.35f, 0.7f))
        val back = easeInOut(seg(cu, 0.4f, 0.95f))
        val x = w * mix(mix(0.52f, 0.43f, to), 0.60f, back)
        val face = if (back > 0.02f) 1f else -1f
        val step = if (to in 0.02f..0.98f || back in 0.02f..0.98f) t * 5f else 0f
        val foot = Offset(x, h * 0.93f)
        figure(foot, h * 0.36f, Color(0xFF2E2A38), ways, walk = step, arms = 0.35f, face = face)
        withTransform({ scale(face * -1f, 1f, Offset(x, h * 0.88f)) }) { sheep26(Offset(x - w * 0.105f, h * 0.875f), w * 0.095f, Color(0xFFFBF7EC), ways) }
        drawLine(Color(0xFF8A6A4A), Offset(x + face * w * 0.035f, h * 0.775f), Offset(x + face * w * 0.075f, h * 0.855f), 1.8f * dp, alpha = ways)
        noSign11pub(Offset(w * 0.17f, g - h * 0.12f), w * 0.082f, ways * easeOut(seg(tp, 0.7f, 0.9f)))
        tagAt(a.tag("cursed"), Offset(w * 0.36f, h * 0.17f), ways * seg(cu, 0.08f, 0.25f), back = Back210, ink = Warn210)
    }

    val vow = easeOut(seg(vk, 0f, BEAT_IN))
    if (vow > 0f) {
        val foot = h * 0.95f
        val keep = 1f - seg(vb, 0f, BEAT_OUT)
        figure(Offset(w * 0.70f, foot), h * 0.56f, Color(0xFF2E2A38), vow, arms = 0.6f)
        if (keep > 0f) {
            w8Seated(Offset(w * 0.22f, foot), h * 0.46f, Color(0xFF6A5466), 1f, vow * keep)
            val give = easeInOut(seg(vk, 0.4f, 0.75f))
            val p = Offset(w * mix(0.55f, 0.35f, give), h * (mix(0.66f, 0.80f, give) - 0.06f * sin(PI.toFloat() * give)))
            val bread = seg(vk, 0.35f, 0.45f)
            slip210(Offset(w * 0.52f, h * 0.44f), w * 0.11f, 0f, 0f, vow * keep * (1f - bread))
            for (m in 0 until 3) {
                val q = p + Offset(w * 0.035f * (m - 1), if (m == 1) -h * 0.028f else 0f)
                drawOval(Color(0xFF9A6430), q - Offset(w * 0.034f, h * 0.020f), Size(w * 0.068f, h * 0.046f), alpha = vow * keep * bread)
                drawOval(Color(0xFFE6B470), q - Offset(w * 0.032f, h * 0.026f), Size(w * 0.064f, h * 0.042f), alpha = vow * keep * bread)
            }
            softGlow(p, w * 0.12f, Color(0xFFFFE8A0), 0.7f * vow * keep * seg(vk, 0.72f, 0.9f))
            tagAt(a.tag("vowkeep"), Offset(w * 0.46f, h * 0.16f), vow * keep * seg(vk, 0.08f, 0.22f), back = Back210, ink = ArtInk.BrassLight)
            check21(Offset(w * 0.46f, h * 0.33f), w * 0.045f, Color(0xFF1F8A55), keep * seg(vk, 0.75f, 0.92f), 5f * dp)
        }
        if (vb > 0f) {
            val o = easeOut(seg(vb, 0f, BEAT_IN))
            val c = Offset(w * 0.34f, h * 0.50f)
            slip210(c, w * 0.20f, easeOut(seg(vb, 0.35f, 0.55f)), seg(vb, 0.55f, 0.95f) * 0.75f, o)
            tagAt(a.tag("vowbreak"), Offset(w * 0.34f, h * 0.16f), o * seg(vb, 0.08f, 0.22f), back = Back210, ink = Warn210)
            noSign11pub(c, w * 0.10f, o * easeOut(seg(vb, 0.25f, 0.4f)) * (1f - 0.35f * seg(vb, 0.6f, 0.9f)))
        }
    }
}
