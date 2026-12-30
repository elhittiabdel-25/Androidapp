package app.usulcards.ui

import androidx.compose.ui.graphics.drawscope.DrawScope
import kotlin.math.sin

/* Wave 213 (2026-12-30): «يوسف» and «موسى وهارون». Four beats a card; tags in the //@ lines (tools/scenes/tales.py). */

//@ pr-ys-ruya : كوكبا|يوسف ; يعقوب|ألا يقصها ; الإخوة|يحب يوسف وأخاه ; اقتلوه|في قعر بئر
internal fun DrawScope.prysruyaScene(a: ArtCtx) = tale(a, "prysruya", Land.Night, 0.86f,
    { nabi(1, 0.5f, 0.72f, r = 0.022f); sun(0.24f, 0.24f, 0.05f, 0.08f); moon(0.76f, 0.24f, 0.04f, 0.14f); for (i in 0..10) star(0.1f + 0.08f * i, lerp(0.36f, 0.58f, go(0.55f, 0.95f)) + 0.08f * (((i - 5) * (i - 5)) / -25f), 0.014f, 0.25f + 0.03f * i); tag(0, 0.5f, 0.12f, 0.4f, gold = true) },
    { nabi(0, 0.7f, 0.54f, r = 0.03f); light(0.44f, 0.66f, r = 0.018f); voice(0.6f, 0.52f, 0.1f, at = 0.3f); icon("lock", 0.44f, 0.4f, 0.09f, at = 0.6f); tag(1, 0.44f, 0.22f, 0.62f, gold = true) },
    { place(Land.Dusk, 0.84f); men(10, 0.06f, 0.56f, 0.92f, 0.17f, c = 0xFF3E3A52); fire(0.3f, 0.5f, 0.05f, 0.4f, c = 0xFFD8503A); tag(0, 0.3f, 0.3f, 0.1f); light(0.8f, 0.56f, r = 0.028f); light(0.88f, 0.68f, r = 0.017f); light(0.74f, 0.7f, r = 0.015f); tag(1, 0.76f, 0.3f, 0.55f) },
    { place(Land.Dusk, 0.84f); men(9, 0.04f, 0.5f, 0.92f, 0.17f, c = 0xFF3E3A52, arms = 0.5f); sword(0.2f, 0.4f, 0.12f, 30f, 0.08f, out(0.5f)); tag(0, 0.2f, 0.2f, 0.1f, k = out(0.5f)); well(0.78f, 0.94f, 0.26f, 0.45f); way(0.52f, 0.7f, 0.76f, 0.74f, 0.5f, 0.8f); tag(1, 0.78f, 0.42f, 0.6f, gold = true) })

//@ pr-ys-jubb : يأكله الذئب ; في البئر|أوحى الله إليه ; قميصه|دم كذب ; صبرا جميلا|يعقوب
internal fun DrawScope.prysjubbScene(a: ArtCtx) = tale(a, "prysjubb", Land.Day, 0.84f,
    { light(0.84f, 0.52f, r = 0.028f); men(9, 0.3f, 0.66f, 0.92f, 0.16f, c = 0xFF3E3A52); light(lerp(0.72f, 0.24f, go(0.2f, 0.9f)), 0.72f, r = 0.017f); for (i in 0..2) tree(0.04f + 0.08f * i, 0.9f, 0.18f); glow(0.12f, 0.8f, 0.06f, 0xFFFF6A4A, 0.6f, 0.6f); tag(0, 0.24f, 0.3f, 0.5f) },
    { place(Land.Cave, 0.9f); for (s in listOf(-1, 1)) for (i in 0..6) stones(0.5f + 0.2f * s, 0.18f + 0.12f * i, 1, 0.09f, c = 0xFF6A5A54); glow(0.5f, 0.02f, 0.14f, 0xFFB8D8F0, 0.8f); light(0.5f, lerp(0.1f, 0.76f, go(0f, 0.35f)), r = 0.022f); river(0.88f, 0.12f); beam(0.5f, 0.7f, 0.45f); tag(0, 0.2f, 0.5f, 0.12f); tag(1, 0.8f, 0.4f, 0.55f, gold = true) },
    { place(Land.Night, 0.84f); light(0.86f, 0.56f, r = 0.026f); men(9, 0.04f, 0.5f, 0.92f, 0.17f, c = 0xFF2E2A44); for (i in 0..3) icon("drop", 0.12f + 0.1f * i, lerp(0.56f, 0.68f, fract(t * 0.5f + 0.25f * i)), 0.022f); shirt(0.68f, 0.5f, 0.2f, 0.4f, blood = 1f); tag(0, 0.68f, 0.2f, 0.45f); tag(1, 0.68f, 0.8f, 0.65f, gold = true) },
    { place(Land.Night, 0.84f); shirt(0.22f, 0.6f, 0.18f, blood = 1f); no(0.22f, 0.34f, 0.04f, 0.15f); nabi(1, 0.6f, 0.56f, r = 0.03f); dua(0.6f, 0.38f, 0.1f, 0.6f); tag(0, 0.6f, 0.18f, 0.5f, gold = true) })

//@ pr-ys-bab : بدراهم معدودة|رجل من مصر|يوسف ; وأغلقت الأبواب|معاذ الله ; فانشق|زوجها ; من الخلف|الكاذبة
internal fun DrawScope.prysbabScene(a: ArtCtx) = tale(a, "prysbab", Land.Hall, 0.86f,
    { coins(0.42f, 0.86f, 3, 0.022f, 0.08f); coins(0.5f, 0.86f, 2, 0.022f, 0.14f); tag(0, 0.46f, 0.6f, 0.12f); man(0.2f, 0.94f, 0.26f, 0.35f, 0xFF3E5A6A); tag(1, 0.2f, 0.2f, 0.4f); nabi(2, 0.78f, 0.54f, r = 0.026f); way(0.72f, 0.7f, 0.32f, 0.76f, 0.5f, 0.9f) },
    { for (i in 0..3) door(0.14f + 0.19f * i, 0.88f, 0.12f, lerp(0.8f, 0f, go(0.12f + 0.07f * i, 0.24f + 0.07f * i))); for (i in 0..3) icon("lock", 0.14f + 0.19f * i, 0.4f, 0.045f, at = 0.24f + 0.07f * i); woman(0.24f, 0.96f, 0.2f, c = 0xFF8A3A5A); light(lerp(0.42f, 0.82f, go(0.6f, 1f)), 0.66f, r = 0.024f); tag(0, 0.34f, 0.2f, 0.18f); tag(1, 0.72f, 0.2f, 0.62f, gold = true) },
    { door(0.84f, 0.9f, 0.17f, go(0.55f, 0.75f)); light(0.68f, 0.62f, r = 0.024f); woman(0.22f, 0.94f, 0.22f, c = 0xFF8A3A5A); shirt(0.46f, 0.6f, 0.2f, 0.05f, torn = go(0.15f, 0.4f)); tag(0, 0.46f, 0.26f, 0.25f, gold = true); man(0.86f, 0.92f, 0.21f, 0.65f, 0xFF3E5A6A); tag(1, 0.84f, 0.22f, 0.7f) },
    { shirt(0.5f, 0.54f, 0.3f, torn = 1f); ring(0.51f, 0.5f, 0.09f, at = 0.4f); tag(0, 0.5f, 0.88f, 0.45f, gold = true); woman(0.14f, 0.94f, 0.2f, c = 0xFF8A3A5A); tag(1, 0.18f, 0.34f, 0.55f); light(0.86f, 0.56f, r = 0.028f); yes(0.86f, 0.34f, 0.04f, 0.75f) })

