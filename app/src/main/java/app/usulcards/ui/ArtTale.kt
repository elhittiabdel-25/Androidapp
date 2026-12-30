package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/*
 * The stage of the stories (2026-12-30): settings and props for «قصص الأنبياء» and «قصص الصحابة», so that a scene is written
 * as what stands where and when. Positions are shares of the picture (x of its width, y of its height), sizes shares of its
 * width; `at` is the moment of the beat (0..1) at which a thing comes in. The codex holds: a prophet is a named light, a
 * companion his name in a roundel, an angel a cool light, Shaytan smoke; people without a name are faceless figures.
 */

internal enum class Land { Day, Dawn, Dusk, Night, Storm, Sea, NightSea, Deep, Cave, Hall, Garden, Smoke, Map }

/** Where a story happens: the sky, and the ground from [g] down. */
internal fun DrawScope.setting(s: Land, t: Float, g: Float = 0.78f) {
    val w = size.width
    val h = size.height
    val y = h * g
    fun sky(vararg c: Long) = drawRect(Brush.verticalGradient(c.map { Color(it) }, endY = y), size = Size(w, y + 1f))
    fun ground(a: Long, b: Long) = drawRect(Brush.verticalGradient(listOf(Color(a), Color(b)), startY = y, endY = h), Offset(0f, y), Size(w, h - y))
    fun dunes(near: Long, far: Long) {
        for ((k, col) in listOf(far, near).withIndex()) {
            val p = Path().apply {
                moveTo(0f, h); lineTo(0f, y - h * (0.05f - 0.03f * k))
                quadraticTo(w * (0.2f + 0.12f * k), y - h * (0.13f - 0.05f * k), w * 0.5f, y - h * (0.03f - 0.01f * k))
                quadraticTo(w * (0.76f - 0.1f * k), y + h * (0.03f - 0.02f * k), w, y - h * (0.09f - 0.05f * k)); lineTo(w, h); close()
            }
            drawPath(p, Color(col))
        }
    }
    fun stars(alpha: Float) {
        for (k in 0 until 46) {
            val x = ((k * 0.618f + 0.13f) % 1f) * w
            val sy = ((k * 0.377f + 0.05f) % 1f) * y * 0.8f
            drawCircle(Color(0xFFFFF4DC), w * (0.0014f + 0.0016f * (k % 3)), Offset(x, sy), alpha = alpha * (0.35f + 0.3f * sin(t * 1.1f + k)))
        }
    }
    when (s) {
        Land.Day -> { sky(0xFF6FA8C9, 0xFFA9CCD6, 0xFFF0DFB8); dunes(0xFFD9B06E, 0xFFC99A5C) }
        Land.Dawn -> { sky(0xFF37406E, 0xFFB2708A, 0xFFF4B87C); softGlow(Offset(w * 0.5f, y), w * 0.34f, Color(0xFFFFD79A), 0.55f); dunes(0xFF7C5748, 0xFF8E5F58) }
        Land.Dusk -> { sky(0xFF2B2450, 0xFF7A3F63, 0xFFE08A5A); dunes(0xFF5A3A3E, 0xFF6E4448) }
        Land.Night -> { sky(0xFF0C1230, 0xFF1D2550, 0xFF3A3F6E); stars(1f); dunes(0xFF2A2C48, 0xFF353758) }
        Land.Storm -> { sky(0xFF20262E, 0xFF3D4650, 0xFF6B7276); ground(0xFF4A4A46, 0xFF2A2C2C) }
        Land.Sea -> { sky(0xFF5C93B8, 0xFFA6CBD4, 0xFFF3E2BE); ground(0xFF2F7390, 0xFF123A52) }
        Land.NightSea -> { sky(0xFF070C20, 0xFF141C40, 0xFF2A3360); stars(0.8f); ground(0xFF12314C, 0xFF061424) }
        Land.Deep -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF1C5470), Color(0xFF0B2A42), Color(0xFF030C18))))
            for (k in 0 until 14) drawCircle(Color(0xFFBFE4F0), w * (0.003f + 0.003f * (k % 3)), Offset(w * ((k * 0.37f + 0.1f) % 1f), h * (1f - ((t * 0.05f + k * 0.13f) % 1f))), alpha = 0.3f)
        }
        Land.Cave -> { drawRect(Brush.radialGradient(listOf(Color(0xFF4A3A34), Color(0xFF241C1E), Color(0xFF0E0B10)), Offset(w * 0.5f, h * 0.5f), w * 0.62f)); ground(0xFF2E2422, 0xFF151012) }
        Land.Hall -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF5B4630), Color(0xFF8A6A42), Color(0xFFA9844F)), endY = y), size = Size(w, y + 1f))
            for (k in 0..4) {
                val x = w * (0.02f + 0.24f * k)
                drawRect(Color(0xFF6B5030), Offset(x - w * 0.022f, h * 0.1f), Size(w * 0.044f, y - h * 0.1f), alpha = 0.75f)
                drawRect(Color(0xFF7D5E38), Offset(x - w * 0.034f, h * 0.1f), Size(w * 0.068f, h * 0.035f), alpha = 0.8f)
            }
            ground(0xFF5A3F2A, 0xFF33241A)
        }
        Land.Garden -> {
            sky(0xFF2F6E62, 0xFF7DB48A, 0xFFF3E6A8); softGlow(Offset(w * 0.5f, h * 0.3f), w * 0.4f, Color(0xFFFFF2B8), 0.5f)
            ground(0xFF3F7A48, 0xFF1F4A34)
            for (k in 0 until 7) if (k != 3) tree86(Offset(w * (0.04f + 0.155f * k), y - w * 0.05f), w * (0.13f + 0.03f * (k % 2)), 0.75f)
        }
        Land.Smoke -> { sky(0xFF1A1216, 0xFF45201C, 0xFF9A4524); ground(0xFF3A211C, 0xFF170E10) }
        Land.Map -> drawRect(Brush.radialGradient(listOf(Color(0xFFEBD9AE), Color(0xFFCDB380)), Offset(w * 0.5f, h * 0.5f), w * 0.7f))
    }
}

/** A card told in beats: [bg] once, then what each beat puts on the stage. [shots]: where the camera looks (x, y, zoom). */
internal fun DrawScope.tale(a: ArtCtx, lay: String, bg: Land, g: Float = 0.78f, vararg beats: Stage.() -> Unit) {
    val w = size.width
    val h = size.height
    film98(a, lay, List(beats.size) { Shot(Offset(w * 0.5f, h * 0.5f), if (it % 2 == 0) 1f else 1.03f) }, { setting(bg, a.t, g) },
        *beats.mapIndexed { i, b -> val run: DrawScope.(Float, Float) -> Unit = { p, f -> Stage(this, a, "$lay$i", p, f, g).b() }; run }.toTypedArray())
}

internal class Stage(private val d: DrawScope, val a: ArtCtx, private val kind: String, val p: Float, private val f: Float, val g: Float) {
    private val w = d.size.width
    private val h = d.size.height
    val t = a.t
    private fun o(x: Float, y: Float) = Offset(w * x, h * y)
    /** How far a thing that starts at [at] has come in. */
    fun v(at: Float, d: Float = 0.12f) = f * easeOut(seg(p, at, at + d))
    /** 0..1 between two moments of the beat, for things that move. */
    fun go(from: Float, to: Float) = easeInOut(seg(p, from, to))
    /** Leaves again at [at]. */
    fun out(at: Float, d: Float = 0.1f) = 1f - seg(p, at, at + d)
    fun lerp(a: Float, b: Float, q: Float) = a + (b - a) * q

    /** Another setting for this beat alone. */
    fun place(s: Land, ground: Float = g, at: Float = -1f) {
        val al = if (at < 0f) f else v(at)
        if (al <= 0.01f) return
        if (al < 0.5f) { d.drawRect(Color(0xFF06070F), alpha = 2f * al); return }
        d.setting(s, t, ground)
        if (al < 1f) d.drawRect(Color(0xFF06070F), alpha = 2f * (1f - al))
    }

    /** Daylight from here on, whatever the card's own setting. */
    fun setDay() = d.setting(Land.Day, t, g)
    /** A beat whose tags are left to the lights' own names. */
    fun tagless() {}

