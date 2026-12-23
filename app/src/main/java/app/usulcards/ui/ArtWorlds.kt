package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/*
 * Worlds (2026-12-23): the settings behind the cards of waves 102 to 182. Until then some 580 cards stood on one navy
 * night, and card after card looked the same. Each card now gets one of nine settings, set in ArtFrames.kt
 * so that cards that follow each other differ, with the camera's frame for each beat (both written by tools/scenes/worlds.py).
 * All are low in light, so ivory figures, gold signs and tags read on any of them, and none carries a meaning of its
 * own: no lantern, mosque, garden or fire (CODEX.md).
 */

/** What dims the setting while a beat is told. */
internal const val VEIL = 0.22f

/** A card's setting and the camera's frame for each beat, from [FRAME_TABLE]. */
internal class Framing(val world: Int, val shots: List<FloatArray>)

private val FRAMES: Map<String, Framing> by lazy {
    FRAME_TABLE.trim().lines().filter { it.isNotBlank() }.associate { line ->
        val p = line.split(' ')
        p[0] to Framing(p[1].toInt(), p.drop(2).map { s -> s.split(',').map { it.toInt() / 100f }.toFloatArray() })
    }
}

/** The camera's frame for beat [i] of [layout], or null where the scene sets its own. */
internal fun DrawScope.framed(layout: String, i: Int): Shot? =
    FRAMES[layout]?.shots?.getOrNull(i)?.let { Shot(Offset(size.width * it[0], size.height * it[1]), it[2]) }

/** The setting of the card being drawn, with the ground at [ground]. */
internal fun DrawScope.world(a: ArtCtx, ground: Float = size.height * 0.8f) {
    val t = a.t
    val layout = if (a.size == 0) "" else a.kindAt(0).trimEnd { it.isDigit() }
    worldNo(FRAMES[layout]?.world ?: (layout.sumOf { it.code } % 9), t, ground)
}

/** Setting [n] itself, for scenes that choose their own. */
internal fun DrawScope.worldNo(n: Int, t: Float, ground: Float) {
    when (n) {
        0 -> starDunes(t, ground)
        1 -> duskRanges(t, ground)
        2 -> palmDawn(t, ground)
        3 -> woodStudy(ground)
        4 -> tiledHall(ground)
        5 -> moonShore(t, ground)
        6 -> oldTown(t, ground)
        7 -> redCanyon(t, ground)
        else -> plumWall(ground)
    }
    // the light the scene is told in: a soft pool behind the things shown
    val w = size.width
    val c = Offset(w * 0.5f, size.height * 0.46f)
    drawCircle(Brush.radialGradient(listOf(Color(0xFFFFE8C0).copy(alpha = 0.10f), Color.Transparent), c, w * 0.5f), w * 0.5f, c)
}

private fun DrawScope.sky(top: Color, mid: Color, low: Color, ground: Float) =
    drawRect(Brush.verticalGradient(0f to top, 0.55f to mid, 1f to low, endY = ground), size = Size(size.width, ground + 1f))

private fun DrawScope.land(near: Color, deep: Color, ground: Float) =
    drawRect(Brush.verticalGradient(listOf(near, deep), startY = ground, endY = size.height), Offset(0f, ground), Size(size.width, size.height - ground))

private fun DrawScope.stars(t: Float, down: Float, alpha: Float) {
    for ((i, s) in DEEP_STARS.withIndex()) if (i % 2 == 0) {
        drawCircle(ArtInk.Ivory, s.r * density, Offset(s.x * size.width, s.y * down), alpha = alpha * (0.16f + 0.18f * (0.5f + 0.5f * sin(t * 0.7f + s.p))))
    }
    for (s in TWINKLES) drawCircle(ArtInk.Ivory, s.r * density * 0.9f, Offset(s.x * size.width, s.y * down), alpha = alpha * (0.35f + 0.3f * sin(t * 1.4f + s.p)))
}