//@ pr-ys-sijn : السجن أحب إليه|يوسف ; يعصر خمرا|خبزا ; الإله الواحد ; ويسقي الملك|بضع سنين
internal fun DrawScope.pryssijnScene(a: ArtCtx) = tale(a, "pryssijn", Land.Cave, 0.86f,
    { bars(0.5f, 0.16f, 0.62f, 0.66f, 0.45f); nabi(1, 0.5f, 0.5f, r = 0.028f); glow(0.5f, 0.5f, 0.24f, k = 0.5f); tag(0, 0.5f, 0.92f, 0.15f, gold = true) },
    { sit(0.26f, 0.92f, 0.22f, c = 0xFF5A5A6A, face = 1f); sit(0.74f, 0.92f, 0.22f, c = 0xFF6A5A4A); light(0.5f, 0.56f, r = 0.026f); cloud(0.26f, 0.36f, 0.09f, 0xFF4A4A6A, 0.15f); icon("cup", 0.26f, 0.35f, 0.08f, 0xFFB03A5A, 0.2f); tag(0, 0.26f, 0.14f, 0.22f); cloud(0.74f, 0.36f, 0.09f, 0xFF4A4A6A, 0.5f); for (i in 0..2) leaf(0.7f + 0.04f * i, 0.4f, 0.06f, 0f, 0.55f, 0xFFD9A760); for (i in 0..1) bird(0.7f + 0.08f * i, 0.3f, 0.05f, 0.62f, 0xFF14121A); tag(1, 0.74f, 0.14f, 0.55f) },
    { sit(0.2f, 0.92f, 0.22f, c = 0xFF5A5A6A, face = 1f); sit(0.8f, 0.92f, 0.22f, c = 0xFF6A5A4A); light(0.5f, 0.6f, r = 0.03f); voice(0.4f, 0.58f, 0.1f, at = 0.05f); voice(0.6f, 0.58f, 0.1f, 1f, 0.05f); for (i in 0..5) idol(0.14f + 0.05f * i, 0.4f, 0.04f, 0.3f + 0.03f * i, 0xFF8A8078, out(0.65f)); rays(0.5f, 0f, 0.5f, at = 0.62f); tag(0, 0.5f, 0.24f, 0.65f, gold = true) },
    { bars(0.7f, 0.2f, 0.44f, 0.62f, 1f); light(0.7f, 0.56f, r = 0.026f); man(lerp(0.44f, 0.16f, go(0.1f, 0.5f)), 0.92f, 0.2f, c = 0xFF5A5A6A); icon("cup", 0.16f, 0.4f, 0.06f, 0xFFB03A5A, 0.4f); tag(0, 0.2f, 0.24f, 0.3f); for (i in 0..6) moon(0.5f + 0.065f * i, 0.1f, 0.013f, 0.6f + 0.04f * i); tag(1, 0.7f, 0.92f, 0.65f) })

//@ pr-ys-malik : بقرات سمينة|سنبلات ; يوسف في السجن ; خصب|سبع شداد|يغاث ; من الصادقين|على خزائن الأرض
internal fun DrawScope.prysmalikScene(a: ArtCtx) = tale(a, "prysmalik", Land.Dusk, 0.86f,
    { for (i in 0..6) cow(0.1f + 0.135f * i, 0.56f, 0.12f, 0.02f * i, 0xFF9A5A34, out(0.45f + 0.05f * i)); for (i in 0..6) cow(0.1f + 0.135f * i, 0.56f, 0.085f, 0.4f + 0.05f * i, 0xFF8A8078); tag(0, 0.5f, 0.2f, 0.12f); for (i in 0..6) icon("wheat", 0.1f + 0.135f * i, 0.8f, 0.09f, at = 0.6f + 0.02f * i, k = if (i % 2 == 0) 1f else 0.5f); tag(1, 0.5f, 0.95f, 0.66f) },
    { place(Land.Hall, 0.86f); seat(0.22f, 0.92f, 0.22f); men(4, 0.34f, 0.56f, 0.94f, 0.17f, c = 0xFF4A5A5E); for (i in 0..3) tagq(0.36f + 0.065f * i, 0.42f, 0.05f + 0.05f * i); way(0.6f, 0.6f, 0.84f, 0.5f, 0.45f, 0.75f); bars(0.84f, 0.3f, 0.24f, 0.4f, 1f, 0.5f); light(0.84f, 0.52f, 0.55f, 0.02f); tag(0, 0.76f, 0.2f, 0.6f, gold = true) },
    { place(Land.Day, 0.82f); for (i in 0..6) icon("wheat", 0.93f - 0.054f * i, 0.76f, 0.12f, at = 0.05f + 0.03f * i); tag(0, 0.77f, 0.4f, 0.1f, gold = true); for (i in 0..6) line(0.5f - 0.04f * i, 0.86f, 0.5f - 0.04f * i, 0.74f, 0.005f, 0xFF8A6A3A, 0.32f + 0.03f * i, 0.45f + 0.03f * i); dark(0.18f, 0.35f); tag(1, 0.4f, 0.4f, 0.4f); sack(0.6f, 0.94f, 0.09f, 0.6f); cloud(0.12f, 0.22f, 0.09f, at = 0.75f); rain(0.03f, 0.22f, 0.32f, 0.84f, 0.78f); tag(2, 0.13f, 0.52f, 0.8f, gold = true) },
    { place(Land.Hall, 0.86f); light(lerp(0.9f, 0.5f, go(0.1f, 0.7f)), lerp(0.7f, 0.44f, go(0.1f, 0.7f)), r = 0.03f); woman(0.14f, 0.94f, 0.19f, 0.05f, 0xFF8A3A5A); voice(0.24f, 0.6f, 0.08f, 1f, 0.2f); tag(0, 0.22f, 0.3f, 0.25f); for (i in 0..5) sack(0.34f + 0.07f * i, 0.95f, 0.09f, 0.6f + 0.04f * i); icon("key", 0.5f, 0.68f, 0.1f, at = 0.65f); tag(1, 0.6f, 0.2f, 0.68f, gold = true) })

//@ pr-ys-ikhwa : إخوة يوسف|فعرفهم ; إني أنا أخوك ; مكيال الملك|سارقون ; فأسرها في نفسه
internal fun DrawScope.prysikhwaScene(a: ArtCtx) = tale(a, "prysikhwa", Land.Hall, 0.86f,
    { men(10, lerp(-0.4f, 0.04f, go(0f, 0.5f)), lerp(0.1f, 0.56f, go(0f, 0.5f)), 0.94f, 0.18f, c = 0xFF5A4E42); sack(0.6f, 0.95f, 0.08f, 0.5f); tag(0, 0.3f, 0.3f, 0.2f); light(0.82f, 0.48f, r = 0.032f); way(0.76f, 0.48f, 0.5f, 0.62f, 0.55f, 0.8f); tag(1, 0.78f, 0.2f, 0.6f, gold = true) },
    { light(0.62f, 0.5f, r = 0.03f); light(lerp(0.2f, 0.52f, go(0.15f, 0.55f)), 0.6f, r = 0.018f); glow(0.56f, 0.54f, 0.22f, k = 0.8f, at = 0.5f); tag(0, 0.56f, 0.24f, 0.62f, gold = true) },
    { camel(0.64f, 0.94f, 0.3f, c = 0xFF9A7048); sack(0.66f, 0.62f, 0.13f, 0.02f); icon("cup", 0.66f, lerp(0.3f, 0.52f, go(0.1f, 0.4f)), 0.09f, 0xFFF0CE7A); tag(0, 0.66f, 0.16f, 0.15f, gold = true); man(0.12f, 0.94f, 0.2f, 0.5f, 0xFF7A3A2E, arms = 1f); voice(0.24f, 0.52f, 0.1f, 1f, 0.55f, 0xFFE8A0A0); tag(1, 0.24f, 0.3f, 0.6f) },
    { men(9, 0.04f, 0.48f, 0.94f, 0.18f, c = 0xFF5A4E42); light(0.72f, 0.5f, r = 0.03f); light(0.86f, 0.62f, r = 0.018f); voice(0.52f, 0.56f, 0.09f, 1f, 0.35f, 0xFFE8A0A0, out(0.6f)); icon("lock", 0.72f, 0.74f, 0.08f, at = 0.6f); tag(0, 0.7f, 0.22f, 0.65f, gold = true) })

