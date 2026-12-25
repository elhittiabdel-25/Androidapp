"""Writes the two changed copies the film draws with: MapArt.kt (land without what stands on it) and FakeGraphics.kt (night and haze on every colour)."""
R = "/home/claude/androidapp"; P = "/home/claude/promo/src/"
s = open(R + "/app/src/main/java/app/usulcards/ui/MapArt.kt", encoding="utf-8").read()
def sub(a, b):
    global s; assert s.count(a) == 1, (s.count(a), a); s = s.replace(a, b)
sub("private fun DrawScope.sight(", "internal fun DrawScope.sight(")
sub("    for (i in 0 until SIGHTS.length - 5 step 6) sight(", "    if (worldSights) for (i in 0 until SIGHTS.length - 5 step 6) sight(")
s += '''
internal var worldSights = true
internal class Sight(val kind: Char, val x: Float, val y: Float, val s: Float, val n: Int)
internal val sightList: List<Sight> by lazy { (0 until SIGHTS.length - 5 step 6).map { i -> Sight(SIGHTS[i], SIGHTS.two(i + 1) / 2f, SIGHTS.two(i + 3) / 2f, SIGHTS.one(i + 5) / 4f, i / 6) } }
'''
open(P + "MapArt.kt", "w", encoding="utf-8").write(s)
s = open(R + "/tools/scenes/local/FakeGraphics.kt", encoding="utf-8").read()
sub("    fun awt(a: Float = 1f) = java.awt.Color(red.coerceIn(0f, 1f), green.coerceIn(0f, 1f), blue.coerceIn(0f, 1f), (alpha * a).coerceIn(0f, 1f))\n", '''    fun awt(a: Float = 1f): java.awt.Color {
        if (!Grade.on) return java.awt.Color(red.coerceIn(0f, 1f), green.coerceIn(0f, 1f), blue.coerceIn(0f, 1f), (alpha * a).coerceIn(0f, 1f))
        val m = Grade.m
        return java.awt.Color((red * m[0] + green * m[1] + blue * m[2] + m[3]).coerceIn(0f, 1f), (red * m[4] + green * m[5] + blue * m[6] + m[7]).coerceIn(0f, 1f), (red * m[8] + green * m[9] + blue * m[10] + m[11]).coerceIn(0f, 1f), (alpha * a * Grade.fade).coerceIn(0f, 1f))
    }
''')
sub("class Color(val red: Float", "/** Night, haze and fading for everything drawn after it is set. */\nobject Grade { @JvmField var on = false; @JvmField val m = FloatArray(12); @JvmField var fade = 1f }\n\nclass Color(val red: Float")
open(P + "FakeGraphics.kt", "w", encoding="utf-8").write(s)
