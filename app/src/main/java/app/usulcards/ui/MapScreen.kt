package app.usulcards.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.withInfiniteAnimationFrameMillis
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Canvas as Paper
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.usulcards.data.Cities
import app.usulcards.data.City
import app.usulcards.data.ContentRepo
import app.usulcards.data.ProgressStore
import app.usulcards.data.Rounds
import java.lang.ref.SoftReference
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.math.ceil
import kotlin.math.max
import kotlin.math.roundToInt

/*
 * The sections as a journey: each one is a city of the old roads of knowledge, all of them open from the first day. A
 * finished path lights one of the city's lamps; its test raises the learner's flag there. The land is in MapArt.kt, the
 * cities in CityArt.kt, why each city in data/Cities.kt.
 */

/** What the map shows of one section: [lit] of its [paths] are finished. */
internal class CityState(val city: City, val section: String, val paths: Int, val lit: Int, val flag: Boolean) {
    val glow: Float get() = if (flag) 1f else if (paths == 0) 0f else lit.toFloat() / paths
    val said: String get() = "${city.name}، قسم $section، أتممت $lit من $paths" +
        if (!flag) "" else if (city.holy) "، واجتزت الاختبار" else "، ورايتك مرفوعة هناك"
}

@Composable
internal fun citiesOf(repo: ContentRepo, progress: ProgressStore): List<CityState> = remember(progress.learned, progress.flags) {
    val open = repo.cards.filter { it.id !in progress.learned }.mapTo(HashSet()) { it.path }      // paths with a card still to learn
    repo.categories.mapNotNull { c ->
        val paths = c.paths.filter { it in repo.paths }
        Cities.of(c.id)?.let { CityState(it, c.title, paths.size, paths.count { p -> p !in open }, c.id in progress.flags) }
    }
}

/** Where the map was left; kept above the screens, so that coming back from a city finds the same view. */
internal class MapPlace(x: Int = 0, y: Int = 0, var set: Boolean = false) {
    val across = ScrollState(x)
    val down = ScrollState(y)
    /** A city just won: the map opens on it, and its flag goes up there. */
    var won: String? = null
}

@Composable
internal fun MapScreen(repo: ContentRepo, progress: ProgressStore, place: MapPlace, onRound: () -> Unit, onCity: (String) -> Unit) {
    val cities = citiesOf(repo, progress)
    val here = remember(progress.learned) { progress.lastModule()?.let { repo.categoryOf(it)?.id } }
    val round = remember(progress.learned, progress.today, progress.round) {
        progress.known(repo).size >= Rounds.UNLOCK && (progress.roundsToday() == 0 || progress.moreDue(repo))
    }
    MapView(
        cities, here, progress.flagName, progress.flagInk, place, fresh = !progress.mapSeen,
        onList = { progress.updateOnMap(false) }, onRound = if (round) onRound else null,
    ) { id ->
        progress.markMapSeen()
        onCity(id)
    }
}

// ------------------------------------------------------------------ the still pictures

/** The land and the cities, drawn once in the background; the last ones are kept while there is memory. */
internal class MapPictures(val world: ImageBitmap, val cities: Map<String, ImageBitmap>, private val glows: Map<String, Float>, private val night: Boolean, private val px: Float) {
    fun fits(glows: Map<String, Float>, night: Boolean, px: Float) = this.glows == glows && this.night == night && this.px == px

