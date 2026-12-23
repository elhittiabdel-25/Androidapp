@file:Suppress("unused", "UNUSED_PARAMETER")
package androidx.compose.ui.graphics

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import java.awt.LinearGradientPaint
import java.awt.MultipleGradientPaint
import java.awt.Paint
import java.awt.RadialGradientPaint
import java.awt.geom.Arc2D
import java.awt.geom.Ellipse2D
import java.awt.geom.Path2D
import java.awt.geom.Point2D
import java.awt.geom.Rectangle2D

class Color(val red: Float, val green: Float, val blue: Float, val alpha: Float = 1f) {
    override fun equals(other: Any?) = other is Color && red == other.red && green == other.green && blue == other.blue && alpha == other.alpha
    override fun hashCode() = red.hashCode() * 31 + blue.hashCode()
    fun awt(a: Float = 1f) = java.awt.Color(red.coerceIn(0f, 1f), green.coerceIn(0f, 1f), blue.coerceIn(0f, 1f), (alpha * a).coerceIn(0f, 1f))
    fun copy(alpha: Float = this.alpha, red: Float = this.red, green: Float = this.green, blue: Float = this.blue) = Color(red, green, blue, alpha)
    companion object {
        val White = Color(1f, 1f, 1f); val Black = Color(0f, 0f, 0f); val Transparent = Color(0f, 0f, 0f, 0f)
        val Unspecified = Color(0f, 0f, 0f, -1f)
        val Red = Color(1f, 0f, 0f); val Gray = Color(.53f, .53f, .53f); val DarkGray = Color(.27f, .27f, .27f); val LightGray = Color(.8f, .8f, .8f)
        val Yellow = Color(1f, 1f, 0f); val Green = Color(0f, 1f, 0f); val Blue = Color(0f, 0f, 1f)
    }
}
fun Color(color: Long): Color = Color(((color shr 16) and 255) / 255f, ((color shr 8) and 255) / 255f, (color and 255) / 255f, ((color shr 24) and 255) / 255f)
fun Color(color: Int): Color = Color(color.toLong() and 0xFFFFFFFFL)
fun Color(red: Int, green: Int, blue: Int, alpha: Int = 0xFF): Color = Color(red / 255f, green / 255f, blue / 255f, alpha / 255f)
fun lerp(start: Color, stop: Color, fraction: Float): Color {
    fun m(a: Float, b: Float) = a + (b - a) * fraction
    return Color(m(start.red, stop.red), m(start.green, stop.green), m(start.blue, stop.blue), m(start.alpha, stop.alpha))
}

class Path {
    val p = Path2D.Float(Path2D.WIND_NON_ZERO)
    private fun start() { if (p.currentPoint == null) p.moveTo(0f, 0f) }
    fun moveTo(x: Float, y: Float) = p.moveTo(x, y)
    fun lineTo(x: Float, y: Float) { start(); p.lineTo(x, y) }
    fun relativeMoveTo(dx: Float, dy: Float) { start(); p.currentPoint.let { p.moveTo(it.x + dx, it.y + dy) } }
    fun relativeLineTo(dx: Float, dy: Float) { start(); p.currentPoint.let { p.lineTo(it.x + dx, it.y + dy) } }
    fun quadraticTo(x1: Float, y1: Float, x2: Float, y2: Float) { start(); p.quadTo(x1, y1, x2, y2) }
    fun quadraticBezierTo(x1: Float, y1: Float, x2: Float, y2: Float) = quadraticTo(x1, y1, x2, y2)
    fun cubicTo(x1: Float, y1: Float, x2: Float, y2: Float, x3: Float, y3: Float) { start(); p.curveTo(x1, y1, x2, y2, x3, y3) }
    private fun arc(r: Rect, s: Float, w: Float) = Arc2D.Float(r.left, r.top, r.width, r.height, -s, -w, Arc2D.OPEN)
    fun arcTo(rect: Rect, startAngleDegrees: Float, sweepAngleDegrees: Float, forceMoveTo: Boolean) = p.append(arc(rect, startAngleDegrees, sweepAngleDegrees), !forceMoveTo && p.currentPoint != null)
    fun addOval(oval: Rect) = p.append(Ellipse2D.Float(oval.left, oval.top, oval.width, oval.height), false)
    fun addRect(rect: Rect) = p.append(Rectangle2D.Float(rect.left, rect.top, rect.width, rect.height), false)
    fun addRoundRect(r: androidx.compose.ui.geometry.RoundRect) = p.append(java.awt.geom.RoundRectangle2D.Float(r.rect.left, r.rect.top, r.rect.width, r.rect.height, 2 * r.cornerRadius.x, 2 * r.cornerRadius.y), false)
    fun addArc(oval: Rect, startAngleDegrees: Float, sweepAngleDegrees: Float) = p.append(arc(oval, startAngleDegrees, sweepAngleDegrees), false)
    fun addPath(path: Path, offset: Offset = Offset.Zero) = p.append(path.p.createTransformedShape(java.awt.geom.AffineTransform.getTranslateInstance(offset.x.toDouble(), offset.y.toDouble())), false)
    fun close() { if (p.currentPoint != null) p.closePath() }
    fun reset() = p.reset()
}

