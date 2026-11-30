package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 174 (2026-11-30): «عيادة الملحدين» of Dr Haitham Talaat, part 4: deism, the message as the world's spirit,
 * prophethood recurring, truthfulness, believing in all prophets, the Najran delegation, Kisra's death foretold.
 * Codex: Allah never drawn; the Prophet ﷺ only as his named light; prophets never drawn; companions and the Mothers
 * are roundels (Abu Bakr k=0, Ali and Khadija k=3, others plain); Kisra is only his crown.
 */

// ═════════════ ay-rububiyya ═════════════
internal fun DrawScope.ayrububiyyaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayrububiyya", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            rtl172 {
                veil131(f)
                figure(Offset(w * 0.5f, h * 0.88f), h * 0.18f, Qn.Person, f)
                qIconM172("check", Offset(w * 0.3f, h * 0.5f), w * 0.08f, Qn.Jade, f * seg(p, 0.15f, 0.25f), a.t)
                qIcon("cross", Offset(w * 0.7f, h * 0.5f), w * 0.08f, Qn.Rose, f * seg(p, 0.5f, 0.6f), a.t)
                tagM172(a.tag("ayrububiyya0", 0, 0), Offset(w * 0.3f, h * 0.34f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Jade)
                tagM172(a.tag("ayrububiyya0", 0, 1), Offset(w * 0.7f, h * 0.34f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
            }
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) {
                val x = w * (0.2f + 0.2f * k)
                figure(Offset(x, h * 0.88f), h * 0.14f, Qn.Person, f)
                qIcon("scroll", Offset(x, h * 0.6f), w * 0.07f, listOf(Qn.Gold, Qn.Jade, Qn.Rose, Qn.Parch)[k], f * seg(p, 0.4f + 0.06f * k, 0.48f + 0.06f * k), a.t)
            }
            tagAt(a.tag("ayrububiyya1", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.15f, 0.3f))
            tagAt(a.tag("ayrububiyya1", 0, 1), Offset(w * 0.5f, h * 0.44f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) figure(Offset(w * (0.2f + 0.2f * k), h * 0.88f), h * 0.14f, Qn.Person, f)
            revelation153(Offset(w * 0.5f, h * 0.62f), f * seg(p, 0.45f, 0.6f), a.t)
            qIcon("book", Offset(w * 0.5f, h * 0.6f), w * 0.1f, Qn.Gold, f * seg(p, 0.5f, 0.6f), a.t)
            tagAt(a.tag("ayrububiyya2", 0, 0), Offset(w * 0.5f, h * 0.26f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("ayrububiyya2", 0, 1), Offset(w * 0.5f, h * 0.42f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                val x = w * (0.25f + 0.25f * k)
                drawRect(Color(0xFF5A6478), Offset(x - w * 0.06f, h * 0.55f), Size(w * 0.12f, h * 0.16f), alpha = f)
                drawRect(Color(0xFF223040), Offset(x - w * 0.045f, h * 0.57f), Size(w * 0.09f, h * 0.04f), alpha = f)
                qIcon("check", Offset(x, h * 0.66f), w * 0.04f, Qn.Jade, f * seg(p, 0.35f, 0.45f), a.t)
            }
            tagAt(a.tag("ayrububiyya3", 0, 0), Offset(w * 0.5f, h * 0.26f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayrububiyya3", 0, 1), Offset(w * 0.5f, h * 0.86f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Jade)
        },
    )
}

// ═════════════ ay-ruh ═════════════
internal fun DrawScope.ayruhScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayruh", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            rtl172 {
                veil131(f)
                revelation153(Offset(w * 0.3f, h * 0.66f), f, a.t)
                qIcon("light", Offset(w * 0.3f, h * 0.66f), w * 0.1f, Qn.Gold, f * seg(p, 0.1f, 0.2f), a.t)
                qIcon("flame", Offset(w * 0.72f, h * 0.7f), w * 0.1f, Qn.Rose, f * seg(p, 0.5f, 0.6f), a.t)
                tagM172(a.tag("ayruh0", 0, 0), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
                tagM172(a.tag("ayruh0", 0, 1), Offset(w * 0.72f, h * 0.48f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
            }
        },
        { p, f ->
            veil131(f)
            val rise = seg(p, 0.3f, 0.7f)
            drawCircle(Color(0xFF2A3350), w * 0.25f, Offset(w * 0.5f, h * 0.9f), alpha = f)
            sun12(Offset(w * 0.5f, mix(h * 0.85f, h * 0.55f, rise)), w * 0.05f, f * rise)
            softGlow(Offset(w * 0.5f, h * 0.6f), w * 0.4f * rise, Qn.GoldLight, f * rise * 0.4f)
            tagAt(a.tag("ayruh1", 0, 0), Offset(w * 0.5f, h * 0.22f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayruh1", 0, 1), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            rtl172 {
                veil131(f)
                val live = seg(p, 0.4f, 0.65f)
                figure(Offset(w * 0.5f, h * 0.88f), h * 0.2f, if (live > 0.5f) Qn.Person else Dim145, f, lean = 0.3f * (1f - live))
                softGlow(Offset(w * 0.5f, h * 0.72f), w * 0.15f, Qn.GoldLight, f * live * 0.6f)
                tagM172(a.tag("ayruh2", 0, 0), Offset(w * 0.25f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
                tagM172(a.tag("ayruh2", 0, 1), Offset(w * 0.72f, h * 0.4f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
            }
        },
        { p, f ->
            rtl172 {
                veil131(f)
                figure(Offset(w * 0.5f, h * 0.8f), h * 0.2f, Dim145, f, lean = 1.4f)
                tagM172(a.tag("ayruh3", 0, 0), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
                tagM172(a.tag("ayruh3", 0, 1), Offset(w * 0.68f, h * 0.4f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Ember)
            }
        },
    )
}

// ═════════════ ay-zahira ═════════════
internal fun DrawScope.ayzahiraScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    val spots = listOf(Offset(0.2f, 0.45f), Offset(0.45f, 0.7f), Offset(0.75f, 0.42f), Offset(0.62f, 0.78f), Offset(0.3f, 0.8f))
    film98(a, "ayzahira", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for ((k, s) in spots.withIndex()) {
                val c = Offset(w * s.x, h * s.y)
                val on = seg(p, 0.1f + 0.12f * k, 0.2f + 0.12f * k)
                revelation153(c, f * on, a.t)
                drawCircle(Qn.GoldLight, w * 0.015f, c, alpha = f * on)
            }
            tagAt(a.tag("ayzahira0", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("ayzahira0", 0, 1), Offset(w * 0.5f, h * 0.92f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            for ((k, s) in spots.withIndex()) drawCircle(Qn.GoldLight, w * 0.015f, Offset(w * s.x, h * s.y), alpha = f)
            for (k in 0 until spots.size - 1) drawLine(Qn.Gold, Offset(w * spots[k].x, h * spots[k].y), Offset(w * spots[k + 1].x, h * spots[k + 1].y), w * 0.004f, alpha = f * seg(p, 0.3f + 0.08f * k, 0.38f + 0.08f * k))
            tagAt(a.tag("ayzahira1", 0, 0), Offset(w * 0.5f, h * 0.2f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayzahira1", 0, 1), Offset(w * 0.5f, h * 0.92f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            revelation153(Offset(w * 0.5f, h * 0.7f), f * seg(p, 0.35f, 0.5f), a.t)
            qIcon("scroll", Offset(w * 0.5f, h * 0.66f), w * 0.12f, Qn.Parch, f * seg(p, 0.45f, 0.55f), a.t)
            tagAt(a.tag("ayzahira2", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayzahira2", 0, 1), Offset(w * 0.5f, h * 0.4f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                val c = Offset(w * (0.2f + 0.3f * k), h * (0.72f - 0.05f * (k % 2)))
                drawRect(Qn.Parch, Offset(c.x - w * 0.08f, c.y - h * 0.05f), Size(w * 0.16f, h * 0.1f), alpha = f * seg(p, 0.1f + 0.1f * k, 0.2f + 0.1f * k))
                drawLine(Qn.Gold, c + Offset(-w * 0.05f, 0f), c + Offset(w * 0.05f, 0f), w * 0.008f, alpha = f * seg(p, 0.1f + 0.1f * k, 0.2f + 0.1f * k))
            }
            tagAt(a.tag("ayzahira3", 0, 0), Offset(w * 0.5f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayzahira3", 0, 1), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ay-sidq ═════════════
internal fun DrawScope.aysidqScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aysidq", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            rtl172 {
                veil131(f)
                qIcon("scale", Offset(w * 0.5f, h * 0.6f), w * 0.3f, Qn.Gold, f, a.t)
                softGlow(Offset(w * 0.38f, h * 0.66f), w * 0.06f, Qn.GoldLight, f * seg(p, 0.1f, 0.25f))
                drawCircle(Color(0xFF2A2030), w * 0.04f, Offset(w * 0.62f, h * 0.66f), alpha = f * seg(p, 0.45f, 0.55f))
                tagM172(a.tag("aysidq0", 0, 0), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
                tagM172(a.tag("aysidq0", 0, 1), Offset(w * 0.7f, h * 0.36f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
            }
        },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.5f, h * 0.45f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            close97(Offset(w * 0.72f, h * 0.72f), w * 0.09f, a, "aysidq1", 0, 0, f * seg(p, 0.1f, 0.3f))
            close97(Offset(w * 0.28f, h * 0.72f), w * 0.09f, a, "aysidq1", 1, 3, f * seg(p, 0.4f, 0.6f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 6) figure(Offset(w * (0.15f + 0.14f * k), h * 0.88f), h * 0.13f, Dim145, f)
            val light = Offset(w * 0.5f, h * 0.4f)
            sirajMunir(light, w * 0.01f, f, a.t, nameAt = light + Offset(0f, -h * 0.1f))
            tagAt(a.tag("aysidq2", 0, 0), Offset(w * 0.5f, h * 0.64f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Gold)
        },
        { p, f ->
            rtl172 {
                veil131(f)
                qIcon("hourglass", Offset(w * 0.3f, h * 0.6f), w * 0.14f, Qn.Parch, f, a.t)
                qIconM172("check", Offset(w * 0.3f, h * 0.8f), w * 0.05f, Qn.Jade, f * seg(p, 0.2f, 0.3f), a.t)
                qIcon("cross", Offset(w * 0.7f, h * 0.6f), w * 0.1f, Qn.Rose, f * seg(p, 0.5f, 0.6f), a.t)
                tagM172(a.tag("aysidq3", 0, 0), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
                tagM172(a.tag("aysidq3", 0, 1), Offset(w * 0.7f, h * 0.36f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
            }
        },
    )
}

// ═════════════ ay-kull ═════════════
internal fun DrawScope.aykullScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aykull", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            rtl172 {
                veil131(f)
                for (k in 0 until 5) {
                    val c = Offset(w * (0.15f + 0.175f * k), h * 0.62f)
                    val dim = if (k == 4) seg(p, 0.45f, 0.6f) else 0f
                    drawCircle(Qn.GoldLight, w * 0.02f, c, alpha = f * (1f - dim * 0.8f))
                    softGlow(c, w * 0.05f, Qn.GoldLight, f * (1f - dim) * 0.5f)
                }
                tagM172(a.tag("aykull0", 0, 0), Offset(w * 0.4f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
                tagM172(a.tag("aykull0", 0, 1), Offset(w * 0.85f, h * 0.84f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
            }
        },
        { p, f ->
            rtl172 {
                veil131(f)
                drawLine(Qn.Parch, Offset(w * 0.1f, h * 0.7f), Offset(w * 0.9f, h * 0.7f), w * 0.01f, alpha = f * 0.6f)
                for (k in 0 until 3) drawCircle(Qn.GoldLight, w * (0.02f + 0.008f * k), Offset(w * (0.2f + 0.3f * k), h * 0.7f), alpha = f * seg(p, 0.15f + 0.2f * k, 0.25f + 0.2f * k))
                tagM172(a.tag("aykull1", 0, 0), Offset(w * 0.35f, h * 0.44f), f * seg(p, 0.05f, 0.2f))
                tagM172(a.tag("aykull1", 0, 1), Offset(w * 0.75f, h * 0.44f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
            }
        },
        { p, f ->
            rtl172 {
                veil131(f)
                qIcon("scale", Offset(w * 0.25f, h * 0.64f), w * 0.18f, Qn.Parch, f * seg(p, 0.05f, 0.2f), a.t)
                qIcon("heart", Offset(w * 0.75f, h * 0.64f), w * 0.14f, Qn.Rose, f * seg(p, 0.35f, 0.5f), a.t)
                softGlow(Offset(w * 0.5f, h * 0.64f), w * 0.3f, Qn.GoldLight, f * seg(p, 0.65f, 0.8f) * 0.4f)
                tagM172(a.tag("aykull2", 0, 0), Offset(w * 0.25f, h * 0.38f), f * seg(p, 0.05f, 0.2f))
                tagM172(a.tag("aykull2", 0, 1), Offset(w * 0.75f, h * 0.38f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
            }
        },
        { p, f ->
            rtl172 {
                veil131(f)
                for (k in 0 until 2) qIcon("book", Offset(w * (0.6f + 0.18f * k), h * 0.7f), w * 0.08f, Qn.Parch, f * seg(p, 0.1f, 0.2f), a.t)
                qIcon("lawbook", Offset(w * 0.28f, h * 0.66f), w * 0.16f, Qn.Gold, f * seg(p, 0.05f, 0.15f), a.t)
                qIcon("cross", Offset(w * 0.28f, h * 0.66f), w * 0.1f, Qn.Rose, f * seg(p, 0.5f, 0.6f), a.t)
                tagM172(a.tag("aykull3", 0, 0), Offset(w * 0.28f, h * 0.38f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
                tagM172(a.tag("aykull3", 0, 1), Offset(w * 0.6f, h * 0.88f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
            }
        },
    )
}

// ═════════════ ay-mubahala ═════════════
internal fun DrawScope.aymubahalaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aymubahala", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) figure(Offset(w * (0.55f + 0.1f * k), h * 0.88f), h * 0.15f, Dim145, f, walk = a.t * 2f * (1f - seg(p, 0.4f, 0.5f)))
            val light = Offset(w * 0.25f, h * 0.55f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            tagAt(a.tag("aymubahala0", 0, 0), Offset(w * 0.7f, h * 0.56f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aymubahala0", 0, 1), Offset(w * 0.45f, h * 0.24f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.5f, h * 0.36f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            close97(Offset(w * 0.8f, h * 0.68f), w * 0.08f, a, "aymubahala1", 0, 3, f * seg(p, 0.05f, 0.25f))
            plain97(Offset(w * 0.6f, h * 0.76f), w * 0.08f, a, "aymubahala1", 1, f * seg(p, 0.25f, 0.45f))
            plain97(Offset(w * 0.4f, h * 0.76f), w * 0.07f, a, "aymubahala1", 2, f * seg(p, 0.45f, 0.65f))
            plain97(Offset(w * 0.2f, h * 0.68f), w * 0.07f, a, "aymubahala1", 3, f * seg(p, 0.6f, 0.8f))
        },
        { p, f ->
            veil131(f)
            val back = seg(p, 0.3f, 0.7f)
            for (k in 0 until 4) figure(Offset(w * (0.45f + 0.1f * k) + back * w * 0.15f, h * 0.88f), h * 0.15f, Dim145, f, walk = a.t * 2f * back)
            qIcon("coin", Offset(w * 0.3f, h * 0.76f), w * 0.06f, Qn.Gold, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("aymubahala2", 0, 0), Offset(w * 0.6f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("aymubahala2", 0, 1), Offset(w * 0.3f, h * 0.58f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            rtl172 {
                veil131(f)
                qIcon("lawbook", Offset(w * 0.5f, h * 0.44f), w * 0.14f, Qn.Parch, f, a.t)
                figure(Offset(w * 0.35f, h * 0.88f), h * 0.16f, Dim145, f, lean = -0.15f)
                qIcon("sack", Offset(mix(w * 0.4f, w * 0.6f, seg(p, 0.4f, 0.7f)), h * 0.8f), w * 0.06f, Qn.Gold, f * seg(p, 0.35f, 0.45f), a.t)
                tagM172(a.tag("aymubahala3", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
                tagM172(a.tag("aymubahala3", 0, 1), Offset(w * 0.72f, h * 0.66f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
            }
        },
    )
}

// ═════════════ ay-kisra ═════════════
internal fun DrawScope.aykisraScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aykisra", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.3f, h * 0.6f), w * 0.09f, a, "aykisra0", 0, f * seg(p, 0.05f, 0.25f))
            qIcon("crown", Offset(w * 0.72f, h * 0.42f), w * 0.1f, Qn.Gold, f * seg(p, 0.3f, 0.4f), a.t)
            val tear = seg(p, 0.55f, 0.75f)
            for (s in listOf(-1f, 1f)) drawRect(Qn.Parch, Offset(w * 0.72f - w * 0.05f + (if (s > 0) w * 0.05f else 0f) + s * tear * w * 0.04f, h * 0.6f + tear * h * 0.05f * (s + 1f)), Size(w * 0.05f, h * 0.1f), alpha = f * seg(p, 0.35f, 0.45f))
            tagAt(a.tag("aykisra0", 0, 1), Offset(w * 0.72f, h * 0.84f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val go = seg(p, 0.35f, 0.85f)
            for (k in 0 until 2) figure(Offset(mix(w * 0.75f, w * 0.35f, go) + k * w * 0.1f, h * 0.88f), h * 0.15f, Dim145, f, walk = a.t * 3f)
            tagAt(a.tag("aykisra1", 0, 0), Offset(w * 0.75f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aykisra1", 0, 1), Offset(w * 0.4f, h * 0.56f), f * seg(p, 0.35f, 0.5f))
        },
        { p, f ->
            veil131(f)
            moon12(Offset(w * 0.78f, h * 0.22f), w * 0.05f, f)
            val fall = seg(p, 0.15f, 0.45f)
            qIcon("crown", Offset(w * 0.5f, mix(h * 0.4f, h * 0.8f, fall)), w * 0.1f, Qn.Gold, f * (1f - fall * 0.6f), a.t)
            qIcon("hourglass", Offset(w * 0.2f, h * 0.6f), w * 0.1f, Qn.Parch, f * seg(p, 0.55f, 0.65f), a.t)
            tagAt(a.tag("aykisra2", 0, 0), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("aykisra2", 0, 1), Offset(w * 0.2f, h * 0.4f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            mosque12(Offset(w * 0.5f, h * 0.86f), w * 0.34f, Qn.Parch, Qn.Jade, f * seg(p, 0.1f, 0.25f))
            for (k in 0 until 5) figure(Offset(w * (0.12f + 0.06f * k), h * 0.9f), h * 0.1f, Qn.Person, f * seg(p, 0.15f + 0.04f * k, 0.25f + 0.04f * k))
            plain97(Offset(w * 0.8f, h * 0.5f), w * 0.08f, a, "aykisra3", 1, f * seg(p, 0.5f, 0.7f))
            tagAt(a.tag("aykisra3", 0, 0), Offset(w * 0.3f, h * 0.36f), f * seg(p, 0.15f, 0.3f), ink = ArtInk.Jade)
        },
    )
}
