package app.usulcards.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

data class Book(val id: String, val title: String, val author: String)

data class Evidence(
    val kind: String,          // "quran" or "hadith"
    val ref: String,           // quran: "2:177" or "103:1-3"
    val label: String,         // quran: "البقرة: 177"
    val text: String,          // verse text (simple script) or hadith text
    val takhrij: String,
    val note: String,
) {
    /** A hadith in the Prophet's own words (most) opens with «قال النبي ﷺ:»; a companion's report of what he did
     *  opens with «في الحديث:». Owner feedback 2026-11-17: nothing told the reader the line was a hadith. */
    val prophetSaid: Boolean
        get() = kind == "hadith" && !NARRATION.containsMatchIn(text.replace(HARAKAT, "").trim())

    val lead: String
        get() = if (prophetSaid) "قَالَ النَّبِيُّ ﷺ:" else "وَفِي الْحَدِيثِ:"

    /** The shared spoken lead-in played before the hadith clip. */
    val leadAudio: String
        get() = if (prophetSaid) "audio/_lead/nabi.ogg" else "audio/_lead/hadith.ogg"

    private companion object {
        val HARAKAT = Regex("[\u064B-\u0652\u0670]")
        val NARRATION = Regex("^(كان |كان ﷺ|كانت النفساء|كنا|قلت|أن رجلا|أن امرأة|أن النبي|جاء|خرج رسول|سئل|فرض|ضحى|كفن|رأيت|خدمت|قال جابر|ولا والله|فإن خلق|من كل الليل|ثلاث ساعات|إنما كان يكفيك|أمر الناس)")
    }
}

data class SourceRef(val book: String, val pages: String)
data class Flag(val level: String, val text: String)
data class AudioSeg(val key: String, val target: String, val layer: String, val file: String)
/** The card's quiz: question [q], explanation [a], and [choices] with the right answer first (shown shuffled).
 *  With no choices the card falls back to the older self-graded flip. */
data class Quiz(val q: String, val a: String, val choices: List<String> = emptyList())

/** A hard word of the card and its short explanation, shown in a bubble when the word is tapped. */
data class Gloss(val word: String, val def: String)

/** Words [from] to [to] (not included) of the sentence [target] were said by [by], not by the [others]. */
data class Saying(val target: String, val from: Int, val to: Int, val by: String, val others: List<String>)

/** A sequence to put in order: [parts] in their right order, each "face:0 3 6" (words 3 to 5) or "=text". */
data class Sequence(val ask: String, val parts: List<String>)

/** What «جولة اليوم» can ask about a card besides its quiz (written by tools/cards/round_items.py). */
data class Play(
    val trueFalse: Int = 0,          // 1: only the first wrong answer may be the claim, 2: only the second, 3: either
    val sayings: List<Saying> = emptyList(),
    val sequences: List<Sequence> = emptyList(),
    val event: String = "",          // a dated event of the Prophet's life, and its place in time
    val eventRank: Int = -1,
)

/**
 * One element of a card animation. It appears when the card's audio reaches clip [at]
 * (e.g. "face-0") and that clip has played [frac] of its length; with no audio the scene previews by itself.
 */
data class SceneItem(
    val label: String,
    val sub: String,
    val at: String,
    val frac: Float,
    val side: Int,      // sides: 0 = first column, 1 = second; chain: forks
    val value: Float,   // timeline: years
    val kind: String,   // tone override or role inside a custom scene
    val to: Float = 1f,                        // the clip's share where this beat's sentence ends
    val ms: Int = 0,                           // how long it is said for, at the voice's own pace
    val track: List<Float> = emptyList(),      // share said, progress of the beat, share said, progress… (tracks.py)
) {
    /** The beat's progress once [said] (0 to 1) of its sentence has been heard: its words come up as they are said. */
    fun progressAt(said: Float): Float {
        if (track.size < 2) return said.coerceIn(0f, 1f)
        var u0 = 0f
        var p0 = 0f
        for (i in 0 until track.size - 1 step 2) {
            val u1 = track[i]
            val p1 = track[i + 1]
            if (said < u1) return p0 + (p1 - p0) * ((said - u0) / (u1 - u0).coerceAtLeast(1e-4f)).coerceIn(0f, 1f)
            u0 = u1
            p0 = p1
        }
        return p0
    }
}

