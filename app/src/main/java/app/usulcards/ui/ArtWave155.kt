package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.sin

/*
 * Wave 155 (2026-11-29): occasions of revelation from al-Wadi'i, al-'Ankabut to al-Ahzab: Sa'd and his mother, the
 * sword of the spoils, the garden and the wine, which of us does not wrong himself, Zayd ibn Muhammad and Salim, Anas
 * ibn al-Nadr at Uhud, the prayers missed at the Trench, and the choice given to the wives. Kit 153 vocabulary only:
 * speech as waves, revelation a beam, oaths a raised hand, battles on a parchment map, women covered silhouettes, the
 * Prophet ﷺ only his named light, companions and the Mothers of the Believers roundels.
 */

private val Woman155 = Color(0xFFB8AEC8)

private fun DrawScope.sword155(c: Offset, s: Float, alpha: Float, angle: Float = -0.6f) {
    if (alpha <= 0.01f) return
    val d = Offset(kotlin.math.cos(angle), kotlin.math.sin(angle))
    drawLine(Color(0xFFDADCE6), c - d * (s * 0.5f), c + d * (s * 0.5f), s * 0.07f, StrokeCap.Round, alpha = alpha)
    val g = c - d * (s * 0.28f)
    val n = Offset(-d.y, d.x)
    drawLine(Qn.Gold, g - n * (s * 0.14f), g + n * (s * 0.14f), s * 0.06f, StrokeCap.Round, alpha = alpha)
}

private fun DrawScope.heap155(c: Offset, s: Float, alpha: Float) {
    if (alpha <= 0.01f) return
    sack153(c + Offset(-s * 0.3f, 0f), s * 0.6f, alpha)
    sack153(c + Offset(s * 0.3f, 0f), s * 0.6f, alpha)
    for (k in 0 until 3) qIcon("coin", c + Offset(s * (-0.2f + 0.2f * k), -s * 0.4f), s * 0.25f, Qn.Gold, alpha)
}

