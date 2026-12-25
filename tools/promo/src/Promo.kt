package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Grade
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Awt
import androidx.compose.ui.graphics.drawscope.Stroke
import java.awt.BasicStroke
import java.awt.GradientPaint
import java.awt.Graphics2D
import java.awt.LinearGradientPaint
import java.awt.RadialGradientPaint
import java.awt.geom.*
import java.awt.image.BufferedImage
import java.awt.image.DataBufferInt
import java.io.File
import kotlin.math.*

/** The promo of version 1.1.35: one journey over the app's own map, from a morning to the next sunrise. */
internal object Promo {
    private fun S(id: String) = script[id]!!
    private val END = S("end").s
    private val spot get() = citySpots
    private fun p(id: String) = spot[id]!!

    // ---------------------------------------------------------------- the hours of the day
    private val day = Light(Color(0xFF164398), Color(0xFF62AEDD), Color(0xFFFFEBCB), Color(0xFFFFFFFF), 0f, Color(0xFFFFFFFF))
    private val gold = Light(Color(0xFF17327F), Color(0xFFD97B5F), Color(0xFFFFD58E), Color(0xFFFFDDB4), 0.10f, Color(0xFFFFEBCF))
    private val dusk = Light(Color(0xFF0E1C55), Color(0xFF6A4A86), Color(0xFFE79A6C), Color(0xFFFFCFA6), 0.52f, Color(0xFFC79FB0))
    private val night = Light(Color(0xFF050B26), Color(0xFF10204F), Color(0xFF2B4687), Color(0xFFFFFFFF), 1f, Color(0xFF5C76B4))
    private val dawn = Light(Color(0xFF122B74), Color(0xFFC46A6C), Color(0xFFFFCB86), Color(0xFFFFD9B8), 0.30f, Color(0xFFF2C6B4))
    private val violet = Light(Color(0xFF0A1648), Color(0xFF5A4790), Color(0xFFD98C86), Color(0xFFFFD0C0), 0.62f, Color(0xFFB79CC4))
    private val sunrise = Light(Color(0xFF14398F), Color(0xFFE99468), Color(0xFFFFE7AE), Color(0xFFFFEBD0), 0.04f, Color(0xFFFFF3DD))
    private val morning = Light(Color(0xFF123A94), Color(0xFF3E86CF), Color(0xFFFFE9BE), Color(0xFFFFFAF0), 0f, Color(0xFFFFFFFF))
    private val hours = listOf(
        0f to day, S("city2").e - 0.2f to day, S("lamp").s + 1.0f to gold, S("lamp").e + 0.2f to dusk, S("flag").e to dusk, S("round").s + 0.5f to night,
        S("free").e - 0.7f to night, S("free").e + 0.35f to violet, S("hadith").s + 1.1f to dawn, S("hadith").w[12] to sunrise, S("hadith").e to sunrise, S("cta1").s + 0.6f to morning, 99f to morning,
    )
    private fun light(t: Float): Light { val i = hours.indexOfLast { it.first <= t }.coerceIn(0, hours.size - 2); return lerp(hours[i].second, hours[i + 1].second, ramp(t, hours[i].first, hours[i + 1].first)) }

    // ---------------------------------------------------------------- the phone and the map in it
    private val UNIT = 2220f / MAP_H                                     // pixels of the screenshot a map unit
    private val PX = UNIT * SCREEN / 1176f                              // pixels of the phone's screen a map unit
    private const val BIG = 2.7f
    private val tA = S("hook").e + 0.12f; private val tB = tA + 0.62f; private val tC = S("name").e + 0.02f; private val tD = tC + 0.55f
    private fun shut(t: Float) = if (t < (tB + tC) / 2) ramp(t, tA, tB) else 1f - ramp(t, tC, tD)          // 0: the world fills the frame, 1: it is in the phone
    private const val Y1 = 700f
    private fun phoneScale(s: Float, t: Float = 0f) = exp(mix(ln(BIG), 0f, s)) * (1f + 0.045f * s * clamp((t - tB) / (tC - tB)))
    private fun mapY(s: Float) = mix(250f, (960f - Y1 - BAND) / PX, s)
    private fun phoneTop(s: Float, t: Float) = 960f - phoneScale(s, t) * (BAND + PX * mapY(s))
    private fun above(s: Float, t: Float = 0f) = Cam(p("sira").x, mapY(s), FOCAL / (PX * phoneScale(s, t)), 0f, (PI / 2).toFloat())

    private fun deg(d: Float) = Math.toRadians(d.toDouble()).toFloat()
    private fun cam(x: Float, y: Float, z: Float, h: Float, q: Float) = Cam(x, y, z, deg(h), deg(q))
    private fun at(id: String, z: Float, d: Float, h: Float, q: Float, dx: Float = 0f) = p(id).let { look(it.x + dx, it.y, z, d, h, q) }
    /** Over the roofs between two cities. */
    private fun hop(a: Cam, b: Cam, k: Float, z: Float, q: Float) = Cam(mix(a.x, b.x, k), mix(a.y, b.y, k), z, mix(a.head, b.head, k), deg(q))

    private val b0 = at("hadith", 30f, 215f, -128f, 16f); private val b1 = at("hadith", 29f, 126f, -128f, 15f)
    private val s0 = at("tajwid", 29f, 172f, -121f, 15f); private val s1 = at("tajwid", 28f, 122f, -117f, 15f)
    private val m0 = at("sira", 31f, 178f, -103f, 15f); private val m1 = at("sira", 31f, 128f, -98f, 15f)
    private val c0 = at("quran", 21f, 172f, -72f, 13f); private val c1 = at("quran", 24f, 140f, -68f, 13f); private val f0 = at("quran", 55f, 205f, -64f, 8f, 1.5f); private val f1 = at("quran", 55f, 194f, -61f, 8f, 1.5f)
    private val c2 = S("city2"); private val la = S("lamp"); private val fl = S("flag")
    private val flight = Flight(
        0f to cam(-92f, 124f, 54f, 92f, 14f), 1.9f to cam(42f, 131f, 47f, 86f, 15f), 2.65f to cam(205f, 178f, 125f, 62f, 38f), tA to above(0f), tB to above(1f), tC to above(1f), tD to above(0f),
        (tD + c2.s) / 2 + 0.1f to cam(1000f, 80f, 270f, -100f, 58f), c2.s + 0.05f to b0, c2.w[3] - 0.10f to b1, c2.w[3] + 0.26f to hop(b1, s0, 0.5f, 92f, 24f), c2.w[4] + 0.42f to s0, c2.w[6] + 0.12f to s1,
        c2.w[6] + 0.50f to hop(s1, m0, 0.5f, 92f, 22f), c2.w[7] + 0.20f to m0, c2.e - 0.05f to m1, c2.e + 0.40f to hop(m1, c0, 0.5f, 96f, 22f), la.w[1] + 0.25f to c0, la.e + 0.05f to c1, fl.w[2] to f0, fl.e + 0.25f to f1,
        S("round").s + 0.7f to cam(430f, 330f, 210f, -20f, 27f), S("voice").s to cam(560f, 380f, 215f, 10f, 27f), S("find").s to cam(610f, 385f, 215f, 22f, 27f), S("book").e to cam(690f, 370f, 210f, 40f, 26f),
        S("free").s + 0.5f to cam(300f, 262f, 74f, 66f, 9f), S("free").e to cam(338f, 246f, 68f, 71f, 8f), S("hadith").s + 1.3f to cam(398f, 224f, 62f, 81f, -5.2f), S("hadith").e to cam(640f, 197f, 62f, 82f, -5.4f),
        S("cta1").s + 1.1f to cam(684f, 178f, 59f, 78f, -14.2f), END + 0.5f to cam(706f, 172f, 58f, 77f, -14.3f),
    )
    private val sunAt = deg(82f)

