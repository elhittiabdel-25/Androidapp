package app.usulcards.ui

import androidx.compose.ui.graphics.drawscope.DrawScope
import kotlin.math.sin

/* Wave 212 (2026-12-30): «هود وصالح ولوط وشعيب» and «إبراهيم وإسماعيل». Four beats a card; tags in the //@ lines (tools/scenes/tales.py). */

//@ pr-hud-ad : علامة للهو|القصور ; بطشوا جبارين|من أشد منا ; هود|سفيه كاذب ; توكل على ربه
internal fun DrawScope.prhudadScene(a: ArtCtx) = tale(a, "prhudad", Land.Day, 0.8f,
    { for (i in 0..3) { hill(0.14f + 0.24f * i, 0.82f, 0.22f, 0.07f, 0xFFB8894E); line(0.14f + 0.24f * i, 0.7f, 0.14f + 0.24f * i, 0.4f, 0.022f, 0xFF8A6A48, 0.08f + 0.06f * i, 0.3f + 0.06f * i) }; tag(0, 0.3f, 0.24f, 0.12f); town(0.52f, 0.94f, 0.8f, 5, 0.5f, 0f, 0xFFD8B070); tag(1, 0.72f, 0.24f, 0.55f) },
    { town(0.5f, 0.74f, 0.9f, 6, c = 0xFFC9A062); for (i in 0..3) man(0.2f + 0.2f * i, 0.94f, 0.26f, 0.04f * i, 0xFF6A2E2A, arms = if (i % 2 == 0) 0.8f else 0f); sword(0.88f, 0.6f, 0.2f, 20f, 0.2f); tag(0, 0.28f, 0.14f, 0.1f); tag(1, 0.7f, 0.14f, 0.55f, gold = true) },
    { nabi(0, 0.8f, 0.52f, 0.02f, 0.028f); beam(0.8f, 0.5f, 0.05f, 0.7f); voice(0.7f, 0.5f, 0.12f, at = 0.2f, k = out(0.55f)); men(5, 0.1f, 0.46f, 0.86f, 0.2f, c = 0xFF6A2E2A, arms = 0.5f); voice(0.5f, 0.5f, 0.1f, 1f, 0.6f, 0xFFE8A0A0); tag(1, 0.3f, 0.2f, 0.62f) },
    { for (k in 0..1) men(4, if (k == 0) 0.06f else 0.68f, if (k == 0) 0.32f else 0.94f, 0.86f, 0.18f, c = 0xFF6A2E2A, arms = 0.7f); light(0.5f, 0.56f, r = 0.032f); ring(0.5f, 0.56f, 0.13f, at = 0.4f); rays(0.5f, 0.02f, 0.4f, at = 0.4f); tag(0, 0.5f, 0.2f, 0.55f, gold = true) })

//@ pr-hud-rih : سحاب|مطر قادم ; ريحا|سبع ليال ; جذوع نخل|إلا المساكن ; سحابا فيه مطر|لعله كما قال قوم عاد
internal fun DrawScope.prhudrihScene(a: ArtCtx) = tale(a, "prhudrih", Land.Day, 0.8f,
    { town(0.76f, 0.84f, 0.42f, 4, c = 0xFFC9A062); men(4, 0.4f, 0.6f, 0.9f, 0.13f, 0.1f, 0xFF6A2E2A, arms = 1f); for (i in 0..3) cloud(lerp(-0.2f, 0.12f, p) + 0.12f * i, 0.2f + 0.05f * (i % 2), 0.12f, 0xFF3E4654); tag(0, 0.22f, 0.46f, 0.08f); tag(1, 0.66f, 0.3f, 0.65f, gold = true) },
    { place(Land.Storm, 0.8f); wind(0.45f, 0f, 1.6f, 0xFFD8C8A0); wind(0.6f, 0f, 1.6f, 0xFFD8C8A0); town(0.76f, 0.84f, 0.42f, 4, c = 0xFF8A7458); for (i in 0..3) man(0.16f + 0.14f * i, 0.86f, 0.15f, c = 0xFF6A2E2A, lean = 0.4f + 0.1f * sin(t * 6f + i)); tag(0, 0.26f, 0.18f, 0.12f); for (i in 0..6) moon(0.3f + 0.075f * i, 0.36f, 0.013f, 0.5f + 0.05f * i); tag(1, 0.72f, 0.18f, 0.6f) },
    { place(Land.Dusk, 0.8f); town(0.74f, 0.82f, 0.44f, 4, c = 0xFF9A7E5A); for (i in 0..4) line(0.08f + 0.1f * i, 0.92f - 0.03f * (i % 2), 0.16f + 0.1f * i, 0.9f - 0.03f * (i % 2), 0.028f, 0xFF4E3626, 0.02f * i, 0.2f); tag(0, 0.28f, 0.7f, 0.2f); tag(1, 0.74f, 0.4f, 0.65f) },
    { place(Land.Storm, 0.86f); for (i in 0..4) cloud(0.1f + 0.2f * i, 0.14f, 0.12f, 0xFF39424E); rasul(lerp(0.32f, 0.68f, 0.5f + 0.5f * sin(p * 14f)), 0.56f); tag(0, 0.5f, 0.34f, 0.1f); tag(1, 0.5f, 0.93f, 0.6f, gold = true) })

//@ pr-salih-naqa : من الجبال بيوتا|صالحا ; ناقة|يوما ; اتركوها تأكل ; المستكبرون|الضعفاء|مؤمنون
internal fun DrawScope.prsalihnaqaScene(a: ArtCtx) = tale(a, "prsalihnaqa", Land.Dawn, 0.82f,
    { cut(0.3f, 0.86f, 0.52f); cut(0.7f, 0.86f, 0.44f, 0.08f); tag(0, 0.46f, 0.18f, 0.15f); nabi(1, 0.9f, 0.56f, 0.6f, 0.026f) },
    { cut(0.86f, 0.86f, 0.4f); well(0.3f, 0.9f, 0.16f); camel(0.56f, 0.9f, 0.34f, 0.2f, 0xFFB07C4C); glow(0.56f, 0.56f, 0.2f, k = 0.5f, at = 0.2f); tag(0, 0.6f, 0.2f, 0.25f, gold = true); sun(0.12f, 0.2f, 0.035f, 0.5f); tag(1, 0.2f, 0.4f, 0.55f) },
    { cut(0.86f, 0.86f, 0.4f); for (i in 0..5) plant(0.12f + 0.08f * i, 0.92f, 0.06f, 1f); camel(0.44f, 0.9f, 0.34f, c = 0xFFB07C4C); ring(0.44f, 0.64f, 0.23f, at = 0.35f); tag(0, 0.44f, 0.16f, 0.2f, gold = true) },
    { cut(0.5f, 0.76f, 0.4f); men(3, 0.08f, 0.24f, 0.9f, 0.24f, c = 0xFF6A2E2A); tag(0, 0.17f, 0.3f, 0.12f); voice(0.32f, 0.56f, 0.1f, 1f, 0.2f, 0xFFE8A0A0); men(5, 0.66f, 0.94f, 0.92f, 0.14f, c = 0xFF4A6A5A); tag(1, 0.8f, 0.46f, 0.3f); glow(0.8f, 0.76f, 0.16f, at = 0.7f); tag(2, 0.8f, 0.26f, 0.72f, gold = true) })

