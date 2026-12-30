package app.usulcards.ui

import androidx.compose.ui.graphics.drawscope.DrawScope
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/* Wave 214 (2026-12-30): «من أيوب إلى سليمان» and «زكريا ومريم وعيسى». Four beats a card; tags in the //@ lines (tools/scenes/tales.py). */

//@ pr-ayyub : الضر|أيوب ; ماء بارد ; أهله|الصابر ; جراد من ذهب|عن بركتك
internal fun DrawScope.prayyubScene(a: ArtCtx) = tale(a, "prayyub", Land.Dusk, 0.84f,
    { dark(0.4f, k0(), 0xFF06070F); nabi(1, 0.5f, 0.62f, r = 0.024f); tag(0, 0.24f, 0.44f, 0.15f); dua(0.5f, 0.42f, 0.11f, 0.45f); for (i in 0..4) star(0.42f + 0.04f * i, lerp(0.34f, 0.08f, go(0.5f + 0.05f * i, 1f)), 0.007f, 0.5f) },
    { place(Land.Dawn, 0.82f); light(0.44f, 0.62f, r = 0.026f); ring(0.44f, 0.88f, 0.05f, at = 0.15f, k = out(0.4f)); for (i in 0..9) icon("drop", 0.5f + 0.014f * i, lerp(0.88f, 0.6f, abs(sin(t * 1.6f + i))), 0.03f, at = 0.3f); river(0.88f, 0.14f, 0.35f); plant(0.7f, 0.9f, 0.1f, go(0.5f, 0.9f), 0.5f); plant(0.8f, 0.9f, 0.08f, go(0.6f, 1f), 0.6f); tag(0, 0.56f, 0.32f, 0.4f, gold = true) },
    { place(Land.Day, 0.84f); house(0.2f, 0.88f, 0.28f, lit = 1f); light(0.44f, 0.56f, r = 0.028f); for (r0 in 0..1) for (i in 0..3) { val x = 0.6f + 0.09f * i; if (i % 2 == 0) woman(x, 0.88f + 0.08f * r0, 0.14f, 0.15f + 0.3f * r0 + 0.04f * i, 0xFF6A7A9A) else child(x, 0.88f + 0.08f * r0, 0.09f, 0.15f + 0.3f * r0 + 0.04f * i) }; tag(0, 0.74f, 0.4f, 0.2f); tag(1, 0.44f, 0.24f, 0.7f, gold = true) },
    { place(Land.Day, 0.84f); light(0.5f, 0.66f, r = 0.026f); for (i in 0..15) leaf(0.2f + 0.04f * i, lerp(0.05f, 0.88f, fract(t * 0.3f + i * 0.23f)), 0.034f, 30f + 20f * i, 0.03f * i, 0xFFF2C430); cloth(0.5f, 0.86f, 0.22f, 0.06f, 0xFF6A8AA0, 0.15f); tag(0, 0.5f, 0.2f, 0.12f, gold = true); voice(0.4f, 0.6f, 0.1f, at = 0.6f); tag(1, 0.22f, 0.4f, 0.75f, gold = true) })

//@ pr-yunus-hut : يونس|مغاضبا ; القرعة عليه|الحوت ; الليل|البحر|بطن الحوت ; بالتوحيد
internal fun DrawScope.pryunushutScene(a: ArtCtx) = tale(a, "pryunushut", Land.Dusk, 0.62f,
    { town(0.78f, 0.66f, 0.36f, 4); men(5, 0.64f, 0.94f, 0.76f, 0.11f, c = 0xFF6A4A42); nabi(0, lerp(0.56f, 0.28f, go(0.15f, 1f)), 0.48f, r = 0.026f); way(0.6f, 0.8f, 0.14f, 0.86f, 0.1f, 1f); tag(1, 0.4f, 0.24f, 0.45f); waves(0.94f, 0.03f) },
    { place(Land.NightSea, 0.6f); ship(0.6f, lerp(0.58f, 0.6f, p), 0.4f, tilt = 6f * sin(t * 1.2f)); men(4, 0.48f, 0.7f, 0.5f, 0.07f, c = 0xFF4A4458); tag(0, 0.62f, 0.14f, 0.35f); light(lerp(0.44f, 0.24f, go(0.5f, 0.75f)), 0.44f + 0.4f * go(0.5f, 0.8f), r = 0.022f, k = out(0.85f)); whale(lerp(-0.2f, 0.24f, go(0.4f, 0.85f)), 0.88f, 0.4f); waves(0.7f, 0.06f, k = 0.75f); tag(1, 0.26f, 0.93f, 0.75f, gold = true) },
    { place(Land.Deep); dark(0.35f, 0.05f); tag(0, 0.5f, 0.1f, 0.08f); ring(0.5f, 0.55f, 0.44f, 0xFF3A4A6A, 0.05f, 0.012f); tag(1, 0.5f, 0.26f, 0.35f); ring(0.5f, 0.55f, 0.34f, 0xFF2E6A84, 0.32f, 0.012f); whale(0.5f, 0.62f, 0.62f, 0.55f, inside = 1f); tag(2, 0.5f, 0.88f, 0.6f, gold = true); light(0.47f, 0.6f, r = 0.018f) },
    { place(Land.Deep); whale(0.5f, 0.66f, 0.66f, inside = 1f); light(0.47f, 0.64f, r = 0.02f); for (i in 0..7) star(0.47f + 0.02f * sin(i * 2f), lerp(0.58f, 0.02f, fract(p * 1.6f + i / 8f)), 0.008f, 0.1f); rays(0.47f, 0f, 0.5f, at = 0.5f); tag(0, 0.22f, 0.26f, 0.2f, gold = true) })