    // ---------------------------------------------------------------- the world
    private val land by lazy { Land(File("/home/claude/promo/ground.raw")) }
    private val sights by lazy { sightList.filter { it.kind != 'w' && it.kind != 'g' && it.kind != 'b' }.map { s -> Stand(s.x, s.y, 0f, 1f, s.s * 4f) { sight(s.kind, 0f, 0f, s.s, s.n) } } }
    private val clear by lazy { sights.filter { s -> way.none { hypot(it.x - s.x, (it.y - s.y) * 1.0f) < 13f + s.reach * 0.55f } } }
    private val clouds = listOf(
        floatArrayOf(28f, 96f, 58f, 15f), floatArrayOf(20f, 168f, 74f, 19f), floatArrayOf(118f, 84f, 86f, 16f), floatArrayOf(150f, 190f, 92f, 20f), floatArrayOf(232f, 118f, 80f, 17f), floatArrayOf(300f, 240f, 90f, 21f),
        floatArrayOf(330f, 90f, 95f, 18f), floatArrayOf(430f, 270f, 92f, 19f), floatArrayOf(470f, 60f, 100f, 21f), floatArrayOf(600f, 95f, 96f, 18f), floatArrayOf(640f, 340f, 90f, 20f), floatArrayOf(720f, 250f, 98f, 17f),
        floatArrayOf(740f, 80f, 92f, 20f), floatArrayOf(850f, 330f, 90f, 21f), floatArrayOf(880f, 160f, 100f, 16f), floatArrayOf(1000f, 210f, 88f, 20f), floatArrayOf(1010f, 40f, 84f, 18f), floatArrayOf(560f, 440f, 80f, 20f),
        floatArrayOf(-40f, 60f, 40f, 24f), floatArrayOf(-46f, 190f, 34f, 26f), floatArrayOf(1090f, 120f, 40f, 26f),
    )
    private val glowInk = Color(0xFFFF9F3A)

    private fun things(t: Float, l: Light): List<Stand> {
        val out = ArrayList<Stand>(if (t > S("free").s - 0.4f) clear else sights)
        val lit = clamp(l.night * 1.5f - 0.25f)
        val lamps = 14 * ramp(t, la.w[2], la.e + 0.1f)
        val up = outCubic((t - fl.w[2] + 0.1f) / 0.9f)
        val feast = ramp(t, S("hadith").e + 0.05f, S("cta1").s + 0.9f)
        for ((k, e) in spot.entries.withIndex()) { val (id, q) = e
            val holy = id in listOf("hajj", "sira", "tahara")
            val cairo = id == "quran" && t > c2.e && t < S("round").s + 0.8f
            val g = if (cairo) max(lamps / 14f, lit) else lit
            val shine: Awt.() -> Unit = {
                if (g > 0f) { val r = 40f; drawCircle(Brush.radialGradient(listOf(glowInk.copy(alpha = 0.42f * g * max(l.night, 0.4f)), glowInk.copy(alpha = 0f)), Offset(0f, -12f), r), r, Offset(0f, -12f)) }
                if (holy) radiance(Offset(0f, 0f), 1f, t, 0.8f)
            }
            if (cairo) out += Stand(q.x, q.y + 0.1f, 0f, 0.40f, 90f, glow = shine) {
                if (t > fl.s) { val name = measure("اسمك هنا", Type.head.deriveFont(9.6f), Color.White); val h = 80f; val m = h * outCubic((t - fl.s) / 0.55f); val wood = h * 0.032f
                    drawLine(Color(0xFF6E4726), Offset(-29f, 0f), Offset(-29f, -m), wood, androidx.compose.ui.graphics.StrokeCap.Round); drawLine(Color(0xFFC99A62), Offset(-29f - wood * 0.2f, 0f), Offset(-29f - wood * 0.2f, -m), wood * 0.35f, androidx.compose.ui.graphics.StrokeCap.Round); drawCircle(Color(0xFFE3B64C), wood * 1.15f, Offset(-29f, -m))
                    if (up > 0f) { val was = Grade.fade; val keepM = Grade.m.clone(); grade(l, 0.06f, 0f, Grade.m); Grade.fade = was * clamp(up * 7f); flag(Offset(-29f, 0f), h, Cloths[0], name, 1f, clamp(up), t); Grade.fade = was; keepM.copyInto(Grade.m) } }
                city(id, Offset(0f, 0f), 1f, g); garland(Offset(0f, 2.2f), 1f, 14, floor(lamps + 0.02f).toInt())
            } else out += Stand(q.x, q.y, 0f, 0.45f, 40f, glow = shine) {
                if (!holy && feast > 0f) { val was = Grade.fade; Grade.fade = was * clamp(feast * 2.5f); flag(Offset(-22f, 0f), 56f, Cloths[k % 5], if (id == "iman") measure("اسمك هنا", Type.head.deriveFont(7.4f), Color.White) else null, 1f, 0.35f + 0.65f * outCubic(feast * 1.5f - k % 4 * 0.12f), t + k); Grade.fade = was }
                city(id, Offset(0f, 0f), 1f, g)
            }
        }
        for ((i, c) in clouds.withIndex()) out += Stand(c[0] + t * (1.2f + i % 3 * 0.6f), c[1], c[2], 0.8f, c[3] * 2.2f) { cloud(0f, 0f, c[3], Color.White, mix(0.86f, 0.30f, l.night)) }
        for ((i, b) in listOf(floatArrayOf(118f, 122f, 9f, 1f), floatArrayOf(222f, 158f, 10f, -1f), floatArrayOf(300f, 176f, 10f, 1f), floatArrayOf(352f, 160f, 9f, -1f), floatArrayOf(528f, 340f, 9f, 1f), floatArrayOf(766f, 292f, 9f, 1f), floatArrayOf(900f, 360f, 11f, -1f), floatArrayOf(420f, 176f, 8f, 1f)).withIndex())
            out += Stand(b[0] + b[3] * t * 0.9f, b[1], 0f, 0.7f, b[2] * 2.4f) { boat(0f, sin(t * 1.5f + i) * 0.4f, b[2], b[3], 1f) }
        for (n in 0 until 5) { val f = 0; val m = n                                       // two flocks
            val x = (if (f == 0) 38f + t * 9f else 452f + (t - 40f) * 9f) - m * 5.5f; val y = (if (f == 0) 118f else 212f) + (if (m % 2 == 0) m * 2.4f else -m * 2.4f)
            out += Stand(x, y, (if (f == 0) 58f else 66f) + m, 0.6f, 5f) { val w = sin(t * 9f + n * 1.3f) * 1.5f
                drawPath(Path().apply { moveTo(-3.4f, -1f - w); quadraticTo(-1.4f, -1.3f - w * 0.4f, 0f, 0f); quadraticTo(1.4f, -1.3f - w * 0.4f, 3.4f, -1f - w) }, Color(0xFF2E2A38), 0.8f, Stroke(0.6f)) }
        }
        return out
    }

