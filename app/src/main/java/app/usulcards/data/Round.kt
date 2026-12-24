package app.usulcards.data

import kotlin.random.Random

/*
 * «جولة اليوم»: five short questions on the cards the reader has learned, chosen by a spaced review, and the streak
 * with its weekly rest day. Everything here is plain Kotlin (no Android), so tools/round/test.sh runs it on all the
 * cards. A question is never written out twice: it is built from the card's own quiz, sentences, glossary and voice.
 */

/** When a learned card comes back: its [box] (0 = just missed, then 1, 2, 3) and the [day] it is due (epoch day). */
data class Due(val box: Int, val day: Long)

/** The spaced review: a missed card comes back tomorrow; one that is known, after 3, then 7, then 30 days. */
object Review {
    private val GAP = longArrayOf(1, 3, 7, 30)

    /** A card learned today. */
    fun learned(today: Long) = Due(1, today + GAP[1])

    /** The card's next date once asked today; [old] is null for a card learned before the review existed. */
    fun after(old: Due?, right: Boolean, today: Long): Due = when {
        !right -> Due(0, today + GAP[0])
        old == null -> Due(2, today + GAP[2])
        today < old.day -> old                       // asked before its date: knowing it changes nothing
        else -> (old.box + 1).coerceIn(1, 3).let { Due(it, today + GAP[it]) }
    }

    fun parse(s: String?): Map<String, Due> {
        val out = HashMap<String, Due>()
        for (e in s.orEmpty().split(',')) {
            val p = e.split(':')
            if (p.size == 3) out[p[0]] = Due(p[1].toIntOrNull()?.coerceIn(0, 3) ?: continue, p[2].toLongOrNull() ?: continue)
        }
        return out
    }

    fun format(m: Map<String, Due>): String = m.entries.joinToString(",") { (id, d) -> "$id:${d.box}:${d.day}" }
}

/** Days in a row ([last] = the last active day, [rest] = the last day taken off), with one free rest day a week. */
data class Streak(val days: Int, val last: Long?, val rest: Long? = null) {
    /** Yesterday was missed, and the week's rest day covers it. */
    fun rested(today: Long): Boolean = last != null && today - last == 2L && (rest == null || today - 1 - rest >= 7)

    /** Yesterday was the rest day, whether or not today is done yet. */
    fun restedYesterday(today: Long): Boolean = rested(today) || (last == today && rest == today - 1)

    /** The number to show before anything is done today. */
    fun shown(today: Long): Int = if (last != null && (today - last <= 1 || rested(today))) days else 1

    /** After a card is learned or a round is finished today. */
    fun done(today: Long): Streak = when {
        last != null && last >= today -> this
        last != null && today - last == 1L -> copy(days = days + 1, last = today)
        rested(today) -> Streak(days + 1, today, today - 1)
        else -> Streak(1, today, rest)
    }
}

/** The kinds of question. [code] is how a saved round names it. */
enum class Ask(val code: Char, val label: String) {
    Choice('c', "اختر الجواب"),
    TrueFalse('t', "صحيح أم خطأ؟"),
    Order('o', "اضغطها بالترتيب"),
    Events('e', "اضغطها بالترتيب"),
    Match('m', "صِل الكلمة بمعناها"),
    Who('w', "من القائل؟"),
    Listen('l', "اسمع ثم أجب"),
}

/** All that is saved of a question; [Rounds.build] writes it out again from the cards. */
data class Spec(val ask: Ask, val cards: List<String>, val salt: Int) {
    /** The card whose review date the answer moves (a question over several cards moves none). */
    val main: String? get() = if (ask == Ask.Match || ask == Ask.Events) null else cards.first()
}

