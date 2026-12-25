package app.usulcards

import android.content.Context
import app.usulcards.data.ContentRepo
import app.usulcards.data.ProgressStore
import java.io.File
import java.io.ObjectInputStream
import kotlin.system.exitProcess

private var bad = 0
private fun same(what: String, old: Any?, new: Any?) { if (old != new) { bad++; println("  LOST $what: $old -> $new") } }

/** Runs with TODAY's code on what an old version saved (see UpgradeBefore.kt): everything the learner had must still be there. */
@Suppress("UNCHECKED_CAST")
fun main(a: Array<String>) {
    val (kept, shown) = ObjectInputStream(File(a[0]).inputStream()).use { (it.readObject() as HashMap<String, Any?>) to (it.readObject() as HashMap<String, Any?>) }
    val ctx = Context()
    val e = ctx.getSharedPreferences(ProgressStore.PREFS, Context.MODE_PRIVATE).edit()
    for ((k, v) in kept) when (v) {
        is String -> e.putString(k, v); is Int -> e.putInt(k, v); is Long -> e.putLong(k, v); is Float -> e.putFloat(k, v); is Boolean -> e.putBoolean(k, v)
        is Set<*> -> e.putStringSet(k, v as Set<String>)
    }
    e.apply()
    val p = ProgressStore(ctx)
    same("learned cards", shown["learned"], p.learned); same("saved cards", shown["saved"], p.saved); same("points", shown["xp"], p.xp)
    same("streak", shown["streak"], p.streak); same("today's count", shown["today"], p.dailyCount); same("diacritics", shown["diacritics"], p.showDiacritics)
    same("speed", shown["speed"], p.speed); same("continuous", shown["continuous"], p.continuous); same("deep", shown["deep"], p.deepByDefault)
    same("screen on", shown["screen"], p.keepScreenOn); same("follow", shown["follow"], p.followReading); same("books seen", shown["books"], p.booksSeen)
    same("reminder", shown["reminder"], "${p.reminderOn} ${p.reminderHour}:${p.reminderMinute}"); same("last module", shown["lastModule"], p.lastModule())
    val last = shown["lastCards"] as Map<String, String?>
    for ((path, id) in last) same("last card in «$path»", id, p.lastCardIn(path))

    val repo = ContentRepo.load(ctx)
    val gone = p.learned.filter { it !in repo.byId }
    val goneSaved = p.saved.filter { it !in repo.byId }
    val movedPaths = last.keys.filter { it !in repo.paths }
    println("  new version: ${p.learned.size} learned (${gone.size} of them no longer in the app${if (gone.isEmpty()) "" else ": " + gone.take(12)}), ${p.saved.size} saved (${goneSaved.size} gone), ${p.xp} points, ${p.streak} days; paths renamed: ${movedPaths.size} $movedPaths")

    // and the learner goes on from there
    val next = repo.cards.first { it.id !in p.learned }
    val points = p.xp
    p.markLearned(next.id)
    same("the next card's points", points + 10, p.xp); same("the 13th day", 13, p.streak)
    if (!p.openRound(repo)) { bad++; println("  no round for this learner") }
    repeat(p.round!!.specs.size) { p.answerRound(true) }
    val city = repo.categories.first().id
    if (!p.openTest(repo, city)) { bad++; println("  no city test") }
    repeat(p.test!!.round.specs.size) { p.answerTest(true) }
    same("a flag", listOf(city), p.flags)
    val again = ProgressStore(ctx)
    same("all cards after closing the app", p.learned, again.learned); same("points after closing", p.xp, again.xp); same("days after closing", 13, again.streak)
    if (!again.learned.containsAll(shown["learned"] as Set<String>)) { bad++; println("  an old card was lost") }
    println(if (bad == 0) "  nothing lost" else "  $bad PROBLEMS"); if (bad > 0) exitProcess(1)
}
