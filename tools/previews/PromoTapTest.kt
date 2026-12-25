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
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import app.usulcards.data.AudioSeg
import app.usulcards.data.RoundState
import app.usulcards.data.Spec
import app.usulcards.ui.DarkPalette
import app.usulcards.ui.LightPalette
import app.usulcards.ui.LocalPalette
import app.usulcards.ui.QuestionPage
import app.usulcards.ui.RoundCardView
import app.usulcards.ui.RoundEnd
import app.usulcards.ui.Started
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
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
 * Real screens for a promo video, sharp (three pixels a dp): search as it is typed, the books, a card, the map with flags.
 * gh workflow run previews.yml --ref batch5 -f only=PromoTapTest (pictures on branch preview-logs).
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], qualifiers = "ar-ldrtl-w392dp-h820dp-xxhdpi")
class PromoTapTest {
    @get:Rule
    val rule = createAndroidComposeRule<ComponentActivity>()

    private val ctx: Context get() = ApplicationProvider.getApplicationContext()
    private val repo by lazy { ContentRepo.load(ctx) }

    private fun open(paths: List<String> = emptyList(), before: (ProgressStore) -> Unit = {}): ProgressStore {
        val today = java.time.LocalDate.now()
        ctx.getSharedPreferences("progress", Context.MODE_PRIVATE).edit().putInt("streak", 12).putString("streakLast", today.minusDays(1).toString()).commit()
        val progress = ProgressStore(ctx)
        progress.markBooksSeen()
        for (p in paths) repo.cardsFor(null, p).forEach { progress.markLearned(it.id) }
        before(progress)
        rule.setContent { UsulApp(repo, progress, AudioPlayer.get(ctx)) }
        return progress
    }

    private fun tap(text: String, inList: Boolean = false) {
        if (inList) rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasText(text))
        rule.onAllNodesWithText(text)[0].performClick()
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

    private val some = listOf("جوامع الكلم", "مصطلح الحديث", "الصيام", "أساسيات التوحيد", "أركان الإيمان", "أذكار الأحوال", "الطهارة")

