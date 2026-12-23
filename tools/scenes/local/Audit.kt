package app.usulcards.ui

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Awt
import androidx.compose.ui.graphics.drawscope.Mark
import androidx.compose.ui.graphics.drawscope.probe
import java.awt.Font
import java.awt.image.BufferedImage
import java.io.File

/**
 * Audit <specs.tsv> <font dir>: for every beat, how many things it draws besides its tags (0: only words); then, after a
 * bar, the moment of the beat (0 to 1) when each of its tags has come up, -1 for one that never does.
 */
object Audit {
    @JvmStatic
    fun main(args: Array<String>) {
        val ui = Font.createFont(Font.TRUETYPE_FONT, File(args[1], "plex_semibold.ttf")).deriveFont(11f * D)
        val h = (W / ART_ASPECT).toInt()
        val s = Awt(BufferedImage(W, h, BufferedImage.TYPE_INT_RGB).createGraphics(), Size(W.toFloat(), h.toFloat()), D)
        Cinema.prophetName = measure("رسول الله", ui, ArtInk.Gold)
        for (line in File(args[0]).readLines()) {
            val f = line.split("\t"); val layout = f[1]
            val items = f.drop(3).map { it.split("¦") }
            fun parts(x: String) = if (x.isEmpty()) emptyList() else x.split("|").map { it.trim() }
            val tags = items.map { i -> parts(i[1]).map { measure(it, ui, ArtInk.Ivory) } }
            val n = items.size
            fun shoot(beats: List<Float>): List<Mark> {
                val l = ArrayList<Mark>(); probe = l
                val a = ArtCtx(items.map { it[0] }, beats, 3f, tags, parts(f[2]).map { measure(it, ui, ArtInk.Gold) }, items.map { it[2].toInt() }, items.map { it[3].toFloat() }, false, tags)
                s.throughCamera(layout, cameraProgress(beats), a.t) { drawLayout(layout, a, Color.Gray) }
                probe = null
                return l
            }
            val under = shoot(List(n) { 0f }).size
            val out = StringBuilder(f[0])
            for (k in 0 until n) {
                var most = 0
                for (p in listOf(0.5f, 1f)) {
                    val l = shoot(List(n) { i -> if (i < k) 1f else if (i == k) p else 0f }).drop(under).filter { it.alpha > 0.07f }
                    var c = 0
                    for ((i, m) in l.withIndex()) {
                        val big = m.x1 - m.x0 > W * 0.9 || m.y1 - m.y0 > h * 0.9
                        val tag = m.kind == 't' || m.kind == 'r' && (l.getOrNull(i + 1)?.kind == 't' || l.getOrNull(i + 2)?.kind == 't')
                        if (!big && !tag && m.kind != 'g') c++
                    }
                    most = maxOf(most, c)
                }
                out.append('\t').append(most).append('|')
                val mine = parts(items[k][1])
                val came = FloatArray(mine.size) { -1f }
                for (q in 1..50) {
                    if (came.none { it < 0f }) break
                    val texts = shoot(List(n) { i -> if (i < k) 1f else if (i == k) q / 50f else 0f }).filter { it.kind == 't' && it.alpha >= 0.4f }
                    for ((j, w) in mine.withIndex()) if (came[j] < 0f && texts.any { it.text == w }) came[j] = q / 50f
                }
                out.append(came.joinToString(","))
            }
            println(out)
        }
    }
}
