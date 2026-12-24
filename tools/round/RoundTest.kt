package app.usulcards.data

import java.io.File
import kotlin.random.Random

/** Checks of «جولة اليوم» over the real cards: run tools/round/test.sh. */
private var failed = 0
private fun check(ok: Boolean, what: () -> String) {
    if (!ok) { failed++; if (failed <= 40) println("FAIL ${what()}") }
}

fun main(args: Array<String>) {
    val repo = ContentRepo.parse(File(args[0]).readText(), null, emptySet())
    val cards = repo.cards
    println("${cards.size} cards")
    review()
    streak()
    questions(repo)
    learners(repo)
    store(repo)
    cities(repo)
    if ("sample" in args) sample(repo)
    println(if (failed == 0) "all good" else "$failed failed")
}

private fun review() {
    var d = Review.learned(100)
    check(d.day == 103L) { "learned: back after 3 days" }
    check(Review.after(d, true, 101) == d) { "asked early and known: unchanged" }
    d = Review.after(d, true, 103); check(d.day == 110L) { "then 7 days" }
    d = Review.after(d, true, 112); check(d.day == 142L) { "then 30 days, counted from the answer" }
    d = Review.after(d, true, 142); check(d.day == 172L) { "stays 30" }
    d = Review.after(d, false, 150); check(d == Due(0, 151)) { "missed, even early: tomorrow" }
    d = Review.after(d, true, 151); check(d.day == 154L) { "then 3 again" }
    check(Review.after(null, true, 10).day == 17L) { "learned long ago and known: 7" }
    val m = mapOf("nw-01" to Due(2, 20000), "a" to Due(0, 5))
    check(Review.parse(Review.format(m)) == m) { "saved and read back" }
    check(Review.parse(null).isEmpty() && Review.parse("x:y,z").isEmpty()) { "bad text is ignored" }
}

private fun streak() {
    check(Streak(1, null).done(10) == Streak(1, 10)) { "first day" }
    check(Streak(4, 9).done(10) == Streak(5, 10)) { "next day" }
    check(Streak(4, 10).done(10) == Streak(4, 10)) { "same day" }
    check(Streak(4, 8).shown(10) == 4 && Streak(4, 8).done(10) == Streak(5, 10, 9)) { "one missed day is a rest day" }
    check(Streak(4, 7).shown(10) == 1 && Streak(4, 7).done(10) == Streak(1, 10)) { "two missed days end it" }
    val s = Streak(5, 10, 9)
    check(s.copy(last = 12, days = 7).shown(14) == 1) { "no second rest in the same week" }
    check(s.copy(last = 15, days = 10).done(17) == Streak(11, 17, 16)) { "a new rest after a week" }
    check(Streak(3, 20).done(18) == Streak(3, 20)) { "a clock moved back changes nothing" }
}

private fun questions(repo: ContentRepo) {
    val n = HashMap<Ask, Int>()
    val quran = repo.cards.flatMap { it.evidence }.filter { it.kind == "quran" }.map { it.text }
    for (c in repo.cards) for (marks in listOf(true, false)) for (salt in 0..5) {
        for (ask in listOf(Ask.Choice, Ask.TrueFalse, Ask.Order, Ask.Who, Ask.Listen)) {
            val q = Rounds.build(Spec(ask, listOf(c.id), salt), repo.byId, marks)
            val can = when (ask) {
                Ask.TrueFalse -> c.play.trueFalse > 0
                Ask.Order -> c.play.sequences.isNotEmpty()
                Ask.Who -> c.play.sayings.isNotEmpty()
                else -> true
            }
            check((q != null) == can) { "${c.id} $ask: ${if (can) "missing" else "should not be there"}" }
            q ?: continue
            if (marks && salt == 0) n.merge(q.ask, 1, Int::plus)
            check(q.prompt.isNotBlank()) { "${c.id} $ask: no question" }
            when (q.ask) {
                Ask.Order -> {
                    check(q.steps.size in 3..5 && q.steps.toSet().size == q.steps.size && q.steps.all { it.isNotBlank() }) { "${c.id}: steps ${q.steps}" }
                    check(q.shuffle.sorted() == q.steps.indices.toList() && q.shuffle != q.steps.indices.toList()) { "${c.id}: shown in the right order" }
                }
                Ask.TrueFalse -> check((q.said == c.quiz.choices[0]) == (q.right == 0)) { "${c.id}: claim" }
                Ask.Who -> {
                    check(q.options.toSet().size == 3 && c.play.sayings.any { it.by == q.options[q.right] }) { "${c.id}: names" }
                    check(q.said.length > 12) { "${c.id}: the saying is too short: ${q.said}" }
                }
                else -> check(q.options.toSet().size == 3 && q.options[q.right] == c.quiz.choices[0]) { "${c.id}: options" }
            }
        }
    }
    // a verse is never cut into steps
    for (c in repo.cards) for (s in c.play.sequences) for (p in s.parts) check(!p.startsWith("quran")) { "${c.id}: a verse in steps" }
    println("questions a card can be asked: $n; verses in the pack: ${quran.size}")
}

