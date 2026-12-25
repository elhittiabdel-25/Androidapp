package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Awt
import java.awt.AlphaComposite
import java.awt.BasicStroke
import java.awt.Font
import java.awt.GradientPaint
import java.awt.Graphics2D
import java.awt.LinearGradientPaint
import java.awt.RadialGradientPaint
import java.awt.Shape
import java.awt.font.FontRenderContext
import java.awt.font.TextAttribute
import java.awt.font.TextLayout
import java.awt.geom.*
import java.awt.image.BufferedImage
import java.awt.image.DataBufferInt
import java.io.File
import kotlin.math.*

internal typealias Ink = java.awt.Color
internal val GOLD = Ink(0xFF, 0xCB, 0x52); internal val WHITE = Ink(255, 255, 255); internal val NAVY = Ink(0x0C, 0x1B, 0x4A)
internal fun Ink.a(k: Float) = Ink(red, green, blue, (alpha * clamp(k)).roundToInt())
private val Frc = FontRenderContext(null, true, true)

internal object Type {
    private const val APP = "/home/claude/androidapp/app/src/main/res/font/"
    private fun f(p: String) = Font.createFont(Font.TRUETYPE_FONT, File(p))
    val head = f("/home/claude/promo/fonts/noto-kufi-arabic-800.ttf"); val num = f("/home/claude/promo/fonts/noto-kufi-latin-800.ttf"); val kufi = f(APP + "kufi_bold.ttf"); val plex = f(APP + "plex_semibold.ttf"); val naskh = f(APP + "naskh_bold.ttf")
    private val cache = HashMap<String, TextLayout>()
    private val shapes = java.util.IdentityHashMap<TextLayout, Path2D.Float>()
    fun shape(l: TextLayout) = shapes.getOrPut(l) { Path2D.Float(Path2D.WIND_NON_ZERO).apply { append(l.getOutline(null).getPathIterator(null), false) } }
    fun lay(s: String, f: Font, px: Float, ltr: Boolean = false) = cache.getOrPut("$s|${f.name}|$px") {
        TextLayout(s, mapOf(TextAttribute.FONT to f.deriveFont(px), TextAttribute.KERNING to TextAttribute.KERNING_ON, TextAttribute.RUN_DIRECTION to if (ltr) TextAttribute.RUN_DIRECTION_LTR else TextAttribute.RUN_DIRECTION_RTL), Frc)
    }
}
internal fun TextLayout.put(g: Graphics2D, x: Float, y: Float) { val tx = g.transform; g.translate(x.toDouble(), y.toDouble()); g.fill(Type.shape(this)); g.transform = tx }
/** Text centred on cx, its baseline at y. */
internal fun Graphics2D.mid(s: String, f: Font, px: Float, cx: Float, y: Float, ink: Ink, ltr: Boolean = false, shade: Float = 0f) {
    if (ink.alpha == 0) return
    val l = Type.lay(s, f, px, ltr)
    if (shade > 0f) { paint = Ink(4, 10, 34, (ink.alpha * shade).toInt()); l.put(this, cx - l.advance / 2, y + px * 0.045f) }
    paint = ink; l.put(this, cx - l.advance / 2, y)
}

/** One line of the script: when it is said, and when each of its words is. */
internal class Said(val s: Float, val e: Float, val w: List<Float>)
internal val script: Map<String, Said> by lazy { File("/home/claude/promo/timeline.tsv").readLines().filter { it.isNotBlank() }.associate { l -> val f = l.split("\t"); f[0] to Said(f[1].toFloat(), f[2].toFloat(), f.getOrElse(3) { "" }.split(" ").filter { it.isNotBlank() }.map { it.toFloat() }) } }

/**
 * A headline that comes word by word as it is said: lines split by |, * before a word makes it gold, #n ties a word to the
 * n-th spoken word (otherwise they follow each other).
 */