/** A group of learning paths (modules) shown together; [glyph] picks its emblem. */
data class Category(val id: String, val title: String, val about: String, val glyph: String, val paths: List<String>)

/** One part of a book on the shelf: [title] ("الجزء الأول"), its [name], and the paths (chapters) that hold its
 *  cards. A part with no paths yet is shown as coming soon. */
data class BookPart(val title: String, val name: String, val paths: List<String>)

/** A book of the books section: [book] is its id in [ContentRepo.books] (for sources); [cover] picks the cover image (or the drawn cover). */
data class ShelfBook(
    val id: String,
    val book: String,
    val title: String,
    val subtitle: String,
    val author: String,
    val cover: String,
    val parts: List<BookPart>,
) {
    val paths: List<String> get() = parts.flatMap { it.paths }
}

/** A light animation drawn above the card text; [type] picks the renderer. */
data class Scene(
    val type: String,
    val layout: String,
    val title: String,
    val tone: String,
    val sides: List<Pair<String, String>>,   // (title, tone) for the two columns of a "sides" scene
    val items: List<SceneItem>,
    val note: String,
)

data class Card(
    val id: String,
    val type: String,
    val topic: String,
    val path: String,
    val order: Int,
    val title: String,
    val faceSentences: List<String>,
    val deeper: List<String>,
    val evidence: List<Evidence>,
    val sources: List<SourceRef>,
    val related: List<String>,
    val verify: List<Flag>,
    val quiz: Quiz,
    val audio: List<AudioSeg>,
    val diac: Map<String, String>,   // vowelled text by target ("title", "face:0", "deeper:1", "hadith:0")
    val scene: Scene?,
    val gloss: List<Gloss> = emptyList(),
    val play: Play = NO_PLAY,
) {
    val needsReview: Boolean get() = verify.any { it.level == "review" }
    val books: List<String> get() = sources.map { it.book }.distinct()
}

private val NO_PLAY = Play()

/** Verse references of an evidence item, e.g. "103:1-3" -> [(103,1),(103,2),(103,3)]. */
fun Evidence.ayat(): List<Pair<Int, Int>> {
    if (kind != "quran") return emptyList()
    val parts = ref.split(":")
    val surah = parts[0].toIntOrNull() ?: return emptyList()
    val range = parts.getOrElse(1) { "" }.split("-")
    val lo = range[0].toIntOrNull() ?: return emptyList()
    val hi = range.getOrNull(1)?.toIntOrNull() ?: lo
    return (lo..hi).map { surah to it }
}

/** A verse's recitation in the app: the published MP3, or Opus (.ogg) when the build re-encodes them. */
fun ayahFiles(surah: Int, ayah: Int): List<String> = "quran/%03d%03d".format(surah, ayah).let { listOf("$it.ogg", "$it.mp3") }