/** A range of peaks from edge to edge; [seed] sets its line. */
private fun DrawScope.range(base: Float, amp: Float, step: Float, seed: Float, top: Color, low: Color, sharp: Boolean = false) {
    val w = size.width
    val p = Path().apply {
        moveTo(-w * 0.05f, base)
        var x = -0.05f
        var i = 0
        while (x < 1.05f) {
            val up = 0.35f + 0.65f * sin(i * 2.4f + seed).let { it * it }
            val nx = x + step * (0.8f + 0.4f * fract(sin(i * 12.9f + seed) * 437.5f))
            val my = base - amp * up
            if (sharp) { lineTo(w * mix(x, nx, 0.45f), my); lineTo(w * mix(x, nx, 0.62f), my + amp * 0.12f); lineTo(w * nx, base - amp * 0.12f) } else quadraticTo(w * (x + nx) / 2f, my - amp * 0.4f, w * nx, base - amp * 0.1f)
            x = nx
            i++
        }
        lineTo(w * 1.1f, base + amp); lineTo(-w * 0.05f, base + amp); close()
    }
    drawPath(p, Brush.verticalGradient(listOf(top, low), startY = base - amp, endY = base + amp * 0.3f))
}

private fun DrawScope.haze(y: Float, tall: Float, color: Color, alpha: Float) =
    drawRect(Brush.verticalGradient(0f to color.copy(alpha = 0f), 0.6f to color.copy(alpha = alpha), 1f to color.copy(alpha = 0f), startY = y - tall, endY = y + tall * 0.6f), Offset(0f, y - tall), Size(size.width, tall * 1.6f))

// 0: a clear night over sand, the galaxy across it
private fun DrawScope.starDunes(t: Float, g: Float) {
    val w = size.width
    val h = size.height
    deepSky(t, g, Color(0xFF0B1636), Color(0xFF2E4478), glow = Color(0xFF8A7AC8), starAlpha = 0.9f, twinkles = false)
    haze(g, h * 0.16f, Color(0xFFD9A86A), 0.30f)
    dunes97(g, Color(0xFF6A5138), Color(0xFF54435A))
    for (k in 0 until 6) drawLine(Color(0xFF8A6C4A), Offset(w * (0.03f + 0.17f * k), g + h * (0.055f + 0.03f * (k % 3))), Offset(w * (0.12f + 0.17f * k), g + h * (0.05f + 0.03f * (k % 3))), 1.2f * density, StrokeCap.Round, alpha = 0.5f)
}

// 1: after sunset, one range of hills behind another
private fun DrawScope.duskRanges(t: Float, g: Float) {
    val h = size.height
    sky(Color(0xFF2A1E4E), Color(0xFF6B3A68), Color(0xFFCB7355), g)
    stars(t, g * 0.45f, 0.6f)
    range(g, h * 0.24f, 0.30f, 0.4f, Color(0xFF7E4A70), Color(0xFFA35F63))
    haze(g - h * 0.05f, h * 0.10f, Color(0xFFF0A070), 0.22f)
    range(g + h * 0.01f, h * 0.14f, 0.24f, 2.1f, Color(0xFF543459), Color(0xFF6E4256))
    land(Color(0xFF3C2940), Color(0xFF2A1C30), g)
}

// 2: the hour before sunrise, palms at the edges
private fun DrawScope.palmDawn(t: Float, g: Float) {
    val w = size.width
    val h = size.height
    sky(Color(0xFF0E2E44), Color(0xFF1F5E6C), Color(0xFF8DB08C), g)
    stars(t, g * 0.35f, 0.5f)
    haze(g, h * 0.18f, Color(0xFFF6D898), 0.35f)
    range(g + h * 0.01f, h * 0.09f, 0.34f, 1.2f, Color(0xFF2B6468), Color(0xFF3D7770))
    land(Color(0xFF2C4A40), Color(0xFF1B322E), g)
    for ((x, s) in listOf(0.035f to 0.50f, 0.12f to 0.36f, 0.965f to 0.46f, 0.885f to 0.32f)) palm12(Offset(w * x, g + h * 0.03f), h * s, Color(0xFF123230), Color(0xFF16403A), 0.9f, t)
}

