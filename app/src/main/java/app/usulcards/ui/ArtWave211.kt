package app.usulcards.ui

import androidx.compose.ui.graphics.drawscope.DrawScope

/*
 * Wave 211 (2026-12-30): «آدم وإدريس ونوح». Four beats a card, one for each sentence of the story. The line above each scene
 * is its tags, beat by beat (tools/scenes/tales.py makes the scene's spec from it). Stage and props: ArtTale.kt.
 */

//@ pr-adam-khalq : خليفة ; آدم|ستين ذراعا|من طين ; الملائكة|آدم ; السلام عليكم|السلام عليك ورحمة الله|آدم
internal fun DrawScope.pradamkhalqScene(a: ArtCtx) = tale(a, "pradamkhalq", Land.Dawn, 0.8f,
    { for (i in 0 until 7) angel(0.2f + 0.1f * i, 0.24f + 0.05f * (i % 2), 0.013f, 0.02f * i); glow(0.5f, 0.86f, 0.2f, 0xFFFFD79A, 0.5f, 0.5f); tag(0, 0.5f, 0.6f, 0.55f, gold = true) },
    { hill(0.5f, 0.88f, 0.34f, 0.07f, 0xFF9A6A48); beam(0.5f, 0.74f, 0.25f); nabi(0, 0.5f, lerp(0.8f, 0.5f, go(0.25f, 0.6f)), 0.25f, 0.03f)
      line(0.7f, 0.84f, 0.7f, 0.2f, 0.004f, 0xFFF3E3BC, 0.62f, 0.85f); for (i in 0..6) line(0.69f, 0.84f - 0.106f * i, 0.71f, 0.84f - 0.106f * i, 0.003f, 0xFFF3E3BC, 0.62f + 0.03f * i, 0.66f + 0.03f * i)
      tag(1, 0.84f, 0.5f, 0.66f); tag(2, 0.22f, 0.82f, 0.05f) },
    { for (i in 0 until 6) angel(0.12f + 0.055f * i, 0.42f + 0.06f * (i % 2), 0.015f); tag(0, 0.26f, 0.26f, 0.2f); way(0.78f, 0.72f, 0.5f, 0.58f, 0.1f, 0.6f); nabi(1, lerp(0.8f, 0.58f, go(0.15f, 0.7f)), lerp(0.7f, 0.56f, go(0.15f, 0.7f)), r = 0.026f) },
    { for (i in 0 until 6) angel(0.12f + 0.055f * i, 0.5f + 0.06f * (i % 2), 0.015f, k = 1f); nabi(2, 0.74f, 0.56f, r = 0.026f); voice(0.66f, 0.52f, 0.12f, -1f, 0.05f, k = out(0.42f)); tag(0, 0.66f, 0.28f, 0.05f, gold = true)
      voice(0.44f, 0.52f, 0.12f, 1f, 0.42f, 0xFFDDEBFF); tag(1, 0.32f, 0.28f, 0.45f) })

//@ pr-adam-iblis : أسماء الأشياء|آدم ; سجود تكريم|آدم ; إبليس|من نار|من طين ; فطرد مذموما|إلى يوم البعث
internal fun DrawScope.pradamiblisScene(a: ArtCtx) = tale(a, "pradamiblis", Land.Night, 0.8f,
    { nabi(1, 0.5f, 0.56f, r = 0.028f); for ((i, n) in listOf("mountain", "tree", "drop", "star", "cloud", "wheat").withIndex()) icon(n, 0.16f + 0.136f * i, 0.24f + 0.07f * (i % 2), 0.08f, at = 0.1f + 0.07f * i); tag(0, 0.5f, 0.86f, 0.1f) },
    { nabi(1, 0.5f, 0.42f, r = 0.03f); for (i in 0 until 10) { val x = 0.06f + 0.098f * i; angel(x, lerp(0.56f, 0.78f, go(0.3f, 0.65f)) + 0.03f * (i % 2), 0.016f) }; tag(0, 0.5f, 0.16f, 0.35f, gold = true) },
    { light(0.24f, 0.5f, r = 0.024f); for (i in 0 until 8) angel(0.08f + 0.06f * i, 0.8f + 0.025f * (i % 2), 0.012f); shaytan(0.92f, 0.86f, 0.76f, 0.36f, 0f, 0.35f); tag(0, 0.78f, 0.18f, 0.2f)
      fire(0.86f, 0.78f, 0.1f, 0.5f); tag(1, 0.86f, 0.9f, 0.52f); hill(0.24f, 0.78f, 0.16f, 0.05f, 0xFF9A6A48, 0.7f); tag(2, 0.24f, 0.9f, 0.7f) },
    { shaytan(0.6f, 0.2f, 0.9f, 0.9f, 0f, 0.4f); no(0.6f, 0.26f, 0.05f, 0.05f); tag(0, 0.62f, 0.5f, 0.12f); men(9, 0.06f, 0.46f, 0.84f, 0.09f, 0.5f); shaytan(0.88f, 0.84f, 0.5f, 0.72f, 0.55f, 0.95f, 0.7f); tag(1, 0.26f, 0.4f, 0.45f) })