//@ pr-salih-sayha : فعقر الناقة|ثلاثة أيام ; تسعة مفسدين|ليلا ; الصيحة|هامدين ; من بئر الناقة|يهريقوا
internal fun DrawScope.prsalihsayhaScene(a: ArtCtx) = tale(a, "prsalihsayha", Land.Dusk, 0.82f,
    { cut(0.84f, 0.86f, 0.4f); camel(0.48f, 0.9f, 0.32f, c = 0xFFB07C4C, k = out(0.42f)); man(0.16f, 0.9f, 0.2f, 0.05f, 0xFF6A2E2A, arms = 1f); sword(0.27f, 0.6f, 0.18f, 50f, 0.12f); tag(0, 0.34f, 0.2f, 0.2f); for (i in 0..2) sun(0.4f + 0.14f * i, 0.42f, 0.036f, 0.6f + 0.08f * i); tag(1, 0.54f, 0.62f, 0.65f, gold = true) },
    { place(Land.Night, 0.82f); house(0.82f, 0.86f, 0.24f, lit = 1f); moon(0.14f, 0.18f, 0.03f); for (i in 0 until 9) man(lerp(-0.1f, 0.2f, p) + 0.055f * i, 0.9f, 0.15f, 0.02f * i, 0xFF1E1A26, lean = -0.12f, walk = t * 5f + i); tag(0, 0.34f, 0.44f, 0.2f); tag(1, 0.3f, 0.2f, 0.6f) },
    { place(Land.Smoke, 0.82f); cut(0.3f, 0.86f, 0.5f); cut(0.68f, 0.86f, 0.44f); for (i in 0..4) ring(0.5f, 0.08f, 0.1f + 0.5f * fract(t * 0.5f + 0.2f * i), 0xFFFFC890, 0f, 0.006f, 0.6f); tag(0, 0.5f, 0.2f, 0.25f, gold = true); for (i in 0..4) lying(0.12f + 0.17f * i, 0.93f, 0.1f, 0.5f + 0.04f * i, 0xFF2A1E22); tag(1, 0.5f, 0.66f, 0.58f) },
    { place(Land.Day, 0.8f); cut(0.86f, 0.84f, 0.34f); rasul(0.43f, 0.2f); well(0.2f, 0.88f, 0.16f); no(0.2f, 0.62f, 0.045f, 0.35f); tag(1, 0.2f, 0.44f, 0.4f); well(0.66f, 0.88f, 0.16f, 0.6f); yes(0.66f, 0.64f, 0.04f, 0.8f); tag(0, 0.66f, 0.5f, 0.75f, gold = true) })

//@ pr-lut-duyuf : لوط|بالإخراج ; ضيوف|يوم عصيب ; مسرعين إلى بابه ; ملائكة
internal fun DrawScope.prlutduyufScene(a: ArtCtx) = tale(a, "prlutduyuf", Land.Dusk, 0.82f,
    { town(0.24f, 0.84f, 0.42f, 4); men(4, 0.1f, 0.4f, 0.92f, 0.17f, c = 0xFF5A2A3E, arms = 0.7f); nabi(0, 0.76f, 0.52f, r = 0.028f); voice(0.66f, 0.5f, 0.12f, at = 0.1f, k = out(0.55f)); way(0.78f, 0.68f, 0.98f, 0.8f, 0.6f, 0.9f, 0xFFE8A0A0); tag(1, 0.82f, 0.88f, 0.65f) },
    { house(0.72f, 0.88f, 0.36f, lit = 1f); light(0.72f, 0.46f, r = 0.024f); men(3, lerp(0.02f, 0.3f, go(0f, 0.6f)), lerp(0.2f, 0.48f, go(0f, 0.6f)), 0.9f, 0.18f, c = 0xFFE4DCC8); tag(0, 0.34f, 0.44f, 0.15f); tag(1, 0.72f, 0.16f, 0.5f, gold = true) },
    { place(Land.Night, 0.82f); house(0.8f, 0.88f, 0.36f, lit = 1f); light(0.6f, 0.62f, r = 0.024f); for (i in 0 until 7) man(lerp(-0.2f, 0.04f, p) + 0.07f * i, 0.92f, 0.17f, c = 0xFF2A1E2E, lean = -0.2f, arms = 0.8f, walk = t * 9f + i); fire(0.12f, 0.52f, 0.05f); fire(0.34f, 0.5f, 0.05f); tag(0, 0.34f, 0.24f, 0.1f) },
    { place(Land.Night, 0.82f); house(0.5f, 0.92f, 0.56f, lit = 1f); light(0.5f, 0.3f, r = 0.022f); for (i in 0..2) { man(0.36f + 0.14f * i, 0.92f, 0.2f, c = 0xFFE4DCC8, k = out(0.35f)); angel(0.36f + 0.14f * i, 0.7f, 0.024f, 0.35f) }; tag(0, 0.5f, 0.52f, 0.45f, gold = true) })