//@ pr-ys-qamis : من الحزن|يعقوب ; ولا تيأسوا|إلى مصر ; أئنك لأنت يوسف ; قميصه|مبصرا
internal fun DrawScope.prysqamisScene(a: ArtCtx) = tale(a, "prysqamis", Land.Dusk, 0.86f,
    { dark(0.4f, 0.1f); nabi(1, 0.5f, 0.6f, r = 0.026f); for (i in 0..3) icon("drop", 0.44f + 0.04f * i, lerp(0.66f, 0.84f, fract(t * 0.35f + 0.25f * i)), 0.022f); dua(0.5f, 0.4f, 0.1f, 0.6f); tag(0, 0.5f, 0.2f, 0.3f) },
    { light(0.86f, 0.56f, r = 0.026f); voice(0.76f, 0.54f, 0.1f, at = 0.05f); tag(0, 0.74f, 0.26f, 0.2f, gold = true); men(9, lerp(0.5f, 0.12f, go(0.4f, 1f)), lerp(0.72f, 0.42f, go(0.4f, 1f)), 0.94f, 0.13f, c = 0xFF5A4E42); mount(0.06f, 0.88f, 0.2f, 0xFFC09A5A, 0.5f); mount(0.18f, 0.88f, 0.15f, 0xFFB08A4E, 0.5f); tag(1, 0.16f, 0.42f, 0.6f) },
    { place(Land.Hall, 0.86f); light(0.76f, 0.5f, r = 0.032f); voice(0.66f, 0.48f, 0.12f, at = 0.03f, k = out(0.45f)); men(10, 0.04f, 0.5f, 0.94f, 0.18f, c = 0xFF5A4E42, arms = go(0.5f, 0.65f)); glow(0.76f, 0.5f, 0.24f, k = 0.8f, at = 0.6f); tag(0, 0.46f, 0.22f, 0.65f, gold = true) },
    { shirt(lerp(0.12f, 0.56f, go(0.1f, 0.6f)), lerp(0.4f, 0.52f, go(0.1f, 0.6f)), 0.18f, 0.05f, k = out(0.72f)); tag(0, 0.3f, 0.2f, 0.25f); light(0.6f, 0.58f, r = 0.028f); glow(0.6f, 0.56f, 0.34f, 0xFFFFF2C8, 1f, 0.65f); icon("eye", 0.6f, 0.36f, 0.12f, at = 0.72f); tag(1, 0.6f, 0.16f, 0.75f, gold = true) })

//@ pr-ys-sujud : في البئر|عزيز مصر ; لا تثريب عليكم|بالمغفرة ; أبويه|سجدا ; تأويل رؤياي
internal fun DrawScope.pryssujudScene(a: ArtCtx) = tale(a, "pryssujud", Land.Hall, 0.86f,
    { men(10, 0.04f, 0.46f, 0.94f, 0.17f, c = 0xFF5A4E42); seat(0.76f, 0.92f, 0.26f); light(0.76f, 0.48f, r = 0.032f); well(0.3f, 0.52f, 0.12f, 0.1f, out(0.5f)); tag(0, 0.3f, 0.26f, 0.12f, k = out(0.5f)); tag(1, 0.74f, 0.2f, 0.5f, gold = true) },
    { men(10, 0.04f, 0.46f, 0.94f, 0.17f, c = 0xFF5A4E42); light(0.76f, 0.5f, r = 0.034f); voice(0.64f, 0.48f, 0.14f, at = 0.1f); glow(0.5f, 0.6f, 0.44f, k = 0.6f, at = 0.3f); tag(0, 0.4f, 0.24f, 0.25f, gold = true); tag(1, 0.72f, 0.24f, 0.7f) },
    { seat(0.5f, 0.86f, 0.3f); light(0.5f, 0.36f, r = 0.032f); light(0.4f, 0.5f, 0.15f, 0.024f); woman(0.6f, 0.7f, 0.12f, 0.2f, 0xFF7A6A8A); tag(0, 0.24f, 0.4f, 0.22f); for (i in 0..10) sujud(0.05f + 0.09f * i, 0.96f, 0.1f, 1f, 0.6f + 0.02f * i, 0xFF5A4E42); tag(1, 0.78f, 0.62f, 0.66f, gold = true) },
    { place(Land.Night, 0.86f); light(0.5f, 0.6f, r = 0.03f); sun(0.3f, 0.26f, 0.045f, 0.1f); moon(0.7f, 0.26f, 0.036f, 0.14f); for (i in 0..10) star(0.1f + 0.08f * i, 0.42f, 0.012f, 0.16f + 0.02f * i); tag(0, 0.5f, 0.12f, 0.2f, gold = true); dua(0.5f, 0.84f, 0.09f, 0.55f) })

//@ pr-mu-yamm : يذبح أبناء|موسى ; في تابوت|سيرد إليها ; بيت فرعون ; امرأة فرعون|أخته|أمه
internal fun DrawScope.prmuyammScene(a: ArtCtx) = tale(a, "prmuyamm", Land.Dusk, 0.74f,
    { town(0.3f, 0.78f, 0.5f, 5, lit = 1f); men(4, 0.08f, 0.44f, 0.92f, 0.16f, c = 0xFF6A2A2A); for (i in 0..3) sword(0.13f + 0.12f * i, 0.62f, 0.1f, 15f, 0.1f); tag(0, 0.28f, 0.22f, 0.12f); house(0.82f, 0.86f, 0.24f, lit = 1f); nabi(1, 0.82f, 0.52f, 0.6f, 0.02f) },
    { river(0.76f, 0.26f); woman(0.86f, 0.82f, 0.18f, c = 0xFF4A5A7A, lean = 0.08f); box(lerp(0.74f, 0.28f, go(0.35f, 1f)), 0.8f + 0.012f * sin(t * 2f), 0.15f, 0.15f); light(lerp(0.74f, 0.28f, go(0.35f, 1f)), 0.72f, 0.2f, 0.016f); tag(0, 0.5f, 0.44f, 0.4f); tag(1, 0.6f, 0.2f, 0.72f, gold = true) },
    { town(0.24f, 0.76f, 0.46f, 4, c = 0xFFD8B070, lit = 1f); seat(0.24f, 0.74f, 0.12f, 0.1f); river(0.76f, 0.26f); box(lerp(0.9f, 0.46f, go(0.05f, 0.8f)), 0.82f, 0.13f); light(lerp(0.9f, 0.46f, go(0.05f, 0.8f)), 0.74f, r = 0.016f); tag(0, 0.26f, 0.3f, 0.55f, gold = true) },
    { place(Land.Hall, 0.86f); woman(0.18f, 0.94f, 0.23f, c = 0xFFC79A48); tag(0, 0.2f, 0.26f, 0.08f); light(lerp(0.3f, 0.7f, go(0.7f, 0.95f)), 0.66f, r = 0.018f); woman(0.52f, 0.94f, 0.17f, 0.45f, 0xFF7A5A6A); tag(1, 0.5f, 0.38f, 0.5f); woman(0.8f, 0.94f, 0.21f, 0.65f, 0xFF4A5A7A); glow(0.76f, 0.66f, 0.2f, at = 0.8f); tag(2, 0.8f, 0.24f, 0.7f, gold = true) })