data class Question(
    val spec: Spec,
    val ask: Ask,
    val prompt: String,
    val said: String = "",                                 // the saying, the claim to judge, or the sentence heard
    val options: List<String> = emptyList(),               // as shown
    val right: Int = 0,                                    // its place in [options]
    val steps: List<String> = emptyList(),                 // Order: in their right order
    val pairs: List<Pair<String, String>> = emptyList(),   // Match: a word and its meaning
    val shuffle: List<Int> = emptyList(),                  // Order: how the steps are laid out; Match: the meanings
    val clip: AudioSeg? = null,
    val explain: String = "",
) {
    /** Wrong taps forgiven when there are four things or more to place. */
    val slips: Int get() = if (maxOf(steps.size, pairs.size) >= 4) 1 else 0
}

/** The round under way, or just finished: [n] = how many rounds were finished before it that day. */
data class RoundState(val day: Long, val n: Int, val specs: List<Spec>, val results: List<Boolean> = emptyList()) {
    val at: Int get() = results.size
    val done: Boolean get() = results.size >= specs.size
    val right: Int get() = results.count { it }
    /** The day's first round, whose end earns the bonus. */
    val daily: Boolean get() = n == 0
    val points: Int get() = right * Rounds.POINTS + if (daily && done) Rounds.BONUS else 0
    /** The cards that come back tomorrow. */
    val missed: List<String> get() = specs.zip(results).filter { !it.second }.mapNotNull { it.first.main }.distinct()

    fun format(): String = listOf(
        day, n, results.joinToString("") { if (it) "1" else "0" },
        specs.joinToString(";") { "${it.ask.code}:${it.salt}:${it.cards.joinToString("+")}" },
    ).joinToString("|")

    companion object {
        fun parse(s: String?): RoundState? = try {
            val p = s.orEmpty().split('|')
            RoundState(
                p[0].toLong(), p[1].toInt(),
                p[3].split(';').map { q ->
                    val (code, salt, cards) = q.split(':', limit = 3)
                    Spec(Ask.entries.first { it.code == code[0] }, cards.split('+'), salt.toInt())
                },
                p[2].map { it == '1' },
            ).takeIf { it.specs.isNotEmpty() && it.results.size <= it.specs.size }
        } catch (e: Exception) {
            null
        }
    }
}

object Rounds {
    const val SIZE = 5
    /** Cards to learn before the first round. */
    const val UNLOCK = 5
    const val POINTS = 5
    const val BONUS = 10
    /** Questions of a city's test at most, and the points of a flag raised for the first time. */
    const val TEST = 10
    const val FLAG = 50

    /** The questions of the test of a section of [cards] cards. */
    fun testSize(cards: Int): Int = minOf(TEST, cards)

    /** How many right answers a test of [n] questions needs: eight in ten. */
    fun need(n: Int): Int = (n * 8 + 9) / 10

    /**
     * The learned cards in the order a round asks them, and how many of them are due: first the missed ones, then the
     * longest awaited, then those learned before the review existed; the rest are asked early, in a new order each time.
     */
    fun queue(learned: List<Card>, due: Map<String, Due>, today: Long, seed: Int): Pair<List<Card>, Int> {
        val rnd = Random(seed)
        // a card that can be asked in more ways comes up a little sooner, so that rounds vary
        val luck = learned.associate { it.id to rnd.nextFloat() - (if (it.play.varied) 0.3f else 0f) }
        val (dated, undated) = learned.partition { it.id in due }
        val (ready, early) = dated.partition { due.getValue(it.id).day <= today }
        val first = ready.sortedWith(compareBy<Card>({ due.getValue(it.id).box != 0 }, { due.getValue(it.id).day }, { luck[it.id] }))
        val rest = undated.sortedBy { luck[it.id] } + early.sortedBy { luck[it.id] }
        return first + rest to ready.size + undated.size
    }

    private val Play.varied get() = trueFalse > 0 || sayings.isNotEmpty() || sequences.isNotEmpty()

