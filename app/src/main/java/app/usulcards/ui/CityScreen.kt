package app.usulcards.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.usulcards.audio.AudioPlayer
import app.usulcards.data.CityTest
import app.usulcards.data.ContentRepo
import app.usulcards.data.ProgressStore
import app.usulcards.data.RoundState
import app.usulcards.data.Rounds

private val Gilded = Color(0xFFF2C568)

/** A city of the map from inside: why this city, the section's paths, and at the end its test. */
@Composable
internal fun CityScreen(
    repo: ContentRepo, progress: ProgressStore, id: String, prog: ShelfProgress, onBack: () -> Unit, onOpenPath: (String) -> Unit, onTest: () -> Unit,
) {
    val c = citiesOf(repo, progress).firstOrNull { it.city.id == id } ?: return
    val section = repo.category(id) ?: return
    CityPage(
        c, section.paths.filter { it in repo.paths }, prog, progress.flagName, progress.flagInk, Rounds.testSize(repo.cardsFor(id, null).size),
        progress.test?.takeIf { it.city == id }?.round?.takeIf { !it.done && it.at > 0 }, from = if (progress.onMap) "الخريطة" else "الأقسام",
        onBack = onBack, onOpenPath = onOpenPath, onTest = onTest, onFlag = { name, ink -> progress.updateFlag(name, ink) },
    )
}

/** The page itself, from plain values (also used by its previews). */
@Composable
internal fun CityPage(
    c: CityState, paths: List<String>, prog: ShelfProgress, name: String, ink: Int, questions: Int, underWay: RoundState?, from: String,
    onBack: () -> Unit, onOpenPath: (String) -> Unit, onTest: () -> Unit, onFlag: (String, Int) -> Unit, still: Boolean = false,
) {
    val pal = LocalPalette.current
    var editing by remember { mutableStateOf(false) }
    var draft by remember(name) { mutableStateOf(name) }
    var dye by remember(ink) { mutableIntStateOf(ink) }
    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Row(Modifier.fillMaxWidth().padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.size(48.dp).clip(CircleShape).clickable(role = Role.Button, onClick = onBack).semantics { contentDescription = "رجوع" },
                    contentAlignment = Alignment.Center,
                ) { Text("→", fontSize = 22.sp, color = pal.ink) }
                Text(from, fontFamily = Fonts.ui, fontSize = 14.sp, color = pal.muted)
            }
        }
        item { CityPicture(c, if (editing) draft else name, if (editing) dye else ink, up = 1f, shine = if (c.flag) 1f else 0f, still = still) }
        item {
            Column(Modifier.padding(horizontal = 4.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(c.city.name, fontFamily = Fonts.kufi, fontWeight = FontWeight.Bold, fontSize = 26.sp, lineHeight = 42.sp, color = pal.ink)
                Text("قسم ${c.section}", fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, lineHeight = 25.sp, color = pal.gold)
                Text(c.city.why, fontFamily = Fonts.naskh, fontSize = 17.sp, lineHeight = 32.sp, color = pal.ink, modifier = Modifier.padding(top = 4.dp))
            }
        }
        if (c.flag && !c.city.holy) {
            item {
                Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (!editing) {
                        Text(
                            if (name.isEmpty()) "رايتك مرفوعة هنا. اكتب اسمك عليها" else "رايتك مرفوعة هنا. غيّر اسمك أو لونها",
                            fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, lineHeight = 25.sp, color = pal.accent,
                            modifier = Modifier.clip(RoundedCornerShape(10.dp)).clickable(role = Role.Button) { editing = true }.padding(horizontal = 4.dp, vertical = 12.dp),
                        )
                    }
                    AnimatedVisibility(editing) {
                        FlagEditor(draft, dye, "احفظ", { draft = it }, { dye = it }) {
                            onFlag(draft, dye)
                            editing = false
                        }
                    }
                }
            }
        }
        item {
            Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(pal.surface).border(1.dp, pal.line, RoundedCornerShape(16.dp))) {
                Text(
                    if (c.lit == c.paths) "أضأت مصابيحها كلها" else "كل مسار تتمّه يضيء مصباحًا: ${c.lit} من ${c.paths}",
                    fontFamily = Fonts.ui, fontSize = 13.sp, lineHeight = 21.sp, color = pal.muted,
                    modifier = Modifier.fillMaxWidth().background(pal.goldSoft).padding(horizontal = 14.dp, vertical = 10.dp),
                )
                paths.forEachIndexed { k, p ->
                    if (k > 0) Box(Modifier.fillMaxWidth().padding(horizontal = 14.dp).height(1.dp).background(pal.line))
                    ModuleRowView(p, prog.doneCount(p), prog.cardCount(p), prog.started(p), pal.gold) { onOpenPath(p) }
                }
            }
        }
        item { TestCard(c, questions, underWay, onTest) }
        item { Box(Modifier.height(10.dp)) }
    }
}

