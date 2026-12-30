package app.usulcards.ui

import androidx.compose.ui.graphics.drawscope.DrawScope
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/* Wave 215 (2026-12-30): the stories of the companions. A companion is always his name in a roundel. Tags in the //@ lines (tools/scenes/tales.py). */

//@ qs-abudharr-bahth : أبا ذر|الخبر من السماء|أخاه ; ما شفيتني|وسافر بنفسه|فقال ; ولا يعرفه ; علي|ثلاث ليال
internal fun DrawScope.qsabudharrbahthScene(a: ArtCtx) = tale(a, "qsabudharrbahth", Land.Dawn, 0.84f,
    { sahabi(0, 0.8f, 0.58f, 0f, 0.085f); beam(0.18f, 0.7f, 0.3f); town(0.18f, 0.86f, 0.3f, 3); tag(1, 0.22f, 0.36f, 0.35f, gold = true); man(lerp(0.7f, 0.34f, go(0.5f, 1f)), 0.92f, 0.15f, 0.5f, 0xFF6A5A42, walk = t * 5f) },
    { hero(0, 0, lerp(0.72f, 0.3f, go(0.45f, 1f)), 0.6f, 0.085f); man(0.14f, 0.92f, 0.16f, c = 0xFF6A5A42, k = out(0.4f)); tag(0, 0.6f, 0.24f, 0.25f, k = out(0.6f)); way(0.72f, 0.88f, 0.08f, 0.88f, 0.45f, 1f); town(0.1f, 0.84f, 0.16f, 2, 0.6f); tag(1, 0.4f, 0.24f, 0.65f, gold = true) },
    { place(Land.Night, 0.84f); kaaba(0.34f, 0.88f, 0.26f); men(5, 0.52f, 0.72f, 0.92f, 0.13f, c = 0xFF3A3A52); hero(0, 0, 0.84f, 0.6f, 0.08f); for (i in 0..2) tagq(0.76f + 0.07f * i, 0.36f, 0.2f + 0.08f * i); tag(0, 0.5f, 0.2f, 0.4f) },
    { place(Land.Night, 0.84f); house(0.2f, 0.9f, 0.28f, lit = 1f); sahabi(0, 0.5f, 0.62f, 0.05f, 0.08f); hero(0, 0, 0.76f, 0.62f, 0.08f); for (i in 0..2) moon(0.4f + 0.1f * i, 0.22f, 0.024f, 0.25f + 0.12f * i); tag(1, 0.5f, 0.38f, 0.5f, gold = true) })

//@ qs-abudharr-sarkha : علي|أبي ذر ; وأسلم مكانه ; أشهد أن لا إله إلا الله ; العباس|فضربوه
internal fun DrawScope.qsabudharrsarkhaScene(a: ArtCtx) = tale(a, "qsabudharrsarkha", Land.Day, 0.84f,
    { town(0.5f, 0.82f, 0.9f, 7); sahabi(0, lerp(0.7f, 0.36f, p), 0.66f, 0f, 0.072f); sahabi(1, lerp(0.94f, 0.66f, p), 0.7f, 0f, 0.072f); way(0.9f, 0.94f, 0.14f, 0.94f, 0f, 0.95f) },
    { place(Land.Hall, 0.86f); rasul(0.3f, 0.42f); hero(0, 1, lerp(0.9f, 0.64f, go(0f, 0.3f)), 0.56f, 0.085f); voice(0.44f, 0.42f, 0.12f, 1f, 0.2f); glow(0.64f, 0.56f, 0.24f, at = 0.5f); tag(0, 0.64f, 0.24f, 0.55f, gold = true) },
    { kaaba(0.2f, 0.88f, 0.26f); hero(0, 1, 0.62f, 0.62f, 0.09f); men(4, 0.8f, 0.98f, 0.93f, 0.15f, c = 0xFF6A2E2A); for (i in 0..3) ring(0.62f, 0.62f, 0.1f + 0.34f * fract(t * 0.4f + 0.25f * i), 0xFFFFE2A0, 0.35f, 0.006f, 0.8f); tag(0, 0.56f, 0.24f, 0.4f, gold = true) },
    { kaaba(0.12f, 0.86f, 0.2f); hero(0, 1, 0.5f, lerp(0.62f, 0.8f, go(0f, 0.25f)), 0.075f); men(3, 0.28f, 0.38f, 0.93f, 0.17f, c = 0xFF6A2E2A, arms = 0.8f); men(3, 0.64f, 0.76f, 0.93f, 0.17f, c = 0xFF6A2E2A, arms = 0.8f); tag(1, 0.7f, 0.36f, 0.08f); sahabi(0, 0.5f, 0.52f, 0.35f, 0.085f); ring(0.5f, 0.66f, 0.17f, at = 0.45f) })

//@ qs-salman-nar : سلمان|النار ; في كنيسة|حديدا ; إلى الشام|من عالم إلى عالم ; ذات نخل|يأكل الهدية|خاتم النبوة
internal fun DrawScope.qssalmannarScene(a: ArtCtx) = tale(a, "qssalmannar", Land.Cave, 0.86f,
    { stones(0.34f, 0.92f, 6, 0.08f); fire(0.34f, 0.74f, 0.24f); sahabi(0, 0.74f, 0.58f, 0.05f, 0.09f); tag(1, 0.34f, 0.2f, 0.4f) },
    { place(Land.Dusk, 0.84f); house(0.24f, 0.9f, 0.26f, lit = 1f, c = 0xFFB8A898); voice(0.4f, 0.56f, 0.1f, 1f, 0.05f, 0xFFE8DCC0, out(0.5f)); tag(0, 0.24f, 0.38f, 0.1f); hero(0, 0, 0.7f, 0.56f, 0.085f); for (i in 0..5) ring(0.6f + 0.04f * i, 0.8f, 0.017f, 0xFFB8BCC8, 0.55f + 0.03f * i, 0.007f); tag(1, 0.7f, 0.28f, 0.65f) },
    { place(Land.Dawn, 0.84f); for (i in 0..3) house(0.86f - 0.24f * i, 0.88f, 0.14f, 0.05f + 0.05f * i, 1f); way(0.96f, 0.93f, 0.06f, 0.93f, 0.05f, 1f); hero(0, 0, lerp(0.94f, 0.12f, p), 0.54f, 0.07f); tag(0, 0.74f, 0.24f, 0.12f); tag(1, 0.36f, 0.24f, 0.5f, gold = true) },
    { place(Land.Dawn, 0.84f); for (i in 0..2) palm(0.76f + 0.09f * i, 0.9f, 0.32f, 0.12f + 0.04f * i); tag(0, 0.82f, 0.2f, 0.2f); dates(0.5f, 0.82f, 0.13f, 0.4f); tag(1, 0.5f, 0.54f, 0.45f); glow(0.2f, 0.62f, 0.14f, at = 0.65f); ring(0.2f, 0.62f, 0.035f, at = 0.65f, wd = 0.01f); tag(2, 0.2f, 0.36f, 0.7f, gold = true) })

//@ qs-salman-alamat : سلمان|فعرفها بنخلها ; في رأس نخلة|رعدة ; صدقة|هدية|فأكل ; الخاتم|ويبكي
internal fun DrawScope.qssalmanalamatScene(a: ArtCtx) = tale(a, "qssalmanalamat", Land.Day, 0.84f,
    { for (i in 0..5) palm(0.06f + 0.11f * i, 0.88f, 0.26f + 0.04f * (i % 2)); town(0.34f, 0.9f, 0.4f, 4); sahabi(0, 0.8f, 0.6f, 0f, 0.085f); tag(1, 0.36f, 0.24f, 0.55f, gold = true) },
    { palm(0.44f, 0.96f, 0.56f); hero(0, 0, 0.56f + 0.006f * sin(t * 30f) * go(0.55f, 0.7f), 0.36f, 0.07f); tag(0, 0.2f, 0.36f, 0.12f); man(0.78f, 0.94f, 0.17f, c = 0xFF6A5A42); voice(0.7f, 0.62f, 0.1f, at = 0.35f); tag(1, 0.76f, 0.26f, 0.6f, gold = true) },
    { rasul(0.26f, 0.4f); hero(0, 0, 0.84f, 0.52f, 0.075f); dates(0.44f, 0.88f, 0.12f, 0.05f); tag(0, 0.44f, 0.68f, 0.1f); no(0.36f, 0.76f, 0.03f, 0.3f); dates(0.66f, 0.88f, 0.12f, 0.5f); tag(1, 0.66f, 0.68f, 0.55f); yes(0.76f, 0.78f, 0.035f, 0.8f) },
    { rasul(0.4f, 0.42f); glow(0.52f, 0.34f, 0.09f, at = 0.4f); ring(0.52f, 0.34f, 0.026f, at = 0.4f, wd = 0.008f); tag(0, 0.56f, 0.18f, 0.42f, gold = true); hero(0, 0, lerp(0.86f, 0.64f, go(0.5f, 0.8f)), 0.58f, 0.08f); for (i in 0..2) icon("drop", 0.6f + 0.035f * i, lerp(0.7f, 0.86f, fract(t * 0.4f + 0.33f * i)), 0.024f, at = 0.7f); tag(1, 0.76f, 0.86f, 0.75f) })

