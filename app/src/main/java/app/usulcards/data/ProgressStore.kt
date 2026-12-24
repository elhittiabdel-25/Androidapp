package app.usulcards.data

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import java.time.LocalDate
import kotlin.random.Random

/** The voice speeds offered in «خيارات القراءة والاستماع». */
val SPEEDS = listOf(1f, 1.25f, 1.5f)

/** Learning progress kept on the phone: mastered cards, saved cards, points, daily goal and streak. */
class ProgressStore(ctx: Context) {
    private val prefs = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    var learned by mutableStateOf(prefs.getStringSet("learned", emptySet())?.toSet() ?: emptySet())
        private set
    var saved by mutableStateOf(prefs.getStringSet("saved", emptySet())?.toSet() ?: emptySet())
        private set
    var xp by mutableIntStateOf(prefs.getInt("xp", 0))
        private set
    var dailyCount by mutableIntStateOf(0)
        private set
    var streak by mutableIntStateOf(1)
        private set

    var showDiacritics by mutableStateOf(prefs.getBoolean("diacritics", true))
        private set
    /** Voice speed, one of [SPEEDS]; a value saved by an older version (×0.8, ×1.2) moves to the nearest one. */
    var speed by mutableFloatStateOf(SPEEDS.minBy { kotlin.math.abs(it - prefs.getFloat("speed", 1f)) })
        private set
    var continuous by mutableStateOf(prefs.getBoolean("continuous", false))
        private set
    /** Every card opens with its «تعمّق» layer already expanded (off: closed until tapped). */
    var deepByDefault by mutableStateOf(prefs.getBoolean("deepByDefault", false))
        private set
    /** The screen stays on while the voice reads, so the reader can follow along hands-free. */
    var keepScreenOn by mutableStateOf(prefs.getBoolean("keepScreenOn", true))
        private set
    /** The page scrolls by itself to the sentence being read. */
    var followReading by mutableStateOf(prefs.getBoolean("followReading", true))
        private set

    val dailyGoal = DAILY_GOAL

    /** The reader opened the books section once: its "new" glow and banner stop. */
    var booksSeen by mutableStateOf(prefs.getBoolean("booksSeen", false))
        private set

    /** The daily reminder (see reminder/Reminders.kt): off until the reader turns it on, 20:30 by default. */
    var reminderOn by mutableStateOf(prefs.getBoolean("reminderOn", true))
        private set
    var reminderHour by mutableIntStateOf(prefs.getInt("reminderHour", 20))
        private set
    var reminderMinute by mutableIntStateOf(prefs.getInt("reminderMinute", 30))
        private set

    /** Today (epoch day), moved on by [refreshDay] when the app comes back on another day. */
    var today by mutableLongStateOf(LocalDate.now().toEpochDay())
        private set
    /** Yesterday was missed and counts as the week's rest day: the streak goes on. */
    var rested by mutableStateOf(false)
        private set

    /** When each learned card comes back in «جولة اليوم» (see Round.kt). */
    private var due: Map<String, Due> = Review.parse(prefs.getString("due", null))
    /** The round under way, or the last one finished. */
    var round by mutableStateOf(RoundState.parse(prefs.getString("round", null)))
        private set

    /** The sections shown as a map of cities instead of a list. */
    var onMap by mutableStateOf(prefs.getBoolean("onMap", false))
        private set
    /** A city was entered from the map once: its opening glide and its hint stop. */
    var mapSeen by mutableStateOf(prefs.getBoolean("mapSeen", false))
        private set
    /** The sections whose test was passed, in that order: the learner's flag stands on their cities. */
    var flags by mutableStateOf(prefs.getString("flags", null).orEmpty().split(',').filter { it.isNotEmpty() })
        private set
    /** What the learner wrote on the flag, and its colour. It never leaves the phone. */
    var flagName by mutableStateOf(prefs.getString("flagName", null).orEmpty())
        private set
    var flagInk by mutableIntStateOf(prefs.getInt("flagInk", 0))
        private set
    /** The city test under way, or the last one finished. */
    var test by mutableStateOf(CityTest.parse(prefs.getString("test", null)))
        private set

    init {
        refreshDay()
    }

    /** The day's count and the streak as they stand now (the app may stay open past midnight). */
    fun refreshDay() {
        today = LocalDate.now().toEpochDay()
        dailyCount = if (prefs.getString("day", "") == LocalDate.now().toString()) prefs.getInt("dayCount", 0) else 0
        val s = streakIn(prefs)
        streak = s.shown(today)
        rested = s.restedYesterday(today)
    }

    /** A card was learned or a round finished: the day counts for the streak. */
    private fun activeToday(e: SharedPreferences.Editor) {
        val s = streakIn(prefs).done(today)
        streak = s.days
        rested = s.restedYesterday(today)
        e.putString("streakLast", LocalDate.ofEpochDay(s.last ?: today).toString()).putInt("streak", s.days)
        s.rest?.let { e.putLong("streakRest", it) }
    }