//@ pr-yunus-qawm : وهو سقيم|من يقطين ; من المسبحين|إلى يوم البعث ; آمنوا جميعا|مئة ألف ; فكشف الله عنهم
internal fun DrawScope.pryunusqawmScene(a: ArtCtx) = tale(a, "pryunusqawm", Land.Dawn, 0.76f,
    { waves(0.94f, 0.03f); whale(lerp(0.16f, -0.3f, go(0.3f, 0.9f)), 0.94f, 0.3f); light(0.56f, 0.72f, r = 0.018f, k = 0.8f); tag(0, 0.34f, 0.44f, 0.15f); for (i in 0..5) leaf(0.5f + 0.045f * i, 0.6f - 0.05f * (i % 3), 0.12f, 25f * i - 40f, 0.5f + 0.05f * i, 0xFF5E9A48); line(0.7f, 0.84f, 0.52f, 0.56f, 0.01f, 0xFF4E7A38, 0.42f, 0.6f); tag(1, 0.62f, 0.26f, 0.6f, gold = true) },
    { place(Land.Deep); whale(0.5f, 0.64f, 0.66f, inside = 1f); light(0.47f, 0.62f, r = 0.018f); for (i in 0..4) star(0.4f + 0.035f * i, 0.54f, 0.006f, 0.08f * i); tag(0, 0.5f, 0.2f, 0.2f, gold = true); dots(33, 0.5f, 0.88f, 33, 0.022f, 0.004f, 0xFF9AB8C8, 0.55f, 1f); tag(1, 0.5f, 0.95f, 0.7f) },
    { place(Land.Day, 0.7f); town(0.5f, 0.72f, 0.96f, 8); for (r0 in 0..2) men(14, 0.02f + 0.03f * r0, 0.98f, 0.82f + 0.07f * r0, 0.08f + 0.012f * r0, 0.03f * r0, 0xFF5A7A6A); glow(0.5f, 0.7f, 0.5f, k = 0.5f, at = 0.3f); tag(0, 0.5f, 0.24f, 0.3f, gold = true); tag(1, 0.5f, 0.42f, 0.65f) },
    { place(Land.Day, 0.7f); town(0.5f, 0.72f, 0.96f, 8); for (i in 0..4) cloud(0.14f + 0.18f * i + (if (i < 2) -0.5f else 0.5f) * go(0.2f, 0.8f), 0.16f, 0.12f, 0xFF2E2A30); sun(0.5f, 0.16f, 0.06f, 0.5f); for (i in 0..8) sujud(0.08f + 0.1f * i, 0.94f, 0.12f, 1f, 0.1f, 0xFF5A7A6A); tag(0, 0.5f, 0.42f, 0.4f, gold = true) })

//@ pr-dw-jalut : طالوت|قليل المال ; غرفة بيده|فشرب أكثرهم ; جالوت|كم من قلة ; داود|فهزموهم
internal fun DrawScope.prdwjalutScene(a: ArtCtx) = tale(a, "prdwjalut", Land.Day, 0.82f,
    { men(7, 0.5f, 0.96f, 0.92f, 0.16f, c = 0xFF5A6A5A); sahabi(0, 0.22f, 0.58f, 0.2f, 0.09f); beam(0.22f, 0.5f, 0.2f, 0.7f); voice(0.44f, 0.56f, 0.08f, at = 0.6f, c = 0xFFE8A0A0); tag(1, 0.68f, 0.36f, 0.65f) },
    { river(0.84f, 0.18f); for (i in 0..7) man(0.1f + 0.09f * i, 0.86f, 0.14f, 0.02f * i, 0xFF6A5A4A, lean = 0.5f); men(3, 0.82f, 0.94f, 0.86f, 0.15f, c = 0xFF2E6A58); icon("hands", 0.88f, 0.4f, 0.1f, at = 0.2f); tag(0, 0.84f, 0.2f, 0.22f, gold = true); tag(1, 0.38f, 0.4f, 0.6f) },
    { for (r0 in 0..2) men(10, -0.02f, 0.46f, 0.78f + 0.07f * r0, 0.12f, c = 0xFF5A1E22); man(0.4f, 0.94f, 0.34f, 0.05f, 0xFF7A2226); tag(0, 0.36f, 0.14f, 0.12f); men(4, 0.76f, 0.94f, 0.92f, 0.13f, c = 0xFF2E6A58); glow(0.85f, 0.76f, 0.16f, at = 0.55f); tag(1, 0.8f, 0.42f, 0.6f, gold = true) },
    { man(0.24f, 0.94f, 0.36f, c = 0xFF7A2226, k = out(0.55f)); lying(0.12f, 0.95f, 0.3f, 0.57f, 0xFF7A2226); nabi(0, 0.78f, 0.56f, r = 0.026f); arrow(0.72f, 0.54f, 0.28f, 0.42f, 0.3f, 0.5f, 0.06f); men(4, 0.84f, 0.98f, 0.94f, 0.12f, c = 0xFF2E6A58); tag(1, 0.4f, 0.24f, 0.6f, gold = true) })