internal class Head(id: String, text: String, val sub: String, size: Float, val top: Float, val to: Float, from: Float? = null, private val font: Font = Type.head, private val lead: Float = 1.42f, private val goldAll: Boolean = false) {
    private class Tok(val l: TextLayout, val gold: Boolean, val at: Float)
    private val said = script[id]!!
    val from = from ?: (said.w.first() - 0.10f)
    private val px: Float
    private val lines: List<List<Tok>>
    init {
        var n = 0
        val raw = text.split("|").map { line -> line.split(" ").map { w0 ->
            var w = w0; val gold = w.startsWith("*"); if (gold) w = w.drop(1)
            val i = w.lastIndexOf('#'); if (i > 0) { n = w.substring(i + 1).toInt(); w = w.substring(0, i) }
            Triple(w.replace('_', ' '), gold, said.w.getOrElse(n++) { said.e }) } }
        val gap = 0.27f
        val widest = raw.maxOf { l -> l.sumOf { Type.lay(it.first, font, size).advance.toDouble() }.toFloat() + (l.size - 1) * gap * size }
        px = if (widest > 948f) size * 948f / widest else size
        lines = raw.map { l -> l.map { Tok(Type.lay(it.first, font, px), it.second || goldAll, it.third) } }
    }
    val bottom get() = top + px * (0.98f + (lines.size - 1) * lead)
    fun draw(g: Graphics2D, t: Float) {
        if (t < from || t > to) return
        val out = 1f - ramp(t, to - 0.22f, to); val rise = (1f - out) * -26f
        lines.forEachIndexed { k, l ->
            val y = top + px * (0.98f + k * lead) + rise
            var x = 540f + (l.sumOf { it.l.advance.toDouble() }.toFloat() + (l.size - 1) * 0.27f * px) / 2
            for (w in l) {
                x -= w.l.advance
                val u = outCubic((t - w.at + 0.10f) / 0.30f)
                if (u > 0f) {
                    val a = u * out; val dy = (1f - u) * 34f
                    g.paint = Ink(4, 10, 34, (150 * a).toInt()); w.l.put(g, x, y + dy + px * 0.05f)
                    g.paint = (if (w.gold) GOLD else WHITE).a(a); w.l.put(g, x, y + dy)
                }
                x -= 0.27f * px
            }
        }
        val a = ramp(t, from + 0.12f, from + 0.42f) * out
        if (a > 0f && sub.isNotEmpty()) sub.split("|").forEachIndexed { k, s -> g.mid(s, Type.plex, 38f, 540f, bottom + 78f + k * 50f + rise, WHITE.a(0.94f * a), true, 0.75f) }
    }
}

// ------------------------------------------------------------------ pictures

internal fun area(src: BufferedImage, w: Int, h: Int): BufferedImage {
    val s = if (src.type == BufferedImage.TYPE_INT_ARGB) src else BufferedImage(src.width, src.height, BufferedImage.TYPE_INT_ARGB).also { it.createGraphics().drawImage(src, 0, 0, null) }
    val a = (s.raster.dataBuffer as DataBufferInt).data; val sw = s.width; val sh = s.height
    val mid = FloatArray(w * sh * 4); val kx = sw / w.toFloat()
    for (x in 0 until w) { val from = x * kx; val to = (x + 1) * kx; val i0 = from.toInt(); val i1 = min(sw - 1, ceil(to).toInt() - 1)
        for (i in i0..i1) { val c = (min(to, i + 1f) - max(from, i.toFloat())) / kx; if (c <= 0f) continue
            for (y in 0 until sh) { val p = a[y * sw + i]; val al = (p ushr 24) * c; val o = (y * w + x) * 4; mid[o] += al; mid[o + 1] += (p shr 16 and 255) * al; mid[o + 2] += (p shr 8 and 255) * al; mid[o + 3] += (p and 255) * al } } }
    val out = BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB); val d = (out.raster.dataBuffer as DataBufferInt).data; val ky = sh / h.toFloat(); val acc = FloatArray(4)
    for (y in 0 until h) { val from = y * ky; val to = (y + 1) * ky; val i0 = from.toInt(); val i1 = min(sh - 1, ceil(to).toInt() - 1)
        for (x in 0 until w) { acc.fill(0f)
            for (i in i0..i1) { val c = (min(to, i + 1f) - max(from, i.toFloat())) / ky; if (c <= 0f) continue; val o = (i * w + x) * 4; for (q in 0..3) acc[q] += mid[o + q] * c }
            val al = acc[0]; if (al > 0f) d[y * w + x] = (min(255f, al + .5f).toInt() shl 24) or (min(255f, acc[1] / al + .5f).toInt() shl 16) or (min(255f, acc[2] / al + .5f).toInt() shl 8) or min(255f, acc[3] / al + .5f).toInt() } }
    return out
}
internal object Shots {
    private val raw = HashMap<String, BufferedImage>(); private val cut = HashMap<String, BufferedImage>()
    fun full(n: String) = raw.getOrPut(n) { javax.imageio.ImageIO.read(File("/home/claude/promo/shots/$n.png")) }
    /** The screen [w] pixels wide. */
    fun at(n: String, w: Int) = cut.getOrPut("$n|$w") { full(n).let { area(it, w, (it.height * w / it.width.toFloat()).roundToInt()) } }
}
internal fun blurred(w: Int, h: Int, r: Int, draw: Graphics2D.() -> Unit): BufferedImage {      // drawn at a quarter, three box blurs
    val q = 4; val sw = w / q; val sh = h / q; val img = BufferedImage(sw, sh, BufferedImage.TYPE_INT_ARGB)
    img.createGraphics().apply { fine(this); scale(1.0 / q, 1.0 / q); draw() }
    val d = (img.raster.dataBuffer as DataBufferInt).data; val a = FloatArray(sw * sh) { (d[it] ushr 24).toFloat() }; val b = FloatArray(sw * sh); val k = max(1, r / q)
    repeat(3) {
        for (y in 0 until sh) { var s = 0f; for (x in -k until sw) { if (x + k < sw) s += a[y * sw + x + k]; if (x - k - 1 >= 0) s -= a[y * sw + x - k - 1]; if (x >= 0) b[y * sw + x] = s / (2 * k + 1) } }
        for (x in 0 until sw) { var s = 0f; for (y in -k until sh) { if (y + k < sh) s += b[(y + k) * sw + x]; if (y - k - 1 >= 0) s -= b[(y - k - 1) * sw + x]; if (y >= 0) a[y * sw + x] = s / (2 * k + 1) } }
    }
    val rgb = d.firstOrNull { it ushr 24 > 0 }?.and(0xFFFFFF) ?: 0
    for (i in d.indices) d[i] = (a[i].toInt() shl 24) or rgb
    return img
}

