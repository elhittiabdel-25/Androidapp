package androidx.compose.ui.graphics.drawscope

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import java.awt.BasicStroke
import java.awt.Graphics2D
import java.awt.Paint
import java.awt.Shape
import java.awt.geom.Arc2D
import java.awt.geom.Ellipse2D
import java.awt.geom.Line2D
import java.awt.geom.Rectangle2D
import java.awt.geom.RoundRectangle2D
import kotlin.math.max

sealed class DrawStyle
object Fill : DrawStyle()
class Stroke(val width: Float = 0f, val miter: Float = 4f, val cap: StrokeCap = StrokeCap.Butt, val join: StrokeJoin = StrokeJoin.Miter, val pathEffect: PathEffect? = null) : DrawStyle()

private fun rest(s: Size, o: Offset) = Size(s.width - o.x, s.height - o.y)

interface DrawTransform {
    val size: Size
    val center: Offset
    fun scale(scaleX: Float, scaleY: Float, pivot: Offset = center)
    fun rotate(degrees: Float, pivot: Offset = center)
    fun translate(left: Float = 0f, top: Float = 0f)
    fun clipRect(left: Float = 0f, top: Float = 0f, right: Float = size.width, bottom: Float = size.height)
}
fun DrawTransform.scale(scale: Float, pivot: Offset = center) = scale(scale, scale, pivot)

interface DrawScope {
    val density: Float
    val size: Size
    val center: Offset get() = size.center
    val drawContext: androidx.compose.ui.graphics.DrawContext
    fun drawLine(color: Color, start: Offset, end: Offset, strokeWidth: Float = 1f, cap: StrokeCap = StrokeCap.Butt, pathEffect: PathEffect? = null, alpha: Float = 1f)
    fun drawLine(brush: Brush, start: Offset, end: Offset, strokeWidth: Float = 1f, cap: StrokeCap = StrokeCap.Butt, pathEffect: PathEffect? = null, alpha: Float = 1f)
    fun drawCircle(color: Color, radius: Float = size.minDimension / 2, center: Offset = this.center, alpha: Float = 1f, style: DrawStyle = Fill, blendMode: BlendMode = BlendMode.SrcOver)
    fun drawCircle(brush: Brush, radius: Float = size.minDimension / 2, center: Offset = this.center, alpha: Float = 1f, style: DrawStyle = Fill, blendMode: BlendMode = BlendMode.SrcOver)
    fun drawRect(color: Color, topLeft: Offset = Offset.Zero, size: Size = rest(this.size, topLeft), alpha: Float = 1f, style: DrawStyle = Fill, blendMode: BlendMode = BlendMode.SrcOver)
    fun drawRect(brush: Brush, topLeft: Offset = Offset.Zero, size: Size = rest(this.size, topLeft), alpha: Float = 1f, style: DrawStyle = Fill, blendMode: BlendMode = BlendMode.SrcOver)
    fun drawRoundRect(color: Color, topLeft: Offset = Offset.Zero, size: Size = rest(this.size, topLeft), cornerRadius: CornerRadius = CornerRadius.Zero, style: DrawStyle = Fill, alpha: Float = 1f, blendMode: BlendMode = BlendMode.SrcOver)
    fun drawRoundRect(brush: Brush, topLeft: Offset = Offset.Zero, size: Size = rest(this.size, topLeft), cornerRadius: CornerRadius = CornerRadius.Zero, alpha: Float = 1f, style: DrawStyle = Fill, blendMode: BlendMode = BlendMode.SrcOver)
    fun drawOval(color: Color, topLeft: Offset = Offset.Zero, size: Size = rest(this.size, topLeft), alpha: Float = 1f, style: DrawStyle = Fill, blendMode: BlendMode = BlendMode.SrcOver)
    fun drawOval(brush: Brush, topLeft: Offset = Offset.Zero, size: Size = rest(this.size, topLeft), alpha: Float = 1f, style: DrawStyle = Fill, blendMode: BlendMode = BlendMode.SrcOver)
    fun drawPath(path: Path, color: Color, alpha: Float = 1f, style: DrawStyle = Fill, blendMode: BlendMode = BlendMode.SrcOver)
    fun drawPath(path: Path, brush: Brush, alpha: Float = 1f, style: DrawStyle = Fill, blendMode: BlendMode = BlendMode.SrcOver)
    fun drawArc(color: Color, startAngle: Float, sweepAngle: Float, useCenter: Boolean, topLeft: Offset = Offset.Zero, size: Size = rest(this.size, topLeft), alpha: Float = 1f, style: DrawStyle = Fill, blendMode: BlendMode = BlendMode.SrcOver)
    fun drawArc(brush: Brush, startAngle: Float, sweepAngle: Float, useCenter: Boolean, topLeft: Offset = Offset.Zero, size: Size = rest(this.size, topLeft), alpha: Float = 1f, style: DrawStyle = Fill, blendMode: BlendMode = BlendMode.SrcOver)
}