//@ pr-dw-hadid : الجبال والطير|داود ; الحديد|الدروع ; نصف الليل|ثلثه|ويصوم يوما ; أبي موسى|مزمارا
internal fun DrawScope.prdwhadidScene(a: ArtCtx) = tale(a, "prdwhadid", Land.Dawn, 0.84f,
    { mount(0.18f, 0.88f, 0.44f, 0xFF7A5862); mount(0.84f, 0.88f, 0.4f, 0xFF6E505C); nabi(1, 0.5f, 0.68f, r = 0.028f); for (i in 0..3) ring(0.5f, 0.68f, 0.08f + 0.36f * fract(t * 0.25f + 0.25f * i), 0xFFFFE2A0, 0f, 0.004f, 0.8f - 0.7f * fract(t * 0.25f + 0.25f * i)); for (i in 0..5) bird(0.24f + 0.1f * i, 0.26f + 0.05f * (i % 2), 0.06f, 0.1f + 0.04f * i); tag(0, 0.5f, 0.12f, 0.35f, gold = true) },
    { place(Land.Cave, 0.86f); fire(0.18f, 0.9f, 0.2f); light(0.78f, 0.5f, r = 0.028f); val q = go(0.05f, 0.5f); line(0.34f, 0.76f, 0.62f, 0.76f - 0.14f * sin(q * 3f), 0.03f, 0xFFB8C0CC, 0f, 0.15f, out(0.55f)); tag(0, 0.48f, 0.54f, 0.08f, k = out(0.55f)); for (r0 in 0..4) for (i in 0..5) ring(0.38f + 0.042f * i + 0.02f * (r0 % 2), 0.44f + 0.07f * r0, 0.022f, 0xFFC8D0DA, 0.5f + 0.01f * (r0 * 6 + i), 0.006f); tag(1, 0.49f, 0.24f, 0.65f, gold = true) },
    { place(Land.Night, 0.84f); for (i in 0..23) { val c = if (i < 12) 0xFF3A4A8A else if (i < 20) 0xFFF0CE7A else 0xFF3A4A8A; line(0.12f + 0.032f * i, 0.4f, 0.142f + 0.032f * i, 0.4f, 0.034f, c, 0.02f * i, 0.02f * i + 0.05f) }; tag(0, 0.3f, 0.24f, 0.1f); tag(1, 0.62f, 0.24f, 0.35f, gold = true); light(0.62f, 0.54f, 0.35f, 0.018f); for (i in 0..7) ring(0.22f + 0.08f * i, 0.72f, 0.024f, 0xFFF3E3BC, 0.6f); for (i in 0..3) moon(0.22f + 0.16f * i, 0.72f, 0.02f, 0.64f + 0.04f * i); tag(2, 0.5f, 0.88f, 0.68f) },
    { place(Land.Night, 0.84f); rasul(0.8f, 0.44f); sahabi(0, 0.3f, 0.5f, 0.05f, 0.1f); for (i in 0..2) ring(0.3f, 0.5f, 0.13f + 0.12f * fract(t * 0.3f + 0.33f * i), 0xFFFFE2A0, 0.1f, 0.004f, 0.7f); tag(1, 0.56f, 0.2f, 0.5f, gold = true) })

//@ pr-dw-khasm : يتسلقان الجدار|داود ; تسع وتسعون نعجة|واحدة ; وحكم قبل أن يسمع ; وخر ساجدا
internal fun DrawScope.prdwkhasmScene(a: ArtCtx) = tale(a, "prdwkhasm", Land.Hall, 0.86f,
    { wall(0.24f, 0.88f, 0.4f, 9); for (i in 0..1) man(0.38f + 0.08f * i, lerp(0.36f, 0.88f, go(0.15f + 0.1f * i, 0.8f)), 0.15f, c = listOf(0xFF6A3A2A, 0xFF3A5A6A)[i]); nabi(1, 0.78f, 0.56f, r = 0.028f); icon("mat", 0.78f, 0.92f, 0.14f); tag(0, 0.36f, 0.18f, 0.25f) },
    { man(0.1f, 0.94f, 0.2f, c = 0xFF3A5A6A); for (i in 0..98) sheep(0.2f + 0.028f * (i % 14), 0.5f + 0.06f * (i / 14), 0.022f, 0.002f * i); tag(0, 0.38f, 0.32f, 0.12f); man(0.9f, 0.94f, 0.2f, c = 0xFF6A3A2A); sheep(0.77f, 0.9f, 0.1f, 0.45f); tag(1, 0.78f, 0.62f, 0.5f, gold = true); way(0.72f, 0.88f, 0.58f, 0.8f, 0.65f, 0.95f, 0xFFE8A0A0) },
    { light(0.5f, 0.44f, r = 0.03f); man(0.2f, 0.94f, 0.24f, c = 0xFF6A3A2A); man(0.8f, 0.94f, 0.24f, c = 0xFF3A5A6A); voice(0.3f, 0.52f, 0.09f, 1f, 0.05f); icon("lips", 0.8f, 0.4f, 0.07f, at = 0.4f); no(0.8f, 0.4f, 0.045f, 0.5f); balance(0.5f, 0.94f, 0.2f, -0.5f, 0.3f); tag(0, 0.5f, 0.18f, 0.5f, gold = true) },
    { dark(0.3f); light(0.5f, lerp(0.5f, 0.78f, go(0.15f, 0.55f)), r = 0.028f); icon("mat", 0.5f, 0.94f, 0.16f); beam(0.5f, 0.74f, 0.6f); tag(0, 0.5f, 0.3f, 0.45f, gold = true) })