internal const val SCREEN = 612                       // the phone's screen, in pixels of the frame
internal const val BAND = 40                          // the strip of the clock over the app
internal val SCREEN_H = (SCREEN * 820f / 392f).roundToInt()
private val phoneShade by lazy { blurred(900, 1600, 46) { color = Ink(2, 6, 24, 255); fill(RoundRectangle2D.Float(120f, 110f, SCREEN + 48f, SCREEN_H + BAND + 48f, 150f, 150f)) } }

internal fun Graphics2D.at(k: Float, block: Graphics2D.() -> Unit) { if (k <= 0f) return; val c = composite; composite = AlphaComposite.getInstance(AlphaComposite.SRC_OVER, clamp(k)); block(); composite = c }
internal fun Graphics2D.keep(block: Graphics2D.() -> Unit) { val tx = transform; val cl = clip; block(); transform = tx; clip = cl }

/** The phone, the top of its screen's middle at x, y; [content] draws the app from 0, 0 to SCREEN x SCREEN_H. */
internal fun Graphics2D.phone(x: Float, y: Float, k: Float, band: Ink, content: Graphics2D.() -> Unit) = keep {
    translate(x.toDouble(), y.toDouble()); scale(k.toDouble(), k.toDouble()); translate(-SCREEN / 2.0, 0.0)
    at(0.62f) { drawImage(phoneShade, -144, -96, 900, 1600, null) }
    val body = RoundRectangle2D.Float(-15f, -15f, SCREEN + 30f, SCREEN_H + BAND + 30f, 116f, 116f)
    paint = LinearGradientPaint(0f, 0f, SCREEN.toFloat(), 0f, floatArrayOf(0f, 0.08f, 0.5f, 0.92f, 1f), arrayOf(Ink(0x8D, 0x9C, 0xC4), Ink(0x2A, 0x36, 0x5E), Ink(0x1A, 0x23, 0x42), Ink(0x2A, 0x36, 0x5E), Ink(0x8D, 0x9C, 0xC4))); fill(body)
    paint = Ink(5, 8, 20); fill(RoundRectangle2D.Float(-10f, -10f, SCREEN + 20f, SCREEN_H + BAND + 20f, 108f, 108f))
    keep {
        clip(RoundRectangle2D.Float(0f, 0f, SCREEN.toFloat(), SCREEN_H + BAND.toFloat(), 90f, 90f))
        paint = band; fill(Rectangle2D.Float(0f, 0f, SCREEN.toFloat(), SCREEN_H + BAND + 1f))
        keep { translate(0, BAND); content() }
    }
    val dark = band.red + band.green + band.blue < 330
    val ink = if (dark) Ink(230, 236, 250) else Ink(40, 50, 80)
    Type.lay("9:41", Type.plex, 21f, true).let { paint = ink; it.draw(this, 40f, 29f) }
    paint = ink; stroke = BasicStroke(1.8f); draw(RoundRectangle2D.Float(SCREEN - 72f, 14f, 28f, 14f, 6f, 6f)); fill(RoundRectangle2D.Float(SCREEN - 69.5f, 16.5f, 19f, 9f, 3f, 3f)); fill(Rectangle2D.Float(SCREEN - 42.5f, 18.5f, 2.5f, 5f))
    paint = Ink(5, 8, 20); fill(Ellipse2D.Float(SCREEN / 2f - 11f, 9f, 22f, 22f)); paint = Ink(30, 40, 72); fill(Ellipse2D.Float(SCREEN / 2f - 4.5f, 15.5f, 9f, 9f))
}

