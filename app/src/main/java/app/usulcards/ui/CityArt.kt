package app.usulcards.ui

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.lerp
import kotlin.math.cos
import kotlin.math.sin

/*
 * The nineteen cities of the map, each by the building it is known for (or was, in the days of its scholars).
 * A city is drawn in a frame of its own: x from -24 to 24, y from the ground up to about 40, one unit being [CitySite.s].
 * Its windows light up with [CitySite.glow], the part of its paths that is finished.
 */

private val Stone = Color(0xFFEBD3A2)
private val Mud = Color(0xFFCF9F66)
private val Brick = Color(0xFFCB935A)
private val Pale = Color(0xFFF7EEDB)
private val Turquoise = Color(0xFF2FA9A6)
private val Lead = Color(0xFF93A3AC)
private val Gold = Color(0xFFE3B64C)
private val Ink = Color(0xFF33261B)
private val Leaf = Color(0xFF2F8F5B)
private val WindowDark = Color(0xFF6B4A33)
private val WindowLit = Color(0xFFFFD75E)

private fun Color.down(by: Float = 0.20f) = lerp(this, Color(0xFF4A2F1A), by)
private fun Color.up(by: Float = 0.30f) = lerp(this, Color.White, by)

private class CitySite(val d: DrawScope, val foot: Offset, val s: Float, val glow: Float) {
    val window = lerp(WindowDark, WindowLit, glow)

    fun at(x: Float, y: Float) = Offset(foot.x + x * s, foot.y - y * s)

    fun poly(c: Color, vararg v: Float) {
        val p = Path()
        for (i in v.indices step 2) at(v[i], v[i + 1]).let { if (i == 0) p.moveTo(it.x, it.y) else p.lineTo(it.x, it.y) }
        p.close()
        d.drawPath(p, c)
    }

    /** A block by its lower left corner. */
    fun rect(c: Color, x: Float, y: Float, w: Float, h: Float) = d.drawRect(c, at(x, y + h), Size(w * s, h * s))

    /** A wall in the light from the left: its right end and its foot are darker. */
    fun wall(c: Color, x: Float, y: Float, w: Float, h: Float) {
        d.drawRect(Brush.horizontalGradient(listOf(c.up(0.22f), c, c.down(0.20f)), at(x, y).x, at(x + w, y).x), at(x, y + h), Size(w * s, h * s))
        rect(c.down(0.42f), x, y + h - 0.7f, w, 0.7f)
        rect(c.up(0.45f), x - 0.4f, y + h, w + 0.8f, 0.8f)
    }

    fun dome(c: Color, x: Float, y: Float, r: Float, h: Float) {
        val p = Path().apply {
            at(x - r, y).let { moveTo(it.x, it.y) }
            val (a, b, t) = Triple(at(x - r * 1.18f, y + h * 0.62f), at(x - r * 0.42f, y + h * 0.86f), at(x, y + h))
            cubicTo(a.x, a.y, b.x, b.y, t.x, t.y)
            val (e, f, g) = Triple(at(x + r * 0.42f, y + h * 0.86f), at(x + r * 1.18f, y + h * 0.62f), at(x + r, y))
            cubicTo(e.x, e.y, f.x, f.y, g.x, g.y)
            close()
        }
        d.drawPath(p, Brush.horizontalGradient(listOf(c.up(0.48f), c, c.down(0.34f)), at(x - r, y).x, at(x + r, y).x))
    }

    /** A door or a window with a pointed top; [y] is its foot. */
    fun arch(c: Color, x: Float, y: Float, w: Float, h: Float) {
        val p = Path().apply {
            at(x - w / 2, y).let { moveTo(it.x, it.y) }
            at(x - w / 2, y + h * 0.58f).let { lineTo(it.x, it.y) }
            val (a, t) = at(x - w / 2, y + h * 0.88f) to at(x, y + h)
            quadraticTo(a.x, a.y, t.x, t.y)
            val (b, e) = at(x + w / 2, y + h * 0.88f) to at(x + w / 2, y + h * 0.58f)
            quadraticTo(b.x, b.y, e.x, e.y)
            at(x + w / 2, y).let { lineTo(it.x, it.y) }
            close()
        }
        d.drawPath(p, c)
    }

    fun arches(c: Color, n: Int, x: Float, y: Float, w: Float, h: Float, gap: Float) = repeat(n) { arch(c, x + it * gap, y, w, h) }

    /** Teeth along the top of a wall. */
    fun teeth(c: Color, x: Float, y: Float, w: Float, n: Int, sharp: Boolean = false) {
        val step = w / n
        repeat(n) {
            val l = x + it * step + step * 0.16f
            if (sharp) poly(c, l, y, l + step * 0.34f, y + step * 0.95f, l + step * 0.68f, y) else rect(c, l, y, step * 0.62f, step * 0.70f)
        }
    }

    /** The gilded balls on their mast, as on the old minarets (no crescent: some scholars object to it). */
    fun finial(x: Float, y: Float, h: Float = 3.4f) {
        d.drawLine(Gold, at(x, y), at(x, y + h), 0.45f * s, StrokeCap.Round)
        for ((k, r) in listOf(0.22f to 1.0f, 0.56f to 0.75f, 0.84f to 0.5f)) d.drawCircle(Gold, r * s, at(x, y + h * k))
    }

    /** A round minaret: a tapering shaft, a balcony, a smaller shaft and its cap. */
    fun minaret(c: Color, x: Float, y: Float, h: Float, w: Float, cap: Color = Lead) {
        fun shaft(a: Float, b: Float, wa: Float, wb: Float) {
            val p = Path().apply {
                at(x - wa / 2, y + a).let { moveTo(it.x, it.y) }; at(x - wb / 2, y + b).let { lineTo(it.x, it.y) }
                at(x + wb / 2, y + b).let { lineTo(it.x, it.y) }; at(x + wa / 2, y + a).let { lineTo(it.x, it.y) }; close()
            }
            d.drawPath(p, Brush.horizontalGradient(listOf(c.up(0.4f), c, c.down(0.30f)), at(x - wa / 2, y).x, at(x + wa / 2, y).x))
        }
        shaft(0f, h * 0.62f, w, w * 0.84f)
        rect(c.up(0.5f), x - w * 0.68f, y + h * 0.60f, w * 1.36f, h * 0.035f)
        shaft(h * 0.635f, h * 0.84f, w * 0.68f, w * 0.60f)
        rect(c.up(0.5f), x - w * 0.52f, y + h * 0.82f, w * 1.04f, h * 0.03f)
        dome(cap, x, y + h * 0.85f, w * 0.30f, h * 0.15f)
        arch(window, x, y + h * 0.66f, w * 0.26f, h * 0.10f)
    }

