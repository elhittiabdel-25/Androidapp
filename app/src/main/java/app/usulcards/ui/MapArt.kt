package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.drawText
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin

/*
 * The land under the seventeen cities, from al-Andalus to the Oxus: seas, rivers, ranges, dunes and what grows there.
 * All of it is drawn from the few kilobytes of MapData.kt (written by tools/map/gen.py), one map unit being one unit
 * of the drawing. No borders and no countries, on purpose.
 */

private const val CODE = "!#%&'()*+-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[]^_`abcdefghijklmnopqrstuvwxyz{|}"
private fun String.one(i: Int) = CODE.indexOf(this[i])
private fun String.two(i: Int) = one(i) * 89 + one(i + 1)

/** Where each section's city stands. */
internal val citySpots: Map<String, Offset> by lazy {
    SPOTS.split(';').associate { val (id, x, y) = it.split(' '); id to Offset(x.toFloat(), y.toFloat()) }
}

/** One outline: "x,y " then two characters a step, in half units. */
private fun Path.outline(code: String, from: Int, closed: Boolean) {
    val gap = code.indexOf(' ', from)
    var x = code.substring(from, code.indexOf(',', from)).toInt()
    var y = code.substring(code.indexOf(',', from) + 1, gap).toInt()
    moveTo(x / 2f, y / 2f)
    for (i in gap + 1 until code.length - 1 step 2) {
        x += code.one(i) - 44
        y += code.one(i + 1) - 44
        lineTo(x / 2f, y / 2f)
    }
    if (closed) close()
}

private val GroundInks = longArrayOf(
    0xFF97C65E, 0xFF5FA24F, 0xFFB3C76B, 0xFFFBEBC1, 0xFFE3B267, 0xFFE39C68, 0xFFCDCD7C, 0xFFC4BB57, 0xFFC29C78, 0xFFFAF4E4, 0xFF6DB34E,
).map { Color(it) }

/** A colour matrix: the sand turns blue-grey under the moon, and the lit cities stand out. */
internal val MoonLight = floatArrayOf(
    0.40f, 0.05f, 0.00f, 0f, 0f,
    0.02f, 0.50f, 0.03f, 0f, 1f,
    0.00f, 0.26f, 0.34f, 0f, 34f,
    0.00f, 0.00f, 0.00f, 1f, 0f,
)

private val Shade = Color(0xFF3B2A17)
private val Water = Color(0xFF3FA9C4)