    private fun sky(g: Graphics2D, c: Cam, l: Light, t: Float) {
        fun see(az: Float, el: Float): FloatArray? { val x = sin(az) * cos(el); val y = -cos(az) * cos(el); val z = sin(el); val d = x * c.fx + y * c.fy + z * c.fz; return if (d < 0.2f) null else floatArrayOf(540f + FOCAL * (x * c.rx + y * c.ry) / d, 960f - FOCAL * (x * c.ux + y * c.uy + z * c.uz) / d) }
        if (l.night > 0.35f) { val a = clamp((l.night - 0.35f) / 0.5f); val r = java.util.Random(5)
            repeat(420) { val az = r.nextFloat() * 6.283f; val el = 0.03f + r.nextFloat() * r.nextFloat() * 0.9f; val s = 1.1f + r.nextFloat() * 2.1f; val b = r.nextFloat()
                see(az, el)?.let { q -> if (q[0] > -5 && q[0] < 1085 && q[1] > -5 && q[1] < 1925) { g.paint = WHITE.a(a * (0.35f + 0.6f * b) * (0.75f + 0.25f * sin(t * 3f + b * 40f))); g.fill(Ellipse2D.Float(q[0] - s, q[1] - s, 2 * s, 2 * s)) } } } }
        if (t > S("free").e) see(sunAt, mix(-0.035f, 0.045f, ramp(t, S("hadith").s, S("cta1").s)))?.let { q ->
            val k = ramp(t, S("hadith").s, S("hadith").w[12]); val r = 760f
            g.paint = RadialGradientPaint(q[0], q[1], r, floatArrayOf(0f, 0.16f, 0.5f, 1f), arrayOf(Ink(255, 244, 205, (250 * k).toInt()), Ink(255, 220, 140, (190 * k).toInt()), Ink(255, 180, 110, (70 * k).toInt()), Ink(255, 170, 110, 0))); g.fill(Ellipse2D.Float(q[0] - r, q[1] - r, 2 * r, 2 * r))
            for (n in 0 until 14) { val a = n * 0.4488f + t * 0.03f; val w = 0.055f; g.paint = RadialGradientPaint(q[0], q[1], 980f, floatArrayOf(0f, 1f), arrayOf(Ink(255, 236, 180, (66 * k).toInt()), Ink(255, 236, 180, 0)))
                g.fill(Path2D.Float().apply { moveTo(q[0], q[1]); lineTo(q[0] + cos(a - w) * 1000, q[1] + sin(a - w) * 1000); lineTo(q[0] + cos(a + w) * 1000, q[1] + sin(a + w) * 1000); closePath() }) }
            g.paint = Ink(255, 252, 236, (255 * k * (1f - ramp(t, S("hadith").e + 0.05f, S("cta1").s + 0.2f))).toInt()); g.fill(Ellipse2D.Float(q[0] - 62, q[1] - 62, 124f, 124f)) }
    }

    /** The road of light to the sunrise. */
    private val way by lazy {
        val k = listOf(Offset(330f, 236f), Offset(400f, 228f), Offset(470f, 220f), Offset(560f, 208f), Offset(682f, 201f), Offset(800f, 189f), Offset(900f, 174f), Offset(1000f, 158f), Offset(1062f, 148f))
        val out = ArrayList<Offset>(); for (i in 0 until k.size - 1) { val a = k[max(0, i - 1)]; val b = k[i]; val c = k[i + 1]; val d = k[min(k.size - 1, i + 2)]
            for (s in 0 until 40) { val u = s / 40f; fun q(p0: Float, p1: Float, p2: Float, p3: Float) = 0.5f * (2 * p1 + (p2 - p0) * u + (2 * p0 - 5 * p1 + 4 * p2 - p3) * u * u + (3 * p1 - p0 - 3 * p2 + p3) * u * u * u)
                out += Offset(q(a.x, b.x, c.x, d.x), q(a.y, b.y, c.y, d.y)) } }; out }
    private fun road(g: Graphics2D, c: Cam, t: Float) {
        val h = S("hadith"); if (t < h.w[6] - 0.1f) return
        val a = 1f - 0.65f * ramp(t, S("cta1").s, S("cta1").s + 0.9f); val lead = c.x + 30f + 430f * ramp(t, h.w[6] - 0.1f, h.w[18] + 0.1f).pow(1.25f); val n = way.count { it.x < lead }.coerceIn(2, way.size)
        fun strip(w: Float): Path2D { val l = ArrayList<FloatArray>(); val r = ArrayList<FloatArray>()
            for (i in 0 until n) { val q = way[i]; val b = way[min(way.size - 1, i + 1)]; val e = way[max(0, i - 1)]; var nx = -(b.y - e.y); var ny = b.x - e.x; val m = hypot(nx, ny); nx /= m; ny /= m
                val k = c.see(q.x + nx * w, q.y + ny * w); if (k[3] < 16f) continue; l += k; r += c.see(q.x - nx * w, q.y - ny * w) }
            return Path2D.Float().apply { if (l.size > 1) { moveTo(l[0][0], l[0][1]); l.drop(1).forEach { lineTo(it[0], it[1]) }; r.asReversed().forEach { lineTo(it[0], it[1]) }; closePath() } } }
        for ((w, i) in listOf(15f to Ink(255, 176, 60, 34), 10.5f to Ink(255, 190, 74, 52), 7f to Ink(255, 206, 96, 90), 4.4f to Ink(255, 222, 128, 170), 2.9f to Ink(255, 240, 180, 235), 1.7f to Ink(255, 253, 238, 255))) { g.paint = i.a(a); g.fill(strip(w)) }
    }

    private val sharp = BufferedImage(VW, VH, BufferedImage.TYPE_INT_RGB); private val small = BufferedImage(VW / 3, VH / 3, BufferedImage.TYPE_INT_RGB)
    private val sum = IntArray(VW * VH * 3)
    private fun swept(t: Float): Float {                              // how many pixels the land runs while the shutter is open
        val a = flightAt(t - 1 / 120f); val b = flightAt(t + 1 / 120f); var far = 0f
        for ((x, y) in listOf(540f to 1800f, 60f to 1350f, 1020f to 1350f, 540f to 1050f)) {
            val q = 960f - y; val vz = a.fz * FOCAL + a.uz * q; if (vz > -20f) continue
            val k = a.z / -vz; val p = b.see(a.x + k * (a.fx * FOCAL + a.ux * q + a.rx * (x - 540f)), a.y + k * (a.fy * FOCAL + a.uy * q + a.ry * (x - 540f)))
            if (p[3] > 5f) far = max(far, hypot(p[0] - x, p[1] - y))
        }
        return far
    }
    private fun once(img: BufferedImage, t: Float, quick: Boolean) {
        val c = flightAt(t); val l = light(t); val from = max(205f, c.z * 1.4f + 60f); val long = 430f + c.z
        land.paint((img.raster.dataBuffer as DataBufferInt).data, img.width, img.height, c, l, t, from, long, quick)
        if (img === sharp) { val g = img.createGraphics(); fine(g); sky(g, c, l, t); if (t > S("hadith").s) road(g, c, t); g.dispose() }
        stands(img, c, l, things(t, l), from, long)
    }
    var blurOn = true
    private fun scene(img: BufferedImage, t: Float) {
        val n = if (img === sharp && blurOn) ceil(swept(t) / 6.5f).toInt().coerceIn(1, 18) else 1
        if (n == 1) { once(img, t, false); return }
        sum.fill(0); val d = (img.raster.dataBuffer as DataBufferInt).data
        for (i in 0 until n) { once(img, t + ((i + 0.5f) / n - 0.5f) / 60f, n > 2); var o = 0; for (p in d) { sum[o] += p shr 16 and 255; sum[o + 1] += p shr 8 and 255; sum[o + 2] += p and 255; o += 3 } }
        var o = 0; val h = n / 2; for (i in d.indices) { d[i] = ((sum[o] + h) / n shl 16) or ((sum[o + 1] + h) / n shl 8) or ((sum[o + 2] + h) / n); o += 3 }
    }
    private fun flightAt(t: Float) = if (t in tA..tD) above(shut(t), t) else flight.at(t)
    private fun soften(img: BufferedImage) {
        val w = img.width; val h = img.height; val d = (img.raster.dataBuffer as DataBufferInt).data; val e = IntArray(d.size); val r = 2; val n = 2 * r + 1
        repeat(2) {
            for (y in 0 until h) { var a = 0; var b = 0; var c = 0; for (x in -r..r) { val p = d[y * w + min(w - 1, max(0, x))]; a += p shr 16 and 255; b += p shr 8 and 255; c += p and 255 }
                for (x in 0 until w) { e[y * w + x] = (a / n shl 16) or (b / n shl 8) or (c / n); val p = d[y * w + min(w - 1, x + r + 1)]; val q = d[y * w + max(0, x - r)]; a += (p shr 16 and 255) - (q shr 16 and 255); b += (p shr 8 and 255) - (q shr 8 and 255); c += (p and 255) - (q and 255) } }
            for (x in 0 until w) { var a = 0; var b = 0; var c = 0; for (y in -r..r) { val p = e[min(h - 1, max(0, y)) * w + x]; a += p shr 16 and 255; b += p shr 8 and 255; c += p and 255 }
                for (y in 0 until h) { d[y * w + x] = (a / n shl 16) or (b / n shl 8) or (c / n); val p = e[min(h - 1, y + r + 1) * w + x]; val q = e[max(0, y - r) * w + x]; a += (p shr 16 and 255) - (q shr 16 and 255); b += (p shr 8 and 255) - (q shr 8 and 255); c += (p and 255) - (q and 255) } }
        }
    }
    private val soft0 = S("round").s - 0.05f; private val soft1 = soft0 + 0.5f; private val soft2 = S("free").s - 0.35f; private val soft3 = soft2 + 0.5f