    fun palm(x: Float, y: Float, h: Float, n: Int = 0) = at(x, y).let { d.palm(it.x, it.y, h * s, n) }
    fun tree(x: Float, y: Float, r: Float, n: Int = 0) = at(x, y).let { d.tree(it.x, it.y, r * s, n) }
    fun cypress(x: Float, y: Float, h: Float) = at(x, y).let { d.cypress(it.x, it.y, h * s) }
    fun oval(c: Color, x: Float, y: Float, w: Float, h: Float) = d.drawOval(c, at(x - w / 2, y + h / 2), Size(w * s, h * s))
}

/** The city of the section [id] standing on [foot]; [glow] from 0 (its lamps are out) to 1 (all lit). */
internal fun DrawScope.city(id: String, foot: Offset, s: Float, glow: Float) {
    with(CitySite(this, foot, s, glow)) {
        when (id) {
            "hajj" -> makkah()
            "sira" -> madinah()
            "tahara" -> quds()
            "adhkar" -> dimashq()
            "manhaj" -> baghdad()
            "quran" -> qahira()
            "shirk" -> diriyah()
            "siyam" -> unayzah()
            "tawhid" -> yaman()
            "hadith" -> bukhara()
            "iman" -> naysabur()
            "akhlaq" -> tirmidh()
            "atima" -> sijistan()
            "tajwid" -> shiraz()
            "usra" -> qayrawan()
            "muamalat" -> fas()
            "jinayat" -> qurtuba()
            "anbiya" -> sinai()
            "sahaba" -> basra()
        }
    }
}

/**
 * The land around each city, for its own page: the far heights (peaks M m v k, dunes d r), what grows (palms p, trees t,
 * cypresses c, grass g), and w for a river in front.
 */
private val Around = mapOf(
    "hajj" to "k", "sira" to "kp", "tahara" to "vt", "adhkar" to "mt", "manhaj" to "dpw", "quran" to "dpw", "shirk" to "dp", "siyam" to "rp",
    "tawhid" to "vt", "hadith" to "Mt", "iman" to "Mg", "akhlaq" to "Mt", "atima" to "mg", "tajwid" to "mc", "usra" to "mt", "muamalat" to "vt", "jinayat" to "vt", "anbiya" to "m", "sahaba" to "dpw",
)

/** The city's own picture, wider than high: its land, its sky, the city in the middle, its garland and the learner's mark. */
internal fun DrawScope.cityScene(id: String, glow: Float, paths: Int, lit: Int, night: Boolean, t: Float, aside: Boolean, mark: DrawScope.(foot: Offset, s: Float) -> Unit) {
    val w = size.width
    val h = size.height
    val s = h / 60f
    val land = Around[id] ?: "d"
    val far = land[0]
    val high = if (aside) 0.13f else 0.85f                  // the sun and the moon keep clear of the flag
    val green = 't' in land || 'g' in land || 'c' in land
    drawRect(Brush.verticalGradient(if (night) listOf(Color(0xFF0C1738), Color(0xFF2B4784)) else listOf(Color(0xFF7CC9E4), Color(0xFFFCEBC6)), 0f, h * 0.72f))
    if (night) {
        for (k in 0 until 26) drawCircle(Color.White.copy(alpha = 0.25f + k % 4 * 0.15f), (0.25f + k % 3 * 0.12f) * s, Offset((k * 67 + 11) % 100 / 100f * w, (k * 37 + 5) % 100 / 100f * h * 0.5f))
        drawCircle(Color(0xFFF6EBC8), 4.2f * s, Offset(w * high, h * 0.17f)); drawCircle(Color(0xFF13214A), 3.7f * s, Offset(w * high - 1.7f * s, h * 0.17f - 0.8f * s))
    } else {
        val sun = Offset(w * high, h * 0.18f)
        drawCircle(Brush.radialGradient(listOf(Color(0xFFFFF3C4), Color(0xFFFFF3C4).copy(alpha = 0f)), sun, 17f * s), 17f * s, sun); drawCircle(Color(0xFFFFFBEA), 4f * s, sun)
        for ((k, c) in listOf(Triple(0.10f, 0.20f, 4.4f), Triple(0.62f, 0.13f, 3.6f), Triple(0.36f, 0.27f, 3f)).withIndex()) cloud(((c.first * w + t * (0.9f + k * 0.3f) * s) % (w + 16f * s)) - 8f * s, c.second * h, c.third * s, Color.White, 0.8f)
    }
    val skyline = h * 0.70f
    val n = 9
    for (k in 0 until n) {
        val x = w * (k + 0.5f) / n + (k * 37 % 11 - 5) * 0.9f * s
        val r = (9f + k * 53 % 7) * s
        when (far) {
            'M' -> peak(x, skyline, r * 1.25f, Color(0xFFB6A9A8), Color(0xFF7F7680), snow = true, k)
            'm' -> peak(x, skyline, r, Color(0xFFD8B58C), Color(0xFFA98363), snow = false, k)
            'v' -> peak(x, skyline, r, Color(0xFFA6C67F), Color(0xFF6C9560), snow = false, k)
            'k' -> peak(x, skyline, r, Color(0xFFB98F78), Color(0xFF7E5C4C), snow = false, k)
            'r' -> dune(x, skyline + 2f * s, r * 1.7f, Color(0xFFF3C493), Color(0xFFC98656), k)
            else -> dune(x, skyline + 2f * s, r * 1.7f, Color(0xFFF7E0AC), Color(0xFFD7A868), k)
        }
    }
    val (near, front) = if (green) Color(0xFFA9CD6C) to Color(0xFF7DB04F) else if (far == 'r') Color(0xFFF2C48F) to Color(0xFFDD9F66) else Color(0xFFF3D79C) to Color(0xFFDDB36C)
    val ground = Path().apply { moveTo(0f, h); lineTo(0f, h * 0.70f); quadraticTo(w * 0.25f, h * 0.655f, w * 0.5f, h * 0.675f); quadraticTo(w * 0.78f, h * 0.70f, w, h * 0.665f); lineTo(w, h); close() }
    drawPath(ground, Brush.verticalGradient(listOf(near, front), h * 0.66f, h))
    val foot = Offset(if (aside) w / 2f - 18f * s else w / 2f, h * 0.86f)          // room for the flag
    for ((k, x) in listOf(0.05f, 0.13f, 0.22f, 0.78f, 0.88f, 0.96f).withIndex()) {
        val at = Offset(x * w, h * (0.76f + k * 5 % 3 * 0.035f))
        when {
            'p' in land -> palm(at.x, at.y, (13f + k * 7 % 5) * s, k)
            't' in land -> tree(at.x, at.y, (4.6f + k * 5 % 3) * s, k)
            'c' in land -> cypress(at.x, at.y, (13f + k * 7 % 4) * s)
            'g' in land -> for (g in 0..2) dune(at.x + g * 2f * s, at.y + g * 2.4f * s, 5f * s, Color(0xFFD6DE8C), Color(0xFF9DB35A), k)
        }
    }
    if ('w' in land) {
        val river = Path().apply { moveTo(0f, h); lineTo(0f, h * 0.915f); quadraticTo(w * 0.3f, h * 0.89f, w * 0.52f, h * 0.925f); quadraticTo(w * 0.78f, h * 0.96f, w, h * 0.91f); lineTo(w, h); close() }
        drawPath(river, Color(0xFF3FA9C4))
        for (k in 0..4) drawLine(Color.White.copy(alpha = 0.55f), Offset(w * (0.08f + k * 0.21f) + sin(t + k) * s, h * (0.955f + k % 2 * 0.02f)), Offset(w * (0.13f + k * 0.21f) + sin(t + k) * s, h * (0.955f + k % 2 * 0.02f)), 0.5f * s, StrokeCap.Round)
    }
    mark(foot, s)                                          // a flag stands behind the walls, a light shines behind them
    city(id, foot, s, glow)
    garland(Offset(foot.x, foot.y + 1.2f * s), s, paths, lit)
    if (night) drawRect(Color(0xFF0A1438), alpha = 0.22f)
}

