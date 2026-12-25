package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Grade
import androidx.compose.ui.graphics.drawscope.Awt
import java.awt.Graphics2D
import java.awt.RenderingHints
import java.awt.image.BufferedImage
import java.awt.image.DataBufferInt
import java.io.File
import java.nio.ByteBuffer
import java.nio.channels.FileChannel
import java.nio.file.StandardOpenOption
import kotlin.math.*

/** The app's own map as a country to fly over: its ground lies flat, everything that stands on it stands up. */
internal const val VW = 1080
internal const val VH = 1920
internal const val FOCAL = 2058f

internal fun clamp(x: Float, a: Float = 0f, b: Float = 1f) = max(a, min(b, x))
internal fun mix(a: Float, b: Float, k: Float) = a + (b - a) * k
internal fun ramp(t: Float, a: Float, b: Float): Float { val k = clamp((t - a) / (b - a)); return k * k * (3f - 2f * k) }
internal fun outCubic(k: Float) = 1f - (1f - clamp(k)).pow(3)
internal fun outBack(k: Float): Float { val x = clamp(k) - 1f; return 1f + 2.2f * x * x * x + 1.2f * x * x }

internal class Cam(val x: Float, val y: Float, val z: Float, val head: Float, val pitch: Float) {
    private val sh = sin(head); private val ch = cos(head); private val sp = sin(pitch); private val cp = cos(pitch)
    val fx = sh * cp; val fy = -ch * cp; val fz = -sp
    val rx = ch; val ry = sh
    val ux = sh * sp; val uy = -ch * sp; val uz = cp
    val hx = sh; val hy = -ch
    fun depth(px: Float, py: Float, pz: Float = 0f) = (px - x) * fx + (py - y) * fy + (pz - z) * fz
    /** Screen x, y and pixels a unit there. */
    fun see(px: Float, py: Float, pz: Float = 0f, w: Int = VW, h: Int = VH, f: Float = FOCAL): FloatArray {
        val dx = px - x; val dy = py - y; val dz = pz - z
        val d = dx * fx + dy * fy + dz * fz
        val dd = if (d < 1f) 1f else d
        return floatArrayOf(w / 2f + f * (dx * rx + dy * ry) / dd, h / 2f - f * (dx * ux + dy * uy + dz * uz) / dd, f / dd, d)
    }
}

/** A camera [d] units from the point tx, ty at the height tz; angles in degrees, heading 0 = north, 90 = east. */
internal fun look(tx: Float, ty: Float, tz: Float, d: Float, head: Float, pitch: Float): Cam {
    val h = Math.toRadians(head.toDouble()).toFloat(); val p = Math.toRadians(pitch.toDouble()).toFloat()
    val c = Cam(0f, 0f, 0f, h, p)
    return Cam(tx - c.fx * d, ty - c.fy * d, tz - c.fz * d, h, p)
}

/** Smooth flight through the keys (time, camera). */
internal class Flight(vararg keys: Pair<Float, Cam>) {
    private val k = keys.sortedBy { it.first }
    private fun ch(c: Cam, i: Int) = when (i) { 0 -> c.x; 1 -> c.y; 2 -> ln(max(1f, c.z)); 3 -> c.head; else -> c.pitch }
    fun at(t: Float): Cam {
        if (t <= k.first().first) return k.first().second
        if (t >= k.last().first) return k.last().second
        val i = k.indexOfLast { it.first <= t }
        val t0 = k[i].first; val t1 = k[i + 1].first; val dt = t1 - t0; val u = (t - t0) / dt
        val v = FloatArray(5) { c ->
            val p0 = ch(k[i].second, c); val p1 = ch(k[i + 1].second, c)
            fun slope(j: Int): Float {
                if (j <= 0 || j >= k.size - 1) return 0f
                val a = (ch(k[j].second, c) - ch(k[j - 1].second, c)) / (k[j].first - k[j - 1].first)
                val b = (ch(k[j + 1].second, c) - ch(k[j].second, c)) / (k[j + 1].first - k[j].first)
                if (a * b <= 0f) return 0f                      // no overshoot
                val wa = k[j + 1].first - k[j].first; val wb = k[j].first - k[j - 1].first
                val m = (a * wa + b * wb) / (wa + wb)
                return sign(m) * min(abs(m), 3f * min(abs(a), abs(b)))
            }
            val m0 = slope(i) * dt; val m1 = slope(i + 1) * dt
            val u2 = u * u; val u3 = u2 * u
            (2 * u3 - 3 * u2 + 1) * p0 + (u3 - 2 * u2 + u) * m0 + (-2 * u3 + 3 * u2) * p1 + (u3 - u2) * m1
        }
        return Cam(v[0], v[1], exp(v[2]), v[3], v[4])
    }
}