//@ qs-dimad : ضماد|مجنون ; وعرض عليه الرقية ; إن الحمد لله ; هات يدك|أعد علي
internal fun DrawScope.qsdimadScene(a: ArtCtx) = tale(a, "qsdimad", Land.Day, 0.84f,
    { sahabi(0, 0.8f, 0.6f, 0f, 0.085f); men(4, 0.1f, 0.36f, 0.93f, 0.18f, c = 0xFF6A2E2A, arms = 0.6f); voice(0.48f, 0.56f, 0.1f, 1f, 0.4f, 0xFFE8A0A0); tag(1, 0.3f, 0.3f, 0.6f) },
    { rasul(0.28f, 0.42f); hero(0, 0, lerp(0.86f, 0.62f, go(0f, 0.6f)), 0.58f, 0.085f); icon("cup", 0.62f, 0.88f, 0.09f, at = 0.5f); tag(0, 0.6f, 0.26f, 0.55f) },
    { rasul(0.28f, 0.42f); voice(0.42f, 0.42f, 0.16f, 1f, 0.05f); for (i in 0..3) ring(0.28f, 0.42f, 0.12f + 0.4f * fract(t * 0.3f + 0.25f * i), 0xFFFFE2A0, 0.15f, 0.004f, 0.6f); hero(0, 0, 0.78f, 0.58f, 0.085f); tag(0, 0.6f, 0.2f, 0.25f, gold = true) },
    { rasul(0.32f, 0.42f); hero(0, 0, 0.7f, 0.56f, 0.09f); dots(3, 0.5f, 0.84f, 3, 0.05f, 0.012f, 0xFF7A4A28, 0.1f, 0.4f); tag(1, 0.5f, 0.72f, 0.12f); glow(0.52f, 0.5f, 0.3f, k = 0.8f, at = 0.65f); tag(0, 0.54f, 0.18f, 0.75f, gold = true) })

//@ qs-ibnsalam : عبد الله|بثلاثة أسئلة ; أشراط الساعة|طعام أهل الجنة|يشبه الولد ; أنك رسول الله ; أعلمنا|شرنا
internal fun DrawScope.qsibnsalamScene(a: ArtCtx) = tale(a, "qsibnsalam", Land.Hall, 0.86f,
    { sahabi(0, 0.76f, 0.56f, 0f, 0.1f); rasul(0.24f, 0.42f, 0.4f); for (i in 0..2) tagq(0.42f + 0.07f * i, 0.46f, 0.6f + 0.06f * i); tag(1, 0.5f, 0.24f, 0.62f, gold = true) },
    { fire(0.82f, 0.62f, 0.13f, 0.08f); tag(0, 0.82f, 0.76f, 0.12f); tree(0.5f, 0.62f, 0.2f, 0.35f); tag(1, 0.5f, 0.76f, 0.4f); child(0.18f, 0.62f, 0.13f, 0.62f); tag(2, 0.18f, 0.76f, 0.66f); for (i in 0..2) tagq(0.18f + 0.32f * i, 0.22f, 0.85f - 0.3f * i) },
    { rasul(0.28f, 0.42f); for (i in 0..2) yes(0.44f + 0.07f * i, 0.36f, 0.03f, 0.05f + 0.1f * i); hero(0, 0, 0.74f, 0.56f, 0.1f); glow(0.74f, 0.56f, 0.24f, k = 0.8f, at = 0.5f); tag(0, 0.7f, 0.22f, 0.55f, gold = true) },
    { men(5, 0.06f, 0.4f, 0.94f, 0.19f, c = 0xFF4A4A5A, arms = go(0.6f, 0.7f)); tag(0, 0.24f, 0.36f, 0.15f, k = out(0.55f)); tag(1, 0.24f, 0.36f, 0.75f); voice(0.5f, 0.56f, 0.1f, 1f, 0.2f, if (p > 0.6f) 0xFFE8A0A0 else 0xFFFFE2A0); door(0.76f, 0.9f, 0.2f, go(0.42f, 0.55f)); hero(0, 0, 0.76f, 0.54f, 0.08f, 0.5f) })

//@ qs-thumama : ثمامة|بسارية ; ما عندك يا ثمامة|على شاكر ; أطلقوا ثمامة ; وأسلم|أحب الوجوه
internal fun DrawScope.qsthumamaScene(a: ArtCtx) = tale(a, "qsthumama", Land.Hall, 0.86f,
    { line(0.5f, 0.9f, 0.5f, 0.1f, 0.05f, 0xFF7A5636, 0f, 0.05f); sahabi(0, 0.5f, 0.56f, 0.05f, 0.09f); for (i in 0..2) line(0.4f, 0.48f + 0.08f * i, 0.6f, 0.5f + 0.08f * i, 0.01f, 0xFFD8C08A, 0.4f + 0.06f * i, 0.55f + 0.06f * i); tag(1, 0.24f, 0.4f, 0.6f) },
    { line(0.7f, 0.9f, 0.7f, 0.1f, 0.05f, 0xFF7A5636, 0f, 0.01f); hero(0, 0, 0.7f, 0.56f, 0.085f); for (i in 0..2) line(0.61f, 0.48f + 0.08f * i, 0.79f, 0.5f + 0.08f * i, 0.01f, 0xFFD8C08A, 0f, 0.01f); rasul(0.26f, 0.42f); voice(0.4f, 0.42f, 0.1f, 1f, 0.1f, k = out(0.5f)); tag(0, 0.34f, 0.2f, 0.12f, gold = true); voice(0.58f, 0.54f, 0.09f, at = 0.55f); tag(1, 0.6f, 0.86f, 0.8f) },
    { rasul(0.26f, 0.42f); line(0.7f, 0.9f, 0.7f, 0.1f, 0.05f, 0xFF7A5636, 0f, 0.01f); for (i in 0..2) sun(0.42f + 0.09f * i, 0.8f, 0.02f, 0.05f + 0.12f * i); hero(0, 0, 0.7f, 0.56f, 0.085f); for (i in 0..2) line(0.61f, 0.48f + 0.08f * i + 0.36f * go(0.65f, 0.95f), 0.79f, 0.5f + 0.08f * i + 0.34f * go(0.65f, 0.95f), 0.01f, 0xFFD8C08A, 0f, 0.01f); tag(0, 0.5f, 0.2f, 0.62f, gold = true) },
    { place(Land.Day, 0.84f); for (i in 0..2) palm(0.84f + 0.06f * i, 0.88f, 0.26f, k = 1f); masjid(0.28f, 0.9f, 0.42f); hero(0, 0, if (p < 0.35f) lerp(0.5f, 0.84f, go(0f, 0.15f)) else lerp(0.84f, 0.5f, go(0.35f, 0.5f)), 0.6f, 0.08f); icon("drop", 0.84f, 0.42f, 0.06f, at = 0.15f, k = out(0.35f)); glow(0.5f, 0.6f, 0.2f, at = 0.5f); tag(0, 0.5f, 0.34f, 0.5f, gold = true); tag(1, 0.5f, 0.16f, 0.78f) })

//@ qs-umayr : قوموا إلى جنة ; عمير|بخ بخ ; من أهلها|تمرات ; لحياة طويلة|فرمى بها
internal fun DrawScope.qsumayrScene(a: ArtCtx) = tale(a, "qsumayr", Land.Day, 0.84f,
    { rasul(0.74f, 0.42f); men(8, 0.02f, 0.3f, 0.86f, 0.1f, c = 0xFF6A2226); for (i in 0..6) man(0.56f + 0.065f * i, 0.94f, 0.13f, c = 0xFF2E6A58); glow(0.5f, 0.06f, 0.4f, 0xFFB8F0A0, 0.8f, 0.4f); tag(0, 0.44f, 0.22f, 0.45f, gold = true) },
    { sahabi(0, 0.42f, 0.58f, 0f, 0.1f); rasul(0.8f, 0.4f); voice(0.54f, 0.56f, 0.1f, 1f, 0.3f); tag(1, 0.42f, 0.28f, 0.35f, gold = true) },
    { rasul(0.8f, 0.4f); glow(0.42f, 0.5f, 0.26f, 0xFFB8F0A0, 0.8f, 0.1f); hero(1, 0, 0.42f, 0.5f, 0.09f); tag(0, 0.42f, 0.2f, 0.12f, gold = true); dates(0.42f, 0.86f, 0.14f, 0.55f); tag(1, 0.62f, 0.84f, 0.6f) },
    { hero(1, 0, lerp(0.6f, 0.36f, go(0.65f, 1f)), 0.52f, 0.085f); for (i in 0..4) stones(0.6f + 0.07f * i * go(0.55f, 0.75f), 0.8f - 0.2f * sin(3.14f * go(0.55f, 0.8f)) * (1f + 0.1f * i) + 0.12f * go(0.6f, 0.8f), 1, 0.026f, 0f, 0xFF7A3A1E); tag(0, 0.6f, 0.24f, 0.2f); tag(1, 0.8f, 0.6f, 0.62f); men(7, 0.02f, 0.24f, 0.9f, 0.14f, c = 0xFF6A2226); sword(0.3f, 0.34f, 0.14f, -30f, 0.7f) })

