package app.usulcards.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/*
 * Wave 176 (2026-11-30): «عيادة الملحدين» of Dr Haitham Talaat, part 6: proofs of prophethood from authentic hadith.
 * Rows read right to left. Codex: the Prophet ﷺ only as his named light; Jibril only as a cool light; companions and
 * the Mothers are roundels (Abu Bakr k=0, Umar k=1, Uthman k=2, Ali and the Mothers k=3, others plain); women are
 * covered silhouettes; the fallen at Badr are only marks on the ground.
 */

// ═════════════ ay-ghutha ═════════════
internal fun DrawScope.ayghuthaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayghutha", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            drawOval(Qn.Parch, Offset(w * 0.38f, h * 0.66f), Size(w * 0.24f, h * 0.08f), alpha = f)
            for (k in 0 until 6) {
                val an = k * 1.047f
                val r = mix(0.45f, 0.2f, seg(p, 0.2f, 0.7f))
                drawCircle(Dim145, w * 0.02f, Offset(w * 0.5f + kotlin.math.cos(an) * w * r, h * 0.66f + kotlin.math.sin(an) * h * r * 0.6f), alpha = f * seg(p, 0.15f, 0.25f))
            }
            tagAt(a.tag("ayghutha0", 0, 0), Offset(w * 0.75f, h * 0.24f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayghutha0", 0, 1), Offset(w * 0.3f, h * 0.24f), f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("ayghutha0", 0, 2), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 14) {
                val x = w * (0.08f + 0.065f * k)
                drawCircle(Color(0xFFD8D2C0), w * 0.018f, Offset(x + kotlin.math.sin(a.t * 2f + k) * w * 0.01f, h * (0.62f + 0.03f * (k % 3))), alpha = f * seg(p, 0.3f, 0.5f) * 0.7f)
            }
            for (k in 0 until 6) drawLine(Color(0xFF3E6A8A), Offset(0f, h * (0.68f + 0.04f * k)), Offset(w, h * (0.68f + 0.04f * k)), w * 0.01f, alpha = f * 0.6f)
            tagAt(a.tag("ayghutha1", 0, 0), Offset(w * 0.72f, h * 0.3f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayghutha1", 0, 1), Offset(w * 0.3f, h * 0.44f), f * seg(p, 0.4f, 0.55f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            moodFigure153(Offset(w * 0.5f, h * 0.88f), h * 0.18f, 2, f)
            tagAt(a.tag("ayghutha2", 0, 0), Offset(w * 0.78f, h * 0.4f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayghutha2", 0, 1), Offset(w * 0.5f, h * 0.26f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Ember)
            tagAt(a.tag("ayghutha2", 0, 2), Offset(w * 0.22f, h * 0.4f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val blow = seg(p, 0.4f, 0.9f)
            for (k in 0 until 10) drawCircle(Color(0xFFD8D2C0), w * 0.015f, Offset(w * (0.6f + 0.03f * k) - blow * w * (0.3f + 0.04f * k), h * (0.66f - 0.02f * (k % 3)) - blow * h * 0.15f), alpha = f * (1f - blow * 0.5f))
            for (k in 0 until 3) drawLine(Qn.Parch, Offset(w * 0.9f, h * (0.3f + 0.06f * k)), Offset(w * 0.6f, h * (0.3f + 0.06f * k)), w * 0.004f, alpha = f * seg(p, 0.35f, 0.45f) * 0.6f)
            tagAt(a.tag("ayghutha3", 0, 0), Offset(w * 0.68f, h * 0.84f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayghutha3", 0, 1), Offset(w * 0.75f, h * 0.2f), f * seg(p, 0.4f, 0.55f))
        },
    )
}

// ═════════════ ay-tatawul ═════════════
internal fun DrawScope.aytatawulScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aytatawul", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            angel98(Offset(w * 0.72f, h * 0.5f), w * 0.08f, f * seg(p, 0.05f, 0.2f))
            val light = Offset(w * 0.3f, h * 0.55f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            qIcon("hourglass", Offset(w * 0.5f, h * 0.78f), w * 0.1f, Qn.Parch, f * seg(p, 0.3f, 0.4f), a.t)
            tagAt(a.tag("aytatawul0", 0, 0), Offset(w * 0.5f, h * 0.92f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 4) figure(Offset(w * (0.62f + 0.08f * k), h * 0.88f), h * 0.13f, Qn.Person, f)
            val rise = seg(p, 0.55f, 0.85f)
            for (k in 0 until 3) drawRect(Color(0xFF6A7488), Offset(w * (0.12f + 0.12f * k), h * 0.88f - h * (0.2f + 0.15f * k) * rise), Size(w * 0.08f, h * (0.2f + 0.15f * k) * rise), alpha = f)
            tagAt(a.tag("aytatawul1", 0, 0), Offset(w * 0.72f, h * 0.52f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aytatawul1", 0, 1), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.25f, 0.4f))
            tagAt(a.tag("aytatawul1", 0, 2), Offset(w * 0.3f, h * 0.2f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF7A6A4A), Offset(0f, h * 0.84f), Size(w, h * 0.16f), alpha = f * 0.6f)
            val c = Offset(w * 0.42f, h * 0.84f)
            val rise = seg(p, 0.3f, 0.7f)
            drawRect(Color(0xFF8A94A8), Offset(c.x - w * 0.04f, c.y - h * 0.6f * rise), Size(w * 0.08f, h * 0.6f * rise), alpha = f)
            drawLine(Color(0xFF8A94A8), Offset(c.x, c.y - h * 0.6f * rise), Offset(c.x, c.y - h * 0.68f * rise), w * 0.006f, alpha = f)
            tagAt(a.tag("aytatawul2", 0, 0), Offset(w * 0.75f, h * 0.7f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aytatawul2", 0, 1), Offset(w * 0.72f, h * 0.3f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 2) {
                val x = w * (0.75f - 0.15f * k)
                val path = androidx.compose.ui.graphics.Path().apply { moveTo(x - w * 0.07f, h * 0.84f); lineTo(x, h * 0.72f); lineTo(x + w * 0.07f, h * 0.84f); close() }
                drawPath(path, Qn.Parch, alpha = f * 0.8f)
            }
            drawRect(Color(0xFF8A94A8), Offset(w * 0.22f, h * 0.84f - h * 0.5f * seg(p, 0.45f, 0.75f)), Size(w * 0.08f, h * 0.5f * seg(p, 0.45f, 0.75f)), alpha = f)
            tagAt(a.tag("aytatawul3", 0, 0), Offset(w * 0.68f, h * 0.6f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aytatawul3", 0, 1), Offset(w * 0.26f, h * 0.24f), f * seg(p, 0.55f, 0.7f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ay-bahr ═════════════
internal fun DrawScope.aybahrScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun sea(alpha: Float) {
        for (k in 0 until 5) drawLine(Color(0xFF3E6A8A), Offset(0f, h * (0.76f + 0.05f * k) + kotlin.math.sin(a.t + k) * h * 0.006f), Offset(w, h * (0.76f + 0.05f * k) - kotlin.math.sin(a.t + k) * h * 0.006f), w * 0.012f, alpha = alpha * 0.7f)
    }
    fun ship(c: Offset, s: Float, alpha: Float) {
        val hull = androidx.compose.ui.graphics.Path().apply { moveTo(c.x - s, c.y); lineTo(c.x + s, c.y); lineTo(c.x + s * 0.7f, c.y + s * 0.3f); lineTo(c.x - s * 0.7f, c.y + s * 0.3f); close() }
        drawPath(hull, Color(0xFF8A6A4A), alpha = alpha)
        drawLine(Qn.Parch, c, c + Offset(0f, -s * 1.1f), s * 0.05f, alpha = alpha)
        val sail = androidx.compose.ui.graphics.Path().apply { moveTo(c.x, c.y - s * 1.05f); lineTo(c.x + s * 0.6f, c.y - s * 0.2f); lineTo(c.x, c.y - s * 0.2f); close() }
        drawPath(sail, Qn.Parch, alpha = alpha * 0.9f)
    }
    film98(a, "aybahr", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            plain97(Offset(w * 0.72f, h * 0.5f), w * 0.09f, a, "aybahr0", 0, f * seg(p, 0.05f, 0.25f))
            sea(f * seg(p, 0.45f, 0.6f))
            tagAt(a.tag("aybahr0", 0, 1), Offset(w * 0.3f, h * 0.6f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            sea(f)
            ship(Offset(mix(w * 0.8f, w * 0.45f, seg(p, 0.1f, 0.8f)), h * 0.76f), w * 0.12f, f)
            tagAt(a.tag("aybahr1", 0, 0), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF7A6A4A), Offset(w * 0.5f, h * 0.76f), Size(w * 0.5f, h * 0.24f), alpha = f * 0.8f)
            for (k in 0 until 3) drawLine(Color(0xFF3E6A8A), Offset(0f, h * (0.8f + 0.05f * k)), Offset(w * 0.5f, h * (0.8f + 0.05f * k)), w * 0.012f, alpha = f * seg(p, 0.45f, 0.55f) * 0.7f)
            tagAt(a.tag("aybahr2", 0, 0), Offset(w * 0.75f, h * 0.6f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aybahr2", 0, 1), Offset(w * 0.25f, h * 0.6f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            sea(f)
            ship(Offset(w * 0.6f, h * 0.76f), w * 0.1f, f)
            drawOval(Color(0xFF7A6A4A), Offset(w * 0.08f, h * 0.72f), Size(w * 0.25f, h * 0.08f), alpha = f)
            close97(Offset(w * 0.8f, h * 0.4f), w * 0.08f, a, "aybahr3", 1, 2, f * seg(p, 0.45f, 0.65f))
            tagAt(a.tag("aybahr3", 0, 0), Offset(w * 0.2f, h * 0.58f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
        },
    )
}

// ═════════════ ay-hira ═════════════
internal fun DrawScope.ayhiraScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    fun mountain(alpha: Float, shake: Float) {
        val dx = kotlin.math.sin(a.t * 40f) * w * 0.004f * shake
        val path = androidx.compose.ui.graphics.Path().apply { moveTo(w * 0.05f + dx, h * 0.92f); lineTo(w * 0.5f + dx, h * 0.5f); lineTo(w * 0.95f + dx, h * 0.92f); close() }
        drawPath(path, Color(0xFF4A3E3A), alpha = alpha)
    }
    film98(a, "ayhira", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            mountain(f, seg(p, 0.75f, 0.85f) * (1f - seg(p, 0.9f, 1f)))
            val light = Offset(w * 0.5f, h * 0.28f)
            sirajMunir(light, w * 0.01f, f, a.t, nameAt = light + Offset(0f, -h * 0.1f))
            val xs = listOf(0.85f, 0.69f, 0.53f, 0.37f, 0.21f, 0.05f)
            for (k in 0 until 6) {
                val c = Offset(w * (xs[k] + 0.05f), h * (if (k % 2 == 0) 0.62f else 0.76f))
                val g = f * seg(p, 0.08f + 0.1f * k, 0.18f + 0.1f * k)
                if (k < 4) close97(c, w * 0.065f, a, "ayhira0", k, k, g) else plain97(c, w * 0.06f, a, "ayhira0", k, g)
            }
        },
        { p, f ->
            veil131(f)
            mountain(f, 0f)
            val light = Offset(w * 0.5f, h * 0.42f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.1f))
            tagAt(a.tag("ayhira1", 0, 0), Offset(w * 0.5f, h * 0.18f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("ayhira1", 0, 1), Offset(w * 0.75f, h * 0.66f), f * seg(p, 0.35f, 0.45f))
            tagAt(a.tag("ayhira1", 0, 2), Offset(w * 0.5f, h * 0.76f), f * seg(p, 0.45f, 0.55f))
            tagAt(a.tag("ayhira1", 0, 3), Offset(w * 0.25f, h * 0.66f), f * seg(p, 0.55f, 0.65f))
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) {
                val x = w * (0.78f - 0.28f * k)
                softGlow(Offset(x, h * 0.62f), w * 0.07f, Qn.GoldLight, f * seg(p, 0.1f + 0.25f * k, 0.25f + 0.25f * k) * 0.6f)
                tagAt(a.tag("ayhira2", 0, k), Offset(x, h * 0.44f), f * seg(p, 0.1f + 0.25f * k, 0.25f + 0.25f * k), ink = ArtInk.Gold)
            }
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.72f, h * 0.6f), w * 0.09f, a, "ayhira0", 3, 3, f)
            tagAt(a.tag("ayhira3", 0, 0), Offset(w * 0.68f, h * 0.3f), f * seg(p, 0.1f, 0.25f), ink = ArtInk.Gold)
            tagAt(a.tag("ayhira3", 0, 1), Offset(w * 0.28f, h * 0.6f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ay-fatima ═════════════
internal fun DrawScope.ayfatimaScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "ayfatima", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.75f, h * 0.45f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            plain97(Offset(w * 0.35f, h * 0.55f), w * 0.09f, a, "ayfatima0", 0, f * seg(p, 0.05f, 0.25f))
            mood153(Offset(w * 0.35f, h * 0.55f), w * 0.12f, 0, f * seg(p, 0.4f, 0.5f) * (1f - seg(p, 0.6f, 0.7f)))
            mood153(Offset(w * 0.35f, h * 0.55f), w * 0.12f, 1, f * seg(p, 0.65f, 0.75f))
            tagAt(a.tag("ayfatima0", 0, 1), Offset(w * 0.5f, h * 0.78f), f * seg(p, 0.4f, 0.55f) * (1f - seg(p, 0.6f, 0.7f)))
            tagAt(a.tag("ayfatima0", 0, 2), Offset(w * 0.5f, h * 0.78f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            angel98(Offset(w * 0.72f, h * 0.45f), w * 0.08f, f * seg(p, 0.05f, 0.2f))
            qIcon("book", Offset(w * 0.5f, h * 0.66f), w * 0.12f, Qn.Gold, f * seg(p, 0.25f, 0.35f), a.t)
            qIcon("hourglass", Offset(w * 0.25f, h * 0.6f), w * 0.1f, Qn.Parch, f * seg(p, 0.6f, 0.7f), a.t)
            tagAt(a.tag("ayfatima1", 0, 0), Offset(w * 0.72f, h * 0.24f), f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("ayfatima1", 0, 1), Offset(w * 0.5f, h * 0.84f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Gold)
            tagAt(a.tag("ayfatima1", 0, 2), Offset(w * 0.25f, h * 0.38f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.72f, h * 0.4f)
            sirajMunir(light, w * 0.01f, f * (1f - seg(p, 0.3f, 0.6f) * 0.5f), a.t, nameAt = light + Offset(0f, -h * 0.1f))
            plain97(Offset(w * 0.4f, h * 0.55f), w * 0.08f, a, "ayfatima0", 0, f)
            drawLine(Qn.Gold, Offset(w * 0.47f, h * 0.53f), Offset(w * 0.66f, h * 0.42f), w * 0.004f, alpha = f * seg(p, 0.3f, 0.5f) * 0.7f)
            tagAt(a.tag("ayfatima2", 0, 0), Offset(w * 0.5f, h * 0.8f), f * seg(p, 0.2f, 0.35f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            close97(Offset(w * 0.3f, h * 0.55f), w * 0.09f, a, "ayfatima3", 1, 3, f * seg(p, 0.45f, 0.65f))
            qIcon("hands", Offset(w * 0.72f, h * 0.6f), w * 0.14f, Qn.Gold, f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("ayfatima3", 0, 0), Offset(w * 0.72f, h * 0.36f), f * seg(p, 0.05f, 0.2f))
        },
    )
}

// ═════════════ ay-najashi ═════════════
internal fun DrawScope.aynajashiScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aynajashi", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.75f, h * 0.5f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            qIcon("crown", Offset(w * 0.25f, h * 0.6f), w * 0.09f, Qn.Gold, f * seg(p, 0.15f, 0.25f) * (1f - seg(p, 0.6f, 0.75f) * 0.6f), a.t)
            tagAt(a.tag("aynajashi0", 0, 0), Offset(w * 0.25f, h * 0.42f), f * seg(p, 0.1f, 0.25f))
            tagAt(a.tag("aynajashi0", 0, 1), Offset(w * 0.25f, h * 0.8f), f * seg(p, 0.3f, 0.45f))
            tagAt(a.tag("aynajashi0", 0, 2), Offset(w * 0.6f, h * 0.24f), f * seg(p, 0.6f, 0.75f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val go = seg(p, 0.1f, 0.9f)
            figure(Offset(mix(w * 0.15f, w * 0.85f, go), h * 0.88f), h * 0.15f, Dim145, f, walk = a.t * 2f)
            qIcon("hourglass", Offset(w * 0.5f, h * 0.45f), w * 0.1f, Qn.Parch, f * seg(p, 0.3f, 0.4f), a.t)
            tagAt(a.tag("aynajashi1", 0, 0), Offset(w * 0.7f, h * 0.66f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aynajashi1", 0, 1), Offset(w * 0.5f, h * 0.26f), f * seg(p, 0.35f, 0.5f), ink = ArtInk.Ember)
        },
        { p, f ->
            veil131(f)
            qIcon("mat", Offset(w * 0.5f, h * 0.9f), w * 0.75f, Qn.Jade, f * 0.6f, a.t)
            for (k in 0 until 6) figure(Offset(w * (0.82f - 0.12f * k), h * 0.88f), h * 0.14f, Qn.Person, f * seg(p, 0.1f + 0.04f * k, 0.2f + 0.04f * k))
            tagAt(a.tag("aynajashi2", 0, 0), Offset(w * 0.72f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Jade)
            tagAt(a.tag("aynajashi2", 0, 1), Offset(w * 0.32f, h * 0.4f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF7A6A4A), Offset(w * 0.55f, h * 0.76f), Size(w * 0.45f, h * 0.24f), alpha = f * 0.8f)
            for (k in 0 until 4) drawLine(Color(0xFF3E6A8A), Offset(0f, h * (0.78f + 0.05f * k)), Offset(w * 0.55f, h * (0.78f + 0.05f * k)), w * 0.012f, alpha = f * 0.7f)
            tagAt(a.tag("aynajashi3", 0, 0), Offset(w * 0.5f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aynajashi3", 0, 1), Offset(w * 0.5f, h * 0.3f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Ember)
        },
    )
}

// ═════════════ ay-masari ═════════════
internal fun DrawScope.aymasariScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    val marks = listOf(Offset(0.78f, 0.82f), Offset(0.6f, 0.86f), Offset(0.42f, 0.8f), Offset(0.25f, 0.87f))
    film98(a, "aymasari", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF7A6A4A), Offset(0f, h * 0.74f), Size(w, h * 0.26f), alpha = f * 0.7f)
            val light = Offset(w * 0.75f, h * 0.45f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            tagAt(a.tag("aymasari0", 0, 0), Offset(w * 0.3f, h * 0.4f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Gold)
            tagAt(a.tag("aymasari0", 0, 1), Offset(w * 0.4f, h * 0.62f), f * seg(p, 0.45f, 0.6f))
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF7A6A4A), Offset(0f, h * 0.74f), Size(w, h * 0.26f), alpha = f * 0.7f)
            for ((k, m) in marks.withIndex()) {
                val on = seg(p, 0.15f + 0.15f * k, 0.25f + 0.15f * k)
                drawCircle(Qn.Rose, w * 0.02f, Offset(w * m.x, h * m.y), alpha = f * on, style = Stroke(w * 0.005f))
            }
            tagAt(a.tag("aymasari1", 0, 0), Offset(w * 0.72f, h * 0.5f), f * seg(p, 0.05f, 0.2f), ink = ArtInk.Ember)
            tagAt(a.tag("aymasari1", 0, 1), Offset(w * 0.35f, h * 0.5f), f * seg(p, 0.4f, 0.55f))
        },
        { p, f ->
            veil131(f)
            drawRect(Color(0xFF7A6A4A), Offset(0f, h * 0.74f), Size(w, h * 0.26f), alpha = f * 0.7f)
            for (m in marks) {
                drawCircle(Qn.Rose, w * 0.02f, Offset(w * m.x, h * m.y), alpha = f, style = Stroke(w * 0.005f))
                drawLine(Dim145, Offset(w * m.x - w * 0.03f, h * m.y), Offset(w * m.x + w * 0.03f, h * m.y), w * 0.01f, alpha = f * seg(p, 0.35f, 0.5f))
            }
            plain97(Offset(w * 0.75f, h * 0.42f), w * 0.08f, a, "aymasari2", 0, f * seg(p, 0.05f, 0.25f))
            tagAt(a.tag("aymasari2", 0, 1), Offset(w * 0.35f, h * 0.42f), f * seg(p, 0.45f, 0.6f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            for (k in 0 until 3) figure(Offset(w * (0.78f - 0.07f * k), h * 0.88f), h * 0.14f, Qn.Person, f)
            for (k in 0 until 8) figure(Offset(w * (0.45f - 0.05f * k), h * 0.88f), h * 0.14f, Dim145, f * seg(p, 0.2f, 0.4f))
            tagAt(a.tag("aymasari3", 0, 0), Offset(w * 0.72f, h * 0.5f), f * seg(p, 0.05f, 0.2f))
        },
    )
}

// ═════════════ ay-sayyid ═════════════
internal fun DrawScope.aysayyidScene(a: ArtCtx) {
    val w = size.width
    val h = size.height
    film98(a, "aysayyid", List(4) { Shot(Offset(w * 0.5f, h * 0.55f), 1f) },
        { night131(a) },
        { p, f ->
            veil131(f)
            val light = Offset(w * 0.75f, h * 0.4f)
            sirajMunir(light, w * 0.012f, f, a.t, nameAt = light + Offset(0f, -h * 0.12f))
            plain97(Offset(w * 0.45f, h * 0.66f), w * 0.07f, a, "aysayyid0", 0, f * seg(p, 0.05f, 0.25f))
            tagAt(a.tag("aysayyid0", 0, 1), Offset(w * 0.45f, h * 0.46f), f * seg(p, 0.3f, 0.45f), ink = ArtInk.Gold)
            for (s in listOf(0.2f, 0.32f)) figure(Offset(w * s, h * 0.9f), h * 0.12f, Dim145, f * seg(p, 0.55f, 0.65f))
            tagAt(a.tag("aysayyid0", 0, 2), Offset(w * 0.26f, h * 0.62f), f * seg(p, 0.55f, 0.7f))
        },
        { p, f ->
            veil131(f)
            val join = seg(p, 0.35f, 0.75f)
            for (k in 0 until 3) {
                figure(Offset(mix(w * (0.9f - 0.06f * k), w * (0.64f - 0.06f * k), join), h * 0.88f), h * 0.14f, Qn.Person, f)
                figure(Offset(mix(w * (0.1f + 0.06f * k), w * (0.36f + 0.06f * k), join), h * 0.88f), h * 0.14f, Qn.Person, f)
            }
            plain97(Offset(w * 0.5f, h * 0.48f), w * 0.08f, a, "aysayyid1", 0, f * seg(p, 0.05f, 0.25f))
            tagAt(a.tag("aysayyid1", 0, 1), Offset(w * 0.5f, h * 0.24f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Jade)
        },
        { p, f ->
            veil131(f)
            qIcon("child", Offset(w * 0.72f, h * 0.66f), w * 0.1f, Qn.Parch, f, a.t)
            revelation153(Offset(w * 0.3f, h * 0.66f), f * seg(p, 0.45f, 0.6f), a.t)
            tagAt(a.tag("aysayyid2", 0, 0), Offset(w * 0.72f, h * 0.42f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aysayyid2", 0, 1), Offset(w * 0.3f, h * 0.42f), f * seg(p, 0.5f, 0.65f), ink = ArtInk.Gold)
        },
        { p, f ->
            veil131(f)
            val fall = seg(p, 0.2f, 0.5f)
            qIcon("crown", Offset(w * 0.75f, mix(h * 0.5f, h * 0.8f, fall)), w * 0.09f, Qn.Gold, f * (1f - fall * 0.5f), a.t)
            qIcon("crown", Offset(w * 0.45f, mix(h * 0.5f, h * 0.8f, seg(p, 0.4f, 0.7f))), w * 0.09f, Qn.Gold, f * (1f - seg(p, 0.4f, 0.7f) * 0.5f), a.t)
            qIcon("coin", Offset(w * 0.18f, h * 0.66f), w * 0.07f, Qn.Gold, f * seg(p, 0.65f, 0.75f), a.t)
            tagAt(a.tag("aysayyid3", 0, 0), Offset(w * 0.75f, h * 0.32f), f * seg(p, 0.05f, 0.2f))
            tagAt(a.tag("aysayyid3", 0, 1), Offset(w * 0.45f, h * 0.32f), f * seg(p, 0.35f, 0.5f))
            tagAt(a.tag("aysayyid3", 0, 2), Offset(w * 0.18f, h * 0.46f), f * seg(p, 0.65f, 0.8f), ink = ArtInk.Gold)
        },
    )
}