/** The whole land by day; [MoonLight] turns it into the night of the dark theme. */
internal fun DrawScope.world() {
    val land = Path().apply { COAST.split('~').forEach { outline(it, 0, closed = true) } }
    val all = Size(MAP_W, MAP_H)
    drawRect(Brush.verticalGradient(listOf(Color(0xFF58C3CC), Color(0xFF37AAC2), Color(0xFF2A93B8)), 0f, MAP_H), Offset.Zero, all)
    // the shallows, brighter toward the shore, then the shore's own shadow
    val round = { w: Float -> Stroke(w, cap = StrokeCap.Round, join = StrokeJoin.Round) }
    for ((w, a) in listOf(30f to 0.10f, 21f to 0.14f, 13f to 0.20f, 7f to 0.34f)) drawPath(land, Color(0xFFB9F3E6), a, round(w))
    translate(0f, 4.2f) { drawPath(land, Color(0xFF8A6234)); drawPath(land, Color(0xFF8A6234), style = round(1.2f)) }
    translate(0f, 1.8f) { drawPath(land, Color(0xFFC08F52)) }
    drawPath(land, Brush.verticalGradient(listOf(Color(0xFFF3DDA2), Color(0xFFF6DDA0), Color(0xFFF0CF8C)), 0f, MAP_H))
    clipPath(land) {
        for (i in 0 until GROUNDS.length - 7 step 8) {
            val at = Offset(GROUNDS.two(i) - 200f, GROUNDS.two(i + 2) - 200f)
            val r = GROUNDS.two(i + 4).toFloat()
            val ink = GroundInks[GROUNDS.one(i + 6)]
            val a = GROUNDS.one(i + 7) / 88f
            for (k in 0..2) {                               // three uneven stains: a patch never looks like a disc
                val turn = i * 0.37f + k * 2.1f
                val c = at + Offset(cos(turn) * r * 0.42f, sin(turn) * r * 0.30f)
                val reach = r * (1.12f - k * 0.16f)
                val soft = Brush.radialGradient(0f to ink.copy(alpha = a * 0.62f), 0.45f to ink.copy(alpha = a * 0.40f), 1f to ink.copy(alpha = 0f), center = c, radius = reach)
                drawCircle(soft, reach, c)
            }
        }
        for (s in STREAMS.split('~')) {
            val w = s.one(0) / 10f
            val course = Path().apply { outline(s, 1, closed = false) }
            drawPath(course, Color(0xFF4E8F3E), 0.35f, round(w + 2.6f))
            drawPath(course, Water, style = round(w))
            drawPath(course, Color(0xFFBDEBF0), 0.55f, round(w * 0.3f))
        }
        drawPath(land, Color(0xFFFFF3D0), 0.55f, round(2.6f))
    }
    val dashes = PathEffect.dashPathEffect(floatArrayOf(2.6f, 3.2f), 0f)
    for (r in ROADS.split('~')) {
        val road = Path().apply { outline(r, 0, closed = false) }
        drawPath(road, Color(0xFFFFF6DC), 0.45f, Stroke(2.2f, cap = StrokeCap.Round, join = StrokeJoin.Round, pathEffect = dashes))
        drawPath(road, Color(0xFF9A5B2C), 0.80f, Stroke(1.1f, cap = StrokeCap.Round, join = StrokeJoin.Round, pathEffect = dashes))
    }
    drawPath(land, Color(0xFF9A6E3A), 0.75f, round(0.8f))
    for (i in 0 until SIGHTS.length - 5 step 6) sight(SIGHTS[i], SIGHTS.two(i + 1) / 2f, SIGHTS.two(i + 3) / 2f, SIGHTS.one(i + 5) / 4f, i / 6)
}

/** One thing that stands on the land (or a wave of the sea), its foot at [x], [y]; [n] varies it. */
private fun DrawScope.sight(kind: Char, x: Float, y: Float, s: Float, n: Int) {
    when (kind) {
        'M' -> peak(x, y, s, Color(0xFFC9AE94), Color(0xFF83695C), snow = true, n)
        'm' -> peak(x, y, s, Color(0xFFD3AB7C), Color(0xFF96704E), snow = false, n)
        'v' -> peak(x, y, s, Color(0xFFA9C075), Color(0xFF64834F), snow = false, n)
        'k' -> peak(x, y, s, Color(0xFFB88A6E), Color(0xFF74503F), snow = false, n)
        'd' -> dune(x, y, s * 1.45f, Color(0xFFFDEFC6), Color(0xFFCF9A50), n)
        'r' -> dune(x, y, s * 1.45f, Color(0xFFF9D2A4), Color(0xFFBF7442), n)
        'p' -> palm(x, y, s * 1.9f, n)
        't' -> tree(x, y, s, n)
        'c' -> cypress(x, y, s * 1.5f)
        'f' -> fir(x, y, s * 1.45f, n)
        'a' -> acacia(x, y, s)
        'g', 'b' -> tuft(x, y, s, if (kind == 'g') Color(0xFF7E9A45) else Color(0xFFA38A52))
        'o' -> oasis(x, y, s, n)
        'e' -> caravan(x, y, s, n)
        'w' -> ripple(x, y, s, n)
    }
}

private fun poly(vararg v: Float) = Path().apply {
    moveTo(v[0], v[1])
    for (i in 2 until v.size step 2) lineTo(v[i], v[i + 1])
    close()
}

internal fun DrawScope.shadow(x: Float, y: Float, w: Float, a: Float = 0.18f) =
    drawOval(Shade, Offset(x - w * 0.42f, y - w * 0.13f), Size(w, w * 0.26f), a)