    // ---------------------------------------------------------------- what is written
    private val EDGE = 236f
    private val heads by lazy { listOf(
        Head("hook", "ماذا لو صار طلب العلم|*رحلةً *بين *المدن؟", "What if seeking knowledge|became a journey between cities?", 100f, EDGE, tA + 0.30f, from = 0f),
        Head("city1", "كل قسم صار *مدينة", "", 104f, EDGE, c2.e + 0.30f),
        Head("lamp", "كل مسار تُكمله|*يضيء *مصباحًا", "Every path you finish lights a lamp", 100f, EDGE, la.e + 0.22f),
        Head("flag", "وبعد الاختبار|تُرفع *رايتك *باسمك", "Pass the test, raise your flag with your name", 100f, EDGE, fl.e + 0.35f),
        Head("round", "*جولة#2 *اليوم|خمسة أسئلة قصيرة", "The daily round: five short questions", 104f, EDGE - 10, S("round").e + 0.18f),
        Head("back", "ما أخطأت فيه|*يعود *إليك حتى يثبت", "What you miss comes back|until you know it", 96f, EDGE - 10, S("back").e + 0.30f),
        Head("voice", "الصوت أوضح|والرسوم *تتحرك *معه", "A clearer voice, and drawings|that move with it", 100f, EDGE - 10, S("voice").e + 0.30f),
        Head("book", "كتاب جديد|*الرد#3 *على *شبهات *الملحدين", "A new book: answering|the doubts of atheists", 100f, EDGE - 10, S("book").e + 0.28f),
    ) }

    // ---------------------------------------------------------------- the frame
    val frame = BufferedImage(VW, VH, BufferedImage.TYPE_INT_RGB)
    private val grain by lazy { val q = java.util.Random(11); IntArray(VW * VH) { q.nextInt(256) } }
    private fun dither() { val d = (frame.raster.dataBuffer as DataBufferInt).data; val n = grain
        for (i in d.indices) { val k = n[i]; val e = if (k < 56) -1 else if (k > 199) 1 else 0; if (e == 0) continue; val p = d[i]; d[i] = (((p shr 16 and 255) + e).coerceIn(0, 255) shl 16) or (((p shr 8 and 255) + e).coerceIn(0, 255) shl 8) or ((p and 255) + e).coerceIn(0, 255) } }
    fun draw(t: Float): BufferedImage {
        val g = frame.createGraphics(); fine(g)
        val k = ramp(t, soft0, soft1) * (1f - ramp(t, soft2, soft3))
        if (k < 1f) { scene(sharp, t); g.drawImage(sharp, 0, 0, null) }
        if (k > 0f) { scene(small, t); soften(small); g.at(k) { drawImage(small, 0, 0, VW, VH, null) }; g.paint = Ink(4, 10, 36, (70 * k).toInt()); g.fillRect(0, 0, VW, VH) }
        val shutter = if (t in tA..tD) shut(t) else 0f
        if (shutter > 0f) inPhone(g, t, shutter)
        scrim(t)
        labels(g, t)
        phones(g, t)
        for (h in heads) h.draw(g, t)
        numbers(g, t); free(g, t); hadith(g, t); last(g, t)
        g.dispose()
        dither()
        return frame
    }

    /** Multiplies the top of the frame by a deep blue, so that white and gold can be read on it. */
    private fun blue(k: Float, to: Int, flat: Float = 0.45f) {
        if (k <= 0.004f) return
        val d = (frame.raster.dataBuffer as DataBufferInt).data
        for (y in 0 until min(VH, to)) { val u = y / to.toFloat(); val a = k * (if (u < flat) 1f else 1f - ramp(u, flat, 1f)); if (a <= 0f) continue
            val r = (4096 * (1f - a * 0.88f)).toInt(); val g = (4096 * (1f - a * 0.72f)).toInt(); val b = (4096 * (1f - a * 0.36f)).toInt()
            for (i in y * VW until (y + 1) * VW) { val p = d[i]; val n = grain[i] shl 4; d[i] = (min(255, (p shr 16 and 255) * r + n shr 12) shl 16) or (min(255, (p shr 8 and 255) * g + n shr 12) shl 8) or min(255, (p and 255) * b + n shr 12) } }
    }
    private fun scrim(t: Float) {
        if (t in tA..tD && shut(t) > 0.5f) return
        val on = heads.maxOf { ramp(t, it.from - 0.2f, it.from + 0.2f) * (1f - ramp(t, it.to - 0.2f, it.to + 0.1f)) }
        blue(max(on, if (t < 0.5f) 1f else 0f) * mix(0.86f, 0.55f, light(t).night), 960)
        val h = S("hadith"); val e = S("cta1")
        blue(ramp(t, h.s - 0.2f, h.s + 0.4f) * (1f - ramp(t, h.e + 0.1f, h.e + 0.5f)) * 0.80f, 1090, 0.70f)
        blue(ramp(t, e.s - 0.4f, e.s + 0.3f) * 0.74f, 1560, 0.80f)
    }

    private val lattice by lazy { val b = BufferedImage(180, 180, BufferedImage.TYPE_INT_ARGB); b.createGraphics().apply { fine(this); color = Ink(255, 255, 255, 13); stroke = BasicStroke(2f)
        fun star(x: Float, y: Float, r: Float) { for (q in 0..1) { keep { rotate(q * PI / 4, x.toDouble(), y.toDouble()); draw(Rectangle2D.Float(x - r, y - r, 2 * r, 2 * r)) } } }
        star(90f, 90f, 44f); for (x in listOf(0f, 180f)) for (y in listOf(0f, 180f)) star(x, y, 22f) }; b }
    private fun backdrop(g: Graphics2D, x: Float, y: Float) {
        g.paint = LinearGradientPaint(0f, 0f, 0f, 1920f, floatArrayOf(0f, 0.55f, 1f), arrayOf(Ink(0x12, 0x2A, 0x72), Ink(0x24, 0x4C, 0xB4), Ink(0x12, 0x2A, 0x72))); g.fillRect(0, 0, VW, VH)
        g.paint = java.awt.TexturePaint(lattice, Rectangle2D.Float(0f, 0f, 180f, 180f)); g.fillRect(0, 0, VW, VH)
        g.paint = RadialGradientPaint(x, y, 900f, floatArrayOf(0f, 1f), arrayOf(Ink(120, 160, 255, 110), Ink(120, 160, 255, 0))); g.fillRect(0, 0, VW, VH)
    }

    /** The world draws back and is found in the phone: the app's own map screen takes over from the flight. */
    private fun inPhone(g: Graphics2D, t: Float, s: Float) {
        val k = phoneScale(s, t); val y = phoneTop(s, t)
        val app = if (t < (tB + tC) / 2) ramp(t, tB - 0.30f, tB + 0.05f) else 1f - ramp(t, tC + 0.02f, tC + 0.30f)
        val inside = BufferedImage(VW, VH, BufferedImage.TYPE_INT_RGB); inside.createGraphics().drawImage(frame, 0, 0, null)
        backdrop(g, 540f, y + 500f * k)
        g.phone(540f, y, k, Ink(0xE8, 0xDF, 0xBE)) {
            keep { translate(0, -BAND); val tx = transform; transform = AffineTransform(); drawImage(inside, 0, 0, null); transform = tx }
            if (app > 0f) at(app) { paint = Ink(0xEE, 0xF1, 0xF8); fill(Rectangle2D.Float(0f, -BAND.toFloat(), SCREEN.toFloat(), BAND.toFloat())); drawImage(Shots.at("m-sira", if (k < 1.08f) 640 else 1176), 0, 0, SCREEN, SCREEN_H, null) }
        }
        val a = ramp(t, tB - 0.35f, tB) * (1f - ramp(t, tC - 0.05f, tC + 0.25f))
        if (a > 0f) { val n = S("name")
            val pop = outBack((t - tB + 0.35f) / 0.5f)
            g.at(a) { icon(540f, 236f, 190f * pop, outCubic((t - tB + 0.2f) / 1.1f)) }
            g.wordmark(540f, 442f, 104f, a)
            val b = outCubic((t - n.w[3] + 0.1f) / 0.35f) * a
            g.mid("في حُلّته الجديدة", Type.head, 62f, 540f, 556f + (1 - b) * 24f, GOLD.a(b), shade = 0.5f)
            g.mid("Re-Iman, with a whole new look", Type.plex, 36f, 540f, 626f, WHITE.a(0.94f * ramp(t, n.s + 0.4f, n.s + 0.8f) * a), true, 0.6f)
        }
    }