/** The Kaaba in the court of the mosque. */
private fun CitySite.makkah() {
    minaret(Pale, -19f, 7f, 31f, 4.4f, Gold); minaret(Pale, 19f, 7f, 31f, 4.4f, Gold)
    wall(Color(0xFFEFE3CB), -23f, 6f, 46f, 9f)
    arches(window, 11, -20f, 7f, 2.7f, 6f, 4f)
    oval(Color(0xFFD9CDB4), 0f, 2.6f, 46f, 13f); oval(Color(0xFFFBF8F0), 0f, 3.2f, 45f, 12.4f)
    for (k in 0 until 26) {                                 // those who walk around it
        val a = k * 0.2417f + 0.1f
        val r = 1f + k % 3 * 0.13f
        oval(if (k % 4 == 0) Color(0xFF8C8375) else Color(0xFFCFC4AE), cos(a) * 15.4f * r, 3f + sin(a) * 4.2f * r, 1.1f, 1.5f)
    }
    poly(Color(0xFF1F1A1C), -11f, 4.2f, 3f, 1.6f, 3f, 20f, -11f, 21.4f)
    poly(Color(0xFF383133), 3f, 1.6f, 12f, 5f, 12f, 21.6f, 3f, 20f)
    poly(Color(0xFF575050), -11f, 21.4f, -2f, 23.4f, 12f, 21.6f, 3f, 20f)
    poly(Gold, -11f, 16f, 3f, 14.3f, 3f, 16.7f, -11f, 18.2f)
    poly(Gold.down(0.25f), 3f, 14.3f, 12f, 16.8f, 12f, 18.8f, 3f, 16.7f)
    poly(Gold, -3.4f, 4.6f, 0.2f, 4f, 0.2f, 11f, -3.4f, 11.5f)
}

/** The Prophet's mosque among its palms. */
private fun CitySite.madinah() {
    palm(-22f, 1f, 15f); palm(22.5f, 1f, 14f, 1)
    minaret(Pale, -14.5f, 0f, 38f, 5f, Color(0xFFB9C2C4)); minaret(Pale, 14.5f, 0f, 38f, 5f, Color(0xFFB9C2C4))
    for (x in listOf(-7.4f, 0f, 7.4f)) dome(Color(0xFFD9BE86), x, 14f, 3.2f, 4.6f)
    wall(Color(0xFFEBCFB4), -18f, 0f, 36f, 14f)
    teeth(Pale, -18f, 14.6f, 36f, 18)
    arches(Color(0xFFB98A72), 5, -13f, 0f, 5.2f, 10.8f, 6.5f)
    arches(window, 5, -13f, 0f, 3.8f, 9.4f, 6.5f)
    palm(-19f, -2f, 11f, 1); palm(19.6f, -2f, 10f)
}

/** The Aqsa mosque: the grey dome, not the golden one of the Rock beside it. */
private fun CitySite.quds() {
    tree(-21f, 2f, 5f, 1); tree(21.5f, 2f, 4.6f)
    wall(Stone, -9f, 13f, 18f, 4f)
    dome(Lead, 0f, 17f, 7.6f, 10f)
    finial(0f, 27f)
    wall(Stone, -19f, 0f, 38f, 13f)
    poly(Stone.up(0.25f), -5f, 13f, 0f, 16.4f, 5f, 13f)
    arches(Stone.down(0.30f), 7, -15.6f, 0f, 4.4f, 9f, 5.2f)
    arches(window, 7, -15.6f, 0f, 3.2f, 7.8f, 5.2f)
    teeth(Stone.up(0.35f), -19f, 13.6f, 13.6f, 7); teeth(Stone.up(0.35f), 5.4f, 13.6f, 13.6f, 7)
    tree(-17f, -2f, 3.6f); tree(17.6f, -2.4f, 3.4f, 1); tree(23f, -1.4f, 2.8f)
}