/** The city in its land; its flag [up] the mast, or its light. */
@Composable
private fun CityPicture(c: CityState, name: String, ink: Int, up: Float, shine: Float, still: Boolean, modifier: Modifier = Modifier) {
    val night = LocalPalette.current == DarkPalette
    val t = rememberBreeze(still)
    val written = rememberFlagText(name, 15.sp, 70.dp)
    Canvas(modifier.fillMaxWidth().height(216.dp).clip(RoundedCornerShape(20.dp)).semantics { contentDescription = c.said }) {
        cityScene(c.city.id, c.glow, c.paths, c.lit, night, t.value, aside = c.flag && !c.city.holy) { foot, s ->
            if (c.city.holy) { if (shine > 0f) radiance(foot, s, t.value, shine) }
            else if (c.flag) flag(Offset(foot.x + 25f * s, foot.y - 2f * s), 48f * s, Cloths[ink % Cloths.size], written, 1f, up, t.value)
        }
    }
}

@Composable
private fun TestCard(c: CityState, questions: Int, underWay: RoundState?, onTest: () -> Unit) {
    Column(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)).background(RoundNight).clickable(role = Role.Button, onClick = onTest).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Text("اختبار ${c.city.name}", fontFamily = Fonts.kufi, fontWeight = FontWeight.Bold, fontSize = 20.sp, lineHeight = 33.sp, color = RoundInk)
        val need = Rounds.need(questions)
        val line = when {
            underWay != null -> when (val left = underWay.specs.size - underWay.at) {
                1 -> "بقي لك سؤال واحد"
                2 -> "بقي لك سؤالان"
                else -> "بقي لك $left أسئلة"
            }
            c.flag -> "اجتزته، ويمكنك إعادته متى شئت بأسئلة أخرى."
            c.city.holy -> "$questions أسئلة من بطاقات القسم. أصب في $need منها تُضئ ${c.city.name} كلها."
            else -> "$questions أسئلة من بطاقات القسم. أصب في $need منها تُرفع رايتك في ${c.city.name} وعليها اسمك."
        }
        Text(line, fontFamily = Fonts.ui, fontSize = 14.sp, lineHeight = 24.sp, color = RoundMuted)
        if (underWay == null && !c.flag && c.lit < c.paths) {
            Text("خضه متى شئت، وهو أيسر بعد إتمام المسارات.", fontFamily = Fonts.ui, fontSize = 14.sp, lineHeight = 24.sp, color = RoundMuted)
        }
        Text(
            if (underWay != null) "تابع" else if (c.flag) "أعد الاختبار" else "ابدأ الاختبار",
            fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, color = Color(0xFF17224A),
            modifier = Modifier.padding(top = 4.dp).clip(RoundedCornerShape(12.dp)).background(Gilded).padding(horizontal = 18.dp, vertical = 11.dp),
        )
    }
}

// ------------------------------------------------------------------ the test and its end

/** The test under way, question after question, then its result. */
@Composable
internal fun TestScreen(
    repo: ContentRepo, progress: ProgressStore, player: AudioPlayer, confetti: ConfettiState, onCard: (String) -> Unit, onMap: () -> Unit, onClose: () -> Unit,
) {
    val test = progress.test ?: return
    val c = citiesOf(repo, progress).firstOrNull { it.city.id == test.city } ?: return
    val marks = progress.showDiacritics
    Asking(repo, progress, player, test.round, "اختبار ${c.city.name}", test = true, onAnswer = { progress.answerTest(it) }, onCard, onClose) { fresh ->
        if (test.passed) {
            TestPassed(c, test, progress.flagName, progress.flagInk, fresh, confetti, onFlag = { name, ink -> progress.updateFlag(name, ink) }, onMap = onMap, onClose = onClose)
        } else {
            TestFailed(c, test, test.round.missed.map { it to repo.titleOf(it, marks) }, onCard, onAgain = { progress.openTest(repo, test.city) }, onClose)
        }
    }
}