/** Learners of several paces and memories, over ten weeks. */
private fun learners(repo: ContentRepo) {
    val kinds = HashMap<Ask, Int>()
    var rounds = 0
    var twins = 0
    var listenOnly = 0
    for ((perDay, start, know) in listOf(Triple(1, 5, 0.8), Triple(5, 5, 0.75), Triple(0, 5, 0.6), Triple(3, 60, 0.9), Triple(10, 400, 0.7), Triple(0, 1216, 0.85))) {
        val rnd = Random(perDay * 1000 + start)
        val order = repo.cards.groupBy { it.path }.values.shuffled(rnd).flatten()
        var known = start
        var due = HashMap<String, Due>()
        val dueSizes = ArrayList<Int>()
        var late = 0
        for (day in 20000L until 20070L) {
            repeat(perDay) { if (known < order.size) { due[order[known].id] = Review.learned(day); known++ } }
            val learned = order.take(known)
            val specs = Rounds.make(learned, due, day, 0)
            rounds++
            check(specs.size == Rounds.SIZE) { "a round of ${specs.size} with $known cards" }
            check(specs.mapNotNull { it.main }.let { it.toSet().size == it.size }) { "a card twice in a round" }
            check(specs.zipWithNext().none { (a, b) -> a.ask == b.ask && a.ask != Ask.Choice }) { "two ${specs.map { it.ask }} in a row" }
            if (specs.zipWithNext().any { (a, b) -> a.ask == b.ask }) twins++
            check(specs.count { it.ask == Ask.Listen } <= 1) { "two listening questions" }
            // whatever was missed yesterday is asked today, up to a round's room
            val waiting = due.filter { (_, d) -> d.box == 0 && d.day <= day }.keys
            val asked = specs.mapNotNull { it.main }.toSet()
            if (waiting.size <= 4) check(asked.containsAll(waiting)) { "missed cards not back: ${waiting - asked}" }
            var state = RoundState(day, 0, specs)
            for (s in specs) {
                val q = Rounds.build(s, repo.byId, true)
                check(q != null) { "no question for $s" }
                q ?: continue
                kinds.merge(q.ask, 1, Int::plus)
                val right = rnd.nextDouble() < know
                state = state.copy(results = state.results + right)
                check(RoundState.parse(state.format()) == state) { "saved round differs: ${state.format()}" }
                s.main?.let { due[it] = Review.after(due[it], right, day) }
            }
            check(state.done && state.points == state.right * 5 + 10) { "points" }
            check(Rounds.make(learned, due, day, 1) != specs) { "the second round repeats the first" }
            dueSizes += due.count { it.value.day <= day }
            late = maxOf(late, due.filter { it.value.day <= day }.maxOfOrNull { (day - it.value.day).toInt() } ?: 0)
        }
        println("start $start, +$perDay a day, knows ${(know * 100).toInt()}%: dated cards waiting at the end ${dueSizes.last()}, longest wait $late days")
    }
    check(listenOnly == 0) { "" }
    println("$rounds rounds; kinds $kinds; two like questions met in $twins rounds")
    check(Rounds.make(repo.cards.take(4), emptyMap(), 1, 0).isEmpty()) { "a round with 4 cards" }
}