abstract class Brush {
    /** The Java2D paint over a scope of [size], with [alpha]; null draws nothing. */
    abstract fun paint(size: Size, alpha: Float): Paint?

    companion object {
        private fun even(c: List<Color>) = c.mapIndexed { i, x -> (if (c.size == 1) 0f else i / (c.size - 1f)) to x }

        /** Strictly rising stops, and a clear stop takes its neighbour's colour (as Skia's premultiplied blend looks). */
        private fun stops(s: List<Pair<Float, Color>>, alpha: Float): Pair<FloatArray, Array<java.awt.Color>> {
            val f = ArrayList<Float>(); val c = ArrayList<java.awt.Color>()
            val src = if (s.size == 1) listOf(0f to s[0].second, 1f to s[0].second) else s
            for ((i, x) in src.withIndex()) {
                var pos = x.first.coerceIn(0f, 1f)
                if (f.isNotEmpty() && pos <= f.last()) pos = Math.nextUp(f.last() + 1e-5f)
                if (pos > 1f) continue
                val col = x.second
                val near = if (col.alpha <= 0f) (src.getOrNull(i - 1)?.second?.takeIf { it.alpha > 0f } ?: src.getOrNull(i + 1)?.second ?: col).copy(alpha = 0f) else col
                f += pos; c += near.awt(alpha)
            }
            if (f.size == 1) { f += 1f; c += c[0] }
            return f.toFloatArray() to c.toTypedArray()
        }
        private fun lin(st: List<Pair<Float, Color>>, a: Offset, b: Offset, tile: TileMode) = object : Brush() {
            override fun paint(size: Size, alpha: Float): Paint? {
                fun x(v: Float) = if (v.isInfinite() || v.isNaN()) size.width else v
                fun y(v: Float) = if (v.isInfinite() || v.isNaN()) size.height else v
                val p = Point2D.Float(x(a.x), y(a.y)); val q = Point2D.Float(x(b.x), y(b.y))
                val (f, c) = stops(st, alpha)
                if (p.distance(q) < 1e-3) return c.last()
                return LinearGradientPaint(p, q, f, c, tile.awt)
            }
        }
        private fun rad(st: List<Pair<Float, Color>>, center: Offset, radius: Float, tile: TileMode) = object : Brush() {
            override fun paint(size: Size, alpha: Float): Paint? {
                val ce = if (center.x.isNaN()) size.center else center
                val r = if (radius.isInfinite()) size.minDimension / 2 else radius
                val (f, c) = stops(st, alpha)
                if (r <= 0.01f) return null
                return RadialGradientPaint(Point2D.Float(ce.x, ce.y), r, f, c, tile.awt)
            }
        }
        fun radialGradient(colors: List<Color>, center: Offset = Offset.Unspecified, radius: Float = Float.POSITIVE_INFINITY, tileMode: TileMode = TileMode.Clamp): Brush = rad(even(colors), center, radius, tileMode)
        fun radialGradient(vararg colorStops: Pair<Float, Color>, center: Offset = Offset.Unspecified, radius: Float = Float.POSITIVE_INFINITY, tileMode: TileMode = TileMode.Clamp): Brush = rad(colorStops.toList(), center, radius, tileMode)
        fun linearGradient(colors: List<Color>, start: Offset = Offset.Zero, end: Offset = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY), tileMode: TileMode = TileMode.Clamp): Brush = lin(even(colors), start, end, tileMode)
        fun linearGradient(vararg colorStops: Pair<Float, Color>, start: Offset = Offset.Zero, end: Offset = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY), tileMode: TileMode = TileMode.Clamp): Brush = lin(colorStops.toList(), start, end, tileMode)
        fun verticalGradient(colors: List<Color>, startY: Float = 0f, endY: Float = Float.POSITIVE_INFINITY, tileMode: TileMode = TileMode.Clamp): Brush = lin(even(colors), Offset(0f, startY), Offset(0f, endY), tileMode)
        fun verticalGradient(vararg colorStops: Pair<Float, Color>, startY: Float = 0f, endY: Float = Float.POSITIVE_INFINITY, tileMode: TileMode = TileMode.Clamp): Brush = lin(colorStops.toList(), Offset(0f, startY), Offset(0f, endY), tileMode)
        fun horizontalGradient(colors: List<Color>, startX: Float = 0f, endX: Float = Float.POSITIVE_INFINITY, tileMode: TileMode = TileMode.Clamp): Brush = lin(even(colors), Offset(startX, 0f), Offset(endX, 0f), tileMode)
        fun horizontalGradient(vararg colorStops: Pair<Float, Color>, startX: Float = 0f, endX: Float = Float.POSITIVE_INFINITY, tileMode: TileMode = TileMode.Clamp): Brush = lin(colorStops.toList(), Offset(startX, 0f), Offset(endX, 0f), tileMode)
        fun sweepGradient(colors: List<Color>, center: Offset = Offset.Unspecified): Brush = lin(even(colors), Offset.Zero, Offset(Float.POSITIVE_INFINITY, 0f), TileMode.Clamp)
    }
}
class ImageBitmap(val width: Int, val height: Int)
class ImageShader(val image: ImageBitmap, val x: TileMode, val y: TileMode)
/** Only the film grain uses it: left out of the local pictures. */
class ShaderBrush(val shader: ImageShader) : Brush() { override fun paint(size: Size, alpha: Float): Paint? = null }

