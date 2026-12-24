package org.json

/** A small stand-in for Android's org.json, reading only (tools/round/test.sh). */
class JSONObject internal constructor(private val m: Map<String, Any?>) {
    constructor(text: String) : this((Reader(text).value() as JSONObject).m)
    constructor() : this(emptyMap<String, Any?>())
    fun keys(): Iterator<String> = m.keys.iterator()
    fun getString(k: String) = m.getValue(k).toString()
    fun optString(k: String, d: String) = m[k]?.toString() ?: d
    fun optInt(k: String, d: Int) = (m[k] as? Double)?.toInt() ?: d
    fun optDouble(k: String, d: Double) = m[k] as? Double ?: d
    fun getJSONObject(k: String) = m.getValue(k) as JSONObject
    fun optJSONObject(k: String) = m[k] as? JSONObject
    fun getJSONArray(k: String) = m.getValue(k) as JSONArray
    fun optJSONArray(k: String) = m[k] as? JSONArray
}

class JSONArray internal constructor(private val l: List<Any?>) {
    constructor() : this(emptyList())
    fun length() = l.size
    fun getString(i: Int) = l[i].toString()
    fun getInt(i: Int) = (l[i] as Double).toInt()
    fun getDouble(i: Int) = l[i] as Double
    fun getJSONObject(i: Int) = l[i] as JSONObject
    fun getJSONArray(i: Int) = l[i] as JSONArray
}

private class Reader(val s: String) {
    var i = 0
    fun skip() { while (i < s.length && s[i].isWhitespace()) i++ }
    fun value(): Any? {
        skip()
        return when (s[i]) {
            '{' -> {
                i++
                val m = LinkedHashMap<String, Any?>()
                skip()
                while (s[i] != '}') {
                    skip(); val k = text(); skip(); i++
                    m[k] = value(); skip()
                    if (s[i] == ',') i++
                    skip()
                }
                i++
                JSONObject(m)
            }
            '[' -> {
                i++
                val l = ArrayList<Any?>()
                skip()
                while (s[i] != ']') { l += value(); skip(); if (s[i] == ',') i++; skip() }
                i++
                JSONArray(l)
            }
            '"' -> text()
            't' -> { i += 4; true }
            'f' -> { i += 5; false }
            'n' -> { i += 4; null }
            else -> { val a = i; while (s[i] in "+-.eE0123456789") i++; s.substring(a, i).toDouble() }
        }
    }
    fun text(): String {
        val b = StringBuilder()
        i++
        while (s[i] != '"') {
            if (s[i] == '\\') {
                i++
                when (s[i]) {
                    'n' -> b.append('\n'); 't' -> b.append('\t'); 'r' -> b.append('\r'); 'b' -> b.append('\b'); 'f' -> b.append('\u000c')
                    'u' -> { b.append(s.substring(i + 1, i + 5).toInt(16).toChar()); i += 4 }
                    else -> b.append(s[i])
                }
            } else b.append(s[i])
            i++
        }
        i++
        return b.toString()
    }
}
