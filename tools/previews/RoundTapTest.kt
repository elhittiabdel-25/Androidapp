package app.usulcards

import android.content.Context
import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasScrollToNodeAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.unit.LayoutDirection
import androidx.test.core.app.ApplicationProvider
import app.usulcards.audio.AudioPlayer
import app.usulcards.data.Ask
import app.usulcards.data.ContentRepo
import app.usulcards.data.ProgressStore
import app.usulcards.data.Question
import app.usulcards.data.Rounds
import app.usulcards.data.Spec
import app.usulcards.ui.QuestionPage
import app.usulcards.ui.UsulApp
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/**
 * Plays «جولة اليوم» by tapping the real app, with the real cards, without a phone:
 * gh workflow run previews.yml --ref batch5 -f only=RoundTapTest (results on branch preview-logs).
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], qualifiers = "ar-ldrtl-w392dp-h820dp-xhdpi")
class RoundTapTest {
    @get:Rule
    val rule = createAndroidComposeRule<ComponentActivity>()

    private val ctx: Context get() = ApplicationProvider.getApplicationContext()
    private val repo by lazy { ContentRepo.load(ctx) }

    /** The app with [n] learned cards, taken here and there so that every kind of question can come. */
    private fun open(n: Int): ProgressStore {
        val progress = ProgressStore(ctx)
        progress.markBooksSeen()                       // its glow never rests, and the test waits for rest
        repo.cards.filterIndexed { i, _ -> i % (repo.cards.size / n) == 0 }.take(n).forEach { progress.markLearned(it.id) }
        rule.setContent { UsulApp(repo, progress, AudioPlayer.get(ctx)) }
        return progress
    }

    private fun tap(text: String, inList: Boolean = false) {
        if (inList) rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasText(text))
        rule.onNodeWithText(text).performClick()
        rule.waitForIdle()
    }

    private fun sees(text: String) = rule.onNodeWithText(text).assertIsDisplayed()

    private fun answer(q: Question, right: Boolean) {
        when (q.ask) {
            Ask.Order, Ask.Events -> {
                if (!right) repeat(2) { tap(q.steps.last(), true) }            // too soon, twice
                for (s in q.steps.dropLast(1)) tap(s, true)                     // the last one falls into place
            }
            Ask.Match -> {
                if (!right) repeat(2) { tap(q.pairs[0].first, true); tap(q.pairs[1].second, true) }
                for ((w, m) in q.pairs) { tap(w, true); tap(m, true) }
            }
            else -> tap(q.options[if (right) q.right else (q.right + 1) % q.options.size], true)
        }
    }

    /** Answers the questions left in the round under way; [right] says which ones to get right. */
    private fun play(progress: ProgressStore, until: Int = Rounds.SIZE, right: (Int) -> Boolean) {
        while (progress.round!!.at < until) {
            val r = progress.round!!
            val q = Rounds.build(r.specs[r.at], repo.byId, progress.showDiacritics)!!
            println("${r.at + 1}. ${q.ask}: ${q.prompt}")
            answer(q, right(r.at))
            assertEquals("question ${r.at + 1} (${q.ask}) was judged", right(r.at), progress.round!!.results.last())
            sees(if (right(r.at)) "أحسنت!" else if (q.spec.main != null) "لا بأس، ستعود إليك غدًا" else "لا بأس، تأمّلها مرة أخرى")
            tap(if (r.at == r.specs.size - 1) "انظر نتيجتك" else "التالي")
        }
    }

    @Test
    fun aRoundAllRight() {
        val progress = open(30)
        val points = progress.xp
        tap("ابدأ")
        play(progress) { true }
        rule.mainClock.advanceTimeBy(4000)
        sees("أضأتها كلها، ما شاء الله!")
        assertEquals(points + 35, progress.xp)
        assertEquals(1, progress.roundsToday())
        tap("تم")
        sees("أضأت 5 من 5 اليوم، وموعدنا غدًا")
    }

    @Test
    fun aRoundLeftAndTakenUpAgain() {
        val progress = open(60)
        tap("ابدأ")
        play(progress, until = 2) { it == 0 }
        rule.runOnUiThread { rule.activity.onBackPressedDispatcher.onBackPressed() }
        rule.waitForIdle()
        sees("بقي لك 3 أسئلة")
        tap("تابع")
        play(progress) { it != 3 }
        rule.mainClock.advanceTimeBy(4000)
        sees("أضأت 3 من 5")
        assertEquals(progress.round!!.missed.size, progress.round!!.specs.zip(progress.round!!.results).count { !it.second && it.first.main != null })
        tap("تم")
        sees("أضأت 3 من 5 اليوم، وموعدنا غدًا")
    }

    @Test
    fun beforeTheFirstRound() {
        val progress = open(3)
        sees("أتقنت 3 من 5، وبعدها تُفتح أول جولة")
        assertTrue(!progress.openRound(repo))
    }

    /** Every kind of question on many cards, answered right and wrong in turn. */
    @Test
    fun everyKindOfQuestion() {
        val cards = repo.cards
        fun some(ask: Ask, fit: (app.usulcards.data.Card) -> Boolean) =
            cards.filter(fit).let { l -> l.filterIndexed { i, _ -> i % (l.size / 9) == 0 } }.mapIndexed { i, c -> Spec(ask, listOf(c.id), i) }
        val many = (0..60).flatMap { n -> Rounds.make(cards, emptyMap(), 20000L + n, 0) }.filter { it.main == null }.take(14)
        val specs = some(Ask.Order) { it.play.sequences.isNotEmpty() } + some(Ask.Who) { it.play.sayings.isNotEmpty() } +
            some(Ask.TrueFalse) { it.play.trueFalse > 0 } + some(Ask.Listen) { Rounds.heard(it) != null } + some(Ask.Choice) { true } + many
        val asked = specs.mapIndexed { i, s -> Rounds.build(s, repo.byId, i % 3 != 0)!! }
        assertEquals(Ask.entries.toSet(), asked.map { it.ask }.toSet())
        var k by mutableIntStateOf(0)
        var got: Boolean? = null
        rule.setContent {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                Box(Modifier.fillMaxSize()) {
                    key(k) { QuestionPage(asked[k], emptyList(), 5, 0, "", null, {}, { got = it }, {}, {}, {}) }
                }
            }
        }
        for (i in asked.indices) {
            k = i
            got = null
            rule.waitForIdle()
            answer(asked[i], i % 2 == 0)
            assertEquals("${asked[i].ask} ${asked[i].spec.cards}", i % 2 == 0, got)
        }
        println("${asked.size} questions tapped: ${asked.groupingBy { it.ask }.eachCount()}")
    }
}