/** What was drawn, for the framing table (Frames.kt): device bounds and strength of each call. */
class Mark(val x0: Double, val y0: Double, val x1: Double, val y1: Double, val alpha: Float, val kind: Char = 's', val text: String = "")
var probe: ArrayList<Mark>? = null
var probeTx: java.awt.geom.AffineTransform? = null
fun Awt.mark(r: java.awt.geom.Rectangle2D, alpha: Float, soft: Boolean, grow: Double = 0.0, kind: Char = 's', text: String = "") {
    val l = probe ?: return
    if (l.isEmpty()) probeTx = java.awt.geom.AffineTransform(g.transform)
    // a glow counts as its bright core only
    val k = if (soft) 0.28 else 0.0
    val b = java.awt.geom.Rectangle2D.Double(r.x + r.width * k - grow, r.y + r.height * k - grow, r.width * (1 - 2 * k) + 2 * grow, r.height * (1 - 2 * k) + 2 * grow)
    val d = g.transform.createTransformedShape(b).bounds2D
    l += Mark(d.minX, d.minY, d.maxX, d.maxY, alpha, kind, text)
}

class Awt(var g: Graphics2D, override val size: Size, override val density: Float) : DrawScope, DrawTransform {
    override val center: Offset get() = size.center
    override val drawContext by lazy { androidx.compose.ui.graphics.DrawContext(androidx.compose.ui.graphics.Canvas(this)) }
    override fun scale(scaleX: Float, scaleY: Float, pivot: Offset) { g.translate(pivot.x.toDouble(), pivot.y.toDouble()); g.scale(scaleX.toDouble(), scaleY.toDouble()); g.translate(-pivot.x.toDouble(), -pivot.y.toDouble()) }
    override fun rotate(degrees: Float, pivot: Offset) = g.rotate(Math.toRadians(degrees.toDouble()), pivot.x.toDouble(), pivot.y.toDouble())
    override fun translate(left: Float, top: Float) = g.translate(left.toDouble(), top.toDouble())
    override fun clipRect(left: Float, top: Float, right: Float, bottom: Float) = g.clip(Rectangle2D.Float(left, top, right - left, bottom - top))

    private fun paint(s: Shape, p: Paint?, st: DrawStyle) {
        if (probe != null) { mark(s.bounds2D, if (p is java.awt.Color) p.alpha / 255f else if (p == null) 0f else 0.3f, p is java.awt.RadialGradientPaint, if (st is Stroke) st.width / 2.0 else 0.0, if (s is RoundRectangle2D) 'r' else if (p is java.awt.RadialGradientPaint) 'g' else 's'); return }
        if (p == null) return
        g.paint = p
        when (st) {
            is Fill -> g.fill(s)
            is Stroke -> {
                val cap = when (st.cap) { StrokeCap.Butt -> BasicStroke.CAP_BUTT; StrokeCap.Round -> BasicStroke.CAP_ROUND; else -> BasicStroke.CAP_SQUARE }
                val join = when (st.join) { StrokeJoin.Miter -> BasicStroke.JOIN_MITER; StrokeJoin.Round -> BasicStroke.JOIN_ROUND; else -> BasicStroke.JOIN_BEVEL }
                val w = max(0f, st.width)
                val fx = st.pathEffect
                g.stroke = if (fx == null || fx.intervals.sum() <= 0f) BasicStroke(w, cap, join, max(1f, st.miter))
                else { val tot = fx.intervals.sum(); BasicStroke(w, cap, join, max(1f, st.miter), fx.intervals, ((fx.phase % tot) + tot) % tot) }
                g.draw(s)
            }
        }
    }
    private fun a(x: Float) = if (x.isNaN()) 0f else x.coerceIn(0f, 1f)
    private fun c(s: Shape, col: Color, al: Float, st: DrawStyle) = paint(s, col.awt(a(al)), st)
    private fun b(s: Shape, br: Brush, al: Float, st: DrawStyle) = paint(s, br.paint(size, a(al)), st)
    private fun circle(o: Offset, r: Float) = Ellipse2D.Float(o.x - r, o.y - r, 2 * r, 2 * r)
    private fun rect(o: Offset, s: Size) = Rectangle2D.Float(o.x, o.y, max(0f, s.width), max(0f, s.height))
    private fun rr(o: Offset, s: Size, k: CornerRadius) = RoundRectangle2D.Float(o.x, o.y, max(0f, s.width), max(0f, s.height), 2 * k.x, 2 * k.y)
    private fun oval(o: Offset, s: Size) = Ellipse2D.Float(o.x, o.y, max(0f, s.width), max(0f, s.height))
    private fun arc(o: Offset, s: Size, st: Float, sw: Float, u: Boolean) = Arc2D.Float(o.x, o.y, s.width, s.height, -st, -sw, if (u) Arc2D.PIE else Arc2D.OPEN)