//@ pr-mu-wakz : يقتتلان|موسى ; ضربة واحدة|فاستغفر ربه ; رجل يسعى|في قتلك ; نحو مدين
internal fun DrawScope.prmuwakzScene(a: ArtCtx) = tale(a, "prmuwakz", Land.Day, 0.84f,
    { town(0.5f, 0.82f, 0.94f, 7); man(0.28f, 0.94f, 0.2f, c = 0xFF6A3A2A, arms = 1f); man(0.42f, 0.94f, 0.2f, c = 0xFF4A5A6A, lean = 0.12f); tag(0, 0.34f, 0.3f, 0.1f); nabi(1, 0.8f, 0.52f, 0.2f, 0.028f); voice(0.5f, 0.6f, 0.1f, 1f, 0.6f) },
    { town(0.5f, 0.82f, 0.94f, 7); man(0.28f, 0.94f, 0.2f, c = 0xFF6A3A2A, k = out(0.3f)); lying(0.24f, 0.95f, 0.17f, 0.32f, 0xFF6A3A2A); light(lerp(0.7f, 0.46f, go(0f, 0.25f)), 0.58f, r = 0.028f); ring(0.34f, 0.66f, 0.05f, 0xFFFFD0A0, 0.22f, 0.008f, out(0.4f)); tag(0, 0.3f, 0.26f, 0.2f); dua(0.62f, 0.4f, 0.11f, 0.6f); tag(1, 0.66f, 0.18f, 0.65f, gold = true) },
    { town(0.2f, 0.82f, 0.5f, 5); man(lerp(0.12f, 0.6f, go(0f, 0.6f)), 0.94f, 0.18f, c = 0xFF4A6A5A, walk = t * 9f, lean = -0.12f); tag(0, 0.36f, 0.42f, 0.1f); light(0.82f, 0.56f, r = 0.028f); voice(0.66f, 0.58f, 0.09f, 1f, 0.6f); tag(1, 0.7f, 0.24f, 0.65f) },
    { place(Land.Dawn, 0.84f); town(0.86f, 0.82f, 0.26f, 3); light(lerp(0.72f, 0.36f, p), 0.74f, r = 0.026f); way(0.74f, 0.92f, 0.06f, 0.84f, 0f, 0.95f); tag(0, 0.18f, 0.5f, 0.6f, gold = true); mount(0.06f, 0.86f, 0.24f, 0xFF7A5A5A) })

//@ pr-mu-madyan : يسقون|وامرأتين|موسى ; شيخ كبير ; فسقى لهما|في الظل ; في حياء|الأمان
internal fun DrawScope.prmumadyanScene(a: ArtCtx) = tale(a, "prmumadyan", Land.Day, 0.84f,
    { well(0.3f, 0.9f, 0.2f); men(5, 0.12f, 0.5f, 0.94f, 0.16f, c = 0xFF6A5A42); for (i in 0..3) sheep(0.1f + 0.13f * i, 0.96f, 0.06f); tag(0, 0.3f, 0.4f, 0.4f); for (i in 0..1) woman(0.64f + 0.07f * i, 0.94f, 0.17f, 0.5f, listOf(0xFF5A4A78, 0xFF4A6A78)[i]); for (i in 0..2) sheep(0.6f + 0.07f * i, 0.96f, 0.05f, 0.55f); tag(1, 0.68f, 0.46f, 0.6f); nabi(2, 0.9f, 0.54f, 0.05f, 0.024f) },
    { for (i in 0..1) woman(0.44f + 0.1f * i, 0.94f, 0.21f, c = listOf(0xFF5A4A78, 0xFF4A6A78)[i]); light(0.82f, 0.56f, r = 0.028f); voice(0.64f, 0.56f, 0.1f, 1f, 0.05f); for (i in 0..2) sheep(0.3f + 0.05f * i, 0.96f, 0.06f); house(0.12f, 0.88f, 0.18f, 0.55f, 1f); sit(0.12f, 0.94f, 0.11f, 0.6f, 0xFF8A8278, 1f); tag(0, 0.16f, 0.42f, 0.65f) },
    { well(0.22f, 0.9f, 0.2f); for (i in 0..4) sheep(0.12f + 0.07f * i, 0.96f, 0.06f); tag(0, 0.22f, 0.44f, 0.1f); tree(0.74f, 0.92f, 0.4f, 0f); light(lerp(0.32f, 0.7f, go(0.3f, 0.6f)), lerp(0.66f, 0.76f, go(0.3f, 0.6f)), r = 0.026f); dua(0.84f, 0.76f, 0.09f, 0.7f); tag(1, 0.74f, 0.14f, 0.6f, gold = true) },
    { tree(0.84f, 0.92f, 0.34f); light(0.8f, 0.78f, r = 0.024f); woman(lerp(0.2f, 0.56f, go(0.05f, 0.55f)), 0.94f, 0.19f, c = 0xFF5A4A78); house(0.2f, 0.88f, 0.26f, 0.5f, 1f); way(0.74f, 0.94f, 0.34f, 0.94f, 0.55f, 0.85f); glow(0.2f, 0.74f, 0.18f, at = 0.7f); tag(1, 0.22f, 0.36f, 0.75f, gold = true) })

//@ pr-mu-tur : نارا|عند الطور|موسى ; ناداه ربه وكلمه|في الوادي المقدس ; عصاه|حية تسعى|بيضاء ; إلى فرعون|هارون
internal fun DrawScope.prmuturScene(a: ArtCtx) = tale(a, "prmutur", Land.Night, 0.84f,
    { mount(0.22f, 0.86f, 0.5f, 0xFF3E3650); fire(0.22f, 0.62f, 0.07f, 0.4f); glow(0.22f, 0.58f, 0.2f, 0xFFFFA050, 0.8f, 0.4f); tag(0, 0.22f, 0.34f, 0.5f, gold = true); tag(1, 0.22f, 0.93f, 0.6f); camel(0.86f, 0.92f, 0.16f, c = 0xFF5A4A5A); nabi(2, 0.7f, 0.68f, r = 0.024f); way(0.64f, 0.88f, 0.34f, 0.8f, 0.7f, 1f) },
    { mount(0.5f, 0.86f, 0.9f, 0xFF3E3650); light(0.5f, 0.74f, r = 0.026f); glow(0.5f, 0.5f, 0.46f, 0xFFFFE8B8, 0.9f, 0.3f); rays(0.5f, 0f, 0.7f, at = 0.35f); tag(0, 0.5f, 0.24f, 0.4f, gold = true); tag(1, 0.5f, 0.92f, 0.75f) },
    { mount(0.5f, 0.86f, 0.9f, 0xFF3E3650); light(0.76f, 0.52f, r = 0.026f); staff(0.38f, 0.94f, 0.34f, go(0.18f, 0.36f)); tag(0, 0.38f, 0.36f, 0.05f, k = out(0.28f)); tag(1, 0.38f, 0.6f, 0.3f); glow(0.76f, 0.7f, 0.16f, 0xFFFFFFFF, 1f, 0.6f); icon("hands", 0.76f, 0.74f, 0.09f, 0xFFFFFFFF, 0.6f); tag(2, 0.76f, 0.28f, 0.65f, gold = true) },
    { light(0.62f, 0.56f, r = 0.028f); nabi(1, 0.78f, 0.58f, 0.6f, 0.024f); dua(0.62f, 0.36f, 0.09f, 0.3f); way(0.54f, 0.78f, 0.16f, 0.8f, 0.05f, 0.3f); town(0.16f, 0.86f, 0.28f, 3, lit = 1f); tag(0, 0.18f, 0.44f, 0.08f) })

//@ pr-mu-firawn : قولا لينا|موسى|وهارون ; معهما يسمع ويرى ; وما رب العالمين|خالق السماوات والأرض ; ثعبانا|بيضاء
internal fun DrawScope.prmufirawnScene(a: ArtCtx) = tale(a, "prmufirawn", Land.Hall, 0.86f,
    { seat(0.2f, 0.92f, 0.32f); man(0.2f, 0.88f, 0.24f, c = 0xFF8A2A3A); icon("crown", 0.2f, 0.36f, 0.08f); men(2, 0.36f, 0.42f, 0.94f, 0.18f, c = 0xFF3E3A42); nabi(1, lerp(0.96f, 0.7f, go(0f, 0.5f)), 0.5f, r = 0.027f); nabi(2, lerp(1.1f, 0.86f, go(0f, 0.5f)), 0.6f, r = 0.022f); tag(0, 0.68f, 0.22f, 0.65f, gold = true) },
    { dark(0.4f); light(0.42f, 0.62f, r = 0.027f); light(0.58f, 0.62f, r = 0.023f); beam(0.5f, 0.56f, 0.35f); glow(0.5f, 0.56f, 0.32f, k = 0.8f, at = 0.4f); tag(0, 0.5f, 0.24f, 0.5f, gold = true) },
    { seat(0.2f, 0.92f, 0.32f); man(0.2f, 0.88f, 0.24f, c = 0xFF8A2A3A, arms = 0.8f); icon("crown", 0.2f, 0.36f, 0.08f); voice(0.36f, 0.5f, 0.1f, 1f, 0.2f, 0xFFE8A0A0, out(0.58f)); tag(0, 0.34f, 0.16f, 0.35f, k = out(0.62f)); light(0.76f, 0.52f, r = 0.028f); light(0.9f, 0.6f, r = 0.022f); voice(0.64f, 0.5f, 0.13f, at = 0.62f); tag(1, 0.62f, 0.2f, 0.65f, gold = true) },
    { seat(0.18f, 0.92f, 0.3f); man(0.18f, 0.88f, 0.22f, c = 0xFF8A2A3A, lean = -0.12f); staff(0.54f, 0.96f, 0.42f, go(0.2f, 0.4f)); tag(0, 0.5f, 0.56f, 0.38f, gold = true); light(0.82f, 0.5f, r = 0.028f); glow(0.82f, 0.68f, 0.18f, 0xFFFFFFFF, 1f, 0.7f); icon("hands", 0.82f, 0.72f, 0.09f, 0xFFFFFFFF, 0.7f); tag(1, 0.8f, 0.26f, 0.72f) })