//@ pr-sl-sikkin : الذئب|ابناهما ; إلى داود|للكبرى ; سليمان|بالسكين ; هو ابنها|للصغرى
internal fun DrawScope.prslsikkinScene(a: ArtCtx) = tale(a, "prslsikkin", Land.Dusk, 0.84f,
    { woman(0.36f, 0.92f, 0.21f, c = 0xFF6A4A5A); woman(0.58f, 0.92f, 0.18f, c = 0xFF4A6A7A); baby(0.36f, 0.76f, 0.05f, k = out(0.55f)); baby(0.58f, 0.78f, 0.05f); tag(1, 0.47f, 0.42f, 0.1f); for (i in 0..2) tree(0.04f + 0.09f * i, 0.88f, 0.22f); shade(lerp(0.0f, 0.34f, 0.5f - 0.5f * cos(p * 6.28f)), 0.9f, 0.18f, 0.2f); tag(0, 0.2f, 0.26f, 0.35f) },
    { place(Land.Hall, 0.86f); light(0.5f, 0.42f, r = 0.03f); woman(0.24f, 0.94f, 0.23f, c = 0xFF6A4A5A); woman(0.76f, 0.94f, 0.19f, c = 0xFF4A6A7A); baby(lerp(0.5f, 0.26f, go(0.55f, 0.85f)), 0.74f, 0.07f); tag(0, 0.5f, 0.22f, 0.3f); tag(1, 0.24f, 0.3f, 0.75f, gold = true) },
    { woman(0.18f, 0.92f, 0.21f, c = 0xFF6A4A5A); woman(0.34f, 0.92f, 0.18f, c = 0xFF4A6A7A); nabi(0, 0.8f, 0.52f, r = 0.028f); voice(0.7f, 0.5f, 0.1f, at = 0.4f); sword(0.54f, 0.52f, 0.2f, 0f, 0.55f); tag(1, 0.54f, 0.2f, 0.6f, gold = true); baby(0.54f, 0.88f, 0.07f, 0.3f) },
    { light(0.88f, 0.5f, r = 0.028f); woman(0.16f, 0.92f, 0.21f, c = 0xFF6A4A5A); woman(0.48f, 0.92f, 0.2f, c = 0xFF4A6A7A, lean = 0.12f); voice(0.58f, 0.54f, 0.1f, 1f, 0.05f, k = out(0.5f)); tag(0, 0.5f, 0.26f, 0.15f, k = out(0.6f)); baby(lerp(0.7f, 0.5f, go(0.55f, 0.8f)), 0.76f, 0.07f); glow(0.5f, 0.72f, 0.22f, at = 0.65f); tag(1, 0.5f, 0.24f, 0.7f, gold = true) })

//@ pr-sl-naml : الجن|والإنس|والطير ; وادي النمل|نملة ; يدخلوا بيوتهم|سليمان ; فتبسم|شكر نعمته
internal fun DrawScope.prslnamlScene(a: ArtCtx) = tale(a, "prslnaml", Land.Day, 0.84f,
    { light(0.5f, 0.32f, r = 0.032f); wind(0.42f, 0.6f, 0.8f); for (i in 0..3) jinn(0.08f + 0.07f * i, 0.94f, 0.15f, i, 0.05f + 0.03f * i); tag(0, 0.18f, 0.56f, 0.1f); men(5, 0.4f, 0.62f, 0.94f, 0.16f, 0.25f, 0xFF4A5A7A); tag(1, 0.51f, 0.56f, 0.28f); for (i in 0..5) bird(0.7f + 0.05f * i, 0.4f + 0.06f * (i % 3), 0.05f, 0.4f + 0.03f * i); tag(2, 0.82f, 0.68f, 0.45f) },
    { for (i in 0..3) hill(0.12f + 0.16f * i, 0.96f, 0.1f, 0.05f, 0xFF9A6A3E); for (i in 0..16) ant(0.04f + 0.052f * i, 0.92f + 0.02f * (i % 3), 0.03f, k = 0.9f); ant(0.4f, 0.74f, 0.2f, 0.35f); voice(0.52f, 0.6f, 0.1f, 1f, 0.6f); tag(0, 0.24f, 0.24f, 0.2f); tag(1, 0.4f, 0.42f, 0.5f, gold = true); men(6, lerp(1.1f, 0.8f, p), lerp(1.4f, 1.0f, p), 0.86f, 0.13f, c = 0xFF4A5A7A) },
    { for (i in 0..3) { hill(0.1f + 0.2f * i, 0.97f, 0.15f, 0.07f, 0xFF9A6A3E); for (j in 0..2) ant(lerp(0.02f + 0.06f * j + 0.2f * i, 0.1f + 0.2f * i, go(0.1f, 0.6f)), 0.94f, 0.04f, k = out(0.55f)) }; tag(0, 0.34f, 0.3f, 0.2f, gold = true); nabi(1, 0.84f, 0.42f, r = 0.028f); men(6, 0.68f, 0.98f, 0.86f, 0.15f, c = 0xFF4A5A7A) },
    { ant(0.24f, 0.88f, 0.14f); light(0.7f, 0.5f, r = 0.032f); glow(0.7f, 0.5f, 0.2f, k = 0.7f, at = 0.1f); tag(0, 0.7f, 0.74f, 0.12f); dua(0.7f, 0.3f, 0.11f, 0.5f); tag(1, 0.4f, 0.24f, 0.65f, gold = true) })