//@ qs-ghulaman : عبد الرحمن|غلامان صغيران ; هل تعرف أبا جهل ; ثم غمزه الآخر ; هذا صاحبكما|كلاكما قتله
internal fun DrawScope.qsghulamanScene(a: ArtCtx) = tale(a, "qsghulaman", Land.Day, 0.84f,
    { men(8, 0.02f, 0.98f, 0.84f, 0.12f, c = 0xFF2E6A58); sahabi(0, 0.5f, 0.56f, 0f, 0.1f); child(0.32f, 0.94f, 0.14f, 0.4f, 0xFF4A6A8A); child(0.68f, 0.94f, 0.14f, 0.45f, 0xFF6A5A8A); tag(1, 0.5f, 0.26f, 0.5f, gold = true) },
    { hero(0, 0, 0.5f, 0.56f, 0.1f); child(0.68f, 0.94f, 0.17f, c = 0xFF6A5A8A); child(0.24f, 0.94f, 0.17f, c = 0xFF4A6A8A); voice(0.62f, 0.68f, 0.08f, -1f, 0.1f); tag(0, 0.62f, 0.26f, 0.2f, gold = true) },
    { hero(0, 0, 0.5f, 0.56f, 0.1f); child(0.68f, 0.94f, 0.17f, c = 0xFF6A5A8A); child(0.32f, 0.94f, 0.17f, c = 0xFF4A6A8A); voice(0.38f, 0.68f, 0.08f, 1f, 0.08f); tag(0, 0.36f, 0.26f, 0.15f); icon("oath", 0.2f, 0.62f, 0.12f, at = 0.55f); icon("oath", 0.8f, 0.62f, 0.12f, at = 0.6f) },
    { hero(0, 0, 0.88f, 0.5f, 0.08f); man(0.2f, 0.94f, 0.28f, c = 0xFF7A2226, k = out(0.55f)); lying(0.12f, 0.95f, 0.24f, 0.57f, 0xFF7A2226); tag(0, 0.68f, 0.26f, 0.08f); val q = go(0.2f, 0.5f); child(lerp(0.74f, 0.34f, q), 0.93f, 0.15f, c = 0xFF6A5A8A, walk = t * 11f); child(lerp(0.82f, 0.42f, q), 0.95f, 0.15f, c = 0xFF4A6A8A, walk = t * 11f + 1f); sword(lerp(0.7f, 0.3f, q), 0.68f, 0.13f, -30f); sword(lerp(0.78f, 0.38f, q), 0.68f, 0.13f, -30f); tag(1, 0.42f, 0.4f, 0.75f, gold = true) })

//@ qs-haritha : حارثة|سهم ; أمه ; في الجنة صبرت|في البكاء ; الفردوس الأعلى|جنان في الجنة
internal fun DrawScope.qsharithaScene(a: ArtCtx) = tale(a, "qsharitha", Land.Dusk, 0.84f,
    { sahabi(0, 0.34f, 0.62f, 0f, 0.095f); arrow(1.02f, 0.14f, 0.42f, 0.58f, 0.35f, 0.6f, 0.05f); tag(1, 0.72f, 0.2f, 0.45f); men(5, 0.66f, 0.94f, 0.92f, 0.1f, c = 0xFF2E5A48) },
    { rasul(0.28f, 0.42f); woman(lerp(0.96f, 0.72f, go(0f, 0.4f)), 0.94f, 0.23f, c = 0xFF5A4A6A); tag(0, 0.74f, 0.3f, 0.2f); voice(0.6f, 0.56f, 0.1f, -1f, 0.5f); tagq(0.52f, 0.36f, 0.6f) },
    { woman(0.5f, 0.94f, 0.24f, c = 0xFF5A4A6A); glow(0.78f, 0.5f, 0.18f, 0xFFB8F0A0, 0.8f, 0.08f); tree(0.78f, 0.68f, 0.18f, 0.08f); tag(0, 0.78f, 0.26f, 0.15f); for (i in 0..4) icon("drop", 0.14f + 0.05f * i, 0.56f + 0.05f * (i % 2), 0.05f, at = 0.55f); tag(1, 0.24f, 0.26f, 0.6f) },
    { place(Land.Garden, 0.84f); for (i in 0..3) { ring(0.5f, 0.92f - 0.2f * i, 0.36f - 0.07f * i, 0xFFF3F0C0, 0.1f + 0.1f * i, 0.004f) }; tag(1, 0.24f, 0.7f, 0.2f); glow(0.5f, 0.26f, 0.24f, 0xFFFFF6C0, 1f, 0.55f); hero(0, 0, 0.5f, lerp(0.8f, 0.36f, go(0.4f, 0.85f)), 0.08f); tag(0, 0.5f, 0.12f, 0.7f, gold = true) })

//@ qs-anas-nadr : أنس|ما أصنع ; انكشف المسلمون|تقدم هو ; سعد|ريحها ; بضعا وثمانين|ببنانه
internal fun DrawScope.qsanasnadrScene(a: ArtCtx) = tale(a, "qsanasnadr", Land.Day, 0.84f,
    { sahabi(0, 0.5f, 0.58f, 0f, 0.1f); men(6, 0.02f, 0.28f, 0.92f, 0.12f, c = 0xFF2E6A58, k = out(0.3f)); icon("oath", 0.74f, 0.56f, 0.14f, at = 0.45f); tag(1, 0.72f, 0.28f, 0.6f, gold = true) },
    { mount(0.2f, 0.86f, 0.6f, 0xFF8A5A42); men(6, 0.02f, 0.3f, 0.93f, 0.13f, c = 0xFF6A2226); for (i in 0..5) man(lerp(0.5f, 0.76f, p) + 0.06f * i, 0.93f, 0.13f, c = 0xFF2E6A58, walk = t * 7f + i); tag(0, 0.8f, 0.4f, 0.15f); hero(0, 0, lerp(0.8f, 0.42f, go(0.3f, 0.95f)), 0.6f, 0.08f); tag(1, 0.48f, 0.24f, 0.6f, gold = true) },
    { mount(0.2f, 0.86f, 0.6f, 0xFF8A5A42); hero(0, 0, 0.5f, 0.58f, 0.09f); sahabi(0, 0.82f, 0.6f, 0.05f, 0.08f); wind(0.44f, 0.5f, 1f, 0xFFB8F0A0); glow(0.2f, 0.5f, 0.26f, 0xFFB8F0A0, 0.8f, 0.5f); tag(1, 0.34f, 0.24f, 0.65f, gold = true) },
    { place(Land.Dusk, 0.84f); mount(0.2f, 0.86f, 0.6f, 0xFF5A3A42); hero(0, 0, 0.54f, 0.72f, 0.075f); dots(80, 0.54f, 0.2f, 20, 0.022f, 0.006f, 0xFFE88A7A, 0.08f, 0.5f); tag(0, 0.54f, 0.44f, 0.3f); woman(0.84f, 0.94f, 0.2f, 0.6f, 0xFF5A4A6A); icon("hands", 0.7f, 0.74f, 0.07f, at = 0.7f); tag(1, 0.84f, 0.5f, 0.75f, gold = true) })

//@ qs-musab : مصعب|القرآن ; بردة قصيرة ; رأسه|رجلاه ; من الإذخر
internal fun DrawScope.qsmusabScene(a: ArtCtx) = tale(a, "qsmusab", Land.Day, 0.84f,
    { for (i in 0..2) palm(0.06f + 0.42f * i, 0.86f, 0.3f); sahabi(0, 0.72f, 0.5f, 0f, 0.095f); for (i in 0..5) sit(0.1f + 0.085f * i, 0.94f, 0.14f, 0.15f + 0.04f * i, 0xFF2E6A58, 1f); icon("book", 0.72f, 0.84f, 0.16f, at = 0.45f); voice(0.6f, 0.5f, 0.12f, at = 0.5f); tag(1, 0.36f, 0.3f, 0.7f, gold = true) },
    { place(Land.Dusk, 0.84f); mount(0.16f, 0.86f, 0.5f, 0xFF5A3A42); hero(0, 0, 0.54f, 0.5f, 0.085f); cloth(0.54f, 0.78f, 0.22f, 0.07f, 0xFF6A7A5A, 0.4f); tag(0, 0.54f, 0.24f, 0.5f) },
    { place(Land.Dusk, 0.84f); line(0.2f, 0.62f, 0.8f, 0.62f, 0.05f, 0xFFE8DCC8, 0f, 0.05f); val s = go(0.5f, 0.65f); cloth(lerp(0.6f, 0.4f, s), 0.57f, 0.42f, 0.08f, 0xFF6A7A5A); tag(0, 0.8f, 0.36f, 0.12f); tag(1, 0.2f, 0.36f, 0.3f); ring(lerp(0.24f, 0.76f, s), 0.62f, 0.06f, 0xFFE8A0A0, 0.3f) },
    { place(Land.Dusk, 0.84f); line(0.2f, 0.62f, 0.8f, 0.62f, 0.05f, 0xFFE8DCC8, 0f, 0.02f); cloth(0.6f, 0.57f, 0.42f, 0.08f, 0xFF6A7A5A); for (i in 0..8) leaf(0.19f + 0.024f * i, 0.61f + 0.018f * (i % 3), 0.08f, 60f + 12f * (i % 5), 0.35f + 0.03f * i, 0xFF7EA84E); tag(0, 0.28f, 0.36f, 0.4f, gold = true); hero(0, 0, 0.72f, 0.34f, 0.07f); glow(0.5f, 0.62f, 0.3f, k = 0.5f, at = 0.6f) })