// 3: a room of wood: a lattice window's light on the wall
private fun DrawScope.woodStudy(g: Float) {
    val w = size.width
    val h = size.height
    drawRect(Brush.verticalGradient(listOf(Color(0xFF4A3324), Color(0xFF6A4A32)), endY = g), size = Size(w, g))
    for (k in 0..8) drawLine(Color(0xFF3A281C), Offset(w * k / 8f, 0f), Offset(w * k / 8f, g), 1.2f * density, alpha = 0.5f)
    // the lattice light, slanting across the wall
    for (r in 0 until 5) for (c in 0 until 7) {
        val x = w * (0.16f + 0.10f * c + 0.03f * r)
        val y = g * (0.12f + 0.15f * r)
        val s = w * 0.030f
        drawPath(Path().apply { moveTo(x, y - s); lineTo(x + s * 1.1f, y + s * 0.2f); lineTo(x, y + s); lineTo(x - s * 1.1f, y - s * 0.2f); close() }, Color(0xFFFFCF8A), alpha = 0.13f)
    }
    drawRect(Color(0xFF2E2017), Offset(0f, g - h * 0.018f), Size(w, h * 0.018f))
    land(Color(0xFF7A5638), Color(0xFF4C3422), g)
    for (k in 0 until 3) drawLine(Color(0xFF4C3422), Offset(0f, g + h * (0.05f + 0.055f * k)), Offset(w, g + h * (0.05f + 0.055f * k)), 1f * density, alpha = 0.7f)
}

/** An eight-pointed star outline, the unit of the tiled wall. */
private fun DrawScope.tileStar(c: Offset, r: Float, color: Color, alpha: Float, sw: Float) {
    val p = Path()
    for (k in 0 until 16) {
        val rr = if (k % 2 == 0) r else r * 0.72f
        val an = k * PI.toFloat() / 8f
        val q = c + Offset(cos(an) * rr, sin(an) * rr)
        if (k == 0) p.moveTo(q.x, q.y) else p.lineTo(q.x, q.y)
    }
    p.close()
    drawPath(p, color, alpha = alpha, style = Stroke(sw))
}

// 4: a hall with a green tiled wall
private fun DrawScope.tiledHall(g: Float) {
    val w = size.width
    val h = size.height
    drawRect(Brush.verticalGradient(listOf(Color(0xFF123B3A), Color(0xFF1F5C52)), endY = g), size = Size(w, g))
    val s = w / 9f
    var y = s * 0.3f
    var row = 0
    while (y < g + s * 0.4f) {
        for (k in 0..9) tileStar(Offset(k * s + (if (row % 2 == 0) 0f else s / 2f), y), s * 0.42f, Color(0xFF8FD0B0), 0.16f, 1f * density)
        y += s * 0.72f
        row++
    }
    drawRect(Color(0xFFB08A4A), Offset(0f, g - h * 0.028f), Size(w, h * 0.010f), alpha = 0.8f)
    drawRect(Color(0xFF0E2E2E), Offset(0f, g - h * 0.018f), Size(w, h * 0.018f))
    land(Color(0xFF56665C), Color(0xFF334640), g)
    for (k in -4..4) drawLine(Color(0xFF26382F), Offset(w * (0.5f + 0.10f * k), g), Offset(w * (0.5f + 0.19f * k), h), 1f * density, alpha = 0.6f)
}

// 5: a shore at night, light lying on the water
private fun DrawScope.moonShore(t: Float, g: Float) {
    val w = size.width
    val h = size.height
    val sea = g - h * 0.17f
    sky(Color(0xFF101C48), Color(0xFF27488A), Color(0xFF7FA6C8), sea)
    stars(t, sea * 0.7f, 0.7f)
    drawRect(Brush.verticalGradient(listOf(Color(0xFF3F74A0), Color(0xFF1D4470)), startY = sea, endY = g), Offset(0f, sea), Size(w, g - sea + 1f))
    for (k in 0 until 16) {
        val y = sea + (g - sea) * (0.08f + 0.88f * fract(k * 0.618f))
        val x = w * (0.5f + 0.42f * sin(k * 2.7f)) + w * 0.01f * sin(t * 0.8f + k)
        drawLine(Color(0xFFD8ECF6), Offset(x - w * 0.03f, y), Offset(x + w * 0.03f, y), 1.2f * density, StrokeCap.Round, alpha = 0.22f + 0.12f * sin(t * 1.1f + k))
    }
    land(Color(0xFF6C6462), Color(0xFF443F48), g)
    val foam = Path().apply {
        moveTo(0f, g)
        for (k in 0..12) quadraticTo(w * (k - 0.5f) / 12f, g + h * 0.012f * (if (k % 2 == 0) 1f else -0.4f) + h * 0.004f * sin(t * 0.9f + k), w * k / 12f, g + h * 0.004f)
    }
    drawPath(foam, Color(0xFFE6F0F4), alpha = 0.45f, style = Stroke(1.6f * density, cap = StrokeCap.Round))
}