//@ pr-sl-hudhud : الهدهد|بالعقاب|سليمان ; من سبأ|عرش عظيم|يسجدون للشمس ; كتابا|أصدقت ; هدية|فردها
internal fun DrawScope.prslhudhudScene(a: ArtCtx) = tale(a, "prslhudhud", Land.Day, 0.84f,
    { nabi(2, 0.8f, 0.52f, r = 0.03f); for (i in 0..8) if (i != 4) bird(0.12f + 0.12f * (i % 3), 0.26f + 0.16f * (i / 3), 0.07f, 0.03f * i, listOf(0xFF2A2630, 0xFF5A4A3A, 0xFF3A4A5A)[i % 3]); ring(0.24f, 0.42f, 0.05f, 0xFFE8A0A0, 0.35f); tag(0, 0.24f, 0.68f, 0.4f, gold = true); tag(1, 0.6f, 0.26f, 0.65f) },
    { place(Land.Dawn, 0.84f); hoopoe(lerp(-0.1f, 0.84f, go(0f, 0.25f)), 0.4f, 0.14f); light(0.92f, 0.62f, r = 0.022f); tag(0, 0.84f, 0.2f, 0.1f); seat(0.44f, 0.9f, 0.24f, 0.35f); woman(0.44f, 0.86f, 0.15f, 0.38f, 0xFF7A3A6A); tag(1, 0.46f, 0.3f, 0.42f); sun(0.12f, 0.46f, 0.06f, 0.65f); for (i in 0..3) sujud(0.08f + 0.08f * i, 0.95f, 0.11f, 1f, 0.68f, 0xFF5A4A5A); tag(2, 0.18f, 0.2f, 0.7f, gold = true) },
    { light(0.86f, 0.54f, r = 0.03f); tag(1, 0.8f, 0.26f, 0.1f); val x = lerp(0.74f, 0.1f, go(0.5f, 1f)); hoopoe(x, 0.42f - 0.1f * sin(p * 3f), 0.14f, dir = -1f); scroll(x, 0.6f - 0.1f * sin(p * 3f), 0.07f, 0.35f); tag(0, 0.4f, 0.22f, 0.45f, gold = true) },
    { val x = if (p < 0.6f) lerp(0.0f, 0.5f, go(0.1f, 0.5f)) else lerp(0.5f, 0.1f, go(0.65f, 1f)); camel(x, 0.92f, 0.22f, dir = if (p < 0.6f) 1f else -1f, walk = t * 5f); box(x, 0.68f, 0.09f); icon("crown", x, 0.61f, 0.05f); tag(0, 0.3f, 0.28f, 0.3f); light(0.84f, 0.52f, r = 0.03f); no(0.66f, 0.56f, 0.04f, 0.58f); tag(1, 0.68f, 0.28f, 0.62f, gold = true) })

//@ pr-sl-arsh : بعرشها|سليمان ; عفريت من الجن|قبل أن تطرف عينك ; الفضل إلى ربه ; كأنه هو|وهي زجاج
internal fun DrawScope.prslarshScene(a: ArtCtx) = tale(a, "prslarsh", Land.Hall, 0.86f,
    { nabi(1, 0.8f, 0.5f, r = 0.03f); voice(0.7f, 0.48f, 0.1f, at = 0.1f); jinn(0.36f, 0.94f, 0.2f, 1); men(2, 0.5f, 0.58f, 0.94f, 0.18f, c = 0xFF3A5A6A); seat(0.12f, 0.6f, 0.12f, 0.4f, k = 0.6f); tag(0, 0.14f, 0.24f, 0.45f, gold = true) },
    { light(0.88f, 0.5f, r = 0.028f); jinn(0.26f, 0.94f, 0.34f, 1); tag(0, 0.26f, 0.24f, 0.1f); man(0.56f, 0.94f, 0.24f, 0.4f, 0xFF3A5A6A); icon("eye", 0.56f, 0.42f, 0.09f, at = 0.6f); tag(1, 0.6f, 0.24f, 0.62f, gold = true) },
    { seat(0.4f, 0.92f, 0.36f, 0.02f); glow(0.4f, 0.6f, 0.3f, 0xFFFFFFFF, 0.9f * out(0.35f)); light(0.8f, 0.5f, r = 0.03f); dua(0.8f, 0.3f, 0.1f, 0.4f); rays(0.8f, 0f, 0.4f, at = 0.5f); tag(0, 0.6f, 0.18f, 0.5f, gold = true) },
    { seat(0.2f, 0.88f, 0.26f, c = 0xFF6AB0A0); woman(0.4f, 0.88f, 0.18f, c = 0xFF7A3A6A); tag(0, 0.26f, 0.24f, 0.12f); river(0.88f, 0.14f, 0.5f, 0xFF7AC8D8); line(0.5f, 0.89f, 0.98f, 0.89f, 0.008f, 0xFFF0FFFF, 0.5f, 0.7f); for (i in 0..2) fish(0.58f + 0.13f * i, 0.96f, 0.07f, 0.6f); tag(1, 0.72f, 0.66f, 0.68f, gold = true); light(0.88f, 0.46f, r = 0.026f) })