//@ qs-jabir : جابر|دينا ; تظله بأجنحتها ; ست أخوات|ودين كثير ; أكوام التمر|لم ينقص تمرة
internal fun DrawScope.qsjabirScene(a: ArtCtx) = tale(a, "qsjabir", Land.Night, 0.84f,
    { house(0.2f, 0.9f, 0.3f, lit = 1f); lamp(0.46f, 0.88f, 0.08f); w(0.7f, 0.42f, 0.075f); sahabi(0, 0.5f, 0.6f, 0f, 0.07f); voice(0.61f, 0.5f, 0.08f, at = 0.1f); scroll(0.84f, 0.72f, 0.12f, 0.45f); tag(1, 0.84f, 0.5f, 0.5f) },
    { place(Land.Dawn, 0.84f); mount(0.16f, 0.86f, 0.5f, 0xFF6A4450); w(0.54f, 0.66f, 0.08f); for (i in 0..8) angel(0.54f + 0.17f * cos(3.14f + 0.39f * i), 0.62f - 0.26f * abs(sin(0.39f * i)), 0.016f, 0.3f + 0.03f * i); tag(0, 0.54f, 0.16f, 0.55f, gold = true) },
    { place(Land.Day, 0.84f); hero(0, 0, 0.5f, 0.56f, 0.085f); for (i in 0..5) woman(0.06f + 0.065f * i, 0.94f, 0.12f + 0.01f * (i % 3), 0.05f + 0.04f * i, 0xFF6A5A8A); tag(0, 0.22f, 0.44f, 0.15f); men(4, 0.7f, 0.94f, 0.94f, 0.19f, 0.5f, 0xFF6A3E2A, arms = 0.8f); tag(1, 0.8f, 0.3f, 0.6f) },
    { place(Land.Day, 0.84f); for (i in 0..2) dates(0.2f + 0.3f * i, 0.84f, if (i == 1) 0.3f else 0.17f, 0f); val an = 6.28f * 3f * go(0.05f, 0.5f); rasul(0.5f + 0.2f * sin(an) * out(0.52f), 0.46f - 0.03f * cos(an)); tag(0, 0.2f, 0.24f, 0.12f); for (i in 0..4) sack(0.64f + 0.07f * i, 0.96f, 0.07f, 0.55f + 0.05f * i); hero(0, 0, 0.88f, 0.5f, 0.07f); tag(1, 0.68f, 0.2f, 0.8f, gold = true) })

//@ qs-asim : عاصم|مئتي رام ; أحاطوا بهم|أخبر عنا نبيك ; في سبعة|وأخبر الله نبيه ; النحل
internal fun DrawScope.qsasimScene(a: ArtCtx) = tale(a, "qsasim", Land.Day, 0.84f,
    { sahabi(0, 0.22f, 0.6f, 0f, 0.085f); for (i in 0..8) man(0.34f + 0.024f * i, 0.93f, 0.09f, 0.02f * i, 0xFF2E6A58); for (r0 in 0..1) men(10, lerp(0.9f, 0.68f, p), lerp(1.3f, 1.02f, p), 0.86f + 0.07f * r0, 0.11f, 0.4f, 0xFF6A2226); for (i in 0..5) stones(0.54f + 0.045f * i, 0.96f, 1, 0.012f, 0.6f, 0xFF6A3A1E); tag(1, 0.8f, 0.36f, 0.5f) },
    { hill(0.5f, 0.88f, 0.42f, 0.24f, 0xFFA8784A); hero(0, 0, 0.5f, 0.42f, 0.08f); men(6, 0.02f, 0.26f, 0.94f, 0.14f, c = 0xFF6A2226, arms = 0.6f); men(6, 0.74f, 0.98f, 0.94f, 0.14f, c = 0xFF6A2226, arms = 0.6f); tag(0, 0.84f, 0.46f, 0.1f); beam(0.5f, 0.36f, 0.6f, 0.7f); tag(1, 0.5f, 0.14f, 0.65f, gold = true) },
    { hill(0.3f, 0.88f, 0.42f, 0.24f, 0xFFA8784A); for (i in 0..5) arrow(0.02f + 0.02f * i, 0.8f, 0.2f + 0.05f * i, 0.56f, 0.02f + 0.05f * i, 0.2f + 0.05f * i, 0.2f); hero(0, 0, 0.3f, lerp(0.42f, 0.6f, go(0.3f, 0.5f)), 0.075f); dots(7, 0.3f, 0.36f, 7, 0.035f, 0.01f, 0xFF8A3A2A, 0.35f, 0.5f); tag(0, 0.3f, 0.22f, 0.4f); masjid(0.8f, 0.9f, 0.28f, 0.6f); rasul(0.8f, 0.42f, 0.6f, named = false); tag(1, 0.76f, 0.2f, 0.7f, gold = true) },
    { hero(0, 0, 0.42f, 0.66f, 0.08f); swarm(0.42f, 0.6f, 0.2f, 90, 0.3f, 0xFF3A2A12, 2.6f, 0.006f); swarm(0.42f, 0.6f, 0.17f, 40, 0.3f, 0xFFC89A2A, 2.2f, 0.005f); men(3, 0.8f, 0.94f, 0.94f, 0.18f, 0.05f, 0xFF6A2226, lean = 0.12f); no(0.72f, 0.56f, 0.04f, 0.6f); tag(0, 0.42f, 0.2f, 0.45f, gold = true) })

//@ qs-khubayb : خبيب|شفرة ; طفلها|والشفرة في يده ; ما كنت لأفعل ذلك ; عنبا|ركعتين
internal fun DrawScope.qskhubaybScene(a: ArtCtx) = tale(a, "qskhubayb", Land.Cave, 0.86f,
    { sahabi(0, 0.42f, 0.56f, 0f, 0.095f); for (i in 0..8) ring(0.28f + 0.036f * i, 0.78f, 0.016f, 0xFFB8BCC8, 0.1f + 0.02f * i, 0.007f); woman(0.82f, 0.94f, 0.22f, 0.45f, 0xFF5A4A6A); knife(0.64f, 0.6f, 0.11f, 0.6f); tag(1, 0.64f, 0.38f, 0.65f) },
    { hero(0, 0, 0.42f, 0.5f, 0.09f); child(0.42f, 0.92f, 0.13f, 0.08f); tag(0, 0.24f, 0.76f, 0.12f); knife(0.56f, 0.6f, 0.13f, 0.3f); tag(1, 0.6f, 0.28f, 0.35f); woman(0.86f, 0.94f, 0.22f, c = 0xFF5A4A6A); glow(0.86f, 0.7f, 0.14f, 0xFFFF7A5A, 0.7f, 0.65f) },
    { hero(0, 0, 0.4f, 0.54f, 0.09f); child(lerp(0.42f, 0.74f, go(0.4f, 0.9f)), 0.92f, 0.13f, walk = t * 5f); knife(0.24f, 0.88f, 0.11f); woman(0.84f, 0.94f, 0.22f, c = 0xFF5A4A6A); glow(0.5f, 0.6f, 0.36f, k = 0.6f, at = 0.4f); tag(0, 0.5f, 0.22f, 0.3f, gold = true) },
    { hero(0, 0, 0.3f, 0.54f, 0.085f); for (i in 0..8) stones(0.18f + 0.02f * (i % 3) + (if (i > 5) 0.01f else 0f), 0.76f + 0.035f * (i / 3), 1, 0.024f, 0.05f + 0.02f * i, 0xFF7A3A8A); glow(0.2f, 0.78f, 0.1f, at = 0.15f); tag(0, 0.2f, 0.3f, 0.15f); icon("mat", 0.72f, 0.84f, 0.18f, at = 0.6f); hero(0, 0, 0.72f, 0.56f, 0.085f, 0.62f); tag(1, 0.72f, 0.24f, 0.72f, gold = true) })

//@ qs-julaybib : هل تفقدون من أحد ; ثانية وثالثة ; جليبيبا ; سبعة|هذا مني وأنا منه
internal fun DrawScope.qsjulaybibScene(a: ArtCtx) = tale(a, "qsjulaybib", Land.Dusk, 0.84f,
    { rasul(0.74f, 0.42f); voice(0.6f, 0.42f, 0.12f, at = 0.35f); men(9, 0.04f, 0.5f, 0.93f, 0.15f, c = 0xFF2E5A48); tag(0, 0.36f, 0.28f, 0.45f, gold = true) },
    { rasul(0.74f, 0.42f); men(9, 0.04f, 0.5f, 0.93f, 0.15f, c = 0xFF2E5A48); for (i in 0..2) { w(0.12f + 0.12f * i, 0.38f, 0.04f, 0.05f + 0.06f * i); }; for (i in 0..2) tagq(0.56f + 0.05f * i, 0.7f, 0.3f + 0.15f * i); tag(0, 0.3f, 0.2f, 0.35f) },
    { dark(0.35f); rasul(0.3f, 0.4f); men(9, 0.5f, 0.98f, 0.94f, 0.12f, c = 0xFF2E5A48); beam(0.66f, 0.5f, 0.4f, 0.6f); sahabi(0, 0.66f, 0.5f, 0.45f, 0.11f); glow(0.66f, 0.5f, 0.24f, at = 0.45f) },
    { for (i in 0..6) lying(0.03f + 0.09f * i, 0.93f + 0.03f * (i % 2), 0.09f, 0.02f * i, 0xFF6A2226); tag(0, 0.24f, 0.7f, 0.12f); rasul(0.68f, 0.36f, 0.3f); hero(2, 0, 0.68f, lerp(0.86f, 0.7f, go(0.55f, 0.85f)), 0.08f); glow(0.68f, 0.6f, 0.26f, at = 0.6f); tag(1, 0.34f, 0.26f, 0.5f, gold = true) })

