package com.example.data.curriculum

import com.example.data.model.ArabicForms
import com.example.data.model.ArabicLetter
import com.example.data.model.WordPosition

object ArabicLettersDataPart2 {
    private val H = ArabicLettersHelper

    val letters: List<ArabicLetter> = listOf(
        // 15. Dad (ض)
        ArabicLetter(
            id = "dad", order = 15, baseChar = 'ض', displayLetter = "ض",
            nameAr = "ضَاد", nameEn = "Dad", phoneticSound = "ḍ (deep d)", phoneticSpeech = "ضَ",
            strokeHint = "Same oval loop and bowl as Sad, with one dot above the loop.",
            forms = ArabicForms(
                isolated = "ض", initial = "ضـ", medial = "ـضـ", finalConnected = "ـض", finalIsolated = "ض",
                shapeExplanationAr = "الضَّادُ مِثْلُ الصَّادِ وَفَوْقَهَا نُقْطَةٌ وَاحِدَةٌ.",
                shapeExplanationEn = "Dad looks just like Sad with one dot above."
            ),
            shortVowels = H.buildDefaultVowels("ض", "ضَبْع" to "Hyena", "ضُفْدَع" to "Frog", "ضِرْس" to "Molar"),
            longVowels = H.buildLongVowels("ضَا", "ضُو", "ضِي", "ضَابِط" to "Officer", "وُضُوء" to "Wudu", "مَرِيض" to "Sick"),
            tanween = H.buildTanween("ض", "ضًا", "أَرْضًا" to "Earth", "حَوْضٌ" to "Pool", "بَيْضٍ" to "Eggs"),
            initialWords = listOf(
                H.w("ضُفْدَع", "Frog", WordPosition.INITIAL, "🐸", "dad_i1"),
                H.w("ضَوْء", "Light", WordPosition.INITIAL, "💡", "dad_i2"),
                H.w("ضِرْس", "Tooth", WordPosition.INITIAL, "🦷", "dad_i3")
            ),
            medialWords = listOf(
                H.w("أَخْضَر", "Green", WordPosition.MEDIAL, "🟢", "dad_m1"),
                H.w("خُضَار", "Vegetables", WordPosition.MEDIAL, "🥦", "dad_m2"),
                H.w("فَضَاء", "Space", WordPosition.MEDIAL, "🌌", "dad_m3")
            ),
            finalWords = listOf(
                H.w("بَيْض", "Eggs", WordPosition.FINAL, "🥚", "dad_f1"),
                H.w("أَرْض", "Earth", WordPosition.FINAL, "🌍", "dad_f2"),
                H.w("حَوْض", "Basin / Pool", WordPosition.FINAL, "🛁", "dad_f3")
            )
        ),
        // 16. Taa (ط)
        ArabicLetter(
            id = "taa", order = 16, baseChar = 'ط', displayLetter = "ط",
            nameAr = "طَاء", nameEn = "Taa", phoneticSound = "ṭ (deep t)", phoneticSpeech = "طَ",
            strokeHint = "Make an oval loop along the line, then draw a tall vertical stick down onto it.",
            forms = ArabicForms(
                isolated = "ط", initial = "طـ", medial = "ـطـ", finalConnected = "ـط", finalIsolated = "ط",
                shapeExplanationAr = "الطَّاءُ تُحَافِظُ عَلَى شَكْلِهَا فِي كُلِّ مَوَاقِعِ الْكَلِمَةِ.",
                shapeExplanationEn = "Taa keeps its loop and tall vertical stick in all positions."
            ),
            shortVowels = H.buildDefaultVowels("ط", "طَائِرَة" to "Airplane", "طُيُور" to "Birds", "طِفْل" to "Child"),
            longVowels = H.buildLongVowels("طَا", "طُو", "طِي", "طَاوِلَة" to "Table", "طُوب" to "Brick", "بِطِّيخ" to "Watermelon"),
            tanween = H.buildTanween("ط", "طًا", "قِطًّا" to "Cat", "مُشْطٌ" to "Comb", "خَيْطٍ" to "Thread"),
            initialWords = listOf(
                H.w("طَائِرَة", "Airplane", WordPosition.INITIAL, "✈️", "taa_i1"),
                H.w("طَمَاطِم", "Tomato", WordPosition.INITIAL, "🍅", "taa_i2"),
                H.w("طَبِيب", "Doctor", WordPosition.INITIAL, "🩺", "taa_i3")
            ),
            medialWords = listOf(
                H.w("بَطَّة", "Duck", WordPosition.MEDIAL, "🦆", "taa_m1"),
                H.w("مَطَر", "Rain", WordPosition.MEDIAL, "🌧️", "taa_m2"),
                H.w("قِطَار", "Train", WordPosition.MEDIAL, "🚂", "taa_m3")
            ),
            finalWords = listOf(
                H.w("قِطّ", "Cat", WordPosition.FINAL, "🐱", "taa_f1"),
                H.w("خَيْط", "Thread", WordPosition.FINAL, "🧵", "taa_f2"),
                H.w("مُشْط", "Comb", WordPosition.FINAL, "💇", "taa_f3")
            )
        ),
        // 17. Zaa (ظ)
        ArabicLetter(
            id = "zaa", order = 17, baseChar = 'ظ', displayLetter = "ظ",
            nameAr = "ظَاء", nameEn = "Zaa", phoneticSound = "ẓ (deep dh)", phoneticSpeech = "ظَ",
            strokeHint = "Same shape as Taa, with one dot beside the tall stick.",
            forms = ArabicForms(
                isolated = "ظ", initial = "ظـ", medial = "ـظـ", finalConnected = "ـظ", finalIsolated = "ظ",
                shapeExplanationAr = "الظَّاءُ مِثْلُ الطَّاءِ وَفَوْقَهَا نُقْطَةٌ وَاحِدَةٌ.",
                shapeExplanationEn = "Zaa keeps the same shape as Taa with one dot above."
            ),
            shortVowels = H.buildDefaultVowels("ظ", "ظَرْف" to "Envelope", "ظُفْر" to "Nail", "ظِلّ" to "Shadow"),
            longVowels = H.buildLongVowels("ظَا", "ظُو", "ظِي", "نَظَّارَة" to "Glasses", "مَحْظُوظ" to "Lucky", "نَظِيف" to "Clean"),
            tanween = H.buildTanween("ظ", "ظًا", "حَظًّا" to "Luck", "لَفْظٌ" to "Word", "ظَرْفٍ" to "Envelope"),
            initialWords = listOf(
                H.w("ظَرْف", "Envelope", WordPosition.INITIAL, "✉️", "zaa_i1"),
                H.w("ظَبْي", "Deer", WordPosition.INITIAL, "🦌", "zaa_i2"),
                H.w("ظِلّ", "Shadow", WordPosition.INITIAL, "🌗", "zaa_i3")
            ),
            medialWords = listOf(
                H.w("نَظَّارَة", "Glasses", WordPosition.MEDIAL, "👓", "zaa_m1"),
                H.w("مِظَلَّة", "Umbrella", WordPosition.MEDIAL, "☂️", "zaa_m2"),
                H.w("عَظْمَة", "Bone", WordPosition.MEDIAL, "🦴", "zaa_m3")
            ),
            finalWords = listOf(
                H.w("حَفِظَ", "He memorized", WordPosition.FINAL, "🧠", "zaa_f1"),
                H.w("حَظّ", "Good fortune", WordPosition.FINAL, "🍀", "zaa_f2"),
                H.w("لَفْظ", "Pronunciation", WordPosition.FINAL, "🗣️", "zaa_f3")
            )
        ),
        // 18. Ayn (ع)
        ArabicLetter(
            id = "ayn", order = 18, baseChar = 'ع', displayLetter = "ع",
            nameAr = "عَيْن", nameEn = "Ayn", phoneticSound = "ʿ (deep throat a)", phoneticSpeech = "عَ",
            strokeHint = "Draw a small C curve sitting on the line, then a big C curve below.",
            forms = ArabicForms(
                isolated = "ع", initial = "عـ", medial = "ـعـ", finalConnected = "ـع", finalIsolated = "ع",
                shapeExplanationAr = "العَيْنُ تَنْغَلِقُ فِي الْوَسَطِ وَالنِّهَايَةِ الْمُتَّصِلَةِ.",
                shapeExplanationEn = "Ayn opens on the right at the start, and closes into a neat triangle in medial/final connected forms."
            ),
            shortVowels = H.buildDefaultVowels("ع", "عَسَل" to "Honey", "عُصْفُور" to "Bird", "عِنَب" to "Grapes"),
            longVowels = H.buildLongVowels("عَا", "عُو", "عِي", "عَالِم" to "Scientist", "عُود" to "Lute", "عِيد" to "Eid"),
            tanween = H.buildTanween("ع", "عًا", "شَمْعًا" to "Wax", "ضَفْدَعٌ" to "Frog", "إِصْبَعٍ" to "Finger"),
            initialWords = listOf(
                H.w("عَيْن", "Eye", WordPosition.INITIAL, "👁️", "ayn_i1"),
                H.w("عِنَب", "Grapes", WordPosition.INITIAL, "🍇", "ayn_i2"),
                H.w("عَسَل", "Honey", WordPosition.INITIAL, "🍯", "ayn_i3")
            ),
            medialWords = listOf(
                H.w("ثَعْلَب", "Fox", WordPosition.MEDIAL, "🦊", "ayn_m1"),
                H.w("مِلْعَقَة", "Spoon", WordPosition.MEDIAL, "🥄", "ayn_m2"),
                H.w("شَمْعَة", "Candle", WordPosition.MEDIAL, "🕯️", "ayn_m3")
            ),
            finalWords = listOf(
                H.w("ضُفْدَع", "Frog", WordPosition.FINAL, "🐸", "ayn_f1"),
                H.w("إِصْبَع", "Finger", WordPosition.FINAL, "☝️", "ayn_f2"),
                H.w("شَمْع", "Wax", WordPosition.FINAL, "🕯️", "ayn_f3")
            )
        ),
        // 19. Ghayn (غ)
        ArabicLetter(
            id = "ghayn", order = 19, baseChar = 'غ', displayLetter = "غ",
            nameAr = "غَيْن", nameEn = "Ghayn", phoneticSound = "gh", phoneticSpeech = "غَ",
            strokeHint = "Same shape as Ayn, with one dot above.",
            forms = ArabicForms(
                isolated = "غ", initial = "غـ", medial = "ـغـ", finalConnected = "ـغ", finalIsolated = "غ",
                shapeExplanationAr = "الغَيْنُ مِثْلُ الْعَيْنِ وَفَوْقَهَا نُقْطَةٌ.",
                shapeExplanationEn = "Ghayn changes shape just like Ayn and always carries one dot on top."
            ),
            shortVowels = H.buildDefaultVowels("غ", "غَزَال" to "Gazelle", "غُرَاب" to "Crow", "غِذَاء" to "Food"),
            longVowels = H.buildLongVowels("غَا", "غُو", "غِي", "غَابَة" to "Forest", "غُول" to "Ogre", "صَغِير" to "Small"),
            tanween = H.buildTanween("غ", "غًا", "فَرَاغًا" to "Space", "صَمْغٌ" to "Glue", "بَلِيغٍ" to "Eloquent"),
            initialWords = listOf(
                H.w("غَزَال", "Gazelle", WordPosition.INITIAL, "🦌", "ghayn_i1"),
                H.w("غَيْمَة", "Cloud", WordPosition.INITIAL, "☁️", "ghayn_i2"),
                H.w("غُرَاب", "Crow", WordPosition.INITIAL, "🐦‍⬛", "ghayn_i3")
            ),
            medialWords = listOf(
                H.w("بَبَّغَاء", "Parrot", WordPosition.MEDIAL, "🦜", "ghayn_m1"),
                H.w("صَغِير", "Small", WordPosition.MEDIAL, "🐣", "ghayn_m2"),
                H.w("مَغَارَة", "Cave", WordPosition.MEDIAL, "🕳️", "ghayn_m3")
            ),
            finalWords = listOf(
                H.w("صَمْغ", "Glue", WordPosition.FINAL, "🧴", "ghayn_f1"),
                H.w("فَرَاغ", "Empty space", WordPosition.FINAL, "⬜", "ghayn_f2"),
                H.w("دِمَاغ", "Brain", WordPosition.FINAL, "🧠", "ghayn_f3")
            )
        ),
        // 20. Fa (ف)
        ArabicLetter(
            id = "fa", order = 20, baseChar = 'ف', displayLetter = "ف",
            nameAr = "فَاء", nameEn = "Fa", phoneticSound = "f", phoneticSpeech = "فَ",
            strokeHint = "Small round head sitting on a short neck, sliding along the line with one dot above.",
            forms = ArabicForms(
                isolated = "ف", initial = "فـ", medial = "ـفـ", finalConnected = "ـف", finalIsolated = "ف",
                shapeExplanationAr = "الفَاءُ تَتَّصِلُ مِنَ الْجِهَتَيْنِ وَفَوْقَهَا نُقْطَةٌ وَاحِدَةٌ.",
                shapeExplanationEn = "Fa connects on both sides and sits flat on the line with one dot."
            ),
            shortVowels = H.buildDefaultVowels("ف", "فَرَاشَة" to "Butterfly", "فُسْتَان" to "Dress", "فِيل" to "Elephant"),
            longVowels = H.buildLongVowels("فَا", "فُو", "فِي", "فَانُوس" to "Lantern", "فُول" to "Beans", "فِيل" to "Elephant"),
            tanween = H.buildTanween("ف", "فًا", "خَرُوفًا" to "Sheep", "هَاتِفٌ" to "Phone", "رَغِيفٍ" to "Loaf"),
            initialWords = listOf(
                H.w("فِيل", "Elephant", WordPosition.INITIAL, "🐘", "fa_i1"),
                H.w("فَرَاشَة", "Butterfly", WordPosition.INITIAL, "🦋", "fa_i2"),
                H.w("فَرَاوِلَة", "Strawberry", WordPosition.INITIAL, "🍓", "fa_i3")
            ),
            medialWords = listOf(
                H.w("تُفَّاح", "Apple", WordPosition.MEDIAL, "🍎", "fa_m1"),
                H.w("مِفْتَاح", "Key", WordPosition.MEDIAL, "🔑", "fa_m2"),
                H.w("عُصْفُور", "Bird", WordPosition.MEDIAL, "🐦", "fa_m3")
            ),
            finalWords = listOf(
                H.w("خَرُوف", "Sheep", WordPosition.FINAL, "🐑", "fa_f1"),
                H.w("هَاتِف", "Telephone", WordPosition.FINAL, "📱", "fa_f2"),
                H.w("ظَرْف", "Envelope", WordPosition.FINAL, "✉️", "fa_f3")
            )
        ),
        // 21. Qaf (ق)
        ArabicLetter(
            id = "qaf", order = 21, baseChar = 'ق', displayLetter = "ق",
            nameAr = "قَاف", nameEn = "Qaf", phoneticSound = "q", phoneticSpeech = "قَ",
            strokeHint = "Round head, deep bowl dipping below the line, and two dots above.",
            forms = ArabicForms(
                isolated = "ق", initial = "قـ", medial = "ـقـ", finalConnected = "ـق", finalIsolated = "ق",
                shapeExplanationAr = "القَافُ فَوْقَهَا نُقْطَتَانِ وَيَنْزِلُ صَحْنُهَا تَحْتَ السَّطْرِ فِي النِّهَايَةِ.",
                shapeExplanationEn = "Qaf has two dots and a deep bowl below the line at the end of a word."
            ),
            shortVowels = H.buildDefaultVowels("ق", "قَلَم" to "Pen", "قُنْفُذ" to "Hedgehog", "قِطّ" to "Cat"),
            longVowels = H.buildLongVowels("قَا", "قُو", "قِي", "قَارِب" to "Boat", "صُنْدُوق" to "Box", "حَقِيبَة" to "Bag"),
            tanween = H.buildTanween("ق", "قًا", "وَرَقًا" to "Paper", "طَبَقٌ" to "Plate", "سُوقٍ" to "Market"),
            initialWords = listOf(
                H.w("قَمَر", "Moon", WordPosition.INITIAL, "🌙", "qaf_i1"),
                H.w("قَلَم", "Pencil", WordPosition.INITIAL, "✏️", "qaf_i2"),
                H.w("قِطَار", "Train", WordPosition.INITIAL, "🚆", "qaf_i3")
            ),
            medialWords = listOf(
                H.w("بَقَرَة", "Cow", WordPosition.MEDIAL, "🐄", "qaf_m1"),
                H.w("حَقِيبَة", "Backpack", WordPosition.MEDIAL, "🎒", "qaf_m2"),
                H.w("بُرْتُقَال", "Orange", WordPosition.MEDIAL, "🍊", "qaf_m3")
            ),
            finalWords = listOf(
                H.w("صُنْدُوق", "Box", WordPosition.FINAL, "📦", "qaf_f1"),
                H.w("طَبَق", "Plate", WordPosition.FINAL, "🍽️", "qaf_f2"),
                H.w("وَرَق", "Paper / Leaves", WordPosition.FINAL, "📄", "qaf_f3")
            )
        ),
        // 22. Kaf (ك)
        ArabicLetter(
            id = "kaf", order = 22, baseChar = 'ك', displayLetter = "ك",
            nameAr = "كَاف", nameEn = "Kaf", phoneticSound = "k", phoneticSpeech = "كَ",
            strokeHint = "Tall vertical back with a flat base and a tiny mark inside.",
            forms = ArabicForms(
                isolated = "ك", initial = "كـ", medial = "ـكـ", finalConnected = "ـك", finalIsolated = "ك",
                shapeExplanationAr = "الكَافُ تَتَغَيَّرُ فِي الْبِدَايَةِ وَالْوَسَطِ إِلَى شَكْلٍ مَائِلٍ مُتَّصِلٍ.",
                shapeExplanationEn = "Kaf tilts into a slanted arm in initial and medial positions."
            ),
            shortVowels = H.buildDefaultVowels("ك", "كَلْب" to "Dog", "كُرَة" to "Ball", "كِتَاب" to "Book"),
            longVowels = H.buildLongVowels("كَا", "كُو", "كِي", "كَأْس" to "Cup", "كُوب" to "Cup", "سِكِّين" to "Knife"),
            tanween = H.buildTanween("ك", "كًا", "دِيكًا" to "Rooster", "سَمَكٌ" to "Fish", "مَلِكٍ" to "King"),
            initialWords = listOf(
                H.w("كِتَاب", "Book", WordPosition.INITIAL, "📕", "kaf_i1"),
                H.w("كُرَة", "Ball", WordPosition.INITIAL, "⚽", "kaf_i2"),
                H.w("كَلْب", "Dog", WordPosition.INITIAL, "🐶", "kaf_i3")
            ),
            medialWords = listOf(
                H.w("سَمَكَة", "Fish", WordPosition.MEDIAL, "🐠", "kaf_m1"),
                H.w("مَكْتَب", "Desk", WordPosition.MEDIAL, "🪑", "kaf_m2"),
                H.w("عَنْكَبُوت", "Spider", WordPosition.MEDIAL, "🕷️", "kaf_m3")
            ),
            finalWords = listOf(
                H.w("دِيك", "Rooster", WordPosition.FINAL, "🐓", "kaf_f1"),
                H.w("سَمَك", "Fish", WordPosition.FINAL, "🐟", "kaf_f2"),
                H.w("مَلِك", "King", WordPosition.FINAL, "🤴", "kaf_f3")
            )
        ),
        // 23. Lam (ل)
        ArabicLetter(
            id = "lam", order = 23, baseChar = 'ل', displayLetter = "ل",
            nameAr = "لَام", nameEn = "Lam", phoneticSound = "l", phoneticSpeech = "لَ",
            strokeHint = "Straight tall line down, hooking smoothly below the line like an umbrella handle.",
            forms = ArabicForms(
                isolated = "ل", initial = "لـ", medial = "ـلـ", finalConnected = "ـل", finalIsolated = "ل",
                shapeExplanationAr = "اللَّامُ تَتَّصِلُ مِنَ الْجِهَتَيْنِ وَتَظْهَرُ عَصَاهَا الطَّوِيلَةُ دَائِمًا.",
                shapeExplanationEn = "Lam connects on both sides and always keeps its tall vertical stem."
            ),
            shortVowels = H.buildDefaultVowels("ل", "لَيْمُون" to "Lemon", "لُعْبَة" to "Toy", "لِسَان" to "Tongue"),
            longVowels = H.buildLongVowels("لَا", "لُو", "لِي", "لَاعِب" to "Player", "لُؤْلُؤ" to "Pearl", "حَلِيب" to "Milk"),
            tanween = H.buildTanween("ل", "لًا", "جَمَلًا" to "Camel", "جَبَلٌ" to "Mountain", "عَسَلٍ" to "Honey"),
            initialWords = listOf(
                H.w("لَيْمُون", "Lemon", WordPosition.INITIAL, "🍋", "lam_i1"),
                H.w("لُعْبَة", "Toy", WordPosition.INITIAL, "🧸", "lam_i2"),
                H.w("لَوْحَة", "Painting", WordPosition.INITIAL, "🎨", "lam_i3")
            ),
            medialWords = listOf(
                H.w("قَلَم", "Pen", WordPosition.MEDIAL, "🖊️", "lam_m1"),
                H.w("عَلَم", "Flag", WordPosition.MEDIAL, "🚩", "lam_m2"),
                H.w("ثَعْلَب", "Fox", WordPosition.MEDIAL, "🦊", "lam_m3")
            ),
            finalWords = listOf(
                H.w("جَمَل", "Camel", WordPosition.FINAL, "🐪", "lam_f1"),
                H.w("فِيل", "Elephant", WordPosition.FINAL, "🐘", "lam_f2"),
                H.w("عَسَل", "Honey", WordPosition.FINAL, "🍯", "lam_f3")
            )
        ),
        // 24. Meem (م)
        ArabicLetter(
            id = "meem", order = 24, baseChar = 'م', displayLetter = "م",
            nameAr = "مِيم", nameEn = "Meem", phoneticSound = "m", phoneticSpeech = "مَ",
            strokeHint = "Small circle loop with a straight tail pointing down at the end.",
            forms = ArabicForms(
                isolated = "م", initial = "مـ", medial = "ـمـ", finalConnected = "ـم", finalIsolated = "م",
                shapeExplanationAr = "المِيمُ حَلْقَةٌ صَغِيرَةٌ تَتَّصِلُ مِنَ الْجِهَتَيْنِ وَلَهَا ذَيْلٌ فِي النِّهَايَةِ.",
                shapeExplanationEn = "Meem is a small closed loop connecting on both sides with a tail at the end."
            ),
            shortVowels = H.buildDefaultVowels("م", "مَوْز" to "Banana", "مُثَلَّث" to "Triangle", "مِفْتَاح" to "Key"),
            longVowels = H.buildLongVowels("مَا", "مُو", "مِي", "مَاء" to "Water", "لَيْمُون" to "Lemon", "جَمِيل" to "Beautiful"),
            tanween = H.buildTanween("م", "مًا", "قَلَمًا" to "Pen", "عَلَمٌ" to "Flag", "يَوْمٍ" to "Day"),
            initialWords = listOf(
                H.w("مَوْز", "Banana", WordPosition.INITIAL, "🍌", "meem_i1"),
                H.w("مَدْرَسَة", "School", WordPosition.INITIAL, "🏫", "meem_i2"),
                H.w("مِفْتَاح", "Key", WordPosition.INITIAL, "🔑", "meem_i3")
            ),
            medialWords = listOf(
                H.w("قَمَر", "Moon", WordPosition.MEDIAL, "🌙", "meem_m1"),
                H.w("شَمْس", "Sun", WordPosition.MEDIAL, "☀️", "meem_m2"),
                H.w("سَمَكَة", "Fish", WordPosition.MEDIAL, "🐟", "meem_m3")
            ),
            finalWords = listOf(
                H.w("قَلَم", "Pen", WordPosition.FINAL, "✏️", "meem_f1"),
                H.w("عَلَم", "Flag", WordPosition.FINAL, "🏁", "meem_f2"),
                H.w("نَجْم", "Star", WordPosition.FINAL, "⭐", "meem_f3")
            )
        ),
        // 25. Noon (ن)
        ArabicLetter(
            id = "noon", order = 25, baseChar = 'ن', displayLetter = "ن",
            nameAr = "نُون", nameEn = "Noon", phoneticSound = "n", phoneticSpeech = "نَ",
            strokeHint = "Deep cup dipping under the line with one dot floating inside.",
            forms = ArabicForms(
                isolated = "ن", initial = "نـ", medial = "ـنـ", finalConnected = "ـن", finalIsolated = "ن",
                shapeExplanationAr = "النُّونُ فِي الْبِدَايَةِ وَالْوَسَطِ تُشْبِهُ الْبَاءَ لَكِنَّ نُقْطَتَهَا فِي الْأَعْلَى.",
                shapeExplanationEn = "Noon looks like a boat with one dot on top in initial/medial forms, and a deep bowl at the end."
            ),
            shortVowels = H.buildDefaultVowels("ن", "نَمْلَة" to "Ant", "نُجُوم" to "Stars", "نِسْر" to "Eagle"),
            longVowels = H.buildLongVowels("نَا", "نُو", "نِي", "نَار" to "Fire", "فَانُوس" to "Lantern", "تِين" to "Figs"),
            tanween = H.buildTanween("ن", "نًا", "غُصْنًا" to "Branch", "عَيْنٌ" to "Eye", "جُبْنٍ" to "Cheese"),
            initialWords = listOf(
                H.w("نَجْمَة", "Star", WordPosition.INITIAL, "🌟", "noon_i1"),
                H.w("نَحْلَة", "Bee", WordPosition.INITIAL, "🐝", "noon_i2"),
                H.w("نَمِر", "Tiger", WordPosition.INITIAL, "🐯", "noon_i3")
            ),
            medialWords = listOf(
                H.w("عِنَب", "Grapes", WordPosition.MEDIAL, "🍇", "noon_m1"),
                H.w("أَرْنَب", "Rabbit", WordPosition.MEDIAL, "🐇", "noon_m2"),
                H.w("صُنْدُوق", "Box", WordPosition.MEDIAL, "📦", "noon_m3")
            ),
            finalWords = listOf(
                H.w("لَيْمُون", "Lemon", WordPosition.FINAL, "🍋", "noon_f1"),
                H.w("عَيْن", "Eye", WordPosition.FINAL, "👁️", "noon_f2"),
                H.w("حِصَان", "Horse", WordPosition.FINAL, "🐴", "noon_f3")
            )
        ),
        // 26. Ha (هـ)
        ArabicLetter(
            id = "ha_soft", order = 26, baseChar = 'ه', displayLetter = "هـ",
            nameAr = "هَاء", nameEn = "Ha (Soft)", phoneticSound = "h", phoneticSpeech = "هَ",
            strokeHint = "Loop around like a snail shell in initial form, or a neat circle at the end.",
            forms = ArabicForms(
                isolated = "ه", initial = "هـ", medial = "ـهـ", finalConnected = "ـه", finalIsolated = "ه",
                shapeExplanationAr = "الهَاءُ يَتَغَيَّرُ شَكْلُهَا فِي الْبِدَايَةِ وَالْوَسَطِ وَالنِّهَايَةِ.",
                shapeExplanationEn = "Ha transforms delightfully: snail loop at start, figure-eight in middle, circle at end."
            ),
            shortVowels = H.buildDefaultVowels("ه", "هَدِيَّة" to "Gift", "هُدْهُد" to "Hoopoe", "هِرَّة" to "Kitten"),
            longVowels = H.buildLongVowels("هَا", "هُو", "هِي", "هَاتِف" to "Phone", "زُهُور" to "Flowers", "زَهِيد" to "Simple"),
            tanween = H.buildTanween("ه", "هًا", "وَجْهًا" to "Face", "مِيَاهٌ" to "Water", "وَجْهٍ" to "Face"),
            initialWords = listOf(
                H.w("هِلَال", "Crescent", WordPosition.INITIAL, "🌙", "ha2_i1"),
                H.w("هَدِيَّة", "Gift", WordPosition.INITIAL, "🎁", "ha2_i2"),
                H.w("هَاتِف", "Phone", WordPosition.INITIAL, "📞", "ha2_i3")
            ),
            medialWords = listOf(
                H.w("نَهْر", "River", WordPosition.MEDIAL, "🏞️", "ha2_m1"),
                H.w("فَهْد", "Cheetah", WordPosition.MEDIAL, "🐆", "ha2_m2"),
                H.w("زَهْرَة", "Flower", WordPosition.MEDIAL, "🌸", "ha2_m3")
            ),
            finalWords = listOf(
                H.w("وَجْه", "Face", WordPosition.FINAL, "😊", "ha2_f1"),
                H.w("مِيَاه", "Water", WordPosition.FINAL, "💧", "ha2_f2"),
                H.w("فَوَاكِه", "Fruits", WordPosition.FINAL, "🍓", "ha2_f3")
            )
        ),
        // 27. Waw (و)
        ArabicLetter(
            id = "waw", order = 27, baseChar = 'و', displayLetter = "و",
            nameAr = "وَاو", nameEn = "Waw", phoneticSound = "w / ū", phoneticSpeech = "وَ",
            strokeHint = "Small round loop on the line, sliding smoothly downward below the line.",
            forms = ArabicForms(
                isolated = "و", initial = "و", medial = "ـو", finalConnected = "ـو", finalIsolated = "و",
                shapeExplanationAr = "الوَاوُ تَتَّصِلُ بِمَا قَبْلَهَا فَقَطْ وَلَا تَتَّصِلُ بِمَا بَعْدَهَا.",
                shapeExplanationEn = "Waw connects only to the letter before it, never to the letter after it.",
                connectsLeft = false
            ),
            shortVowels = H.buildDefaultVowels("و", "وَرْدَة" to "Rose", "وُجُوه" to "Faces", "وِسَادَة" to "Pillow"),
            longVowels = H.buildLongVowels("وَا", "وُو", "وِي", "وَاحِد" to "One", "طَاوُوس" to "Peacock", "طَوِيل" to "Tall"),
            tanween = H.buildTanween("و", "وًا", "دَلْوًا" to "Bucket", "جَرْوٌ" to "Puppy", "دَلْوٍ" to "Bucket"),
            initialWords = listOf(
                H.w("وَرْدَة", "Rose", WordPosition.INITIAL, "🌹", "waw_i1"),
                H.w("وَلَد", "Boy", WordPosition.INITIAL, "👦", "waw_i2"),
                H.w("وِسَادَة", "Pillow", WordPosition.INITIAL, "🛏️", "waw_i3")
            ),
            medialWords = listOf(
                H.w("مَوْز", "Banana", WordPosition.MEDIAL, "🍌", "waw_m1"),
                H.w("خَرُوف", "Sheep", WordPosition.MEDIAL, "🐑", "waw_m2"),
                H.w("صَارُوخ", "Rocket", WordPosition.MEDIAL, "🚀", "waw_m3")
            ),
            finalWords = listOf(
                H.w("دَلْو", "Bucket", WordPosition.FINAL, "🪣", "waw_f1"),
                H.w("جَرْو", "Puppy", WordPosition.FINAL, "🐶", "waw_f2"),
                H.w("بَهْو", "Hall", WordPosition.FINAL, "🏛️", "waw_f3")
            )
        ),
        // 28. Ya (ي)
        ArabicLetter(
            id = "ya", order = 28, baseChar = 'ي', displayLetter = "ي",
            nameAr = "يَاء", nameEn = "Ya", phoneticSound = "y / ī", phoneticSpeech = "يَ",
            strokeHint = "S-curve tail dipping below the line with two friendly dots underneath.",
            forms = ArabicForms(
                isolated = "ي", initial = "يـ", medial = "ـيـ", finalConnected = "ـي", finalIsolated = "ي",
                shapeExplanationAr = "اليَاءُ تَتَّصِلُ مِنَ الْجِهَتَيْنِ وَتَحْتَهَا نُقْطَتَانِ.",
                shapeExplanationEn = "Ya connects on both sides and always keeps two dots underneath."
            ),
            shortVowels = H.buildDefaultVowels("ي", "يَد" to "Hand", "يُوسُف" to "Yusuf", "يَقِين" to "Certainty"),
            longVowels = H.buildLongVowels("يَا", "يُو", "يِي", "يَاسَمِين" to "Jasmine", "طُيُور" to "Birds", "تَحِيَّة" to "Greeting"),
            tanween = H.buildTanween("ي", "يًا", "ذَكِيًّا" to "Smart", "شَايٌ" to "Tea", "كُرْسِيٍّ" to "Chair"),
            initialWords = listOf(
                H.w("يَد", "Hand", WordPosition.INITIAL, "✋", "ya_i1"),
                H.w("يَمَامَة", "Dove", WordPosition.INITIAL, "🕊️", "ya_i2"),
                H.w("يَقْطِين", "Pumpkin", WordPosition.INITIAL, "🎃", "ya_i3")
            ),
            medialWords = listOf(
                H.w("بَيْت", "House", WordPosition.MEDIAL, "🏠", "ya_m1"),
                H.w("فِيل", "Elephant", WordPosition.MEDIAL, "🐘", "ya_m2"),
                H.w("عَيْن", "Eye", WordPosition.MEDIAL, "👁️", "ya_m3")
            ),
            finalWords = listOf(
                H.w("كُرْسِيّ", "Chair", WordPosition.FINAL, "🪑", "ya_f1"),
                H.w("شَاي", "Tea", WordPosition.FINAL, "🍵", "ya_f2"),
                H.w("جُنْدِيّ", "Soldier", WordPosition.FINAL, "🛡️", "ya_f3")
            )
        )
    )
}

object ArabicAlphabetCatalog {
    val allLetters: List<ArabicLetter> = ArabicLettersDataPart1.letters + ArabicLettersDataPart2.letters
}