/** The light of an hour: the sky from its top to the horizon, and how it colours the land. */
internal class Light(val top: Color, val mid: Color, val low: Color, val tint: Color, val night: Float, val mist: Color)
internal fun lerp(a: Color, b: Color, k: Float) = androidx.compose.ui.graphics.lerp(a, b, k)
internal fun lerp(a: Light, b: Light, k: Float) = Light(lerp(a.top, b.top, k), lerp(a.mid, b.mid, k), lerp(a.low, b.low, k), lerp(a.tint, b.tint, k), mix(a.night, b.night, k), lerp(a.mist, b.mist, k))

private val Moon = floatArrayOf(0.40f, 0.05f, 0f, 0f, 0.02f, 0.50f, 0.03f, 0.004f, 0f, 0.26f, 0.34f, 0.133f)
private val Same = floatArrayOf(1f, 0f, 0f, 0f, 0f, 1f, 0f, 0f, 0f, 0f, 1f, 0f)
/** The colours of the land under [l], [night] of the way to moonlight, then lost in the distance by [haze]. */
internal fun grade(l: Light, night: Float, haze: Float, out: FloatArray) {
    val t = floatArrayOf(l.tint.red, l.tint.green, l.tint.blue); val h = floatArrayOf(l.low.red, l.low.green, l.low.blue)
    for (r in 0..2) for (c in 0..3) out[r * 4 + c] = mix(Same[r * 4 + c], Moon[r * 4 + c], night) * mix(t[r], 1f, night) * (1f - haze) + if (c == 3) h[r] * haze else 0f
}

internal class Tex(val px: Float, val w: Int, val h: Int, val d: IntArray)