//@ pr-mu-sahara : يوم الزينة|سحرته ; حبالهم وعصيهم|خوفا ; تبتلع كل ما صنعوا ; ساجدين مؤمنين
internal fun DrawScope.prmusaharaScene(a: ArtCtx) = tale(a, "prmusahara", Land.Day, 0.8f,
    { sun(0.5f, 0.16f, 0.05f); men(16, 0.02f, 0.98f, 0.78f, 0.09f, c = 0xFF8A7050); tag(0, 0.72f, 0.36f, 0.15f, gold = true); men(5, 0.1f, 0.44f, 0.94f, 0.18f, 0.05f, 0xFF4A3A6A); tag(1, 0.28f, 0.36f, 0.1f); light(0.82f, 0.62f, 0.4f, 0.026f) },
    { men(5, 0.06f, 0.34f, 0.9f, 0.17f, c = 0xFF4A3A6A, arms = 1f); for (i in 0..5) staff(0.4f + 0.06f * i, 0.9f + 0.03f * (i % 2), 0.16f, 1f, 0.1f + 0.05f * i); tag(0, 0.4f, 0.36f, 0.12f); light(0.84f, 0.58f, r = 0.026f); glow(0.84f, 0.58f, 0.1f, 0xFFA0A8E0, 0.7f, 0.7f); tag(1, 0.84f, 0.32f, 0.72f) },
    { men(5, 0.06f, 0.34f, 0.9f, 0.17f, c = 0xFF4A3A6A, lean = -0.1f); for (i in 0..5) staff(0.36f + 0.06f * i, 0.9f + 0.03f * (i % 2), 0.16f, 1f, k = out(0.45f + 0.06f * (5 - i), 0.05f)); staff(lerp(0.78f, 0.52f, go(0.3f, 0.8f)), 0.92f, 0.44f, if (p > 0.25f) 1f else 0f, 0.1f); light(0.86f, 0.52f, r = 0.028f); tag(0, 0.52f, 0.3f, 0.45f, gold = true) },
    { for (i in 0..6) sujud(0.14f + 0.1f * i, 0.93f, 0.15f, 1f, 0.05f + 0.03f * i, 0xFF4A3A6A); glow(0.44f, 0.84f, 0.4f, k = 0.7f, at = 0.2f); tag(0, 0.44f, 0.4f, 0.2f, gold = true); light(0.88f, 0.56f, r = 0.026f); seat(0.1f, 0.72f, 0.14f, 0.55f); voice(0.2f, 0.56f, 0.08f, 1f, 0.6f, 0xFFE8A0A0) })

//@ pr-mu-ayat : طوفان|وجراد ; القمل|الضفادع|الدم ; ادع لنا ربك|لموسى ; نقضوا العهد
internal fun DrawScope.prmuayatScene(a: ArtCtx) = tale(a, "prmuayat", Land.Day, 0.8f,
    { for (i in 0..5) line(0.06f + 0.05f * i, 0.94f, 0.08f + 0.05f * i, 0.84f, 0.005f, 0xFF7A5A32, 0.02f * i, 0.2f); rain(0.36f, 0.62f, 0.1f, 0.8f, 0.35f); waves(0.9f, 0.05f, 0.4f); tag(0, 0.5f, 0.3f, 0.42f); for (i in 0..4) icon("wheat", 0.72f + 0.055f * i, 0.78f, 0.1f, k = out(0.75f + 0.03f * i)); swarm(0.8f, 0.6f, 0.17f, 50, 0.6f, 0xFF6A6A22, 3f, 0.007f); tag(1, 0.82f, 0.24f, 0.65f, gold = true) },
    { swarm(0.82f, 0.6f, 0.11f, 60, 0.05f, 0xFF2A2018, 1.2f, 0.003f); tag(0, 0.82f, 0.26f, 0.08f); for (i in 0..6) frog(0.4f + 0.05f * i, 0.82f + 0.06f * (i % 3) - 0.03f * kotlin.math.abs(sin(t * 4f + i)), 0.05f, 0.35f + 0.03f * i); tag(1, 0.52f, 0.4f, 0.38f); well(0.16f, 0.92f, 0.2f, 0.5f); glow(0.16f, 0.76f, 0.09f, 0xFFB02020, 1f, 0.68f); river(0.95f, 0.06f, 0.68f, 0xFF9A2A2A); tag(2, 0.16f, 0.44f, 0.7f) },
    { men(7, 0.06f, 0.56f, 0.92f, 0.18f, c = 0xFF7A4A2E, arms = 0.7f); voice(0.62f, 0.56f, 0.1f, 1f, 0.2f); light(0.84f, 0.54f, r = 0.03f); tag(0, 0.42f, 0.26f, 0.3f, gold = true) },
    { light(0.84f, 0.54f, r = 0.028f); men(7, lerp(0.2f, 0.02f, p), lerp(0.6f, 0.4f, p), 0.92f, 0.17f, c = 0xFF7A4A2E); scroll(0.6f, 0.5f, 0.12f, k = out(0.55f)); leaf(0.55f, 0.6f, 0.07f, 30f, 0.55f, 0xFFEAD9B0); leaf(0.65f, 0.64f, 0.07f, -40f, 0.55f, 0xFFEAD9B0); tag(0, 0.6f, 0.24f, 0.4f, gold = true) })

//@ pr-mu-bahr : فرعون|لم يبق مهرب ; إنا لمدركون|كلا|موسى ; بعصاه|طريق يابس ; فانطبق الماء
internal fun DrawScope.prmubahrScene(a: ArtCtx) = tale(a, "prmubahr", Land.Dawn, 0.62f,
    { waves(0.72f, 0.03f); for (i in 0..5) horse(lerp(1.4f, 0.78f, go(0.2f, 0.9f)) + 0.09f * i, 0.62f, 0.1f, c = 0xFF2A1E22, run = 1f); tag(0, 0.8f, 0.3f, 0.35f); men(9, 0.14f, 0.5f, 0.66f, 0.09f, c = 0xFF5A6A5A); light(0.12f, 0.46f, r = 0.022f); tag(1, 0.36f, 0.22f, 0.7f) },
    { waves(0.8f, 0.03f); men(9, 0.42f, 0.9f, 0.76f, 0.16f, c = 0xFF5A6A5A); voice(0.5f, 0.44f, 0.09f, at = 0.03f, c = 0xFFE8D0D0, k = out(0.4f)); tag(0, 0.68f, 0.2f, 0.08f); nabi(2, 0.2f, 0.5f, r = 0.03f); glow(0.2f, 0.5f, 0.2f, k = 0.8f, at = 0.35f); tag(1, 0.2f, 0.22f, 0.38f, gold = true) },
    { place(Land.Dawn, 0.4f); parted(go(0.2f, 0.65f), 0.4f); light(0.5f, lerp(0.86f, 0.8f, p), r = 0.028f); staff(0.58f, 0.96f, 0.2f, k = out(0.7f)); tag(0, 0.5f, 0.14f, 0.1f, k = out(0.6f)); tag(1, 0.5f, 0.6f, 0.72f, gold = true) },
    { place(Land.Dawn, 0.4f); parted(1f - go(0.35f, 0.6f), 0.4f); for (i in 0..2) horse(0.42f + 0.09f * i, 0.8f - 0.06f * i, 0.1f, c = 0xFF2A1E22, run = 1f, k = out(0.45f)); if (p > 0.55f) waves(0.44f, 0.07f, 0.55f); tag(0, 0.5f, 0.64f, 0.62f, gold = true); light(0.1f, 0.24f, r = 0.02f); men(6, 0.18f, 0.44f, 0.4f, 0.06f, 0.7f, 0xFF5A6A5A) })