    // ── words and people ──
    fun tag(part: Int, x: Float, y: Float, at: Float = 0.1f, gold: Boolean = false, k: Float = 1f) =
        d.tagAt(a.tag(kind, 0, part), o(x, y), v(at) * k, ink = if (gold) ArtInk.Gold else ArtInk.Ivory)
    /** A prophet: a warm light with his name under it (part [name] of this beat's tags). */
    fun nabi(name: Int, x: Float, y: Float, at: Float = 0f, r: Float = 0.021f, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        d.softGlow(o(x, y), w * r * 4.2f, Color(0xFFFFE2A0), 0.5f * al)
        d.nabiLight14(o(x, y), w * r, al, t, a.tag(kind, 0, name), o(x, y) + Offset(0f, w * (r * 1.6f + 0.034f)))
    }
    /** The same light where his name already stands in the picture. */
    fun light(x: Float, y: Float, at: Float = 0f, r: Float = 0.018f, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        d.softGlow(o(x, y), w * r * 4f, Color(0xFFFFE2A0), 0.5f * al)
        d.nabiLight14(o(x, y), w * r, al, t, null, o(x, y))
    }
    /** Our Prophet ﷺ: the larger named light. */
    fun rasul(x: Float, y: Float, at: Float = 0f, named: Boolean = true) {
        val al = v(at)
        if (al > 0.01f) d.softGlow(o(x, y), w * 0.17f, Color(0xFFFFE9B8), 0.75f * al)
        if (al > 0.01f) d.sirajMunir(o(x, y), w * 0.0175f, al, t, nameAt = o(x, y) + Offset(0f, w * 0.085f), named = named)
    }
    /** A companion: his name in a roundel. */
    fun sahabi(name: Int, x: Float, y: Float, at: Float = 0f, r: Float = 0.07f, k: Float = 1f) = d.plain97(o(x, y), w * r, a, kind, name, v(at) * k)
    /** A woman of the stories who is known by name (Hajar, Maryam...): her name in a roundel, never a figure. [beat], [part]: whose tag it is. */
    fun lady(beat: Int, part: Int, x: Float, y: Float, at: Float = 0f, r: Float = 0.052f, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        val kd = kind.dropLast(1) + beat
        d.softGlow(o(x, y), w * r * 1.9f, Color(0xFFD8D0F4), 0.45f * al)
        d.nameRoundel(o(x, y), w * r, a.big(kd, 0, part) ?: a.tag(kd, 0, part), Color(0xFF2C2A58), Color(0xFFCFC6EE), al)
    }
    /** The companion named in part [part] of beat [beat], again. */
    fun hero(beat: Int, part: Int, x: Float, y: Float, r: Float = 0.08f, at: Float = 0f, k: Float = 1f) = d.plain97(o(x, y), w * r, a, kind.dropLast(1) + beat, part, v(at) * k)
    /** A companion who is not named here: a plain roundel. */
    fun w(x: Float, y: Float, r: Float = 0.06f, at: Float = 0f) = d.w8Roundel(o(x, y), w * r, v(at))
    fun knife(x: Float, y: Float, s: Float = 0.1f, at: Float = 0f) {
        val al = v(at)
        if (al <= 0.01f) return
        val e = o(x, y)
        val r = w * s
        d.drawPath(Path().apply { moveTo(e.x - r * 0.5f, e.y); quadraticTo(e.x - r * 0.3f, e.y - r * 0.16f, e.x + r * 0.08f, e.y - r * 0.14f); lineTo(e.x + r * 0.08f, e.y + r * 0.04f); close() }, Color(0xFFDDE3EA), alpha = al)
        d.drawLine(Color(0xFF6A4426), e + Offset(r * 0.1f, -r * 0.05f), e + Offset(r * 0.46f, -r * 0.05f), r * 0.13f, StrokeCap.Round, alpha = al)
    }
    /** A house of two floors, open to us. */
    fun floors() {
        if (f <= 0.01f) return
        d.drawRect(Color(0xFFB8966A), o(0.2f, 0.18f), Size(w * 0.72f, h * 0.76f), alpha = f)
        d.drawRect(Color(0xFF4A3A34), o(0.225f, 0.215f), Size(w * 0.67f, h * 0.3f), alpha = f)
        d.drawRect(Color(0xFF3E302C), o(0.225f, 0.56f), Size(w * 0.67f, h * 0.36f), alpha = f)
        for (i in 0..11) d.drawCircle(Color(0xFF7A5636), w * 0.012f, o(0.24f + 0.058f * i, 0.538f), alpha = f)
    }
    fun man(x: Float, y: Float = g, tall: Float = 0.15f, at: Float = 0f, c: Long = 0xFF3A3448, walk: Float = 0f, lean: Float = 0f, arms: Float = 0f, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        // the figure is drawn facing left: one who points or reaches from the left half faces the middle
        if (arms > 0f && lean == 0f && x < 0.5f) d.withTransform({ scale(-1f, 1f, o(x, y)) }) { person99(o(x, y), w * tall, Color(c), al, walk, lean, arms) }
        else d.person99(o(x, y), w * tall, Color(c), al, walk, lean, arms)
    }
    fun men(n: Int, x0: Float, x1: Float, y: Float = g, tall: Float = 0.13f, at: Float = 0f, c: Long = 0xFF3A3448, lean: Float = 0f, arms: Float = 0f, k: Float = 1f) {
        for (i in 0 until n) man(lerp(x0, x1, if (n == 1) 0.5f else i / (n - 1f)), y + 0.012f * (i % 2), tall * (0.94f + 0.05f * ((i * 7) % 3)), at + 0.02f * (i % 5),
            if (i % 3 == 0) c else c + 0x000A0A0AL * (i % 3), 0f, lean, arms, k)
    }
    fun woman(x: Float, y: Float = g, tall: Float = 0.15f, at: Float = 0f, c: Long = 0xFF5A4A78, sit: Float = 0f, lean: Float = 0f, k: Float = 1f) = d.woman153(o(x, y), w * tall, Color(c), v(at) * k, sit, lean)
    fun child(x: Float, y: Float = g, tall: Float = 0.08f, at: Float = 0f, c: Long = 0xFF7A5A48, walk: Float = 0f, k: Float = 1f) = d.child12(o(x, y), w * tall, Color(c), v(at) * k, walk)
    fun sit(x: Float, y: Float = g, tall: Float = 0.13f, at: Float = 0f, c: Long = 0xFF3A3448, face: Float = -1f, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        val b = o(x, y)
        val r = w * tall
        d.drawPath(Path().apply { moveTo(b.x - face * r * 0.3f, b.y); quadraticTo(b.x - face * r * 0.34f, b.y - r * 0.5f, b.x - face * r * 0.04f, b.y - r * 0.62f); quadraticTo(b.x + face * r * 0.2f, b.y - r * 0.56f, b.x + face * r * 0.2f, b.y - r * 0.3f); quadraticTo(b.x + face * r * 0.5f, b.y - r * 0.28f, b.x + face * r * 0.54f, b.y); close() }, Color(c), alpha = al)
        d.drawCircle(mixCol(Color(c), Color(0xFFFFFFFF), 0.12f), r * 0.155f, b + Offset(face * r * 0.06f, -r * 0.76f), alpha = al)
    }
    fun lying(x: Float, y: Float = g, len: Float = 0.14f, at: Float = 0f, c: Long = 0xFF3A3448, k: Float = 1f) = d.lying73(o(x, y), w * len, Color(c), v(at) * k)
    fun sujud(x: Float, y: Float = g, tall: Float = 0.13f, deep: Float = 1f, at: Float = 0f, c: Long = 0xFF3A3448, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        if (deep < 0.9f) { d.bow12(o(x, y), w * tall, Color(c), al, deep); return }
        val b = o(x, y)
        val r = w * tall
        d.drawPath(Path().apply { moveTo(b.x + r * 0.42f, b.y); quadraticTo(b.x + r * 0.5f, b.y - r * 0.4f, b.x + r * 0.2f, b.y - r * 0.42f); quadraticTo(b.x - r * 0.2f, b.y - r * 0.32f, b.x - r * 0.36f, b.y); close() }, Color(c), alpha = al)
        d.drawCircle(mixCol(Color(c), Color(0xFFFFFFFF), 0.12f), r * 0.13f, b + Offset(-r * 0.42f, -r * 0.12f), alpha = al)
    }
    fun angel(x: Float, y: Float, r: Float = 0.018f, at: Float = 0f, k: Float = 1f) = d.angel98(o(x, y), w * r, v(at) * k)
    fun shaytan(x0: Float, y0: Float, x1: Float, y1: Float, from: Float = 0.05f, to: Float = 0.5f, k: Float = 1f) = d.qSmoke(o(x0, y0), o(x1, y1), go(from, to), t, f * k, w * 0.03f)
    fun jinn(x: Float, y: Float = g, s: Float = 0.1f, n: Int = 0, at: Float = 0f) = d.jinnFlame20(o(x, y), w * s, t, n, v(at))
    fun baby(x: Float, y: Float, s: Float = 0.05f, at: Float = 0f, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        d.drawOval(Color(0xFFF1E4C8), o(x, y) - Offset(w * s * 0.62f, w * s * 0.26f), Size(w * s * 1.24f, w * s * 0.52f), alpha = al)
        d.drawCircle(Color(0xFFD9A97E), w * s * 0.2f, o(x, y) + Offset(w * s * 0.42f, 0f), alpha = al)
        d.drawLine(Color(0xFFC9B48E), o(x, y) + Offset(-w * s * 0.35f, -w * s * 0.16f), o(x, y) + Offset(w * s * 0.05f, w * s * 0.2f), w * s * 0.05f, alpha = al)
    }

    /** A question that hangs in the air. */
    fun tagq(x: Float, y: Float, at: Float = 0f) { d.drawArc(Color(0xFFE8C880), 180f, 230f, false, o(x, y) - Offset(w * 0.014f, w * 0.028f), Size(w * 0.028f, w * 0.028f), alpha = v(at), style = Stroke(w * 0.006f, cap = StrokeCap.Round)); d.drawCircle(Color(0xFFE8C880), w * 0.004f, o(x, y) + Offset(0f, w * 0.014f), alpha = v(at)) }