//@ pr-lut-subh : في جوف الليل|لا يلتفت ; امرأته|الصبح ; عاليها سافلها|حجارة ; بيت واحد|بسحر
internal fun DrawScope.prlutsubhScene(a: ArtCtx) = tale(a, "prlutsubh", Land.Night, 0.84f,
    { town(0.8f, 0.86f, 0.36f, 4, lit = 1f, c = 0xFF6A5C6A); moon(0.12f, 0.16f, 0.03f); light(lerp(0.6f, 0.24f, p), 0.7f, r = 0.024f); for (i in 0..1) woman(lerp(0.68f, 0.34f, p) + 0.07f * i, 0.92f, 0.13f, c = 0xFF4A4A78, lean = -0.05f); way(0.62f, 0.94f, 0.06f, 0.94f, 0f, 0.9f); tag(0, 0.5f, 0.24f, 0.15f); tag(1, 0.3f, 0.44f, 0.6f, gold = true) },
    { town(0.76f, 0.86f, 0.42f, 4, lit = 1f, c = 0xFF6A5C6A); light(0.14f, 0.7f, r = 0.022f); woman(0.5f, 0.92f, 0.17f, 0.05f, 0xFF5A3040); tag(0, 0.5f, 0.42f, 0.12f); way(0.54f, 0.94f, 0.7f, 0.94f, 0.2f, 0.5f, 0xFFE8A0A0); glow(0.08f, 0.84f, 0.3f, 0xFFFFB070, 0.9f, 0.6f); tag(1, 0.18f, 0.3f, 0.65f, gold = true) },
    { place(Land.Smoke, 0.88f); sun(0.12f, 0.24f, 0.04f); town(0.56f, lerp(0.86f, 0.5f, go(0.05f, 0.4f)), 0.5f, 5, c = 0xFF9A7A58, flip = go(0.25f, 0.6f)); tag(0, 0.56f, 0.14f, 0.3f); for (i in 0 until 16) { val q = fract(t * 0.7f + i * 0.13f); stones(0.26f + 0.04f * i, lerp(0.1f, 0.94f, q), 1, 0.022f, 0.6f, 0xFFC87A48) }; tag(1, 0.86f, 0.44f, 0.65f) },
    { place(Land.Dawn, 0.84f); house(0.36f, 0.88f, 0.24f, lit = 1f); glow(0.36f, 0.7f, 0.2f, k = 0.7f); tag(0, 0.36f, 0.32f, 0.15f, gold = true); light(lerp(0.44f, 0.74f, go(0.4f, 0.95f)), 0.68f, r = 0.026f); way(0.44f, 0.9f, 0.9f, 0.76f, 0.4f, 0.9f); tag(1, 0.76f, 0.34f, 0.6f) })

//@ pr-shuayb-mizan : إذا اشترى|نقص الكيل ; شعيب|بالعدل ; فسخروا من صلاته ; إلا الإصلاح
internal fun DrawScope.prshuaybmizanScene(a: ArtCtx) = tale(a, "prshuaybmizan", Land.Hall, 0.84f,
    { balance(0.5f, 0.9f, 0.4f, lerp(0.5f, -0.5f, go(0.5f, 0.75f)), 0f); man(0.16f, 0.92f, 0.24f, c = 0xFF4A4A5E); man(0.84f, 0.92f, 0.24f, c = 0xFF6A3E2A, arms = 0.5f); sack(0.68f, 0.94f, 0.12f, 0.1f); coins(0.3f, 0.94f, 5, 0.02f, 0.15f); tag(0, 0.3f, 0.22f, 0.1f); tag(1, 0.7f, 0.22f, 0.6f, gold = true) },
    { nabi(0, 0.8f, 0.44f, 0.03f, 0.03f); voice(0.7f, 0.42f, 0.14f, at = 0.15f); balance(0.36f, 0.9f, 0.4f, lerp(-0.5f, 0f, go(0.4f, 0.8f))); glow(0.36f, 0.5f, 0.2f, k = 0.6f, at = 0.7f); tag(1, 0.36f, 0.2f, 0.75f, gold = true) },
    { light(0.82f, 0.56f, r = 0.028f); icon("mat", 0.82f, 0.86f, 0.14f); men(5, 0.1f, 0.54f, 0.92f, 0.22f, c = 0xFF6A3E2A, arms = 0.7f); voice(0.62f, 0.5f, 0.12f, 1f, 0.15f, 0xFFE8A0A0); tag(0, 0.34f, 0.24f, 0.15f) },
    { light(0.72f, 0.46f, r = 0.03f); balance(0.32f, 0.9f, 0.34f, 0f); glow(0.5f, 0.5f, 0.34f, k = 0.5f, at = 0.3f); tag(0, 0.5f, 0.2f, 0.45f, gold = true) })

//@ pr-shuayb-zulla : لرجمناك|شعيب ; قطعا من السماء ; ظلة فوقهم ; الرجفة|لم يقيموا فيها
internal fun DrawScope.prshuaybzullaScene(a: ArtCtx) = tale(a, "prshuaybzulla", Land.Day, 0.82f,
    { nabi(1, 0.8f, 0.52f, r = 0.028f); men(5, 0.1f, 0.5f, 0.9f, 0.2f, c = 0xFF6A3E2A, arms = 1f); for (i in 0..4) stones(0.17f + 0.1f * i, 0.62f, 1, 0.03f, 0.2f + 0.05f * i, 0xFF7A6A5A); tag(0, 0.3f, 0.26f, 0.2f) },
    { light(0.84f, 0.6f, r = 0.026f); men(5, 0.1f, 0.54f, 0.9f, 0.2f, c = 0xFF6A3E2A, arms = 1f); for (i in 0..3) icon("cloud", 0.2f + 0.16f * i, 0.2f + 0.05f * (i % 2), 0.1f, at = 0.2f + 0.08f * i); tag(0, 0.42f, 0.44f, 0.4f) },
    { dark(0.45f, 0.35f); for (i in 0..4) cloud(0.18f + 0.13f * i, lerp(-0.1f, 0.2f, go(0f, 0.4f)) + 0.04f * (i % 2), 0.13f, 0xFF2A2226); men(6, 0.12f, 0.64f, 0.9f, 0.18f, c = 0xFF5A3426); tag(0, 0.42f, 0.44f, 0.3f, gold = true); for (i in 0..5) { val q = fract(t * 0.8f + 0.17f * i); if (p > 0.5f) glow(0.16f + 0.1f * i, lerp(0.26f, 0.86f, q), 0.03f, 0xFFFF7A3A, 1f, 0.5f) } },
    { place(Land.Dusk, 0.82f); town(0.4f + 0.004f * sin(t * 40f) * (1f - p), 0.86f, 0.6f, 5, c = 0xFF8A7056); for (i in 0..5) lying(0.14f + 0.11f * i, 0.95f, 0.08f, 0.2f, 0xFF2A1E22); tag(0, 0.3f, 0.36f, 0.1f); tag(1, 0.4f, 0.18f, 0.4f); light(0.88f, 0.66f, 0.6f, 0.026f); men(3, 0.8f, 0.96f, 0.94f, 0.1f, 0.65f, 0xFF4A6A5A) })