    /** Returns true when the card is mastered for the first time (it then earns points). */
    fun markLearned(id: String): Boolean {
        if (id in learned) return false
        refreshDay()
        learned = learned + id
        due = due + (id to if (due[id]?.box == 0) Review.after(null, false, today) else Review.learned(today))
        xp += 10
        dailyCount += 1
        val e = prefs.edit()
            .putStringSet("learned", learned)
            .putString("due", Review.format(due))
            .putInt("xp", xp)
            .putString("day", LocalDate.now().toString())
            .putInt("dayCount", dailyCount)
        activeToday(e)
        e.apply()
        return true
    }

    /** The quiz under a card was missed: the card comes back tomorrow in «جولة اليوم» (once it is learned). */
    fun markMissed(id: String) {
        refreshDay()
        due = due + (id to Review.after(due[id], false, today))
        prefs.edit().putString("due", Review.format(due)).apply()
    }

    // ---- «جولة اليوم»

    /** The learned cards that the app holds (an update may have dropped one). */
    fun known(repo: ContentRepo): List<Card> = repo.cards.filter { it.id in learned }

    /** How many rounds were finished today. */
    fun roundsToday(): Int = if (prefs.getLong("roundDay", -1L) == today) prefs.getInt("roundCount", 0) else 0

    /** The right answers of the day's first round. */
    fun roundScore(): Int = if (prefs.getLong("roundDay", -1L) == today) prefs.getInt("roundRight", 0) else 0

    /** Some learned cards are still waiting for their review today. */
    fun moreDue(repo: ContentRepo): Boolean = Rounds.queue(known(repo), due, today, 0).second > 0

    /** Gets the round to play ready: the one left unfinished since yesterday at most, or a new one. False: not yet. */
    fun openRound(repo: ContentRepo): Boolean {
        refreshDay()
        val old = round
        val next = if (old != null && !old.done && today - old.day in 0L..1L && old.specs.all { Rounds.build(it, repo.byId, false) != null }) {
            old.copy(day = today, n = roundsToday())
        } else {
            RoundState(today, roundsToday(), Rounds.make(known(repo), due, today, roundsToday()).ifEmpty { return false })
        }
        round = next
        prefs.edit().putString("round", next.format()).apply()
        return true
    }

    /** The answer to the round's current question: its card's next date, the points, and on the last one the day. */
    fun answerRound(right: Boolean) {
        val r = round ?: return
        if (r.done) return
        refreshDay()
        val next = r.copy(results = r.results + right)
        val e = prefs.edit()
        r.specs[r.at].main?.let {
            due = due + (it to Review.after(due[it], right, today))
            e.putString("due", Review.format(due))
        }
        xp += next.points - r.points
        if (next.done) {
            val before = roundsToday()
            e.putLong("roundDay", today).putInt("roundCount", before + 1)
            if (before == 0) e.putInt("roundRight", next.right)
            activeToday(e)
        }
        e.putInt("xp", xp).putString("round", next.format()).apply()
        round = next
    }

    // ---- the map of cities

    fun updateOnMap(v: Boolean) {
        onMap = v
        prefs.edit().putBoolean("onMap", v).apply()
    }

    fun markMapSeen() {
        if (mapSeen) return
        mapSeen = true
        prefs.edit().putBoolean("mapSeen", true).apply()
    }

    fun updateFlag(name: String, ink: Int) {
        flagName = name.trim().take(FLAG_LETTERS).trim()
        flagInk = ink
        prefs.edit().putString("flagName", flagName).putInt("flagInk", ink).apply()
    }

    /** Gets the test of a city ready: the one left unfinished there, or a new one. */
    fun openTest(repo: ContentRepo, city: String): Boolean {
        refreshDay()
        val old = test
        if (old != null && old.city == city && !old.round.done && old.round.specs.all { Rounds.build(it, repo.byId, false) != null }) return true
        val specs = Rounds.test(repo.cardsFor(city, null), Random.nextInt()).ifEmpty { return false }
        val next = CityTest(city, RoundState(today, 1, specs))
        test = next
        prefs.edit().putString("test", next.format()).apply()
        return true
    }

    /** The answer to the test's current question. The last one may raise the flag; its points are earned once. */
    fun answerTest(right: Boolean) {
        val t = test ?: return
        if (t.round.done) return
        refreshDay()
        val next = t.copy(round = t.round.copy(results = t.round.results + right))
        val e = prefs.edit()
        t.round.specs[t.round.at].main?.takeIf { it in learned }?.let {
            due = due + (it to Review.after(due[it], right, today))
            e.putString("due", Review.format(due))
        }
        if (right && t.city !in flags) xp += Rounds.POINTS
        if (next.round.done) {
            activeToday(e)
            if (next.passed && t.city !in flags) {
                flags = flags + t.city
                xp += Rounds.FLAG
                e.putString("flags", flags.joinToString(","))
            }
        }
        e.putInt("xp", xp).putString("test", next.format()).apply()
        test = next
    }

