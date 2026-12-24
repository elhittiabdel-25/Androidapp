package app.usulcards

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import androidx.activity.ComponentActivity
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.click
import androidx.compose.ui.test.hasScrollToNodeAction
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTextReplacement
import androidx.compose.ui.test.performTouchInput
import androidx.test.core.app.ApplicationProvider
import app.usulcards.audio.AudioPlayer
import app.usulcards.data.Ask
import app.usulcards.data.Cities
import app.usulcards.data.ContentRepo
import app.usulcards.data.ProgressStore
import app.usulcards.data.Question
import app.usulcards.data.Rounds
import app.usulcards.ui.UsulApp
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.io.File
import java.io.FileOutputStream

/**
 * The map of cities by tapping the real app, with the real cards, without a phone; it also takes pictures of the screens:
 * gh workflow run previews.yml --ref batch5 -f only=MapTapTest (results and pictures on branch preview-logs).
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], qualifiers = "ar-ldrtl-w392dp-h820dp-xhdpi")
class MapTapTest {
    @get:Rule
    val rule = createAndroidComposeRule<ComponentActivity>()

    private val ctx: Context get() = ApplicationProvider.getApplicationContext()
    private val repo by lazy { ContentRepo.load(ctx) }

    /** The app with all the cards of [paths] learned. */
    private fun open(paths: List<String> = emptyList(), before: (ProgressStore) -> Unit = {}): ProgressStore {
        val progress = ProgressStore(ctx)
        progress.markBooksSeen()                       // its glow never rests, and the test waits for rest
        for (p in paths) repo.cardsFor(null, p).forEach { progress.markLearned(it.id) }
        before(progress)
        rule.setContent { UsulApp(repo, progress, AudioPlayer.get(ctx)) }
        return progress
    }

    private fun tap(text: String, inList: Boolean = false) {
        if (inList) rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasText(text))
        rule.onNodeWithText(text).performClick()
        rule.waitForIdle()
    }

    private fun sees(text: String, part: Boolean = false) = rule.onNodeWithText(text, substring = part).assertIsDisplayed()

    private fun back() {
        rule.runOnUiThread { rule.activity.onBackPressedDispatcher.onBackPressed() }
        rule.waitForIdle()
    }

    private fun shot(name: String) {
        rule.waitForIdle()
        rule.runOnUiThread {
            val v = rule.activity.window.decorView
            val b = Bitmap.createBitmap(v.width, v.height, Bitmap.Config.ARGB_8888)
            v.draw(Canvas(b))
            File("build/shots").mkdirs()
            FileOutputStream("build/shots/$name.png").use { b.compress(Bitmap.CompressFormat.PNG, 100, it) }
        }
    }

    /** The map is drawn in the background: wait for its cities. */
    private fun mapReady() {
        val from = System.currentTimeMillis()
        rule.waitUntil(60_000) { rule.onAllNodesWithContentDescription("بخارى", substring = true).fetchSemanticsNodes().isNotEmpty() }
        rule.mainClock.advanceTimeBy(6000)
        rule.waitForIdle()
        println("map ready after ${System.currentTimeMillis() - from} ms")
    }

    private fun city(id: String) = rule.onNodeWithContentDescription(Cities.of(id)!!.name + "، ", substring = true)

    private fun answer(q: Question, right: Boolean) {
        when (q.ask) {
            Ask.Order, Ask.Events -> {
                if (!right) repeat(2) { tap(q.steps.last(), true) }
                for (s in q.steps.dropLast(1)) tap(s, true)
            }
            Ask.Match -> {
                if (!right) repeat(2) { tap(q.pairs[0].first, true); tap(q.pairs[1].second, true) }
                for ((w, m) in q.pairs) { tap(w, true); tap(m, true) }
            }
            else -> tap(q.options[if (right) q.right else (q.right + 1) % q.options.size], true)
        }
    }

    private fun play(progress: ProgressStore, until: Int = 99, right: (Int) -> Boolean) {
        while (progress.test!!.round.at < minOf(until, progress.test!!.round.specs.size)) {
            val r = progress.test!!.round
            val q = Rounds.build(r.specs[r.at], repo.byId, progress.showDiacritics)!!
            answer(q, right(r.at))
            assertEquals("question ${r.at + 1} (${q.ask}) was judged", right(r.at), progress.test!!.round.results.last())
            sees(if (right(r.at)) "أحسنت!" else "لا بأس، تأمّلها مرة أخرى")
            tap(if (r.at == r.specs.size - 1) "انظر نتيجتك" else "التالي")
        }
    }

    @Test
    fun aFlagOverBukhara() {
        val progress = open(listOf("جوامع الكلم", "مصطلح الحديث", "الصيام", "أساسيات التوحيد")) { it.rememberCard("جوامع الكلم", "x") }
        shot("1-list")
        tap("خريطة")
        mapReady()
        assertTrue(progress.onMap)
        shot("2-map-first")
        tap("فهمت")
        assertTrue(rule.onAllNodesWithText("فهمت").fetchSemanticsNodes().isEmpty())
        city("sira").performScrollTo()
        shot("3-map-hijaz")
        city("hadith").performScrollTo().performClick()
        rule.waitForIdle()
        sees("بلد الإمام البخاري، صاحب أصح كتاب بعد كتاب الله.")
        shot("4-city")
        tap("ابدأ الاختبار", true)
        shot("5-test")
        play(progress, until = 3) { true }
        back()
        rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasText("تابع"))
        sees("بقي لك 7 أسئلة")
        rule.onAllNodesWithText("تابع").fetchSemanticsNodes().let { assertTrue(it.isNotEmpty()) }
        tap("بقي لك 7 أسئلة")
        play(progress) { it != 5 }
        assertEquals(listOf("hadith"), progress.flags)
        sees("اجتزت اختبار بخارى")
        rule.onNode(hasSetTextAction()).performTextInput("عبد المغيث")
        rule.onNodeWithContentDescription("أحمر").performClick()
        shot("6-write-name")
        tap("ارفع الراية", true)
        rule.mainClock.advanceTimeBy(4000)
        shot("7-raised")
        assertEquals("عبد المغيث" to 2, progress.flagName to progress.flagInk)
        tap("انظر الخريطة")
        mapReady()
        assertTrue(progress.mapSeen && progress.onMap)
        shot("8-map-with-flag")
        city("hadith").assertIsDisplayed()
        city("hadith").performClick()
        rule.waitForIdle()
        tap("رايتك مرفوعة هنا. غيّر اسمك أو لونها")
        rule.onNode(hasSetTextAction()).performTextReplacement("سعيد")
        rule.onNodeWithContentDescription("أزرق").performClick()
        shot("9-rename")
        tap("احفظ", true)
        assertEquals("سعيد" to 1, progress.flagName to progress.flagInk)
        back()
        mapReady()
        tap("قائمة")
        assertTrue(!progress.onMap)
        sees("افتح قسمًا لترى مساراته، ثم اختر مسارًا لتبدأ بطاقاته.")
        // the same city from the list
        tap("الحديث وعلومه", true)
        rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasText("رايتك مرفوعة في بخارى"))
        shot("9b-list-open")
        tap("رايتك مرفوعة في بخارى")
        sees("بلد الإمام البخاري، صاحب أصح كتاب بعد كتاب الله.")
        back()
        sees("رايتك مرفوعة في بخارى")
    }

    @Test
    fun notYet() {
        val progress = open { it.updateOnMap(true) }
        mapReady()
        city("muamalat").performScrollTo().performClick()
        rule.waitForIdle()
        tap("ابدأ الاختبار", true)
        play(progress) { it > 2 }
        assertTrue(progress.flags.isEmpty())
        sees("أصبت 7 من 10")
        shot("10-not-yet")
        tap("أعد المحاولة")
        assertEquals(0, progress.test!!.round.at)
        back()
        sees("فاس")
    }

    @Test
    fun noNameOverMakkah() {
        val progress = open(repo.category("hajj")!!.paths) { it.updateOnMap(true); it.updateFlag("سعيد", 1) }
        mapReady()
        city("hajj").performScrollTo().performClick()
        rule.waitForIdle()
        shot("11-makkah")
        tap("ابدأ الاختبار", true)
        play(progress) { it > 1 }
        rule.mainClock.advanceTimeBy(4000)
        assertEquals(listOf("hajj"), progress.flags)
        sees("لا يُكتب فوقها اسم أحد", part = true)
        assertTrue(rule.onAllNodesWithText("ارفع الراية").fetchSemanticsNodes().isEmpty())
        shot("12-makkah-lit")
        tap("إلى المدينة")
        sees("فيها بيت الله الحرام، وإليه يحج المسلمون من كل بلد.")
        back()
        mapReady()
        city("hajj").performScrollTo()
        shot("13-map-makkah")
    }

    /** Each city opens by its name and by its picture, whatever stands beside it. */
    @Test
    fun everyCityOpens() {
        open { p ->
            p.updateOnMap(true); p.markMapSeen(); p.updateFlag("عبد المغيث الفاسي", 0)
            for (c in repo.categories) { p.openTest(repo, c.id); repeat(p.test!!.round.specs.size) { p.answerTest(true) } }
        }
        mapReady()
        for ((k, c) in repo.categories.withIndex()) {
            for (picture in listOf(false, true)) {
                city(c.id).performScrollTo()
                rule.waitForIdle()
                if (picture) city(c.id).performTouchInput { click(Offset(width / 2f, -45f * density)) } else city(c.id).performClick()
                rule.waitForIdle()
                sees(Cities.of(c.id)!!.why)
                back()
            }
            if (k % 4 == 0) { city(c.id).performScrollTo(); shot("20-all-${c.id}") }
        }
    }

    @Test
    @Config(qualifiers = "ar-ldrtl-w360dp-h640dp-night-xhdpi")
    fun smallPhoneAtNightWithLargeText() {
        RuntimeEnvironment.setFontScale(1.3f)
        val progress = open(listOf("أذكار الأحوال", "الصلاة", "الطهارة")) { p ->
            p.updateOnMap(true); p.updateFlag("مريم", 4)
            for (id in listOf("adhkar", "manhaj", "quran")) { p.openTest(repo, id); repeat(p.test!!.round.specs.size) { p.answerTest(true) } }
        }
        mapReady()
        shot("14-night-first")
        progress.markMapSeen()
        city("tahara").performScrollTo()
        shot("15-night-sham")
        city("adhkar").performClick()
        rule.waitForIdle()
        shot("16-night-city")
        back()
        mapReady()
        tap("قائمة")
        shot("17-night-list")
    }
}