/** The Umayyad mosque: its high gable between two arcades. */
private fun CitySite.dimashq() {
    wall(Stone, -20f, 0f, 6f, 27f); wall(Stone, -19f, 27f, 4f, 6f); poly(Lead, -19.4f, 33.6f, -17f, 40f, -14.6f, 33.6f)
    arches(window, 1, -17f, 19f, 2.2f, 5f, 0f)
    minaret(Stone, 18f, 0f, 35f, 4.2f)
    rect(Stone.down(0.1f), -5f, 15f, 10f, 6f); dome(Lead, 0f, 21f, 5.8f, 7.6f); finial(0f, 28.4f, 3f)
    wall(Stone, -14f, 0f, 30f, 10.6f)
    arches(window, 3, -11.6f, 0f, 2.8f, 7.6f, 3.6f); arches(window, 3, 7.4f, 0f, 2.8f, 7.6f, 3.6f)
    wall(Stone.up(0.16f), -7f, 0f, 12.6f, 16f)
    poly(Stone.up(0.3f), -7.8f, 16.4f, -0.7f, 21f, 6.4f, 16.4f)
    poly(Leaf.up(0.1f), -5.6f, 16.8f, -0.7f, 19.8f, 4.2f, 16.8f)
    arch(Stone.down(0.32f), -0.7f, 0f, 9.4f, 14.4f)
    arches(window, 3, -3.5f, 0f, 2.3f, 9f, 2.8f)
    tree(-22.6f, -1f, 3.6f); tree(22.6f, -1.4f, 4f, 1)
}

/** The round city: a ring of walls, a gate, the green dome of the palace in the middle. */
private fun CitySite.baghdad() {
    palm(-23f, 4f, 13f); palm(23f, 3f, 14f, 1)
    fun ring(front: Boolean, h: Float, c: Color) {
        val p = Path()
        val (from, to) = if (front) 180 to 360 else 0 to 180
        for (g in from..to step 6) Math.toRadians(g.toDouble()).let { a -> at(cos(a).toFloat() * 21f, 10f + sin(a).toFloat() * 8f) }.let { if (g == from) p.moveTo(it.x, it.y) else p.lineTo(it.x, it.y) }
        for (g in to downTo from step 6) Math.toRadians(g.toDouble()).let { a -> at(cos(a).toFloat() * 21f, 10f + h + sin(a).toFloat() * 8f) }.let { p.lineTo(it.x, it.y) }
        p.close()
        d.drawPath(p, Brush.horizontalGradient(listOf(c.up(0.25f), c, c.down(0.28f)), at(-21f, 0f).x, at(21f, 0f).x))
        for (g in from + 5 until to step 9) Math.toRadians(g.toDouble()).let { a -> rect(c.up(0.35f), cos(a).toFloat() * 21f - 0.7f, 10f + h + sin(a).toFloat() * 8f - 0.2f, 1.5f, 1.5f) }
    }
    ring(false, 6f, Brick.down(0.12f))
    oval(Color(0xFFE8CB8E), 0f, 10.4f, 40f, 15f)
    for ((x, y) in listOf(-13f to 11f, -8f to 7f, 12f to 12f, 9f to 7.4f, -12f to 7.6f, 14f to 8.6f)) { wall(Stone, x - 2.2f, y, 4.4f, 3.6f); arch(window, x, y, 1.3f, 2.2f) }
    wall(Stone, -6f, 9f, 12f, 9f); arches(window, 3, -3.6f, 9f, 2.2f, 6f, 3.6f)
    rect(Stone.down(0.12f), -4f, 18f, 8f, 2.4f); dome(Color(0xFF3E9C73), 0f, 20.4f, 5.4f, 8.4f); finial(0f, 28.4f, 3.2f)
    ring(true, 7f, Brick)
    wall(Brick.up(0.08f), -5f, 1f, 10f, 11.4f); teeth(Brick.up(0.35f), -5f, 13f, 10f, 5); arch(Brick.down(0.45f), 0f, 1f, 6.4f, 9f); arch(window, 0f, 1f, 4.4f, 7.4f)
}

/** Two minarets over a gate of the old wall. */
private fun CitySite.qahira() {
    for (x in listOf(-8.4f, 8.4f)) {
        minaret(Stone, x, 17f, 24f, 3.8f, Stone)
        finial(x, 41f, 2.6f)
    }
    wall(Color(0xFFE6CB98), -23f, 0f, 46f, 12f)
    for (k in 0..2) rect(Color(0xFFC98A5C).copy(alpha = 0.55f), -23f, 1.6f + k * 3.6f, 46f, 1.5f)
    teeth(Stone.up(0.35f), -23f, 12.6f, 46f, 20)
    dome(Stone, -18f, 12.6f, 3.6f, 6f)
    wall(Stone, -4f, 0f, 8f, 16f)
    for (x in listOf(-8.4f, 8.4f)) {
        d.drawRoundRect(Brush.horizontalGradient(listOf(Stone.up(0.4f), Stone, Stone.down(0.34f)), at(x - 5f, 0f).x, at(x + 5f, 0f).x), at(x - 5f, 18f), Size(10f * s, 18f * s), CornerRadius(2.4f * s))
        for (k in 0..3) rect(Color(0xFFC98A5C).copy(alpha = 0.45f), x - 4.9f, 2f + k * 4f, 9.8f, 1.5f)
        teeth(Stone.up(0.4f), x - 4.6f, 17.8f, 9.2f, 4)
        arch(window, x, 9.6f, 2f, 4f)
    }
    arch(Stone.down(0.45f), 0f, 0f, 6.4f, 12.4f); arch(window, 0f, 0f, 4.6f, 10.4f)
    palm(-22f, -2f, 11f, 1); palm(22.4f, -2f, 12f)
}