//@ pr-ib-kawkab : الكواكب والأصنام|إبراهيم ; كوكب|غاب ; القمر|الشمس ; خلق السماوات والأرض
internal fun DrawScope.pribkawkabScene(a: ArtCtx) = tale(a, "pribkawkab", Land.Night, 0.84f,
    { for (i in 0..2) { idol(0.12f + 0.14f * i, 0.88f, 0.12f); sujud(0.15f + 0.14f * i, 0.97f, 0.1f, 1f, 0.15f) }; for (i in 0..4) star(0.1f + 0.1f * i, 0.18f + 0.06f * (i % 2), 0.01f, 0.05f * i); tag(0, 0.28f, 0.46f, 0.3f); nabi(1, 0.8f, 0.56f, 0.4f, 0.028f) },
    { light(0.8f, 0.6f, r = 0.026f); men(4, 0.08f, 0.32f, 0.92f, 0.16f, c = 0xFF2A2A44); star(0.5f, lerp(0.2f, 0.92f, go(0.45f, 0.9f)), 0.032f, 0f, out(0.82f)); tag(0, 0.5f, 0.36f, 0.12f, k = out(0.5f)); tag(1, 0.5f, 0.5f, 0.6f, gold = true) },
    { val q = go(0.45f, 0.6f); if (q > 0.5f) setDay(); light(0.82f, 0.62f, r = 0.026f); men(4, 0.08f, 0.32f, 0.92f, 0.16f, c = 0xFF2A2A44); moon(0.5f, lerp(0.18f, 1.1f, go(0.15f, 0.45f)), 0.06f); tag(0, 0.26f, 0.24f, 0.08f, k = out(0.45f)); sun(0.5f, lerp(0.16f, 1.15f, go(0.68f, 1f)), 0.085f, 0.5f); tag(1, 0.74f, 0.24f, 0.52f, gold = true) },
    { place(Land.Dawn, 0.84f); mount(0.2f, 0.88f, 0.34f, 0xFF7A5A5A); tree(0.88f, 0.9f, 0.2f); light(0.5f, 0.66f, r = 0.03f); rays(0.5f, 0f, 0.6f, at = 0.2f); for (i in 0..5) star(0.1f + 0.16f * i, 0.12f + 0.05f * (i % 2), 0.008f); tag(0, 0.5f, 0.32f, 0.5f, gold = true) })

//@ pr-ib-abuh : أباه آزر|إبراهيم ; يا أبت|حجرا لا يسمعه ; بالرجم|يهجره ; سلام عليك
internal fun DrawScope.pribabuhScene(a: ArtCtx) = tale(a, "pribabuh", Land.Hall, 0.86f,
    { man(0.24f, 0.92f, 0.28f, c = 0xFF5A4038); idol(0.44f, 0.9f, 0.13f); tag(0, 0.24f, 0.3f, 0.35f); nabi(1, 0.78f, 0.54f, r = 0.03f); way(0.72f, 0.62f, 0.34f, 0.62f, 0.4f, 0.9f) },
    { man(0.2f, 0.92f, 0.28f, c = 0xFF5A4038); idol(0.42f, 0.9f, 0.15f); light(0.82f, 0.56f, r = 0.03f); for (i in 0..3) voice(0.74f - 0.07f * i, 0.54f, 0.06f, at = 0.05f + 0.1f * i); tag(0, 0.7f, 0.24f, 0.08f, gold = true); tag(1, 0.4f, 0.4f, 0.6f) },
    { man(0.22f, 0.92f, 0.3f, c = 0xFF7A2E2A, arms = 1f); light(0.82f, 0.56f, r = 0.026f); stones(0.36f, 0.6f, 1, 0.045f, 0.15f, 0xFF8A7A6A); voice(0.42f, 0.44f, 0.12f, 1f, 0.05f, 0xFFE8A0A0); tag(0, 0.36f, 0.22f, 0.15f); way(0.84f, 0.76f, 0.99f, 0.9f, 0.55f, 0.95f, 0xFFE8A0A0); tag(1, 0.78f, 0.24f, 0.6f) },
    { man(0.2f, 0.92f, 0.28f, c = 0xFF5A4038); light(lerp(0.7f, 0.86f, go(0.4f, 0.95f)), 0.56f, r = 0.03f); voice(0.6f, 0.54f, 0.14f, at = 0.05f, k = out(0.5f)); glow(0.5f, 0.5f, 0.3f, k = 0.5f, at = 0.1f); tag(0, 0.54f, 0.26f, 0.12f, gold = true) })

//@ pr-ib-asnam : أصنامهم|ألا تأكلون|إبراهيم ; قطعا|أكبرها ; من فعل هذا|اسألوهم ; لا ينطقون
internal fun DrawScope.pribasnamScene(a: ArtCtx) = tale(a, "pribasnam", Land.Hall, 0.84f,
    { for (i in 0..4) idol(0.12f + 0.12f * i, 0.86f, 0.1f + (if (i == 2) 0.07f else 0f), c = 0xFF8E8880); for (i in 0..2) table(0.18f + 0.18f * i, 0.95f, 0.12f, 0.1f); nabi(2, 0.84f, 0.5f, 0.05f, 0.028f); tag(0, 0.34f, 0.22f, 0.12f); voice(0.75f, 0.5f, 0.1f, at = 0.55f); tag(1, 0.72f, 0.24f, 0.6f, gold = true) },
    { for (i in 0..4) if (i != 2) { idol(0.12f + 0.12f * i, 0.86f, 0.1f, c = 0xFF8E8880, k = out(0.2f + 0.08f * i, 0.04f)); stones(0.12f + 0.12f * i, 0.9f, 6, 0.032f, 0.22f + 0.08f * i, 0xFF8E8880) }; idol(0.36f, 0.86f, 0.17f, c = 0xFF8E8880); light(lerp(0.2f, 0.84f, go(0.1f, 0.65f)), 0.5f, r = 0.026f); tag(0, 0.6f, 0.24f, 0.3f); ring(0.36f, 0.66f, 0.13f, at = 0.7f); tag(1, 0.36f, 0.18f, 0.72f, gold = true) },
    { idol(0.36f, 0.86f, 0.19f, c = 0xFF8E8880); for (i in listOf(0, 1, 3, 4)) stones(0.12f + 0.12f * i, 0.9f, 6, 0.032f, c = 0xFF8E8880); men(3, 0.02f, 0.18f, 0.96f, 0.2f, 0.05f, 0xFF5A3A2E, arms = 1f); tag(0, 0.2f, 0.24f, 0.1f); light(0.82f, 0.5f, r = 0.028f); way(0.76f, 0.52f, 0.44f, 0.56f, 0.45f, 0.75f); tag(1, 0.68f, 0.24f, 0.6f, gold = true) },
    { idol(0.5f, 0.88f, 0.26f, c = 0xFF8E8880); men(3, 0.06f, 0.26f, 0.96f, 0.2f, c = 0xFF5A3A2E); for (i in 0..2) tagq(0.1f + 0.08f * i, 0.34f, 0.1f + 0.08f * i); light(0.86f, 0.5f, r = 0.028f); no(0.5f, 0.4f, 0.04f, 0.6f); tag(0, 0.5f, 0.2f, 0.6f, gold = true) })

