package android.graphics
class Bitmap(val w: Int, val h: Int) {
    enum class Config { ARGB_8888 }
    companion object { fun createBitmap(px: IntArray, w: Int, h: Int, c: Config) = Bitmap(w, h) }
}