    companion object {
        /** The room of a city's picture around its foot, in map units. */
        const val WIDE = 56f
        const val ABOVE = 46f
        const val BELOW = 8f
        private var kept = SoftReference<MapPictures>(null)

        fun kept(glows: Map<String, Float>, night: Boolean, px: Float): MapPictures? = kept.get()?.takeIf { it.fits(glows, night, px) }

        /** [px] = pixels of a map unit on this screen. The land is a little softer than the cities, to stay light. */
        fun paint(glows: Map<String, Float>, night: Boolean, px: Float): MapPictures {
            val old = kept.get()?.takeIf { it.night == night && it.px == px }
            val fine = px.coerceIn(1.5f, 3.2f)
            val world = old?.world ?: picture(MAP_W, MAP_H, fine) { world() }.let { if (night) moonlit(it) else it }
            val cities = glows.mapValues { (id, glow) ->
                old?.takeIf { it.glows[id] == glow }?.cities?.get(id) ?: picture(WIDE, ABOVE + BELOW, px.coerceAtMost(5f)) {
                    city(id, Offset(WIDE / 2f, ABOVE), 1f, glow)
                    if (night) drawRect(Color(0xFF0A1438), Offset.Zero, Size(WIDE, ABOVE + BELOW), alpha = 0.26f, blendMode = BlendMode.SrcAtop)
                }
            }
            return MapPictures(world, cities, glows, night, px).also { kept = SoftReference(it) }
        }

        private fun moonlit(day: ImageBitmap): ImageBitmap {
            val image = ImageBitmap(day.width, day.height)
            Paper(image).drawImage(day, Offset.Zero, Paint().apply { colorFilter = ColorFilter.colorMatrix(ColorMatrix(MoonLight)) })
            return image
        }

        private fun picture(w: Float, h: Float, k: Float, draw: DrawScope.() -> Unit): ImageBitmap {
            val image = ImageBitmap(ceil(w * k).toInt(), ceil(h * k).toInt())
            CanvasDrawScope().draw(Density(1f), LayoutDirection.Ltr, Paper(image), Size(w * k, h * k)) { scale(k, k, Offset.Zero) { draw() } }
            return image
        }
    }
}

@Composable
private fun rememberPictures(glows: Map<String, Float>, night: Boolean, px: Float): MapPictures? {
    var out by remember { mutableStateOf(MapPictures.kept(glows, night, px)) }
    LaunchedEffect(glows, night, px) {
        if (out?.fits(glows, night, px) != true) out = withContext(Dispatchers.Default) {
            try { MapPictures.paint(glows, night, px) } catch (e: OutOfMemoryError) { MapPictures.paint(glows, night, px / 2f) }      // a softer map rather than none
        }
    }
    return out
}

/** Seconds since the screen opened, for what moves by itself; it stands still when the phone's animations are off. */
@Composable
internal fun rememberBreeze(still: Boolean = false): State<Float> {
    val t = remember { mutableFloatStateOf(2.5f) }
    val context = LocalContext.current
    if (!still) LaunchedEffect(Unit) {
        if (animationsOff(context)) return@LaunchedEffect
        val from = withInfiniteAnimationFrameMillis { it }
        while (true) {
            withInfiniteAnimationFrameMillis { t.floatValue = 2.5f + (it - from) / 1000f }
            delay(18)                                      // about thirty pictures a second are enough for clouds
        }
    }
    return t
}

// ------------------------------------------------------------------ the map