    /** Counts each calendar day the app is opened (for the rating prompt's "2 distinct days"). */
    fun noteUseDay() {
        val today = LocalDate.now().toString()
        if (prefs.getString("useDayLast", "") == today) return
        prefs.edit().putString("useDayLast", today).putInt("useDays", prefs.getInt("useDays", 0) + 1).apply()
    }

    /** The Play rating prompt is due: 2+ days of use, 5+ finished cards, and never asked before. */
    fun reviewDue(): Boolean =
        !prefs.getBoolean("reviewAsked", false) && prefs.getInt("useDays", 0) >= 2 && learned.size >= 5

    fun markReviewAsked() {
        prefs.edit().putBoolean("reviewAsked", true).putString("reviewAskedOn", LocalDate.now().toString()).apply()
    }

    /** The "what next?" survey is due: from the 3rd day of use, not sent yet, shown at most twice, a week apart,
     *  and never on the day the Play rating was asked. */
    fun surveyDue(): Boolean {
        if (prefs.getBoolean("surveyDone", false)) return false
        if (prefs.getInt("surveyShown", 0) >= 2 || prefs.getInt("useDays", 0) < 3) return false
        val today = LocalDate.now()
        if (prefs.getString("reviewAskedOn", "") == today.toString()) return false
        val last = prefs.getString("surveyLast", null) ?: return true
        return !LocalDate.parse(last).plusDays(7).isAfter(today)
    }

    fun markSurveyShown() {
        prefs.edit().putInt("surveyShown", prefs.getInt("surveyShown", 0) + 1).putString("surveyLast", LocalDate.now().toString()).apply()
    }

    fun markSurveyDone() {
        prefs.edit().putBoolean("surveyDone", true).apply()
    }

    fun toggleSaved(id: String): Boolean {
        saved = if (id in saved) saved - id else saved + id
        prefs.edit().putStringSet("saved", saved).apply()
        return id in saved
    }

    fun updateShowDiacritics(v: Boolean) {
        showDiacritics = v
        prefs.edit().putBoolean("diacritics", v).apply()
    }

    fun updateSpeed(v: Float) {
        speed = v
        prefs.edit().putFloat("speed", v).apply()
    }

    fun updateContinuous(v: Boolean) {
        continuous = v
        prefs.edit().putBoolean("continuous", v).apply()
    }

    fun updateDeepByDefault(v: Boolean) {
        deepByDefault = v
        prefs.edit().putBoolean("deepByDefault", v).apply()
    }

    fun updateKeepScreenOn(v: Boolean) {
        keepScreenOn = v
        prefs.edit().putBoolean("keepScreenOn", v).apply()
    }

    fun updateFollowReading(v: Boolean) {
        followReading = v
        prefs.edit().putBoolean("followReading", v).apply()
    }

    fun markBooksSeen() {
        if (booksSeen) return
        booksSeen = true
        prefs.edit().putBoolean("booksSeen", true).apply()
    }

    fun updateReminder(on: Boolean) {
        reminderOn = on
        prefs.edit().putBoolean("reminderOn", on).apply()
    }

    fun updateReminderTime(hour: Int, minute: Int) {
        reminderHour = hour
        reminderMinute = minute
        prefs.edit().putInt("reminderHour", hour).putInt("reminderMinute", minute).apply()
    }

    /** The module the reader was in last (the reminder points to its next card). */
    fun lastModule(): String? = prefs.getString("lastModule", null)

    /** The card last opened in a module, so the module reopens where the reader left it. */
    fun lastCardIn(module: String): String? = prefs.getString("last:$module", null)

    fun rememberCard(module: String, id: String) {
        if (prefs.getString("last:$module", null) != id || prefs.getString("lastModule", null) != module) {
            prefs.edit().putString("last:$module", id).putString("lastModule", module).apply()
        }
    }

    /** Moves «last card» marks kept under a module that no longer exists to the module its card is in now. */
    fun moveOldModules(repo: ContentRepo) {
        val old = prefs.all.keys.filter { it.startsWith("last:") && it.removePrefix("last:") !in repo.paths }
        if (old.isEmpty()) return
        val e = prefs.edit()
        for (key in old) {
            val id = prefs.getString(key, null)
            val now = id?.let { repo.byId[it]?.path }
            if (now != null) {
                if (prefs.getString("last:$now", null) == null) e.putString("last:$now", id)
                if (prefs.getString("lastModule", null) == key.removePrefix("last:")) e.putString("lastModule", now)
            }
            e.remove(key)
        }
        e.apply()
    }

    companion object {
        const val PREFS = "progress"
        const val DAILY_GOAL = 5
        /** The longest name a flag has room for. */
        const val FLAG_LETTERS = 16

        /** The streak as it was saved (the reminder reads it too). */
        fun streakIn(p: SharedPreferences) = Streak(
            days = p.getInt("streak", 1),
            last = p.getString("streakLast", null)?.let { runCatching { LocalDate.parse(it).toEpochDay() }.getOrNull() },
            rest = p.getLong("streakRest", -1L).takeIf { it >= 0L },
        )
    }
}
