package app.usulcards.ui
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Awt
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import java.awt.Font
import java.awt.RenderingHints
import java.awt.image.BufferedImage
import java.io.File
/** The map and its cities on a computer: see render.sh. */
fun picture(w: Int, h: Int, k: Float, name: String, draw: androidx.compose.ui.graphics.drawscope.DrawScope.() -> Unit) {
    val img = BufferedImage((w * k).toInt(), (h * k).toInt(), BufferedImage.TYPE_INT_RGB)
    val g = img.createGraphics()
    g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON)
    g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE)
    val t = System.currentTimeMillis()
    Awt(g, Size(img.width.toFloat(), img.height.toFloat()), 1f).apply { if (k != 1f) scale(k, Offset.Zero) { draw() } else draw() }
    println("$name ${img.width}x${img.height} ${System.currentTimeMillis() - t} ms")
    javax.imageio.ImageIO.write(img, "png", File(name))
}
fun main(a: Array<String>) {
    val ids = citySpots.keys.toList()
    val font = Font.createFont(Font.TRUETYPE_FONT, File("app/src/main/res/font/kufi_bold.ttf"))
    when (a[0]) {
        "scenes" -> { // six pages of cities
            val pick = a[2].split(','); val night = a.getOrNull(3) == "night"
            val W = 720; val H = 420
            val img = BufferedImage(W * 2 + 10, (H + 10) * ((pick.size + 1) / 2), BufferedImage.TYPE_INT_RGB)
            val big = measure("عبد المغيث", font.deriveFont(30f), Color.White)
            pick.forEachIndexed { i, id ->
                val part = BufferedImage(W, H, BufferedImage.TYPE_INT_RGB); val g = part.createGraphics()
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE)
                val holy = id in listOf("hajj", "sira", "tahara")
                Awt(g, Size(W.toFloat(), H.toFloat()), 1f).cityScene(id, i % 3 / 2f, 5 + i, i, night, 2.3f + i, !holy && i % 2 == 0) { foot, s -> if (holy) radiance(foot, s, 2f, 1f) else if (i % 2 == 0) flag(Offset(foot.x + 25f * s, foot.y - 2f * s), 49f * s, Cloths[i % 5], big, 1f, 1f, 2.3f) }
                img.createGraphics().drawImage(part, i % 2 * (W + 10), i / 2 * (H + 10), null)
            }
            javax.imageio.ImageIO.write(img, "png", File(a[1]))
        }
        "cities" -> picture(6 * 56, 3 * 54, a[2].toFloat(), a[1]) {
            drawRect(Color(0xFFF3DDA2), Offset.Zero, Size(400f, 300f))
            ids.forEachIndexed { i, id -> city(id, Offset(28f + i % 6 * 56f, 48f + i / 6 * 54f), 1f, a.getOrNull(3)?.toFloat() ?: 0f) }
        }
        else -> { val k = a[1].toFloat(); val night = a.getOrNull(2) == "night"
            picture(MAP_W.toInt(), MAP_H.toInt(), k, a[0]) {
            world(night); life(7f, night)
            var n = 0
            for ((id, p) in citySpots.entries.sortedBy { it.value.y }) { n++
                val holy = id in listOf("hajj", "sira", "tahara")
                if (id == "hajj") radiance(p, 1f, 1f, 1f)
                if (!holy && n % 2 == 0) scale(1f / k, Offset.Zero) { flag(Offset((p.x + 22f) * k, p.y * k), 46f * k, Cloths[n % 5], measure("عبد المغيث", font.deriveFont(6.6f * k), Color.White), 1f, 1f, 2f) }
                city(id, p, 1f, n % 4 / 3f); garland(p, 1f, 3 + n % 12, n % 5)
                if (id == "manhaj") pin(Offset(p.x, p.y - 32f), 1f, 0f)
            }
        } }
    }
}