/** The map itself, from plain values (also used by its previews, with the [pictures] ready and nothing moving). */
@Composable
internal fun MapView(
    cities: List<CityState>, here: String?, name: String, ink: Int, place: MapPlace, fresh: Boolean,
    onList: () -> Unit, onRound: (() -> Unit)?, pictures: MapPictures? = null, onCity: (String) -> Unit,
) {
    val night = LocalPalette.current == DarkPalette
    val density = LocalDensity.current
    val still = pictures != null
    val t = rememberBreeze(still)
    BoxWithConstraints(Modifier.fillMaxSize().background(if (night) Color(0xFF1D5388) else Color(0xFF37AAC2))) {
        val unit = maxOf(maxHeight / MAP_H, 1.36.dp)
        val px = with(density) { unit.toPx() }
        val wide = with(density) { maxWidth.toPx() }
        val high = with(density) { maxHeight.toPx() }
        val glows = remember(cities) { cities.associate { it.city.id to it.glow } }
        val shown = pictures ?: rememberPictures(glows, night, px)
        val seen by animateFloatAsState(if (shown == null) 0f else 1f, tween(if (still) 0 else 380), label = "map")

        val won = remember { place.won.also { place.won = null } }

        // the first time, the view travels from al-Andalus to the learner's city; later it opens there
        LaunchedEffect(Unit) {
            if (still || (place.set && won == null)) return@LaunchedEffect
            place.set = true
            val goal = citySpots[won ?: here] ?: citySpots.getValue("sira")
            val x = (goal.x * px - wide / 2f).roundToInt().coerceAtLeast(0)
            place.down.scrollTo((goal.y * px - high / 2f).roundToInt().coerceAtLeast(0))
            if (fresh && won == null) {
                place.across.scrollTo(0)
                delay(900)
                place.across.animateScrollTo(x, tween(3200, easing = FastOutSlowInEasing))
            } else {
                place.across.scrollTo(x)
            }
        }

        // west stays on the left whatever the language: only the labels are right-to-left
        CompositionLocalProvider(
            LocalLayoutDirection provides LayoutDirection.Ltr,
            LocalDensity provides Density(density.density, density.fontScale.coerceAtMost(1.15f)),
        ) {
            // one scroll to a box: two on the same one would leave TalkBack able to move the map one way only
            Box(Modifier.fillMaxSize().verticalScroll(place.down)) { Box(Modifier.horizontalScroll(place.across)) {
                Box(Modifier.size(unit * MAP_W, unit * MAP_H).graphicsLayer { alpha = seen; compositingStrategy = CompositingStrategy.ModulateAlpha }) {
                    if (shown != null) {
                        Image(shown.world, contentDescription = null, Modifier.fillMaxSize(), contentScale = ContentScale.FillBounds, filterQuality = FilterQuality.Medium)
                        PlaceNames(unit, night)
                        Canvas(Modifier.fillMaxSize()) { scale(px, px, Offset.Zero) { life(t.value, night) } }
                        val written = rememberFlagText(name, 11.sp, 64.dp)
                        for (c in cities.sortedBy { citySpots.getValue(it.city.id).y }) {
                            CityMarker(c, shown.cities[c.city.id], unit, night, c.city.id == here, c.city.id == won, written, Cloths[ink % Cloths.size], t) { onCity(c.city.id) }
                        }
                    }
                }
            } }
        }

        CompositionLocalProvider(LocalDensity provides Density(density.density, density.fontScale.coerceAtMost(1.15f))) { Row(
            Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            ViewSwitch(onMap = true) { if (!it) onList() }
            Box(Modifier.weight(1f))
            if (onRound != null) {
                Text(
                    "جولة اليوم", fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = Color(0xFFFFD98A),
                    modifier = Modifier.clip(RoundedCornerShape(50)).background(RoundNight).clickable(role = Role.Button, onClick = onRound)
                        .heightIn(min = 44.dp).padding(horizontal = 14.dp, vertical = 11.dp),
                )
            }
            Conquests(cities.count { it.flag }, cities.size, ink)
        } }
        if (shown != null) {
            Column(Modifier.align(Alignment.BottomCenter).fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                MiniMap(shown.world, cities, place.across, px, wide, Modifier.align(Alignment.End))
                var hint by remember { mutableStateOf(fresh) }
                AnimatedVisibility(hint, enter = fadeIn(), exit = fadeOut()) {
                    Column(
                        Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(Color(0xE6101B3E)).clickable(role = Role.Button) { hint = false }.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            "كل مدينة قسم، وكلها مفتوحة لك. اسحب الخريطة، وادخل أي مدينة: كل مسار تتمه يضيء مصباحًا فيها، واختبارها يرفع رايتك عليها.",
                            fontFamily = Fonts.ui, fontSize = 14.sp, lineHeight = 23.sp, color = RoundInk,
                        )
                        Text("فهمت", fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, lineHeight = 24.sp, color = Color(0xFFFFD98A))
                    }
                }
            }
        }
    }
}

/** The names of the seas, the deserts and the rivers, written on the land for the eye alone. */
@Composable
private fun PlaceNames(unit: Dp, night: Boolean) {
    val names = remember { PLACES.split(';').map { it.split(',') } }
    for ((text, x, y, turn, kind) in names) {
        val sea = kind != "d"
        val small = kind == "r"
        Text(
            text, fontFamily = Fonts.naskh, fontWeight = FontWeight.Bold, fontSize = if (small) 10.sp else 14.sp, textAlign = TextAlign.Center, maxLines = 1, softWrap = false,
            color = if (small) (if (night) Color(0xFFB8E4F2) else Color(0xFF14607C)) else if (sea) Color.White.copy(alpha = if (night) 0.65f else 0.88f) else (if (night) Color(0xFFE8CFA2) else Color(0xFF8A5A2A)).copy(alpha = 0.72f),
            style = TextStyle(shadow = Shadow(if (sea && !small) Color(0x66104A66) else if (night) Color(0x660A1438) else Color(0x99FFF6DC), Offset.Zero, 6f)),
            modifier = Modifier.offset(unit * x.toFloat() - 60.dp, unit * y.toFloat() - 12.dp).width(120.dp)
                .graphicsLayer { rotationZ = turn.toFloat() }.clearAndSetSemantics {},
        )
    }
}