    // ── light, weather, signs ──
    fun glow(x: Float, y: Float, r: Float = 0.12f, c: Long = 0xFFFFE2A0, k: Float = 0.7f, at: Float = 0f) = d.softGlow(o(x, y), w * r, Color(c), k * v(at))
    fun beam(x: Float, y: Float, at: Float = 0f, k: Float = 1f) = d.revelation153(o(x, y), v(at) * k, t)
    fun rays(x: Float, y: Float, len: Float = 0.5f, c: Long = 0xFFFFE8B0, k: Float = 0.6f, at: Float = 0f) = d.lightShafts(o(x, y), (PI / 2).toFloat(), 1.2f, w * len, Color(c), k * v(at), t)
    fun icon(name: String, x: Float, y: Float, s: Float = 0.1f, c: Long = 0xFFE8C880, at: Float = 0f, k: Float = 1f) = d.qIcon(name, o(x, y), w * s, Color(c), v(at) * k, t)
    fun no(x: Float, y: Float, r: Float = 0.05f, at: Float = 0f) = d.noSign11pub(o(x, y), w * r, v(at))
    fun yes(x: Float, y: Float, r: Float = 0.035f, at: Float = 0f) = d.checkMark(o(x, y), w * r, Color(0xFF7FD69A), w * 0.011f, v(at))
    fun voice(x: Float, y: Float, s: Float = 0.09f, dir: Float = -1f, at: Float = 0f, c: Long = 0xFFFFE2A0, k: Float = 1f) = d.speech153(o(x, y), w * s, Color(c), v(at) * k, t, dir)
    fun dua(x: Float, y: Float, s: Float = 0.09f, at: Float = 0f, c: Long = 0xFFE8CBA0) = d.dua153(o(x, y), w * s, Color(c), v(at), t)
    fun fire(x: Float, y: Float = g, s: Float = 0.12f, at: Float = 0f, k: Float = 1f, c: Long = 0xFFFF9A3C) {
        val al = v(at) * k
        if (al <= 0.01f) return
        d.softGlow(o(x, y) - Offset(0f, w * s * 0.4f), w * s * 1.3f, Color(0xFFFF8A3A), 0.5f * al)
        for (i in -1..1) d.qFlame(o(x, y) + Offset(i * w * s * 0.26f, 0f), w * s * (1f - 0.25f * abs(i)), Color(c), al, t + i * 1.7f)
    }
    fun rain(x0: Float, x1: Float, y0: Float, y1: Float, at: Float = 0f, c: Long = 0xFFBFD8EA, n: Int = 40, k: Float = 1f) = d.rain12(w * x0, w * x1, h * y0, h * y1, t, Color(c), v(at) * k, n)
    fun cloud(x: Float, y: Float, r: Float = 0.08f, c: Long = 0xFF4A5260, at: Float = 0f, k: Float = 1f) = d.cloud38(o(x, y), w * r, Color(c), v(at) * k)
    fun sun(x: Float, y: Float, r: Float = 0.045f, at: Float = 0f, k: Float = 1f) = d.sun12(o(x, y), w * r, v(at) * k)
    fun moon(x: Float, y: Float, r: Float = 0.035f, at: Float = 0f, k: Float = 1f) = d.moon12(o(x, y), w * r, v(at) * k)
    fun star(x: Float, y: Float, r: Float = 0.014f, at: Float = 0f, k: Float = 1f, c: Long = 0xFFFFF0C8) {
        val al = v(at) * k
        if (al <= 0.01f) return
        d.softGlow(o(x, y), w * r * 3.4f, Color(c), 0.7f * al)
        val q = Path().apply { for (i in 0 until 8) { val rr = w * r * (if (i % 2 == 0) 1.25f else 0.42f); val an = i * PI.toFloat() / 4f - PI.toFloat() / 2f; val pt = o(x, y) + Offset(cos(an) * rr, sin(an) * rr); if (i == 0) moveTo(pt.x, pt.y) else lineTo(pt.x, pt.y) }; close() }
        d.drawPath(q, Color(c), alpha = al)
    }
    /** Dark falls over the picture, but for what is drawn after it. */
    fun dark(k: Float, at: Float = 0f, c: Long = 0xFF06070F) = d.drawRect(Color(c), alpha = k * v(at))
    fun wind(y: Float = 0.45f, at: Float = 0f, k: Float = 1f, c: Long = 0xFFE8E2D0) {
        val al = v(at) * k
        if (al <= 0.01f) return
        for (i in 0 until 9) {
            val x0 = ((t * 0.55f + i * 0.21f) % 1.4f) - 0.3f
            val yy = y + 0.05f * (i - 4) + 0.01f * sin(t * 3f + i)
            val q = Path().apply { moveTo(w * x0, h * yy); quadraticTo(w * (x0 + 0.1f), h * (yy - 0.035f), w * (x0 + 0.2f), h * yy); quadraticTo(w * (x0 + 0.26f), h * (yy + 0.03f), w * (x0 + 0.3f), h * (yy - 0.01f)) }
            d.drawPath(q, Color(c), alpha = 0.4f * al, style = Stroke(w * 0.0045f, cap = StrokeCap.Round))
        }
    }
    fun way(x0: Float, y0: Float, x1: Float, y1: Float, from: Float = 0f, to: Float = 0.6f, c: Long = 0xFFF3E3BC, bend: Float = 0f, k: Float = 1f) {
        val q = go(from, to)
        if (q * f <= 0.01f) return
        val n = 26
        for (i in 0..(n * q).toInt()) {
            val u = i / n.toFloat()
            d.drawCircle(Color(c), w * 0.0042f, o(lerp(x0, x1, u), lerp(y0, y1, u) - bend * sin(u * PI.toFloat())), alpha = 0.85f * f * k)
        }
    }