internal fun DrawScope.peak(x: Float, y: Float, s: Float, lit: Color, dark: Color, snow: Boolean, n: Int) {
    val h = s * (1.12f + n % 3 * 0.12f)
    val t = x + s * (n % 5 - 2) * 0.05f                     // the summit, never quite in the middle
    drawOval(Shade, Offset(x - s * 0.9f, y - s * 0.16f), Size(s * 2.1f, s * 0.34f), 0.13f)
    drawPath(poly(x - s, y, x - s * 0.62f, y - h * 0.36f, x - s * 0.40f, y - h * 0.50f, t, y - h, x + s * 0.10f, y - h * 0.55f, x - s * 0.02f, y - h * 0.30f, x + s * 0.10f, y), lit)
    drawPath(poly(t, y - h, x + s * 0.34f, y - h * 0.60f, x + s * 0.58f, y - h * 0.44f, x + s, y, x + s * 0.10f, y, x - s * 0.02f, y - h * 0.30f, x + s * 0.10f, y - h * 0.55f), dark)
    drawPath(poly(x - s * 0.52f, y, x - s * 0.34f, y - h * 0.30f, x - s * 0.20f, y), dark, 0.35f)
    drawPath(poly(x + s * 0.40f, y, x + s * 0.52f, y - h * 0.26f, x + s * 0.72f, y), lit, 0.35f)
    if (snow) {
        drawPath(poly(t, y - h, x - s * 0.30f, y - h * 0.60f, x - s * 0.18f, y - h * 0.66f, x - s * 0.08f, y - h * 0.54f, x + s * 0.10f, y - h * 0.62f), Color(0xFFFFFFFF))
        drawPath(poly(t, y - h, x + s * 0.10f, y - h * 0.62f, x + s * 0.18f, y - h * 0.52f, x + s * 0.24f, y - h * 0.66f, x + s * 0.34f, y - h * 0.60f), Color(0xFFCFE0EE))
    }
}

internal fun DrawScope.dune(x: Float, y: Float, s: Float, lit: Color, dark: Color, n: Int) {
    val m = if (n % 2 == 0) 1f else -1f                     // the wind's side
    val h = s * (0.46f + n % 3 * 0.07f)
    val body = Path().apply {
        moveTo(x - m * s, y)
        quadraticTo(x - m * s * 0.35f, y - h * 0.25f, x + m * s * 0.12f, y - h)
        quadraticTo(x + m * s * 0.45f, y - h * 0.35f, x + m * s, y)
        quadraticTo(x, y + h * 0.18f, x - m * s, y)
        close()
    }
    drawPath(body, Brush.verticalGradient(listOf(lit, lit.copy(alpha = 0f)), y - h, y + h * 0.16f))
    val lee = Path().apply {
        moveTo(x + m * s * 0.12f, y - h)
        quadraticTo(x + m * s * 0.45f, y - h * 0.35f, x + m * s, y)
        quadraticTo(x + m * s * 0.5f, y + h * 0.10f, x + m * s * 0.18f, y + h * 0.05f)
        quadraticTo(x + m * s * 0.34f, y - h * 0.40f, x + m * s * 0.12f, y - h)
        close()
    }
    drawPath(lee, Brush.verticalGradient(listOf(dark, dark.copy(alpha = 0.10f)), y - h, y + h * 0.12f))
}

internal fun DrawScope.palm(x: Float, y: Float, h: Float, n: Int) {
    val m = if (n % 2 == 0) 1f else -1f
    shadow(x + h * 0.10f, y, h * 0.7f)
    val top = Offset(x + m * h * 0.10f, y - h * 0.74f)
    val trunk = Path().apply { moveTo(x, y); quadraticTo(x - m * h * 0.03f, y - h * 0.4f, top.x, top.y) }
    drawPath(trunk, Color(0xFF8A6238), style = Stroke(h * 0.085f, cap = StrokeCap.Round))
    for ((k, a) in listOf(-0.46f to 0.16f, 0.46f to 0.16f, -0.42f to -0.06f, 0.42f to -0.06f, -0.26f to -0.24f, 0.26f to -0.24f, 0f to -0.28f).withIndex()) {
        val leaf = Path().apply {
            moveTo(top.x, top.y)
            quadraticTo(top.x + a.first * h * 0.5f, top.y + (a.second - 0.17f) * h, top.x + a.first * h, top.y + a.second * h)
            quadraticTo(top.x + a.first * h * 0.45f, top.y + (a.second - 0.02f) * h, top.x, top.y)
            close()
        }
        drawPath(leaf, if (k % 2 == 0) Color(0xFF6DB94F) else Color(0xFF3F9149))
    }
    drawCircle(Color(0xFFC9722E), h * 0.055f, Offset(top.x, top.y + h * 0.05f))
}

