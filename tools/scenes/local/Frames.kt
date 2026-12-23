package app.usulcards.ui

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Awt
import androidx.compose.ui.graphics.drawscope.Mark
import androidx.compose.ui.graphics.drawscope.probe
import androidx.compose.ui.graphics.drawscope.probeTx
import java.awt.Font
import java.awt.geom.Point2D
import java.awt.image.BufferedImage
import java.io.File

/** Frames <specs.tsv> <font dir>: for every beat, the box (in parts of the picture) of what it draws over its setting. See worlds.py. */
object Frames {
    @JvmStatic
    fun main(args: Array<String>) {
        fun font(n: String, sp: Float) = Font.createFont(Font.TRUETYPE_FONT, File(args[1], "$n.ttf")).deriveFont(sp * D)
        val ui = font("plex_semibold", 11f); val naskh = font("naskh_bold", 24f); val quran = font("amiri_quran", 24f)
        val h = (W / ART_ASPECT).toInt()
        val s = Awt(BufferedImage(W, h, BufferedImage.TYPE_INT_RGB).createGraphics(), Size(W.toFloat(), h.toFloat()), D)
        Cinema.prophetName = measure("رَسُولُ اللَّهِ ﷺ", ui, ArtInk.Gold)
        for (line in File(args[0]).readLines()) {
            val f = line.split("\t"); val layout = f[1]
            val items = f.drop(3).map { it.split("¦") }
            fun parts(x: String) = if (x.isEmpty()) emptyList() else x.split("|").map { it.trim() }
            val tags = items.map { i -> parts(i[1]).map { measure(it, ui, ArtInk.Ivory) } }
            val bigs = if (layout !in BIG_TEXT_LAYOUTS) emptyList() else items.map { i -> parts(i[1]).map { measure(it, if (it.startsWith("﴿") || it.endsWith("﴾")) quran else naskh, ArtInk.Ivory) } }
            val extras = parts(f[2]).map { measure(it, ui, ArtInk.Gold) }
            fun shoot(beats: List<Float>): List<Mark> {
                val l = ArrayList<Mark>(); probe = l
                val a = ArtCtx(items.map { it[0] }, beats, 3f, tags, extras, items.map { it[2].toInt() }, items.map { it[3].toFloat() }, false, bigs)
                Cinema.dayFrame = layout in Cinema.day
                s.throughCamera(layout, cameraProgress(beats), a.t) { drawLayout(layout, a, Color.Gray) }
                probe = null
                return l
            }
            val n = items.size
            val under = shoot(List(n) { 0f }).size
            val out = StringBuilder(f[0]).append('\t').append(layout)
            for (k in 0 until n) {
                var x0 = 1.0; var y0 = 1.0; var x1 = 0.0; var y1 = 0.0
                for (p in listOf(0.3f, 0.45f, 0.6f, 0.8f, 1f)) {
                    val all = shoot(List(n) { i -> if (i < k) 1f else if (i == k) p else 0f })
                    val inv = probeTx!!.createInverse()
                    for (m in all.drop(under)) {
                        if (m.alpha < 0.07f) continue
                        val u = inv.transform(Point2D.Double(m.x0, m.y0), null); val v = inv.transform(Point2D.Double(m.x1, m.y1), null)
                        val a = u.x / W; val b = u.y / h; val c = v.x / W; val d = v.y / h
                        if (c - a > 0.93 || d - b > 0.93 || c < 0.0 || a > 1.0 || d < 0.0 || b > 1.0) continue
                        x0 = minOf(x0, maxOf(0.0, a)); y0 = minOf(y0, maxOf(0.0, b)); x1 = maxOf(x1, minOf(1.0, c)); y1 = maxOf(y1, minOf(1.0, d))
                    }
                }
                out.append("\t%.3f,%.3f,%.3f,%.3f".format(x0, y0, x1, y1))
            }
            println(out)
        }
    }
}