//@ qs-hudhayfa : ألا رجل يأتينا بخبر القوم ; ولا تثرهم|حذيفة ; في حمام دافئ ; أبا سفيان|فتركه
internal fun DrawScope.qshudhayfaScene(a: ArtCtx) = tale(a, "qshudhayfa", Land.Night, 0.84f,
    { wind(0.4f, 0f, 1.5f, 0xFFC0CCE8); wind(0.62f, 0f, 1.2f, 0xFFC0CCE8); tent(0.12f, 0.9f, 0.22f); men(6, 0.24f, 0.56f, 0.94f, 0.13f, c = 0xFF2A3A52, lean = 0.2f); rasul(0.78f, 0.42f); tag(0, 0.44f, 0.24f, 0.45f, gold = true) },
    { wind(0.5f, 0f, 1.4f, 0xFFC0CCE8); rasul(0.78f, 0.42f); for (i in 0..2) tagq(0.44f + 0.06f * i, 0.3f, 0.04f + 0.08f * i); sahabi(1, 0.42f, 0.6f, 0.5f, 0.09f); voice(0.62f, 0.44f, 0.1f, at = 0.5f); tag(0, 0.34f, 0.18f, 0.75f) },
    { wind(0.3f, 0f, 1.4f, 0xFFC0CCE8); wind(0.8f, 0f, 1.4f, 0xFFC0CCE8); val x = lerp(0.86f, 0.24f, p); glow(x, 0.58f, 0.22f, 0xFFFFA860, 0.9f); hero(1, 1, x, 0.58f, 0.08f); ring(x, 0.58f, 0.14f, 0xFFFFC890, 0.2f); way(0.92f, 0.86f, 0.08f, 0.86f, 0f, 1f); tag(0, 0.5f, 0.2f, 0.35f, gold = true) },
    { fire(0.24f, 0.92f, 0.13f); sahabi(0, 0.4f, 0.66f, 0.1f, 0.08f); for (i in 0..1) tent(0.08f + 0.08f * i, 0.86f, 0.14f); hero(1, 1, 0.84f, 0.6f, 0.075f); bow(0.7f, 0.6f, 0.17f, -1f, go(0.35f, 0.5f) * (1f - go(0.65f, 0.78f)), 0.25f); no(0.56f, 0.52f, 0.035f, 0.66f); tag(1, 0.72f, 0.24f, 0.75f, gold = true) })

//@ qs-salama-ghara : إبل النبي ﷺ|سلمة ; يا صباحاه ; يرميهم بالنبل|على رجليه ; عند شجرة|علاه
internal fun DrawScope.qssalamagharaScene(a: ArtCtx) = tale(a, "qssalamaghara", Land.Dawn, 0.84f,
    { for (i in 0..4) camel(lerp(0.6f, 0.12f, p) + 0.12f * i, 0.92f, 0.16f, c = 0xFF9A7048, walk = t * 7f + i); for (i in 0..2) { horse(lerp(0.96f, 0.6f, p) + 0.12f * i, 0.86f, 0.13f, 0.1f, 0xFF3A2226, 1f); }; tag(0, 0.36f, 0.34f, 0.2f); sahabi(1, 0.84f, 0.4f, 0.6f, 0.08f) },
    { hill(0.3f, 0.88f, 0.34f, 0.24f, 0xFF8A5E48); hero(0, 1, 0.3f, lerp(0.7f, 0.42f, go(0.1f, 0.45f)), 0.075f); horse(lerp(0.6f, 1.2f, go(0f, 0.5f)), 0.92f, 0.16f, c = 0xFF6A4A3A, run = 1f, dir = 1f); for (i in 0..2) ring(0.3f, 0.42f, 0.1f + 0.5f * fract(t * 0.4f + 0.33f * i), 0xFFFFE2A0, 0.5f, 0.005f, 0.8f); tag(0, 0.6f, 0.24f, 0.6f, gold = true) },
    { val x = lerp(0.96f, 0.64f, p); hero(0, 1, x, 0.6f + 0.02f * abs(sin(t * 8f)), 0.075f); way(0.98f, 0.88f, 0.5f, 0.88f, 0f, 1f); for (i in 0..3) horse(0.06f + 0.11f * i, 0.92f, 0.13f, c = 0xFF3A2226, run = 1f); for (i in 0..3) arrow(x - 0.08f, 0.58f, 0.2f + 0.08f * i, 0.7f, 0.12f + 0.2f * i, 0.28f + 0.2f * i, 0.18f); tag(1, 0.76f, 0.26f, 0.12f); tag(0, 0.32f, 0.34f, 0.4f, gold = true) },
    { tree(0.86f, 0.92f, 0.32f); hero(0, 1, if (p < 0.45f) 0.84f else lerp(0.84f, 0.46f, go(0.45f, 0.6f)), if (p < 0.45f) 0.76f else lerp(0.76f, 0.3f, go(0.45f, 0.6f)), 0.068f); tag(0, 0.8f, 0.16f, 0.08f); mount(0.4f, 0.88f, 0.6f, 0xFF6E505C); for (i in 0..6) { val q = fract(t * 0.6f + 0.14f * i); stones(0.42f - 0.3f * q, lerp(0.44f, 0.9f, q), 1, 0.03f, 0.62f) }; tag(1, 0.56f, 0.12f, 0.65f, gold = true); for (i in 0..2) horse(0.04f + 0.09f * i, 0.95f, 0.1f, c = 0xFF3A2226, run = 0.6f); for (i in 0..2) camel(0.7f + 0.09f * i, 0.95f, 0.12f, 0.8f) })

//@ qs-salama-sahman : ثلاثين بردة|رمحا|سلمة ; حجارة علامة ; ذو قرد|فما ذاقوا منه قطرة ; سهم الفارس|وسهم الراجل
internal fun DrawScope.qssalamasahmanScene(a: ArtCtx) = tale(a, "qssalamasahman", Land.Day, 0.84f,
    { sahabi(2, 0.86f, 0.52f, 0f, 0.075f); for (i in 0..5) cloth(0.2f + 0.1f * i, 0.86f, 0.08f, 0.05f, listOf(0xFFB8604A, 0xFF4A7A8A, 0xFFB8963A)[i % 3], 0.15f + 0.05f * i); tag(0, 0.34f, 0.34f, 0.2f, gold = true); for (i in 0..5) line(0.22f + 0.1f * i, 0.82f, 0.28f + 0.1f * i, 0.6f, 0.006f, 0xFF8A6A42, 0.5f + 0.04f * i, 0.6f + 0.04f * i); tag(1, 0.6f, 0.34f, 0.6f); for (i in 0..2) horse(lerp(0.1f, -0.2f, p) + 0.09f * i, 0.8f, 0.11f, c = 0xFF3A2226, run = 1f) },
    { for (i in 0..3) { cloth(0.14f + 0.2f * i, 0.86f, 0.09f, 0.05f, listOf(0xFFB8604A, 0xFF4A7A8A, 0xFFB8963A)[i % 3]); stones(0.14f + 0.2f * i, 0.88f, 6, 0.035f, 0.75f - 0.2f * i) }; hero(0, 2, lerp(0.9f, 0.08f, p), 0.56f + 0.02f * abs(sin(t * 8f)), 0.07f); tag(0, 0.5f, 0.24f, 0.3f, gold = true) },
    { place(Land.Dusk, 0.84f); river(0.9f, 0.12f, 0f); tag(0, 0.3f, 0.36f, 0.25f); for (i in 0..3) horse(lerp(0.3f, 0.06f, go(0.6f, 1f)) + 0.09f * i, 0.9f, 0.12f, c = 0xFF2A1E22, run = go(0.55f, 0.7f)); hero(0, 2, lerp(1.0f, 0.74f, go(0.3f, 0.8f)), 0.58f, 0.075f); no(0.54f, 0.72f, 0.04f, 0.7f); tag(1, 0.52f, 0.2f, 0.75f, gold = true) },
    { rasul(0.24f, 0.4f); hero(0, 2, 0.62f, 0.44f, 0.09f); icon("coin", 0.5f, 0.76f, 0.12f, at = 0.6f); tag(0, 0.46f, 0.92f, 0.62f); icon("coin", 0.76f, 0.76f, 0.12f, at = 0.72f); tag(1, 0.78f, 0.92f, 0.74f); glow(0.62f, 0.44f, 0.22f, at = 0.3f) })