internal fun DrawScope.tree(x: Float, y: Float, s: Float, n: Int) {
    shadow(x + s * 0.15f, y, s * 1.35f)
    drawLine(Color(0xFF7A5633), Offset(x, y), Offset(x, y - s * 0.7f), s * 0.18f)
    val dark = if (n % 3 == 0) Color(0xFF5C8F43) else Color(0xFF4A8748)
    drawCircle(dark, s * 0.56f, Offset(x + s * 0.08f, y - s * 0.95f))
    drawCircle(lerp(dark, Color(0xFFB9DB72), 0.42f), s * 0.42f, Offset(x - s * 0.10f, y - s * 1.06f))
}

internal fun DrawScope.cypress(x: Float, y: Float, h: Float) {
    shadow(x + h * 0.06f, y, h * 0.42f)
    fun leaf(w: Float, k: Float) = Path().apply {
        moveTo(x, y - h)
        quadraticTo(x + w, y - h * 0.45f, x + w * 0.62f * k, y - h * 0.06f)
        lineTo(x - w * 0.62f, y - h * 0.06f)
        quadraticTo(x - w, y - h * 0.45f, x, y - h)
        close()
    }
    drawLine(Color(0xFF7A5633), Offset(x, y), Offset(x, y - h * 0.1f), h * 0.07f)
    drawPath(leaf(h * 0.24f, 1f), Color(0xFF2F6E45))
    drawPath(leaf(h * 0.13f, 0f), Color(0xFF5B9C57), 0.8f)
}

internal fun DrawScope.fir(x: Float, y: Float, h: Float, n: Int) {
    shadow(x + h * 0.08f, y, h * 0.62f)
    drawLine(Color(0xFF6E4C2E), Offset(x, y), Offset(x, y - h * 0.2f), h * 0.09f)
    val dark = if (n % 2 == 0) Color(0xFF2F7350) else Color(0xFF3B8052)
    for ((base, top, w) in listOf(Triple(0.14f, 0.62f, 0.31f), Triple(0.42f, 0.98f, 0.24f))) {
        drawPath(poly(x - h * w, y - h * base, x, y - h * top, x + h * w, y - h * base), dark)
        drawPath(poly(x - h * w, y - h * base, x, y - h * top, x - h * 0.02f, y - h * base), Color(0xFF64A864), 0.75f)
    }
}

internal fun DrawScope.acacia(x: Float, y: Float, s: Float) {
    shadow(x + s * 0.15f, y, s * 1.5f)
    val wood = Color(0xFF7A5633)
    drawLine(wood, Offset(x, y), Offset(x, y - s * 0.45f), s * 0.11f)
    drawLine(wood, Offset(x, y - s * 0.42f), Offset(x - s * 0.34f, y - s * 0.78f), s * 0.08f)
    drawLine(wood, Offset(x, y - s * 0.42f), Offset(x + s * 0.34f, y - s * 0.78f), s * 0.08f)
    drawOval(Color(0xFF5E8E3C), Offset(x - s * 0.80f, y - s * 1.02f), Size(s * 1.6f, s * 0.36f))
    drawOval(Color(0xFF94BC55), Offset(x - s * 0.72f, y - s * 1.08f), Size(s * 1.2f, s * 0.22f))
}