//@ pr-sl-minsa : محاريب|وقدورا ; عصاه|سليمان ; دابة صغيرة ; لا تعلم الغيب|لو كانت تعلم الغيب
internal fun DrawScope.prslminsaScene(a: ArtCtx) = tale(a, "prslminsa", Land.Night, 0.86f,
    { for (i in 0..2) { door(0.16f + 0.16f * i, 0.9f, 0.13f, 0f, 0.06f * i); jinn(0.24f + 0.16f * i, 0.94f, 0.11f, i) }; tag(0, 0.3f, 0.34f, 0.12f); for (i in 0..1) { icon("cup", 0.66f + 0.18f * i, 0.84f, 0.17f, 0xFFB0703A, 0.45f + 0.05f * i); jinn(0.58f + 0.18f * i, 0.94f, 0.11f, i + 3, 0.4f) }; tag(1, 0.74f, 0.34f, 0.5f) },
    { staff(0.5f, 0.92f, 0.34f); nabi(1, 0.56f, 0.4f, r = 0.026f, k = 1f - 0.55f * go(0.3f, 0.7f)); tag(0, 0.34f, 0.6f, 0.2f); for (i in 0..5) jinn(listOf(0.08f, 0.18f, 0.28f, 0.72f, 0.82f, 0.92f)[i], 0.94f, 0.11f, i) },
    { staff(0.5f + 0.0f, 0.92f, 0.4f, k = out(0.75f)); if (p > 0.72f) line(0.36f, 0.93f, 0.7f, 0.93f, 0.02f, 0xFF8A5E34, 0.72f, 0.74f); swarm(0.5f, 0.86f, 0.03f, 10, 0.2f, 0xFFD9B27A, 1f, 0.003f); ant(lerp(0.3f, 0.46f, go(0f, 0.3f)), 0.92f, 0.07f, c = 0xFFC8A070); tag(0, 0.3f, 0.6f, 0.15f, gold = true); light(0.56f, lerp(0.4f, 0.84f, go(0.74f, 0.95f)), r = 0.022f, k = 0.5f) },
    { for (i in 0..5) jinn(0.1f + 0.16f * i, 0.94f, 0.15f, i); for (i in 0..2) tagq(0.4f + 0.1f * i, 0.5f, 0.1f + 0.06f * i); icon("eye", 0.5f, 0.36f, 0.12f, at = 0.35f); no(0.5f, 0.36f, 0.065f, 0.5f); tag(1, 0.5f, 0.16f, 0.4f, gold = true) })

//@ pr-zakariyya : زكريا|المحراب|رزقا|مريم ; من عند الله ; شاب رأسه|سرا ; يحيى|وهو في صلاته
internal fun DrawScope.przakariyyaScene(a: ArtCtx) = tale(a, "przakariyya", Land.Hall, 0.86f,
    { door(0.3f, 0.9f, 0.26f, 0f); lady(0, 3, 0.3f, 0.92f - 0.12f); tag(1, 0.3f, 0.24f, 0.3f); table(0.5f, 0.94f, 0.16f, 0.6f); glow(0.5f, 0.9f, 0.12f, at = 0.6f); tag(2, 0.52f, 0.66f, 0.65f, gold = true); nabi(0, 0.82f, 0.52f, r = 0.026f) },
    { lady(0, 3, 0.34f, 0.94f - 0.12f); table(0.54f, 0.95f, 0.18f); light(0.82f, 0.52f, r = 0.026f); beam(0.54f, 0.84f, 0.3f); glow(0.54f, 0.86f, 0.18f, at = 0.35f); tag(0, 0.5f, 0.26f, 0.4f, gold = true) },
    { place(Land.Night, 0.86f); light(0.5f, 0.6f, r = 0.026f); tag(0, 0.24f, 0.46f, 0.25f); dua(0.5f, 0.4f, 0.11f, 0.45f); cloth(0.5f, 0.84f, 0.2f, 0.05f, 0xFF6A5A7A); tag(1, 0.76f, 0.4f, 0.6f, gold = true); for (i in 0..5) star(0.42f + 0.03f * i, lerp(0.32f, 0.04f, go(0.55f + 0.05f * i, 1f)), 0.007f, 0.55f) },
    { light(0.5f, 0.6f, r = 0.026f); icon("mat", 0.5f, 0.92f, 0.16f); tag(1, 0.5f, 0.78f, 0.2f); for (i in 0..4) angel(0.12f + 0.07f * i, 0.36f + 0.05f * (i % 2), 0.018f); voice(0.44f, 0.4f, 0.08f, 1f, 0.1f, 0xFFDDEBFF); nabi(0, 0.78f, 0.44f, 0.45f, 0.02f); glow(0.78f, 0.44f, 0.16f, at = 0.45f) })

//@ pr-mr-nadhr : نذرت|لخدمة بيت الله ; مريم|من الشيطان ; بأقلامهم|زكريا ; غير مريم وابنها
internal fun DrawScope.prmrnadhrScene(a: ArtCtx) = tale(a, "prmrnadhr", Land.Dawn, 0.84f,
    { woman(0.3f, 0.92f, 0.24f, c = 0xFF7A5A78); dua(0.3f, 0.3f, 0.09f, 0.1f); tag(0, 0.3f, 0.14f, 0.12f); town(0.78f, 0.86f, 0.3f, 3, c = 0xFFC8B090); glow(0.78f, 0.74f, 0.18f, at = 0.4f); tag(1, 0.76f, 0.4f, 0.45f, gold = true); way(0.4f, 0.86f, 0.64f, 0.84f, 0.45f, 0.8f) },
    { woman(0.36f, 0.92f, 0.22f, c = 0xFF7A5A78, sit = 1f); baby(0.5f, 0.84f, 0.09f); tag(0, 0.52f, 0.64f, 0.12f, gold = true); glow(0.5f, 0.8f, 0.18f, k = 0.8f); ring(0.46f, 0.76f, 0.2f, at = 0.45f); shaytan(1.02f, 0.3f, 0.74f, 0.6f, 0.4f, 0.75f, 0.8f); tag(1, 0.84f, 0.24f, 0.5f) },
    { river(0.86f, 0.16f); for (i in 0..5) icon("pen", 0.3f + 0.08f * i, 0.88f + 0.02f * (i % 2), 0.08f, at = 0.05f + 0.04f * i); tag(0, 0.5f, 0.6f, 0.15f); nabi(1, 0.82f, 0.46f, 0.5f, 0.026f); way(0.7f, 0.82f, 0.8f, 0.56f, 0.45f, 0.65f); lady(1, 0, 0.16f, 0.88f - 0.12f, 0.75f) },
    { lady(1, 0, 0.42f, 0.92f - 0.12f); baby(0.56f, 0.84f, 0.07f); ring(0.48f, 0.7f, 0.2f, at = 0.2f); glow(0.48f, 0.7f, 0.24f, k = 0.7f, at = 0.2f); shaytan(1.02f, 0.24f, 0.76f, 0.56f, 0.05f, 0.4f); no(0.78f, 0.4f, 0.045f, 0.5f); tag(0, 0.46f, 0.24f, 0.45f, gold = true) })