//@ qs-kaab-takhalluf : كعب|يوم تبوك ; أنا قادر عليه ; خرج الجيش|بالنفاق ; الكذب|على الصدق
internal fun DrawScope.qskaabtakhallufScene(a: ArtCtx) = tale(a, "qskaabtakhalluf", Land.Day, 0.84f,
    { for (i in 0..3) palm(0.06f + 0.09f * i, 0.88f, 0.3f); sahabi(0, 0.54f, 0.56f, 0f, 0.1f); for (i in 0..1) camel(0.78f + 0.13f * i, 0.93f, 0.17f, 0.5f); tag(1, 0.76f, 0.26f, 0.2f) },
    { val u = p * 3f; val q = u - u.toInt(); house(0.84f, 0.9f, 0.24f); hero(0, 0, lerp(0.7f, 0.36f, sin(3.14f * q)), 0.6f, 0.08f); sun(lerp(0.9f, 0.1f, q), 0.36f - 0.2f * sin(3.14f * q), 0.035f); sack(0.24f, 0.93f, 0.12f, k = 0.5f); tag(0, 0.42f, 0.3f, 0.6f, gold = true) },
    { for (i in 0..9) camel(lerp(0.4f, -0.5f, p) + 0.07f * i, 0.8f, 0.09f, c = 0xFF7A5A3E, walk = t * 5f + i); tag(0, 0.24f, 0.4f, 0.12f); hero(0, 0, 0.72f, 0.62f, 0.085f); men(1, 0.88f, 0.88f, 0.94f, 0.15f, 0.55f, 0xFF4A4A4A); tag(1, 0.86f, 0.4f, 0.65f); man(0.56f, 0.94f, 0.13f, 0.75f, 0xFF8A8A7A, lean = 0.25f) },
    { place(Land.Night, 0.84f); hero(0, 0, 0.5f, 0.66f, 0.085f); way(0.42f, 0.6f, 0.12f, 0.3f, 0.1f, 0.4f, 0xFFE8A0A0); tag(0, 0.18f, 0.2f, 0.15f, k = out(0.65f)); no(0.16f, 0.34f, 0.045f, 0.62f); way(0.58f, 0.6f, 0.86f, 0.3f, 0.55f, 0.85f); glow(0.86f, 0.28f, 0.18f, at = 0.7f); tag(1, 0.8f, 0.2f, 0.72f, gold = true) })

//@ qs-kaab-khamsun : ما كان لي من عذر|كعب ; فقد صدق ; تنكرت له الأرض|فلا يرد ; ملك غسان|في التنور
internal fun DrawScope.qskaabkhamsunScene(a: ArtCtx) = tale(a, "qskaabkhamsun", Land.Hall, 0.86f,
    { rasul(0.24f, 0.4f); men(10, 0.44f, 0.94f, 0.94f, 0.13f, c = 0xFF4A4A4E, k = out(0.45f)); sahabi(1, 0.62f, 0.56f, 0.45f, 0.095f); voice(0.5f, 0.52f, 0.1f, at = 0.6f); tag(0, 0.6f, 0.24f, 0.65f, gold = true) },
    { rasul(0.24f, 0.4f); hero(0, 1, 0.64f, 0.56f, 0.09f); yes(0.8f, 0.42f, 0.045f, 0.12f); tag(0, 0.6f, 0.24f, 0.12f, gold = true); for (i in 0..1) w(0.78f + 0.11f * i, 0.76f, 0.045f, 0.6f); for (i in 0..2) icon("lips", 0.36f + 0.0f * i, 0.8f, 0.09f, at = 0.6f); no(0.36f, 0.8f, 0.055f, 0.68f) },
    { place(Land.Dusk, 0.84f); dark(0.35f); town(0.5f, 0.82f, 0.94f, 7, c = 0xFF6A5A5E); for (i in 0..5) man(0.08f + 0.17f * i + (if (i < 3) -0.06f else 0.06f) * p, 0.94f, 0.16f, c = 0xFF3A3A44, k = if (i == 2 || i == 3) 0.5f else 1f); hero(0, 1, 0.5f, 0.62f, 0.08f); tag(0, 0.5f, 0.2f, 0.2f); voice(0.6f, 0.62f, 0.09f, 1f, 0.6f); no(0.74f, 0.54f, 0.035f, 0.75f); tag(1, 0.78f, 0.38f, 0.78f) },
    { place(Land.Night, 0.84f); hero(0, 1, 0.7f, 0.52f, 0.085f); scroll(lerp(0.56f, 0.26f, go(0.6f, 0.85f)), 0.52f + 0.22f * go(0.6f, 0.85f), 0.12f, k = out(0.85f)); icon("crown", 0.5f, 0.3f, 0.08f, k = out(0.6f)); tag(0, 0.46f, 0.16f, 0.08f); hill(0.24f, 0.93f, 0.2f, 0.13f, 0xFF6A4434); fire(0.24f, 0.74f, 0.12f, 0.45f); tag(1, 0.24f, 0.4f, 0.7f, gold = true) })

//@ qs-kaab-bishara : الليلة الخمسين|كعب ; أبشر ; فخر ساجدا|ثوبيه ; بخير يوم
internal fun DrawScope.qskaabbisharaScene(a: ArtCtx) = tale(a, "qskaabbishara", Land.Night, 0.84f,
    { mount(0.18f, 0.88f, 0.46f, 0xFF3A3654); house(0.74f, 0.92f, 0.36f); sahabi(1, 0.74f, 0.5f, 0f, 0.075f); dots(50, 0.42f, 0.14f, 25, 0.022f, 0.005f, 0xFFF3E3BC, 0.05f, 0.6f); tag(0, 0.42f, 0.32f, 0.4f) },
    { place(Land.Dawn, 0.84f); mount(0.18f, 0.88f, 0.46f, 0xFF6A4A5A); man(0.18f, 0.5f, 0.09f, 0.02f, 0xFF2E6A58, arms = 1f); for (i in 0..3) ring(0.18f, 0.44f, 0.05f + 0.6f * fract(t * 0.4f + 0.25f * i), 0xFFFFE2A0, 0.1f, 0.006f, 0.8f); house(0.74f, 0.92f, 0.36f); hero(0, 1, 0.74f, 0.52f, 0.075f); tag(0, 0.48f, 0.2f, 0.4f, gold = true) },
    { place(Land.Dawn, 0.84f); house(0.74f, 0.92f, 0.36f); hero(0, 1, 0.7f, lerp(0.52f, 0.58f, go(0f, 0.2f)), 0.07f); glow(0.7f, 0.58f, 0.22f, at = 0.1f); tag(0, 0.7f, 0.24f, 0.12f, gold = true); man(0.24f, 0.94f, 0.19f, 0.4f, 0xFF2E6A58); shirt(lerp(0.6f, 0.36f, go(0.45f, 0.75f)), 0.68f, 0.12f, 0.42f); shirt(lerp(0.66f, 0.44f, go(0.5f, 0.8f)), 0.74f, 0.12f, 0.46f, 0xFFB8C8D0); tag(1, 0.36f, 0.42f, 0.6f) },
    { place(Land.Hall, 0.86f); rasul(0.34f, 0.42f); glow(0.34f, 0.42f, 0.3f, 0xFFFFF6D8, 1f, 0.1f); hero(0, 1, 0.72f, 0.54f, 0.085f); men(9, 0.04f, 0.96f, 0.95f, 0.1f, c = 0xFF2E5A48); voice(0.5f, 0.44f, 0.12f, 1f, 0.4f); tag(0, 0.56f, 0.2f, 0.5f, gold = true) })

//@ qs-asma : أسماء|الطعام والماء ; نطاقها ; شقيه باثنين|السقاء|السفرة ; ذات النطاقين
internal fun DrawScope.qsasmaScene(a: ArtCtx) = tale(a, "qsasma", Land.Hall, 0.86f,
    { lamp(0.1f, 0.5f, 0.06f); sahabi(0, 0.74f, 0.52f, 0f, 0.09f); sack(0.34f, 0.94f, 0.17f, 0.35f); icon("cup", 0.52f, 0.88f, 0.12f, at = 0.5f); tag(1, 0.42f, 0.4f, 0.5f) },
    { hero(0, 0, 0.74f, 0.5f, 0.085f); sack(0.3f, 0.94f, 0.17f); tagq(0.3f, 0.5f, 0.1f); cloth(0.54f, 0.68f, 0.34f, 0.05f, 0xFFB8604A, 0.5f); tag(0, 0.5f, 0.34f, 0.55f, gold = true) },
    { val q = go(0.12f, 0.35f); cloth(0.5f - 0.0f, 0.36f - 0.02f * q, 0.44f, 0.028f, 0xFFB8604A); cloth(0.5f, 0.44f + 0.05f * q, 0.44f, 0.028f, 0xFFB8604A); tag(0, 0.5f, 0.16f, 0.15f, gold = true); icon("cup", 0.72f, 0.82f, 0.15f, at = 0.5f); line(0.64f, 0.8f, 0.8f, 0.8f, 0.016f, 0xFFB8604A, 0.55f, 0.65f); tag(1, 0.72f, 0.62f, 0.55f); sack(0.28f, 0.93f, 0.18f, 0.72f); line(0.22f, 0.76f, 0.34f, 0.76f, 0.018f, 0xFFB8604A, 0.78f, 0.88f); tag(2, 0.28f, 0.6f, 0.78f) },
    { hero(0, 0, 0.5f, 0.52f, 0.11f); glow(0.5f, 0.52f, 0.3f, at = 0.15f); cloth(0.24f, 0.66f, 0.2f, 0.035f, 0xFFB8604A, 0.2f); cloth(0.76f, 0.66f, 0.2f, 0.035f, 0xFFB8604A, 0.25f); tag(0, 0.5f, 0.18f, 0.3f, gold = true) })

