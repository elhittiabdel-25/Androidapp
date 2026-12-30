package app.usulcards.data

/**
 * The city that stands for a section on the map (ui/MapScreen.kt), and why this one: most often the scholar whose book
 * the section's cards are taken from, or are close to. No learner's name is written over the three [holy] cities.
 * [label] is written under the name on the map when the section's own title could be misread there.
 */
data class City(val id: String, val name: String, val why: String, val holy: Boolean = false, val label: String? = null)

object Cities {
    /** One for each section, by the section's id (tools/cards/categories.py); its place is in ui/MapData.kt. */
    val all = listOf(
        City("sira", "المدينة النبوية", "دار هجرة النبي ﷺ: فيها بنى مسجده، وعاش عشر سنين حتى توفاه الله.", holy = true),
        City("hajj", "مكة المكرمة", "فيها بيت الله الحرام، وإليه يحج المسلمون من كل بلد.", holy = true),
        City("tahara", "القدس", "إليها أُسري بالنبي ﷺ، ثم عُرج به إلى السماء، ففُرضت عليه الصلوات الخمس.", holy = true),
        City("anbiya", "طور سيناء", "عند هذا الجبل كلّم الله موسى عليه السلام، وموسى أكثر الأنبياء ذكرًا في القرآن."),
        City("sahaba", "البصرة", "نزلها أنس بن مالك رضي الله عنه، خادم النبي ﷺ، وعنه رُوي كثير من هذه القصص."),
        City("adhkar", "دمشق", "مدينة ابن القيم، صاحب «الوابل الصيب» في فضل الذكر وفوائده."),
        City("manhaj", "بغداد", "مدينة الإمام أحمد بن حنبل، إمام أهل السنة، الذي ثبت على قولهم يوم المحنة."),
        City("quran", "القاهرة", "مدينة السيوطي، صاحب «الإتقان في علوم القرآن»."),
        City("shirk", "الدرعية", "منها انتشرت دعوة الشيخ محمد بن عبد الوهاب إلى التوحيد، وهو صاحب «نواقض الإسلام».", label = "التحذير من الشرك"),
        City("tawhid", "اليمن", "إليه بعث النبي ﷺ معاذًا، وأمره أن يكون أول ما يدعوهم إليه شهادة أن لا إله إلا الله."),
        City("hadith", "بخارى", "بلد الإمام البخاري، صاحب أصح كتاب بعد كتاب الله."),
        City("iman", "نيسابور", "بلد الإمام مسلم، وأول كتب صحيحه بعد مقدمته كتاب الإيمان."),
        City("akhlaq", "ترمذ", "بلد الإمام الترمذي، الذي جمع في «الشمائل» صفة النبي ﷺ وأخلاقه."),
        City("atima", "سجستان", "بلد الإمام أبي داود، وفي سننه كتاب الأطعمة وكتاب الأيمان والنذور."),
        City("tajwid", "شيراز", "فيها توفي ابن الجزري، صاحب «المقدمة الجزرية»، ودُفن في دار القرآن التي أنشأها."),
        City("siyam", "عنيزة", "بلد الشيخ ابن عثيمين، صاحب «مجالس شهر رمضان»."),
        City("usra", "القيروان", "مدينة ابن أبي زيد القيرواني، الذي كتب «الرسالة» ليتعلمها الأولاد كما يتعلمون القرآن."),
        City("muamalat", "فاس", "فيها جامع القرويين والأسواق من حوله، فالتاجر فيها قريب من العالم."),
        City("jinayat", "قرطبة", "مدينة القضاء في الأندلس، وفي قضاتها ألّف الخشني كتابه «قضاة قرطبة»."),
    )
    private val byId = all.associateBy { it.id }
    fun of(id: String?): City? = byId[id]
}

/** The test of a section: its questions and the answers so far. Eight right in ten raise the learner's flag there. */
data class CityTest(val city: String, val round: RoundState) {
    val need: Int get() = Rounds.need(round.specs.size)
    val passed: Boolean get() = round.done && round.right >= need

    fun format(): String = "$city#${round.format()}"

    companion object {
        fun parse(s: String?): CityTest? {
            val (city, rest) = s.orEmpty().split('#', limit = 2).takeIf { it.size == 2 } ?: return null
            return RoundState.parse(rest)?.let { CityTest(city, it) }
        }
    }
}