    // ── places ──
    fun palm(x: Float, y: Float = g, s: Float = 0.22f, at: Float = 0f, k: Float = 1f) = d.palm12(o(x, y), w * s, Color(0xFF7A5A3A), Color(0xFF4E7A46), v(at) * k, t)
    fun tree(x: Float, y: Float = g, s: Float = 0.2f, at: Float = 0f, k: Float = 1f) = d.tree86(o(x, y) - Offset(0f, w * s * 0.42f), w * s, v(at) * k)
    fun house(x: Float, y: Float = g, s: Float = 0.18f, at: Float = 0f, lit: Float = 0f, c: Long = 0xFFC8A878, k: Float = 1f) = d.house12(o(x, y), w * s, Color(c), Color(0xFF8A6A48), v(at) * k, lit)
    fun tent(x: Float, y: Float = g, s: Float = 0.2f, at: Float = 0f, c: Long = 0xFFE8D9B8, k: Float = 1f) = d.fqTent(o(x, y), w * s, Color(c), v(at) * k)
    fun masjid(x: Float, y: Float = g, s: Float = 0.3f, at: Float = 0f, k: Float = 1f) {
        // the Prophet's mosque ﷺ in his days: walls of brick, a roof of palm fronds on trunks
        val al = v(at) * k
        if (al <= 0.01f) return
        val c = o(x, y)
        val ww = w * s
        val hh = ww * 0.36f
        d.drawRect(Color(0xFFB48C5C), Offset(c.x - ww / 2, c.y - hh), Size(ww, hh), alpha = al)
        for (i in 0..4) d.drawRect(Color(0xFF3A2A20), Offset(c.x - ww * 0.42f + i * ww * 0.18f, c.y - hh * 0.62f), Size(ww * 0.11f, hh * 0.62f), alpha = al)
        for (i in 0..5) d.drawRect(Color(0xFF7A5636), Offset(c.x - ww * 0.47f + i * ww * 0.18f, c.y - hh * 0.95f), Size(ww * 0.04f, hh * 0.95f), alpha = al)
        for (i in 0 until 16) d.drawLine(Color(0xFF6E8248), Offset(c.x - ww * 0.53f + i * ww * 0.07f, c.y - hh * 0.93f), Offset(c.x - ww * 0.5f + i * ww * 0.07f, c.y - hh * 1.16f), ww * 0.024f, StrokeCap.Round, alpha = al)
        d.drawRect(Color(0xFF55683A), Offset(c.x - ww * 0.54f, c.y - hh * 1.03f), Size(ww * 1.08f, hh * 0.1f), alpha = al)
    }
    fun kaaba(x: Float, y: Float = g, s: Float = 0.2f, at: Float = 0f, k: Float = 1f) = d.kaaba29(o(x, y), w * s, v(at) * k)
    fun door(x: Float, y: Float = g, s: Float = 0.12f, open: Float = 0f, at: Float = 0f, k: Float = 1f) = d.door12(o(x, y), w * s, w * s * 1.6f, open, Color(0xFF8A6A48), Color(0xFF5A3E2A), v(at) * k)
    fun gate(x: Float, y: Float = g, s: Float = 0.2f, open: Float = 0f, at: Float = 0f) = d.gate72(o(x, y), w * s, w * s * 1.2f, open, Color(0xFFB08A50), Color(0xFFFFE8B0), v(at), t)
    fun hill(x: Float, y: Float = g, wd: Float = 0.3f, ht: Float = 0.12f, c: Long = 0xFFB08A5A, at: Float = 0f, k: Float = 1f) = d.fqMound(o(x, y), w * wd, w * ht, Color(c), v(at) * k)
    fun mount(x: Float, y: Float = g, s: Float = 0.4f, c: Long = 0xFF7A6250, at: Float = 0f, k: Float = 1f, tilt: Float = 0f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        val c0 = o(x, y)
        val r = w * s
        d.withTransform({ rotate(tilt, c0) }) {
            val m = Path().apply { moveTo(c0.x - r * 0.5f, c0.y); lineTo(c0.x - r * 0.26f, c0.y - r * 0.32f); lineTo(c0.x - r * 0.17f, c0.y - r * 0.28f); lineTo(c0.x, c0.y - r * 0.6f); lineTo(c0.x + r * 0.13f, c0.y - r * 0.4f); lineTo(c0.x + r * 0.2f, c0.y - r * 0.44f); lineTo(c0.x + r * 0.5f, c0.y); close() }
            drawPath(m, Brush.verticalGradient(listOf(Color(c), mixCol(Color(c), Color(0xFF1A1420), 0.45f)), c0.y - r * 0.6f, c0.y), alpha = al)
            val s1 = Path().apply { moveTo(c0.x, c0.y - r * 0.6f); lineTo(c0.x + r * 0.13f, c0.y - r * 0.4f); lineTo(c0.x + r * 0.2f, c0.y - r * 0.44f); lineTo(c0.x + r * 0.5f, c0.y); lineTo(c0.x + r * 0.08f, c0.y); lineTo(c0.x + r * 0.03f, c0.y - r * 0.3f); close() }
            drawPath(s1, Color(0xFF150F1A), alpha = 0.26f * al)
        }
    }
    private fun mixCol(a: Color, b: Color, q: Float) = Color(a.red + (b.red - a.red) * q, a.green + (b.green - a.green) * q, a.blue + (b.blue - a.blue) * q)
    /** A wall of rock with doors cut into it (Thamud), or a town of flat roofs. */
    fun town(x: Float, y: Float = g, s: Float = 0.5f, n: Int = 5, at: Float = 0f, lit: Float = 0f, c: Long = 0xFFB99668, flip: Float = 0f, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        d.withTransform({ rotate(180f * flip, o(x, y) - Offset(0f, w * s * 0.12f)) }) {
            for (i in 0 until n) this.house12(Offset(w * (x + s * ((i + 0.5f) / n - 0.5f)), h * y + w * 0.012f * (i % 2)), w * s / n * (1.02f + 0.16f * ((i * 5) % 3)), Color(c), Color(0xFF7A5C3E), al, lit)
        }
    }
    fun cut(x: Float, y: Float = g, s: Float = 0.4f, at: Float = 0f) {
        mount(x, y, s, 0xFFB8805A, at)
        val al = v(at)
        for (i in -1..1) {
            val c = o(x, y) + Offset(i * w * s * 0.2f, 0f)
            val hh = w * s * (0.24f - 0.05f * abs(i))
            d.drawRect(Color(0xFFD9A67A), c - Offset(w * s * 0.06f, hh), Size(w * s * 0.12f, hh), alpha = al)
            d.drawRect(Color(0xFF2A1A16), c - Offset(w * s * 0.034f, hh * 0.66f), Size(w * s * 0.068f, hh * 0.66f), alpha = al)
        }
    }
    fun well(x: Float, y: Float = g, s: Float = 0.12f, at: Float = 0f, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        val c = o(x, y)
        val r = w * s
        d.drawRect(Color(0xFF8A7460), c - Offset(r / 2, r * 0.42f), Size(r, r * 0.42f), alpha = al)
        for (i in 0..3) d.drawLine(Color(0xFF5E4C40), c - Offset(r / 2 - i * r * 0.27f - r * 0.1f, r * 0.42f), c - Offset(r / 2 - i * r * 0.27f - r * 0.1f, 0f), r * 0.02f, alpha = al)
        d.drawLine(Color(0xFF5E4C40), c - Offset(r / 2, r * 0.2f), c + Offset(r / 2, -r * 0.2f), r * 0.02f, alpha = al)
        d.drawOval(Color(0xFFA89078), c - Offset(r * 0.56f, r * 0.55f), Size(r * 1.12f, r * 0.26f), alpha = al)
        d.drawOval(Color(0xFF12202C), c - Offset(r * 0.42f, r * 0.51f), Size(r * 0.84f, r * 0.17f), alpha = al)
    }
    fun river(y: Float = g, ht: Float = 0.2f, at: Float = 0f, c: Long = 0xFF3F86A0) {
        val al = v(at)
        if (al <= 0.01f) return
        d.drawRect(Brush.verticalGradient(listOf(Color(c), Color(0xFF1C4A64)), h * y, h * (y + ht)), Offset(0f, h * y), Size(w, h * ht), alpha = al)
        for (i in 0 until 12) { val x = ((i * 0.29f + t * 0.03f) % 1.1f) - 0.05f; val yy = y + ht * (0.15f + 0.8f * ((i * 0.37f) % 1f)); d.drawLine(Color(0xFFD6ECF0), o(x, yy), o(x + 0.05f, yy), w * 0.003f, StrokeCap.Round, alpha = 0.45f * al) }
    }
    /** Waves across the picture, their crests at [y]; [ht] is how high they run. */
    fun waves(y: Float, ht: Float = 0.05f, at: Float = 0f, c: Long = 0xFF2C6C88, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        for (r in 0..2) {
            val yy = y + 0.055f * r
            val q = Path().apply { moveTo(0f, h * 1.02f); lineTo(0f, h * yy); for (i in 0..40) { val x = i / 40f; lineTo(w * x, h * (yy - ht * (0.5f + 0.5f * sin(x * 13f + t * (1.3f + 0.3f * r) + r * 2.1f)))) }; lineTo(w, h * 1.02f); close() }
            d.drawPath(q, mixCol(Color(c), Color(0xFF07182A), 0.25f * r), alpha = al)
            d.drawPath(q, Color(0xFFDCEFF2), alpha = 0.22f * al, style = Stroke(w * 0.003f))
        }
    }
    /** The sea parted: two walls of water with a dry road between; [open] 0..1. */
    fun parted(open: Float, y: Float = g) {
        if (f <= 0.01f) return
        val gap = 0.26f * open
        for (sgn in listOf(-1f, 1f)) {
            val q = Path().apply {
                moveTo(w * (0.5f + sgn * gap * 0.55f), h * 0.26f); lineTo(w * (0.5f + sgn * gap * 1.5f), h * 1.02f); lineTo(w * (0.5f + sgn * 0.62f), h * 1.02f); lineTo(w * (0.5f + sgn * 0.62f), h * 0.3f)
                for (i in 0..8) { val x = 0.62f - (0.62f - gap * 0.55f) * i / 8f; lineTo(w * (0.5f + sgn * x), h * (0.27f - 0.03f * sin(i * 1.7f + t * 2f))) }
                close()
            }
            d.drawPath(q, Brush.verticalGradient(listOf(Color(0xFF6FB4C8), Color(0xFF1C5A78), Color(0xFF0C2C44)), h * 0.24f, h), alpha = f)
            for (i in 1..4) d.drawLine(Color(0xFFD8F0F4), o(0.5f + sgn * (gap * 0.6f + 0.1f * i), 0.3f), o(0.5f + sgn * (gap * 1.4f + 0.1f * i), 0.98f), w * 0.003f, alpha = 0.28f * f)
        }
    }
    fun ship(x: Float, y: Float, s: Float = 0.3f, at: Float = 0f, tilt: Float = 0f, sail: Float = 1f, k: Float = 1f, hole: Float = 0f, ribs: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        val c = o(x, y)
        val r = w * s
        d.withTransform({ rotate(tilt + 2f * sin(t * 1.2f), c) }) {
            val hull = Path().apply { moveTo(c.x - r * 0.5f, c.y - r * 0.2f); quadraticTo(c.x - r * 0.42f, c.y + r * 0.08f, c.x - r * 0.2f, c.y + r * 0.09f); lineTo(c.x + r * 0.24f, c.y + r * 0.09f); quadraticTo(c.x + r * 0.44f, c.y + r * 0.06f, c.x + r * 0.54f, c.y - r * 0.24f); lineTo(c.x + r * 0.4f, c.y - r * 0.13f); lineTo(c.x - r * 0.38f, c.y - r * 0.13f); close() }
            drawPath(hull, Brush.verticalGradient(listOf(Color(0xFF9A6A3E), Color(0xFF5A3820)), c.y - r * 0.2f, c.y + r * 0.1f), alpha = al * ribs)
            drawPath(hull, Color(0xFF3E2616), alpha = al, style = Stroke(r * 0.012f))
            for (i in 0..2) drawLine(Color(0xFF3E2616), Offset(c.x - r * (0.4f - 0.04f * i), c.y - r * (0.07f - 0.05f * i)), Offset(c.x + r * (0.42f - 0.05f * i), c.y - r * (0.07f - 0.05f * i)), r * 0.008f, alpha = 0.7f * al)
            if (hole > 0f) drawRect(Color(0xFF0C1218), Offset(c.x - r * 0.05f, c.y - r * 0.07f), Size(r * 0.15f, r * 0.055f), alpha = al * hole)
            if (sail > 0f) {
                drawLine(Color(0xFF5A3E26), Offset(c.x + r * 0.02f, c.y - r * 0.13f), Offset(c.x + r * 0.02f, c.y - r * 0.68f), r * 0.02f, alpha = al * sail)
                drawPath(Path().apply { moveTo(c.x + r * 0.04f, c.y - r * 0.66f); quadraticTo(c.x + r * 0.4f, c.y - r * 0.44f, c.x + r * 0.3f, c.y - r * 0.2f); lineTo(c.x + r * 0.04f, c.y - r * 0.2f); close() }, Color(0xFFEDE0C0), alpha = al * sail)
            }
        }
    }