    /** The section's name over its city. */
    private fun labels(g: Graphics2D, t: Float) {
        for ((id, section, town, from, to) in listOf(
            listOf("hadith", "الحديث", "بخارى", c2.w[0], c2.w[3] + 0.12f), listOf("tajwid", "التجويد", "شيراز", c2.w[3] + 0.18f, c2.w[6] + 0.34f), listOf("sira", "السيرة", "المدينة النبوية", c2.w[6] + 0.42f, c2.e + 0.28f))) {
            val a = from as Float; val b = to as Float; if (t < a - 0.05f || t > b) continue
            val q = p(id as String); val s = flightAt(t).see(q.x, q.y, 52f); if (s[3] < 20f) continue
            val gone = ramp(t, b - 0.16f, b); val pop = outBack((t - a + 0.05f) / 0.38f) * (1f - 0.25f * gone); if (pop <= 0.02f) continue
            val big = Type.lay(section as String, Type.head, 92f); val sm = Type.lay(town as String, Type.plex, 46f); val w = max(big.advance, sm.advance) + 96f; val h = 226f
            val x = clamp(s[0], w / 2 + 40, 1040 - w / 2); val y = max(s[1], 740f)
            g.at(1f - gone) { keep { translate(x.toDouble(), y.toDouble()); scale(pop.toDouble(), pop.toDouble())
                val card = Path2D.Float().apply { append(RoundRectangle2D.Float(-w / 2, -h - 26, w, h, 56f, 56f), false) }; val tip = Path2D.Float().apply { moveTo(-26f, -30f); lineTo(26f, -30f); lineTo(0f, 6f); closePath() }
                val all = Area(card).apply { add(Area(tip)) }
                keep { translate(0, 10); paint = Ink(60, 35, 10, 70); fill(all) }
                paint = Ink(0xFF, 0xFB, 0xEF); fill(all); paint = Ink(0xD9, 0xA0, 0x3A); stroke = BasicStroke(5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND); draw(all)
                mid(section, Type.head, 92f, 0f, -h - 26 + 112f, Ink(0x17, 0x2E, 0x6E)); mid(town, Type.plex, 46f, 0f, -h - 26 + 186f, Ink(0xA0, 0x62, 0x1A)) } }
        }
        val one = S("city1")
        for ((en, from, to) in listOf(Triple("Every section is now a city", one.s + 0.1f, c2.w[0] - 0.02f), Triple("Hadith in Bukhara", c2.w[0] + 0.02f, c2.w[3] + 0.08f), Triple("Tajweed in Shiraz", c2.w[3] + 0.14f, c2.w[6] + 0.28f), Triple("The Sirah in Madinah", c2.w[6] + 0.34f, c2.e + 0.28f))) {
            val a = ramp(t, from, from + 0.18f) * (1f - ramp(t, to - 0.12f, to)); if (a > 0f) g.mid(en, Type.plex, 42f, 540f, EDGE + 190f, WHITE.a(0.95f * a), true, 0.75f) }
    }

    // ---------------------------------------------------------------- the phone's own scenes
    private class Shown(val name: String, val from: Float, val tapX: Float = 0f, val tapY: Float = 0f, val slide: Boolean = true)
    private val ro = S("round"); private val ba = S("back"); private val vo = S("voice"); private val fi = S("find"); private val bo = S("book")
    private val reel by lazy { listOf(
        Shown("h-home", 0f, 0.153f, 0.239f), Shown("r-1", ro.s + 0.82f, 0.5f, 0.432f), Shown("r-1-right", ro.s + 1.42f, slide = false), Shown("r-2-0", ro.s + 1.92f), Shown("r-2-1", ro.s + 2.18f, slide = false), Shown("r-2-2", ro.s + 2.32f, slide = false), Shown("r-2-3", ro.s + 2.46f, slide = false), Shown("r-2-right", ro.s + 2.60f, slide = false),
        Shown("r-3", ba.s + 0.02f, 0.73f, 0.425f), Shown("r-3-wrong", ba.s + 0.66f, slide = false), Shown("r-end", ba.w[5] - 0.02f),
        Shown("c-card-3", vo.s - 0.12f),
        Shown("s-empty", fi.s - 0.14f), Shown("s-0-1", fi.s + 0.42f, slide = false), Shown("s-0-2", fi.s + 0.62f, slide = false), Shown("s-0-3", fi.s + 0.92f, slide = false), Shown("s-0-4", fi.s + 1.10f, slide = false), Shown("s-0-5", fi.s + 1.28f, slide = false),
        Shown("b-shelf-book", bo.s - 0.16f, 0.5f, 0.74f), Shown("b-book-tall", bo.s + 0.92f),
    ) }
    private val away = S("free").s - 0.30f
    private val ZOOM = 1.36f; private val FINE = (SCREEN * ZOOM).roundToInt()
    /** Time, size, top of the screen: how the phone is held to the eye. */
    private val poses by lazy { listOf(
        floatArrayOf(ro.s + 0.30f, 1f, Y1), floatArrayOf(ro.s + 0.95f, ZOOM, Y1), floatArrayOf(ba.s + 0.72f, ZOOM, Y1), floatArrayOf(ba.s + 1.20f, ZOOM, -330f), floatArrayOf(ba.w[5] - 0.10f, ZOOM, -340f), floatArrayOf(ba.w[5] + 0.36f, ZOOM, Y1),
        floatArrayOf(ba.e + 0.05f, ZOOM, Y1), floatArrayOf(vo.s + 0.25f, 1.10f, Y1 - 20f), floatArrayOf(vo.e + 0.05f, 1.10f, Y1 - 20f), floatArrayOf(fi.s + 0.25f, ZOOM, Y1 + 20f), floatArrayOf(fi.e + 0.10f, ZOOM, Y1 + 20f),
        floatArrayOf(bo.s + 0.22f, 1.22f, 310f), floatArrayOf(bo.s + 0.84f, 1.22f, 310f), floatArrayOf(bo.s + 1.30f, 1.16f, Y1),
    ) }
    private fun pose(t: Float): Pair<Float, Float> { val k = poses; if (t <= k[0][0]) return k[0][1] to k[0][2]; if (t >= k.last()[0]) return k.last()[1] to k.last()[2]
        val i = k.indexOfLast { it[0] <= t }; val u = ramp(t, k[i][0], k[i + 1][0]); return mix(k[i][1], k[i + 1][1], u) to mix(k[i][2], k[i + 1][2], u) }
    private val layer = BufferedImage(VW, VH, BufferedImage.TYPE_INT_ARGB)