//@ pr-adam-shajara : من شجرة واحدة|آدم ; الشيطان|شجرة الخلد|بملك لا يفنى ; وأقسم|فأكلا منها ; بورق الجنة|ألم أنهكما
internal fun DrawScope.pradamshajaraScene(a: ArtCtx) = tale(a, "pradamshajara", Land.Garden, 0.8f,
    { nabi(1, 0.8f, 0.6f, r = 0.026f); glow(0.4f, 0.5f, 0.16f, 0xFFFFE08A, 0.7f, 0.45f); tree(0.4f, 0.82f, 0.32f, 0f); ring(0.4f, 0.54f, 0.17f, 0xFFFFB0A0, 0.6f); tag(0, 0.4f, 0.16f, 0.6f) },
    { tree(0.4f, 0.82f, 0.32f); light(0.86f, 0.6f, r = 0.022f); shaytan(0.02f, 0.86f, 0.34f, 0.46f, 0f, 0.4f); tag(0, 0.14f, 0.4f, 0.08f); tag(1, 0.52f, 0.14f, 0.4f, gold = true); icon("crown", 0.7f, 0.36f, 0.09f, at = 0.65f); tag(2, 0.7f, 0.54f, 0.68f) },
    { tree(0.4f, 0.82f, 0.32f); shaytan(0.02f, 0.86f, 0.42f, 0.5f, 0f, 0.1f); icon("oath", 0.2f, 0.34f, 0.12f, 0xFF9A90A8, 0.05f, k = out(0.6f)); tag(0, 0.2f, 0.16f, 0.05f, k = out(0.6f)); light(lerp(0.86f, 0.62f, go(0.35f, 0.7f)), 0.58f, r = 0.022f)
      for (i in 0..2) icon("drop", 0.44f + 0.05f * i, 0.4f + 0.05f * (i % 2), 0.035f, 0xFFE8604A, k = out(0.7f)); tag(1, 0.68f, 0.84f, 0.65f) },
    { tree(0.4f, 0.82f, 0.32f); light(0.66f, 0.6f, r = 0.018f, k = 0.8f); for (i in 0 until 8) leaf(0.56f + 0.027f * i, 0.74f - 0.035f * (i % 3), 0.045f, 40f * i, 0.2f + 0.04f * i); tag(0, 0.66f, 0.9f, 0.3f); beam(0.66f, 0.56f, 0.6f); tag(1, 0.66f, 0.24f, 0.7f, gold = true) })