//@ pr-mr-nakhla : مريم|جبريل ; رسول ربها|هين ; إلى جذع نخلة ; جدول ماء|الرطب
internal fun DrawScope.prmrnakhlaScene(a: ArtCtx) = tale(a, "prmrnakhla", Land.Dawn, 0.84f,
    { lady(0, 0, 0.7f, 0.92f - 0.12f); angel(0.28f, 0.52f, 0.036f, 0.35f); glow(0.28f, 0.52f, 0.2f, 0xFFDDEBFF, 0.7f, 0.35f); tag(1, 0.28f, 0.28f, 0.4f, gold = true); mount(0.1f, 0.86f, 0.24f, 0xFF7A5862) },
    { lady(0, 0, 0.7f, 0.92f - 0.12f); angel(0.28f, 0.52f, 0.036f); glow(0.28f, 0.52f, 0.2f, 0xFFDDEBFF, 0.7f); voice(0.38f, 0.5f, 0.12f, 1f, 0.05f, 0xFFDDEBFF); tag(0, 0.32f, 0.24f, 0.12f); beam(0.7f, 0.6f, 0.6f, 0.8f); tag(1, 0.7f, 0.3f, 0.75f, gold = true) },
    { palm(0.44f, 0.92f, 0.52f); lady(0, 0, 0.58f, 0.93f - 0.12f); tag(0, 0.7f, 0.4f, 0.3f); glow(0.56f, 0.86f, 0.12f, 0xFF8AA0D8, 0.5f, 0.5f) },
    { river(0.9f, 0.12f, 0.15f); palm(0.44f, 0.92f, 0.52f + 0.004f * sin(t * 12f)); lady(0, 0, 0.58f, 0.93f - 0.12f); baby(0.68f, 0.88f, 0.05f, 0.05f); tag(0, 0.78f, 0.7f, 0.3f); for (i in 0..7) stones(0.42f + 0.025f * i, lerp(0.36f, 0.9f, fract(t * 0.5f + 0.13f * i)), 1, 0.014f, 0.55f, 0xFFB0602A); tag(1, 0.68f, 0.24f, 0.6f, gold = true) })

//@ pr-is-mahd : تحمل رضيعها|فاتهموها|مريم ; ألا تكلم أحدا|أشارت إليه ; إني عبد الله ; بالصلاة|والزكاة|وبر أمه
internal fun DrawScope.prismahdScene(a: ArtCtx) = tale(a, "prismahd", Land.Day, 0.84f,
    { town(0.24f, 0.8f, 0.46f, 5); men(6, 0.06f, 0.48f, 0.93f, 0.18f, c = 0xFF6A5A4A, arms = go(0.5f, 0.65f)); lady(0, 2, lerp(0.96f, 0.76f, go(0f, 0.4f)), 0.93f - 0.12f); baby(lerp(0.92f, 0.72f, go(0f, 0.4f)), 0.78f, 0.06f); tag(0, 0.78f, 0.42f, 0.1f); voice(0.56f, 0.56f, 0.08f, 1f, 0.55f, 0xFFE8A0A0); tag(1, 0.3f, 0.28f, 0.6f) },
    { lady(0, 2, 0.72f, 0.93f - 0.12f); icon("lips", 0.72f, 0.4f, 0.07f, at = 0.1f); no(0.72f, 0.4f, 0.045f, 0.18f); tag(0, 0.72f, 0.2f, 0.15f); box(0.46f, 0.88f, 0.17f, 0.4f); baby(0.46f, 0.82f, 0.09f, 0.4f); way(0.66f, 0.7f, 0.5f, 0.78f, 0.65f, 0.85f); tag(1, 0.44f, 0.5f, 0.7f, gold = true); men(3, 0.06f, 0.2f, 0.93f, 0.19f, c = 0xFF6A5A4A) },
    { box(0.6f, 0.9f, 0.24f); light(0.6f, 0.76f, r = 0.026f); men(4, 0.06f, 0.3f, 0.93f, 0.2f, c = 0xFF6A5A4A); voice(0.5f, 0.7f, 0.16f, at = 0.6f); glow(0.6f, 0.76f, 0.3f, k = 0.9f, at = 0.6f); tag(0, 0.56f, 0.34f, 0.7f, gold = true); lady(0, 2, 0.86f, 0.93f - 0.12f) },
    { box(0.5f, 0.92f, 0.2f); light(0.5f, 0.8f, r = 0.024f); icon("mat", 0.2f, 0.52f, 0.12f, at = 0.5f); tag(0, 0.2f, 0.3f, 0.52f); icon("coin", 0.5f, 0.5f, 0.09f, at = 0.62f); tag(1, 0.5f, 0.3f, 0.64f); icon("heart", 0.8f, 0.5f, 0.1f, 0xFFE07A7A, 0.76f); tag(2, 0.8f, 0.3f, 0.78f, gold = true) })