    private fun phones(g: Graphics2D, t: Float) {
        if (t < ro.s - 0.1f || t > away + 0.5f) return
        val come = outCubic((t - ro.s + 0.05f) / 0.62f); val go = ramp(t, away, away + 0.45f)
        val (k, top) = pose(t); val y = mix(1990f, top, come) + go * go * 1350f + sin(t * 1.1f) * 4f
        val i = reel.indexOfLast { it.from <= t }.coerceAtLeast(0); val now = reel[i]; val old = reel.getOrNull(i - 1)
        val u = if (now.slide && old != null) outCubic((t - now.from) / 0.30f) else clamp((t - now.from) / 0.10f)
        val nav = SCREEN_H * 0.0976f
        fun img(q: Graphics2D, n: String) { val b = Shots.at(n, FINE); q.drawImage(b, AffineTransform.getScaleInstance(SCREEN / FINE.toDouble(), SCREEN / FINE.toDouble()), null) }
        fun put(q: Graphics2D, s: Shown) { if (s.name != "b-book-tall") { img(q, s.name); return }
            val roll = ramp(t, bo.s + 1.7f, bo.e + 0.3f) * 640f
            q.keep { clip(Rectangle2D.Float(0f, 0f, SCREEN.toFloat(), SCREEN_H - nav)); translate(0.0, -roll.toDouble()); img(this, s.name) }; q.keep { clip(Rectangle2D.Float(0f, SCREEN_H - nav, SCREEN.toFloat(), nav)); img(this, "b-book") } }
        val a = (layer.raster.dataBuffer as DataBufferInt).data; a.fill(0)
        val l = layer.createGraphics(); fine(l)
        l.phone(540f, y, k, Ink(0xEE, 0xF1, 0xF8)) {
            if (u < 1f && old != null) { if (now.slide) { keep { translate((SCREEN * 0.35f * u).toDouble(), 0.0); put(this, old) }; paint = Ink(10, 20, 60, (60 * u).toInt()); fillRect(0, 0, SCREEN, SCREEN_H); keep { translate((-SCREEN * (1 - u)).toDouble(), 0.0); put(this, now) } } else { put(this, old); at(u) { put(this, now) } } } else put(this, now)
            val next = reel.getOrNull(i + 1); if (next != null && now.tapX > 0f) finger(now.tapX * SCREEN, now.tapY * SCREEN_H, (t - next.from + 0.34f) / 0.44f)
            if (old != null && old.tapX > 0f && u < 1f) finger(old.tapX * SCREEN, old.tapY * SCREEN_H, (t - now.from + 0.34f) / 0.44f)
        }
        l.dispose()
        // under the headline the phone melts into the night
        for (r in 0 until 740) { val f = (256 * ramp(r.toFloat(), 640f, 730f)).toInt(); if (f >= 256) continue; for (q in r * VW until (r + 1) * VW) { val p = a[q]; if (p != 0) a[q] = (((p ushr 24) * f shr 8) shl 24) or (p and 0xFFFFFF) } }
        g.drawImage(layer, 0, 0, null)
        scenePop(g, t, y, k); cover(g, t, y, k)
    }

    /** The card's own animation comes out of the phone and grows with the voice. */
    var sceneBox = Rectangle2D.Float(0.089f, 0.373f, 0.814f, 0.268f)                   // where it stands on the card's page, in shares of the screen
    private val wave by lazy { val b = File("/home/claude/promo/voice.f32").readBytes(); val f = java.nio.ByteBuffer.wrap(b).order(java.nio.ByteOrder.LITTLE_ENDIAN).asFloatBuffer(); val n = 48000 / 60
        FloatArray(f.capacity() / n) { i -> var s = 0f; for (k in 0 until n) { val v = f.get(i * n + k); s += v * v }; sqrt(s / n) } }
    private fun loud(t: Float): Float { val i = (t * 60).toInt(); return if (i < 1 || i >= wave.size - 1) 0f else (wave[i - 1] + 2 * wave[i] + wave[i + 1]) / 4 }
    private fun scenePop(g: Graphics2D, t: Float, y: Float, k: Float) {
        val u = ramp(t, vo.s + 0.18f, vo.s + 0.70f) * (1f - ramp(t, vo.e - 0.06f, vo.e + 0.22f)); if (u <= 0f) return
        val from = Rectangle2D.Float(540f + (sceneBox.x - 0.5f) * SCREEN * k, y + (BAND + sceneBox.y * SCREEN_H) * k, sceneBox.width * SCREEN * k, sceneBox.height * SCREEN_H * k)
        val w = mix(from.width, 1000f, u); val h = mix(from.height, 1000f / ART_ASPECT, u); val x = mix(from.x, 40f, u); val top = mix(from.y, 800f, u)
        val on = vo.w; val b = listOf(clamp((t - vo.s) / 0.62f), clamp((t - on[1]) / 0.75f), clamp((t - on[2]) / 0.6f), clamp((t - on[3]) / 0.55f), clamp((t - on[4] + 0.05f) / 0.45f))
        g.at(clamp(u * 3f)) { at(0.55f * u) { drawImage(popShade, (x - 60 * w / 1000).toInt(), (top - 40).toInt(), (w * 1.12f).toInt(), (h * 1.18f).toInt(), null) }
            keep { clip(RoundRectangle2D.Float(x, top, w, h, 56f, 56f)); translate(x.toDouble(), top.toDouble()); tree(this, w, h, b, 2f + t - vo.s) }
            paint = Ink(255, 255, 255, 70); stroke = BasicStroke(3f); draw(RoundRectangle2D.Float(x, top, w, h, 56f, 56f)) }
        // the voice itself, under its picture
        val a = clamp(u * 2 - 1); if (a > 0f) { val n = 61; val base = top + h + 118f
            g.paint = Ink(10, 24, 74, (246 * a).toInt()); g.fill(RoundRectangle2D.Float(90f, base - 78f, 900f, 156f, 78f, 78f)); g.paint = GOLD.a(0.45f * a); g.stroke = BasicStroke(2.5f); g.draw(RoundRectangle2D.Float(90f, base - 78f, 900f, 156f, 78f, 78f))
            for (i in 0 until n) { val at = t + (i - (n - 1) / 2f) * -0.028f; val v = clamp(loud(at) * 7.5f); val near = 1f - abs(i - (n - 1) / 2f) / (n / 2f); val hh = 8f + 112f * v * (0.35f + 0.65f * near); g.paint = (if (at <= t) GOLD else WHITE).a(a * (0.35f + 0.65f * near) * (if (at <= t) 1f else 0.45f)); g.fill(RoundRectangle2D.Float(540f + (i - (n - 1) / 2f) * 13.6f - 4f, base - hh / 2, 8f, hh, 8f, 8f)) } }
    }
    private val popShade by lazy { blurred(1120, 860, 40) { color = Ink(2, 6, 24); fill(RoundRectangle2D.Float(60f, 60f, 1000f, 730f, 80f, 80f)) } }
    private val treeItems by lazy { listOf("trunk¦السَّاقُ: الْأَرْكَانُ السِّتَّةُ", "crown¦الْأَغْصَانُ: الشُّعَبُ", "fruit¦الْقَلْبُ: 24", "fruit¦اللِّسَانُ: 7", "fruit¦الْبَدَنُ: 38").map { it.split("¦") } }
    private fun tree(g: Graphics2D, w: Float, h: Float, beats: List<Float>, clock: Float) {
        val d = w / 300f; val ui = Type.plex.deriveFont(11f * d)
        val a = ArtCtx(treeItems.map { it[0] }, beats, clock, treeItems.map { listOf(measure(it[1], ui, ArtInk.Ivory)) }, emptyList(), List(5) { -1 }, List(5) { 0f }, false, emptyList())
        Cinema.darkFrame = false; Cinema.dayFrame = "tree" in Cinema.day; Cinema.prophetName = measure("رَسُولُ اللَّهِ ﷺ", ui, ArtInk.Gold)
        Awt(g, Size(w, h), d).apply { throughCamera("tree", cameraProgress(beats), a.t) { drawLayout("tree", a, Color.Gray) }; drawAir("tree", a.t, false) }
    }