@Composable
private fun CityMarker(
    c: CityState, picture: ImageBitmap?, unit: Dp, night: Boolean, here: Boolean, won: Boolean, name: TextLayoutResult?, cloth: Color, t: State<Float>, onClick: () -> Unit,
) {
    val up = remember { Animatable(if (won) 0.12f else 1f) }
    LaunchedEffect(won) {
        if (!won) return@LaunchedEffect
        delay(700)
        up.animateTo(1f, tween(1700, easing = FastOutSlowInEasing))
    }
    val spot = citySpots.getValue(c.city.id)
    val touch = remember { MutableInteractionSource() }
    val pressed by touch.collectIsPressedAsState()
    val grow by animateFloatAsState(if (pressed) 0.94f else 1f, tween(120), label = "press")
    val room = 124.dp
    val left = c.city.id == "iman"                         // its flag flies west: another city's name is on the other side
    Column(
        Modifier.offset(unit * spot.x - room / 2, unit * (spot.y - MapPictures.ABOVE)).width(room).graphicsLayer { scaleX = grow; scaleY = grow },
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(Modifier.size(unit * MapPictures.WIDE, unit * (MapPictures.ABOVE + MapPictures.BELOW)), contentAlignment = Alignment.Center) {
            Canvas(Modifier.fillMaxSize()) {
                val s = size.width / MapPictures.WIDE
                val foot = Offset(size.width / 2f, MapPictures.ABOVE * s)
                if (night) drawCircle(Brush.radialGradient(listOf(Color(0xFFFFB648).copy(alpha = 0.12f + 0.30f * c.glow), Color(0x00FFB648)), foot, 30f * s), 30f * s, foot)
                if (c.flag && c.city.holy) radiance(foot, s, t.value, up.value)
                else if (c.flag) flag(Offset(foot.x + (if (left) -22f else 22f) * s, foot.y), 46f * s, cloth, name, if (left) -1f else 1f, up.value, t.value)
            }
            if (picture != null) Image(picture, contentDescription = null, Modifier.fillMaxSize(), contentScale = ContentScale.FillBounds)
            Canvas(Modifier.fillMaxSize()) {
                val s = size.width / MapPictures.WIDE
                val foot = Offset(size.width / 2f, MapPictures.ABOVE * s)
                garland(foot, s, c.paths, c.lit)
                if (here) pin(Offset(foot.x, foot.y - 40f * s), s, t.value)
            }
            Box(Modifier.size(unit * 48f, unit * 50f).clearAndSetSemantics {}.clickable(touch, indication = null, onClick = onClick))      // the label says it aloud
        }
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            val shape = RoundedCornerShape(10.dp)
            Column(
                Modifier.widthIn(max = 112.dp).clip(shape).background(if (night) Color(0xF0131C36) else Color(0xF2FFFDF5))
                    .border(if (c.flag) 1.5.dp else 1.dp, if (c.flag) Color(0xFFE0A93A) else if (night) Color(0xFF3A4A75) else Color(0xFFD9C08C), shape)
                    .clickable(role = Role.Button, onClick = onClick).clearAndSetSemantics { contentDescription = c.said }
                    .padding(horizontal = 9.dp, vertical = 3.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(c.city.name, fontFamily = Fonts.kufi, fontWeight = FontWeight.Bold, fontSize = 13.sp, lineHeight = 21.sp, maxLines = 1, color = if (night) Color(0xFFF6ECD2) else Color(0xFF3A2A18))
                Text(
                    c.city.label ?: c.section, fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 11.sp, lineHeight = 16.sp, textAlign = TextAlign.Center,
                    color = if (night) Color(0xFFE3BC6A) else Color(0xFF8A5F14),
                )
            }
        }
    }
}

