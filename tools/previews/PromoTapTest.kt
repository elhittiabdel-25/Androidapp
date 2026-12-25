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
        rule.onNode(hasSetTextAction()).performTextReplacement("شعب الإيمان بضع وسبعون")
        rule.mainClock.advanceTimeBy(600)
        rule.waitUntil(30_000) { rule.mainClock.advanceTimeBy(50); rule.onAllNodesWithText("شعب الإيمان: بضع", substring = true).fetchSemanticsNodes().isNotEmpty() }
        rule.onAllNodesWithText("شعب الإيمان: بضع", substring = true)[0].performClick()
        rule.waitForIdle()
        rule.mainClock.advanceTimeBy(1500)
        shot("c-card")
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