//@ pr-adam-tawba : إبليس فجادل|آدم فاعترف ; ظلما أنفسهما|المغفرة والرحمة|آدم ; فتاب الله عليه|إلى الأرض ; ولا يحزن|إلى الجنة
internal fun DrawScope.pradamtawbaScene(a: ArtCtx) = tale(a, "pradamtawba", Land.Dusk, 0.82f,
    { way(0.5f, 0.92f, 0.14f, 0.3f, 0.05f, 0.4f, 0xFF9A90A8); shaytan(0.44f, 0.84f, 0.1f, 0.24f, 0.05f, 0.5f); tag(0, 0.22f, 0.66f, 0.12f); way(0.5f, 0.92f, 0.86f, 0.3f, 0.4f, 0.8f); light(lerp(0.52f, 0.84f, go(0.45f, 0.85f)), lerp(0.86f, 0.34f, go(0.45f, 0.85f)), 0.4f, 0.024f); tag(1, 0.76f, 0.7f, 0.5f, gold = true) },
    { nabi(2, 0.5f, 0.6f, r = 0.026f); dua(0.5f, 0.42f, 0.12f, 0.1f); tag(0, 0.24f, 0.3f, 0.1f); tag(1, 0.76f, 0.3f, 0.5f, gold = true); for (i in 0..5) star(0.42f + 0.032f * i, lerp(0.38f, 0.08f, go(0.4f + 0.03f * i, 0.95f)), 0.006f, 0.4f) },
    { beam(0.5f, 0.6f, 0f); glow(0.5f, 0.5f, 0.2f, 0xFFFFE8B0, 0.8f); light(0.5f, lerp(0.34f, 0.72f, go(0.5f, 0.95f)), r = 0.026f); tag(0, 0.24f, 0.34f, 0.08f, gold = true); mount(0.8f, 0.86f, 0.3f, 0xFF6A5048, 0.5f); tree(0.16f, 0.86f, 0.16f, 0.55f); tag(1, 0.5f, 0.92f, 0.6f) },
    { mount(0.8f, 0.86f, 0.3f, 0xFF6A5048); tree(0.16f, 0.86f, 0.16f); light(0.3f, 0.74f, r = 0.022f); way(0.32f, 0.74f, 0.56f, 0.34f, 0.1f, 0.7f); gate(0.6f, 0.44f, 0.16f, go(0.5f, 0.9f), 0.3f); tag(0, 0.34f, 0.5f, 0.15f); tag(1, 0.6f, 0.58f, 0.6f, gold = true) })

//@ pr-adam-dawud : ذريته كلها|وبيص من نور|آدم ; داود|ستون سنة ; آدم|أربعين سنة ; ملك الموت|قد نسي هديته
internal fun DrawScope.pradamdawudScene(a: ArtCtx) = tale(a, "pradamdawud", Land.Cave, 0.86f,
    { nabi(2, 0.86f, 0.44f, r = 0.028f); for (i in 0 until 60) star(0.08f + 0.064f * (i % 11) + 0.01f * (i / 11 % 2), 0.24f + 0.09f * (i / 11), 0.005f, 0.1f + 0.008f * i); tag(0, 0.4f, 0.86f, 0.15f); tag(1, 0.4f, 0.12f, 0.6f, gold = true) },
    { for (i in 0 until 60) star(0.08f + 0.064f * (i % 11), 0.24f + 0.09f * (i / 11), 0.005f, k = 0.4f); light(0.86f, 0.44f, r = 0.024f); way(0.8f, 0.44f, 0.46f, 0.44f, 0.05f, 0.3f); nabi(0, 0.4f, 0.42f, 0.2f, 0.03f); dots(60, 0.4f, 0.68f, 20, 0.024f, 0.007f, 0xFFFFE2A0, 0.6f, 0.95f); tag(1, 0.4f, 0.86f, 0.62f) },
    { nabi(0, 0.84f, 0.38f, r = 0.026f); light(0.24f, 0.38f, r = 0.024f); for (i in 0 until 40) { val q = go(0.2f + 0.012f * i, 0.5f + 0.012f * i); val x = 0.024f * (i % 10); star(lerp(0.72f, 0.12f, q) + x, 0.56f + 0.05f * (i / 10), 0.006f) }; tag(1, 0.5f, 0.2f, 0.3f, gold = true) },
    { light(0.36f, 0.5f, r = 0.026f); angel(0.76f, 0.42f, 0.024f, 0.05f); tag(0, 0.76f, 0.24f, 0.1f); for (i in 0 until 40) star(0.2f + 0.024f * (i % 10) + 0.05f, 0.68f + 0.05f * (i / 10), 0.006f, 0.35f, k = 0.35f); tag(1, 0.34f, 0.26f, 0.7f) })