internal class Land(cache: File) {
    val tex: List<Tex>
    private val noise = FloatArray(512 * 512)
    init {
        val px = 12f; val w = (MAP_W * px).toInt(); val h = (MAP_H * px).toInt()
        val first: IntArray
        if (cache.exists() && cache.length() == w.toLong() * h * 4) {
            first = IntArray(w * h)
            FileChannel.open(cache.toPath(), StandardOpenOption.READ).use { it.map(FileChannel.MapMode.READ_ONLY, 0, cache.length()).asIntBuffer().get(first) }
        } else {
            val t0 = System.currentTimeMillis()
            val img = BufferedImage(w, h, BufferedImage.TYPE_INT_RGB); val g = img.createGraphics(); fine(g)
            worldSights = false; g.scale(px.toDouble(), px.toDouble())
            Awt(g, Size(MAP_W, MAP_H), 1f).world()
            first = (img.raster.dataBuffer as DataBufferInt).data
            val b = ByteBuffer.allocate(1 shl 24); val ib = b.asIntBuffer()
            FileChannel.open(cache.toPath(), StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING).use { ch ->
                var i = 0; while (i < first.size) { val n = min(first.size - i, 1 shl 22); ib.clear(); ib.put(first, i, n); b.clear(); b.limit(n * 4); while (b.hasRemaining()) ch.write(b); i += n }
            }
            System.err.println("ground ${w}x$h in ${System.currentTimeMillis() - t0} ms")
        }
        val l = arrayListOf(Tex(px, w, h, first))
        while (l.size < 6) { val a = l.last(); val nw = a.w / 2; val nh = a.h / 2; val d = IntArray(nw * nh)
            for (y in 0 until nh) { val r0 = y * 2 * a.w; val r1 = r0 + a.w; for (x in 0 until nw) { val i = x * 2
                val p = a.d[r0 + i]; val q = a.d[r0 + i + 1]; val r = a.d[r1 + i]; val s = a.d[r1 + i + 1]
                val rb = ((p and 0xFF00FF) + (q and 0xFF00FF) + (r and 0xFF00FF) + (s and 0xFF00FF) + 0x20002) ushr 2 and 0xFF00FF
                val gg = ((p and 0xFF00) + (q and 0xFF00) + (r and 0xFF00) + (s and 0xFF00) + 0x200) ushr 2 and 0xFF00
                d[y * nw + x] = rb or gg } }
            l += Tex(a.px / 2, nw, nh, d) }
        tex = l
        // soft tileable noise, 0..1
        val rnd = java.util.Random(7); var amp = 0.5f; var cells = 8; val sum = FloatArray(512 * 512)
        repeat(6) {
            val g = FloatArray(cells * cells) { rnd.nextFloat() }; val step = 512 / cells
            for (y in 0 until 512) for (x in 0 until 512) {
                val gx = x / step; val gy = y / step; var u = (x % step) / step.toFloat(); var v = (y % step) / step.toFloat(); u = u * u * (3 - 2 * u); v = v * v * (3 - 2 * v)
                fun at(i: Int, j: Int) = g[(j % cells) * cells + i % cells]
                sum[y * 512 + x] += amp * mix(mix(at(gx, gy), at(gx + 1, gy), u), mix(at(gx, gy + 1), at(gx + 1, gy + 1), u), v)
            }
            amp *= 0.55f; cells *= 2
        }
        val lo = sum.min(); val hi = sum.max(); for (i in sum.indices) noise[i] = (sum[i] - lo) / (hi - lo)
    }
    fun soft(x: Float, y: Float): Float {
        val fx = floor(x); val fy = floor(y); val u = x - fx; val v = y - fy
        val i = fx.toInt() and 511; val j = fy.toInt() and 511; val i1 = (i + 1) and 511; val j1 = (j + 1) and 511
        val a = noise[j * 512 + i]; val b = noise[j * 512 + i1]; val c = noise[j1 * 512 + i]; val d = noise[j1 * 512 + i1]
        return (a + (b - a) * u) * (1 - v) + (c + (d - c) * u) * v
    }

