package androidx.compose.ui.text

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Awt
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.mark
import java.awt.font.TextLayout

class IntSize(val width: Int, val height: Int)
class TextLayoutResult(val text: String, val layout: TextLayout?, val color: Color, val size: IntSize, val baseline: Float) {
    class Str(val text: String)
    class Input(val text: Str)
    val layoutInput get() = Input(Str(text))
    fun getBoundingBox(k: Int): androidx.compose.ui.geometry.Rect {
        val b = layout!!.getLogicalHighlightShape(k, k + 1).bounds2D
        return androidx.compose.ui.geometry.Rect(b.minX.toFloat(), 0f, b.maxX.toFloat(), size.height.toFloat())
    }
}

fun DrawScope.drawText(textLayoutResult: TextLayoutResult, color: Color = Color.Unspecified, topLeft: Offset = Offset.Zero, alpha: Float = 1f) {
    val g = (this as Awt).g
    if (androidx.compose.ui.graphics.drawscope.probe != null) { mark(java.awt.geom.Rectangle2D.Float(topLeft.x, topLeft.y, textLayoutResult.size.width.toFloat(), textLayoutResult.size.height.toFloat()), alpha, false, kind = 't', text = textLayoutResult.text); return }
    val c = if (color.alpha < 0f) textLayoutResult.color else color
    g.paint = c.awt(if (alpha.isNaN()) 1f else alpha)
    textLayoutResult.layout?.draw(g, topLeft.x, topLeft.y + textLayoutResult.baseline)
}