//@ pr-ibnay-adam : قربانا|الحسد ; لن يمد يده|يخاف الله ; فقتله|لا يدري ; غرابا|فندم
internal fun DrawScope.pribnayadamScene(a: ArtCtx) = tale(a, "pribnayadam", Land.Dusk, 0.8f,
    { stones(0.3f, 0.8f, 6, 0.05f); stones(0.7f, 0.8f, 6, 0.05f); sheep(0.3f, 0.6f, 0.09f, k = out(0.4f)); beam(0.3f, 0.62f, 0.3f); glow(0.3f, 0.6f, 0.12f, 0xFFFFE2A0, 0.8f, 0.3f); icon("wheat", 0.7f, 0.62f, 0.09f); no(0.7f, 0.4f, 0.04f, 0.42f); man(0.16f, 0.82f, 0.15f); man(0.86f, 0.82f, 0.15f, c = 0xFF5A2A2E); fire(0.86f, 0.56f, 0.06f, 0.6f, c = 0xFFD8503A); tag(0, 0.5f, 0.2f, 0.05f); tag(1, 0.84f, 0.32f, 0.62f) },
    { man(0.32f, 0.82f, 0.19f, c = 0xFF4A5A6A); man(0.72f, 0.82f, 0.19f, c = 0xFF5A2A2E, arms = go(0.0f, 0.2f)); voice(0.4f, 0.48f, 0.12f, 1f, 0.05f); tag(0, 0.3f, 0.24f, 0.1f); tag(1, 0.3f, 0.92f, 0.65f, gold = true); glow(0.32f, 0.6f, 0.14f, 0xFFFFE2A0, 0.6f, 0.5f) },
    { dark(0.45f); man(0.68f, 0.82f, 0.19f, c = 0xFF5A2A2E, lean = 0.12f); lying(0.36f, 0.84f, 0.18f, 0.15f, 0xFF4A5A6A); tag(0, 0.38f, 0.64f, 0.25f); for (i in 0..2) tagq(0.62f + 0.05f * i, 0.42f - 0.05f * (i % 2), 0.6f + 0.06f * i); tag(1, 0.68f, 0.22f, 0.68f) },
    { hill(0.3f, 0.86f, 0.18f, 0.045f, 0xFF4A3230, 0.3f); bird(0.3f, 0.7f + 0.02f * kotlin.math.abs(kotlin.math.sin(t * 5f)), 0.09f, 0f, 0xFF14121A); tag(0, 0.3f, 0.5f, 0.08f); swarm(0.3f, 0.79f, 0.06f, 12, 0.15f, 0xFF7A5040, 3f, 0.005f); man(0.72f, 0.82f, 0.18f, c = 0xFF5A2A2E, lean = 0.25f); lying(0.52f, 0.86f, 0.14f, c = 0xFF4A5A6A); tag(1, 0.74f, 0.3f, 0.6f) })

//@ pr-idris : إدريس ; صديق نبي|مكان عال ; عرج بالنبي ﷺ|في السماء الرابعة ; مرحبا من أخ ونبي|إدريس
internal fun DrawScope.pridrisScene(a: ArtCtx) = tale(a, "pridris", Land.Night, 0.9f,
    { icon("book", 0.5f, 0.66f, 0.24f); glow(0.5f, 0.56f, 0.16f, k = 0.6f, at = 0.3f); nabi(0, 0.5f, 0.32f, 0.4f, 0.028f) },
    { for (i in 1..4) line(0.06f, 0.92f - 0.19f * i, 0.94f, 0.92f - 0.19f * i, 0.004f, 0xFF8FA6D8, 0.05f * i, 0.05f * i + 0.2f); light(0.5f, lerp(0.86f, 0.24f, go(0.2f, 0.8f)), r = 0.026f); tag(0, 0.78f, 0.84f, 0.05f); tag(1, 0.24f, 0.24f, 0.7f, gold = true) },
    { for (i in 1..4) line(0.06f, 0.92f - 0.19f * i, 0.94f, 0.92f - 0.19f * i, 0.004f, 0xFF8FA6D8, 0f, 0.01f); light(0.26f, 0.24f, r = 0.024f); way(0.68f, 0.88f, 0.68f, 0.3f, 0.1f, 0.7f); rasul(0.68f, lerp(0.82f, 0.26f, go(0.15f, 0.8f))); tag(1, 0.26f, 0.44f, 0.6f, gold = true) },
    { nabi(1, 0.28f, 0.44f, r = 0.028f); rasul(0.72f, 0.44f); voice(0.38f, 0.42f, 0.14f, 1f, 0.3f); tag(0, 0.5f, 0.2f, 0.4f, gold = true); glow(0.5f, 0.46f, 0.3f, 0xFFBFD0FF, 0.35f) })