    /** The land and the sky as [c] sees them, w x h pixels; vx, vy is how far the camera goes while the shutter is open. */
    fun paint(out: IntArray, w: Int, h: Int, c: Cam, l: Light, t: Float, hazeFrom: Float, hazeLong: Float, quick: Boolean) {
        val f = FOCAL * w / VW
        val m = FloatArray(12); grade(l, l.night, 0f, m)
        val m0 = m[0]; val m1 = m[1]; val m2 = m[2]; val m3 = m[3] * 255; val m4 = m[4]; val m5 = m[5]; val m6 = m[6]; val m7 = m[7] * 255; val m8 = m[8]; val m9 = m[9]; val m10 = m[10]; val m11 = m[11] * 255
        val hr = l.low.red * 255; val hg = l.low.green * 255; val hb = l.low.blue * 255
        val cr = l.mist.red * 255; val cg = l.mist.green * 255; val cb = l.mist.blue * 255
        val dr = l.mid.red * 255; val dg = l.mid.green * 255; val db = l.mid.blue * 255
        for (sy in 0 until h) {
            val q = h / 2f - sy - 0.5f
            val vz = c.fz * f + c.uz * q
            val row = sy * w
            val far = if (vz < -1e-3f) c.z / -vz * f else 1e9f
            if (far > 4000f) {                                    // the sky
                val e = vz / sqrt(vz * vz + f * f)
                val k = clamp(e / 0.085f); val k2 = clamp((e - 0.085f) / 0.27f)
                val col = if (e < 0.085f) lerp(l.low, l.mid, k * k * (3 - 2 * k) * 0.999f) else lerp(l.mid, l.top, k2 * (2 - k2))
                java.util.Arrays.fill(out, row, row + w, rgb(col.red * 255, col.green * 255, col.blue * 255)); continue
            }
            val tt = c.z / -vz
            val haze = if (far < hazeFrom) 0f else 1f - exp(-(far - hazeFrom) / hazeLong)
            val along = c.z * f / (vz * vz)
            var taps = clamp(along / tt / 1.6f, 1f, 4f).roundToInt()
            var sx1 = c.hx * along / taps; var sy1 = c.hy * along / taps
            if (quick) taps = 1
            val foot = max(tt, along / taps * 0.8f)
            var lod = ln(foot * tex[0].px) / ln(2f); lod = clamp(lod, 0f, tex.size - 1.001f)
            var l0 = lod.toInt(); var fr = lod - l0
            fr = if (quick) (if (fr > 0.5f) 1f else 0f) else clamp((fr - 0.35f) / 0.4f)
            if (fr >= 1f) { l0++; fr = 0f }
            val a = tex[l0]; val b = tex[min(l0 + 1, tex.size - 1)]
            val x0 = c.x + tt * (c.fx * f + c.ux * q - c.rx * (w / 2f - 0.5f)); val y0 = c.y + tt * (c.fy * f + c.uy * q - c.ry * (w / 2f - 0.5f))
            val dx = tt * c.rx; val dy = tt * c.ry
            val fineK = if (quick) 0f else clamp(1.4f - tt * 7f)                      // the grain of the soil shows only near by
            for (sx in 0 until w) {
                val gx = x0 + dx * sx; val gy = y0 + dy * sx
                val edge = min(min(gx, MAP_W - gx), min(gy, MAP_H - gy))
                var cover = 0f; var puff = 0f
                if (edge < 46f) {
                    val n1 = soft(gx * 0.9f + t * 1.3f, gy * 0.9f)
                    cover = 1f - clamp((edge + (n1 - 0.5f) * 46f + 4f) / 24f); cover = cover * cover * (3 - 2 * cover)
                    if (cover > 0f) { val n2 = soft(gx * 2.1f - t * 2f, gy * 2.1f + 90f); puff = clamp(0.35f + (n1 - 0.45f) * 1.5f + (n2 - 0.5f) * 0.9f) }
                }
                var r = 0f; var g = 0f; var bl = 0f
                if (cover < 1f) {
                    for (k in 0 until taps) {
                        val o = k - (taps - 1) / 2f
                        val px = gx + sx1 * o; val py = gy + sy1 * o
                        val p = pick(a, px, py)
                        if (fr > 0f) { val z = pick(b, px, py); r += mix(sr, (z shr 16 and 255).toFloat(), fr); g += mix(sg, (z shr 8 and 255).toFloat(), fr); bl += mix(sb, (z and 255).toFloat(), fr) }
                        else { r += sr; g += sg; bl += sb }
                    }
                    r /= taps; g /= taps; bl /= taps
                    if (fineK > 0f) { val g1 = 1f + (soft(gx * 9f, gy * 9f) - 0.5f) * 0.20f * fineK + (soft(gx * 2.3f + 40, gy * 2.3f) - 0.5f) * 0.12f; r *= g1; g *= g1; bl *= g1 }
                    val rr = r * m0 + g * m1 + bl * m2 + m3; val gg = r * m4 + g * m5 + bl * m6 + m7; val bb = r * m8 + g * m9 + bl * m10 + m11
                    r = rr; g = gg; bl = bb
                }
                if (cover > 0f) {
                    r = mix(r, mix(cr * 0.70f + dr * 0.10f, cr, puff), cover); g = mix(g, mix(cg * 0.76f + dg * 0.12f, cg, puff), cover); bl = mix(bl, mix(cb * 0.84f + db * 0.12f, cb, puff), cover)
                }
                if (haze > 0f) { r += (hr - r) * haze; g += (hg - g) * haze; bl += (hb - bl) * haze }
                out[row + sx] = rgb(r, g, bl)
            }
        }
    }
    private var sr = 0f; private var sg = 0f; private var sb = 0f
    /** Bilinear; the colour comes back in sr, sg, sb and packed. */
    private fun pick(t: Tex, x: Float, y: Float): Int {
        val u = clamp(x * t.px - 0.5f, 0f, t.w - 1.01f); val v = clamp(y * t.px - 0.5f, 0f, t.h - 1.01f)
        val i = u.toInt(); val j = v.toInt(); val fu = u - i; val fv = v - j
        val o = j * t.w + i; val d = t.d
        val p = d[o]; val q = d[o + 1]; val r = d[o + t.w]; val s = d[o + t.w + 1]
        val a = (1 - fu) * (1 - fv); val b = fu * (1 - fv); val c = (1 - fu) * fv; val e = fu * fv
        sr = (p shr 16 and 255) * a + (q shr 16 and 255) * b + (r shr 16 and 255) * c + (s shr 16 and 255) * e
        sg = (p shr 8 and 255) * a + (q shr 8 and 255) * b + (r shr 8 and 255) * c + (s shr 8 and 255) * e
        sb = (p and 255) * a + (q and 255) * b + (r and 255) * c + (s and 255) * e
        return (sr.toInt() shl 16) or (sg.toInt() shl 8) or sb.toInt()
    }
}
internal fun rgb(r: Float, g: Float, b: Float): Int {
    val x = if (r < 0f) 0 else if (r > 255f) 255 else r.toInt(); val y = if (g < 0f) 0 else if (g > 255f) 255 else g.toInt(); val z = if (b < 0f) 0 else if (b > 255f) 255 else b.toInt()
    return (x shl 16) or (y shl 8) or z
}
internal fun fine(g: Graphics2D) {
    g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON)
    g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE)
    g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR)
    g.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON)
}

