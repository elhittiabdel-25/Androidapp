package app.usulcards

import android.content.Context
import app.usulcards.data.ProgressStore
import java.io.File
import java.io.ObjectOutputStream
import java.time.LocalDate

/** Runs with the ProgressStore.kt of an OLD version: a learner uses it, then all that it saved is written to a file (upgrade.sh). */
fun main(a: Array<String>) {
    val cards = File(a[0]).readLines().map { it.split('\t') }                 // id, path
    val ctx = Context()
    val p = ProgressStore(ctx)
    cards.filterIndexed { i, _ -> i % 4 != 3 }.forEach { p.markLearned(it[0]) }
    val paths = cards.groupBy({ it[1] }, { it[0] })
    paths.values.first().forEach { p.markLearned(it) }                         // one path finished whole
    cards.filterIndexed { i, _ -> i % 9 == 0 }.forEach { p.toggleSaved(it[0]) }
    for ((path, ids) in paths) p.rememberCard(path, ids[ids.size / 2])
    p.updateShowDiacritics(false); p.updateSpeed(1.25f); p.updateContinuous(true); p.updateDeepByDefault(true); p.updateKeepScreenOn(false)
    p.updateFollowReading(false); p.markBooksSeen(); p.updateReminder(true); p.updateReminderTime(6, 15)
    val yesterday = LocalDate.now().minusDays(1).toString()                    // twelve days in a row, the last one yesterday
    val prefs = ctx.getSharedPreferences(ProgressStore.PREFS, Context.MODE_PRIVATE)
    prefs.edit().putInt("streak", 12).putString("streakLast", yesterday).putString("day", yesterday).apply()
    val q = ProgressStore(ctx)                                                 // what the old version itself would show now
    val shown = hashMapOf<String, Any?>(
        "learned" to HashSet(q.learned), "saved" to HashSet(q.saved), "xp" to q.xp, "streak" to q.streak, "today" to q.dailyCount, "diacritics" to q.showDiacritics,
        "speed" to q.speed, "continuous" to q.continuous, "deep" to q.deepByDefault, "screen" to q.keepScreenOn, "follow" to q.followReading, "books" to q.booksSeen,
        "reminder" to "${q.reminderOn} ${q.reminderHour}:${q.reminderMinute}", "lastModule" to q.lastModule(),
        "lastCards" to HashMap(paths.keys.associateWith { q.lastCardIn(it) }),
    )
    val kept = HashMap(prefs.all.mapValues { (_, v) -> if (v is Set<*>) HashSet(v) else v })
    ObjectOutputStream(File(a[1]).outputStream()).use { it.writeObject(kept); it.writeObject(shown) }
    println("  old version: ${q.learned.size} learned, ${q.saved.size} saved, ${q.xp} points, ${q.streak} days, ${paths.size} paths")
}