//@ pr-nuh-asnam : رجالا صالحين|الشيطان ; في مجالسهم|بأسمائهم ; ذلك الجيل|عبدت الأصنام ; نوحا|أول رسول
internal fun DrawScope.prnuhasnamScene(a: ArtCtx) = tale(a, "prnuhasnam", Land.Day, 0.78f,
    { for (i in 0 until 5) { sit(0.14f + 0.18f * i, 0.8f, 0.14f, 0.03f * i, k = out(0.5f)); grave(0.14f + 0.18f * i, 0.82f, 0.11f, 0.52f) }; tag(0, 0.5f, 0.3f, 0.1f, gold = true); shaytan(1.02f, 0.2f, 0.7f, 0.5f, 0.65f, 1f); tag(1, 0.82f, 0.18f, 0.75f) },
    { for (i in 0 until 5) idol(0.14f + 0.18f * i, 0.82f, 0.13f, 0.12f + 0.08f * i, 0xFF9A9288); shaytan(1.02f, 0.2f, 0.4f, 0.32f, 0f, 0.4f, 0.8f); tag(0, 0.3f, 0.42f, 0.4f); tag(1, 0.7f, 0.42f, 0.55f) },
    { for (i in 0 until 5) idol(0.14f + 0.18f * i, 0.74f, 0.13f, c = 0xFF9A9288); men(5, 0.1f, 0.9f, 0.9f, 0.09f, k = out(0.3f)); tag(0, 0.5f, 0.24f, 0.05f, k = out(0.45f)); dark(0.4f, 0.4f); for (i in 0 until 5) sujud(0.14f + 0.18f * i, 0.94f, 0.11f, 1f, 0.5f); tag(1, 0.5f, 0.24f, 0.55f) },
    { dark(0.35f); for (i in 0 until 5) idol(0.1f + 0.1f * i, 0.8f, 0.09f, c = 0xFF6A645E); beam(0.78f, 0.6f, 0.4f); nabi(0, 0.78f, 0.52f, 0.45f, 0.03f); tag(1, 0.4f, 0.26f, 0.7f, gold = true) })

//@ pr-nuh-dawa : ليلا ونهارا|نوح ; أصابعهم في آذانهم|بثيابهم ; جهرا|سرا|بالمطر ; وخمسين سنة|عدد قليل
internal fun DrawScope.prnuhdawaScene(a: ArtCtx) = tale(a, "prnuhdawa", Land.Dusk, 0.8f,
    { place(if ((p * 6f).toInt() % 2 == 0) Land.Day else Land.Night, 0.8f); if ((p * 6f).toInt() % 2 == 0) sun(0.5f, 0.2f) else moon(0.5f, 0.2f); nabi(1, 0.76f, 0.56f, r = 0.028f); voice(0.66f, 0.54f, 0.14f); men(6, 0.08f - 0.1f * p, 0.44f - 0.2f * p, 0.82f, 0.13f); tag(0, 0.5f, 0.38f, 0.1f) },
    { light(0.82f, 0.5f, r = 0.026f); voice(0.74f, 0.5f, 0.12f); men(5, 0.1f, 0.58f, 0.82f, 0.18f, arms = 1f); tag(0, 0.34f, 0.24f, 0.15f); for (i in 0 until 5) cloth(0.1f + 0.12f * i, 0.5f, 0.09f, 0.07f, 0xFF6A4A5A, 0.55f + 0.05f * i); tag(1, 0.34f, 0.92f, 0.6f) },
    { light(0.8f, 0.5f, r = 0.028f); voice(0.72f, 0.42f, 0.2f, at = 0.1f, k = out(0.4f)); tag(0, 0.8f, 0.24f, 0.12f); way(0.76f, 0.6f, 0.4f, 0.7f, 0.35f, 0.55f); tag(1, 0.6f, 0.86f, 0.38f); men(4, 0.1f, 0.4f, 0.82f, 0.13f); cloud(0.26f, 0.2f, 0.09f, at = 0.6f); rain(0.14f, 0.4f, 0.3f, 0.7f, 0.62f); tag(2, 0.26f, 0.42f, 0.66f) },
    { dots(95, 0.5f, 0.16f, 19, 0.042f, 0.0085f, 0xFFE8C880, 0.0f, 0.5f); tag(0, 0.5f, 0.56f, 0.4f, gold = true); light(0.72f, 0.72f, r = 0.024f); men(5, 0.36f, 0.6f, 0.86f, 0.09f, 0.6f, 0xFF4A5A6A); tag(1, 0.34f, 0.7f, 0.65f) })