//@ pr-mu-ijl : أربعين ليلة|هارون|موسى ; حليهم|عجلا ; فتنة ; فحرق العجل|في البحر
internal fun DrawScope.prmuijlScene(a: ArtCtx) = tale(a, "prmuijl", Land.Night, 0.84f,
    { mount(0.2f, 0.88f, 0.54f, 0xFF3E3650); nabi(2, lerp(0.5f, 0.24f, go(0f, 0.5f)), lerp(0.7f, 0.42f, go(0f, 0.5f)), r = 0.024f); dots(40, 0.66f, 0.16f, 10, 0.036f, 0.008f, 0xFFF3E3BC, 0.2f, 0.6f); tag(0, 0.66f, 0.46f, 0.4f); nabi(1, 0.62f, 0.66f, 0.65f, 0.022f); men(5, 0.74f, 0.96f, 0.92f, 0.13f, c = 0xFF4A4A5E) },
    { for (i in 0..5) icon("coin", 0.28f + 0.09f * i, lerp(0.3f, 0.76f, go(0.05f + 0.05f * i, 0.3f + 0.05f * i)), 0.05f, k = out(0.55f)); tag(0, 0.5f, 0.18f, 0.08f); fire(0.5f, 0.94f, 0.16f, k = out(0.6f)); cow(0.5f, 0.92f, 0.32f, 0.5f, 0xFFF0C040); glow(0.5f, 0.7f, 0.26f, 0xFFFFD050, 0.7f, 0.55f); tag(1, 0.5f, 0.36f, 0.62f, gold = true) },
    { cow(0.24f, 0.9f, 0.26f, c = 0xFFF0C040); for (i in 0..5) sujud(0.12f + 0.09f * i, 0.97f, 0.1f, 1f, 0f, 0xFF4A4A5E); light(0.82f, 0.58f, r = 0.026f); voice(0.72f, 0.56f, 0.12f, at = 0.1f); no(0.24f, 0.5f, 0.045f, 0.3f); tag(0, 0.56f, 0.26f, 0.25f, gold = true) },
    { light(0.84f, 0.5f, r = 0.03f); cow(0.44f, 0.8f, 0.26f, c = 0xFFF0C040, k = out(0.4f)); for (i in 0..2) fire(0.36f + 0.08f * i, 0.82f, 0.2f, 0.12f, out(0.55f)); tag(0, 0.44f, 0.2f, 0.2f); waves(0.9f, 0.03f, 0.45f); swarm(0.36f, 0.72f, 0.2f, 50, 0.5f, 0xFFB89A50, 0.8f, 0.004f); tag(1, 0.24f, 0.5f, 0.6f, gold = true) })

//@ pr-mu-baqara : ولم يعرف قاتله|بقرة ; ما لونها ; صفراء|ولا عيب فيها ; ببعضها|فأحياه الله
internal fun DrawScope.prmubaqaraScene(a: ArtCtx) = tale(a, "prmubaqara", Land.Day, 0.84f,
    { town(0.5f, 0.8f, 0.9f, 7); lying(0.2f, 0.94f, 0.18f, c = 0xFF5A5A6A); men(4, 0.42f, 0.64f, 0.92f, 0.16f, c = 0xFF6A5A42); for (i in 0..2) tagq(0.46f + 0.07f * i, 0.4f, 0.1f + 0.06f * i); tag(0, 0.3f, 0.26f, 0.2f); cow(0.84f, 0.92f, 0.2f, 0.6f, 0xFF9A7A5A); tag(1, 0.84f, 0.44f, 0.65f, gold = true) },
    { for (i in 0..5) cow(0.1f + 0.16f * i, 0.7f, 0.12f, 0.02f * i, listOf(0xFF9A5A34, 0xFF4A3A34, 0xFFE8E0D0, 0xFFD9B23C, 0xFF8A8078, 0xFF6A4A2A)[i], out(0.35f + 0.09f * i)); men(4, 0.36f, 0.62f, 0.95f, 0.15f, c = 0xFF6A5A42); for (i in 0..5) tagq(0.36f + 0.05f * i, 0.42f - 0.04f * (i % 2), 0.3f + 0.08f * i); tag(0, 0.5f, 0.2f, 0.5f) },
    { cow(0.5f, 0.92f, 0.42f, c = 0xFFF2C430); glow(0.5f, 0.66f, 0.3f, 0xFFFFE070, 0.6f, 0.1f); tag(0, 0.36f, 0.2f, 0.2f, gold = true); for (i in 0..2) star(0.36f + 0.14f * i, 0.42f, 0.01f, 0.5f + 0.05f * i); tag(1, 0.7f, 0.2f, 0.7f) },
    { lying(0.36f, 0.92f, 0.2f, c = 0xFF5A5A6A, k = out(0.55f)); tag(0, 0.3f, 0.5f, 0.25f, k = out(0.6f)); beam(0.44f, 0.7f, 0.4f); man(0.44f, 0.94f, 0.21f, 0.58f, 0xFF5A5A6A); glow(0.44f, 0.7f, 0.2f, at = 0.55f); tag(1, 0.44f, 0.2f, 0.6f, gold = true); men(4, 0.68f, 0.92f, 0.94f, 0.17f, c = 0xFF6A5A42) })

//@ pr-mu-tih : الأرض المقدسة|جبارين ; اعبروا الباب فقط ; فنحن قاعدون|موسى ; أربعين سنة|المن والسلوى
internal fun DrawScope.prmutihScene(a: ArtCtx) = tale(a, "prmutih", Land.Day, 0.84f,
    { town(0.24f, 0.84f, 0.4f, 4); for (i in 0..2) palm(0.06f + 0.16f * i, 0.86f, 0.2f); tag(0, 0.24f, 0.3f, 0.1f, gold = true); for (i in 0..2) man(0.36f + 0.07f * i, 0.94f, 0.26f, 0.55f + 0.04f * i, 0xFF5A2A2A); tag(1, 0.46f, 0.16f, 0.6f); men(6, 0.68f, 0.94f, 0.94f, 0.13f, c = 0xFF5A6A5A) },
    { gate(0.2f, 0.9f, 0.24f, go(0.4f, 0.8f)); men(2, 0.44f, 0.52f, 0.94f, 0.2f, c = 0xFF2E6A58, arms = 1f); voice(0.6f, 0.56f, 0.1f, 1f, 0.15f); men(6, 0.7f, 0.96f, 0.94f, 0.13f, c = 0xFF5A6A5A); tag(0, 0.44f, 0.22f, 0.35f, gold = true) },
    { nabi(1, 0.22f, 0.54f, r = 0.028f); for (i in 0..5) sit(0.46f + 0.095f * i, 0.94f, 0.15f, 0.1f + 0.04f * i, 0xFF5A6A5A); tag(0, 0.7f, 0.5f, 0.6f) },
    { sun(0.86f, 0.14f, 0.05f); val an = p * 14f; for (i in 0..7) man(0.5f + 0.32f * kotlin.math.cos(an + i * 0.2f), 0.84f + 0.1f * sin(an + i * 0.2f), 0.09f, c = 0xFF5A6A5A, walk = t * 5f + i); way(0.2f, 0.86f, 0.8f, 0.86f, 0f, 0.4f, 0xFF9A7040, 0.08f); tag(0, 0.5f, 0.6f, 0.2f); for (i in 0..3) cloud(0.3f + 0.13f * i, 0.26f, 0.09f, 0xFFE8EEF2, 0.5f); for (i in 0..5) bird(0.24f + 0.1f * i, 0.44f, 0.04f, 0.65f, 0xFF7A5A3A); tag(1, 0.5f, 0.12f, 0.65f, gold = true) })