//@ pr-is-maida : ويحيي الموتى|بإذن الله|عيسى ; الحواريون|أنصار الله ; مائدة ; عيدا لهم|يكفر بعدها
internal fun DrawScope.prismaidaScene(a: ArtCtx) = tale(a, "prismaida", Land.Day, 0.84f,
    { nabi(2, 0.8f, 0.5f, 0.05f, 0.03f); icon("eye", 0.14f, 0.5f, 0.12f, at = 0.25f); icon("hands", 0.34f, 0.5f, 0.12f, at = 0.4f); grave(0.56f, 0.92f, 0.13f, 0.5f, out(0.65f)); man(0.56f, 0.92f, 0.18f, 0.66f, 0xFFE8E0D0); tag(0, 0.5f, 0.3f, 0.65f); beam(0.8f, 0.46f, 0.7f, 0.7f); tag(1, 0.5f, 0.14f, 0.75f, gold = true) },
    { light(0.82f, 0.5f, r = 0.03f); voice(0.72f, 0.48f, 0.1f, at = 0.15f, k = out(0.45f)); men(12, 0.06f, 0.6f, 0.93f, 0.16f, 0.1f, 0xFFE0D6C0, arms = go(0.5f, 0.65f)); tag(0, 0.32f, 0.44f, 0.45f); tag(1, 0.34f, 0.24f, 0.65f, gold = true) },
    { light(0.88f, 0.52f, r = 0.028f); for (i in 0..5) sit(0.08f + 0.075f * i, 0.94f, 0.14f, c = 0xFFE0D6C0, face = 1f); beam(0.6f, 0.4f, 0.2f); glow(0.6f, lerp(0.1f, 0.5f, go(0.25f, 0.9f)), 0.2f, k = 0.9f, at = 0.2f); table(0.6f, lerp(0.1f, 0.5f, go(0.25f, 0.9f)), 0.24f, 0.2f); tag(0, 0.36f, 0.24f, 0.35f, gold = true) },
    { light(0.84f, 0.5f, r = 0.03f); dua(0.84f, 0.3f, 0.09f, 0.05f); table(0.44f, 0.92f, 0.3f, 0.3f); for (i in 0..2) { sit(0.12f + 0.09f * i, 0.96f, 0.13f, c = 0xFFE0D6C0, face = 1f); sit(0.6f + 0.08f * i, 0.96f, 0.13f, c = 0xFFE0D6C0) }; tag(0, 0.44f, 0.4f, 0.35f, gold = true); glow(0.1f, 0.2f, 0.12f, 0xFFFF7A4A, 0.6f, 0.7f); tag(1, 0.2f, 0.2f, 0.72f) })

//@ pr-is-raf : تآمر أعداء عيسى ; شبه لهم|غيره ; رفعه الله إليه|حي في السماء ; حكما عدلا|فيكسر الصليب
internal fun DrawScope.prisrafScene(a: ArtCtx) = tale(a, "prisraf", Land.Night, 0.84f,
    { house(0.72f, 0.9f, 0.32f, lit = 1f, c = 0xFF8A7A6A); light(0.72f, 0.56f, r = 0.026f); men(8, lerp(-0.2f, 0.04f, p), lerp(0.24f, 0.48f, p), 0.94f, 0.18f, c = 0xFF1E1A26); for (i in 0..2) fire(0.12f + 0.14f * i, 0.56f, 0.05f, 0.1f); tag(0, 0.34f, 0.24f, 0.25f) },
    { men(8, 0.02f, 0.44f, 0.94f, 0.17f, c = 0xFF1E1A26); man(0.62f, 0.94f, 0.2f, 0.1f, 0xFF5A5A5A); for (i in 0..2) tagq(0.56f + 0.06f * i, 0.46f, 0.35f + 0.05f * i); tag(1, 0.64f, 0.3f, 0.75f); no(0.62f, 0.66f, 0.07f, 0.72f); tag(0, 0.26f, 0.4f, 0.4f, gold = true) },
    { beam(0.5f, 0.3f, 0.02f); glow(0.5f, 0.1f, 0.3f, 0xFFFFF0C8, 0.9f, 0.1f); light(0.5f, lerp(0.8f, 0.2f, go(0.05f, 0.75f)), r = 0.03f); for (i in 0..3) angel(0.32f + 0.12f * i, 0.24f + 0.04f * (i % 2), 0.013f, 0.4f, if (i in 1..2) 0f else 1f); town(0.5f, 0.9f, 0.7f, 6, lit = 1f, c = 0xFF5A5468); tag(0, 0.78f, 0.44f, 0.2f, gold = true); tag(1, 0.24f, 0.44f, 0.65f) },
    { place(Land.Dawn, 0.84f); town(0.5f, 0.88f, 0.8f, 6); line(0.64f, 0.8f, 0.64f, 0.44f, 0.022f, 0xFFE8E0D0, 0f, 0.1f); hill(0.64f, 0.45f, 0.05f, 0.03f, 0xFFE8E0D0); light(0.64f, lerp(0.02f, 0.38f, go(0.05f, 0.5f)), r = 0.03f); balance(0.2f, 0.74f, 0.2f, 0f, 0.4f); tag(0, 0.22f, 0.24f, 0.45f, gold = true); run { val q = go(0.62f, 0.85f); line(0.86f, 0.54f - 0.02f * q, 0.86f, 0.66f - 0.03f * q, 0.014f, 0xFF7A5232, 0.5f, 0.54f); line(0.86f + 0.03f * q, 0.67f + 0.04f * q, 0.86f - 0.02f * q, 0.8f + 0.03f * q, 0.014f, 0xFF7A5232, 0.5f, 0.54f); line(0.8f, 0.61f + 0.05f * q, 0.92f, 0.61f - 0.05f * q, 0.014f, 0xFF7A5232, 0.5f, 0.54f) }; tag(1, 0.84f, 0.4f, 0.62f); coins(0.4f, 0.96f, 6, 0.018f, 0.8f); coins(0.48f, 0.96f, 5, 0.018f, 0.84f) })