/** The mud-brick quarter of at-Turayf, with its pointed teeth and three-cornered openings. */
private fun CitySite.diriyah() {
    palm(-22f, 3f, 14f); palm(22f, 2f, 15f, 1)
    fun block(x: Float, w: Float, h: Float, c: Color) {
        wall(c, x, 0f, w, h); teeth(c.up(0.4f), x, h + 0.6f, w, (w / 2.2f).toInt(), sharp = true)
    }
    fun eyes(x: Float, y: Float, n: Int, gap: Float) = repeat(n) { poly(window, x + it * gap - 0.9f, y, x + it * gap, y + 1.9f, x + it * gap + 0.9f, y) }
    block(-13f, 9f, 28f, Mud.up(0.08f)); eyes(-10.6f, 21f, 2, 3.8f); eyes(-10.6f, 15f, 2, 3.8f)
    block(5f, 13f, 21f, Mud.down(0.08f)); eyes(7.6f, 15.6f, 3, 3.6f); eyes(7.6f, 10f, 3, 3.6f)
    block(-20f, 11f, 13f, Mud); eyes(-17.6f, 7.4f, 3, 2.9f)
    block(-7f, 14f, 16f, Mud.up(0.14f)); eyes(-4.4f, 11f, 4, 2.9f)
    arch(Mud.down(0.45f), 0f, 0f, 5.6f, 8.4f); rect(Color(0xFF7A4E2C), -2f, 0f, 4f, 5.6f); d.drawLine(Gold, at(0f, 0f), at(0f, 5.6f), 0.4f * s)
    palm(-18f, -2.4f, 10f, 1); palm(17.4f, -2.4f, 11f)
}

/** The Mount of Sinai: granite heights, the path that climbs them, and the light seen on its side. */
private fun CitySite.sinai() {
    val rock = Color(0xFFB9836A)
    fun peak(l: Float, x: Float, r: Float, h: Float, c: Color) {
        poly(c.up(0.12f), l, 0f, l + (x - l) * 0.42f, h * 0.5f, l + (x - l) * 0.62f, h * 0.56f, x, h, x + (r - x) * 0.12f, h * 0.62f, x + (r - x) * 0.05f, h * 0.3f, x + (r - x) * 0.2f, 0f)
        poly(c.down(0.36f), x, h, x + (r - x) * 0.34f, h * 0.68f, x + (r - x) * 0.46f, h * 0.7f, r, 0f, x + (r - x) * 0.2f, 0f, x + (r - x) * 0.05f, h * 0.3f, x + (r - x) * 0.12f, h * 0.62f)
    }
    peak(-24f, -13f, 0f, 24f, rock.down(0.12f)); peak(2f, 15f, 24f, 27f, rock.down(0.06f)); peak(-19f, 0f, 19f, 34f, rock)
    val way = listOf(-7f to 0f, 3f to 5f, -6f to 10.4f, 2f to 15.6f, -4f to 20.4f, 0.4f to 25f)
    for ((a, b) in way.zip(way.drop(1))) d.drawLine(Pale.copy(alpha = 0.8f), at(a.first, a.second), at(b.first, b.second), 0.7f * s, StrokeCap.Round)
    val fire = at(-6.4f, 12.6f)
    d.drawCircle(Brush.radialGradient(listOf(WindowLit.copy(alpha = 0.35f + 0.6f * glow), WindowLit.copy(alpha = 0f)), fire, 9f * s), 9f * s, fire)
    d.drawCircle(Color(0xFFFFF2C4), 1.5f * s, fire)
    tree(-19f, -1.6f, 3f); tree(20f, -2f, 3.2f, 1); palm(12f, -2.4f, 8f)
}

/** Basra: its first mosque of brick and reeds, the date groves and the water of the Shatt. */
private fun CitySite.basra() {
    for ((x, h) in listOf(-22f to 17f, -16f to 14f, 17f to 16f, 23f to 19f)) palm(x, 3f, h, h.toInt())
    val c = Brick.up(0.14f)
    wall(c, 8.4f, 0f, 6.4f, 27f); rect(Pale, 7.8f, 26.6f, 7.6f, 1.2f); wall(c, 9.4f, 27.8f, 4.4f, 6f); dome(Pale, 11.6f, 34.4f, 2.2f, 3.6f)
    for (k in 0..2) arch(window, 11.6f, 6f + k * 7f, 1.8f, 4f)
    wall(Mud.up(0.16f), -18f, 0f, 26.4f, 12f)
    repeat(14) { d.drawLine(if (it % 2 == 0) Leaf.down(0.1f) else Color(0xFF9DAF5A), at(-18.4f + it * 2.06f, 12.4f), at(-17.4f + it * 2.06f, 15.4f), 1.1f * s, StrokeCap.Round) }
    arches(Mud.down(0.4f), 5, -15.4f, 0f, 3.8f, 8.8f, 4.9f); arches(window, 5, -15.4f, 0f, 2.6f, 7.2f, 4.9f)
    oval(Color(0xFF3FA9C4), 0f, -2.6f, 46f, 5f)
    poly(Color(0xFF7A4E2C), -12f, -1.6f, -2f, -1.6f, -4f, -4f, -10f, -4f); poly(Pale, -7f, -1f, -7f, 6f, -2.4f, 0f)
    palm(-23f, -1.4f, 11f, 1); palm(20f, -1.6f, 12f)
}