//@ pr-mu-khidr-hut : أي الناس أعلم|موسى ; بمجمع البحرين|حوتا ; يوشع|في البحر ; الخضر|الغداء
internal fun DrawScope.prmukhidrhutScene(a: ArtCtx) = tale(a, "prmukhidrhut", Land.Sea, 0.6f,
    { place(Land.Day, 0.84f); nabi(1, 0.76f, 0.46f, r = 0.03f); voice(0.64f, 0.44f, 0.12f, at = 0.05f, k = out(0.35f)); for (i in 0..6) sit(0.1f + 0.08f * i, 0.94f, 0.14f, 0.01f * i, 0xFF5A6A5A, 1f); tag(0, 0.3f, 0.36f, 0.3f); tagq(0.3f, 0.56f, 0.35f) },
    { waves(0.7f, 0.03f); line(0.5f, 1f, 0.5f, 0.62f, 0.006f, 0xFFDCEFF2, 0.1f, 0.4f); glow(0.5f, 0.62f, 0.14f, at = 0.3f); tag(0, 0.5f, 0.36f, 0.3f, gold = true); box(0.84f, 0.52f, 0.13f, 0.55f); fish(0.84f, 0.47f, 0.1f, 0.6f); tag(1, 0.84f, 0.28f, 0.62f) },
    { stones(0.74f, 0.68f, 6, 0.14f, c = 0xFF7A6E66); light(0.8f, 0.36f, r = 0.022f, k = 0.7f); nabi(0, 0.6f, 0.46f, 0.1f, 0.018f); waves(0.78f, 0.03f); val q = go(0.55f, 1f); box(0.5f, 0.66f, 0.1f); fish(lerp(0.48f, 0.16f, q), 0.62f - 0.24f * sin(q * 3.14f) + 0.2f * q, 0.09f, 0.5f, rot = -40f + 90f * q); tag(1, 0.24f, 0.4f, 0.72f, gold = true) },
    { waves(0.8f, 0.03f); stones(0.3f, 0.7f, 6, 0.14f, c = 0xFF7A6E66); light(lerp(0.9f, 0.6f, go(0.4f, 0.8f)), 0.5f, r = 0.026f); light(lerp(0.96f, 0.7f, go(0.4f, 0.8f)), 0.56f, r = 0.018f); table(0.86f, 0.7f, 0.12f, 0.12f, k = out(0.5f)); tag(1, 0.84f, 0.3f, 0.2f, k = out(0.5f)); glow(0.3f, 0.36f, 0.16f, 0xFF9AE0A0, 0.8f, 0.7f); nabi(0, 0.3f, 0.36f, 0.72f, 0.024f) })

//@ pr-mu-khidr-thalath : ألا يسأله|بلا أجرة ; لوحا|فأنكر موسى ; غلاما|جدارا مائلا ; عصفور|من علم الله
internal fun DrawScope.prmukhidrthalathScene(a: ArtCtx) = tale(a, "prmukhidrthalath", Land.Sea, 0.6f,
    { waves(0.74f, 0.03f); light(0.72f, 0.3f, r = 0.024f); light(0.84f, 0.36f, r = 0.022f); icon("lips", 0.72f, 0.5f, 0.07f, at = 0.1f, k = out(0.5f)); no(0.72f, 0.5f, 0.045f, 0.15f); tag(0, 0.74f, 0.14f, 0.2f); ship(0.34f, 0.72f, 0.42f, 0.45f); tag(1, 0.3f, 0.2f, 0.7f, gold = true) },
    { waves(0.8f, 0.03f); ship(0.5f, 0.74f, 0.62f, hole = if (p > 0.25f) 1f else 0f); line(0.62f, 0.6f, 0.76f, lerp(0.7f, 0.5f, go(0.2f, 0.5f)), 0.02f, 0xFFB98A54, 0.15f, 0.25f); tag(0, 0.78f, 0.36f, 0.2f, gold = true); light(0.34f, 0.44f, r = 0.022f); light(0.62f, 0.44f, r = 0.022f); voice(0.4f, 0.42f, 0.08f, 1f, 0.5f, 0xFFE8B0A0); tag(1, 0.28f, 0.2f, 0.45f) },
    { place(Land.Dusk, 0.84f); child(0.84f, 0.94f, 0.12f, k = out(0.3f)); grave(0.84f, 0.94f, 0.12f, 0.32f); tag(0, 0.84f, 0.42f, 0.1f); light(0.6f, 0.5f, r = 0.022f); light(0.7f, 0.54f, r = 0.022f); wall(0.24f, 0.94f, 0.3f, 7, 1f, lerp(-14f, 0f, go(0.55f, 0.8f)), 0.4f); tag(1, 0.26f, 0.24f, 0.5f, gold = true); voice(0.52f, 0.5f, 0.08f, at = 0.75f, c = 0xFFE8B0A0) },
    { waves(0.7f, 0.025f); ship(0.72f, 0.72f, 0.44f, hole = 1f); val q = go(0.15f, 0.5f); bird(lerp(0.2f, 0.42f, q), lerp(0.2f, 0.64f, q), 0.07f, 0.02f, 0xFF7A5232); tag(0, 0.3f, 0.36f, 0.1f); for (i in 0..1) icon("drop", 0.42f + 0.02f * i, 0.6f - 0.06f * fract(t), 0.02f, at = 0.5f); glow(0.5f, 0.9f, 0.6f, 0xFFBFE8FF, 0.6f, 0.6f); tag(1, 0.44f, 0.9f, 0.68f, gold = true) })

//@ pr-mu-khidr-sirr : يغصب كل سفينة|نجاها ; الغلام|أبويه المؤمنين ; كنز|ليتيمين ; بأمر الله
internal fun DrawScope.prmukhidrsirrScene(a: ArtCtx) = tale(a, "prmukhidrsirr", Land.Sea, 0.6f,
    { waves(0.72f, 0.03f); ship(0.18f, 0.7f, 0.36f, c0()); icon("crown", 0.18f, 0.28f, 0.08f, at = 0.3f); ship(0.5f, 0.76f, 0.22f, 0.3f, k = out(0.65f)); way(0.42f, 0.74f, 0.3f, 0.72f, 0.45f, 0.7f, 0xFFE8A0A0); tag(0, 0.34f, 0.14f, 0.4f); ship(0.82f, 0.76f, 0.26f, hole = 1f); glow(0.82f, 0.68f, 0.16f, at = 0.8f); tag(1, 0.82f, 0.28f, 0.8f, gold = true) },
    { place(Land.Dusk, 0.84f); child(0.5f, 0.92f, 0.12f, k = 0.5f); tag(0, 0.5f, 0.5f, 0.08f); man(0.3f, 0.94f, 0.2f, 0.2f, 0xFF4A6A5A); woman(0.7f, 0.94f, 0.19f, 0.22f, 0xFF6A5A78); glow(0.5f, 0.76f, 0.34f, k = 0.7f, at = 0.5f); tag(1, 0.5f, 0.24f, 0.4f, gold = true); star(0.5f, 0.38f, 0.02f, 0.7f) },
    { place(Land.Dawn, 0.7f); wall(0.4f, 0.72f, 0.36f, 6); child(0.68f, 0.72f, 0.1f, 0.35f); child(0.75f, 0.72f, 0.09f, 0.4f); tag(1, 0.74f, 0.4f, 0.45f); box(0.4f, 0.86f, 0.15f, 0.12f); for (i in 0..4) icon("coin", 0.35f + 0.025f * i, 0.81f, 0.03f, at = 0.15f); glow(0.4f, 0.84f, 0.14f, 0xFFFFD050, 0.9f, 0.15f); tag(0, 0.16f, 0.86f, 0.2f, gold = true); light(0.88f, 0.3f, 0.6f, 0.02f) },
    { place(Land.Night, 0.84f); light(0.38f, 0.58f, r = 0.026f); light(0.64f, 0.58f, r = 0.026f); beam(0.38f, 0.52f, 0.15f); tag(0, 0.38f, 0.26f, 0.2f, gold = true); way(0.68f, 0.76f, 0.96f, 0.86f, 0.55f, 0.95f) })