    /** The questions of the day's [n]th round, or none when too few cards are learned. */
    fun make(learned: List<Card>, due: Map<String, Due>, today: Long, n: Int): List<Spec> {
        if (learned.size < UNLOCK) return emptyList()
        val seed = (today * 31 + n).toInt()
        val rnd = Random(seed)
        val (queue, _) = queue(learned, due, today, seed)
        // one question at most runs over several cards: words with their meanings, or events in order
        val many = when (rnd.nextInt(4)) {
            0 -> null
            1 -> events(learned, rnd) ?: match(queue, rnd)
            else -> match(queue, rnd) ?: events(learned, rnd)
        }
        return arrange(asked(queue.take(SIZE - if (many == null) 0 else 1), rnd, most = 2) + listOfNotNull(many), rnd)
    }

    /**
     * The test of a section, over all its [cards], learned or not: a card of each path in turn, so that a long path does
     * not take the whole test.
     */
    fun test(cards: List<Card>, seed: Int): List<Spec> {
        val rnd = Random(seed)
        val paths = cards.groupBy { it.path }.values.map { it.shuffled(rnd) }.shuffled(rnd)
        val queue = (0 until (paths.maxOfOrNull { it.size } ?: return emptyList())).flatMap { i -> paths.mapNotNull { it.getOrNull(i) } }
        val many = events(cards, rnd)?.takeIf { rnd.nextBoolean() } ?: match(queue, rnd)
        return arrange(asked(queue.take(testSize(cards.size) - if (many == null) 0 else 1), rnd, most = 3) + listOfNotNull(many), rnd)
    }

    /** One question on each card, no kind more than [most] times while another will do. */
    private fun asked(cards: List<Card>, rnd: Random, most: Int): List<Spec> {
        val used = HashMap<Ask, Int>()
        return cards.map { c ->
            val ways = ways(c).filter { (ask, _) -> (used[ask] ?: 0) < (if (ask == Ask.Listen) 1 else most) }
            val total = ways.sumOf { it.second }
            var pick = if (total > 0) rnd.nextInt(total) else -1
            val ask = ways.firstOrNull { pick -= it.second; pick < 0 }?.first ?: Ask.Choice
            used[ask] = (used[ask] ?: 0) + 1
            Spec(ask, listOf(c.id), rnd.nextInt(1000))
        }
    }

    /** The ways one card can be asked, with how often each is drawn; its quiz is always there. */
    private fun ways(c: Card): List<Pair<Ask, Int>> = buildList {
        if (c.play.sequences.isNotEmpty()) add(Ask.Order to 6)
        if (c.play.sayings.isNotEmpty()) add(Ask.Who to 6)
        if (c.play.trueFalse > 0) add(Ask.TrueFalse to 5)
        if (heard(c) != null) add(Ask.Listen to 2)
        add(Ask.Choice to 3)
    }

    /** An order in which two like questions never meet when that can be helped, beginning with an easy one. */
    private fun arrange(specs: List<Spec>, rnd: Random): List<Spec> {
        fun cost(l: List<Spec>): Int =
            l.zipWithNext().sumOf { (a, b) -> (if (a.ask == b.ask) 10 else 0) as Int } +
                (if (l.first().ask == Ask.Choice || l.first().ask == Ask.TrueFalse) 0 else 3) +
                (if (l.first().ask == Ask.Listen) 2 else 0) +
                l.withIndex().sumOf { (i, s) -> (if (s.main == null && i != l.size / 2) 1 else 0) as Int }
        return List(60) { specs.shuffled(rnd) }.minBy { cost(it) }
    }

    // ---- questions over several cards

    private const val PAIRS = 4

    /** Four hard words of the cards at hand and their meanings: "card~number" for each. */
    private fun match(queue: List<Card>, rnd: Random): Spec? {
        val words = HashSet<String>()
        val picked = ArrayList<String>()
        for (c in queue.take(16) + queue.drop(16).shuffled(rnd).take(40)) {
            val fit = c.gloss.indices.filter { fits(c.gloss[it]) }.shuffled(rnd)
            val g = fit.firstOrNull { i -> keys(c.gloss[i]).none { it in words } } ?: continue
            words += keys(c.gloss[g])
            picked += "${c.id}~$g"
            if (picked.size == PAIRS) return Spec(Ask.Match, picked, rnd.nextInt(1000))
        }
        return null
    }

