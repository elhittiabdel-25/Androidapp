@file:Suppress("unused", "UNUSED_PARAMETER")
@file:JvmName("GeoKt")
package androidx.compose.ui.geometry

import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.min

/** Compose's geometry for the local scene renderer (tools/scenes/local): same names, drawn with Java2D. */
data class Offset(val x: Float, val y: Float) {
    operator fun plus(o: Offset) = Offset(x + o.x, y + o.y)
    operator fun minus(o: Offset) = Offset(x - o.x, y - o.y)
    operator fun times(f: Float) = Offset(x * f, y * f)
    operator fun div(f: Float) = Offset(x / f, y / f)
    operator fun unaryMinus() = Offset(-x, -y)
    fun getDistance(): Float = hypot(x, y)
    fun getDistanceSquared(): Float = x * x + y * y
    companion object { val Zero = Offset(0f, 0f); val Unspecified = Offset(Float.NaN, Float.NaN) }
}
fun lerp(start: Offset, stop: Offset, fraction: Float) = start + (stop - start) * fraction
data class Size(val width: Float, val height: Float) {
    val minDimension: Float get() = min(width, height)
    val maxDimension: Float get() = max(width, height)
    operator fun times(f: Float) = Size(width * f, height * f)
    operator fun div(f: Float) = Size(width / f, height / f)
    val center: Offset get() = Offset(width / 2, height / 2)
    companion object { val Zero = Size(0f, 0f); val Unspecified = Size(Float.NaN, Float.NaN) }
}
data class CornerRadius(val x: Float, val y: Float = x) { companion object { val Zero = CornerRadius(0f, 0f) } }
data class Rect(val left: Float, val top: Float, val right: Float, val bottom: Float) {
    val center: Offset get() = Offset((left + right) / 2, (top + bottom) / 2)
    val width: Float get() = right - left
    val height: Float get() = bottom - top
    val topLeft: Offset get() = Offset(left, top)
    val bottomRight: Offset get() = Offset(right, bottom)
    val size: Size get() = Size(width, height)
}
class RoundRect(val rect: Rect, val cornerRadius: CornerRadius) {
    constructor(rect: Rect, radiusX: Float, radiusY: Float) : this(rect, CornerRadius(radiusX, radiusY))
    constructor(left: Float, top: Float, right: Float, bottom: Float, cornerRadius: CornerRadius) : this(Rect(left, top, right, bottom), cornerRadius)
}
fun Rect(offset: Offset, size: Size) = Rect(offset.x, offset.y, offset.x + size.width, offset.y + size.height)
fun Rect(topLeft: Offset, bottomRight: Offset) = Rect(topLeft.x, topLeft.y, bottomRight.x, bottomRight.y)
fun Rect(center: Offset, radius: Float) = Rect(center.x - radius, center.y - radius, center.x + radius, center.y + radius)