//@ pr-ib-nar : جحيما ; حسبنا الله ونعم الوكيل|إبراهيم ; بردا وسلاما ; محمد ﷺ
internal fun DrawScope.pribnarScene(a: ArtCtx) = tale(a, "pribnar", Land.Smoke, 0.84f,
    { wall(0.5f, 0.94f, 0.6f, 3, go(0f, 0.4f), c = 0xFF7A5238); for (i in 0..5) fire(0.28f + 0.088f * i, 0.78f, 0.14f + 0.06f * (i % 2), 0.3f + 0.05f * i); men(3, 0.02f, 0.14f, 0.94f, 0.16f, c = 0xFF2A1A1E); tag(0, 0.5f, 0.2f, 0.45f) },
    { for (i in 0..6) fire(0.2f + 0.1f * i, 0.94f, 0.24f + 0.07f * (i % 2)); light(0.5f, lerp(0.16f, 0.6f, go(0.05f, 0.5f)), r = 0.03f); tag(0, 0.5f, 0.86f, 0.4f, gold = true) },
    { val q = go(0.1f, 0.55f); for (i in 0..6) fire(0.2f + 0.1f * i, 0.94f, 0.24f + 0.07f * (i % 2), c = if (q > 0.5f) 0xFF7FB8E8 else 0xFFFF9A3C, k = 1f - 0.45f * q); glow(0.5f, 0.6f, 0.36f, 0xFFA8D8F0, q); light(lerp(0.5f, 0.8f, go(0.7f, 1f)), 0.56f, r = 0.034f); beam(0.5f, 0.5f, 0.05f); tag(0, 0.5f, 0.2f, 0.35f, gold = true) },
    { place(Land.Night, 0.84f); rasul(0.5f, 0.44f); men(8, 0.02f, 0.3f, 0.92f, 0.13f, 0.1f, 0xFF2A1A2A); men(8, 0.7f, 0.98f, 0.92f, 0.13f, 0.1f, 0xFF2A1A2A); ring(0.5f, 0.44f, 0.18f, at = 0.5f); tagless() })

//@ pr-ib-malik : ملك أطغاه ملكه|إبراهيم ; أنا أحيي وأميت ; من المشرق|من المغرب ; وبهت
internal fun DrawScope.pribmalikScene(a: ArtCtx) = tale(a, "pribmalik", Land.Hall, 0.86f,
    { seat(0.24f, 0.92f, 0.3f); man(0.24f, 0.88f, 0.22f, c = 0xFF7A2E48); icon("crown", 0.24f, 0.42f, 0.08f); tag(0, 0.26f, 0.22f, 0.12f); nabi(1, 0.8f, 0.54f, 0.2f, 0.03f); voice(0.7f, 0.52f, 0.12f, at = 0.5f) },
    { seat(0.24f, 0.92f, 0.3f); man(0.24f, 0.88f, 0.22f, c = 0xFF7A2E48, arms = 1f); icon("crown", 0.24f, 0.42f, 0.08f); voice(0.36f, 0.54f, 0.12f, 1f, 0.05f, 0xFFE8A0A0); tag(0, 0.36f, 0.22f, 0.12f); man(0.52f, 0.94f, 0.16f, 0.5f, 0xFF5A5A5A); man(0.68f, 0.94f, 0.16f, 0.6f, 0xFF5A5A5A); no(0.52f, 0.5f, 0.03f, 0.65f); yes(0.68f, 0.5f, 0.03f, 0.75f); light(0.88f, 0.54f, r = 0.026f) },
    { place(Land.Dawn, 0.84f); light(0.62f, 0.62f, r = 0.028f); sun(0.86f, lerp(0.92f, 0.5f, go(0.2f, 0.55f)), 0.05f); tag(0, 0.84f, 0.26f, 0.35f, gold = true); man(0.3f, 0.92f, 0.2f, c = 0xFF7A2E48, arms = go(0.6f, 0.9f)); icon("crown", 0.3f, 0.5f, 0.06f); ring(0.1f, 0.6f, 0.05f, 0xFFE8A0A0, 0.65f); tag(1, 0.16f, 0.26f, 0.65f) },
    { seat(0.24f, 0.92f, 0.3f); man(0.24f, 0.88f, 0.22f, c = 0xFF7A2E48, lean = 0.1f); icon("crown", 0.24f + 0.12f * go(0.2f, 0.6f), lerp(0.42f, 0.8f, go(0.2f, 0.6f)), 0.07f); men(6, 0.46f, 0.76f, 0.94f, 0.14f, c = 0xFF6A5A4A); light(0.88f, 0.5f, r = 0.03f); tag(0, 0.42f, 0.24f, 0.4f, gold = true) })