/** Something that stands on the land (or floats over it at the height z). */
internal class Stand(val x: Float, val y: Float, val z: Float, val night: Float, val reach: Float, val hazy: Boolean = true, val glow: (Awt.() -> Unit)? = null, val draw: Awt.() -> Unit)

/** Draws what stands, from the farthest to the nearest, each at its own size and in its own distance. */
internal fun stands(img: BufferedImage, c: Cam, l: Light, list: List<Stand>, hazeFrom: Float, hazeLong: Float) {
    val w = img.width; val h = img.height; val f = FOCAL * w / VW
    val g = img.createGraphics(); fine(g)
    val base = g.transform
    val seen = list.map { it to c.see(it.x, it.y, it.z, w, h, f) }.filter { (s, p) -> p[3] > 9f && p[0] > -s.reach * p[2] && p[0] < w + s.reach * p[2] && p[1] > -10f && p[1] < h + 2f * s.reach * p[2] && s.reach * p[2] > 1.2f }.sortedByDescending { it.second[3] }
    for ((s, p) in seen) {
        val haze = if (!s.hazy || p[3] < hazeFrom) 0f else 1f - exp(-(p[3] - hazeFrom) / hazeLong)
        if (haze > 0.985f) continue
        grade(l, l.night * s.night, haze, Grade.m); Grade.on = true
        Grade.fade = clamp((p[3] - 9f) / 14f)                        // what the camera passes dissolves
        g.transform = base; g.translate(p[0].toDouble(), p[1].toDouble()); g.scale(p[2].toDouble(), p[2].toDouble())
        val a = Awt(g, Size(100f, 100f), 1f)
        if (s.glow != null) { grade(l, l.night * 0.1f, haze, Grade.m); s.glow.invoke(a); grade(l, l.night * s.night, haze, Grade.m) }
        s.draw(a)
    }
    Grade.on = false; Grade.fade = 1f
    g.dispose()
}