class ContentRepo(
    val books: Map<String, Book>,
    val cards: List<Card>,
    val categories: List<Category>,
    val shelf: List<ShelfBook>,
    private val uthmani: Map<String, String>,
    private val recitations: Set<String>,
) {
    val byId: Map<String, Card> = cards.associateBy { it.id }

    /** Paths in category order, then the books' chapters, then any path that neither lists. */
    val paths: List<String> = run {
        val used = cards.map { it.path }.distinct()
        val listed = categories.flatMap { it.paths } + shelf.flatMap { it.paths }
        listed.filter { it in used }.distinct() + used.filter { it !in listed }
    }

    /** The book whose chapters include [path], if any. */
    fun bookOf(path: String): ShelfBook? = shelf.firstOrNull { path in it.paths }

    /** The path after [path] in its own category or book, if there is one. */
    fun pathAfter(path: String): String? {
        val own = categoryOf(path)?.paths ?: bookOf(path)?.paths ?: return null
        return own.dropWhile { it != path }.drop(1).firstOrNull { it in paths }
    }

    /** What a card's path belongs to, for its label: the category's title or the book's. */
    fun sectionTitleOf(path: String): String? = categoryOf(path)?.title ?: bookOf(path)?.title

    fun category(id: String?): Category? = categories.firstOrNull { it.id == id }
    fun categoryOf(path: String): Category? = categories.firstOrNull { path in it.paths }

    /** Cards of one path (in path order), of one category (path by path), or all cards. */
    fun cardsFor(categoryId: String?, path: String?): List<Card> {
        val cat = category(categoryId)
        return when {
            path != null -> cards.filter { it.path == path }.sortedBy { it.order }
            cat != null -> cards.filter { it.path in cat.paths }.sortedWith(compareBy<Card>({ cat.paths.indexOf(it.path) }, { it.order }))
            else -> cards
        }
    }

    /** Verse text in Uthmani script when the build fetched it, otherwise the simple text from the card. */
    fun verseText(e: Evidence): String {
        val ayat = e.ayat()
        val parts = ayat.map { (s, a) -> uthmani["$s:$a"] }
        return if (parts.isNotEmpty() && parts.all { it != null }) {
            ayat.zip(parts).joinToString(" ") { (sa, t) -> "$t ﴿${arabicDigits(sa.second)}﴾" }
        } else e.text
    }

    fun recitationFiles(e: Evidence): List<String> =
        e.ayat().mapNotNull { (s, a) -> ayahFiles(s, a).firstOrNull { it in recitations } }

    companion object {
        fun load(ctx: Context): ContentRepo {
            val pack = ctx.assets.open("content/cards.json").bufferedReader(Charsets.UTF_8).use { it.readText() }
            val uthmani = try {
                ctx.assets.open("quran/uthmani.json").bufferedReader(Charsets.UTF_8).use { it.readText() }
            } catch (e: Exception) {
                null
            }
            val recitations = (ctx.assets.list("quran") ?: emptyArray()).filter { it.endsWith(".mp3") || it.endsWith(".ogg") }.map { "quran/$it" }.toSet()
            return parse(pack, uthmani, recitations)
        }

        /** The pack from its JSON text (and the Uthmani verses' JSON, when there is one). */
        fun parse(pack: String, uthmaniJson: String?, recitations: Set<String>): ContentRepo {
            val root = JSONObject(pack)
            val booksJson = root.getJSONObject("books")
            val books = booksJson.keys().asSequence().associateWith { id ->
                val b = booksJson.getJSONObject(id)
                Book(id, b.getString("title"), b.getString("author"))
            }
            val cards = root.getJSONArray("cards").objects().map { parseCard(it) }
            val uthmani = try {
                val u = JSONObject(uthmaniJson ?: "{}")
                u.keys().asSequence().associateWith { u.getString(it) }
            } catch (e: Exception) {
                emptyMap()
            }
            val categories = (root.optJSONArray("categories") ?: JSONArray()).objects().map {
                Category(it.getString("id"), it.getString("title"), it.optString("about", ""), it.optString("glyph", ""),
                    it.getJSONArray("paths").strings())
            }.ifEmpty {
                // older packs: one category per topic
                cards.groupBy { it.topic }.map { (topic, cs) -> Category(topic, topic, "", "", cs.map { it.path }.distinct()) }
            }
            val shelf = (root.optJSONArray("shelf") ?: JSONArray()).objects().map { b ->
                ShelfBook(
                    id = b.getString("id"), book = b.optString("book", ""), title = b.getString("title"),
                    subtitle = b.optString("subtitle", ""), author = b.optString("author", ""), cover = b.optString("cover", ""),
                    parts = b.getJSONArray("parts").objects().map {
                        BookPart(it.getString("title"), it.optString("name", ""), (it.optJSONArray("paths") ?: JSONArray()).strings())
                    },
                )
            }
            return ContentRepo(books, cards, categories, shelf, uthmani, recitations)
        }

        private fun parseCard(o: JSONObject): Card {
            val quiz = o.getJSONObject("quiz")
            val diacJson = o.optJSONObject("diac") ?: JSONObject()
            return Card(
                id = o.getString("id"),
                type = o.getString("type"),
                topic = o.getString("topic"),
                path = o.getString("path"),
                order = o.optInt("order", 0),
                title = o.getString("title"),
                faceSentences = o.getJSONArray("faceSentences").strings(),
                deeper = o.getJSONArray("deeper").strings(),
                evidence = o.getJSONArray("evidence").objects().map {
                    Evidence(
                        kind = it.getString("kind"),
                        ref = it.optString("ref", ""),
                        label = it.optString("label", ""),
                        text = it.optString("text", ""),
                        takhrij = it.optString("takhrij", ""),
                        note = it.optString("note", ""),
                    )
                },
                sources = o.getJSONArray("sources").objects().map { SourceRef(it.getString("book"), it.getString("pages")) },
                related = o.getJSONArray("related").strings(),
                verify = (o.optJSONArray("verify") ?: JSONArray()).objects().map { Flag(it.getString("level"), it.getString("text")) },
                quiz = Quiz(quiz.getString("q"), quiz.getString("a"), (quiz.optJSONArray("choices") ?: JSONArray()).strings()),
                audio = (o.optJSONArray("audio") ?: JSONArray()).objects().map {
                    AudioSeg(it.getString("key"), it.getString("target"), it.getString("layer"), it.getString("file"))
                },
                diac = diacJson.keys().asSequence().associateWith { diacJson.getString(it) },
                scene = o.optJSONObject("scene")?.let { parseScene(it) },
                gloss = (o.optJSONArray("gloss") ?: JSONArray()).objects().map { Gloss(it.getString("w"), it.getString("d")) },
                play = o.optJSONObject("play")?.let { parsePlay(it) } ?: NO_PLAY,
            )
        }

        private fun parsePlay(p: JSONObject): Play {
            val ev = p.optJSONArray("ev")
            return Play(
                trueFalse = p.optInt("tf", 0),
                sayings = (p.optJSONArray("who") ?: JSONArray()).arrays().map {
                    Saying(it.getString(0), it.getInt(1), it.getInt(2), it.getString(3), listOf(it.getString(4), it.getString(5)))
                },
                sequences = (p.optJSONArray("ord") ?: JSONArray()).arrays().map { a ->
                    a.strings().let { Sequence(it.first(), it.drop(1)) }
                },
                event = ev?.getString(0) ?: "",
                eventRank = ev?.getInt(1) ?: -1,
            )
        }

        private fun parseScene(s: JSONObject): Scene = Scene(
            type = s.getString("type"),
            layout = s.optString("layout", ""),
            title = s.optString("title", ""),
            tone = s.optString("tone", ""),
            sides = (s.optJSONArray("sides") ?: JSONArray()).objects().map { it.optString("title", "") to it.optString("tone", "") },
            items = s.getJSONArray("items").objects().map {
                SceneItem(
                    label = it.optString("label", ""),
                    sub = it.optString("sub", ""),
                    at = it.optString("at", ""),
                    frac = it.optDouble("frac", 0.0).toFloat(),
                    side = it.optInt("side", -1),
                    value = it.optDouble("value", 0.0).toFloat(),
                    kind = it.optString("kind", ""),
                    to = it.optDouble("to", 1.0).toFloat(),
                    ms = it.optInt("ms", 0),
                    track = it.optJSONArray("track")?.let { t -> List(t.length()) { k -> t.getDouble(k).toFloat() } } ?: emptyList(),
                )
            },
            note = s.optString("note", ""),
        )
    }
}

private fun JSONArray.objects(): List<JSONObject> = (0 until length()).map { getJSONObject(it) }
private fun JSONArray.strings(): List<String> = (0 until length()).map { getString(it) }
private fun JSONArray.arrays(): List<JSONArray> = (0 until length()).map { getJSONArray(it) }

/** Numbers are shown with Western digits (0-9) everywhere in the app, Arabic text included. */
fun arabicDigits(n: Int): String = n.toString()