//@ pr-ib-sara : جبار|إبراهيم|سارة ; فأخذ|فأطلق ; أو أشد|بشيطان ; هاجر|يصلي
internal fun DrawScope.pribsaraScene(a: ArtCtx) = tale(a, "pribsara", Land.Dusk, 0.84f,
    { town(0.22f, 0.86f, 0.36f, 3); seat(0.22f, 0.94f, 0.18f); tag(0, 0.22f, 0.4f, 0.4f); nabi(1, 0.84f, 0.52f, r = 0.028f); lady(0, 2, 0.7f, 0.92f - 0.12f); way(0.34f, 0.8f, 0.66f, 0.84f, 0.6f, 0.95f, 0xFFE8A0A0) },
    { place(Land.Hall, 0.86f); seat(0.18f, 0.92f, 0.26f); man(0.3f, 0.94f, 0.25f, c = 0xFF7A2E48, arms = go(0.05f, 0.25f)); lady(0, 2, 0.72f, 0.94f - 0.12f); ring(0.36f, 0.62f, 0.09f, 0xFFE8A0A0, 0.28f, 0.01f, out(0.75f)); tag(0, 0.34f, 0.24f, 0.3f); dua(0.72f, 0.4f, 0.09f, 0.55f); tag(1, 0.72f, 0.18f, 0.78f, gold = true) },
    { place(Land.Hall, 0.86f); seat(0.18f, 0.92f, 0.26f); man(0.3f, 0.94f, 0.25f, c = 0xFF7A2E48, arms = 1f - go(0.4f, 0.6f)); lady(0, 2, 0.72f, 0.94f - 0.12f); for (i in 0..2) ring(0.36f, 0.62f, 0.07f + 0.03f * i, 0xFFE8A0A0, 0.05f, 0.009f, out(0.45f)); tag(0, 0.34f, 0.24f, 0.12f); glow(0.72f, 0.64f, 0.2f, k = 0.7f); man(0.5f, 0.94f, 0.18f, 0.6f, 0xFF4A3A2E); tag(1, 0.52f, 0.36f, 0.75f) },
    { lady(0, 2, 0.5f, 0.92f - 0.12f); lady(3, 0, 0.38f, 0.92f - 0.12f, 0.1f); glow(0.38f, 0.8f, 0.12f, at = 0.15f); light(0.8f, 0.6f, r = 0.028f); icon("mat", 0.8f, 0.9f, 0.14f); tag(1, 0.8f, 0.34f, 0.45f) })

//@ pr-ib-hajar : ولا ماء|هاجر ; جرابا فيه تمر|وسقاء فيه ماء|إبراهيم ; آلله الذي أمرك بهذا ; إذا لا يضيعنا
internal fun DrawScope.pribhajarScene(a: ArtCtx) = tale(a, "pribhajar", Land.Day, 0.84f,
    { mount(0.14f, 0.86f, 0.4f, 0xFF9A7650); mount(0.88f, 0.86f, 0.36f, 0xFF8E6C4A); hill(0.5f, 0.86f, 0.16f, 0.03f, 0xFFB08050); lady(0, 1, 0.44f, 0.94f - 0.12f, 0.1f); baby(0.52f, 0.92f, 0.05f, 0.15f); tag(0, 0.5f, 0.24f, 0.65f, gold = true) },
    { mount(0.88f, 0.86f, 0.36f, 0xFF8E6C4A); lady(0, 1, lerp(0.3f, 0.42f, go(0.5f, 1f)), 0.92f - 0.12f); dates(0.14f, 0.9f, 0.09f, 0.08f); tag(0, 0.16f, 0.66f, 0.1f); icon("cup", 0.24f, 0.9f, 0.06f, at = 0.22f); tag(1, 0.2f, 0.5f, 0.25f); nabi(2, lerp(0.5f, 0.86f, go(0.35f, 1f)), 0.6f, r = 0.026f); voice(0.5f, 0.58f, 0.1f, 1f, 0.6f, 0xFFE8D0F0) },
    { mount(0.94f, 0.86f, 0.3f, 0xFF8E6C4A); lady(0, 1, 0.4f, 0.94f - 0.12f); baby(0.2f, 0.94f, 0.05f); light(0.82f, 0.6f, r = 0.026f); voice(0.52f, 0.54f, 0.16f, 1f, 0.05f, 0xFFE8D0F0); tag(0, 0.5f, 0.24f, 0.2f, gold = true) },
    { mount(0.14f, 0.86f, 0.4f, 0xFF9A7650); lady(0, 1, 0.36f, 0.94f - 0.12f); baby(0.46f, 0.92f, 0.05f); glow(0.4f, 0.76f, 0.2f, k = 0.6f, at = 0.2f); tag(0, 0.38f, 0.36f, 0.12f, gold = true); mount(0.88f, 0.86f, 0.36f, 0xFF8E6C4A); light(0.82f, 0.52f, r = 0.022f); dua(0.82f, 0.36f, 0.08f, 0.65f) })

//@ pr-ib-zamzam : يتلوى من العطش|هاجر ; الصفا|إلى المروة|سبع مرات ; بالملك|زمزم ; لا تخافوا الضيعة
internal fun DrawScope.pribzamzamScene(a: ArtCtx) = tale(a, "pribzamzam", Land.Day, 0.84f,
    { sun(0.5f, 0.16f, 0.05f); baby(0.3f, 0.9f, 0.09f); tag(0, 0.3f, 0.6f, 0.1f); icon("cup", 0.16f, 0.92f, 0.06f); lady(0, 1, lerp(0.42f, 0.7f, go(0.45f, 1f)), 0.94f - 0.12f); hill(0.92f, 0.88f, 0.26f, 0.13f, 0xFF9A7650) },
    { hill(0.86f, 0.88f, 0.26f, 0.15f, 0xFF9A7650); hill(0.14f, 0.88f, 0.26f, 0.15f, 0xFF9A7650); tag(0, 0.84f, 0.38f, 0.08f); tag(1, 0.16f, 0.38f, 0.4f); val u = p * 7f; val leg = u.toInt().coerceAtMost(6); val q = u - leg; val x = if (leg % 2 == 0) lerp(0.8f, 0.2f, q) else lerp(0.2f, 0.8f, q); lady(0, 1, x, 0.9f - 0.12f * kotlin.math.abs(x - 0.5f) / 0.3f - 0.12f); dots(7, 0.5f, 0.5f, 7, 0.05f, 0.011f, 0xFF7A4A28, 0f, 1f); tag(2, 0.5f, 0.24f, 0.75f, gold = true) },
    { hill(0.1f, 0.88f, 0.26f, 0.15f, 0xFF9A7650); lady(0, 1, 0.24f, 0.84f - 0.12f); baby(0.72f, 0.94f, 0.06f); angel(0.6f, 0.66f, 0.03f, 0.3f); tag(0, 0.6f, 0.4f, 0.35f); for (i in 0..8) icon("drop", 0.56f + 0.012f * i, lerp(0.88f, 0.7f, fract(t * 0.8f + 0.11f * i)), 0.028f, at = 0.6f); glow(0.6f, 0.9f, 0.12f, 0xFF8FD8F0, 0.9f, 0.6f); tag(1, 0.6f, 0.22f, 0.7f, gold = true) },
    { river(0.88f, 0.14f); lady(0, 1, 0.36f, 0.94f - 0.12f); baby(0.48f, 0.92f, 0.06f); stones(0.2f, 0.94f, 3, 0.05f, 0.1f); stones(0.62f, 0.94f, 3, 0.05f, 0.2f); angel(0.74f, 0.5f, 0.03f); voice(0.66f, 0.5f, 0.12f, at = 0.35f, c = 0xFFDDEBFF); tag(0, 0.5f, 0.24f, 0.4f, gold = true); for (i in 0..2) bird(0.14f + 0.06f * i, 0.3f + 0.04f * (i % 2), 0.05f, 0.7f) })