/** The tall mud minaret of Unayzah in the middle of its palms. */
private fun CitySite.unayzah() {
    for ((x, h) in listOf(-22f to 15f, -15f to 13f, 16f to 14f, 23f to 16f)) palm(x, 4f, h, h.toInt())
    val c = Mud.up(0.10f)
    val p = Path().apply { at(2.6f, 0f).let { moveTo(it.x, it.y) }; at(5f, 34f).let { lineTo(it.x, it.y) }; at(9f, 34f).let { lineTo(it.x, it.y) }; at(11.4f, 0f).let { lineTo(it.x, it.y) }; close() }
    d.drawPath(p, Brush.horizontalGradient(listOf(c.up(0.35f), c, c.down(0.34f)), at(2.6f, 0f).x, at(11.4f, 0f).x))
    for ((y, w) in listOf(13f to 7.4f, 22f to 6.1f, 30f to 5f)) rect(Pale, 7f - w / 2, y, w, 1.1f)
    teeth(Pale, 4.6f, 34f, 4.8f, 3, sharp = true); dome(Pale, 7f, 34.6f, 1.6f, 3.4f)
    arch(window, 7f, 24.6f, 1.6f, 3.6f); arch(window, 7f, 16f, 1.8f, 4f)
    wall(Mud, -20f, 0f, 23f, 10.6f); teeth(Pale, -20f, 11.2f, 23f, 11, sharp = true)
    arches(Mud.down(0.38f), 5, -17.2f, 0f, 3.6f, 7.8f, 4.3f); arches(window, 5, -17.2f, 0f, 2.6f, 6.8f, 4.3f)
    palm(-23f, -2f, 11f, 1); palm(17f, -2.4f, 12f); palm(22.6f, -1f, 10f, 1)
}

/** The tower houses of Yemen, white around every window, over green terraces. */
private fun CitySite.yaman() {
    for ((k, c) in listOf(Color(0xFF6FA84B), Color(0xFF89BE5B)).withIndex()) oval(c, 0f, 1f - k, 48f - k * 6f, 9f - k * 2f)
    fun tower(x: Float, w: Float, h: Float, c: Color, n: Int) {
        wall(c, x, 0f, w, h)
        teeth(Pale, x, h + 0.6f, w, n + 1)
        var y = 7f
        while (y < h - 3f) {
            rect(Pale, x, y - 1.4f, w, 0.8f)
            repeat(n) { val at = x + w * (it + 0.5f) / n; arch(Pale, at, y, 2.6f, 4.2f); arch(window, at, y + 0.2f, 1.6f, 3.2f) }
            y += 6.4f
        }
        arch(Ink.up(0.1f), x + w / 2, 0f, 2.6f, 4.4f)
    }
    tower(-20f, 11f, 23f, Color(0xFFB0744A), 2)
    tower(9f, 11.4f, 27.4f, Color(0xFFA96C45), 2)
    tower(-7.4f, 14f, 34.4f, Color(0xFFBF8255), 3)
    tree(-22.4f, -1.6f, 3.6f); tree(21.6f, -2f, 3.8f, 1)
}

/** The great minaret of Bukhara beside a tiled gate and a turquoise dome. */
private fun CitySite.bukhara() {
    rect(Brick, -4f, 10f, 12f, 6f); dome(Turquoise, 2f, 16f, 6.6f, 9.6f); finial(2f, 25.4f, 3f)
    wall(Brick.up(0.1f), -21f, 0f, 17f, 22f)
    rect(Turquoise, -19.4f, 2f, 13.8f, 18.4f); arch(Brick.down(0.42f), -12.5f, 0f, 9.6f, 17f); arch(window, -12.5f, 0f, 5f, 9f)
    wall(Brick, -4f, 0f, 27f, 10f); arches(Brick.down(0.34f), 5, -1f, 0f, 3.2f, 7.4f, 4.2f); arches(window, 5, -1f, 0f, 2.2f, 6.2f, 4.2f)
    val c = Color(0xFFD9A76C)
    val p = Path().apply { at(12f, 0f).let { moveTo(it.x, it.y) }; at(13.6f, 32f).let { lineTo(it.x, it.y) }; at(18.4f, 32f).let { lineTo(it.x, it.y) }; at(20f, 0f).let { lineTo(it.x, it.y) }; close() }
    d.drawPath(p, Brush.horizontalGradient(listOf(c.up(0.4f), c, c.down(0.36f)), at(12f, 0f).x, at(20f, 0f).x))
    for (k in 0..6) { val y = 4f + k * 4f; val w = 7.7f - y * 0.1f; rect(if (k == 5) Turquoise else c.down(0.30f), 16f - w / 2, y, w, 1.2f) }
    rect(c.up(0.2f), 12.8f, 32f, 6.4f, 1.4f); rect(c, 13.4f, 33.4f, 5.2f, 4f); arches(window, 3, 14.4f, 33.6f, 1.1f, 3f, 1.6f); poly(c.down(0.2f), 12.8f, 37.4f, 16f, 41f, 19.2f, 37.4f)
}

/** A caravanserai of the Khurasan road, the turquoise of Naysabur on its gate. */
private fun CitySite.naysabur() {
    dome(Turquoise, 11.6f, 12f, 4.6f, 7.4f); dome(Turquoise, -11.6f, 12f, 4.6f, 7.4f)
    wall(Brick.up(0.16f), -20f, 0f, 40f, 12f); teeth(Brick.up(0.45f), -20f, 12.6f, 40f, 18)
    arches(Brick.down(0.30f), 2, -14.6f, 1f, 4.4f, 9f, 5.2f); arches(Brick.down(0.30f), 2, 9.4f, 1f, 4.4f, 9f, 5.2f)
    arches(window, 2, -14.6f, 1f, 2.8f, 6.4f, 5.2f); arches(window, 2, 9.4f, 1f, 2.8f, 6.4f, 5.2f)
    for (x in listOf(-20.6f, 20.6f)) {
        d.drawRoundRect(Brush.horizontalGradient(listOf(Brick.up(0.45f), Brick, Brick.down(0.34f)), at(x - 3.4f, 0f).x, at(x + 3.4f, 0f).x), at(x - 3.4f, 15f), Size(6.8f * s, 15f * s), CornerRadius(1.6f * s))
        teeth(Brick.up(0.45f), x - 3.2f, 15f, 6.4f, 3)
    }
    wall(Brick.up(0.22f), -8f, 0f, 16f, 22f)
    rect(Turquoise, -6.8f, 1.6f, 13.6f, 19.2f)
    for (k in 0..4) { rect(Pale.copy(alpha = 0.75f), -6.2f + k * 2.8f, 18.4f, 1.2f, 1.2f) }
    arch(Brick.down(0.45f), 0f, 0f, 9.6f, 16.6f); arch(window, 0f, 0f, 5f, 9.4f)
}