/** The saved side: learning opens the round, a round is kept when the app is closed, points and streak add up. */
private fun store(repo: ContentRepo) {
    val ctx = android.content.Context()
    val prefs = ctx.getSharedPreferences("", 0)
    var p = ProgressStore(ctx)
    check(p.streak == 1 && !p.openRound(repo)) { "no round before any card is learned" }
    for (c in repo.cards.take(5)) p.markLearned(c.id)
    check(p.xp == 50 && p.dailyCount == 5 && p.streak == 1) { "after five cards: ${p.xp} ${p.dailyCount} ${p.streak}" }
    check(!p.moreDue(repo)) { "cards learned today are not due" }
    check(p.openRound(repo)) { "five cards open the round" }
    val specs = p.round!!.specs
    p.answerRound(true); p.answerRound(false)
    check(p.xp == 55) { "5 points for the right answer" }
    p = ProgressStore(ctx)                        // the app was closed and opened again
    check(p.openRound(repo) && p.round!!.specs == specs && p.round!!.at == 2) { "the round goes on where it stopped" }
    repeat(3) { p.answerRound(true) }
    check(p.round!!.done && p.roundsToday() == 1 && p.roundScore() == 4) { "the round is finished" }
    check(p.xp == 50 + 20 + 10 && p.round!!.points == 30) { "points: ${p.xp}, ${p.round!!.points}" }
    p.answerRound(true)
    check(p.xp == 80) { "nothing after the last question" }
    val missed = p.round!!.missed
    check(p.openRound(repo) && p.round!!.specs != specs && p.round!!.n == 1) { "another round, not the same one" }
    repeat(5) { p.answerRound(true) }
    check(p.xp == 105 && p.roundsToday() == 2 && p.roundScore() == 4) { "the second round has no bonus: ${p.xp}" }
    val due = Review.parse(prefs.getString("due", null))
    check(due.size == 5 && missed.all { due.getValue(it).day == p.today + 1 }) { "missed: $missed, $due" }
    p.markMissed(repo.cards[7].id); p.markLearned(repo.cards[7].id)
    p.markLearned(repo.cards[8].id); p.markMissed(repo.cards[8].id)
    Review.parse(prefs.getString("due", null)).let { d ->
        check(d.getValue(repo.cards[7].id) == Due(0, p.today + 1)) { "missed, then learned: back tomorrow" }
        check(d.getValue(repo.cards[8].id) == Due(0, p.today + 1)) { "learned, then missed on reading it again: back tomorrow" }
    }
    // the streak: active the day before yesterday, so yesterday is the rest day
    val day = java.time.LocalDate.now()
    prefs.edit().putString("streakLast", day.minusDays(2).toString()).putInt("streak", 6).apply()
    p = ProgressStore(ctx)
    check(p.streak == 6 && p.rested) { "the rest day keeps the streak" }
    p.markLearned(repo.cards[9].id)
    check(p.streak == 7 && p.rested && ProgressStore(ctx).streak == 7) { "and it grows today: ${p.streak}" }
    prefs.edit().putString("streakLast", day.minusDays(3).toString()).apply()
    check(ProgressStore(ctx).let { it.streak == 1 && !it.rested }) { "two missed days start again" }
    println("saved progress: checked")
}

private fun sample(repo: ContentRepo) {
    val rnd = Random(7)
    val order = repo.cards.groupBy { it.path }.values.shuffled(rnd).flatten()
    for (k in 0 until 10) {
        val specs = Rounds.make(order.drop(k * 90).take(20 + 10 * k), emptyMap(), 20500L + k, 0)
        println("==== round ${k + 1}: ${specs.map { it.ask }}")
        for (s in specs) show(Rounds.build(s, repo.byId, k % 2 == 0)!!)
    }
    println("==== what is heard")
    val heard = repo.cards.mapNotNull { c -> Rounds.heard(c)?.let { c to it } }
    println("${heard.size} cards have a clip that answers their quiz")
    for ((c, a) in heard.shuffled(rnd).take(25)) println("${c.id} | ${c.quiz.q} | ${c.quiz.choices[0]} | ${a.key}: ${c.text(a.target, false)}")
}

private fun show(q: Question) {
    println("[${q.ask.label}] ${q.prompt}" + if (q.said.isNotEmpty()) "  «${q.said}»" else "")
    if (q.options.isNotEmpty()) println("     " + q.options.mapIndexed { i, o -> (if (i == q.right) "✓" else "·") + o }.joinToString("  |  "))
    if (q.steps.isNotEmpty()) println("     " + q.shuffle.joinToString("  |  ") { "${it + 1}) ${q.steps[it]}" })
    if (q.pairs.isNotEmpty()) println("     " + q.pairs.joinToString("  |  ") { "${it.first} = ${it.second}" })
    if (q.explain.isNotEmpty()) println("     → ${q.explain}")
}