//@ pr-ib-atba : إبراهيم|الضيق والشدة ; يغير عتبة بابه|إسماعيل ; بخير وسعة ; يثبت عتبة بابه|بالبركة
internal fun DrawScope.pribatbaScene(a: ArtCtx) = tale(a, "pribatba", Land.Day, 0.84f,
    { house(0.3f, 0.92f, 0.4f, c = 0xFFB8986E); woman(0.42f, 0.94f, 0.18f, c = 0xFF4A4A58, lean = 0.1f); nabi(0, 0.76f, 0.56f, r = 0.028f); voice(0.52f, 0.6f, 0.1f, 1f, 0.55f, 0xFFB0B0C0); tag(1, 0.44f, 0.24f, 0.65f) },
    { house(0.3f, 0.92f, 0.4f, c = 0xFFB8986E); line(0.24f, 0.93f, 0.36f, 0.93f, 0.024f, 0xFFE8A0A0, 0.15f, 0.3f); tag(0, 0.32f, 0.24f, 0.15f, gold = true); nabi(1, 0.72f, 0.58f, 0.45f, 0.024f); way(0.44f, 0.96f, 0.96f, 0.96f, 0.75f, 1f, 0xFFB0B0C0) },
    { house(0.3f, 0.92f, 0.4f, lit = 1f, c = 0xFFD8B880); woman(0.42f, 0.94f, 0.18f, c = 0xFF6A8A5A); palm(0.08f, 0.92f, 0.3f); light(0.76f, 0.58f, r = 0.028f); voice(0.52f, 0.6f, 0.1f, 1f, 0.3f); glow(0.36f, 0.7f, 0.24f, k = 0.5f, at = 0.5f); tag(0, 0.46f, 0.22f, 0.5f, gold = true) },
    { house(0.3f, 0.92f, 0.4f, lit = 1f, c = 0xFFD8B880); line(0.24f, 0.93f, 0.36f, 0.93f, 0.024f, 0xFFFFE2A0, 0.6f, 0.75f); glow(0.3f, 0.92f, 0.12f, at = 0.65f); table(0.6f, 0.92f, 0.2f); light(0.8f, 0.56f, r = 0.028f); dua(0.8f, 0.4f, 0.08f, 0.25f); tag(1, 0.72f, 0.2f, 0.35f); tag(0, 0.3f, 0.22f, 0.65f, gold = true) })

//@ pr-ib-dhabh : ولدا صالحا|يذبحه|إبراهيم ; افعل ما تؤمر ; على جبينه|قد صدق الرؤيا ; بذبح عظيم
internal fun DrawScope.pribdhabhScene(a: ArtCtx) = tale(a, "pribdhabh", Land.Night, 0.84f,
    { mount(0.86f, 0.88f, 0.36f, 0xFF3A3A5A); nabi(2, 0.36f, 0.6f, r = 0.03f); light(0.54f, 0.7f, 0.15f, 0.018f); tag(0, 0.56f, 0.4f, 0.18f); cloud(0.36f, 0.24f, 0.1f, 0xFF5A6090, 0.6f); sword(0.36f, 0.22f, 0.08f, 30f, 0.7f); tag(1, 0.62f, 0.2f, 0.75f) },
    { mount(0.86f, 0.88f, 0.36f, 0xFF3A3A5A); light(0.34f, 0.56f, r = 0.03f); light(0.6f, 0.64f, r = 0.02f); voice(0.44f, 0.54f, 0.09f, 1f, 0.15f, k = out(0.4f)); voice(0.52f, 0.62f, 0.09f, -1f, 0.42f); tag(0, 0.5f, 0.26f, 0.45f, gold = true) },
    { place(Land.Dawn, 0.84f); mount(0.5f, 0.92f, 0.6f, 0xFF5A4450); light(0.42f, 0.5f, r = 0.028f); light(0.58f, lerp(0.54f, 0.74f, go(0.1f, 0.4f)), r = 0.019f); tag(0, 0.78f, 0.56f, 0.25f); beam(0.5f, 0.46f, 0.55f); tag(1, 0.5f, 0.2f, 0.65f, gold = true) },
    { place(Land.Dawn, 0.84f); light(0.3f, 0.56f, r = 0.028f); light(0.42f, 0.64f, r = 0.019f); glow(0.7f, 0.66f, 0.2f, k = 0.8f); beam(0.7f, 0.56f); ram(0.7f, lerp(0.4f, 0.76f, go(0f, 0.4f)), 0.24f); tag(0, 0.7f, 0.26f, 0.35f, gold = true) })