/** The fortress of Tirmidh above the great river. */
private fun CitySite.tirmidh() {
    rect(Stone.down(0.05f), -3.6f, 16f, 9f, 5f); dome(Color(0xFF4C8FB4), 1f, 21f, 5f, 8f); finial(1f, 28.6f, 3f)
    minaret(Brick.up(0.2f), -11f, 13f, 22f, 3.4f, Color(0xFF4C8FB4))
    wall(Brick, -20f, 4f, 40f, 12f); teeth(Brick.up(0.42f), -20f, 16.6f, 40f, 17)
    for (x in listOf(-19f, -7f, 7f, 19f)) {
        d.drawRoundRect(Brush.horizontalGradient(listOf(Brick.up(0.45f), Brick, Brick.down(0.34f)), at(x - 3f, 0f).x, at(x + 3f, 0f).x), at(x - 3f, 18.4f), Size(6f * s, 15f * s), CornerRadius(1.8f * s))
        teeth(Brick.up(0.45f), x - 2.8f, 18.4f, 5.6f, 3); arch(window, x, 10.6f, 1.6f, 3.6f)
    }
    arch(Brick.down(0.45f), 0f, 4f, 5.4f, 9f); arch(window, 0f, 4f, 3.6f, 7.2f)
    oval(Color(0xFF7FCF9A), 0f, 2.6f, 48f, 9f); oval(Color(0xFF3FA9C4), 0f, 0.6f, 46f, 8f)
    for ((x, y) in listOf(-14f to 1.6f, 13f to 0f, -4f to -1.4f)) d.drawLine(Color.White.copy(alpha = 0.7f), at(x - 2.4f, y), at(x + 2.4f, y), 0.5f * s, StrokeCap.Round)
    poly(Color(0xFF7A4E2C), 4f, 1.2f, 14f, 1.2f, 12.2f, -1.4f, 6f, -1.4f); poly(Pale, 8.8f, 2f, 8.8f, 10f, 14f, 3f); d.drawLine(Color(0xFF7A4E2C), at(8.6f, 1f), at(8.6f, 10.6f), 0.5f * s)
}

/** A windmill of Sijistan, land of the wind: its sails turn around an upright mast, over a field of wheat. */
private fun CitySite.sijistan() {
    val wood = Color(0xFF7A4E2C)
    fun mill(x: Float, y: Float, k: Float, turn: Float) {
        wall(Mud.up(0.12f), x - 9f * k, y, 18f * k, 13f * k); teeth(Mud.up(0.5f), x - 9f * k, y + 13.6f * k, 18f * k, 7)
        arch(Mud.down(0.45f), x, y, 5f * k, 8f * k); arch(window, x, y, 3.4f * k, 6.4f * k)
        val foot = y + 16f * k
        d.drawLine(wood, at(x, y + 13f * k), at(x, y + 39f * k), 1.1f * k * s, StrokeCap.Round)
        val sails = List(6) { turn + it * 1.0472f }.sortedByDescending { sin(it) }         // the far ones first
        for (a in sails) {
            val (cx, cy) = x + cos(a) * 9.4f * k to foot + sin(a) * 1.9f * k
            val near = (1f - sin(a)) / 2f
            for (h in listOf(1f, 19f)) d.drawLine(wood, at(x, foot + h * k), at(cx, cy + h * k), 0.6f * k * s)
            val w = (1.5f + 2.6f * kotlin.math.abs(sin(a))) * k
            poly(lerp(Color(0xFFCBAE84), Color(0xFFFFF6E2), near), cx - w, cy + 0.4f * k, cx + w, cy + 0.4f * k, cx + w * 0.92f, cy + 19.6f * k, cx - w * 0.92f, cy + 19.6f * k)
            d.drawLine(wood, at(cx - w, cy + 0.4f * k), at(cx - w * 0.92f, cy + 19.6f * k), 0.5f * k * s)
        }
    }
    mill(14.4f, 4f, 0.66f, 0.2f)
    mill(-7f, 0f, 0.98f, 0.7f)
    oval(Color(0xFFE2B443), 0f, -0.4f, 48f, 7.4f)
    for (k in 0 until 23) { val x = -22f + k * 2f; val y = -2.4f + k % 3 * 1.1f; d.drawLine(Color(0xFFB98A2C), at(x, y), at(x + 0.4f, y + 3.4f), 0.4f * s); oval(Color(0xFFF7D978), x + 0.5f, y + 3.9f, 1f, 2.4f) }
}

/** A tiled gate among the cypresses of Shiraz. */
private fun CitySite.shiraz() {
    cypress(-22f, 2f, 27f); cypress(22f, 2f, 27f)
    wall(Stone, -19f, 0f, 38f, 13f)
    for (y in listOf(1f, 7.2f)) { arches(Color(0xFFD98A93), 2, -15.6f, y, 3.8f, 5f, 4.8f); arches(Color(0xFFD98A93), 2, 10.8f, y, 3.8f, 5f, 4.8f); arches(window, 2, -15.6f, y, 2.4f, 3.8f, 4.8f); arches(window, 2, 10.8f, y, 2.4f, 3.8f, 4.8f) }
    wall(Stone.up(0.1f), -8.4f, 0f, 16.8f, 24f)
    rect(Color(0xFF3E7FB1), -7.2f, 1f, 14.4f, 21.6f); rect(Color(0xFFE7A3A8), -6.2f, 1f, 12.4f, 20.4f)
    arch(Color(0xFF3E7FB1), 0f, 0f, 11f, 18.6f); arch(Stone.down(0.42f), 0f, 0f, 9.4f, 17f); arch(window, 0f, 0f, 4.6f, 9f)
    for (x in listOf(-7.4f, 7.4f)) { rect(Stone, x - 1f, 24f, 2f, 5f); dome(Color(0xFF3E7FB1), x, 29f, 1.6f, 3.4f) }
    cypress(-13.4f, -1.4f, 15f); cypress(13.4f, -1.4f, 15f)
    oval(Pale, 0f, -0.6f, 19f, 4.6f); oval(Color(0xFF4DB6C6), 0f, -0.6f, 16.6f, 3.4f)
}