// ═════════════ as-ummsaad: Sa'd and his mother ═════════════
internal fun DrawScope.asummsaadScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "asummsaad", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.7f, h * 0.86f), h * 0.22f, Woman155, f * seg(p, 0.02f, 0.15f), sit = 1f)
            tagAt(a.tag("asummsaad0", 0, 0), Offset(w * 0.7f, h * 0.5f), f * seg(p, 0.02f, 0.15f))
            oathHand153(Offset(w * 0.84f, h * 0.62f), w * 0.07f, Woman155, f * seg(p, 0.15f, 0.3f))
            plain97(Offset(w * 0.3f, h * 0.6f), w * 0.08f, a, "asummsaad0", 3, f * seg(p, 0.25f, 0.4f))
            tagAt(a.tag("asummsaad0", 0, 1), Offset(w * 0.3f, h * 0.3f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
            qIcon("cup", Offset(w * 0.46f, h * 0.8f), w * 0.05f, Qn.Parch, f * seg(p, 0.55f, 0.7f), a.t)
            qIcon("cross", Offset(w * 0.46f, h * 0.8f), w * 0.07f, Qn.Rose, f * seg(p, 0.6f, 0.75f), a.t)
            tagAt(a.tag("asummsaad0", 0, 2), Offset(w * 0.3f, h * 0.6f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.7f, h * 0.86f), h * 0.22f, Woman155, f, sit = 1f)
            plain97(Offset(w * 0.3f, h * 0.62f), w * 0.08f, a, "asummsaad0", 3, f)
            speech153(Offset(w * 0.6f, h * 0.62f), w * 0.06f, V153.Wave, f * seg(p, 0.05f, 0.15f), a.t, -1f)
            tagAt(a.tag("asummsaad1", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("asummsaad1", 0, 1), Offset(w * 0.7f, h * 0.46f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                val lit = seg(p, 0.05f + 0.1f * k, 0.12f + 0.1f * k)
                qIcon("sun", Offset(w * (0.3f + 0.2f * k), h * 0.16f), w * 0.05f, Qn.Gold, f * lit * (1f - 0.6f * seg(p, 0.12f + 0.1f * k, 0.2f + 0.1f * k)), a.t)
            }
            woman153(Offset(w * 0.6f, h * 0.88f), h * 0.2f, Woman155, f, sit = 1f, lean = 0.5f * seg(p, 0.3f, 0.45f))
            revelation153(Offset(w * 0.5f, h * 0.55f), f * seg(p, 0.45f, 0.65f), a.t)
            tagAt(a.tag("asummsaad2", 0, 0), Offset(w * 0.5f, h * 0.42f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
            tagAt(a.tag("asummsaad2", 0, 1), Offset(w * 0.5f, h * 0.58f), f * seg(p, 0.65f, 0.8f))
        },
        { p, f ->
            veil131(f)
            woman153(Offset(w * 0.68f, h * 0.86f), h * 0.2f, Woman155, f, sit = 1f)
            plain97(Offset(w * 0.36f, h * 0.66f), w * 0.08f, a, "asummsaad0", 3, f)
            dates153(Offset(w * 0.55f, h * 0.84f), w * 0.05f, f * seg(p, 0.15f, 0.3f))
            qIcon("check", Offset(w * 0.7f, h * 0.36f), w * 0.06f, Qn.Leaf, f * seg(p, 0.15f, 0.3f), a.t)
            tagAt(a.tag("asummsaad3", 0, 0), Offset(w * 0.7f, h * 0.52f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Gold)
            qIcon("cross", Offset(w * 0.3f, h * 0.36f), w * 0.06f, Qn.Rose, f * seg(p, 0.5f, 0.65f), a.t)
            tagAt(a.tag("asummsaad3", 0, 1), Offset(w * 0.3f, h * 0.52f), f * seg(p, 0.5f, 0.65f))
        },
    )
}

// ═════════════ as-saif: «put it back where you took it» ═════════════
internal fun DrawScope.assaifScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "assaif", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            heap155(Offset(w * 0.3f, h * 0.76f), w * 0.12f, f * seg(p, 0.02f, 0.18f))
            tagAt(a.tag("assaif0", 0, 0), Offset(w * 0.3f, h * 0.52f), f * seg(p, 0.05f, 0.2f))
            sword155(Offset(mix(w * 0.3f, w * 0.62f, seg(p, 0.35f, 0.55f)), h * 0.66f), w * 0.14f, f * seg(p, 0.3f, 0.4f))
            plain97(Offset(w * 0.7f, h * 0.8f), w * 0.07f, a, "assaif0", 2, f)
            val light = Offset(w * 0.84f, h * 0.34f)
            sirajMunir(light, w * 0.011f, f, a.t, nameAt = light + Offset(0f, -h * 0.11f))
            tagAt(a.tag("assaif0", 0, 1), Offset(w * 0.6f, h * 0.36f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            heap155(Offset(w * 0.24f, h * 0.76f), w * 0.12f, f)
            val back = seg(p, 0.2f, 0.45f) * (1f - seg(p, 0.6f, 0.8f))
            sword155(Offset(mix(w * 0.6f, w * 0.34f, back), h * 0.66f), w * 0.14f, f)
            plain97(Offset(mix(w * 0.68f, w * 0.44f, back), h * 0.82f), w * 0.07f, a, "assaif0", 2, f)
            mood153(Offset(w * 0.44f, h * 0.72f), w * 0.1f, 0, f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("assaif1", 0, 0), Offset(w * 0.6f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("assaif1", 0, 1), Offset(w * 0.44f, h * 0.44f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("assaif2", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
            val light = Offset(w * 0.74f, h * 0.48f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, h * 0.12f))
            speech153(Offset(w * 0.64f, h * 0.48f), w * 0.09f, V153.Wave, f * seg(p, 0.05f, 0.15f) * (1f - seg(p, 0.35f, 0.45f)), a.t, -1f)
            tagAt(a.tag("assaif2", 0, 1), Offset(w * 0.4f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            revelation153(Offset(w * 0.32f, h * 0.7f), f * seg(p, 0.4f, 0.6f), a.t)
            heap155(Offset(w * 0.32f, h * 0.76f), w * 0.12f, f)
        },
        { p, f ->
            veil131(f)
            val gather = seg(p, 0.05f, 0.4f)
            for (k in 0 until 6) {
                val from = Offset(w * (0.1f + 0.16f * k), h * (0.3f + 0.1f * (k % 2)))
                qIcon("coin", from + (Offset(w * 0.5f, h * 0.66f) - from) * gather, w * 0.035f, Qn.Gold, f, a.t)
            }
            heap155(Offset(w * 0.5f, h * 0.76f), w * 0.12f, f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("assaif3", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("assaif3", 0, 1), Offset(w * 0.5f, h * 0.9f), f * seg(p, 0.5f, 0.65f))
        },
    )
}

// ═════════════ as-khamrsaad: the skin of wine ═════════════
internal fun DrawScope.askhamrsaadScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "askhamrsaad", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) qIcon("tree", Offset(w * (0.2f + 0.3f * k), h * 0.46f), w * 0.14f, Qn.Leaf, f * seg(p, 0.02f, 0.15f), a.t)
            tagAt(a.tag("askhamrsaad0", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.02f, 0.15f))
            crowd145(w * 0.5f, h * 0.88f, 5, h * 0.14f, f * seg(p, 0.1f, 0.25f), gap = 0.12f)
            sack153(Offset(w * 0.38f, h * 0.84f), w * 0.05f, f * seg(p, 0.55f, 0.7f))
            tagAt(a.tag("askhamrsaad0", 0, 1), Offset(w * 0.72f, h * 0.64f), f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("askhamrsaad0", 0, 2), Offset(w * 0.3f, h * 0.64f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.68f, h * 0.7f), w * 0.08f, a, "askhamrsaad0", 3, f)
            speech153(Offset(w * 0.6f, h * 0.62f), w * 0.05f, V153.Wave, f * seg(p, 0.05f, 0.15f) * (1f - seg(p, 0.4f, 0.5f)), a.t, -1f)
            tagAt(a.tag("askhamrsaad1", 0, 0), Offset(w * 0.6f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            figure(Offset(w * 0.34f, h * 0.86f), h * 0.22f, Dim145, f, arms = seg(p, 0.45f, 0.55f), face = 1f)
            mood153(Offset(w * 0.5f, h * 0.72f), w * 0.2f, 2, f * seg(p, 0.5f, 0.65f))
            tagAt(a.tag("askhamrsaad1", 0, 1), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            revelation153(Offset(w * 0.5f, h * 0.6f), f * seg(p, 0.05f, 0.25f), a.t)
            sack153(Offset(w * 0.5f, h * 0.62f), w * 0.1f, f)
            qIcon("cross", Offset(w * 0.5f, h * 0.62f), w * 0.14f, Qn.Rose, f * seg(p, 0.2f, 0.35f), a.t)
            tagAt(a.tag("askhamrsaad2", 0, 0), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Gold)
            tagAt(a.tag("askhamrsaad2", 0, 1), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            qIcon("scroll", Offset(w * 0.72f, h * 0.44f), w * 0.1f, Qn.Parch, f * seg(p, 0.02f, 0.15f), a.t)
            qIcon("scroll", Offset(w * 0.5f, h * 0.44f), w * 0.1f, Qn.Parch, f * seg(p, 0.02f, 0.15f), a.t)
            tagAt(a.tag("askhamrsaad3", 0, 0), Offset(w * 0.61f, h * 0.66f), f * seg(p, 0.05f, 0.2f))
            plain97(Offset(w * 0.22f, h * 0.44f), w * 0.07f, a, "askhamrsaad3", 2, f * seg(p, 0.4f, 0.55f))
            val wob = 0.04f * sin(a.t * 8f) * seg(p, 0.5f, 0.6f)
            seal153(Offset(w * 0.22f + w * wob, h * 0.66f), w * 0.04f, 1, f * seg(p, 0.5f, 0.65f))
            tagAt(a.tag("askhamrsaad3", 0, 1), Offset(w * 0.22f, h * 0.84f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ as-zulm: which of us does not wrong himself ═════════════
internal fun DrawScope.aszulmScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aszulm", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            revelation153(Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.02f, 0.2f), a.t)
            qIcon("scroll", Offset(w * 0.5f, h * 0.36f), w * 0.1f, Qn.Parch, f * seg(p, 0.05f, 0.2f), a.t)
            tagAt(a.tag("aszulm0", 0, 0), Offset(w * 0.5f, h * 0.56f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Ember)
            for (k in 0 until 5) moodFigure153(Offset(w * (0.2f + 0.15f * k), h * 0.9f), h * 0.16f, 0, f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("aszulm0", 0, 1), Offset(w * 0.5f, h * 0.68f), f * seg(p, 0.5f, 0.65f))
        },
        { p, f ->
            veil131(f)
            crowd145(w * 0.68f, h * 0.88f, 4, h * 0.16f, f)
            speech153(Offset(w * 0.56f, h * 0.62f), w * 0.05f, V153.Wave, f * seg(p, 0.05f, 0.15f) * (1f - seg(p, 0.4f, 0.5f)), a.t, -1f)
            tagAt(a.tag("aszulm1", 0, 0), Offset(w * 0.68f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            val light = Offset(w * 0.24f, h * 0.5f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.13f))
            speech153(Offset(w * 0.34f, h * 0.5f), w * 0.06f, V153.Wave, f * seg(p, 0.5f, 0.6f), a.t, 1f)
            tagAt(a.tag("aszulm1", 0, 1), Offset(w * 0.3f, h * 0.72f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.72f, h * 0.3f), w * 0.07f, a, "aszulm2", 0, f * seg(p, 0.02f, 0.15f))
            figure(Offset(w * 0.6f, h * 0.86f), h * 0.24f, Qn.Person, f, arms = 0.4f)
            figure(Offset(w * 0.38f, h * 0.86f), h * 0.16f, Qn.Person, f, face = 1f)
            speech153(Offset(w * 0.5f, h * 0.66f), w * 0.04f, V153.Wave, f * seg(p, 0.15f, 0.25f), a.t, -1f)
            tagAt(a.tag("aszulm2", 0, 1), Offset(w * 0.4f, h * 0.36f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) {
                val c = Offset(w * (0.62f + 0.07f * (k % 2)), h * (0.44f + 0.12f * (k / 2)))
                drawCircle(Color(0xFF6A6472), w * 0.02f, c, alpha = f * seg(p, 0.05f, 0.2f))
            }
            tagAt(a.tag("aszulm3", 0, 1), Offset(w * 0.66f, h * 0.78f), f * seg(p, 0.45f, 0.6f))
            drawRect(Qn.Rose, Offset(w * 0.22f, h * 0.36f), Size(w * 0.16f, h * 0.24f), alpha = 0.8f * f * seg(p, 0.15f, 0.3f))
            tagAt(a.tag("aszulm3", 0, 0), Offset(w * 0.3f, h * 0.78f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ as-zaydmuhammad: Zayd ibn Muhammad ═════════════
internal fun DrawScope.aszaydmuhammadScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aszaydmuhammad", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.5f, h * 0.4f), w * 0.1f, a, "aszaydmuhammad0", 0, f * seg(p, 0.02f, 0.18f))
            tagAt(a.tag("aszaydmuhammad0", 0, 1), Offset(w * 0.5f, h * 0.66f), f * seg(p, 0.15f, 0.3f) * (1f - seg(p, 0.55f, 0.65f)), ink = ArtInk.Ember)
            crack153(Offset(w * 0.5f, h * 0.66f), w * 0.3f, seg(p, 0.5f, 0.6f), f * (1f - seg(p, 0.6f, 0.7f)))
            revelation153(Offset(w * 0.5f, h * 0.66f), f * seg(p, 0.55f, 0.7f), a.t)
            tagAt(a.tag("aszaydmuhammad0", 0, 2), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.7f, h * 0.3f), w * 0.07f, a, "aszaydmuhammad1", 0, 3, f * seg(p, 0.02f, 0.18f))
            woman153(Offset(w * 0.7f, h * 0.86f), h * 0.22f, Woman155, f * seg(p, 0.05f, 0.2f))
            speech153(Offset(w * 0.6f, h * 0.66f), w * 0.05f, V153.Wave, f * seg(p, 0.2f, 0.3f), a.t, -1f)
            plain97(Offset(w * 0.3f, h * 0.44f), w * 0.07f, a, "aszaydmuhammad1", 1, f * seg(p, 0.4f, 0.55f))
            figure(Offset(w * 0.3f, h * 0.86f), h * 0.22f, Qn.Person, f * seg(p, 0.4f, 0.55f), face = 1f)
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.72f, h * 0.44f), w * 0.08f, a, "aszaydmuhammad0", 0, f)
            plain97(Offset(w * 0.28f, h * 0.44f), w * 0.08f, a, "aszaydmuhammad1", 1, f)
            tagAt(a.tag("aszaydmuhammad2", 0, 0), Offset(w * 0.28f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            revelation153(Offset(w * 0.5f, h * 0.44f), f * seg(p, 0.45f, 0.65f), a.t)
            tagAt(a.tag("aszaydmuhammad2", 0, 1), Offset(w * 0.5f, h * 0.76f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            figure(Offset(w * 0.6f, h * 0.86f), h * 0.24f, Qn.Person, f, arms = 0.5f)
            qIcon("child", Offset(w * 0.42f, h * 0.76f), w * 0.07f, Qn.GoldLight, f, a.t)
            tagAt(a.tag("aszaydmuhammad3", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            val q = seg(p, 0.3f, 0.5f)
            drawLine(Qn.GoldLight, Offset(w * 0.42f, h * 0.66f), Offset(mix(w * 0.42f, w * 0.2f, q), mix(h * 0.66f, h * 0.46f, q)), w * 0.008f, StrokeCap.Round, alpha = f)
            tagAt(a.tag("aszaydmuhammad3", 0, 1), Offset(w * 0.2f, h * 0.4f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
            tagAt(a.tag("aszaydmuhammad3", 0, 2), Offset(w * 0.5f, h * 0.9f) - Offset(0f, h * 0.02f), f * seg(p, 0.65f, 0.8f))
        },
    )
}

// ═════════════ as-nadr: «I find the scent of Paradise» ═════════════
internal fun DrawScope.asnadrScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "asnadr", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.7f, h * 0.4f), w * 0.09f, a, "asnadr0", 0, f * seg(p, 0.02f, 0.18f))
            tagAt(a.tag("asnadr0", 0, 1), Offset(w * 0.28f, h * 0.3f), f * seg(p, 0.2f, 0.35f))
            mood153(Offset(w * 0.7f, h * 0.4f), w * 0.12f, 0, f * seg(p, 0.2f, 0.4f) * (1f - seg(p, 0.55f, 0.7f)))
            oathHand153(Offset(w * 0.44f, h * 0.6f), w * 0.09f, Qn.GoldLight, f * seg(p, 0.55f, 0.7f))
            tagAt(a.tag("asnadr0", 0, 2), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            battleMap153(f)
            drawPath(androidx.compose.ui.graphics.Path().apply {
                moveTo(w * 0.05f, h * 0.3f); lineTo(w * 0.25f, h * 0.12f); lineTo(w * 0.45f, h * 0.28f); lineTo(w * 0.65f, h * 0.1f); lineTo(w * 0.95f, h * 0.3f); lineTo(w * 0.95f, h * 0.36f); lineTo(w * 0.05f, h * 0.36f); close()
            }, Color(0xFF9A8460), alpha = 0.7f * f)
            val scatter = seg(p, 0.1f, 0.4f)
            for (k in 0 until 4) army153(Offset(w * (0.3f + 0.13f * k) + w * 0.05f * scatter * sin(k * 2.3f), h * (0.56f + 0.08f * scatter * (k % 2))), w * 0.09f, true, f * (1f - 0.5f * scatter))
            army153(Offset(w * 0.5f, h * 0.84f), w * 0.2f, false, f)
            arrow153(Offset(w * 0.5f, h * 0.78f), Offset(w * 0.5f, h * 0.64f), false, seg(p, 0.1f, 0.35f), f)
            val adv = seg(p, 0.45f, 0.8f)
            drawCircle(Qn.GoldLight, w * 0.02f, Offset(w * 0.62f, mix(h * 0.56f, h * 0.72f, adv)), alpha = f * seg(p, 0.4f, 0.5f))
            tagAt(a.tag("asnadr1", 0, 0), Offset(w * 0.24f, h * 0.46f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Ember)
            tagAt(a.tag("asnadr1", 0, 1), Offset(w * 0.78f, h * 0.46f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            garden153(f * seg(p, 0.5f, 0.8f) * 0.6f, a.t)
            grave153(Offset(w * 0.5f, h * 0.84f), w * 0.14f, f * seg(p, 0.05f, 0.2f))
            dots145(84, w * 0.5f, h * 0.42f, 14, Qn.Rose, p, f, from = 0.1f)
            tagAt(a.tag("asnadr2", 0, 0), Offset(w * 0.78f, h * 0.24f), f * seg(p, 0.2f, 0.35f))
            woman153(Offset(w * 0.22f, h * 0.88f), h * 0.18f, Woman155, f * seg(p, 0.55f, 0.7f), lean = 0.15f)
            tagAt(a.tag("asnadr2", 0, 1), Offset(w * 0.24f, h * 0.6f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            garden153(f * 0.6f, a.t)
            tagAt(a.tag("asnadr3", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            for (k in 0 until 4) {
                val c = Offset(w * (0.2f + 0.2f * k), h * 0.82f)
                drawCircle(Qn.GoldLight, w * 0.03f, c, alpha = f * seg(p, 0.2f + 0.08f * k, 0.3f + 0.08f * k), style = Stroke(w * 0.006f))
            }
            tagAt(a.tag("asnadr3", 0, 1), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.5f, 0.65f))
        },
    )
}

// ═════════════ as-khandaqsalat: the prayers missed at the Trench ═════════════
internal fun DrawScope.askhandaqsalatScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "askhandaqsalat", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            battleMap153(f)
            drawLine(Color(0xFF5A4630), Offset(w * 0.1f, h * 0.55f), Offset(w * 0.9f, h * 0.55f), w * 0.03f, alpha = f)
            army153(Offset(w * 0.5f, h * 0.76f), w * 0.2f, true, f)
            for (k in 0 until 3) army153(Offset(w * (0.25f + 0.25f * k), h * 0.3f), w * 0.13f, false, f * seg(p, 0.05f + 0.05f * k, 0.15f + 0.05f * k))
            val sun = seg(p, 0.2f, 0.9f)
            drawCircle(Qn.Gold, w * 0.03f, Offset(mix(w * 0.18f, w * 0.88f, sun), h * 0.12f + h * 0.1f * sun), alpha = f * (1f - 0.7f * seg(p, 0.75f, 0.95f)))
            tagAt(a.tag("askhandaqsalat0", 0, 0), Offset(w * 0.5f, h * 0.46f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("askhandaqsalat0", 0, 1), Offset(w * 0.5f, h * 0.92f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            battleMap153(f)
            drawLine(Color(0xFF5A4630), Offset(w * 0.1f, h * 0.55f), Offset(w * 0.9f, h * 0.55f), w * 0.03f, alpha = f)
            army153(Offset(w * 0.5f, h * 0.76f), w * 0.2f, true, f)
            val leave = seg(p, 0.3f, 0.8f)
            for (k in 0 until 3) {
                val o = Offset(w * (0.25f + 0.25f * k), h * 0.3f)
                army153(o + Offset(0f, -h * 0.25f * leave), w * 0.13f, false, f * (1f - leave))
            }
            tagAt(a.tag("askhandaqsalat1", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Gold)
            tagAt(a.tag("askhandaqsalat1", 0, 1), Offset(w * 0.5f, h * 0.92f), f * seg(p, 0.05f, 0.2f))
        },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.8f, h * 0.24f), w * 0.07f, a, "askhandaqsalat2", 0, f * seg(p, 0.02f, 0.15f))
            speech153(Offset(w * 0.8f, h * 0.38f), w * 0.05f, V153.Wave, f * seg(p, 0.05f, 0.15f), a.t, -1f)
            for (k in 0 until 3) {
                val x = w * (0.66f - 0.22f * k)
                qIcon("mat", Offset(x, h * 0.72f), w * 0.12f, Qn.GoldLight, f * seg(p, 0.15f + 0.2f * k, 0.25f + 0.2f * k), a.t)
                tagAt(a.tag("askhandaqsalat2", 0, 1 + k), Offset(x, h * 0.88f), f * seg(p, 0.15f + 0.2f * k, 0.25f + 0.2f * k))
            }
        },
        { p, f ->
            battleMap153(f)
            for (row in 0 until 2) army153(Offset(w * 0.5f, h * (0.62f + 0.16f * row)), w * 0.3f, true, f * seg(p, 0.05f + 0.1f * row, 0.15f + 0.1f * row))
            army153(Offset(w * 0.5f, h * 0.26f), w * 0.2f, false, f)
            arrow153(Offset(w * 0.5f, h * 0.54f), Offset(w * 0.5f, h * 0.36f), true, seg(p, 0.3f, 0.5f), f)
            tagAt(a.tag("askhandaqsalat3", 0, 0), Offset(w * 0.22f, h * 0.46f), f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("askhandaqsalat3", 0, 1), Offset(w * 0.78f, h * 0.46f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ as-tanawub: «we took turns» ═════════════
internal fun DrawScope.astanawubScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "astanawub", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.3f, h * 0.36f), w * 0.07f, a, "astanawub0", 0, f * seg(p, 0.02f, 0.15f))
            close97(Offset(w * 0.7f, h * 0.36f), w * 0.08f, a, "astanawub0", 1, 1, f * seg(p, 0.1f, 0.25f))
            speech153(Offset(w * 0.42f, h * 0.36f), w * 0.05f, V153.Wave, f * seg(p, 0.15f, 0.25f) * (1f - seg(p, 0.4f, 0.5f)), a.t, 1f)
            speech153(Offset(w * 0.58f, h * 0.36f), w * 0.05f, V153.Wave, f * seg(p, 0.45f, 0.55f), a.t, -1f)
            tagAt(a.tag("astanawub0", 0, 2), Offset(w * 0.5f, h * 0.7f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val day = (a.t * 0.25f) % 1f
            val sky = if (day < 0.5f) 1f else 0f
            qIcon("sun", Offset(w * 0.5f, h * 0.14f), w * 0.06f, Qn.Gold, f * sky, a.t)
            qIcon("moon", Offset(w * 0.5f, h * 0.14f), w * 0.06f, Qn.GoldLight, f * (1f - sky), a.t)
            qIcon("house", Offset(w * 0.12f, h * 0.7f), w * 0.16f, Qn.Parch, f, a.t)
            val light = Offset(w * 0.84f, h * 0.52f)
            sirajMunir(light, w * 0.011f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            val goA = if (day < 0.5f) day * 2f else 1f - (day - 0.5f) * 2f
            close97(Offset(mix(w * 0.26f, w * 0.68f, goA), h * 0.74f), w * 0.06f, a, "astanawub0", 1, 1, f * sky)
            figure(Offset(mix(w * 0.26f, w * 0.68f, 1f - goA), h * 0.86f), h * 0.18f, Qn.Person, f * (1f - sky), walk = a.t * 5f, face = 1f)
            tagAt(a.tag("astanawub1", 0, 0), Offset(w * 0.5f, h * 0.34f), f * seg(p, 0.05f, 0.2f))
        },
        { p, f ->
            veil131(f)
            qIcon("moon", Offset(w * 0.2f, h * 0.14f), w * 0.06f, Qn.GoldLight, f, a.t)
            figure(Offset(w * 0.66f, h * 0.86f), h * 0.22f, Qn.Person, f)
            close97(Offset(w * 0.32f, h * 0.44f), w * 0.07f, a, "astanawub0", 1, 1, f)
            speech153(Offset(w * 0.56f, h * 0.62f), w * 0.06f, V153.Wave, f * seg(p, 0.05f, 0.15f), a.t, -1f)
            tagAt(a.tag("astanawub2", 0, 0), Offset(w * 0.66f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            mood153(Offset(w * 0.32f, h * 0.44f), w * 0.1f, 0, f * seg(p, 0.4f, 0.6f))
            tagAt(a.tag("astanawub2", 0, 1), Offset(w * 0.32f, h * 0.66f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.7f, h * 0.4f), w * 0.08f, a, "astanawub0", 1, 1, f)
            close97(Offset(w * 0.3f, h * 0.4f), w * 0.07f, a, "astanawub3", 0, 3, f * seg(p, 0.05f, 0.2f))
            speech153(Offset(w * 0.6f, h * 0.4f), w * 0.05f, V153.Wave, f * seg(p, 0.15f, 0.25f), a.t, -1f)
            qIcon("cross", Offset(w * 0.3f, h * 0.68f), w * 0.05f, Qn.Rose, f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("astanawub3", 0, 1), Offset(w * 0.3f, h * 0.82f), f * seg(p, 0.45f, 0.6f))
        },
    )
}

// ═════════════ as-mashraba: on the woven mat ═════════════
internal fun DrawScope.asmashrabaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "asmashraba", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF3A2E24), Offset(w * 0.5f, h * 0.2f), Size(w * 0.4f, h * 0.66f), alpha = f)
            for (k in 0 until 3) {
                val knock = seg(p, 0.1f + 0.15f * k, 0.18f + 0.15f * k)
                drawCircle(Qn.GoldLight, w * 0.012f, Offset(w * 0.46f, h * (0.4f + 0.05f * k)), alpha = f * knock)
            }
            close97(Offset(w * 0.28f, h * 0.66f), w * 0.08f, a, "asmashraba0", 2, 1, f)
            tagAt(a.tag("asmashraba0", 0, 0), Offset(w * 0.28f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            val light = Offset(w * 0.7f, h * 0.66f)
            sirajMunir(light, w * 0.012f, f * seg(p, 0.6f, 0.75f), a.t, nameAt = light + Offset(0f, -h * 0.14f))
            for (k in 0 until 6) drawLine(Color(0xFFC8A870), Offset(w * 0.56f, h * (0.76f + 0.012f * k)), Offset(w * 0.84f, h * (0.76f + 0.012f * k)), w * 0.004f, alpha = f * seg(p, 0.6f, 0.75f))
            tagAt(a.tag("asmashraba0", 0, 1), Offset(w * 0.7f, h * 0.92f), f * seg(p, 0.65f, 0.8f))
        },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.7f, h * 0.6f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.14f))
            close97(Offset(w * 0.3f, h * 0.62f), w * 0.08f, a, "asmashraba0", 2, 1, f)
            speech153(Offset(w * 0.4f, h * 0.62f), w * 0.05f, V153.Wave, f * seg(p, 0.05f, 0.15f) * (1f - seg(p, 0.3f, 0.4f)), a.t, 1f)
            tagAt(a.tag("asmashraba1", 0, 0), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("asmashraba1", 0, 1), Offset(w * 0.7f, h * 0.36f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            mood153(light, w * 0.12f, 1, f * seg(p, 0.6f, 0.8f))
            tagAt(a.tag("asmashraba1", 0, 2), Offset(w * 0.7f, h * 0.86f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF2A221C), Offset(w * 0.1f, h * 0.18f), Size(w * 0.8f, h * 0.7f), alpha = f)
            for (k in 0 until 3) drawRoundRect(Color(0xFF8A6A48), Offset(w * (0.6f + 0.08f * k), h * 0.3f), Size(w * 0.05f, h * 0.12f), androidx.compose.ui.geometry.CornerRadius(w * 0.02f), alpha = f * seg(p, 0.1f + 0.08f * k, 0.18f + 0.08f * k))
            tagAt(a.tag("asmashraba2", 0, 0), Offset(w * 0.68f, h * 0.54f), f * seg(p, 0.2f, 0.35f))
            close97(Offset(w * 0.3f, h * 0.46f), w * 0.07f, a, "asmashraba0", 2, 1, f)
            mood153(Offset(w * 0.3f, h * 0.6f), w * 0.1f, 0, f * seg(p, 0.45f, 0.6f))
            dua153(Offset(w * 0.3f, h * 0.64f), w * 0.07f, Qn.GoldLight, f * seg(p, 0.55f, 0.7f), a.t)
            tagAt(a.tag("asmashraba2", 0, 1), Offset(w * 0.34f, h * 0.82f), f * seg(p, 0.6f, 0.75f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 2) {
                val c = Offset(w * (0.3f + 0.4f * k), h * 0.32f)
                drawRect(Qn.Gold, Offset(c.x - w * 0.1f, c.y - h * 0.08f), Size(w * 0.2f, h * 0.16f), alpha = 0.4f * f * seg(p, 0.05f, 0.2f))
            }
            tagAt(a.tag("asmashraba3", 0, 0), Offset(w * 0.5f, h * 0.52f), f * seg(p, 0.05f, 0.2f))
            flames153(0.6f * f * seg(p, 0.55f, 0.75f), a.t)
            tagAt(a.tag("asmashraba3", 0, 1), Offset(w * 0.5f, h * 0.68f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ as-takhyir: «I want Allah and His Messenger» ═════════════
internal fun DrawScope.astakhyirScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "astakhyir", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val days = seg(p, 0.05f, 0.8f)
            for (k in 0 until 29) {
                val c = Offset(w * (0.82f - 0.07f * (k % 10)), h * (0.3f + 0.1f * (k / 10)))
                drawCircle(Qn.GoldLight, w * 0.012f, c, alpha = f * seg(days, k / 29f, (k + 1) / 29f))
            }
            tagAt(a.tag("astakhyir0", 0, 0), Offset(w * 0.5f, h * 0.16f), f * seg(p, 0.02f, 0.15f))
            tagAt(a.tag("astakhyir0", 0, 1), Offset(w * 0.5f, h * 0.7f), f * seg(p, 0.75f, 0.9f), ink = ArtInk.Gold)
            val light = Offset(w * 0.3f, h * 0.84f)
            sirajMunir(light, w * 0.01f, f * seg(p, 0.8f, 0.95f), a.t, nameAt = light + Offset(0f, -h * 0.1f))
        },
        { p, f ->
            veil131(f)
            revelation153(Offset(w * 0.68f, h * 0.5f), f * seg(p, 0.02f, 0.2f), a.t)
            val light = Offset(w * 0.68f, h * 0.5f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, h * 0.14f))
            tagAt(a.tag("astakhyir1", 0, 0), Offset(w * 0.68f, h * 0.2f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            close97(Offset(w * 0.28f, h * 0.46f), w * 0.08f, a, "astakhyir1", 2, 3, 0f)
            woman153(Offset(w * 0.3f, h * 0.86f), h * 0.2f, Woman155, f, sit = 1f)
            speech153(Offset(w * 0.56f, h * 0.56f), w * 0.05f, V153.Wave, f * seg(p, 0.35f, 0.45f), a.t, -1f)
            tagAt(a.tag("astakhyir1", 0, 1), Offset(w * 0.3f, h * 0.56f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            tagAt(a.tag("astakhyir2", 0, 0), Offset(w * 0.5f, h * 0.14f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            woman153(Offset(w * 0.5f, h * 0.86f), h * 0.22f, Woman155, f, sit = 1f)
            mood153(Offset(w * 0.5f, h * 0.76f), w * 0.14f, 1, f * seg(p, 0.2f, 0.4f))
            mercy153(Offset(w * 0.5f, h * 0.7f), f * seg(p, 0.3f, 0.5f), a.t)
            sack153(Offset(w * 0.18f, h * 0.84f), w * 0.06f, f * (1f - 0.7f * seg(p, 0.4f, 0.6f)))
            tagAt(a.tag("astakhyir2", 0, 1), Offset(w * 0.5f, h * 0.32f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 9) {
                val x = w * (0.1f + 0.1f * k)
                woman153(Offset(x, h * 0.86f), h * 0.16f, Woman155, f * seg(p, 0.05f + 0.06f * k, 0.12f + 0.06f * k), sit = 1f)
                mood153(Offset(x, h * 0.8f), w * 0.05f, 1, f * seg(p, 0.5f + 0.03f * k, 0.6f + 0.03f * k))
            }
            tagAt(a.tag("astakhyir3", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("astakhyir3", 0, 1), Offset(w * 0.5f, h * 0.48f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
    )
}