private fun DrawScope.oasis(x: Float, y: Float, s: Float, n: Int) {
    drawOval(Color(0xFF7FB955), Offset(x - s * 1.25f, y - s * 0.52f), Size(s * 2.5f, s * 0.92f), 0.75f)
    palm(x - s * 0.62f, y - s * 0.20f, s * 1.55f, n)
    palm(x + s * 0.72f, y - s * 0.24f, s * 1.35f, n + 1)
    drawOval(Color(0xFFF7E7B8), Offset(x - s * 0.62f, y - s * 0.26f), Size(s * 1.3f, s * 0.52f))
    drawOval(Water, Offset(x - s * 0.52f, y - s * 0.21f), Size(s * 1.1f, s * 0.42f))
    drawLine(Color.White, Offset(x - s * 0.24f, y - s * 0.05f), Offset(x + s * 0.12f, y - s * 0.05f), s * 0.05f, StrokeCap.Round, alpha = 0.7f)
}

/** Three loaded camels far away, on their road. */
private fun DrawScope.caravan(x: Float, y: Float, s: Float, n: Int) {
    val m = if (n % 2 == 0) 1f else -1f
    val ink = Color(0xFF7B5233)
    for (k in -1..1) {
        val cx = x + k * s * 1.05f
        val cy = y + k * k * s * 0.08f
        val u = s * 0.10f
        shadow(cx, cy, s * 0.9f, 0.14f)
        for (l in listOf(-2.2f, -1.4f, 1.5f, 2.3f)) drawLine(ink, Offset(cx + l * u, cy - u * 3f), Offset(cx + l * u * 1.06f, cy), u * 0.55f)
        val back = Path().apply {
            moveTo(cx - m * u * 3f, cy - u * 2.6f)
            quadraticTo(cx - m * u * 3.1f, cy - u * 4.6f, cx - m * u * 1.4f, cy - u * 4.8f)
            quadraticTo(cx - m * u * 0.2f, cy - u * 7.2f, cx + m * u * 1.1f, cy - u * 4.8f)
            quadraticTo(cx + m * u * 3.0f, cy - u * 4.4f, cx + m * u * 3f, cy - u * 2.8f)
            close()
        }
        drawPath(back, ink)
        val neck = Path().apply { moveTo(cx + m * u * 2.6f, cy - u * 3.8f); quadraticTo(cx + m * u * 4.4f, cy - u * 3.4f, cx + m * u * 4.4f, cy - u * 6.4f); lineTo(cx + m * u * 5.6f, cy - u * 6.2f) }
        drawPath(neck, ink, style = Stroke(u * 0.95f, cap = StrokeCap.Round, join = StrokeJoin.Round))
        drawPath(poly(cx - u * 1.5f, cy - u * 3.0f, cx - u * 1.2f, cy - u * 5.6f, cx + u * 1.1f, cy - u * 5.6f, cx + u * 1.4f, cy - u * 3.0f), listOf(Color(0xFFC4512F), Color(0xFFE3B64C), Color(0xFF3E7FB1))[k + 1])
    }
}

private fun DrawScope.tuft(x: Float, y: Float, s: Float, ink: Color) {
    for (k in -1..1) drawLine(ink, Offset(x + k * s * 0.10f, y), Offset(x + k * s * 0.42f, y - s * (0.62f - 0.18f * k * k)), s * 0.13f, StrokeCap.Round, alpha = 0.8f)
}

private fun DrawScope.ripple(x: Float, y: Float, s: Float, n: Int) {
    val wave = Path().apply {
        moveTo(x - s, y)
        quadraticTo(x - s * 0.5f, y - s * 0.42f, x, y)
        quadraticTo(x + s * 0.5f, y - s * 0.42f, x + s, y)
    }
    drawPath(wave, Color.White, 0.30f + n % 3 * 0.10f, Stroke(s * 0.17f, cap = StrokeCap.Round))
}

// ------------------------------------------------------------------ what moves over the still picture

private class Course(val x0: Float, val y0: Float, val x1: Float, val y1: Float, val period: Float, val s: Float)

private val Boats = listOf(
    Course(232f, 170f, 345f, 184f, 46f, 9f), Course(425f, 47f, 560f, 42f, 60f, 8f), Course(868f, 352f, 1010f, 392f, 58f, 11f),
    Course(1030f, 440f, 860f, 446f, 74f, 11f), Course(527f, 344f, 590f, 412f, 52f, 8f),
)
private val Clouds = listOf(Triple(40f, 262f, 15f), Triple(330f, 34f, 18f), Triple(560f, 218f, 14f), Triple(830f, 270f, 17f), Triple(985f, 372f, 14f), Triple(200f, 372f, 13f))

