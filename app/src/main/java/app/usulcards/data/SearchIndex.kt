package app.usulcards.data

private val MARKS = Regex("[\u0610-\u061A\u064B-\u065F\u0670\u06D6-\u06ED\u0640]")

/** Arabic text as it is compared: no harakat or tatweel, one alef, one ya, ta marbuta as ha. */
internal fun searchForm(s: String): String = buildString {
    for (ch in MARKS.replace(s, "")) append(
        when (ch) {
            'أ', 'إ', 'آ', 'ٱ' -> 'ا'
            'ى', 'ئ' -> 'ي'
            'ؤ' -> 'و'
            'ة' -> 'ه'
            else -> ch.lowercaseChar()
        },
    )
}

/** The cards' words, ready to search. Every word asked for must be in the card; titles come first, then the face, then the rest. */
class SearchIndex(cards: List<Card>) {
    private class Row(val card: Card, val title: String, val face: String, val rest: String)

    private val rows = cards.map { c ->
        Row(c, searchForm(c.title), searchForm(c.faceSentences.joinToString(" ")),
            searchForm((c.deeper + c.evidence.map { it.text } + c.path).joinToString(" ")))
    }

    /** Each word with and without its article, so «الصبر» also finds «صبر» and «بالصبر». */
    private fun words(q: String): List<String> = searchForm(q).split(Regex("[^\\p{L}\\p{N}]+")).filter { it.isNotEmpty() }
        .map { if (it.length > 4 && it.startsWith("ال")) it.drop(2) else it }

    fun find(q: String): List<Card> {
        val ws = words(q)
        if (ws.isEmpty()) return emptyList()
        val whole = ws.joinToString(" ")
        return rows.mapNotNull { r ->
            val rank = when {
                ws.all { it in r.title } -> if (whole in r.title) 0 else 1
                ws.all { it in r.title || it in r.face } -> 2
                ws.all { it in r.title || it in r.face || it in r.rest } -> 3
                else -> return@mapNotNull null
            }
            rank to r.card
        }.sortedBy { it.first }.map { it.second }
    }

    /** The sentence of the card that holds the first of the words, else its first one. */
    fun snippet(c: Card, q: String): String {
        val ws = words(q)
        return (c.faceSentences + c.deeper).firstOrNull { s -> searchForm(s).let { f -> ws.any { it in f } } } ?: c.faceSentences.firstOrNull() ?: ""
    }
}