//@ qs-abuayyub : أبي أيوب|في الأسفل|في الأعلى ; فوق رأس رسول الله ﷺ|في جانب الغرفة ; السفل أرفق|لا أعلو ; موضع أصابعه
internal fun DrawScope.qsabuayyubScene(a: ArtCtx) = tale(a, "qsabuayyub", Land.Dusk, 0.92f,
    { floors(); rasul(0.4f, 0.66f, 0.1f); tag(1, 0.78f, 0.74f, 0.45f); sahabi(0, 0.5f, 0.32f, 0.05f, 0.075f); tag(2, 0.78f, 0.34f, 0.65f) },
    { place(Land.Night, 0.92f); floors(); rasul(0.4f, 0.66f); hero(0, 0, lerp(0.42f, 0.72f, go(0.55f, 0.95f)), 0.34f, 0.072f); way(0.4f, 0.5f, 0.4f, 0.58f, 0.15f, 0.35f, 0xFFE8A0A0); tag(0, 0.42f, 0.12f, 0.2f); tag(1, 0.76f, 0.12f, 0.75f, gold = true) },
    { floors(); rasul(0.36f, 0.66f); voice(0.48f, 0.64f, 0.08f, 1f, 0.3f); tag(0, 0.74f, 0.7f, 0.35f); hero(0, 0, 0.7f, 0.34f, 0.072f); tag(1, 0.4f, 0.32f, 0.7f, gold = true) },
    { floors(); val q = go(0.02f, 0.3f); rasul(0.4f, lerp(0.66f, 0.28f, q), named = false); hero(0, 0, 0.66f, lerp(0.34f, 0.72f, q), 0.072f); table(0.42f, 0.86f, 0.2f, 0.4f); glow(0.38f, 0.83f, 0.06f, at = 0.55f); tag(0, 0.4f, 0.66f, 0.6f, gold = true) })

//@ qs-dayf : من يضيف هذا|رجل جائع ; قوت صبياني ; كأنها تصلح السراج|فأطفأته ; جائعين|ضحك الله الليلة
internal fun DrawScope.qsdayfScene(a: ArtCtx) = tale(a, "qsdayf", Land.Day, 0.84f,
    { man(lerp(0.06f, 0.28f, go(0f, 0.35f)), 0.94f, 0.19f, c = 0xFF6A5A42, lean = 0.12f); tag(1, 0.28f, 0.4f, 0.12f); rasul(0.7f, 0.42f); voice(0.56f, 0.42f, 0.1f, at = 0.6f); tag(0, 0.5f, 0.2f, 0.65f, gold = true) },
    { place(Land.Hall, 0.86f); lamp(0.5f, 0.6f, 0.09f); man(0.24f, 0.94f, 0.22f, c = 0xFF2E6A58); woman(0.7f, 0.94f, 0.21f, c = 0xFF6A4A6A); for (i in 0..1) child(0.82f + 0.07f * i, 0.94f, 0.1f, 0.3f); table(0.5f, 0.92f, 0.15f, 0.45f); tag(0, 0.6f, 0.26f, 0.5f) },
    { place(Land.Hall, 0.86f); for (i in 0..1) lying(0.76f + 0.1f * i, 0.93f, 0.08f, 0.1f, 0xFF7A5A48); dark(0.7f * go(0.72f, 0.82f)); woman(0.62f, 0.94f, 0.21f, c = 0xFF6A4A6A); lamp(0.48f, 0.62f, 0.09f, 1f - go(0.7f, 0.78f)); tag(0, 0.46f, 0.24f, 0.45f); tag(1, 0.46f, 0.4f, 0.78f, gold = true) },
    { place(Land.Hall, 0.86f); dark(0.72f, c = 0xFF06070F); glow(0.5f, 0.7f, 0.3f, 0xFF7A88C0, 0.35f); sit(0.24f, 0.94f, 0.18f, c = 0xFF4A5A5A, face = 1f); sit(0.62f, 0.94f, 0.18f, c = 0xFF4A4A5E); sit(0.78f, 0.94f, 0.18f, c = 0xFF2E5A48); table(0.43f, 0.93f, 0.17f); tag(0, 0.7f, 0.48f, 0.15f); glow(0.5f, 0.1f, 0.4f, 0xFFFFE8B0, 0.8f, 0.6f); tag(1, 0.5f, 0.2f, 0.65f, gold = true) })

//@ qs-ummsulaym : أم سليم|لا تحدثوا أبا طلحة ; عشاءه|سؤالا غريبا ; عارية|فاحتسب ابنك ; بالبركة|عبد الله
internal fun DrawScope.qsummsulaymScene(a: ArtCtx) = tale(a, "qsummsulaym", Land.Hall, 0.86f,
    { sahabi(0, 0.66f, 0.5f, 0f, 0.09f); cloth(0.28f, 0.84f, 0.2f, 0.05f, 0xFFE8E2D4, 0.05f); lamp(0.12f, 0.6f, 0.06f); tag(1, 0.6f, 0.22f, 0.5f) },
    { hero(0, 0, 0.72f, 0.5f, 0.085f); w(0.26f, 0.54f, 0.08f, 0.02f); table(0.48f, 0.9f, 0.26f, 0.08f); tag(0, 0.48f, 0.7f, 0.15f); voice(0.6f, 0.5f, 0.09f, at = 0.6f); tagq(0.44f, 0.4f, 0.7f); tag(1, 0.46f, 0.22f, 0.7f, gold = true) },
    { hero(0, 0, 0.8f, 0.46f, 0.075f); w(0.18f, 0.46f, 0.075f); house(0.32f, 0.9f, 0.2f, c = 0xFFB89868); house(0.68f, 0.9f, 0.2f, c = 0xFFC8A878); icon("cup", if (p < 0.4f) lerp(0.68f, 0.32f, go(0.08f, 0.35f)) else lerp(0.32f, 0.68f, go(0.42f, 0.62f)), 0.58f, 0.1f, 0xFFF0CE7A); tag(0, 0.5f, 0.38f, 0.2f); tag(1, 0.5f, 0.18f, 0.8f, gold = true) },
    { rasul(0.28f, 0.42f); dua(0.46f, 0.36f, 0.09f, 0.2f); tag(0, 0.48f, 0.18f, 0.25f, gold = true); hero(0, 0, 0.84f, 0.46f, 0.07f); w(0.68f, 0.46f, 0.065f); sahabi(1, 0.76f, 0.78f, 0.65f, 0.065f); glow(0.76f, 0.78f, 0.16f, at = 0.65f) })

//@ qs-bayruha : أبو طلحة|بيرحاء ; من ماء فيه طيب ; مما تحب ; صدقة لله|مال رابح
internal fun DrawScope.qsbayruhaScene(a: ArtCtx) = tale(a, "qsbayruha", Land.Day, 0.84f,
    { for (i in 0..5) palm(0.08f + 0.1f * i, 0.88f + 0.02f * (i % 2), 0.3f + 0.05f * (i % 3), 0.02f * i); masjid(0.84f, 0.88f, 0.24f); sahabi(0, 0.74f, 0.42f, 0f, 0.085f); tag(1, 0.32f, 0.2f, 0.55f, gold = true) },
    { for (i in 0..5) palm(0.08f + 0.17f * i, 0.88f, 0.32f + 0.05f * (i % 3)); well(0.6f, 0.94f, 0.18f, 0.1f); rasul(0.38f, 0.5f); tag(0, 0.66f, 0.56f, 0.5f) },
    { for (i in 0..3) palm(0.06f + 0.1f * i, 0.88f, 0.32f + 0.05f * (i % 3)); beam(0.7f, 0.5f, 0.05f); hero(0, 0, 0.7f, 0.6f, 0.085f); icon("book", 0.7f, 0.3f, 0.12f, at = 0.15f); glow(0.2f, 0.6f, 0.26f, at = 0.6f); tag(0, 0.44f, 0.2f, 0.55f, gold = true) },
    { for (i in 0..5) palm(0.08f + 0.1f * i, 0.88f, 0.3f + 0.05f * (i % 3)); glow(0.34f, 0.6f, 0.34f, at = 0.15f); hero(0, 0, 0.66f, 0.66f, 0.07f); rasul(0.86f, 0.4f); tag(0, 0.34f, 0.16f, 0.2f, gold = true); tag(1, 0.66f, 0.2f, 0.55f); for (i in 0..3) house(0.12f + 0.13f * i, 0.96f, 0.09f, 0.75f + 0.04f * i, 1f) })

//@ qs-salman-darda : سلمان|أبي الدرداء ; حاجة في الدنيا ; حتى تأكل ; نم|قم الآن
internal fun DrawScope.qssalmandardaScene(a: ArtCtx) = tale(a, "qssalmandarda", Land.Hall, 0.86f,
    { sahabi(0, 0.7f, 0.5f, 0f, 0.085f); sahabi(1, 0.36f, 0.5f, 0.12f, 0.095f); line(0.46f, 0.5f, 0.62f, 0.5f, 0.01f, 0xFFF0CE7A, 0.25f, 0.4f); woman(0.14f, 0.94f, 0.2f, 0.65f, 0xFF7A7068) },
    { woman(0.3f, 0.94f, 0.22f, c = 0xFF7A7068); hero(0, 0, 0.74f, 0.5f, 0.085f); voice(0.44f, 0.54f, 0.1f, 1f, 0.3f); icon("mat", 0.54f, 0.88f, 0.12f, at = 0.6f); tag(0, 0.46f, 0.22f, 0.55f) },
    { hero(0, 0, 0.76f, 0.5f, 0.085f); hero(0, 1, 0.24f, 0.5f, 0.095f); table(0.5f, 0.88f, 0.32f, 0.05f); voice(0.64f, 0.5f, 0.09f, at = 0.3f); tag(0, 0.5f, 0.24f, 0.45f, gold = true) },
    { place(Land.Night, 0.86f); for (i in 0..11) line(0.1f + 0.068f * i, 0.24f, 0.155f + 0.068f * i, 0.24f, 0.03f, if (i < 9) 0xFF3A4A8A else 0xFFF0CE7A, 0.03f + 0.04f * i, 0.06f + 0.04f * i); tag(0, 0.36f, 0.4f, 0.15f); tag(1, 0.82f, 0.4f, 0.55f, gold = true); icon("bed", 0.34f, 0.8f, 0.2f, k = out(0.55f)); hero(0, 1, 0.42f, 0.66f, 0.08f, 0.55f); hero(0, 0, 0.62f, 0.66f, 0.075f, 0.55f); icon("mat", 0.42f, 0.92f, 0.11f, at = 0.6f); icon("mat", 0.62f, 0.92f, 0.11f, at = 0.6f) })