    /** The new book stands up from its page. */
    private val jacket by lazy { val s = Shots.full("b-book"); s.getSubimage(324, 204, 528, 792) }
    private val jacketFine by lazy { area(jacket, 600, 900) }
    private fun cover(g: Graphics2D, t: Float, y: Float, k: Float) {
        val u = ramp(t, bo.w[2] - 0.05f, bo.w[2] + 0.45f) * (1f - ramp(t, bo.e - 0.05f, bo.e + 0.25f)); if (u <= 0f) return
        val w = mix(SCREEN * 528f / 1176f * k, 600f, u); val h = w * 1.5f; val x = 540f - w / 2; val top = mix(y + (BAND + 204f * SCREEN / 1176f) * k, 800f, u)
        val turn = sin((t - bo.s) * 1.3f) * 0.05f
        g.at(clamp(u * 4f)) { at(0.7f * u) { drawImage(bookShade, (x - w * .2f).toInt(), (top - h * .06f).toInt(), (w * 1.4f).toInt(), (h * 1.2f).toInt(), null) }
            keep { translate(540.0, (top + h / 2).toDouble()); transform(AffineTransform(1.0, turn.toDouble() * 0.6, 0.0, 1.0, 0.0, 0.0)); translate(-w / 2.0, -h / 2.0)
                paint = Ink(0xE9, 0xDD, 0xBF); fill(RoundRectangle2D.Float(-16f * u, 10f, w, h - 6f, 14f, 14f)); paint = Ink(0xC9, 0xB9, 0x92); stroke = BasicStroke(1.6f); for (k in 1..4) draw(Line2D.Float(-16f * u + k * 3.2f, 14f, -16f * u + k * 3.2f, h))
                keep { clip(RoundRectangle2D.Float(0f, 0f, w, h, w * 0.068f, w * 0.068f)); drawImage(jacketFine, 0, 0, w.roundToInt(), h.roundToInt(), null) }
                val sx = ((t - bo.w[2]) / 1.5f) * (w + 300f) - 150f; keep { clip(RoundRectangle2D.Float(0f, 0f, w, h, w * 0.068f, w * 0.068f)); paint = GradientPaint(sx - 90, 0f, Ink(255, 255, 255, 0), sx, 40f, Ink(255, 255, 255, 80), true); fill(Path2D.Float().apply { moveTo(sx - 90, 0f); lineTo(sx + 90, 0f); lineTo(sx + 10, h); lineTo(sx - 170, h); closePath() }) } } }
    }
    private val bookShade by lazy { blurred(780, 1000, 44) { color = Ink(2, 6, 24); fill(RoundRectangle2D.Float(110f, 70f, 560f, 830f, 40f, 40f)) } }

    /** Search: the number of cards counts up. */
    private fun numbers(g: Graphics2D, t: Float) {
        if (t < fi.s - 0.1f || t > fi.e + 0.32f) return
        val out = 1f - ramp(t, fi.e + 0.06f, fi.e + 0.28f); val rise = (1 - out) * -26f
        val a = outCubic((t - fi.w[0] + 0.1f) / 0.3f) * out; g.mid("ابحث في أكثر من", Type.head, 84f, 540f, EDGE + 72f + rise + (1 - a) * 30f, WHITE.a(a), shade = 0.6f)
        val n = (1200 * outCubic((t - fi.w[3] + 0.15f) / 1.1f)).toInt(); val b = outCubic((t - fi.w[3] + 0.2f) / 0.3f) * out
        g.mid("$n", Type.num, 168f, 672f, EDGE + 262f + rise, GOLD.a(b), true, 0.6f); val c = outCubic((t - fi.w[6] + 0.12f) / 0.3f) * out; g.mid("بطاقة", Type.head, 100f, 300f, EDGE + 250f + rise + (1 - c) * 30f, WHITE.a(c), shade = 0.6f)
        g.mid("Search more than 1,200 cards", Type.plex, 38f, 540f, EDGE + 350f + rise, WHITE.a(0.94f * ramp(t, fi.s + 0.1f, fi.s + 0.4f) * out), true, 0.7f)
    }

    private fun free(g: Graphics2D, t: Float) {
        val f = S("free"); if (t < f.s - 0.1f || t > f.e + 0.5f) return
        val out = 1f - ramp(t, f.e + 0.18f, f.e + 0.45f)
        listOf(Triple("مجاني", "Free", f.w[1]), Triple("بلا إعلانات", "No ads", f.w[2]), Triple("بلا إنترنت", "No internet needed", f.w[4])).forEachIndexed { i, (ar, en, at) ->
            val u = outCubic((t - at + 0.12f) / 0.36f); if (u <= 0f) return@forEachIndexed
            val a = u * out; val y = 330f + i * 250f; val x = (1 - u) * 90f
            g.keep { translate(x.toDouble(), 0.0)
                paint = Ink(7, 18, 60, (178 * a).toInt()); fill(RoundRectangle2D.Float(90f, y, 900f, 214f, 107f, 107f)); paint = GOLD.a(0.55f * a); stroke = BasicStroke(3f); draw(RoundRectangle2D.Float(90f, y, 900f, 214f, 107f, 107f))
                val cx = 875f; val cy = y + 107f; paint = GOLD.a(a); fill(Ellipse2D.Float(cx - 74, cy - 74, 148f, 148f)); sign(this, i, cx, cy, a)
                val l = Type.lay(ar, Type.head, 88f); paint = WHITE.a(a); l.put(this, 770f - l.advance, y + 118f); val e = Type.lay(en, Type.plex, 38f, true); paint = WHITE.a(0.8f * a); e.draw(this, 770f - e.advance, y + 178f) }
        }
    }
    private fun sign(g: Graphics2D, i: Int, x: Float, y: Float, a: Float) = g.keep {
        paint = NAVY.a(a); stroke = BasicStroke(9f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND); translate(x.toDouble(), y.toDouble())
        when (i) {
            0 -> { draw(RoundRectangle2D.Float(-36f, -8f, 72f, 46f, 10f, 10f)); draw(RoundRectangle2D.Float(-43f, -26f, 86f, 18f, 8f, 8f)); draw(Line2D.Float(0f, -26f, 0f, 38f)); draw(Path2D.Float().apply { moveTo(0f, -27f); curveTo(-30f, -28f, -30f, -56f, -12f, -50f); curveTo(-4f, -47f, 0f, -36f, 0f, -27f); curveTo(0f, -36f, 4f, -47f, 12f, -50f); curveTo(30f, -56f, 30f, -28f, 0f, -27f) }) }
            1 -> { draw(Path2D.Float().apply { moveTo(-34f, -10f); lineTo(-14f, -10f); lineTo(20f, -32f); lineTo(20f, 30f); lineTo(-14f, 10f); lineTo(-34f, 10f); closePath() }); draw(Arc2D.Float(14f, -16f, 28f, 30f, -70f, 140f, Arc2D.OPEN)); stroke = BasicStroke(20f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND); paint = GOLD.a(a); draw(Line2D.Float(-38f, 38f, 38f, -38f)); paint = Ink(0xB3, 0x2B, 0x2B).a(a); stroke = BasicStroke(10f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND); draw(Line2D.Float(-38f, 38f, 38f, -38f)) }
            else -> { for (r in listOf(18f, 36f, 54f)) draw(Arc2D.Float(-r, 28f - r, 2 * r, 2 * r, 48f, 84f, Arc2D.OPEN)); fill(Ellipse2D.Float(-7f, 21f, 14f, 14f)); stroke = BasicStroke(20f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND); paint = GOLD.a(a); draw(Line2D.Float(-38f, 38f, 38f, -38f)); paint = Ink(0xB3, 0x2B, 0x2B).a(a); stroke = BasicStroke(10f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND); draw(Line2D.Float(-38f, 38f, 38f, -38f)) }
        }
    }