/** The app's icon, [s] wide, its middle at x, y. */
internal fun Graphics2D.icon(x: Float, y: Float, s: Float, turn: Float = 1f) = keep {
    translate((x - s / 2).toDouble(), (y - s / 2).toDouble()); val k = s / 84.0; scale(k, k); translate(-12.0, -12.0)
    val sq = RoundRectangle2D.Float(12f, 12f, 84f, 84f, 40f, 40f)
    paint = GradientPaint(12f, 12f, Ink(0x3A, 0x64, 0xD2), 96f, 96f, Ink(0x17, 0x2E, 0x6E)); fill(sq)
    paint = Ink(255, 255, 255, 60); stroke = BasicStroke(0.7f); draw(sq)
    keep {
        rotate(-2.0 * PI * (1 - turn), 54.0, 54.0)
        paint = Ink(0xE5, 0xB5, 0x4B); stroke = BasicStroke(4.32f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND)
        draw(Arc2D.Float(31.2f, 31.2f, 45.6f, 45.6f, 30f, -300f, Arc2D.OPEN))
        fill(Path2D.Float().apply { moveTo(61.2f, 31.2f); lineTo(52.8f, 24.96f); lineTo(52.8f, 37.44f); closePath() })
    }
    paint = WHITE; fill(Rectangle2D.Float(45.09f, 45.09f, 17.82f, 17.82f)); fill(Path2D.Float().apply { moveTo(54f, 41.4f); lineTo(66.6f, 54f); lineTo(54f, 66.6f); lineTo(41.4f, 54f); closePath() })
    paint = Ink(0xE5, 0xB5, 0x4B); fill(Ellipse2D.Float(50.88f, 50.88f, 6.24f, 6.24f))
}
/** «Re-Iman» as in the app's own header: Re in gold. */
internal fun Graphics2D.wordmark(cx: Float, y: Float, px: Float, a: Float, ink: Ink = WHITE) {
    val p = Type.lay("Re", Type.plex, px, true); val q = Type.lay("-Iman", Type.plex, px, true); val x = cx - (p.advance + q.advance) / 2
    paint = Ink(4, 10, 34, (130 * a).toInt()); p.draw(this, x, y + px * .04f); q.draw(this, x + p.advance, y + px * .04f)
    paint = GOLD.a(a); p.draw(this, x, y); paint = ink.a(a); q.draw(this, x + p.advance, y)
}
internal fun Graphics2D.finger(x: Float, y: Float, k: Float) {          // 0 to 1: it comes, presses, and spreads away
    if (k <= 0f || k >= 1f) return
    val press = ramp(k, 0f, 0.45f); val gone = ramp(k, 0.55f, 1f)
    val r = mix(54f, 34f, press)
    paint = Ink(255, 203, 82, (210 * (1 - gone) * press).toInt()); fill(Ellipse2D.Float(x - r, y - r, 2 * r, 2 * r))
    paint = Ink(255, 255, 255, (235 * (1 - gone) * press).toInt()); stroke = BasicStroke(5f); draw(Ellipse2D.Float(x - r, y - r, 2 * r, 2 * r))
    val q = mix(34f, 110f, gone); paint = Ink(255, 203, 82, (200 * gone * (1 - gone)).toInt() * 1); stroke = BasicStroke(6f); draw(Ellipse2D.Float(x - q, y - q, 2 * q, 2 * q))
}
internal fun Graphics2D.scope(w: Float = 1080f, h: Float = 1920f, density: Float = 1f, block: Awt.() -> Unit) = Awt(this, Size(w, h), density).block()