//@ qs-thabit : ثابت ; منكسا رأسه|شر ; رفع الصوت ; من أهل الجنة
internal fun DrawScope.qsthabitScene(a: ArtCtx) = tale(a, "qsthabit", Land.Hall, 0.86f,
    { rasul(0.28f, 0.42f); men(5, 0.44f, 0.68f, 0.94f, 0.14f, c = 0xFF2E5A48); ring(0.8f, 0.56f, 0.09f, 0xFFE8D8B0, 0.1f, 0.004f); sahabi(0, 0.8f, 0.56f, 0.3f, 0.085f, 0.6f); tagq(0.8f, 0.34f, 0.2f) },
    { place(Land.Night, 0.86f); dark(0.3f); house(0.5f, 0.94f, 0.56f, c = 0xFF6A5A5A); hero(0, 0, 0.5f, 0.74f, 0.085f); man(0.86f, 0.94f, 0.18f, c = 0xFF2E5A48); tag(0, 0.5f, 0.34f, 0.2f); voice(0.4f, 0.72f, 0.07f, at = 0.75f, c = 0xFFE8A0A0); tag(1, 0.24f, 0.6f, 0.8f) },
    { hero(0, 0, 0.66f, 0.56f, 0.09f); for (i in 0..3) ring(0.66f, 0.56f, 0.1f + 0.3f * fract(t * 0.4f + 0.25f * i), 0xFFFFC890, 0.05f, 0.006f, 0.8f); icon("book", 0.24f, 0.54f, 0.2f, at = 0.35f); beam(0.24f, 0.46f, 0.35f, 0.7f); tag(0, 0.24f, 0.26f, 0.42f, gold = true); glow(0.66f, 0.56f, 0.12f, 0xFF7088D8, 0.7f, 0.75f) },
    { place(Land.Garden, 0.84f); man(lerp(0.9f, 0.7f, go(0f, 0.3f)), 0.94f, 0.18f, c = 0xFF2E5A48); voice(0.6f, 0.62f, 0.09f, at = 0.25f); hero(0, 0, 0.4f, 0.56f, 0.09f); glow(0.4f, 0.56f, 0.26f, at = 0.6f); tag(0, 0.4f, 0.24f, 0.65f, gold = true) })

//@ qs-hanzala : حنظلة|أبو بكر|نافق حنظلة ; بالنار والجنة|بالأهل والأولاد ; لنلقى مثل هذا ; ساعة وساعة|الملائكة
internal fun DrawScope.qshanzalaScene(a: ArtCtx) = tale(a, "qshanzala", Land.Day, 0.84f,
    { town(0.5f, 0.82f, 0.94f, 7); sahabi(1, 0.74f, 0.56f, 0f, 0.085f); sahabi(0, lerp(0.1f, 0.34f, go(0f, 0.35f)), 0.58f, 0f, 0.085f); voice(0.46f, 0.54f, 0.09f, 1f, 0.6f, 0xFFE8A0A0); tag(2, 0.4f, 0.24f, 0.65f) },
    { hero(0, 0, 0.5f, 0.64f, 0.085f); fire(0.78f, 0.6f, 0.1f, 0.12f); tree(0.92f, 0.62f, 0.15f, 0.18f); rasul(0.84f, 0.32f, 0.02f, named = false); tag(0, 0.84f, 0.74f, 0.2f, gold = true); house(0.16f, 0.9f, 0.24f, 0.55f, 1f); for (i in 0..1) child(0.3f + 0.05f * i, 0.94f, 0.09f, 0.6f); tag(1, 0.2f, 0.42f, 0.65f) },
    { hero(0, 1, lerp(0.66f, 0.56f, go(0.4f, 1f)), 0.56f, 0.085f); hero(0, 0, lerp(0.86f, 0.76f, go(0.4f, 1f)), 0.6f, 0.08f); tag(0, 0.64f, 0.26f, 0.15f, gold = true); masjid(0.18f, 0.88f, 0.32f, 0.4f); way(0.7f, 0.88f, 0.34f, 0.88f, 0.5f, 0.95f) },
    { rasul(0.8f, 0.4f); hero(0, 0, 0.5f, 0.78f, 0.065f); for (i in 0..5) angel(0.1f + 0.055f * i, 0.24f + 0.04f * (i % 2), 0.014f, 0.25f); tag(1, 0.24f, 0.42f, 0.45f); icon("book", 0.36f, 0.62f, 0.13f, at = 0.75f); icon("house", 0.62f, 0.62f, 0.12f, at = 0.82f); tag(0, 0.5f, 0.16f, 0.75f, gold = true) })

//@ qs-usayd : أسيد|البقرة ; فتحركت الفرس|فسكت فسكنت ; ابنه يحيى ; الملائكة|المصابيح
internal fun DrawScope.qsusaydScene(a: ArtCtx) = tale(a, "qsusayd", Land.Night, 0.84f,
    { house(0.14f, 0.88f, 0.22f, lit = 1f); sahabi(0, 0.46f, 0.6f, 0f, 0.09f); icon("book", 0.46f, 0.88f, 0.12f, at = 0.3f); voice(0.36f, 0.56f, 0.09f, at = 0.4f); tag(1, 0.46f, 0.3f, 0.45f, gold = true); horse(0.82f, 0.92f, 0.24f, c = 0xFF6A4A3A) },
    { val move = (p * 6f).toInt() % 2 == 0; hero(0, 0, 0.36f, 0.6f, 0.085f); voice(0.48f, 0.58f, 0.09f, 1f, k = if (move) 1f else 0f); horse(0.78f, 0.92f, 0.28f, c = 0xFF6A4A3A, run = if (move) 1f else 0f); tag(0, 0.74f, 0.32f, 0.1f); tag(1, 0.32f, 0.3f, 0.3f) },
    { horse(0.8f, 0.92f, 0.28f, c = 0xFF6A4A3A, run = 0.6f); child(0.58f, 0.94f, 0.1f, 0.05f); tag(0, 0.56f, 0.46f, 0.15f); hero(0, 0, lerp(0.24f, 0.46f, go(0.3f, 0.7f)), 0.66f, 0.08f); for (i in 0..5) star(0.3f + 0.07f * i, 0.16f + 0.03f * (i % 2), 0.012f, 0.75f) },
    { cloud(0.5f, 0.24f, 0.17f, 0xFF4A5490, k = 0.7f); for (i in 0..13) { glow(0.28f + 0.034f * i, 0.22f + 0.06f * (i % 3), 0.03f, 0xFFDDEBFF, 0.9f, 0.05f + 0.02f * i); angel(0.28f + 0.034f * i, 0.22f + 0.06f * (i % 3), 0.009f, 0.05f + 0.02f * i) }; tag(1, 0.2f, 0.5f, 0.2f); hero(0, 0, 0.5f, 0.78f, 0.075f); for (i in 0..2) ring(0.5f, 0.78f, 0.09f + 0.16f * fract(t * 0.4f + 0.33f * i), 0xFFFFE2A0, 0.3f, 0.004f, 0.7f); tag(0, 0.76f, 0.5f, 0.45f, gold = true) })

//@ qs-masjid : تنظف مسجد النبي ﷺ ; صغروا أمرها ; دلوني على قبرها ; فصلى عليها
internal fun DrawScope.qsmasjidScene(a: ArtCtx) = tale(a, "qsmasjid", Land.Day, 0.84f,
    { masjid(0.42f, 0.88f, 0.56f); woman(lerp(0.3f, 0.76f, p), 0.94f, 0.16f, c = 0xFF4A3A34, lean = 0.12f, k = out(0.85f)); line(lerp(0.34f, 0.8f, p), 0.8f, lerp(0.38f, 0.84f, p), 0.94f, 0.006f, 0xFFB8904E, 0f, 0.02f, out(0.85f)); swarm(lerp(0.42f, 0.88f, p), 0.93f, 0.03f, 8, 0f, 0xFFB08A50, 1f, 0.003f, out(0.85f)); tag(0, 0.44f, 0.26f, 0.15f, gold = true) },
    { masjid(0.24f, 0.88f, 0.4f); rasul(0.44f, 0.4f); men(5, 0.68f, 0.94f, 0.94f, 0.16f, c = 0xFF2E5A48); voice(0.64f, 0.6f, 0.08f, at = 0.2f); grave(0.44f, 0.94f, 0.1f, 0.3f); tag(0, 0.74f, 0.4f, 0.55f) },
    { rasul(0.7f, 0.42f); grave(0.22f, 0.92f, 0.17f, 0.05f); way(0.66f, 0.74f, 0.32f, 0.88f, 0.4f, 0.9f); tag(0, 0.4f, 0.26f, 0.5f, gold = true) },
    { place(Land.Dawn, 0.84f); grave(0.5f, 0.92f, 0.2f); rasul(0.5f, 0.42f); glow(0.5f, 0.84f, 0.26f, 0xFFFFF2C8, 0.9f, 0.35f); tag(0, 0.24f, 0.28f, 0.2f, gold = true) })