    private fun fits(g: Gloss): Boolean {
        val w = bare(g.word)
        val d = bare(g.def)
        return w.length in 3..15 && ' ' !in w && d.length in 3..30 && ':' !in d && !d.contains(root(w))
    }

    /** What two pairs of one question must not share: the word, and every long word of its meaning. */
    private fun keys(g: Gloss): List<String> =
        (listOf(g.word) + g.def.split(' ')).map { root(bare(it)) }.filter { it.length >= 3 }

    /** Four events of the Prophet's life ﷺ, far enough apart to tell. */
    private fun events(learned: List<Card>, rnd: Random): Spec? {
        val all = learned.filter { it.play.eventRank >= 0 }
        if (all.size < PAIRS) return null
        return Spec(Ask.Events, all.shuffled(rnd).take(PAIRS).map { it.id }, rnd.nextInt(1000))
    }

    // ---- writing a question out

    /** The question of [spec], or null when its card has changed since it was saved. [marks]: with harakat. */
    fun build(spec: Spec, byId: Map<String, Card>, marks: Boolean): Question? {
        val rnd = Random(spec.salt)
        if (spec.ask == Ask.Match) {
            val pairs = spec.cards.map { ref ->
                val g = byId[ref.substringBefore('~')]?.gloss?.getOrNull(ref.substringAfter('~').toIntOrNull() ?: -1) ?: return null
                if (marks) g.word.trim(EDGE) to g.def.trim(EDGE) else bare(g.word).trim(EDGE) to bare(g.def).trim(EDGE)
            }
            return Question(spec, spec.ask, "اضغط كلمة ثم معناها", pairs = pairs, shuffle = mixed(pairs.size, rnd))
        }
        if (spec.ask == Ask.Events) {
            val steps = spec.cards.map { byId[it]?.play?.takeIf { p -> p.eventRank >= 0 } ?: return null }.sortedBy { it.eventRank }.map { it.event }
            return Question(spec, spec.ask, "رتّب من السيرة: من الأقدم إلى الأحدث", steps = steps, shuffle = mixed(steps.size, rnd))
        }
        val c = byId[spec.main] ?: return null
        val quiz = c.quiz
        return when (spec.ask) {
            Ask.Order -> {
                val seq = c.play.sequences.ifEmpty { return null }.let { it[spec.salt % it.size] }
                val steps = seq.parts.map { cut(c, it, marks) ?: return null }
                Question(spec, spec.ask, seq.ask, steps = steps, shuffle = mixed(steps.size, rnd))
            }
            Ask.Who -> {
                val s = c.play.sayings.ifEmpty { return null }.let { it[spec.salt % it.size] }
                val all = c.text(s.target, marks)?.split(' ')?.filter { it.isNotEmpty() } ?: return null
                if (s.to > all.size) return null
                val said = all.subList(s.from, s.to).joinToString(" ").trim(EDGE) + if (s.to < all.size) "…" else ""
                val names = listOf(s.by) + s.others
                val order = names.indices.shuffled(rnd)
                Question(spec, spec.ask, "من القائل؟", said, order.map { names[it] }, order.indexOf(0))
            }
            Ask.TrueFalse -> {
                val wrong = when (c.play.trueFalse) { 1 -> 1; 2 -> 2; 3 -> 1 + rnd.nextInt(2); else -> return null }
                val isTrue = rnd.nextBoolean()
                val claim = quiz.choices.getOrNull(if (isTrue) 0 else wrong) ?: return null
                val note = if (isTrue) quiz.a else "الجواب: ${quiz.choices[0].trim(EDGE)}. ${quiz.a}"
                Question(spec, spec.ask, quiz.q, claim, listOf("صحيح", "خطأ"), if (isTrue) 0 else 1, explain = note)
            }
            else -> {
                if (quiz.choices.size < 2) return null
                val clip = if (spec.ask == Ask.Listen) heard(c) else null
                val order = quiz.choices.indices.shuffled(rnd)
                Question(
                    spec, if (clip == null) Ask.Choice else Ask.Listen, quiz.q, clip?.let { c.text(it.target, marks) } ?: "",
                    order.map { quiz.choices[it] }, order.indexOf(0), clip = clip, explain = quiz.a,
                )
            }
        }
    }