/** The map: every section has its city and its place, and every section's test can be asked, passed and saved. */
private fun cities(repo: ContentRepo) {
    val spots = app.usulcards.ui.SPOTS.split(';').map { it.split(' ')[0] }
    check(repo.categories.map { it.id }.toSet() == Cities.all.map { it.id }.toSet()) { "sections and cities differ" }
    check(spots.toSet() == Cities.all.map { it.id }.toSet() && spots.size == Cities.all.size) { "cities and places differ" }
    val kinds = HashMap<Ask, Int>()
    val sizes = LinkedHashMap<String, Int>()
    for (c in repo.categories) {
        val cards = repo.cardsFor(c.id, null)
        val paths = c.paths.filter { it in repo.paths }
        var twins = 0
        for (seed in Random(7).let { r -> List(60) { r.nextInt() } }) {
            val specs = Rounds.test(cards, seed)
            sizes[c.id] = specs.size
            check(specs.size == Rounds.testSize(cards.size)) { "${c.id}: a test of ${specs.size}" }
            check(specs.mapNotNull { it.main }.let { it.toSet().size == it.size }) { "${c.id}: a card twice" }
            check(specs.mapNotNull { it.main }.map { repo.byId[it]!!.path }.toSet().size >= minOf(paths.size, Rounds.TEST - 1)) { "${c.id}: paths left out" }
            check(specs.count { it.ask == Ask.Listen } <= 1) { "${c.id}: listening twice" }
            if (specs.zipWithNext().any { (a, b) -> a.ask == b.ask }) twins++
            for (s in specs) { val q = Rounds.build(s, repo.byId, true); check(q != null) { "${c.id}: no question for $s" }; q?.let { kinds.merge(it.ask, 1, Int::plus) } }
            check(specs.flatMap { it.cards }.all { ref -> repo.categoryOf(repo.byId[ref.substringBefore('~')]!!.path)?.id == c.id }) { "${c.id}: a card of another section" }
        }
        if (twins > 0) println("  ${c.id}: two like questions met in $twins tests of 60")
    }
    println("tests of the cities: sizes $sizes; kinds $kinds")
    check((1..10).map { Rounds.need(it) } == listOf(1, 2, 3, 4, 4, 5, 6, 7, 8, 8)) { "pass marks ${(1..10).map { Rounds.need(it) }}" }

    val ctx = android.content.Context()
    var p = ProgressStore(ctx)
    check(p.flags.isEmpty() && p.test == null && !p.onMap && p.flagName == "") { "a new learner has no flag" }
    check(p.openTest(repo, "hadith")) { "a test opens with no card learned" }
    val n = p.test!!.round.specs.size
    repeat(2) { p.answerTest(false) }; p.answerTest(true)
    p = ProgressStore(ctx)
    val saved = p.test!!
    check(saved.round.results == listOf(false, false, true) && p.openTest(repo, "hadith") && p.test == saved) { "a test left is taken up again" }
    repeat(n - 4) { p.answerTest(true) }; p.answerTest(false)
    check(p.test!!.round.done && !p.test!!.passed && p.flags.isEmpty()) { "7 of 10 raise no flag" }
    check(p.xp == 35 && p.streak == 1) { "points without a flag: ${p.xp}" }
    check(p.openTest(repo, "hadith") && p.test!!.round.at == 0) { "a new test after a failed one" }
    repeat(2) { p.answerTest(false) }; repeat(n - 2) { p.answerTest(true) }
    check(p.test!!.passed && p.flags == listOf("hadith") && p.xp == 35 + 40 + 50) { "8 of 10 raise it: ${p.flags} ${p.xp}" }
    p.updateFlag("  عبد المغيث بن عبد الرحمن  ", 3)
    p = ProgressStore(ctx)
    check(p.flags == listOf("hadith") && p.flagName == "عبد المغيث بن عب".trim() && p.flagInk == 3) { "the flag is kept: ${p.flags} «${p.flagName}» ${p.flagInk}" }
    p.openTest(repo, "hadith"); repeat(n) { p.answerTest(true) }
    check(p.flags == listOf("hadith") && p.xp == 125) { "the same test again earns nothing more: ${p.xp}" }
    p.openTest(repo, "atima"); repeat(p.test!!.round.specs.size) { p.answerTest(true) }
    check(p.flags == listOf("hadith", "atima")) { "a second flag: ${p.flags}" }
    p.openTest(repo, "sira"); p.answerTest(true); p.openTest(repo, "hajj")
    check(p.test!!.city == "hajj" && p.test!!.round.at == 0) { "another city, another test" }
    val id = p.test!!.round.specs.firstNotNullOf { it.main }
    check(id !in p.learned) { "nothing is marked learned by a test" }
}