    private val h1 by lazy { Head("hadith", "مَنْ#6 سَلَكَ طَرِيقًا|يَلْتَمِسُ فِيهِ عِلْمًا", "", 94f, 252f, S("hadith").e + 0.35f, S("hadith").w[6] - 0.1f, Type.naskh, 1.55f) }
    private val h2 by lazy { Head("hadith", "سَهَّلَ#12 اللَّهُ لَهُ بِهِ|طَرِيقًا إِلَى الْجَنَّةِ", "", 94f, 252f + 94f * 1.55f * 2, S("hadith").e + 0.35f, S("hadith").w[12] - 0.1f, Type.naskh, 1.55f, true) }
    private fun hadith(g: Graphics2D, t: Float) {
        val h = S("hadith"); if (t < h.s - 0.2f || t > h.e + 0.4f) return
        val out = 1f - ramp(t, h.e + 0.12f, h.e + 0.35f); val a = ramp(t, h.s - 0.05f, h.s + 0.35f) * out
        g.mid("قَالَ النَّبِيُّ ﷺ", Type.naskh, 56f, 540f, 226f, WHITE.a(0.96f * a), shade = 0.6f)
        h1.draw(g, t); h2.draw(g, t)
        for ((s, from, to) in listOf(Triple("“Whoever takes a path in search of knowledge,", h.w[6], h.w[12] - 0.05f), Triple("Allah will make easy for him a path to Paradise.”", h.w[12], 99f))) { val c = ramp(t, from - 0.1f, from + 0.2f) * (1f - ramp(t, to - 0.12f, to + 0.05f)) * out; g.mid(s, Type.plex, 38f, 540f, 918f, WHITE.a(0.96f * c), true, 0.9f) }
        val b = ramp(t, h.w[13], h.w[13] + 0.35f) * out; g.mid("رواه مسلم", Type.plex, 36f, 540f, 856f, WHITE.a(0.88f * b), shade = 0.9f)
    }

    /** Arabic, then a Latin name after it, as one line read from the right. */
    private fun Graphics2D.mixed(ar: String, la: String, px: Float, cx: Float, y: Float, ink: Ink) {
        val a = Type.lay(ar, Type.head, px); val b = Type.lay(la, Type.num, px * 0.94f, true); val gap = px * 0.30f; val w = a.advance + b.advance + gap
        paint = ink; a.put(this, cx + w / 2 - a.advance, y); b.put(this, cx - w / 2, y)
    }
    private fun last(g: Graphics2D, t: Float) {
        val a1 = S("cta1"); val a2 = S("cta2"); val go = S("go"); if (t < a1.s - 0.45f) return
        val u = outBack((t - a1.s + 0.35f) / 0.55f); val a = clamp((t - a1.s + 0.35f) / 0.3f)
        g.at(a) { icon(540f, 284f, 184f * u, outCubic((t - a1.s + 0.2f) / 1.2f)) }
        g.wordmark(540f, 486f, 114f, a); g.mid("جَدِّدْ إِيمَانَكَ", Type.kufi, 54f, 540f, 566f, WHITE.a(0.95f * a), shade = 0.5f)
        fun ask(q: String, w: String, latin: String, en: String, s: Said, word: Int, y: Float, main: Boolean) {
            val k = outCubic((t - s.s + 0.1f) / 0.32f); if (k <= 0f) return
            g.mid(q, Type.head, 54f, 540f, y + (1 - k) * 28f, WHITE.a(k), shade = 0.6f)
            val b = outBack((t - s.w[word] + 0.12f) / 0.42f); if (b > 0f) { val bw = Type.lay(w, Type.head, 60f).advance + (if (latin.isEmpty()) 0f else Type.lay(latin, Type.num, 60f * 0.94f, true).advance + 18f) + 130f; val cy = y + 104f
                val beat = 1f + 0.018f * sin((t - s.w[word]) * 5f) * clamp((t - s.w[word] - 0.5f) * 2f)
                g.keep { translate(540.0, cy.toDouble()); scale((b * beat).toDouble(), (b * beat).toDouble()); paint = Ink(3, 10, 40, 90); fill(RoundRectangle2D.Float(-bw / 2, -58f, bw, 136f, 68f, 68f))
                    paint = if (main) GradientPaint(0f, -68f, Ink(0xFF, 0xDA, 0x78), 0f, 68f, Ink(0xF3, 0xB2, 0x36)) else GradientPaint(0f, -68f, Ink(255, 255, 255), 0f, 68f, Ink(0xE2, 0xEA, 0xFB)); fill(RoundRectangle2D.Float(-bw / 2, -68f, bw, 136f, 68f, 68f)); if (latin.isEmpty()) mid(w, Type.head, 60f, 0f, 20f, Ink(0x12, 0x27, 0x66)) else mixed(w, latin, 60f, 0f, 20f, Ink(0x12, 0x27, 0x66)) } }
            g.mid(en, Type.plex, 36f, 540f, y + 222f, WHITE.a(0.95f * ramp(t, s.w[word] - 0.1f, s.w[word] + 0.3f)), true, 0.8f)
        }
        ask("كنت معنا من قبل؟", "حدّث التطبيق اليوم", "", "Used it before? Update it today", a1, 4, 690f, true)
        ask("لم تجرّبه بعد؟", "حمّله من", "Google Play", "New here? Get it free on Google Play", a2, 3, 996f, false)
        val k = outCubic((t - go.s + 0.1f) / 0.4f); if (k > 0f) { g.mid("رحلتك تبدأ الآن", Type.head, 92f, 540f, 1340f + (1 - k) * 30f, GOLD.a(k), shade = 0.75f); g.mid("Your journey starts now", Type.plex, 36f, 540f, 1398f, WHITE.a(0.95f * k), true, 0.85f) }
    }

    @JvmStatic fun main(a: Array<String>) {
        when (a[0]) {
            "sheet" -> { // sheet OUT.jpg WIDTH COLUMNS t t t ...
                val w = a[2].toInt(); val cols = a[3].toInt(); val ts = a.drop(4).map { it.toFloat() }; val h = w * VH / VW
                val out = BufferedImage(cols * (w + 6), (ts.size + cols - 1) / cols * (h + 6), BufferedImage.TYPE_INT_RGB); val g = out.createGraphics(); g.color = Ink.WHITE; g.fillRect(0, 0, 9999, 99999)
                ts.forEachIndexed { i, t -> val t0 = System.currentTimeMillis(); val f = draw(t); System.err.println("$t s: ${System.currentTimeMillis() - t0} ms"); g.drawImage(area(f, w, h), i % cols * (w + 6), i / cols * (h + 6), null); g.color = Ink.YELLOW; g.font = g.font.deriveFont(18f); g.drawString("%.2f".format(t), i % cols * (w + 6) + 8, i / cols * (h + 6) + 22) }
                javax.imageio.ImageIO.write(out, "jpg", File(a[1])) }
            "speed" -> { for (n in 0 until (END * 30).toInt()) { val t = n / 30f; val soft = t > soft1 && t < soft2; println("%.3f %.2f".format(t, if (soft) 0f else swept(t))) } }
            "cover" -> { // the picture shown before the video plays
                once(sharp, 46.0f, false); val g = frame.createGraphics(); fine(g); g.drawImage(sharp, 0, 0, null); blue(0.84f, 1250, 0.62f)
                g.icon(540f, 262f, 176f); g.wordmark(540f, 462f, 118f, 1f); g.mid("طلب العلم صار رحلة", Type.head, 84f, 540f, 588f, GOLD, shade = 0.6f)
                g.phone(540f, 690f, 1.06f, Ink(0xEE, 0xF1, 0xF8)) { drawImage(Shots.at("m-sira", (SCREEN * 1.06f).roundToInt()), 0, 0, SCREEN, SCREEN_H, null) }
                g.dispose(); dither(); javax.imageio.ImageIO.write(frame, "png", File(a[1])) }
            "still" -> javax.imageio.ImageIO.write(draw(a[2].toFloat()), "png", File(a[1]))
            "film" -> { // film FROM TO: rgb24 frames on standard output
                val out = java.io.BufferedOutputStream(java.io.FileOutputStream(java.io.FileDescriptor.out), 1 shl 22); val b = ByteArray(VW * VH * 3)
                for (n in a[1].toInt() until a[2].toInt()) { val d = (draw(n / 30f).raster.dataBuffer as DataBufferInt).data; var o = 0; for (p in d) { b[o] = (p shr 16).toByte(); b[o + 1] = (p shr 8).toByte(); b[o + 2] = p.toByte(); o += 3 }; out.write(b) }
                out.flush() }
        }
    }
}