/** Boats on the seas, clouds and their shadows, a few birds; [t] in seconds. */
internal fun DrawScope.life(t: Float, night: Boolean) {
    for ((i, b) in Boats.withIndex()) {
        val u = (t / b.period + i * 0.37f) % 1f
        val back = u > 0.5f
        val k = if (back) 2f - 2f * u else 2f * u
        val e = k * k * (3f - 2f * k)
        val dir = if ((b.x1 > b.x0) != back) 1f else -1f
        boat(b.x0 + (b.x1 - b.x0) * e, b.y0 + (b.y1 - b.y0) * e + sin(t * 1.4f + i) * 0.5f, b.s, dir, if (night) 0.75f else 1f)
    }
    for ((i, c) in Clouds.withIndex()) {
        val x = (c.first + t * (2.2f + i % 3 * 0.7f)) % (MAP_W + 160f) - 80f
        cloud(x + 9f, c.second + 30f, c.third, Shade, 0.07f)
        cloud(x, c.second, c.third, Color.White, if (night) 0.22f else 0.62f)
    }
    for (k in 0..1) {
        val u = (t / (38f + k * 13f) + k * 0.55f + 0.2f) % 1f
        val (x, y) = -30f + u * (MAP_W + 60f) to (if (k == 0) 206f - u * 60f else 300f + u * 40f)
        for ((n, p) in listOf(0f to 0f, -7f to 3f, -6.4f to -3.6f, -13.6f to 6.4f, -13f to -7f).withIndex()) {
            val flap = 1.2f + sin(t * 7f + n * 1.1f) * 0.9f
            val wings = Path().apply {
                moveTo(x + p.first - 2.4f, y + p.second - flap); quadraticTo(x + p.first - 0.9f, y + p.second - flap * 0.7f, x + p.first, y + p.second)
                quadraticTo(x + p.first + 0.9f, y + p.second - flap * 0.7f, x + p.first + 2.4f, y + p.second - flap)
            }
            drawPath(wings, if (night) Color(0xFFDDE6F5) else Color(0xFF4A3A2C), 0.75f, Stroke(0.6f, cap = StrokeCap.Round))
        }
    }
}

internal fun DrawScope.cloud(x: Float, y: Float, s: Float, ink: Color, a: Float) {
    val puff = Path().apply {
        moveTo(x - s * 1.5f, y)
        cubicTo(x - s * 2.1f, y - s * 0.1f, x - s * 1.9f, y - s * 0.75f, x - s * 1.2f, y - s * 0.62f)
        cubicTo(x - s * 1.1f, y - s * 1.25f, x - s * 0.1f, y - s * 1.35f, x + s * 0.1f, y - s * 0.86f)
        cubicTo(x + s * 0.6f, y - s * 1.2f, x + s * 1.2f, y - s * 0.95f, x + s * 1.1f, y - s * 0.52f)
        cubicTo(x + s * 1.8f, y - s * 0.6f, x + s * 1.9f, y + s * 0.02f, x + s * 1.3f, y)
        close()
    }
    drawPath(puff, ink, a)
}