// 6: the edge of an old town at evening
private fun DrawScope.oldTown(t: Float, g: Float) {
    val w = size.width
    val h = size.height
    sky(Color(0xFF1C2350), Color(0xFF4C4684), Color(0xFFC08A86), g)
    stars(t, g * 0.4f, 0.6f)
    for (layer in 0..1) {
        val col = if (layer == 0) Color(0xFF5C5088) else Color(0xFF3C3566)
        var x = -0.03f - 0.04f * layer
        var i = 0
        while (x < 1.03f) {
            val r = fract(sin((i + 7 * layer) * 12.9898f) * 43758.5f)
            val bw = 0.075f + 0.06f * r
            val bh = h * ((if (layer == 0) 0.17f else 0.09f) + 0.07f * fract(r * 7.3f))
            drawRect(col, Offset(w * x, g - bh), Size(w * bw + 1f, bh + 1f))
            drawRect(col, Offset(w * x - w * 0.004f, g - bh - h * 0.010f), Size(w * bw + w * 0.008f, h * 0.012f))
            if (i % 2 == layer) drawRect(Color(0xFFFFD08A), Offset(w * (x + bw * 0.42f), g - bh * 0.62f), Size(w * 0.012f, h * 0.026f), alpha = 0.55f)
            x += bw
            i++
        }
    }
    land(Color(0xFF4A3E60), Color(0xFF2E2844), g)
}

// 7: a red canyon, its walls stepping back
private fun DrawScope.redCanyon(t: Float, g: Float) {
    val w = size.width
    val h = size.height
    sky(Color(0xFF1E2A54), Color(0xFF55527E), Color(0xFFC99A80), g)
    stars(t, g * 0.4f, 0.5f)
    for ((k, c) in listOf(Color(0xFF97604F), Color(0xFF6E3F3A)).withIndex()) {
        for (side in listOf(-1f, 1f)) {
            val inner = if (k == 0) 0.23f else 0.36f
            val top = g * (if (k == 0) 0.38f else 0.22f)
            fun x(f: Float) = w * (0.5f + side * f)
            drawPath(Path().apply {
                moveTo(x(0.56f), top); lineTo(x(inner + 0.12f), top + h * 0.02f); lineTo(x(inner + 0.10f), top + (g - top) * 0.35f)
                lineTo(x(inner + 0.055f), top + (g - top) * 0.40f); lineTo(x(inner + 0.045f), top + (g - top) * 0.72f); lineTo(x(inner), g + 1f); lineTo(x(0.56f), g + 1f); close()
            }, c)
            for (j in 1..4) drawLine(Color(0xFF4A2A2C), Offset(x(0.56f), top + (g - top) * j / 5f), Offset(x(inner + 0.12f - 0.02f * j), top + (g - top) * (j / 5f + 0.015f)), 1f * density, alpha = 0.35f)
        }
    }
    haze(g, h * 0.10f, Color(0xFFF0C098), 0.25f)
    land(Color(0xFF6A443A), Color(0xFF42292A), g)
}

// 8: a plum wall with three blind arches
private fun DrawScope.plumWall(g: Float) {
    val w = size.width
    val h = size.height
    drawRect(Brush.verticalGradient(listOf(Color(0xFF3A2244), Color(0xFF5C3658)), endY = g), size = Size(w, g))
    for (k in 0 until 3) {
        val cx = w * (0.18f + 0.32f * k)
        val arch = archPath26(cx, g * 0.16f, g, w * 0.125f)
        drawPath(arch, Color(0xFF2C1A36), alpha = 0.55f)
        drawPath(arch, Color(0xFFD9A860), alpha = 0.35f, style = Stroke(1.4f * density))
    }
    drawRect(Color(0xFFD9A860), Offset(0f, g * 0.07f), Size(w, h * 0.006f), alpha = 0.35f)
    land(Color(0xFF6A4A5E), Color(0xFF3E2A3E), g)
    for (k in -4..4) drawLine(Color(0xFF3A2438), Offset(w * (0.5f + 0.12f * k), g), Offset(w * (0.5f + 0.20f * k), h), 1f * density, alpha = 0.5f)
}
