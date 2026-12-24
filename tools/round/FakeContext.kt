package android.content

/** Just enough of Android for Content.kt and ProgressStore.kt to run on a computer (tools/round/test.sh). */
class Context {
    val assets = Assets()
    class Assets {
        fun open(path: String): java.io.InputStream = java.io.File(path).inputStream()
        fun list(path: String): Array<String>? = java.io.File(path).list()
    }
    private val prefs = SharedPreferences()
    fun getSharedPreferences(name: String, mode: Int) = prefs
    companion object { const val MODE_PRIVATE = 0 }
}

class SharedPreferences {
    private val m = HashMap<String, Any?>()
    val all: Map<String, Any?> get() = m
    @Suppress("UNCHECKED_CAST") private fun <T> at(k: String, d: T): T = if (k in m) m[k] as T else d
    fun getString(k: String, d: String?): String? = at(k, d)
    fun getStringSet(k: String, d: Set<String>?): Set<String>? = at(k, d)
    fun getInt(k: String, d: Int): Int = at(k, d)
    fun getLong(k: String, d: Long): Long = at(k, d)
    fun getFloat(k: String, d: Float): Float = at(k, d)
    fun getBoolean(k: String, d: Boolean): Boolean = at(k, d)
    fun edit() = Editor()
    inner class Editor {
        private val put = HashMap<String, Any?>()
        private fun set(k: String, v: Any?): Editor { put[k] = v; return this }
        fun putString(k: String, v: String?) = set(k, v)
        fun putStringSet(k: String, v: Set<String>?) = set(k, v)
        fun putInt(k: String, v: Int) = set(k, v)
        fun putLong(k: String, v: Long) = set(k, v)
        fun putFloat(k: String, v: Float) = set(k, v)
        fun putBoolean(k: String, v: Boolean) = set(k, v)
        fun remove(k: String): Editor { put[k] = this; return this }
        fun apply() { for ((k, v) in put) if (v === this) m.remove(k) else m[k] = v }
    }
}
