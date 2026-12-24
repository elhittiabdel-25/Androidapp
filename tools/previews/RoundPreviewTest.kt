package app.usulcards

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
import app.cash.paparazzi.DeviceConfig
import app.cash.paparazzi.Paparazzi
import app.usulcards.data.Ask
import app.usulcards.data.AudioSeg
import app.usulcards.data.Question
import app.usulcards.data.RoundState
import app.usulcards.data.Spec
import app.usulcards.ui.DarkPalette
import app.usulcards.ui.LightPalette
import app.usulcards.ui.LocalPalette
import app.usulcards.ui.QuestionPage
import app.usulcards.ui.RoundCardView
import app.usulcards.ui.RoundEnd
import app.usulcards.ui.Started
import com.android.ide.common.rendering.api.SessionParams
import com.android.resources.Density
import org.junit.Rule
import org.junit.Test

/**
 * «جولة اليوم» without a device: the home card in its states, each kind of question, and the end of a round.
 * Run alone with: gh workflow run previews.yml --ref batch5 -f only=RoundPreviewTest (pictures on branch previews-ui).
 */
class RoundPreviewTest {
    @get:Rule
    val paparazzi = Paparazzi(
        deviceConfig = DeviceConfig.PIXEL_5.copy(density = Density.HIGH, softButtons = false),
        theme = "android:Theme.Material.Light.NoActionBar",
        renderingMode = SessionParams.RenderingMode.SHRINK,
    )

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
    private val match = Question(
        spec(Ask.Match, "a~0", "b~0", "c~0", "d~0"), Ask.Match, "اضغط كلمة ثم معناها",
        pairs = listOf(
            "الْوَرَى" to "الْخَلْقِ", "الْعُسْرَةِ" to "غَزْوَةِ تَبُوكَ فِي وَقْتِ الشِّدَّةِ وَالْحَرِّ",
            "فَجًّا" to "طَرِيقًا وَاسِعًا", "الرِّحَالُ" to "مَا يُوضَعُ عَلَى الْإِبِلِ لِلسَّفَرِ",
        ),
        shuffle = listOf(1, 3, 0, 2),
    )
    private val who = Question(
        spec(Ask.Who), Ask.Who, "من القائل؟",
        "تَأَمَّلْتُ الطُّرُقَ الْكَلَامِيَّةَ فَمَا رَأَيْتُهَا تَشْفِي عَلِيلًا، وَلَا تَرْوِي غَلِيلًا، وَرَأَيْتُ أَقْرَبَ الطُّرُقِ طَرِيقَ الْقُرْآنِ",
        listOf("ابن رشد", "الرازي", "ابن سينا"), 1,
    )
    private val listen = Question(
        spec(Ask.Listen), Ask.Listen, "إلى أين أنزل القرآن جملة واحدة في ليلة القدر؟",
        "أَنْزَلَ اللَّهُ الْقُرْآنَ جُمْلَةً وَاحِدَةً مِنَ اللَّوْحِ الْمَحْفُوظِ إِلَى السَّمَاءِ الدُّنْيَا فِي لَيْلَةِ الْقَدْرِ.",
        listOf("إلى بيت المقدس", "إلى السماء الدنيا", "إلى غار حراء"), 1, clip = AudioSeg("face-0", "face:0", "face", ""),
    )

    @Test
    fun rounds() {
        for ((k, dark) in listOf("light" to false, "dark" to true)) {
            paparazzi.snapshot(name = "01-home-$k") { Home(dark) }
        }
        page("02-choice", choice, emptyList())
        page("03-choice-right", choice, listOf(true), Started(pick = 2, right = true), at = 0)
        page("04-judge", judge, listOf(true, true))
        page("05-judge-wrong", judge, listOf(true, true, false), Started(pick = 0, right = false), at = 2)
        page("06-order", order, listOf(true), Started(placed = 2))
        page("07-match", match, listOf(true, false), Started(matched = listOf(2), word = 1))
        page("08-listen", listen, listOf(true, false, true), Started(reading = true))
        page("09-who-dark", who, listOf(true, false, true, true), dark = true)
        page("10-judge-wrong-dark", judge, listOf(true, true, false), Started(pick = 0, right = false), at = 2, dark = true)
        page("11-order-right-dark", order, listOf(true, true), Started(placed = 4, right = true), at = 1, dark = true)
        val specs = List(5) { spec(Ask.Choice, "card$it") }
        for ((name, results, dark) in listOf(
            Triple("12-end", listOf(true, false, true, true, true), false), Triple("13-end-all-dark", List(5) { true }, true),
        )) {
            val round = RoundState(1, 0, specs, results)
            paparazzi.snapshot(name = name) {
                Phone(dark) {
                    RoundEnd(
                        round, if (dark) 1 else 7, rested = !dark, missed = round.missed.map { it to "غزوة الخندق (الأحزاب)" }, more = !dark,
                        fresh = false, confetti = null, onCard = {}, onAgain = {}, onClose = {},
                    )
                }
            }
        }
    }

    private fun page(name: String, q: Question, results: List<Boolean>, started: Started = Started(), at: Int = results.size, dark: Boolean = false) {
        val title = when (q) { choice -> "أم سلمة رضي الله عنها"; judge -> "زكاة الذهب والفضة والنقود"; order -> "يوم النحر وأيام التشريق"; else -> "" }
        paparazzi.snapshot(name = name) {
            Phone(dark) {
                QuestionPage(q, results, 5, at, title, null, {}, {}, {}, {}, {}, started)
            }
        }
    }

    @Composable
    private fun Home(dark: Boolean) {
        val pal = if (dark) DarkPalette else LightPalette
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl, LocalPalette provides pal) {
            Column(Modifier.width(360.dp).background(pal.bg).padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                RoundCardView(listOf(true, true), "أتقنت 2 من 5، وبعدها تُفتح أول جولة", button = "تعلّم بطاقة") {}
                RoundCardView(emptyList(), "5 أسئلة من بطاقاتك، نحو دقيقتين", "أمس يوم راحتك الأسبوعي، وسلسلتك باقية", "ابدأ") {}
                RoundCardView(listOf(true, false), "بقي لك 3 أسئلة", button = "تابع") {}
                RoundCardView(listOf(true, true, false, true, true), "أضأت 4 من 5 اليوم، وموعدنا غدًا", button = null) {}
            }
        }
    }

    @Composable
    private fun Phone(dark: Boolean, content: @Composable () -> Unit) {
        val pal = if (dark) DarkPalette else LightPalette
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl, LocalPalette provides pal) {
            Box(Modifier.width(360.dp).height(720.dp).background(pal.bg)) { content() }
        }
    }
}