/** A dhow with its slanting sail, bound to the right when [dir] is 1. */
internal fun DrawScope.boat(x: Float, y: Float, s: Float, dir: Float, a: Float) {
    fun p(vararg v: Float) = poly(*FloatArray(v.size) { if (it % 2 == 0) x + dir * v[it] * s else y - v[it] * s })
    drawLine(Color.White, Offset(x - dir * s * 1.9f, y + s * 0.10f), Offset(x + dir * s * 0.9f, y + s * 0.10f), s * 0.10f, StrokeCap.Round, alpha = 0.55f * a)
    drawLine(Color.White, Offset(x - dir * s * 1.5f, y + s * 0.30f), Offset(x + dir * s * 0.4f, y + s * 0.30f), s * 0.07f, StrokeCap.Round, alpha = 0.40f * a)
    drawPath(p(-0.95f, 0.36f, -0.72f, 0f, 0.62f, 0f, 1.15f, 0.44f, 0.5f, 0.24f, -0.5f, 0.24f), Color(0xFF7A4B2A), a)
    drawPath(p(-0.95f, 0.36f, -0.5f, 0.24f, 0.5f, 0.24f, 1.15f, 0.44f, 0.5f, 0.34f, -0.5f, 0.34f), Color(0xFFC08A52), a)
    drawLine(Color(0xFF5E3A20), Offset(x, y - s * 0.26f), Offset(x + dir * s * 0.06f, y - s * 1.5f), s * 0.07f, alpha = a)
    drawPath(p(-0.80f, 0.42f, 0.62f, 2.0f, 0.66f, 0.44f), Color(0xFFFFF6E0), a)
    drawPath(p(0.62f, 2.0f, 0.66f, 0.44f, 0.20f, 0.43f), Color(0xFFE8D3AA), a)
}

// ------------------------------------------------------------------ the learner's marks on a city

internal val Cloths = listOf(Color(0xFF1C8A5A), Color(0xFF2B69B5), Color(0xFFA9303D), Color(0xFFD27A1E), Color(0xFF6A4BA3))
private val LampOut = Color(0xFF75614C)
private val LampOn = Color(0xFFFFD65C)

/** A lamp for each path of the section, on a garland under the city: the first [lit] of [n] are burning. */
internal fun DrawScope.garland(foot: Offset, s: Float, n: Int, lit: Int) {
    if (n == 0) return
    val gap = min(4.6f, 46f / n) * s
    fun at(i: Int): Offset { val k = (i - (n - 1) / 2f); val x = foot.x + k * gap; val d = (x - foot.x) / (24f * s); return Offset(x, foot.y + s * (5.6f - 2.4f * d * d)) }
    val string = Path().apply { moveTo(at(0).x, at(0).y); for (i in 1 until n) lineTo(at(i).x, at(i).y) }
    if (n > 1) drawPath(string, Color(0xFF5E4630), 0.6f, Stroke(0.45f * s))
    val r = min(1.35f, 46f / n * 0.36f) * s
    // from the right, as one reads
    for (i in 0 until n) {
        val c = at(n - 1 - i)
        if (i < lit) {
            drawCircle(Brush.radialGradient(listOf(Color(0xFFFFA62E).copy(alpha = 0.75f), Color(0xFFFFA62E).copy(alpha = 0f)), c, r * 3f), r * 3f, c)
            drawCircle(LampOn, r * 1.05f, c); drawCircle(Color.White, r * 0.45f, c)
        } else {
            drawCircle(Color(0xFFF4E6C6), r * 1.05f, c); drawCircle(LampOut, r * 0.72f, c)
        }
    }
}

/** The light over a city that needs no flag. */
internal fun DrawScope.radiance(foot: Offset, s: Float, t: Float, strength: Float) {
    val c = Offset(foot.x, foot.y - 17f * s)
    val r = (37f + sin(t * 1.3f) * 1.5f) * s
    for (k in 0 until 12) {
        val a = k * 0.5236f + t * 0.05f
        val ray = Path().apply {
            moveTo(c.x, c.y)
            lineTo(c.x + cos(a - 0.09f) * r * 1.12f, c.y + sin(a - 0.09f) * r * 1.12f)
            lineTo(c.x + cos(a + 0.09f) * r * 1.12f, c.y + sin(a + 0.09f) * r * 1.12f)
            close()
        }
        drawPath(ray, Brush.radialGradient(listOf(Color(0xFFFFE08A).copy(alpha = 0.55f * strength), Color(0xFFFFE08A).copy(alpha = 0f)), c, r * 1.12f))
    }
    drawCircle(Brush.radialGradient(0f to Color(0xFFFFE9A8).copy(alpha = 0.95f * strength), 0.55f to Color(0xFFFFD66E).copy(alpha = 0.5f * strength), 1f to Color(0xFFFFD66E).copy(alpha = 0f), center = c, radius = r), r, c)
}