/** The three-storeyed minaret of the great mosque of al-Qayrawan. */
private fun CitySite.qayrawan() {
    val c = Color(0xFFE9CB96)
    dome(c, -15f, 10f, 4.2f, 6.4f); dome(c, 15f, 10f, 4.2f, 6.4f)
    wall(c.down(0.05f), -23f, 0f, 46f, 10f); teeth(c.up(0.45f), -23f, 10.6f, 46f, 20)
    arches(c.down(0.35f), 3, -19.4f, 0f, 4f, 7.6f, 4.8f); arches(c.down(0.35f), 3, 9.8f, 0f, 4f, 7.6f, 4.8f)
    arches(window, 3, -19.4f, 0f, 2.8f, 6.4f, 4.8f); arches(window, 3, 9.8f, 0f, 2.8f, 6.4f, 4.8f)
    wall(c, -7.6f, 0f, 15.2f, 21f); teeth(c.up(0.5f), -7.6f, 21.6f, 15.2f, 6)
    wall(c.up(0.06f), -5.4f, 21f, 10.8f, 8f); teeth(c.up(0.5f), -5.4f, 29.6f, 10.8f, 5)
    wall(c.up(0.1f), -3.4f, 29f, 6.8f, 5f); dome(c.up(0.2f), 0f, 34.4f, 3f, 4.4f); finial(0f, 38.4f, 2.8f)
    for (y in listOf(7.6f, 13f)) arch(window, 0f, y, 2.4f, 4f)
    arch(window, -2.4f, 22.4f, 2f, 4.4f); arch(window, 2.4f, 22.4f, 2f, 4.4f); arch(window, 0f, 30f, 1.8f, 3.2f)
    arch(c.down(0.45f), 0f, 0f, 4f, 6.4f)
}

/** The green roofs of al-Qarawiyyin and the awnings of the markets around it. */
private fun CitySite.fas() {
    wall(Pale, 8f, 0f, 8f, 29f); teeth(Pale.up(0.5f), 8f, 29.6f, 8f, 4); wall(Pale, 9.8f, 29f, 4.4f, 4.6f); poly(Leaf, 9f, 34.2f, 12f, 38f, 15f, 34.2f); finial(12f, 37.6f, 2.6f)
    rect(Leaf, 8f, 24f, 8f, 2.4f); arch(window, 12f, 16f, 2.4f, 5f)
    fun roof(x: Float, y: Float, w: Float, h: Float) {
        poly(Leaf, x - w / 2, y, x - w * 0.16f, y + h, x + w * 0.16f, y + h, x + w / 2, y); poly(Leaf.down(0.35f), x + w * 0.10f, y, x + w * 0.16f, y + h, x + w / 2, y)
        for (k in 1..4) d.drawLine(Leaf.up(0.4f), at(x - w * 0.42f + k * w * 0.13f, y + 0.4f), at(x - w * 0.15f + k * w * 0.05f, y + h), 0.35f * s)
    }
    wall(Pale, -20f, 0f, 28f, 12f); roof(-14f, 12.4f, 15f, 6f); roof(-1f, 12.4f, 16f, 7f)
    arches(Color(0xFFD9C39B), 4, -16.6f, 2.6f, 5f, 8.6f, 6.6f); arches(window, 4, -16.6f, 2.6f, 3.6f, 7.2f, 6.6f)
    for ((k, c) in listOf(Color(0xFFD0573B), Color(0xFFE9A93C), Color(0xFF3F86B0), Color(0xFFD0573B)).withIndex()) {
        val x = -21.4f + k * 11f
        rect(Color(0xFF7A4E2C), x + 0.6f, -1f, 0.6f, 5f); rect(Color(0xFF7A4E2C), x + 8.4f, -1f, 0.6f, 5f)
        poly(c, x + 1.4f, 7f, x + 8.4f, 7f, x + 9.8f, 3.6f, x, 3.6f)
        for (l in 0..2) poly(Pale, x + 2.4f + l * 2.4f, 7f, x + 3.4f + l * 2.4f, 7f, x + 3f + l * 3f, 3.6f, x + 1.5f + l * 3f, 3.6f)
        oval(listOf(Color(0xFFF0B13C), Color(0xFFB4472F), Color(0xFF7DA84A), Color(0xFFE8D9B0))[k], x + 4.8f, 0f, 5.4f, 2.6f)
    }
}

/** The red and white arches of the mosque of Qurtuba. */
private fun CitySite.qurtuba() {
    tree(-22f, 2f, 5f); tree(22f, 2f, 5f, 1)
    wall(Stone, -18.6f, 0f, 37.2f, 30f); teeth(Stone.up(0.4f), -18.6f, 30.6f, 37.2f, 12, sharp = true)
    val red = Color(0xFFC4512F)
    for (k in 0..2) {
        val x = -11.4f + k * 11.4f
        arch(lerp(Color(0xFF7A4C33), WindowLit, glow * 0.85f), x, 0f, 9f, 24f)
        for (y in listOf(20f, 12.4f)) {
            val o = at(x, y); val r = 4.6f * s
            for (g in 0..8) d.drawArc(if (g % 2 == 0) red else Pale, 170f + g * 22.2f, 22.8f, false, Offset(o.x - r, o.y - r), Size(2 * r, 2 * r), style = Stroke(2.5f * s))
        }
    }
    for (k in 0..3) { val x = -17.1f + k * 11.4f; rect(Color(0xFFB7A79A), x - 1f, 0f, 2f, 11f); rect(Pale, x - 1.7f, 10.6f, 3.4f, 1.8f); rect(Pale.down(0.1f), x - 1.6f, 0f, 3.2f, 1.2f) }
    for ((x, n) in listOf(-20.6f to 1, 20.8f to 0)) { tree(x, -2f, 3.8f, n); for (k in 0..2) oval(Color(0xFFF08A2C), x - 1.6f + k * 1.6f, 1.4f + k % 2 * 1.4f, 1.1f, 1.1f) }
}
