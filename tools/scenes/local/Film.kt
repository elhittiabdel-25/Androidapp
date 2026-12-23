package app.usulcards.ui

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Awt
import java.awt.Font
import java.awt.RenderingHints
import java.awt.image.BufferedImage
import java.io.File

/** Film <spec line file> <font dir> <beats file>: raw RGB frames on standard output, one for each line of beats (the clock first). See film.py. */
object Film {
    @JvmStatic
    fun main(args: Array<String>) {
        val ui = Font.createFont(Font.TRUETYPE_FONT, File(args[1], "plex_semibold.ttf")).deriveFont(11f * D)
        val naskh = Font.createFont(Font.TRUETYPE_FONT, File(args[1], "naskh_bold.ttf")).deriveFont(24f * D)
        val f = File(args[0]).readText().trim().split("\t"); val layout = f[1]
        val items = f.drop(3).map { it.split("¦") }
        fun parts(x: String) = if (x.isEmpty()) emptyList() else x.split("|").map { it.trim() }
        val tags = items.map { i -> parts(i[1]).map { measure(it, ui, ArtInk.Ivory) } }
        val bigs = if (layout !in BIG_TEXT_LAYOUTS) emptyList() else items.map { i -> parts(i[1]).map { measure(it, naskh, ArtInk.Ivory) } }
        val extras = parts(f[2]).map { measure(it, ui, ArtInk.Gold) }
        Cinema.prophetName = measure("رَسُولُ اللَّهِ ﷺ", ui, ArtInk.Gold)
        Cinema.dayFrame = layout in Cinema.day
        val img = BufferedImage(W, (W / ART_ASPECT).toInt() / 2 * 2, BufferedImage.TYPE_3BYTE_BGR)
        val out = java.io.BufferedOutputStream(System.out, 1 shl 20)
        for (line in File(args[2]).readLines()) {
            val v = line.split(" ").map { it.toFloat() }
            val g = img.createGraphics()
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON)
            g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE)
            g.clipRect(0, 0, img.width, img.height)
            val s = Awt(g, Size(img.width.toFloat(), W / ART_ASPECT), D)
            val a = ArtCtx(items.map { it[0] }, v.drop(1), v[0], tags, extras, items.map { it[2].toInt() }, items.map { it[3].toFloat() }, false, bigs)
            s.throughCamera(layout, cameraProgress(v.drop(1)), a.t) { drawLayout(layout, a, Color.Gray) }
            s.drawAir(layout, a.t, false)
            g.dispose()
            out.write((img.raster.dataBuffer as java.awt.image.DataBufferByte).data)
        }
        out.flush()
    }
}