/** The learner's flag on its mast at [foot], [tall] high, flying to the right when [dir] is 1; [up] = how far it has risen. */
internal fun DrawScope.flag(foot: Offset, tall: Float, cloth: Color, name: TextLayoutResult?, dir: Float, up: Float, t: Float) {
    val wood = tall * 0.032f
    drawOval(Shade, Offset(foot.x - tall * 0.09f, foot.y - tall * 0.025f), Size(tall * 0.18f, tall * 0.05f), 0.25f)
    drawLine(Color(0xFF6E4726), foot, Offset(foot.x, foot.y - tall), wood, StrokeCap.Round)
    drawLine(Color(0xFFC99A62), Offset(foot.x - wood * 0.2f, foot.y), Offset(foot.x - wood * 0.2f, foot.y - tall), wood * 0.35f, StrokeCap.Round)
    drawCircle(Color(0xFFE3B64C), wood * 1.15f, Offset(foot.x, foot.y - tall))
    val h = tall * 0.31f
    val w = max(h * 2.1f, (name?.size?.width ?: 0) + h * 1.15f)
    val top = foot.y - h - (tall * 0.96f - h) * up
    fun sway(x: Float) = sin(t * 3.1f - x * 4.4f) * h * 0.075f * (0.15f + x)
    val steps = 14
    val body = Path().apply {
        moveTo(foot.x, top)
        for (i in 1..steps) lineTo(foot.x + dir * w * i / steps, top + sway(i / steps.toFloat()))
        lineTo(foot.x + dir * (w - h * 0.42f), top + h * 0.5f + sway(0.93f))          // the swallow tail
        for (i in steps downTo 0) lineTo(foot.x + dir * w * i / steps, top + h + sway(i / steps.toFloat()))
        close()
    }
    val (from, to) = min(foot.x, foot.x + dir * w) to max(foot.x, foot.x + dir * w)
    drawPath(body, Brush.horizontalGradient(0f to cloth, 0.25f to lerp(cloth, Color.White, 0.16f), 0.5f to lerp(cloth, Color.Black, 0.10f), 0.75f to lerp(cloth, Color.White, 0.12f), 1f to lerp(cloth, Color.Black, 0.14f), startX = from, endX = to))
    drawPath(body, Color(0xFFF4D98C), style = Stroke(tall * 0.014f, join = StrokeJoin.Round))
    if (name != null) {
        val mid = foot.x + dir * (w - h * 0.38f) / 2f
        drawText(name, Color.White, Offset(mid - name.size.width / 2f, top + h / 2f - name.size.height / 2f + sway(0.45f)))
    }
}

/** Where the learner was last: a golden drop over the city. */
internal fun DrawScope.pin(tip: Offset, s: Float, t: Float) {
    val y = tip.y - (1f + sin(t * 2.6f)) * 1.3f * s
    val drop = Path().apply {
        moveTo(tip.x, y)
        cubicTo(tip.x - 1.4f * s, y - 3.4f * s, tip.x - 4.4f * s, y - 4.8f * s, tip.x - 4.4f * s, y - 8f * s)
        cubicTo(tip.x - 4.4f * s, y - 10.8f * s, tip.x - 2.2f * s, y - 12.6f * s, tip.x, y - 12.6f * s)
        cubicTo(tip.x + 2.2f * s, y - 12.6f * s, tip.x + 4.4f * s, y - 10.8f * s, tip.x + 4.4f * s, y - 8f * s)
        cubicTo(tip.x + 4.4f * s, y - 4.8f * s, tip.x + 1.4f * s, y - 3.4f * s, tip.x, y)
        close()
    }
    drawPath(drop, Brush.verticalGradient(listOf(Color(0xFFFFC64A), Color(0xFFE88A1C)), y - 12.6f * s, y))
    drawPath(drop, Color(0xFF8A4A0E), style = Stroke(0.7f * s, join = StrokeJoin.Round))
    drawCircle(Color(0xFFFFF8E4), 1.8f * s, Offset(tip.x, y - 8.1f * s))
}