    override fun drawLine(color: Color, start: Offset, end: Offset, strokeWidth: Float, cap: StrokeCap, pathEffect: PathEffect?, alpha: Float) = c(Line2D.Float(start.x, start.y, end.x, end.y), color, alpha, Stroke(strokeWidth, cap = cap, pathEffect = pathEffect))
    override fun drawLine(brush: Brush, start: Offset, end: Offset, strokeWidth: Float, cap: StrokeCap, pathEffect: PathEffect?, alpha: Float) = b(Line2D.Float(start.x, start.y, end.x, end.y), brush, alpha, Stroke(strokeWidth, cap = cap, pathEffect = pathEffect))
    override fun drawCircle(color: Color, radius: Float, center: Offset, alpha: Float, style: DrawStyle, blendMode: BlendMode) = c(circle(center, radius), color, alpha, style)
    override fun drawCircle(brush: Brush, radius: Float, center: Offset, alpha: Float, style: DrawStyle, blendMode: BlendMode) = b(circle(center, radius), brush, alpha, style)
    override fun drawRect(color: Color, topLeft: Offset, size: Size, alpha: Float, style: DrawStyle, blendMode: BlendMode) = c(rect(topLeft, size), color, alpha, style)
    override fun drawRect(brush: Brush, topLeft: Offset, size: Size, alpha: Float, style: DrawStyle, blendMode: BlendMode) = b(rect(topLeft, size), brush, alpha, style)
    override fun drawRoundRect(color: Color, topLeft: Offset, size: Size, cornerRadius: CornerRadius, style: DrawStyle, alpha: Float, blendMode: BlendMode) = c(rr(topLeft, size, cornerRadius), color, alpha, style)
    override fun drawRoundRect(brush: Brush, topLeft: Offset, size: Size, cornerRadius: CornerRadius, alpha: Float, style: DrawStyle, blendMode: BlendMode) = b(rr(topLeft, size, cornerRadius), brush, alpha, style)
    override fun drawOval(color: Color, topLeft: Offset, size: Size, alpha: Float, style: DrawStyle, blendMode: BlendMode) = c(oval(topLeft, size), color, alpha, style)
    override fun drawOval(brush: Brush, topLeft: Offset, size: Size, alpha: Float, style: DrawStyle, blendMode: BlendMode) = b(oval(topLeft, size), brush, alpha, style)
    override fun drawPath(path: Path, color: Color, alpha: Float, style: DrawStyle, blendMode: BlendMode) = c(path.p, color, alpha, style)
    override fun drawPath(path: Path, brush: Brush, alpha: Float, style: DrawStyle, blendMode: BlendMode) = b(path.p, brush, alpha, style)
    override fun drawArc(color: Color, startAngle: Float, sweepAngle: Float, useCenter: Boolean, topLeft: Offset, size: Size, alpha: Float, style: DrawStyle, blendMode: BlendMode) = c(arc(topLeft, size, startAngle, sweepAngle, useCenter), color, alpha, style)
    override fun drawArc(brush: Brush, startAngle: Float, sweepAngle: Float, useCenter: Boolean, topLeft: Offset, size: Size, alpha: Float, style: DrawStyle, blendMode: BlendMode) = b(arc(topLeft, size, startAngle, sweepAngle, useCenter), brush, alpha, style)
}

fun DrawScope.withTransform(transformBlock: DrawTransform.() -> Unit, drawBlock: DrawScope.() -> Unit) {
    val s = this as Awt
    val tx = s.g.transform; val clip = s.g.clip
    s.transformBlock(); s.drawBlock()
    s.g.transform = tx; s.g.clip = clip
}
fun DrawScope.rotate(degrees: Float, pivot: Offset = center, block: DrawScope.() -> Unit) = withTransform({ rotate(degrees, pivot) }, block)
fun DrawScope.scale(scale: Float, pivot: Offset = center, block: DrawScope.() -> Unit) = withTransform({ scale(scale, scale, pivot) }, block)
fun DrawScope.scale(scaleX: Float, scaleY: Float, pivot: Offset = center, block: DrawScope.() -> Unit) = withTransform({ scale(scaleX, scaleY, pivot) }, block)
fun DrawScope.translate(left: Float = 0f, top: Float = 0f, block: DrawScope.() -> Unit) = withTransform({ translate(left, top) }, block)
fun DrawScope.clipRect(left: Float = 0f, top: Float = 0f, right: Float = size.width, bottom: Float = size.height, block: DrawScope.() -> Unit) = withTransform({ clipRect(left, top, right, bottom) }, block)
fun DrawScope.clipPath(path: Path, block: DrawScope.() -> Unit) = withTransform({ (this as Awt).g.clip(path.p) }, block)