    @Test
    fun search() {
        open(some)
        shot("h-home")
        rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasText("ابحث في البطاقات"))
        tap("ابحث في البطاقات")
        shot("s-empty")
        for ((n, q) in listOf("الصبر", "الدعاء", "الصلاة").withIndex()) for (k in 1..q.length) {
            if (n == 2 && k < q.length) continue
            rule.onNode(hasSetTextAction()).performTextReplacement(q.take(k))
            rule.mainClock.advanceTimeBy(600)
            if (k >= 2) rule.waitUntil(30_000) { rule.mainClock.advanceTimeBy(50); rule.onAllNodesWithText("نتيجة", substring = true).fetchSemanticsNodes().size + rule.onAllNodesWithText("عدد النتائج", substring = true).fetchSemanticsNodes().size > 0 }
            shot("s-$n-$k")
        }
    }

    /** The card page never rests (its picture moves): the clock is moved by hand. */
    @Test
    fun card() {
        open(some)
        rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasText("ابحث في البطاقات"))
        tap("ابحث في البطاقات")
        rule.onNode(hasSetTextAction()).performTextReplacement("شعب الإيمان بضع وسبعون")
        rule.mainClock.advanceTimeBy(600)
        rule.waitUntil(30_000) { rule.mainClock.advanceTimeBy(50); rule.onAllNodesWithText("شعب الإيمان: بضع", substring = true).fetchSemanticsNodes().isNotEmpty() }
        rule.mainClock.autoAdvance = false
        rule.onAllNodesWithText("شعب الإيمان: بضع", substring = true)[0].performClick()
        for (k in 1..3) { rule.mainClock.advanceTimeBy(900); shot("c-card-$k") }
    }

    // the questions of RoundPreviewTest, sharper
    private fun spec(ask: Ask, vararg cards: String = arrayOf("x")) = Spec(ask, cards.toList(), 1)

    private val choice = Question(
        spec(Ask.Choice), Ask.Choice, "بماذا أشارت أم سلمة يوم الحديبية؟",
        options = listOf("أن يدخل مكة بالقوة", "أن يرجع دون صلح", "أن ينحر ويحلق أمام أصحابه"), right = 2,
        explain = "أشارت عليه أن ينحر ويحلق، فلما رأوه فعل ذلك قاموا فنحروا وحلقوا.",
    )
    private val judge = Question(
        spec(Ask.TrueFalse), Ask.TrueFalse, "كم نصاب الذهب بالغرامات تقريبا؟", "595 غراما", listOf("صحيح", "خطأ"), 1,
        explain = "الجواب: 85 غراما، وهي عشرون مثقالا. نصاب الذهب عشرون مثقالا تساوي نحو خمسة وثمانين غراما، ونصاب الفضة مئتا درهم، والواجب ربع العشر.",
    )
    private val order = Question(
        spec(Ask.Order), Ask.Order, "رتّب أعمال الحاج يوم النحر",
        steps = listOf("يَرْمِي الْحَاجُّ جَمْرَةَ الْعَقَبَةِ", "يَنْحَرُ هَدْيَهُ", "يَحْلِقُ أَوْ يُقَصِّرُ", "يَطُوفُ لِلْإِفَاضَةِ"),
        shuffle = listOf(2, 0, 3, 1),
    )

    @Test
    fun rounds() {
        var page by mutableStateOf<@Composable () -> Unit>({})
        rule.setContent {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl, LocalPalette provides LightPalette) {
                Box(Modifier.fillMaxSize().background(LightPalette.bg)) { page() }
            }
        }
        fun ask(name: String, q: Question, results: List<Boolean>, started: Started = Started(), at: Int = results.size, title: String = "") {
            page = {}; rule.waitForIdle()
            page = { QuestionPage(q, results, 5, at, title, null, {}, {}, {}, {}, {}, started) }
            rule.waitForIdle(); rule.mainClock.advanceTimeBy(1500); shot(name)
        }
        val yes = listOf(true)
        ask("r-1", choice, emptyList())
        ask("r-1-right", choice, yes, Started(pick = 2, right = true), at = 0, title = "أم سلمة رضي الله عنها")
        for (k in 0..3) ask("r-2-$k", order, yes, Started(placed = k))
        ask("r-2-right", order, yes + yes, Started(placed = 4, right = true), at = 1, title = "يوم النحر وأيام التشريق")
        ask("r-3", judge, yes + yes)
        ask("r-3-wrong", judge, yes + yes + false, Started(pick = 0, right = false), at = 2, title = "زكاة الذهب والفضة والنقود")
        val round = RoundState(1, 0, List(5) { spec(Ask.Choice, "card$it") }, listOf(true, true, false, true, true))
        page = { RoundEnd(round, 13, rested = false, missed = round.missed.map { it to "زكاة الذهب والفضة والنقود" }, more = true, fresh = false, confetti = null, onCard = {}, onAgain = {}, onClose = {}) }
        rule.waitForIdle(); rule.mainClock.advanceTimeBy(2500); shot("r-end")
    }

    @Test
    fun books() {
        open(some)
        tap("الكتب")
        shot("b-shelf")
        val name = repo.shelf.first { it.title.contains("الملحدين") }.title
        rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasText(name))
        shot("b-shelf-book")
        tap(name)
        shot("b-book")
    }

    @Test
    @Config(qualifiers = "ar-ldrtl-w392dp-h2600dp-xxhdpi")
    fun tall() {
        open(some)
        tap("الكتب")
        shot("b-shelf-tall")
        tap(repo.shelf.first { it.title.contains("الملحدين") }.title, true)
        shot("b-book-tall")
    }

    @Test
    fun map() {
        open(some + listOf("الصلاة", "الحج", "السيرة")) { p ->
            p.updateOnMap(true); p.markMapSeen(); p.updateFlag("عبد الله", 0)
            for (id in listOf("hadith", "tajwid", "quran", "usra", "adhkar", "siyam", "tawhid", "manhaj", "sira")) { p.openTest(repo, id); repeat(p.test!!.round.specs.size) { p.answerTest(true) } }
        }
        rule.waitUntil(90_000) { rule.onAllNodesWithContentDescription("بخارى", substring = true).fetchSemanticsNodes().isNotEmpty() }
        rule.mainClock.advanceTimeBy(6000)
        for (id in listOf("sira", "hadith", "quran", "tajwid")) {
            rule.onNodeWithContentDescription(Cities.of(id)!!.name + "، ", substring = true).performScrollTo()
            rule.waitForIdle()
            shot("m-$id")
            println("map ready at $id: " + listOf("sira", "hajj", "quran", "tajwid", "hadith").joinToString("; ") { "$it " + rule.onNodeWithContentDescription(Cities.of(it)!!.name + "، ", substring = true).fetchSemanticsNode().let { n -> "${n.positionInRoot} ${n.size}" } })
        }
        rule.onNodeWithContentDescription(Cities.of("quran")!!.name + "، ", substring = true).performScrollTo().performClick()
        rule.waitForIdle()
        shot("m-city")
    }
}