//@ pr-mu-qarun : كنوزا|مفاتيحها ; يبتغي بها الآخرة|بعلمه هو ; في زينته|ثواب الله خير ; فخسف الله به
internal fun DrawScope.prmuqarunScene(a: ArtCtx) = tale(a, "prmuqarun", Land.Day, 0.84f,
    { house(0.78f, 0.9f, 0.34f, c = 0xFFE0C070, lit = 1f); for (i in 0..5) coins(0.6f + 0.06f * i, 0.96f, 4 + i % 3, 0.018f, 0.05f * i); tag(0, 0.76f, 0.3f, 0.12f, gold = true); men(5, 0.1f, 0.42f, 0.94f, 0.2f, 0.45f, 0xFF5A5A4A, lean = 0.2f); for (i in 0..4) icon("key", 0.12f + 0.07f * i, 0.62f, 0.08f, at = 0.5f + 0.03f * i); tag(1, 0.26f, 0.36f, 0.6f) },
    { men(3, 0.72f, 0.92f, 0.94f, 0.18f, c = 0xFF4A6A5A); voice(0.64f, 0.6f, 0.1f, at = 0.05f, k = out(0.55f)); tag(0, 0.78f, 0.34f, 0.12f); man(0.3f, 0.94f, 0.26f, c = 0xFFB8902A, arms = go(0.6f, 0.75f)); coins(0.14f, 0.95f, 7, 0.02f); voice(0.42f, 0.5f, 0.09f, 1f, 0.65f, 0xFFE8A0A0); tag(1, 0.34f, 0.24f, 0.7f, gold = true) },
    { horse(lerp(0.96f, 0.44f, p), 0.8f, 0.24f, c = 0xFFE8E0D0, run = 0.4f); man(lerp(0.96f, 0.44f, p), 0.66f, 0.17f, c = 0xFFB8902A); cloth(lerp(0.99f, 0.47f, p), 0.58f, 0.12f, 0.04f, 0xFFC03A4A); tag(0, 0.6f, 0.16f, 0.12f); men(6, 0.06f, 0.36f, 0.96f, 0.13f, c = 0xFF6A5A42, arms = 0.5f); men(3, 0.72f, 0.88f, 0.97f, 0.13f, 0.65f, 0xFF4A6A5A); tag(1, 0.8f, 0.56f, 0.7f, gold = true) },
    { val q = go(0.05f, 0.55f); house(0.5f, 0.86f + 0.4f * q, 0.36f, c = 0xFFE0C070); man(0.5f, 0.94f + 0.4f * q, 0.2f, c = 0xFFB8902A); hill(0.5f, 1.06f, 0.7f, 0.1f, 0xFFC99A5C); for (i in 0..4) line(0.34f + 0.08f * i, 0.86f, 0.3f + 0.1f * i, 0.96f, 0.006f, 0xFF3A2416, 0.05f, 0.2f); swarm(0.5f, 0.8f, 0.24f, 40, 0.1f, 0xFFB08A50, 0.6f, 0.005f, out(0.8f)); tag(0, 0.5f, 0.3f, 0.3f, gold = true); men(4, 0.06f, 0.2f, 0.96f, 0.14f, 0.6f, 0xFF6A5A42) })

//@ pr-mu-hajar : حييا ستيرا|إلا من عيب|موسى ; على حجر|عدا الحجر بثوبه ; ثوبي حجر|لا عيب فيه ; ضرب الحجر|أثرا
internal fun DrawScope.prmuhajarScene(a: ArtCtx) = tale(a, "prmuhajar", Land.Day, 0.84f,
    { nabi(2, 0.78f, 0.54f, r = 0.028f); cloth(0.78f, 0.74f, 0.16f, 0.1f, 0xFF4A6A8A, 0.1f); tag(0, 0.76f, 0.26f, 0.15f, gold = true); men(5, 0.08f, 0.42f, 0.94f, 0.17f, 0.4f, 0xFF6A5A42, arms = 0.6f); voice(0.5f, 0.6f, 0.08f, 1f, 0.55f, 0xFFE8A0A0); tag(1, 0.28f, 0.34f, 0.6f) },
    { river(0.88f, 0.14f); light(0.84f, 0.74f, r = 0.022f, k = 0.8f); for (i in 0..2) tree(0.7f + 0.13f * i, 0.88f, 0.26f); val x = lerp(0.5f, 0.12f, go(0.6f, 1f)); stones(x, 0.88f, 1, 0.13f); cloth(x, 0.7f, 0.11f, 0.05f, 0xFF4A6A8A, 0.1f); tag(0, 0.5f, 0.44f, 0.15f, k = out(0.55f)); tag(1, 0.3f, 0.3f, 0.65f, gold = true) },
    { val x = lerp(0.66f, 0.3f, go(0f, 0.65f)); stones(x, 0.94f, 1, 0.13f); cloth(x, 0.76f, 0.11f, 0.05f, 0xFF4A6A8A); light(x + 0.24f, 0.66f, r = 0.026f); staff(x + 0.31f, 0.94f, 0.2f); voice(x + 0.16f, 0.62f, 0.09f, at = 0.1f, k = out(0.65f)); tag(0, 0.64f, 0.26f, 0.15f); men(5, 0.02f, 0.18f, 0.94f, 0.16f, c = 0xFF6A5A42); tag(1, 0.4f, 0.4f, 0.72f, gold = true) },
    { stones(0.42f, 0.94f, 1, 0.24f); cloth(0.76f, 0.7f, 0.15f, 0.1f, 0xFF4A6A8A, 0.1f); light(0.76f, 0.54f, r = 0.028f); staff(0.56f, 0.86f - 0.05f * kotlin.math.abs(sin(t * 5f)), 0.24f, k = 1f); for (i in 0..4) line(0.35f + 0.035f * i, 0.76f, 0.37f + 0.035f * i, 0.84f, 0.006f, 0xFF3A2E2A, 0.5f + 0.07f * i, 0.55f + 0.07f * i); tag(1, 0.42f, 0.4f, 0.72f, gold = true) })

//@ pr-mu-mawt : ملك الموت|موسى ; على ظهر ثور|سنة ; ثم الموت|فالآن ; الأرض المقدسة|قائما يصلي في قبره
internal fun DrawScope.prmumawtScene(a: ArtCtx) = tale(a, "prmumawt", Land.Night, 0.84f,
    { nabi(1, 0.32f, 0.58f, r = 0.028f); val x = if (p < 0.5f) lerp(0.98f, 0.5f, go(0.05f, 0.4f)) else lerp(0.5f, 0.9f, go(0.6f, 1f)); angel(x, lerp(0.5f, 0.2f, go(0.65f, 1f)), 0.026f); tag(0, 0.68f, 0.26f, 0.15f) },
    { cow(0.44f, 0.9f, 0.38f, c = 0xFF3A2E30); tag(0, 0.42f, 0.36f, 0.2f); glow(0.44f, 0.62f, 0.09f, at = 0.35f); for (i in 0..27) star(0.36f + 0.02f * (i % 9), 0.58f + 0.03f * (i / 9), 0.004f, 0.45f + 0.012f * i); tag(1, 0.7f, 0.5f, 0.75f, gold = true); light(0.86f, 0.5f, r = 0.026f) },
    { light(0.6f, 0.58f, r = 0.028f); angel(0.3f, 0.48f, 0.026f); way(0.66f, 0.76f, 0.98f, 0.76f, 0.02f, 0.4f); tag(0, 0.8f, 0.36f, 0.35f); glow(0.6f, 0.58f, 0.24f, k = 0.8f, at = 0.6f); tag(1, 0.52f, 0.24f, 0.65f, gold = true) },
    { place(Land.Dusk, 0.84f); hill(0.36f, 0.88f, 0.44f, 0.14f, 0xFFA8442E); grave(0.36f, 0.9f, 0.14f, 0.2f); town(0.86f, 0.84f, 0.22f, 3); tag(0, 0.84f, 0.42f, 0.15f); beam(0.36f, 0.66f, 0.55f); nabi(9, 0.36f, 0.6f, 0.6f, 0.024f); tag(1, 0.36f, 0.26f, 0.65f, gold = true) })