    // ── animals (silhouettes without faces) ──
    fun camel(x: Float, y: Float = g, s: Float = 0.2f, at: Float = 0f, c: Long = 0xFF9A7048, walk: Float = 0f, dir: Float = -1f, k: Float = 1f) = d.camel26(o(x, y), w * s, Color(c), v(at) * k, t, walk, dir)
    fun cow(x: Float, y: Float = g, s: Float = 0.2f, at: Float = 0f, c: Long = 0xFFD9B23C, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        val b = o(x, y)
        val r = w * s
        val col = Color(c)
        val deep = mixCol(col, Color(0xFF201408), 0.3f)
        for (u in listOf(-0.2f, 0.3f)) d.drawLine(deep, b + Offset(u * r + r * 0.05f, -r * 0.34f), b + Offset(u * r + r * 0.05f, -r * 0.02f), r * 0.06f, StrokeCap.Round, alpha = al)
        for (u in listOf(-0.28f, 0.24f)) d.drawLine(col, b + Offset(u * r, -r * 0.34f), b + Offset(u * r, 0f), r * 0.07f, StrokeCap.Round, alpha = al)
        d.drawPath(Path().apply { moveTo(b.x + r * 0.34f, b.y - r * 0.6f); quadraticTo(b.x + r * 0.5f, b.y - r * 0.5f, b.x + r * 0.44f, b.y - r * 0.16f) }, deep, alpha = al, style = Stroke(r * 0.025f, cap = StrokeCap.Round))
        d.drawPath(Path().apply { moveTo(b.x - r * 0.52f, b.y - r * 0.72f); quadraticTo(b.x - r * 0.66f, b.y - r * 0.86f, b.x - r * 0.62f, b.y - r * 0.9f); moveTo(b.x - r * 0.42f, b.y - r * 0.74f); quadraticTo(b.x - r * 0.36f, b.y - r * 0.9f, b.x - r * 0.42f, b.y - r * 0.92f) }, Color(0xFFEADFC8), alpha = al, style = Stroke(r * 0.035f, cap = StrokeCap.Round))
        d.drawPath(Path().apply {
            moveTo(b.x - r * 0.62f, b.y - r * 0.5f); quadraticTo(b.x - r * 0.6f, b.y - r * 0.76f, b.x - r * 0.44f, b.y - r * 0.76f); quadraticTo(b.x - r * 0.3f, b.y - r * 0.72f, b.x - r * 0.2f, b.y - r * 0.66f)
            quadraticTo(b.x + r * 0.1f, b.y - r * 0.6f, b.x + r * 0.32f, b.y - r * 0.64f); quadraticTo(b.x + r * 0.42f, b.y - r * 0.56f, b.x + r * 0.36f, b.y - r * 0.3f); quadraticTo(b.x, b.y - r * 0.2f, b.x - r * 0.3f, b.y - r * 0.3f)
            quadraticTo(b.x - r * 0.4f, b.y - r * 0.44f, b.x - r * 0.48f, b.y - r * 0.48f); quadraticTo(b.x - r * 0.58f, b.y - r * 0.42f, b.x - r * 0.62f, b.y - r * 0.5f); close()
        }, col, alpha = al)
        d.drawOval(deep, b + Offset(-r * 0.4f, -r * 0.72f), Size(r * 0.13f, r * 0.07f), alpha = al)
    }
    fun ram(x: Float, y: Float, s: Float = 0.14f, at: Float = 0f) = d.fqRam(o(x, y), w * s, Color(0xFFEFE6D4), v(at))
    fun sheep(x: Float, y: Float, s: Float = 0.08f, at: Float = 0f, k: Float = 1f, c: Long = 0xFFEFE6D4) = d.sheep26(o(x, y), w * s, Color(c), v(at) * k)
    fun bird(x: Float, y: Float, s: Float = 0.05f, at: Float = 0f, c: Long = 0xFF2A2630, k: Float = 1f) = d.fqBird(o(x, y), w * s, Color(c), v(at) * k, t)
    fun horse(x: Float, y: Float = g, s: Float = 0.2f, at: Float = 0f, c: Long = 0xFF4A342A, run: Float = 0f, dir: Float = -1f, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        val c0 = o(x, y)
        val r = w * s
        fun q(u: Float, z: Float) = c0 + Offset(-dir * u * r, -z * r)
        val col = Color(c)
        val b = Path().apply {
            var m = q(-0.4f, 0.62f); moveTo(m.x, m.y)
            fun l(u: Float, z: Float) { val e = q(u, z); lineTo(e.x, e.y) }
            fun c2(u1: Float, z1: Float, u: Float, z: Float) { val e1 = q(u1, z1); val e = q(u, z); quadraticTo(e1.x, e1.y, e.x, e.y) }
            c2(-0.44f, 0.98f, -0.6f, 1.02f); l(-0.72f, 0.88f); l(-0.68f, 0.8f); c2(-0.58f, 0.84f, -0.52f, 0.76f); c2(-0.5f, 0.46f, -0.32f, 0.38f); l(0.26f, 0.4f); c2(0.46f, 0.44f, 0.42f, 0.66f); c2(0.2f, 0.7f, -0.05f, 0.64f); close()
        }
        d.drawPath(b, col, alpha = al)
        for ((i, u) in listOf(-0.3f, -0.2f, 0.26f, 0.36f).withIndex()) { val sw = run * 0.2f * sin(t * 11f + i * 1.6f); d.drawLine(col, q(u, 0.44f), q(u + sw, 0f + run * 0.05f), r * 0.07f, StrokeCap.Round, alpha = al) }
        d.drawPath(Path().apply { val e0 = q(0.42f, 0.62f); moveTo(e0.x, e0.y); val e1 = q(0.64f, 0.6f); val e2 = q(0.58f, 0.22f); quadraticTo(e1.x, e1.y, e2.x, e2.y) }, col, alpha = al, style = Stroke(r * 0.07f, cap = StrokeCap.Round))
        d.drawPath(Path().apply { val e0 = q(-0.6f, 1.02f); moveTo(e0.x, e0.y); val e1 = q(-0.4f, 1f); val e2 = q(-0.34f, 0.64f); quadraticTo(e1.x, e1.y, e2.x, e2.y) }, mixCol(col, Color(0xFF000000), 0.45f), alpha = al, style = Stroke(r * 0.06f, cap = StrokeCap.Round))
    }
    fun fish(x: Float, y: Float, s: Float = 0.1f, at: Float = 0f, c: Long = 0xFF8FB4BE, dir: Float = -1f, rot: Float = 0f, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        val c0 = o(x, y)
        val r = w * s
        d.withTransform({ rotate(rot, c0); scale(-dir, 1f, c0) }) {
            drawPath(Path().apply { moveTo(c0.x - r * 0.5f, c0.y); quadraticTo(c0.x - r * 0.1f, c0.y - r * 0.32f, c0.x + r * 0.3f, c0.y); quadraticTo(c0.x - r * 0.1f, c0.y + r * 0.32f, c0.x - r * 0.5f, c0.y); close() }, Color(c), alpha = al)
            drawPath(Path().apply { moveTo(c0.x + r * 0.24f, c0.y); lineTo(c0.x + r * 0.5f, c0.y - r * 0.18f); lineTo(c0.x + r * 0.44f, c0.y); lineTo(c0.x + r * 0.5f, c0.y + r * 0.18f); close() }, Color(c), alpha = al)
        }
    }
    fun whale(x: Float, y: Float, s: Float = 0.6f, at: Float = 0f, k: Float = 1f, inside: Float = 0f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        val c0 = o(x, y + 0.008f * sin(t))
        val r = w * s
        val b = Path().apply { moveTo(c0.x - r * 0.5f, c0.y + r * 0.02f); quadraticTo(c0.x - r * 0.42f, c0.y - r * 0.24f, c0.x - r * 0.05f, c0.y - r * 0.22f); quadraticTo(c0.x + r * 0.24f, c0.y - r * 0.17f, c0.x + r * 0.4f, c0.y - r * 0.05f); lineTo(c0.x + r * 0.54f, c0.y - r * 0.18f); lineTo(c0.x + r * 0.5f, c0.y); lineTo(c0.x + r * 0.56f, c0.y + r * 0.13f); lineTo(c0.x + r * 0.39f, c0.y + r * 0.04f); quadraticTo(c0.x + r * 0.1f, c0.y + r * 0.2f, c0.x - r * 0.2f, c0.y + r * 0.17f); quadraticTo(c0.x - r * 0.46f, c0.y + r * 0.14f, c0.x - r * 0.5f, c0.y + r * 0.02f); close() }
        d.drawPath(b, Brush.verticalGradient(listOf(Color(0xFF2E4A5E), Color(0xFF0E1E2C)), c0.y - r * 0.24f, c0.y + r * 0.2f), alpha = al)
        d.drawPath(b, Color(0xFF7FA6B8), alpha = 0.35f * al, style = Stroke(r * 0.006f))
        if (inside > 0f) d.drawOval(Color(0xFF05080E), Offset(c0.x - r * 0.26f, c0.y - r * 0.14f), Size(r * 0.42f, r * 0.25f), alpha = al * inside)
    }
    /** The staff, and the serpent it became: [q] 0 a staff, 1 a serpent. */
    fun staff(x: Float, y: Float = g, s: Float = 0.2f, q: Float = 0f, at: Float = 0f, k: Float = 1f, c: Long = 0xFF8A5E34) {
        val al = v(at) * k
        if (al <= 0.01f) return
        val r = w * s
        if (q < 0.5f) {
            val b = o(x, y)
            d.drawLine(Color(c), b, b - Offset(r * 0.05f, r), r * 0.055f, StrokeCap.Round, alpha = al * (1f - 2f * q))
            d.drawArc(Color(c), 180f, 200f, false, b - Offset(r * 0.05f, r * 1.12f), Size(r * 0.24f, r * 0.24f), alpha = al * (1f - 2f * q), style = Stroke(r * 0.055f, cap = StrokeCap.Round))
        } else {
            val u = (q - 0.5f) * 2f
            val z = Path().apply { for (i in 0..30) { val e = o(x, y) + Offset(r * (-0.9f + 1.8f * i / 30f), -r * 0.12f - r * 0.12f * sin(i * 0.55f + t * 4f) - (if (i < 7) r * 0.045f * (7 - i) else 0f)); if (i == 0) moveTo(e.x, e.y) else lineTo(e.x, e.y) } }
            d.drawPath(z, Color(0xFF4E6A34), alpha = al * u, style = Stroke(r * 0.12f, cap = StrokeCap.Round))
            d.drawPath(z, Color(0xFF9DB45A), alpha = 0.7f * al * u, style = Stroke(r * 0.03f, cap = StrokeCap.Round, pathEffect = PathEffect.dashPathEffect(floatArrayOf(r * 0.05f, r * 0.05f))))
        }
    }