//@ pr-nuh-safina : يصنع سفينة|نوح ; سخروا منه ; التنور|زوجين ; بماء منهمر|عيونا
internal fun DrawScope.prnuhsafinaScene(a: ArtCtx) = tale(a, "prnuhsafina", Land.Day, 0.8f,
    { beam(0.8f, 0.5f); nabi(1, 0.8f, 0.5f, r = 0.026f); ship(0.4f, 0.74f, 0.56f, 0.4f, sail = 0f, ribs = 0.35f * go(0.5f, 1f)); tag(0, 0.4f, 0.24f, 0.5f, gold = true) },
    { ship(0.36f, 0.74f, 0.56f, sail = 0f, ribs = lerp(0.35f, 1f, p)); light(0.24f, 0.46f, r = 0.024f); men(4, 0.72f, 0.94f, 0.84f, 0.15f, 0.1f, 0xFF5A2A4A, arms = 0.6f); voice(0.68f, 0.46f, 0.1f, -1f, 0.2f, 0xFFE8A0A0); tag(0, 0.8f, 0.24f, 0.25f) },
    { ship(0.36f, 0.72f, 0.56f, sail = 0f); hill(0.86f, 0.86f, 0.14f, 0.09f, 0xFF7A4A34); for (i in 0..5) icon("drop", 0.82f + 0.02f * i, lerp(0.7f, 0.46f, fract(t * 0.6f + 0.17f * i)), 0.03f, 0xFF8FC8E0, 0.05f); tag(0, 0.86f, 0.3f, 0.1f); val q = go(0.4f, 1f); for (i in 0..1) { camel(0.98f - 0.4f * q + 0.08f * i, 0.88f, 0.13f, 0.35f, walk = t * 6f); sheep(0.8f - 0.36f * q + 0.06f * i, 0.86f, 0.06f, 0.4f); bird(0.7f - 0.3f * q + 0.06f * i, 0.4f, 0.05f, 0.45f) }; tag(1, 0.5f, 0.2f, 0.55f) },
    { place(Land.Storm, 0.86f); for (i in 0..4) cloud(0.1f + 0.2f * i, 0.1f, 0.12f, 0xFF2A3038); rain(0f, 1f, 0.12f, 0.9f, 0f, n = 90); ship(0.42f, lerp(0.78f, 0.6f, go(0.3f, 0.95f)), 0.5f, sail = 0f, tilt = 3f * kotlin.math.sin(t)); waves(lerp(0.96f, 0.68f, go(0.2f, 0.95f)), 0.05f); tag(0, 0.24f, 0.26f, 0.1f); tag(1, 0.76f, 0.8f, 0.4f) })