/** Passed: the flag goes up, with the name written first if there is none yet; a holy city fills with light instead. */
@Composable
internal fun TestPassed(
    c: CityState, test: CityTest, name: String, ink: Int, fresh: Boolean, confetti: ConfettiState?, onFlag: (String, Int) -> Unit, onMap: () -> Unit, onClose: () -> Unit, still: Boolean = false,
) {
    val pal = LocalPalette.current
    val holy = c.city.holy
    var draft by remember { mutableStateOf(name) }
    var dye by remember { mutableIntStateOf(ink) }
    var raised by remember { mutableStateOf(holy || name.isNotEmpty() || !fresh) }
    var center by remember { mutableStateOf(Offset.Zero) }
    val rise = remember { Animatable(if (raised && !fresh) 1f else if (holy) 0f else 0.3f) }
    LaunchedEffect(raised) {
        if (!raised || rise.value == 1f) return@LaunchedEffect
        rise.animateTo(1f, tween(1500, easing = FastOutSlowInEasing))
        confetti?.burst(center, listOf(Color(0xFFFFD36B), Color(0xFFF2C568), if (holy) Color(0xFFFFF1C2) else Cloths[dye % Cloths.size], pal.ok), 70)
    }
    Column(Modifier.fillMaxSize().background(pal.bg).imePadding()) {
        LazyColumn(Modifier.weight(1f).fillMaxWidth(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item {
                CityPicture(c, draft.trim(), dye, up = rise.value, shine = if (holy) rise.value else 0f, still = still, modifier = Modifier.onGloballyPositioned { center = it.boundsInRoot().center })
            }
            item {
                Column(Modifier.padding(horizontal = 4.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        "اجتزت اختبار ${c.city.name}", fontFamily = Fonts.kufi, fontWeight = FontWeight.Bold, fontSize = 24.sp, lineHeight = 40.sp, color = pal.ink,
                        modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
                    )
                    Text(
                        "أصبت ${test.round.right} من ${test.round.specs.size}، بارك الله في علمك." +
                            if (holy) " أضاءت ${c.city.name} كلها، وتوقيرًا لها لا يُكتب فوقها اسم أحد." else if (raised) " رايتك الآن في ${c.city.name}." else "",
                        fontFamily = Fonts.ui, fontSize = 15.sp, lineHeight = 26.sp, color = pal.muted,
                    )
                }
            }
            if (!raised) item {
                FlagEditor(draft, dye, "ارفع الراية", { draft = it }, { dye = it }) {
                    onFlag(draft, dye)
                    raised = true
                }
            }
        }
        if (raised) Row(Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            WideButton("إلى المدينة", pal.accent, Modifier.weight(1f), filled = false, onClick = onClose)
            WideButton("انظر الخريطة", pal.accent, Modifier.weight(1f), onClick = onMap)
        }
    }
}

/** Not yet: the lamps of the right answers, and the cards to read again. */
@Composable
internal fun TestFailed(c: CityState, test: CityTest, missed: List<Pair<String, String>>, onCard: (String) -> Unit, onAgain: () -> Unit, onClose: () -> Unit) {
    val pal = LocalPalette.current
    val count = test.round.specs.size
    Column(Modifier.fillMaxSize().background(pal.bg)) {
        LazyColumn(Modifier.weight(1f).fillMaxWidth(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item {
                Column(
                    Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)).background(RoundNight).padding(bottom = 22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Lamps(test.round.results, count, Modifier.height(110.dp))
                    Text("أصبت ${test.round.right} من $count", fontFamily = Fonts.kufi, fontWeight = FontWeight.Bold, fontSize = 25.sp, lineHeight = 42.sp, color = RoundInk)
                    Text(
                        "يكفيك ${test.need} لاجتياز اختبار ${c.city.name}. راجع هذه البطاقات ثم أعد المحاولة.",
                        fontFamily = Fonts.ui, fontSize = 15.sp, lineHeight = 25.sp, color = RoundMuted, modifier = Modifier.padding(horizontal = 20.dp),
                    )
                }
            }
            items(missed, key = { it.first }) { (id, title) -> MissedRow(title) { onCard(id) } }
        }
        Row(Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            WideButton("إلى المدينة", pal.accent, Modifier.weight(1f), filled = false, onClick = onClose)
            WideButton("أعد المحاولة", pal.accent, Modifier.weight(1f), onClick = onAgain)
        }
    }
}

/** The name on the flag and its colour. */
@Composable
private fun FlagEditor(name: String, ink: Int, button: String, onName: (String) -> Unit, onInk: (Int) -> Unit, onSave: () -> Unit) {
    val pal = LocalPalette.current
    val focus = LocalFocusManager.current
    fun save() {
        focus.clearFocus()
        onSave()
    }
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = name, onValueChange = { onName(it.take(ProgressStore.FLAG_LETTERS)) }, modifier = Modifier.fillMaxWidth(), singleLine = true, shape = RoundedCornerShape(14.dp),
            label = { Text("اسمك على الراية", fontFamily = Fonts.ui) },
            textStyle = TextStyle(color = pal.ink, fontSize = 17.sp, fontFamily = Fonts.ui),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done), keyboardActions = KeyboardActions(onDone = { save() }),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = pal.accent, unfocusedBorderColor = pal.line, cursorColor = pal.accent, focusedLabelColor = pal.accent, unfocusedLabelColor = pal.muted),
        )
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            for ((i, cloth) in Cloths.withIndex()) {
                val on = i == ink % Cloths.size
                Box(
                    Modifier.size(48.dp).clip(CircleShape).clickable(role = Role.RadioButton) { onInk(i) }.semantics { contentDescription = CLOTH_NAMES[i]; selected = on }
                        .padding(4.dp).clip(CircleShape).background(cloth).border(if (on) 3.dp else 0.dp, if (on) pal.ink else cloth, CircleShape),
                    contentAlignment = Alignment.Center,
                ) { if (on) Icon(Icons.Filled.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp)) }
            }
        }
        WideButton(button, pal.accent, onClick = { save() })
        Text("اسمك محفوظ على هاتفك، ولا يُرسل إلينا.", fontFamily = Fonts.ui, fontSize = 13.sp, lineHeight = 21.sp, color = pal.muted)
    }
}

private val CLOTH_NAMES = listOf("أخضر", "أزرق", "أحمر", "برتقالي", "بنفسجي")