    // ── things ──
    fun sword(x: Float, y: Float, s: Float = 0.16f, rot: Float = 0f, at: Float = 0f, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        val c = o(x, y)
        val r = w * s
        d.withTransform({ rotate(rot, c) }) {
            drawPath(Path().apply { moveTo(c.x - r * 0.035f, c.y + r * 0.22f); lineTo(c.x - r * 0.03f, c.y - r * 0.42f); lineTo(c.x, c.y - r * 0.54f); lineTo(c.x + r * 0.03f, c.y - r * 0.42f); lineTo(c.x + r * 0.035f, c.y + r * 0.22f); close() }, Color(0xFFDDE3EA), alpha = al)
            drawLine(Color(0xFF9AA4B0), Offset(c.x, c.y + r * 0.2f), Offset(c.x, c.y - r * 0.46f), r * 0.012f, alpha = al)
            drawLine(Color(0xFFC79A48), Offset(c.x - r * 0.14f, c.y + r * 0.22f), Offset(c.x + r * 0.14f, c.y + r * 0.22f), r * 0.05f, StrokeCap.Round, alpha = al)
            drawLine(Color(0xFF6A4426), Offset(c.x, c.y + r * 0.24f), Offset(c.x, c.y + r * 0.42f), r * 0.05f, StrokeCap.Round, alpha = al)
        }
    }
    fun arrow(x0: Float, y0: Float, x1: Float, y1: Float, from: Float, to: Float, arc: Float = 0.12f, k: Float = 1f) {
        val q = seg(p, from, to)
        if (q <= 0f || f * k <= 0.01f) return
        fun at(u: Float) = o(lerp(x0, x1, u), lerp(y0, y1, u) - arc * sin(u * PI.toFloat()))
        val e = at(q)
        val b = at((q - 0.08f).coerceAtLeast(0f)).let { if (it == e) e + Offset(w * 0.01f, 0f) else it }
        val dir = (e - b).let { it / it.getDistance() }
        d.drawLine(Color(0xFFE8DCC0), e - dir * (w * 0.055f), e, w * 0.005f, StrokeCap.Round, alpha = f * k)
        val nn = Offset(-dir.y, dir.x)
        d.drawPath(Path().apply { moveTo(e.x, e.y); val l = e - dir * (w * 0.016f) + nn * (w * 0.007f); val r2 = e - dir * (w * 0.016f) - nn * (w * 0.007f); lineTo(l.x, l.y); lineTo(r2.x, r2.y); close() }, Color(0xFFB9C2CC), alpha = f * k)
    }
    fun bow(x: Float, y: Float, s: Float = 0.14f, dir: Float = -1f, draw: Float = 0f, at: Float = 0f, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        val c = o(x, y)
        val r = w * s
        d.drawPath(Path().apply { moveTo(c.x, c.y - r * 0.5f); quadraticTo(c.x + dir * r * 0.42f, c.y, c.x, c.y + r * 0.5f) }, Color(0xFF9A6A3A), alpha = al, style = Stroke(r * 0.06f, cap = StrokeCap.Round))
        val pull = c + Offset(-dir * r * 0.3f * draw, 0f)
        d.drawLine(Color(0xFFE8DCC0), c - Offset(0f, r * 0.5f), pull, r * 0.018f, alpha = al)
        d.drawLine(Color(0xFFE8DCC0), c + Offset(0f, r * 0.5f), pull, r * 0.018f, alpha = al)
        if (draw > 0f) d.drawLine(Color(0xFFD8C8A0), pull, pull + Offset(dir * r * 0.72f, 0f), r * 0.03f, StrokeCap.Round, alpha = al)
    }
    fun shirt(x: Float, y: Float, s: Float = 0.16f, at: Float = 0f, c: Long = 0xFFE8DCC0, blood: Float = 0f, torn: Float = 0f, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        val r = w * s
        // a long robe with wide sleeves, as worn then
        d.drawPath(Path().apply {
            val e = o(x, y)
            moveTo(e.x - r * 0.14f, e.y - r * 0.5f); quadraticTo(e.x, e.y - r * 0.42f, e.x + r * 0.14f, e.y - r * 0.5f); lineTo(e.x + r * 0.3f, e.y - r * 0.44f); lineTo(e.x + r * 0.6f, e.y - r * 0.06f); lineTo(e.x + r * 0.44f, e.y + r * 0.08f); lineTo(e.x + r * 0.25f, e.y - r * 0.12f)
            lineTo(e.x + r * 0.36f, e.y + r * 0.62f); quadraticTo(e.x, e.y + r * 0.7f, e.x - r * 0.36f, e.y + r * 0.62f); lineTo(e.x - r * 0.25f, e.y - r * 0.12f); lineTo(e.x - r * 0.44f, e.y + r * 0.08f); lineTo(e.x - r * 0.6f, e.y - r * 0.06f); lineTo(e.x - r * 0.3f, e.y - r * 0.44f); close()
        }, Color(c), alpha = al)
        for (u in listOf(-0.14f, 0.1f)) d.drawLine(mixCol(Color(c), Color(0xFF5A4A34), 0.35f), o(x, y) + Offset(u * r, r * 0.05f), o(x, y) + Offset(u * r * 1.5f, r * 0.58f), r * 0.012f, alpha = al)
        if (blood > 0f) for (i in 0..3) d.drawCircle(Color(0xFF9A2A2A), r * (0.05f + 0.025f * (i % 2)), o(x, y) + Offset(r * (-0.1f + 0.08f * i), r * (-0.05f + 0.1f * (i % 3))), alpha = al * blood)
        if (torn > 0f) d.drawPath(Path().apply { val c0 = o(x, y); moveTo(c0.x + r * 0.03f, c0.y - r * 0.3f); lineTo(c0.x - r * 0.05f, c0.y - r * 0.1f); lineTo(c0.x + r * 0.05f, c0.y + r * 0.06f); lineTo(c0.x - r * 0.03f, c0.y - r * 0.3f + r * 0.6f * torn); lineTo(c0.x + r * 0.1f, c0.y + r * 0.06f); lineTo(c0.x + r * 0.02f, c0.y - r * 0.1f); close() }, Color(0xFF2A1E22), alpha = al)
    }
    /** An oil lamp of clay with its small flame. */
    fun lamp(x: Float, y: Float, s: Float = 0.07f, lit: Float = 1f, at: Float = 0f, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        val c = o(x, y)
        val r = w * s
        if (lit > 0f) { d.softGlow(c - Offset(r * 0.5f, r * 0.4f), r * 3.6f, Color(0xFFFFC46A), 0.55f * al * lit); d.qFlame(c - Offset(r * 0.52f, r * 0.12f), r * 0.6f, Color(0xFFFFB84A), al * lit, t) }
        d.drawPath(Path().apply { moveTo(c.x - r * 0.6f, c.y - r * 0.12f); quadraticTo(c.x - r * 0.1f, c.y + r * 0.4f, c.x + r * 0.42f, c.y - r * 0.06f); quadraticTo(c.x, c.y - r * 0.22f, c.x - r * 0.6f, c.y - r * 0.12f); close() }, Color(0xFFA9683C), alpha = al)
        d.drawArc(Color(0xFFA9683C), 230f, 220f, false, c + Offset(r * 0.26f, -r * 0.24f), Size(r * 0.32f, r * 0.32f), alpha = al, style = Stroke(r * 0.07f))
    }
    fun table(x: Float, y: Float, s: Float = 0.26f, at: Float = 0f, food: Float = 1f, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        val c = o(x, y)
        val r = w * s
        d.drawOval(Color(0xFF6E3E34), c - Offset(r / 2, r * 0.13f), Size(r, r * 0.26f), alpha = al)
        d.drawOval(Color(0xFFD9B77A), c - Offset(r * 0.44f, r * 0.12f), Size(r * 0.88f, r * 0.21f), alpha = al)
        if (food > 0f) {
            for ((i, u) in listOf(-0.24f, 0f, 0.24f).withIndex()) { d.drawOval(Color(0xFFF1E6CE), c + Offset(u * r - r * 0.1f, -r * 0.09f), Size(r * 0.2f, r * 0.1f), alpha = al * food); d.drawOval(Color(listOf(0xFFB9783A, 0xFF9A3F2E, 0xFF7E8A3E)[i]), c + Offset(u * r - r * 0.07f, -r * 0.09f), Size(r * 0.14f, r * 0.06f), alpha = al * food) }
        }
    }
    fun leaf(x: Float, y: Float, s: Float = 0.05f, rot: Float = 0f, at: Float = 0f, c: Long = 0xFF7DB85E, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        val c0 = o(x, y)
        val r = w * s
        d.withTransform({ rotate(rot, c0) }) {
            drawPath(Path().apply { moveTo(c0.x - r * 0.5f, c0.y); quadraticTo(c0.x, c0.y - r * 0.42f, c0.x + r * 0.5f, c0.y); quadraticTo(c0.x, c0.y + r * 0.42f, c0.x - r * 0.5f, c0.y); close() }, Color(c), alpha = al)
            drawLine(Color(0xFF3E6A38), c0 - Offset(r * 0.45f, 0f), c0 + Offset(r * 0.45f, 0f), r * 0.04f, alpha = al)
        }
    }
    fun dates(x: Float, y: Float, s: Float = 0.1f, at: Float = 0f, k: Float = 1f) = d.dates153(o(x, y), w * s, v(at) * k)
    fun sack(x: Float, y: Float = g, s: Float = 0.1f, at: Float = 0f, k: Float = 1f, c: Long = 0xFFC8A46A) = d.fqSack(o(x, y), w * s, Color(c), v(at) * k)
    fun coins(x: Float, y: Float = g, n: Int = 5, r: Float = 0.018f, at: Float = 0f) = d.fqCoins(o(x, y), w * r, n, v(at))
    fun scroll(x: Float, y: Float, s: Float = 0.12f, at: Float = 0f, open: Float = 1f, k: Float = 1f) = d.scroll14(o(x, y), w * s, w * s * 1.1f, open, v(at) * k)
    fun balance(x: Float, y: Float = g, s: Float = 0.24f, tilt: Float = 0f, at: Float = 0f) = d.balance12(o(x, y), w * s, tilt, Color(0xFFC79A48), v(at))
    fun idol(x: Float, y: Float = g, s: Float = 0.12f, at: Float = 0f, c: Long = 0xFF8A8078, k: Float = 1f) = d.idol27(o(x, y), w * s, Color(c), v(at) * k)
    fun grave(x: Float, y: Float = g, s: Float = 0.14f, at: Float = 0f, k: Float = 1f) = d.grave153(o(x, y), w * s, v(at) * k)
    fun plant(x: Float, y: Float = g, s: Float = 0.12f, grow: Float = 1f, at: Float = 0f) = d.qPlant(o(x, y), w * s, grow, v(at), t)
    fun box(x: Float, y: Float, s: Float = 0.12f, at: Float = 0f, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        val c = o(x, y)
        val r = w * s
        d.drawPath(Path().apply { moveTo(c.x - r * 0.55f, c.y - r * 0.14f); lineTo(c.x + r * 0.55f, c.y - r * 0.14f); lineTo(c.x + r * 0.44f, c.y + r * 0.2f); lineTo(c.x - r * 0.44f, c.y + r * 0.2f); close() }, Color(0xFF8A5E34), alpha = al)
        for (i in 0..5) d.drawLine(Color(0xFF5E3C20), Offset(c.x - r * 0.46f + i * r * 0.18f, c.y - r * 0.14f), Offset(c.x - r * 0.4f + i * r * 0.16f, c.y + r * 0.2f), r * 0.018f, alpha = al)
        d.drawLine(Color(0xFFB98A54), Offset(c.x - r * 0.57f, c.y - r * 0.14f), Offset(c.x + r * 0.57f, c.y - r * 0.14f), r * 0.05f, StrokeCap.Round, alpha = al)
    }
    /** A seat of power: a high-backed chair. */
    fun seat(x: Float, y: Float = g, s: Float = 0.16f, at: Float = 0f, c: Long = 0xFFC79A48, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        val b = o(x, y)
        val r = w * s
        d.drawRoundRect(Color(0xFF7A3038), b - Offset(r * 0.32f, r * 1.05f), Size(r * 0.64f, r * 0.7f), androidx.compose.ui.geometry.CornerRadius(r * 0.14f), alpha = al)
        d.drawRoundRect(Color(c), b - Offset(r * 0.32f, r * 1.05f), Size(r * 0.64f, r * 0.7f), androidx.compose.ui.geometry.CornerRadius(r * 0.14f), alpha = al, style = Stroke(r * 0.05f))
        d.drawRect(Color(c), b - Offset(r * 0.42f, r * 0.42f), Size(r * 0.84f, r * 0.12f), alpha = al)
        for (u in listOf(-0.38f, 0.38f)) { d.drawRect(Color(c), b + Offset(u * r - r * 0.04f, -r * 0.42f), Size(r * 0.08f, r * 0.42f), alpha = al); d.drawCircle(Color(0xFFF0CE7A), r * 0.06f, b + Offset(u * r * 0.84f, -r * 1.07f), alpha = al) }
    }
    fun stones(x: Float, y: Float = g, n: Int = 5, s: Float = 0.03f, at: Float = 0f, c: Long = 0xFF9A8A78, k: Float = 1f) {
        for (i in 0 until n) { val row = if (i < 3) 0 else if (i < 5) 1 else 2; val col = if (n == 1) 0f else if (i < 3) i - 1f else if (i < 5) i - 3.5f else 0f
            val al = v(at + 0.03f * i) * k
            if (al > 0.01f) d.drawOval(mixCol(Color(c), Color(0xFFFFFFFF), 0.1f * (i % 3)), o(x + col * s * 0.95f, y) - Offset(w * s * 0.5f, w * s * (0.75f + 0.62f * row)), Size(w * s, w * s * 0.75f), alpha = al) }
    }
    fun wall(x: Float, y: Float = g, wd: Float = 0.3f, rows: Int = 5, built: Float = 1f, tilt: Float = 0f, at: Float = 0f, c: Long = 0xFFB9926A, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        val bh = w * wd / 8f
        d.withTransform({ rotate(tilt, o(x, y)) }) {
            val n = rows * 5
            for (i in 0 until (n * built).toInt()) { val r = i / 5; val cc = i % 5
                drawRect(this@Stage.mixCol(Color(c), Color(0xFF3A2A20), 0.12f * ((i * 7) % 3)), Offset(w * (x - wd / 2) + cc * w * wd / 5f + (if (r % 2 == 1) w * 0.006f else 0f), h * y - (r + 1) * bh), Size(w * wd / 5f - w * 0.004f, bh - w * 0.004f), alpha = al) }
        }
    }
    fun cloth(x: Float, y: Float, wd: Float = 0.2f, ht: Float = 0.1f, c: Long = 0xFFB8604A, at: Float = 0f, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        d.drawPath(Path().apply { moveTo(w * (x - wd / 2), h * y); quadraticTo(w * x, h * (y - 0.02f), w * (x + wd / 2), h * y); lineTo(w * (x + wd / 2), h * y + w * ht); quadraticTo(w * x, h * (y - 0.015f) + w * ht, w * (x - wd / 2), h * y + w * ht); close() }, Color(c), alpha = al)
        for (i in 1..3) d.drawLine(Color(0xFF000000), o(x - wd / 2 + wd * i / 4f, y), o(x - wd / 2 + wd * i / 4f, y) + Offset(0f, w * ht), w * 0.002f, alpha = 0.2f * al)
    }
    /** The bars of a prison; [open] leaves a gap that wide in the middle (1 = none). */
    fun bars(x: Float, y: Float, wd: Float, ht: Float, k: Float = 1f, at: Float = 0f) {
        val al = v(at)
        if (al <= 0.01f) return
        for (i in 0..6) d.drawLine(Color(0xFF8A8A94), o(x - wd / 2 + wd * i / 6f, y), o(x - wd / 2 + wd * i / 6f, y + ht), w * 0.01f, StrokeCap.Round, alpha = al * (0.5f + 0.5f * k))
        for (z in 0..1) d.drawLine(Color(0xFF6A6A76), o(x - wd / 2, y + ht * z), o(x + wd / 2, y + ht * z), w * 0.014f, StrokeCap.Round, alpha = al)
    }
    fun frog(x: Float, y: Float, s: Float = 0.05f, at: Float = 0f, c: Long = 0xFF4E7A34) {
        val al = v(at)
        if (al <= 0.01f) return
        val c0 = o(x, y)
        val r = w * s
        d.drawOval(Color(c), c0 - Offset(r * 0.4f, r * 0.3f), Size(r * 0.8f, r * 0.5f), alpha = al)
        d.drawOval(mixCol(Color(c), Color(0xFF000000), 0.25f), c0 + Offset(r * 0.12f, -r * 0.08f), Size(r * 0.42f, r * 0.34f), alpha = al)
        d.drawCircle(Color(c), r * 0.16f, c0 - Offset(r * 0.28f, r * 0.28f), alpha = al)
    }
    fun c0() = 0f
    fun k0() = 0.02f
    fun ant(x: Float, y: Float, s: Float = 0.05f, at: Float = 0f, c: Long = 0xFF2A1A12, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        val e = o(x, y)
        val r = w * s
        val col = Color(c)
        for (i in 0..2) for (z in listOf(-1f, 1f)) d.drawPath(Path().apply { val u = (i - 1) * 0.16f; moveTo(e.x + u * r, e.y - r * 0.2f); lineTo(e.x + (u + 0.12f * z + 0.05f * sin(t * 9f + i)) * r, e.y - r * 0.26f); lineTo(e.x + (u + 0.2f * z) * r, e.y) }, col, alpha = al, style = Stroke(r * 0.025f, cap = StrokeCap.Round))
        d.drawOval(col, e - Offset(r * 0.52f, r * 0.34f), Size(r * 0.36f, r * 0.24f), alpha = al)
        d.drawOval(col, e - Offset(r * 0.18f, r * 0.28f), Size(r * 0.3f, r * 0.15f), alpha = al)
        d.drawCircle(col, r * 0.11f, e + Offset(r * 0.24f, -r * 0.24f), alpha = al)
        for (z in 0..1) d.drawLine(col, e + Offset(r * 0.28f, -r * 0.32f), e + Offset(r * (0.42f + 0.06f * z), -r * (0.46f - 0.08f * z)), r * 0.022f, StrokeCap.Round, alpha = al)
    }
    /** The hoopoe: a crested bird with barred wings. */
    fun hoopoe(x: Float, y: Float, s: Float = 0.12f, at: Float = 0f, dir: Float = 1f) {
        val al = v(at)
        if (al <= 0.01f) return
        val e = o(x, y)
        val r = w * s
        d.withTransform({ scale(dir, 1f, e) }) {
            val up = r * 0.42f * sin(t * 7f)
            drawPath(Path().apply { moveTo(e.x - r * 0.1f, e.y); quadraticTo(e.x - r * 0.2f, e.y - r * 0.2f - up, e.x - r * 0.4f, e.y - r * 0.32f - up); quadraticTo(e.x - r * 0.02f, e.y - r * 0.36f - up * 0.7f, e.x + r * 0.16f, e.y); close() }, Color(0xFF2A2226), alpha = al)
            for (i in 0..2) drawLine(Color(0xFFF1E8D8), Offset(e.x - r * (0.3f - 0.12f * i), e.y - r * (0.26f - 0.06f * i) - up * (0.9f - 0.24f * i)), Offset(e.x - r * (0.18f - 0.12f * i), e.y - r * (0.3f - 0.06f * i) - up * (0.8f - 0.24f * i)), r * 0.035f, alpha = al)
            drawPath(Path().apply { moveTo(e.x - r * 0.46f, e.y + r * 0.08f); quadraticTo(e.x, e.y - r * 0.16f, e.x + r * 0.3f, e.y - r * 0.12f); quadraticTo(e.x + r * 0.2f, e.y + r * 0.14f, e.x - r * 0.46f, e.y + r * 0.08f); close() }, Color(0xFFC98650), alpha = al)
            drawCircle(Color(0xFFC98650), r * 0.095f, e + Offset(r * 0.3f, -r * 0.15f), alpha = al)
            drawLine(Color(0xFF2A2226), e + Offset(r * 0.37f, -r * 0.15f), e + Offset(r * 0.6f, -r * 0.08f), r * 0.025f, StrokeCap.Round, alpha = al)
            for (i in 0..4) { val an = -2.6f + 0.32f * i; val tip = e + Offset(r * 0.28f + cos(an) * r * 0.24f, -r * 0.19f + sin(an) * r * 0.24f); drawLine(Color(0xFFC98650), e + Offset(r * 0.28f, -r * 0.2f), tip, r * 0.04f, StrokeCap.Round, alpha = al); drawCircle(Color(0xFF2A2226), r * 0.024f, tip, alpha = al) }
        }
    }
    /** A wolf, as a dark shape. */
    fun shade(x: Float, y: Float, s: Float = 0.18f, at: Float = 0f, c: Long = 0xFF1C1820) {
        val al = v(at)
        if (al <= 0.01f) return
        val e = o(x, y)
        val r = w * s
        val col = Color(c)
        for ((i, u) in listOf(-0.26f, -0.18f, 0.18f, 0.26f).withIndex()) d.drawLine(col, e + Offset(u * r, -r * 0.24f), e + Offset((u + 0.06f * sin(t * 8f + i * 1.5f)) * r, 0f), r * 0.05f, StrokeCap.Round, alpha = al)
        d.drawPath(Path().apply { moveTo(e.x - r * 0.34f, e.y - r * 0.2f); quadraticTo(e.x - r * 0.34f, e.y - r * 0.44f, e.x, e.y - r * 0.4f); lineTo(e.x + r * 0.26f, e.y - r * 0.44f); lineTo(e.x + r * 0.32f, e.y - r * 0.58f); lineTo(e.x + r * 0.38f, e.y - r * 0.5f); lineTo(e.x + r * 0.58f, e.y - r * 0.38f); lineTo(e.x + r * 0.54f, e.y - r * 0.32f); lineTo(e.x + r * 0.38f, e.y - r * 0.3f); quadraticTo(e.x + r * 0.3f, e.y - r * 0.16f, e.x, e.y - r * 0.2f); close() }, col, alpha = al)
        d.drawPath(Path().apply { moveTo(e.x - r * 0.32f, e.y - r * 0.34f); quadraticTo(e.x - r * 0.52f, e.y - r * 0.34f, e.x - r * 0.56f, e.y - r * 0.1f) }, col, alpha = al, style = Stroke(r * 0.07f, cap = StrokeCap.Round))
    }
    fun dots(n: Int, x: Float, y: Float, cols: Int, gap: Float = 0.03f, r: Float = 0.009f, c: Long = 0xFFE8C880, from: Float = 0.1f, to: Float = 0.7f, k: Float = 1f) {
        val q = seg(p, from, to) * n
        for (i in 0 until n) if (i < q) d.drawCircle(Color(c), w * r, o(x, y) + Offset(w * gap * (i % cols - (cols - 1) / 2f), w * gap * (i / cols)), alpha = f * k)
    }
    fun swarm(x: Float, y: Float, r: Float = 0.1f, n: Int = 30, at: Float = 0f, c: Long = 0xFF2A2018, spin: Float = 2.2f, s: Float = 0.006f, k: Float = 1f) {
        val al = v(at) * k
        if (al <= 0.01f) return
        for (i in 0 until n) { val an = i * 2.4f + t * spin * (0.6f + 0.4f * ((i * 3) % 4) / 3f); val rr = r * (0.35f + 0.65f * ((i * 0.618f) % 1f)); d.drawOval(Color(c), Offset(w * (x + rr * cos(an)) - w * s, h * y + w * rr * 0.62f * sin(an * 1.13f) - w * s * 0.6f), Size(w * s * 2f, w * s * 1.2f), alpha = al) }
    }
    fun line(x0: Float, y0: Float, x1: Float, y1: Float, wd: Float = 0.008f, c: Long = 0xFFC79A48, from: Float = 0f, to: Float = 0.2f, k: Float = 1f) {
        val q = go(from, to)
        if (q * f * k > 0.01f) d.drawLine(Color(c), o(x0, y0), o(lerp(x0, x1, q), lerp(y0, y1, q)), w * wd, StrokeCap.Round, alpha = f * k)
    }
    fun ring(x: Float, y: Float, r: Float, c: Long = 0xFFFFE2A0, at: Float = 0f, wd: Float = 0.005f, k: Float = 1f) = d.drawCircle(Color(c), w * r, o(x, y), alpha = v(at) * k, style = Stroke(w * wd))
}