    /** One step of a sequence: "face:0 3 6" or "=text". */
    private fun cut(c: Card, part: String, marks: Boolean): String? {
        if (part.startsWith("=")) return part.drop(1)
        val (target, from, to) = part.split(' ')
        val words = c.text(target, marks)?.split(' ')?.filter { it.isNotEmpty() } ?: return null
        if (to.toInt() > words.size) return null
        return words.subList(from.toInt(), to.toInt()).joinToString(" ").trim(EDGE)
    }

    /** 0 until [n] in another order than the right one. */
    private fun mixed(n: Int, rnd: Random): List<Int> {
        val right = List(n) { it }
        repeat(20) { right.shuffled(rnd).let { if (it != right) return it } }
        return right.reversed()
    }

    /**
     * The clip that answers the card's quiz when heard: of its sentences, the one that says most of the right answer
     * (three words in five at least). Null when no single sentence does.
     */
    fun heard(c: Card): AudioSeg? {
        val answer = roots(c.quiz.choices.firstOrNull() ?: return null).ifEmpty { return null }
        val ask = roots(c.quiz.q)
        return c.audio.filter { it.target != "title" }.mapNotNull { a ->
            val said = roots(c.text(a.target, false) ?: return@mapNotNull null)
            val hit = answer.count { it in said }.toFloat() / answer.size
            if (hit < 0.6f) null else Triple(a, hit, ask.count { it in said }.toFloat() / ask.size.coerceAtLeast(1))
        }.maxByOrNull { (_, hit, near) -> hit + near * 0.5f }?.first
    }

    // ---- words

    private val HARAKAT = Regex("[\u064B-\u0652\u0670]")
    private fun bare(s: String) = HARAKAT.replace(s, "")
    private val EDGE: (Char) -> Boolean = { it in " ،؛:.«»\"" }

    /** A word without its harakat, joined letters in front and article, enough to tell that two are the same. */
    private fun root(w: String): String {
        var r = bare(w).trim { !it.isLetterOrDigit() }.replace('أ', 'ا').replace('إ', 'ا').replace('آ', 'ا').replace('ى', 'ي').replace('ة', 'ه')
        if (r.length > 4 && (r[0] == 'و' || r[0] == 'ف')) r = r.drop(1)
        if (r.length > 4 && (r[0] == 'ب' || r[0] == 'ك') && r.startsWith("ال", 1)) r = r.drop(1)
        if (r.length > 4 && r.startsWith("ال")) r = r.drop(2) else if (r.length > 4 && r.startsWith("لل")) r = r.drop(2)
        return r
    }

    private val EMPTY = setOf("من", "في", "الي", "علي", "عن", "ان", "لا", "ما", "هو", "هي", "او", "ثم", "كل", "قد", "لم", "له", "به", "عند", "كان")
    private fun roots(s: String): Set<String> = s.split(' ').map { root(it) }.filter { it.length >= 2 && it !in EMPTY }.toSet()
}

/** The text of one part of the card ("title", "face:0", "deeper:1", "hadith:0"), vowelled when [marks]. */
fun Card.text(target: String, marks: Boolean): String? {
    if (marks) diac[target]?.let { return it }
    val n = target.substringAfter(':', "").toIntOrNull() ?: 0
    return when (target.substringBefore(':')) {
        "title" -> title
        "face" -> faceSentences.getOrNull(n)
        "deeper" -> deeper.getOrNull(n)
        "hadith" -> evidence.filter { it.kind == "hadith" }.getOrNull(n)?.text
        else -> null
    }
}
