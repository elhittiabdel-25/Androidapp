package app.usulcards.ui

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Awt
import androidx.compose.ui.text.IntSize
import androidx.compose.ui.text.TextLayoutResult
import java.awt.Font
import java.awt.RenderingHints
import java.awt.font.FontRenderContext
import java.awt.font.TextAttribute
import java.awt.font.TextLayout
import java.awt.image.BufferedImage
import java.io.File
import kotlin.math.ceil

/** Renders scenes without Android: Render <specs.tsv> <font dir> <out dir> [steps a beat]. See render.py. */
internal const val W = 480
internal const val D = W / 300f          // a card's picture is about 300 dp wide
private val FRC = FontRenderContext(null, true, true)

internal fun measure(s: String, f: Font, c: Color): TextLayoutResult {
    val tl = if (s.isBlank()) null else TextLayout(s, mapOf(TextAttribute.FONT to f, TextAttribute.RUN_DIRECTION to TextAttribute.RUN_DIRECTION_RTL), FRC)
    val m = f.getLineMetrics(s, FRC)
    return TextLayoutResult(s, tl, c, IntSize(ceil(tl?.advance ?: 0f).toInt(), ceil(m.ascent + m.descent).toInt()), m.ascent)
}

fun main(args: Array<String>) {
    fun font(n: String, sp: Float) = Font.createFont(Font.TRUETYPE_FONT, File(args[1], "$n.ttf")).deriveFont(sp * D)
    val ui = font("plex_semibold", 11f); val naskh = font("naskh_bold", 24f); val quran = font("amiri_quran", 24f)
    val split = args.getOrNull(3)?.toInt() ?: 1
    val prophet = measure("رَسُولُ اللَّهِ ﷺ", ui, ArtInk.Gold)
    for (line in File(args[0]).readLines()) {
        val f = line.split("\t")
        val id = f[0]; val layout = f[1]
        val items = f.drop(3).map { it.split("¦") }          // kind ¦ sub ¦ side ¦ value
        fun parts(s: String) = if (s.isEmpty()) emptyList() else s.split("|").map { it.trim() }
        val tags = items.map { i -> parts(i[1]).map { measure(it, ui, ArtInk.Ivory) } }
        val bigs = if (layout !in BIG_TEXT_LAYOUTS) emptyList() else items.map { i ->
            parts(i[1]).map { measure(it, if (it.startsWith("﴿") || it.endsWith("﴾")) quran else naskh, ArtInk.Ivory) }
        }
        val extras = parts(f[2]).map { measure(it, ui, ArtInk.Gold) }
        val n = items.size
        val frames = listOf(List(n) { 0f }) + (0 until n).flatMap { k -> (1..split).map { j -> List(n) { i -> if (i < k) 1f else if (i == k) j / split.toFloat() else 0f } } }
        frames.forEachIndexed { k, beats ->
            val img = BufferedImage(W, (W / ART_ASPECT).toInt(), BufferedImage.TYPE_INT_RGB)
            val g = img.createGraphics()
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON)
            g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE)
            val s = Awt(g, Size(img.width.toFloat(), img.height.toFloat()), D)
            g.clipRect(0, 0, img.width, img.height)
            val a = ArtCtx(items.map { it[0] }, beats, 2f + 1.7f * k / split, tags, extras, items.map { it[2].toInt() }, items.map { it[3].toFloat() }, false, bigs)
            Cinema.darkFrame = false; Cinema.prophetName = prophet; Cinema.dayFrame = layout in Cinema.day
            try {
                s.throughCamera(layout, cameraProgress(beats), a.t) { drawLayout(layout, a, Color.Gray) }
                s.drawAir(layout, a.t, false)
            } catch (e: Exception) { println("$id frame $k: $e"); e.stackTrace.take(4).forEach { println("   $it") } }
            javax.imageio.ImageIO.write(img, "png", File(args[2], "%s__%02d.png".format(id, k)))
        }
    }
}