//@ pr-ib-kaaba : أمرني بأمر|إسماعيل ; وأعينك|أكمة مرتفعة ; بالحجارة|بحجر فقام عليه ; أن يتقبل منهما|مقام إبراهيم
internal fun DrawScope.pribkaabaScene(a: ArtCtx) = tale(a, "pribkaaba", Land.Day, 0.84f,
    { tree(0.24f, 0.9f, 0.34f); nabi(1, 0.32f, 0.66f, r = 0.022f); for (i in 0..2) line(0.14f, 0.88f + 0.02f * i, 0.24f, 0.86f + 0.02f * i, 0.005f, 0xFF7A5232, 0.05f * i, 0.2f); well(0.5f, 0.92f, 0.12f); light(lerp(0.94f, 0.72f, go(0f, 0.5f)), 0.58f, r = 0.028f); voice(0.62f, 0.54f, 0.12f, at = 0.6f); tag(0, 0.6f, 0.24f, 0.65f, gold = true) },
    { hill(0.44f, 0.9f, 0.42f, 0.12f, 0xFFB08050); light(0.84f, 0.5f, r = 0.028f); light(0.72f, 0.62f, r = 0.02f); voice(0.78f, 0.38f, 0.06f, at = 0.1f); tag(0, 0.8f, 0.22f, 0.3f); way(0.7f, 0.56f, 0.48f, 0.62f, 0.55f, 0.8f); glow(0.44f, 0.66f, 0.2f, at = 0.65f); tag(1, 0.4f, 0.36f, 0.68f, gold = true) },
    { hill(0.44f, 0.96f, 0.46f, 0.08f, 0xFFB08050); wall(0.42f, 0.84f, 0.32f, 8, lerp(0.15f, 0.85f, p)); light(lerp(0.9f, 0.62f, 0.5f - 0.5f * kotlin.math.cos(p * 25f)), 0.8f, r = 0.018f); stones(0.88f, 0.92f, 6, 0.045f); tag(0, 0.84f, 0.62f, 0.12f); stones(0.66f, lerp(0.84f, 0.8f, go(0.65f, 0.8f)), 1, 0.07f, 0.6f, 0xFFB8A078); light(0.65f, lerp(0.7f, 0.5f, go(0.7f, 0.9f)), r = 0.026f); tag(1, 0.6f, 0.22f, 0.7f, gold = true) },
    { kaaba(0.42f, 0.88f, 0.34f); for (i in 0..1) { val an = t * 0.5f + 3.14f * i; light(0.42f + 0.26f * kotlin.math.cos(an), 0.86f + 0.06f * sin(an), r = 0.022f) }; tag(0, 0.42f, 0.18f, 0.15f, gold = true); stones(0.8f, 0.9f, 1, 0.08f, 0.5f, 0xFFC8B088); glow(0.8f, 0.86f, 0.1f, at = 0.55f); tag(1, 0.8f, 0.62f, 0.6f) })

//@ pr-ib-tayr : يحيي الله الموتى|إبراهيم ; أربعة من الطير|على كل جبل ; حية تسعى ; لم يشك
internal fun DrawScope.pribtayrScene(a: ArtCtx) = tale(a, "pribtayr", Land.Dawn, 0.86f,
    { nabi(1, 0.5f, 0.6f, r = 0.03f); dua(0.5f, 0.42f, 0.1f, 0.1f); for (i in 0..3) mount(0.12f + 0.25f * i, 0.9f, 0.24f, 0xFF7A5862); tag(0, 0.5f, 0.2f, 0.5f, gold = true) },
    { for (i in 0..3) { val x = 0.12f + 0.25f * i; mount(x, 0.92f, 0.3f, 0xFF7A5862); bird(lerp(0.5f, x, go(0.5f, 0.8f)) + 0.02f * i * (1f - go(0.5f, 0.8f)), lerp(0.3f, 0.54f, go(0.5f, 0.8f)), 0.06f, 0.05f * i, listOf(0xFF2A2630, 0xFF7A3A2A, 0xFF3A5A6A, 0xFF8A6A2A)[i], out(0.45f)); leaf(x, 0.6f, 0.03f, 30f * i, 0.6f + 0.05f * i, listOf(0xFF2A2630, 0xFF7A3A2A, 0xFF3A5A6A, 0xFF8A6A2A)[i]) }; tag(0, 0.3f, 0.16f, 0.12f); tag(1, 0.7f, 0.16f, 0.6f) },
    { light(0.5f, 0.78f, r = 0.03f); voice(0.5f, 0.6f, 0.1f, at = 0.05f, k = out(0.3f)); for (i in 0..3) { val x = 0.12f + 0.25f * i; mount(x, 0.92f, 0.3f, 0xFF7A5862); bird(lerp(x, 0.38f + 0.08f * i, go(0.3f, 0.95f)), lerp(0.54f, 0.5f, go(0.3f, 0.95f)), 0.09f, 0.25f, listOf(0xFF2A2630, 0xFF7A3A2A, 0xFF3A5A6A, 0xFF8A6A2A)[i]) }; glow(0.5f, 0.5f, 0.3f, k = 0.5f, at = 0.6f); tag(0, 0.5f, 0.2f, 0.5f, gold = true) },
    { light(0.28f, 0.6f, r = 0.028f); rasul(0.72f, 0.42f); voice(0.6f, 0.44f, 0.12f, at = 0.1f); yes(0.28f, 0.38f, 0.04f, 0.6f); tag(0, 0.28f, 0.22f, 0.6f, gold = true) })

//@ pr-ib-duyuf : ضيوف|بعجل سمين|إبراهيم ; لا تمتد إلى الطعام ; ملائكة|إسحاق ; امرأته|من أمر الله
internal fun DrawScope.pribduyufScene(a: ArtCtx) = tale(a, "pribduyuf", Land.Day, 0.84f,
    { tent(0.7f, 0.92f, 0.44f); men(3, 0.1f, 0.34f, 0.94f, 0.2f, c = 0xFFE4DCC8); tag(0, 0.22f, 0.42f, 0.1f); nabi(2, 0.7f, 0.5f, 0.1f, 0.026f); table(0.5f, 0.94f, 0.22f, 0.6f); tag(1, 0.5f, 0.22f, 0.62f, gold = true) },
    { tent(0.84f, 0.92f, 0.36f); for (i in 0..2) sit(0.18f + 0.15f * i, 0.9f, 0.18f, c = 0xFFE4DCC8, face = 1f); table(0.62f, 0.93f, 0.26f); light(0.84f, 0.56f, r = 0.026f); no(0.56f, 0.66f, 0.03f, 0.35f); tag(0, 0.44f, 0.3f, 0.3f); glow(0.84f, 0.56f, 0.12f, 0xFFB0B8E8, 0.6f, 0.7f) },
    { tent(0.84f, 0.92f, 0.36f); for (i in 0..2) { sit(0.18f + 0.15f * i, 0.9f, 0.18f, c = 0xFFE4DCC8, face = 1f, k = out(0.25f)); angel(0.18f + 0.15f * i, 0.72f, 0.026f, 0.25f) }; tag(0, 0.33f, 0.46f, 0.3f); light(0.84f, 0.56f, r = 0.028f); nabi(1, 0.62f, 0.62f, 0.7f, 0.018f); glow(0.62f, 0.62f, 0.14f, at = 0.7f) },
    { tent(0.7f, 0.92f, 0.5f); woman(0.7f, 0.94f, 0.22f, c = 0xFF6A5A78, lean = 0.05f); tag(0, 0.72f, 0.3f, 0.12f); for (i in 0..2) angel(0.14f + 0.12f * i, 0.62f, 0.024f); voice(0.5f, 0.6f, 0.1f, at = 0.55f, dir = 1f, c = 0xFFDDEBFF); tag(1, 0.3f, 0.3f, 0.65f, gold = true) })