/** The learner's name as a flag bears it: smaller when it is long. */
@Composable
internal fun rememberFlagText(name: String, size: TextUnit, room: Dp): TextLayoutResult? {
    val measurer = rememberTextMeasurer()
    val most = with(LocalDensity.current) { room.toPx() }
    return remember(name, size, most, measurer) {
        fun at(k: Float) = measurer.measure(
            name, TextStyle(fontFamily = Fonts.kufi, fontWeight = FontWeight.Bold, fontSize = size * k, color = Color.White), maxLines = 1, softWrap = false,
        )
        if (name.isBlank()) null else at(1f).let { if (it.size.width <= most) it else at((most / it.size.width).coerceAtLeast(0.5f)) }
    }
}

/** «قائمة | خريطة»: the two ways of seeing the sections. */
@Composable
internal fun ViewSwitch(onMap: Boolean, isNew: Boolean = false, onChange: (Boolean) -> Unit) {
    val pal = LocalPalette.current
    Row(Modifier.clip(RoundedCornerShape(50)).background(pal.surface).border(1.dp, pal.line, RoundedCornerShape(50)).padding(3.dp)) {
        for ((text, map) in listOf("قائمة" to false, "خريطة" to true)) {
            val on = map == onMap
            Row(
                Modifier.clip(RoundedCornerShape(50)).background(if (on) pal.accent else Color.Transparent)
                    .clickable(role = Role.Tab) { onChange(map) }.semantics { selected = on }
                    .widthIn(min = 58.dp).heightIn(min = 40.dp).padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
            ) {
                Text(text, fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = if (on) pal.surface else pal.muted)
                if (map && isNew) {
                    Text(
                        "جديد", fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 11.sp, color = Color(0xFF3A2A0C),
                        modifier = Modifier.clip(RoundedCornerShape(50)).background(Color(0xFFF2C568)).padding(horizontal = 7.dp, vertical = 1.dp),
                    )
                }
            }
        }
    }
}

/** How many cities the learner has passed, beside a small flag. */
@Composable
private fun Conquests(done: Int, all: Int, ink: Int) {
    val pal = LocalPalette.current
    Row(
        Modifier.clip(RoundedCornerShape(50)).background(pal.surface).border(1.dp, pal.line, RoundedCornerShape(50)).heightIn(min = 44.dp)
            .padding(horizontal = 12.dp).clearAndSetSemantics { contentDescription = "اجتزت اختبار $done من $all مدينة" },
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Canvas(Modifier.size(18.dp, 20.dp)) { flag(Offset(size.width * 0.12f, size.height), size.height * 0.98f, Cloths[ink % Cloths.size], null, 1f, 1f, 1f) }
        Text("$done/$all", fontFamily = Fonts.ui, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = pal.ink, maxLines = 1, softWrap = false)
    }
}

/** The whole land in a corner, with the part in view; a tap goes there. */
@Composable
private fun MiniMap(world: ImageBitmap, cities: List<CityState>, across: ScrollState, px: Float, wide: Float, modifier: Modifier) {
    val scope = rememberCoroutineScope()
    val shape = RoundedCornerShape(10.dp)
    Canvas(
        modifier.size(134.dp, 134.dp * (MAP_H / MAP_W)).clip(shape).border(1.5.dp, Color(0xFFFFF6DC), shape)
            .pointerInput(px) {
                detectTapGestures { at -> scope.launch { across.animateScrollTo((at.x / size.width * MAP_W * px - wide / 2f).roundToInt().coerceAtLeast(0), tween(700)) } }
            }.clearAndSetSemantics {},
    ) {
        val k = size.width / MAP_W
        drawImage(world, dstSize = IntSize(size.width.roundToInt(), size.height.roundToInt()), filterQuality = FilterQuality.Medium)
        for (c in cities) {
            val at = citySpots.getValue(c.city.id)
            val r = if (c.flag) 3.dp.toPx() else 2.dp.toPx()
            drawCircle(Color(0xCC3A2412), r + 0.8.dp.toPx(), Offset(at.x * k, at.y * k))
            drawCircle(if (c.flag) Color(0xFFFFC93C) else Color(0xFFFFF8E8), r, Offset(at.x * k, at.y * k))
        }
        val from = across.value / px * k
        drawRoundRect(Color(0xFFD9432F), Offset(from + 1.dp.toPx(), 1.dp.toPx()), Size(max(8f, wide / px * k - 2.dp.toPx()), size.height - 2.dp.toPx()), CornerRadius(7.dp.toPx()), style = Stroke(2.dp.toPx()))
    }
}