//@ pr-nuh-ibn : كالجبال|نوح ; يا بني اركب معنا|إلى جبل ; لا نجاة اليوم|موجة ; من المغرقين
internal fun DrawScope.prnuhibnScene(a: ArtCtx) = tale(a, "prnuhibn", Land.Storm, 0.7f,
    { rain(0f, 1f, 0f, 0.7f, n = 70); mount(0.88f, 0.86f, 0.42f, 0xFF4A4448); ship(0.28f, 0.56f, 0.4f, sail = 0f, tilt = 6f * kotlin.math.sin(t * 1.1f)); nabi(1, 0.28f, 0.3f, 0.2f, 0.022f); man(0.78f, 0.66f, 0.09f, 0.55f, 0xFF7A3A3A); waves(0.72f, 0.16f); tag(0, 0.52f, 0.14f, 0.1f) },
    { rain(0f, 1f, 0f, 0.7f, n = 70); mount(0.88f, 0.86f, 0.42f, 0xFF4A4448); ship(0.26f, 0.56f, 0.4f, sail = 0f, tilt = 5f * kotlin.math.sin(t * 1.1f)); light(0.26f, 0.36f, r = 0.022f); voice(0.36f, 0.36f, 0.16f, 1f, 0.05f); tag(0, 0.36f, 0.16f, 0.1f, gold = true); man(lerp(0.76f, 0.86f, go(0.55f, 1f)), lerp(0.68f, 0.5f, go(0.55f, 1f)), 0.09f, c = 0xFF7A3A3A, walk = t * 7f); waves(0.76f, 0.13f); tag(1, 0.8f, 0.2f, 0.6f) },
    { rain(0f, 1f, 0f, 0.7f, n = 70); mount(0.88f, 0.86f, 0.42f, 0xFF4A4448); ship(0.24f, 0.56f, 0.4f, sail = 0f, tilt = 6f * kotlin.math.sin(t * 1.1f)); light(0.24f, 0.36f, r = 0.022f); tag(0, 0.3f, 0.16f, 0.1f); man(0.84f, 0.5f, 0.09f, c = 0xFF7A3A3A, k = out(0.8f)); waves(lerp(0.76f, 0.44f, go(0.5f, 0.85f)), 0.2f); tag(1, 0.6f, 0.36f, 0.6f) },
    { rain(0f, 1f, 0f, 0.7f, n = 50); ship(0.3f, 0.5f, 0.34f, sail = 0f, tilt = 4f * kotlin.math.sin(t)); light(0.3f, 0.32f, r = 0.02f, k = 0.8f); waves(0.6f, 0.1f); tag(0, 0.72f, 0.36f, 0.15f); for (i in 0..2) ring(0.74f, 0.74f, 0.04f + 0.05f * fract(t * 0.4f + 0.33f * i), 0xFFDCEFF2, 0.1f, 0.003f) })

//@ pr-nuh-judi : على الجودي|فابتلعت ماءها ; نوح|غير صالح ; واستغفر|بسلام وبركات ; محمد ﷺ وأمته|قد بلغ|نوح
internal fun DrawScope.prnuhjudiScene(a: ArtCtx) = tale(a, "prnuhjudi", Land.Dawn, 0.86f,
    { mount(0.5f, 0.92f, 0.62f, 0xFF6E5A54); waves(lerp(0.42f, 1.1f, go(0.05f, 0.7f)), 0.05f); ship(0.5f, lerp(0.36f, 0.42f, go(0.1f, 0.6f)), 0.36f, sail = 0f, tilt = 4f * (1f - go(0.3f, 0.7f)) * kotlin.math.sin(t)); tag(1, 0.2f, 0.76f, 0.15f); tag(0, 0.5f, 0.12f, 0.65f, gold = true) },
    { mount(0.5f, 0.92f, 0.62f, 0xFF6E5A54); ship(0.5f, 0.42f, 0.36f, sail = 0f); nabi(0, 0.82f, 0.6f, r = 0.024f); dua(0.82f, 0.44f, 0.09f, 0.08f); beam(0.82f, 0.52f, 0.4f, 0.7f); tag(1, 0.24f, 0.62f, 0.6f) },
    { mount(0.5f, 0.92f, 0.62f, 0xFF6E5A54); ship(0.5f, 0.42f, 0.36f, sail = 0f); light(lerp(0.6f, 0.78f, go(0.45f, 0.95f)), lerp(0.42f, 0.8f, go(0.45f, 0.95f)), r = 0.024f); tag(0, 0.8f, 0.3f, 0.1f); tag(1, 0.24f, 0.66f, 0.5f, gold = true); for (i in 0..5) plant(0.08f + 0.17f * i, 0.96f, 0.08f, go(0.5f + 0.05f * i, 0.95f), 0.5f) },
    { place(Land.Hall, 0.86f); nabi(2, 0.78f, 0.42f, r = 0.024f); men(5, 0.7f, 0.94f, 0.94f, 0.1f, 0.05f, 0xFF5A2A2E); no(0.93f, 0.66f, 0.03f, 0.12f); rasul(0.3f, 0.36f, 0.35f, named = false); men(9, 0.08f, 0.52f, 0.94f, 0.11f, 0.4f, 0xFF2E5A48); tag(0, 0.3f, 0.6f, 0.42f, gold = true); yes(0.56f, 0.4f, 0.04f, 0.75f); tag(1, 0.56f, 0.24f, 0.75f, gold = true) })