class TileMode(val awt: MultipleGradientPaint.CycleMethod) { companion object { val Clamp = TileMode(MultipleGradientPaint.CycleMethod.NO_CYCLE); val Repeated = TileMode(MultipleGradientPaint.CycleMethod.REPEAT); val Mirror = TileMode(MultipleGradientPaint.CycleMethod.REFLECT) } }
enum class StrokeCap { Butt, Round, Square }
enum class StrokeJoin { Miter, Round, Bevel }
class PathEffect(val intervals: FloatArray, val phase: Float) { companion object { fun dashPathEffect(intervals: FloatArray, phase: Float = 0f) = PathEffect(intervals, phase) } }
class BlendMode { companion object { val SrcOver = BlendMode() } }
fun android.graphics.Bitmap.asImageBitmap() = ImageBitmap(w, h)
class Paint { var alpha = 1f }
/** A layer drawn aside and then laid over the picture at the paint's alpha. */
class Canvas(private val s: androidx.compose.ui.graphics.drawscope.Awt) {
    private val stack = ArrayList<Triple<java.awt.Graphics2D, java.awt.image.BufferedImage, Float>>()
    fun saveLayer(r: Rect, p: androidx.compose.ui.graphics.Paint) {
        val img = java.awt.image.BufferedImage(s.size.width.toInt(), s.size.height.toInt(), java.awt.image.BufferedImage.TYPE_INT_ARGB)
        val g = img.createGraphics(); g.setRenderingHints(s.g.renderingHints); g.transform = s.g.transform; g.clip = s.g.clip
        stack += Triple(s.g, img, p.alpha); s.g = g
    }
    fun restore() {
        val (g, img, al) = stack.removeAt(stack.size - 1)
        s.g = g
        val tx = g.transform; val c = g.composite
        g.transform = java.awt.geom.AffineTransform(); g.composite = java.awt.AlphaComposite.getInstance(java.awt.AlphaComposite.SRC_OVER, al.coerceIn(0f, 1f))
        g.drawImage(img, 0, 0, null); g.transform = tx; g.composite = c
    }
}
class DrawContext(val canvas: Canvas)
