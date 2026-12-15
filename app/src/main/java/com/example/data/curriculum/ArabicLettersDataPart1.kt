package com.example.data.curriculum

import com.example.data.model.ArabicForms
import com.example.data.model.ArabicLetter
import com.example.data.model.VowelVariant
import com.example.data.model.WordExample
import com.example.data.model.WordPosition

object ArabicLettersHelper {
    fun buildDefaultVowels(
        char: String,
        fathaWord: Pair<String, String>,
        dammaWord: Pair<String, String>,
        kasraWord: Pair<String, String>
    ): List<VowelVariant> = listOf(
        VowelVariant("${char}َ", "فَتْحَة", "Fatha (a)", "Open short 'a'", fathaWord.first, fathaWord.second, "${char}َ، ${fathaWord.first}"),
        VowelVariant("${char}ُ", "ضَمَّة", "Damma (u)", "Rounded short 'u'", dammaWord.first, dammaWord.second, "${char}ُ، ${dammaWord.first}"),
        VowelVariant("${char}ِ", "كَسْرَة", "Kasra (i)", "Bright short 'i'", kasraWord.first, kasraWord.second, "${char}ِ، ${kasraWord.first}")
    )

    fun buildLongVowels(
        maddAlif: String,
        maddWaw: String,
        maddYa: String,
        exAlif: Pair<String, String>,
        exWaw: Pair<String, String>,
        exYa: Pair<String, String>
    ): List<VowelVariant> = listOf(
        VowelVariant(maddAlif, "مَدّ بِالْأَلِف", "Long Alif (ā)", "Hold 'aa'", exAlif.first, exAlif.second, "$maddAlif، ${exAlif.first}"),
        VowelVariant(maddWaw, "مَدّ بِالْوَاو", "Long Waw (ū)", "Hold 'oo'", exWaw.first, exWaw.second, "$maddWaw، ${exWaw.first}"),
        VowelVariant(maddYa, "مَدّ بِالْيَاء", "Long Ya (ī)", "Hold 'ee'", exYa.first, exYa.second, "$maddYa، ${exYa.first}")
    )

    fun buildTanween(
        char: String,
        tanweenFath: String,
        exFath: Pair<String, String>,
        exDamm: Pair<String, String>,
        exKasr: Pair<String, String>
    ): List<VowelVariant> = listOf(
        VowelVariant(tanweenFath, "تَنْوِين فَتْح", "Tanween Fath (-an)", "Ends with '-an'", exFath.first, exFath.second, "$tanweenFath، ${exFath.first}"),
        VowelVariant("${char}ٌ", "تَنْوِين ضَمّ", "Tanween Damm (-un)", "Ends with '-un'", exDamm.first, exDamm.second, "${char}ٌ، ${exDamm.first}"),
        VowelVariant("${char}ٍ", "تَنْوِين كَسْر", "Tanween Kasr (-in)", "Ends with '-in'", exKasr.first, exKasr.second, "${char}ٍ، ${exKasr.first}")
    )

    fun w(word: String, meaning: String, pos: WordPosition, emoji: String, id: String): WordExample =
        WordExample(word, meaning, pos, emoji, "ar_word_$id")
}

object ArabicLettersDataPart1 {
    private val H = ArabicLettersHelper

    val letters: List<ArabicLetter> = listOf(
        // 1. Alif (أ)
        ArabicLetter(
            id = "alif", order = 1, baseChar = 'أ', displayLetter = "أ",
            nameAr = "أَلِف", nameEn = "Alif", phoneticSound = "a / 'a", phoneticSpeech = "أَ",
            strokeHint = "Draw a straight line top to bottom, then add a tiny Hamza curve on top.",
            forms = ArabicForms(
                isolated = "أ", initial = "أ", medial = "ـأ", finalConnected = "ـأ", finalIsolated = "أ",
                shapeExplanationAr = "الأَلِفُ تَتَّصِلُ بِمَا قَبْلَهَا وَلَا تَتَّصِلُ بِمَا بَعْدَهَا.",
                shapeExplanationEn = "Alif connects to the letter before it, never to the letter after it.",
                connectsLeft = false
            ),
            shortVowels = H.buildDefaultVowels("أ", "أَسَد" to "Lion", "أُذُن" to "Ear", "إِبْرَة" to "Needle"),
            longVowels = H.buildLongVowels("آ", "أُو", "إِي", "آدَم" to "Adam", "أُولَى" to "First", "إِيمَان" to "Faith"),
            tanween = H.buildTanween("أ", "أً", "نَبَأً" to "News", "نَبَأٌ" to "A news item", "نَبَأٍ" to "Of news"),
            initialWords = listOf(
                H.w("أَسَد", "Lion", WordPosition.INITIAL, "🦁", "alif_i1"),
                H.w("أَرْنَب", "Rabbit", WordPosition.INITIAL, "🐰", "alif_i2"),
                H.w("أَنَانَاس", "Pineapple", WordPosition.INITIAL, "🍍", "alif_i3")
            ),
            medialWords = listOf(
                H.w("فَأْس", "Axe", WordPosition.MEDIAL, "🪓", "alif_m1"),
                H.w("كَأْس", "Cup", WordPosition.MEDIAL, "🥤", "alif_m2"),
                H.w("رَأْس", "Head", WordPosition.MEDIAL, "🧒", "alif_m3")
            ),
            finalWords = listOf(
                H.w("قَرَأَ", "He read", WordPosition.FINAL, "📖", "alif_f1"),
                H.w("بَدَأَ", "He started", WordPosition.FINAL, "🚩", "alif_f2"),
                H.w("مَلَأَ", "He filled", WordPosition.FINAL, "🫗", "alif_f3")
            )
        ),
        // 2. Ba (ب)
        ArabicLetter(
            id = "ba", order = 2, baseChar = 'ب', displayLetter = "ب",
            nameAr = "بَاء", nameEn = "Ba", phoneticSound = "b", phoneticSpeech = "بَ",
            strokeHint = "Curve like a shallow boat from right to left, with one dot underneath.",
            forms = ArabicForms(
                isolated = "ب", initial = "بـ", medial = "ـبـ", finalConnected = "ـب", finalIsolated = "ب",
                shapeExplanationAr = "البَاءُ تَتَّصِلُ مِنَ الْجِهَتَيْنِ وَتَبْقَى نُقْطَتُهَا فِي الْأَسْفَلِ.",
                shapeExplanationEn = "Ba connects on both sides and always keeps its single dot below."
            ),
            shortVowels = H.buildDefaultVowels("ب", "بَيْت" to "House", "بُرْج" to "Tower", "بِنْت" to "Girl"),
            longVowels = H.buildLongVowels("بَا", "بُو", "بِي", "بَاب" to "Door", "بُومَة" to "Owl", "طَبِيب" to "Doctor"),
            tanween = H.buildTanween("ب", "بًا", "كِتَابًا" to "A book", "كِتَابٌ" to "A book", "كِتَابٍ" to "Of a book"),
            initialWords = listOf(
                H.w("بَيْت", "House", WordPosition.INITIAL, "🏠", "ba_i1"),
                H.w("بَقَرَة", "Cow", WordPosition.INITIAL, "🐄", "ba_i2"),
                H.w("بَطَّة", "Duck", WordPosition.INITIAL, "🦆", "ba_i3")
            ),
            medialWords = listOf(
                H.w("جَبَل", "Mountain", WordPosition.MEDIAL, "⛰️", "ba_m1"),
                H.w("مَكْتَبَة", "Library", WordPosition.MEDIAL, "📚", "ba_m2"),
                H.w("حَبْل", "Rope", WordPosition.MEDIAL, "🪢", "ba_m3")
            ),
            finalWords = listOf(
                H.w("كِتَاب", "Book", WordPosition.FINAL, "📘", "ba_f1"),
                H.w("عِنَب", "Grapes", WordPosition.FINAL, "🍇", "ba_f2"),
                H.w("قَلْب", "Heart", WordPosition.FINAL, "❤️", "ba_f3")
            )
        ),
        // 3. Ta (ت)
        ArabicLetter(
            id = "ta", order = 3, baseChar = 'ت', displayLetter = "ت",
            nameAr = "تَاء", nameEn = "Ta", phoneticSound = "t", phoneticSpeech = "تَ",
            strokeHint = "Same boat shape as Ba, with two friendly dots side by side inside.",
            forms = ArabicForms(
                isolated = "ت", initial = "تـ", medial = "ـتـ", finalConnected = "ـت", finalIsolated = "ت",
                shapeExplanationAr = "التَّاءُ تَتَّصِلُ مِنَ الْجِهَتَيْنِ وَفَوْقَهَا نُقْطَتَانِ.",
                shapeExplanationEn = "Ta connects on both sides and keeps two dots on top."
            ),
            shortVowels = H.buildDefaultVowels("ت", "تَمْر" to "Dates", "تُفَّاح" to "Apples", "تِين" to "Figs"),
            longVowels = H.buildLongVowels("تَا", "تُو", "تِي", "تَاج" to "Crown", "تُوت" to "Berries", "تِين" to "Figs"),
            tanween = H.buildTanween("ت", "تًا", "بَيْتًا" to "A house", "بَيْتٌ" to "A house", "بَيْتٍ" to "Of a house"),
            initialWords = listOf(
                H.w("تُفَّاح", "Apple", WordPosition.INITIAL, "🍎", "ta_i1"),
                H.w("تَاج", "Crown", WordPosition.INITIAL, "👑", "ta_i2"),
                H.w("تِمْسَاح", "Crocodile", WordPosition.INITIAL, "🐊", "ta_i3")
            ),
            medialWords = listOf(
                H.w("كِتَاب", "Book", WordPosition.MEDIAL, "📖", "ta_m1"),
                H.w("مِفْتَاح", "Key", WordPosition.MEDIAL, "🔑", "ta_m2"),
                H.w("بُسْتَان", "Garden", WordPosition.MEDIAL, "🌷", "ta_m3")
            ),
            finalWords = listOf(
                H.w("بَيْت", "House", WordPosition.FINAL, "🏡", "ta_f1"),
                H.w("بِنْت", "Girl", WordPosition.FINAL, "👧", "ta_f2"),
                H.w("حُوت", "Whale", WordPosition.FINAL, "🐋", "ta_f3")
            )
        ),
        // 4. Tha (ث)
        ArabicLetter(
            id = "tha", order = 4, baseChar = 'ث', displayLetter = "ث",
            nameAr = "ثَاء", nameEn = "Tha", phoneticSound = "th (as in think)", phoneticSpeech = "ثَ",
            strokeHint = "Boat shape with three dots arranged like a triangle above.",
            forms = ArabicForms(
                isolated = "ث", initial = "ثـ", medial = "ـثـ", finalConnected = "ـث", finalIsolated = "ث",
                shapeExplanationAr = "الثَّاءُ تَتَّصِلُ مِنَ الْجِهَتَيْنِ وَفَوْقَهَا ثَلَاثُ نِقَاطٍ.",
                shapeExplanationEn = "Tha connects on both sides and carries three dots above."
            ),
            shortVowels = H.buildDefaultVowels("ث", "ثَعْلَب" to "Fox", "ثُعْبَان" to "Snake", "ثِيَاب" to "Clothes"),
            longVowels = H.buildLongVowels("ثَا", "ثُو", "ثِي", "ثَابِت" to "Steady", "ثُوم" to "Garlic", "كَثِير" to "Many"),
            tanween = H.buildTanween("ث", "ثًا", "حَدِيثًا" to "A talk", "مُثَلَّثٌ" to "Triangle", "غَيْثٍ" to "Rain"),
            initialWords = listOf(
                H.w("ثَعْلَب", "Fox", WordPosition.INITIAL, "🦊", "tha_i1"),
                H.w("ثَلْج", "Snow", WordPosition.INITIAL, "❄️", "tha_i2"),
                H.w("ثَوْب", "Garment", WordPosition.INITIAL, "👕", "tha_i3")
            ),
            medialWords = listOf(
                H.w("مُثَلَّث", "Triangle", WordPosition.MEDIAL, "🔺", "tha_m1"),
                H.w("كُمَّثْرَى", "Pear", WordPosition.MEDIAL, "🍐", "tha_m2"),
                H.w("تِمْثَال", "Statue", WordPosition.MEDIAL, "🗿", "tha_m3")
            ),
            finalWords = listOf(
                H.w("مُثَلَّث", "Triangle", WordPosition.FINAL, "📐", "tha_f1"),
                H.w("غَيْث", "Rain", WordPosition.FINAL, "🌧️", "tha_f2"),
                H.w("حَدِيث", "Story / Speech", WordPosition.FINAL, "💬", "tha_f3")
            )
        ),
        // 5. Jeem (ج)
        ArabicLetter(
            id = "jeem", order = 5, baseChar = 'ج', displayLetter = "ج",
            nameAr = "جِيم", nameEn = "Jeem", phoneticSound = "j", phoneticSpeech = "جَ",
            strokeHint = "Short roof line then a big round belly, with one dot inside.",
            forms = ArabicForms(
                isolated = "ج", initial = "جـ", medial = "ـجـ", finalConnected = "ـج", finalIsolated = "ج",
                shapeExplanationAr = "الجِيمُ فِي الْبِدَايَةِ تَفْتَحُ ذِرَاعَهَا وَفِي النِّهَايَةِ يَظْهَرُ بَطْنُهَا.",
                shapeExplanationEn = "Jeem flattens in initial/medial form and shows its full curve at the end."
            ),
            shortVowels = H.buildDefaultVowels("ج", "جَمَل" to "Camel", "جُبْن" to "Cheese", "جِسْر" to "Bridge"),
            longVowels = H.buildLongVowels("جَا", "جُو", "جِي", "جَار" to "Neighbor", "نُجُوم" to "Stars", "جِيرَان" to "Neighbors"),
            tanween = H.buildTanween("ج", "جًا", "بُرْجًا" to "A tower", "تَاجٌ" to "A crown", "ثَلْجٍ" to "Of snow"),
            initialWords = listOf(
                H.w("جَمَل", "Camel", WordPosition.INITIAL, "🐪", "jeem_i1"),
                H.w("جَزَر", "Carrot", WordPosition.INITIAL, "🥕", "jeem_i2"),
                H.w("جَبَل", "Mountain", WordPosition.INITIAL, "🏔️", "jeem_i3")
            ),
            medialWords = listOf(
                H.w("شَجَرَة", "Tree", WordPosition.MEDIAL, "🌳", "jeem_m1"),
                H.w("نَجْمَة", "Star", WordPosition.MEDIAL, "⭐", "jeem_m2"),
                H.w("مَسْجِد", "Mosque", WordPosition.MEDIAL, "🕌", "jeem_m3")
            ),
            finalWords = listOf(
                H.w("تَاج", "Crown", WordPosition.FINAL, "👑", "jeem_f1"),
                H.w("ثَلْج", "Snow", WordPosition.FINAL, "☃️", "jeem_f2"),
                H.w("بُرْج", "Tower", WordPosition.FINAL, "🗼", "jeem_f3")
            )
        ),
        // 6. Ha (ح)
        ArabicLetter(
            id = "ha_sharp", order = 6, baseChar = 'ح', displayLetter = "ح",
            nameAr = "حَاء", nameEn = "Ha", phoneticSound = "ḥ (breathy h)", phoneticSpeech = "حَ",
            strokeHint = "Same graceful shape as Jeem, with no dots at all.",
            forms = ArabicForms(
                isolated = "ح", initial = "حـ", medial = "ـحـ", finalConnected = "ـح", finalIsolated = "ح",
                shapeExplanationAr = "الحَاءُ تَتَّصِلُ مِنَ الْجِهَتَيْنِ وَلَا تَحْمِلُ أَيَّ نُقْطَةٍ.",
                shapeExplanationEn = "Ha connects on both sides and has zero dots."
            ),
            shortVowels = H.buildDefaultVowels("ح", "حَلِيب" to "Milk", "حُوت" to "Whale", "حِصَان" to "Horse"),
            longVowels = H.buildLongVowels("حَا", "حُو", "حِي", "حَافِلَة" to "Bus", "حُوت" to "Whale", "رَحِيم" to "Kind"),
            tanween = H.buildTanween("ح", "حًا", "صَبَاحًا" to "Morning", "فَرَحٌ" to "Joy", "تُفَّاحٍ" to "Of apples"),
            initialWords = listOf(
                H.w("حِصَان", "Horse", WordPosition.INITIAL, "🐎", "ha_i1"),
                H.w("حُوت", "Whale", WordPosition.INITIAL, "🐳", "ha_i2"),
                H.w("حَدِيقَة", "Garden", WordPosition.INITIAL, "🌻", "ha_i3")
            ),
            medialWords = listOf(
                H.w("سَحَابَة", "Cloud", WordPosition.MEDIAL, "☁️", "ha_m1"),
                H.w("بَحْر", "Sea", WordPosition.MEDIAL, "🌊", "ha_m2"),
                H.w("سُلَحْفَاة", "Turtle", WordPosition.MEDIAL, "🐢", "ha_m3")
            ),
            finalWords = listOf(
                H.w("تُفَّاح", "Apple", WordPosition.FINAL, "🍏", "ha_f1"),
                H.w("مِفْتَاح", "Key", WordPosition.FINAL, "🗝️", "ha_f2"),
                H.w("فَرَح", "Joy", WordPosition.FINAL, "😊", "ha_f3")
            )
        ),
        // 7. Kha (خ)
        ArabicLetter(
            id = "kha", order = 7, baseChar = 'خ', displayLetter = "خ",
            nameAr = "خَاء", nameEn = "Kha", phoneticSound = "kh", phoneticSpeech = "خَ",
            strokeHint = "Same curve as Ha, with one dot resting on top.",
            forms = ArabicForms(
                isolated = "خ", initial = "خـ", medial = "ـخـ", finalConnected = "ـخ", finalIsolated = "خ",
                shapeExplanationAr = "الخَاءُ تَتَّصِلُ مِنَ الْجِهَتَيْنِ وَفَوْقَهَا نُقْطَةٌ وَاحِدَةٌ.",
                shapeExplanationEn = "Kha connects on both sides and has one dot above."
            ),
            shortVowels = H.buildDefaultVowels("خ", "خَرُوف" to "Sheep", "خُبْز" to "Bread", "خِيَار" to "Cucumber"),
            longVowels = H.buildLongVowels("خَا", "خُو", "خِي", "خَاتَم" to "Ring", "خُوخ" to "Peach", "نَخِيل" to "Palm trees"),
            tanween = H.buildTanween("خ", "خًا", "خُوخًا" to "Peaches", "مَطْبَخٌ" to "Kitchen", "خُوخٍ" to "Of peach"),
            initialWords = listOf(
                H.w("خَرُوف", "Sheep", WordPosition.INITIAL, "🐑", "kha_i1"),
                H.w("خُبْز", "Bread", WordPosition.INITIAL, "🍞", "kha_i2"),
                H.w("خَيْمَة", "Tent", WordPosition.INITIAL, "⛺", "kha_i3")
            ),
            medialWords = listOf(
                H.w("نَخْلَة", "Palm tree", WordPosition.MEDIAL, "🌴", "kha_m1"),
                H.w("بَخُور", "Incense", WordPosition.MEDIAL, "🕯️", "kha_m2"),
                H.w("صَخْرَة", "Rock", WordPosition.MEDIAL, "🪨", "kha_m3")
            ),
            finalWords = listOf(
                H.w("بِطِّيخ", "Watermelon", WordPosition.FINAL, "🍉", "kha_f1"),
                H.w("مَطْبَخ", "Kitchen", WordPosition.FINAL, "🍳", "kha_f2"),
                H.w("خُوخ", "Peach", WordPosition.FINAL, "🍑", "kha_f3")
            )
        ),
        // 8. Dal (د)
        ArabicLetter(
            id = "dal", order = 8, baseChar = 'د', displayLetter = "د",
            nameAr = "دَال", nameEn = "Dal", phoneticSound = "d", phoneticSpeech = "دَ",
            strokeHint = "Curve down gently and rest flat on the line, no dots.",
            forms = ArabicForms(
                isolated = "د", initial = "د", medial = "ـد", finalConnected = "ـد", finalIsolated = "د",
                shapeExplanationAr = "الدَّالُ تَتَّصِلُ بِمَا قَبْلَهَا فَقَطْ وَلَا تَتَّصِلُ بِمَا بَعْدَهَا.",
                shapeExplanationEn = "Dal connects only to the letter before it, never after it.",
                connectsLeft = false
            ),
            shortVowels = H.buildDefaultVowels("د", "دَجَاجَة" to "Hen", "دُبّ" to "Bear", "دِيك" to "Rooster"),
            longVowels = H.buildLongVowels("دَا", "دُو", "دِي", "دَار" to "Home", "دُودَة" to "Worm", "حَدِيقَة" to "Garden"),
            tanween = H.buildTanween("د", "دًا", "وَلَدًا" to "A boy", "أَسَدٌ" to "A lion", "يَدٍ" to "Of hand"),
            initialWords = listOf(
                H.w("دُبّ", "Bear", WordPosition.INITIAL, "🐻", "dal_i1"),
                H.w("دِيك", "Rooster", WordPosition.INITIAL, "🐓", "dal_i2"),
                H.w("دَرَّاجَة", "Bicycle", WordPosition.INITIAL, "🚲", "dal_i3")
            ),
            medialWords = listOf(
                H.w("حَدِيقَة", "Garden", WordPosition.MEDIAL, "🌳", "dal_m1"),
                H.w("مَدْرَسَة", "School", WordPosition.MEDIAL, "🏫", "dal_m2"),
                H.w("هَدِيَّة", "Gift", WordPosition.MEDIAL, "🎁", "dal_m3")
            ),
            finalWords = listOf(
                H.w("أَسَد", "Lion", WordPosition.FINAL, "🦁", "dal_f1"),
                H.w("يَد", "Hand", WordPosition.FINAL, "✋", "dal_f2"),
                H.w("وَلَد", "Boy", WordPosition.FINAL, "👦", "dal_f3")
            )
        ),
        // 9. Dhal (ذ)
        ArabicLetter(
            id = "dhal", order = 9, baseChar = 'ذ', displayLetter = "ذ",
            nameAr = "ذَال", nameEn = "Dhal", phoneticSound = "dh (as in this)", phoneticSpeech = "ذَ",
            strokeHint = "Same angle as Dal, with one dot floating on top.",
            forms = ArabicForms(
                isolated = "ذ", initial = "ذ", medial = "ـذ", finalConnected = "ـذ", finalIsolated = "ذ",
                shapeExplanationAr = "الذَّالُ تَتَّصِلُ بِمَا قَبْلَهَا فَقَطْ وَفَوْقَهَا نُقْطَةٌ.",
                shapeExplanationEn = "Dhal connects only from the right and carries one dot on top.",
                connectsLeft = false
            ),
            shortVowels = H.buildDefaultVowels("ذ", "ذَهَب" to "Gold", "ذُرَة" to "Corn", "ذِئْب" to "Wolf"),
            longVowels = H.buildLongVowels("ذَا", "ذُو", "ذِي", "ذَاكِرَة" to "Memory", "بُذُور" to "Seeds", "لَذِيذ" to "Delicious"),
            tanween = H.buildTanween("ذ", "ذًا", "لَذِيذًا" to "Delicious", "تِلْمِيذٌ" to "Student", "قُنْفُذٍ" to "Hedgehog"),
            initialWords = listOf(
                H.w("ذُرَة", "Corn", WordPosition.INITIAL, "🌽", "dhal_i1"),
                H.w("ذِئْب", "Wolf", WordPosition.INITIAL, "🐺", "dhal_i2"),
                H.w("ذَيْل", "Tail", WordPosition.INITIAL, "🦊", "dhal_i3")
            ),
            medialWords = listOf(
                H.w("حِذَاء", "Shoe", WordPosition.MEDIAL, "👟", "dhal_m1"),
                H.w("بُذُور", "Seeds", WordPosition.MEDIAL, "🌱", "dhal_m2"),
                H.w("نَافِذَة", "Window", WordPosition.MEDIAL, "🪟", "dhal_m3")
            ),
            finalWords = listOf(
                H.w("قُنْفُذ", "Hedgehog", WordPosition.FINAL, "🦔", "dhal_f1"),
                H.w("تِلْمِيذ", "Student", WordPosition.FINAL, "🎒", "dhal_f2"),
                H.w("لَذِيذ", "Delicious", WordPosition.FINAL, "😋", "dhal_f3")
            )
        ),
        // 10. Ra (ر)
        ArabicLetter(
            id = "ra", order = 10, baseChar = 'ر', displayLetter = "ر",
            nameAr = "رَاء", nameEn = "Ra", phoneticSound = "r", phoneticSpeech = "رَ",
            strokeHint = "Slide smoothly down below the line like a crescent slide.",
            forms = ArabicForms(
                isolated = "ر", initial = "ر", medial = "ـر", finalConnected = "ـر", finalIsolated = "ر",
                shapeExplanationAr = "الرَّاءُ تَتَّصِلُ بِمَا قَبْلَهَا فَقَطْ وَلَا تَتَّصِلُ بِمَا بَعْدَهَا.",
                shapeExplanationEn = "Ra connects only to the letter before it and slides under the baseline.",
                connectsLeft = false
            ),
            shortVowels = H.buildDefaultVowels("ر", "رَأْس" to "Head", "رُمَّان" to "Pomegranate", "رِيشَة" to "Feather"),
            longVowels = H.buildLongVowels("رَا", "رُو", "رِي", "رَاسِم" to "Painter", "خَرُوف" to "Sheep", "سَرِير" to "Bed"),
            tanween = H.buildTanween("ر", "رًا", "قَمَرًا" to "Moon", "بَحْرٌ" to "Sea", "زَهْرٍ" to "Flower"),
            initialWords = listOf(
                H.w("رُمَّان", "Pomegranate", WordPosition.INITIAL, "🌺", "ra_i1"),
                H.w("رِيشَة", "Feather", WordPosition.INITIAL, "🪶", "ra_i2"),
                H.w("رَجُل", "Man", WordPosition.INITIAL, "👨", "ra_i3")
            ),
            medialWords = listOf(
                H.w("كُرْسِيّ", "Chair", WordPosition.MEDIAL, "🪑", "ra_m1"),
                H.w("فَرَاشَة", "Butterfly", WordPosition.MEDIAL, "🦋", "ra_m2"),
                H.w("مَدْرَسَة", "School", WordPosition.MEDIAL, "🏫", "ra_m3")
            ),
            finalWords = listOf(
                H.w("قَمَر", "Moon", WordPosition.FINAL, "🌙", "ra_f1"),
                H.w("بَحْر", "Sea", WordPosition.FINAL, "🌊", "ra_f2"),
                H.w("نَمِر", "Tiger", WordPosition.FINAL, "🐯", "ra_f3")
            )
        ),
        // 11. Zay (ز)
        ArabicLetter(
            id = "zay", order = 11, baseChar = 'ز', displayLetter = "ز",
            nameAr = "زَاي", nameEn = "Zay", phoneticSound = "z", phoneticSpeech = "زَ",
            strokeHint = "Same gentle crescent slide as Ra, with one dot on top.",
            forms = ArabicForms(
                isolated = "ز", initial = "ز", medial = "ـز", finalConnected = "ـز", finalIsolated = "ز",
                shapeExplanationAr = "الزَّايُ تَتَّصِلُ بِمَا قَبْلَهَا فَقَطْ وَفَوْقَهَا نُقْطَةٌ.",
                shapeExplanationEn = "Zay connects only to the letter before it and has one dot above.",
                connectsLeft = false
            ),
            shortVowels = H.buildDefaultVowels("ز", "زَهْرَة" to "Flower", "زُجَاجَة" to "Bottle", "زِرّ" to "Button"),
            longVowels = H.buildLongVowels("زَا", "زُو", "زِي", "زَارِع" to "Farmer", "زُهُور" to "Flowers", "جَزِيرَة" to "Island"),
            tanween = H.buildTanween("ز", "زًا", "مَوْزًا" to "Banana", "كَنْزٌ" to "Treasure", "خُبْزٍ" to "Bread"),
            initialWords = listOf(
                H.w("زَرَافَة", "Giraffe", WordPosition.INITIAL, "🦒", "zay_i1"),
                H.w("زَهْرَة", "Flower", WordPosition.INITIAL, "🌸", "zay_i2"),
                H.w("زَيْتُون", "Olives", WordPosition.INITIAL, "🫒", "zay_i3")
            ),
            medialWords = listOf(
                H.w("مِيزَان", "Scale", WordPosition.MEDIAL, "⚖️", "zay_m1"),
                H.w("جَزَر", "Carrot", WordPosition.MEDIAL, "🥕", "zay_m2"),
                H.w("غَزَال", "Gazelle", WordPosition.MEDIAL, "🦌", "zay_m3")
            ),
            finalWords = listOf(
                H.w("مَوْز", "Banana", WordPosition.FINAL, "🍌", "zay_f1"),
                H.w("خُبْز", "Bread", WordPosition.FINAL, "🥖", "zay_f2"),
                H.w("كَنْز", "Treasure", WordPosition.FINAL, "💎", "zay_f3")
            )
        ),
        // 12. Seen (س)
        ArabicLetter(
            id = "seen", order = 12, baseChar = 'س', displayLetter = "س",
            nameAr = "سِين", nameEn = "Seen", phoneticSound = "s", phoneticSpeech = "سَ",
            strokeHint = "Three small teeth from right to left, then a deep bowl.",
            forms = ArabicForms(
                isolated = "س", initial = "سـ", medial = "ـسـ", finalConnected = "ـس", finalIsolated = "س",
                shapeExplanationAr = "السِّينُ لَهَا ثَلَاثُ أَسْنَانٍ وَتَتَّصِلُ مِنَ الْجِهَتَيْنِ.",
                shapeExplanationEn = "Seen has three little teeth and connects on both sides."
            ),
            shortVowels = H.buildDefaultVowels("س", "سَمَكَة" to "Fish", "سُلَحْفَاة" to "Turtle", "سِتَارَة" to "Curtain"),
            longVowels = H.buildLongVowels("سَا", "سُو", "سِي", "سَاعَة" to "Clock", "سُوق" to "Market", "يَاسِين" to "Yasin"),
            tanween = H.buildTanween("س", "سًا", "شَمْسًا" to "Sun", "جَرَسٌ" to "Bell", "أَنَانَاسٍ" to "Pineapple"),
            initialWords = listOf(
                H.w("سَمَكَة", "Fish", WordPosition.INITIAL, "🐟", "seen_i1"),
                H.w("سَيَّارَة", "Car", WordPosition.INITIAL, "🚗", "seen_i2"),
                H.w("سَاعَة", "Clock", WordPosition.INITIAL, "⏰", "seen_i3")
            ),
            medialWords = listOf(
                H.w("أَسَد", "Lion", WordPosition.MEDIAL, "🦁", "seen_m1"),
                H.w("مَسْجِد", "Mosque", WordPosition.MEDIAL, "🕌", "seen_m2"),
                H.w("عَسَل", "Honey", WordPosition.MEDIAL, "🍯", "seen_m3")
            ),
            finalWords = listOf(
                H.w("شَمْس", "Sun", WordPosition.FINAL, "☀️", "seen_f1"),
                H.w("جَرَس", "Bell", WordPosition.FINAL, "🔔", "seen_f2"),
                H.w("أَنَانَاس", "Pineapple", WordPosition.FINAL, "🍍", "seen_f3")
            )
        ),
        // 13. Sheen (ش)
        ArabicLetter(
            id = "sheen", order = 13, baseChar = 'ش', displayLetter = "ش",
            nameAr = "شِين", nameEn = "Sheen", phoneticSound = "sh", phoneticSpeech = "شَ",
            strokeHint = "Same three teeth and bowl as Seen, with three dots above.",
            forms = ArabicForms(
                isolated = "ش", initial = "شـ", medial = "ـشـ", finalConnected = "ـش", finalIsolated = "ش",
                shapeExplanationAr = "الشِّينُ مِثْلُ السِّينِ وَفَوْقَهَا ثَلَاثُ نِقَاطٍ.",
                shapeExplanationEn = "Sheen looks like Seen with three dots perched above."
            ),
            shortVowels = H.buildDefaultVowels("ش", "شَمْس" to "Sun", "شُبَّاك" to "Window", "شِرَاع" to "Sail"),
            longVowels = H.buildLongVowels("شَا", "شُو", "شِي", "شَاي" to "Tea", "عُشُوش" to "Nests", "نَشِيط" to "Active"),
            tanween = H.buildTanween("ش", "شًا", "عُشًّا" to "Nest", "قِرْشٌ" to "Shark", "رِيشٍ" to "Feathers"),
            initialWords = listOf(
                H.w("شَمْس", "Sun", WordPosition.INITIAL, "🌞", "sheen_i1"),
                H.w("شَجَرَة", "Tree", WordPosition.INITIAL, "🌲", "sheen_i2"),
                H.w("شَمْعَة", "Candle", WordPosition.INITIAL, "🕯️", "sheen_i3")
            ),
            medialWords = listOf(
                H.w("فَرَاشَة", "Butterfly", WordPosition.MEDIAL, "🦋", "sheen_m1"),
                H.w("مِشْمِش", "Apricot", WordPosition.MEDIAL, "🍑", "sheen_m2"),
                H.w("خَشَب", "Wood", WordPosition.MEDIAL, "🪵", "sheen_m3")
            ),
            finalWords = listOf(
                H.w("عُشّ", "Nest", WordPosition.FINAL, "🪹", "sheen_f1"),
                H.w("قِرْش", "Shark", WordPosition.FINAL, "🦈", "sheen_f2"),
                H.w("رِيش", "Feathers", WordPosition.FINAL, "🪶", "sheen_f3")
            )
        ),
        // 14. Sad (ص)
        ArabicLetter(
            id = "sad", order = 14, baseChar = 'ص', displayLetter = "ص",
            nameAr = "صَاد", nameEn = "Sad", phoneticSound = "ṣ (deep s)", phoneticSpeech = "صَ",
            strokeHint = "Make a smooth oval loop up-right-left, add a small tooth, then dip into a bowl.",
            forms = ArabicForms(
                isolated = "ص", initial = "صـ", medial = "ـصـ", finalConnected = "ـص", finalIsolated = "ص",
                shapeExplanationAr = "الصَّادُ تَحْتَفِظُ بِحَلْقَتِهَا وَتَتَّصِلُ مِنَ الْجِهَتَيْنِ.",
                shapeExplanationEn = "Sad keeps its oval loop and little tooth in every position."
            ),
            shortVowels = H.buildDefaultVowels("ص", "صَقْر" to "Falcon", "صُنْدُوق" to "Box", "صِنَّارَة" to "Fishing rod"),
            longVowels = H.buildLongVowels("صَا", "صُو", "صِي", "صَابُون" to "Soap", "صُوص" to "Chick", "عَصِير" to "Juice"),
            tanween = H.buildTanween("ص", "صًا", "قَفَصًا" to "Cage", "مِقَصٌّ" to "Scissors", "غَوْصٍ" to "Diving"),
            initialWords = listOf(
                H.w("صَقْر", "Falcon", WordPosition.INITIAL, "🦅", "sad_i1"),
                H.w("صَارُوخ", "Rocket", WordPosition.INITIAL, "🚀", "sad_i2"),
                H.w("صُنْدُوق", "Box", WordPosition.INITIAL, "📦", "sad_i3")
            ),
            medialWords = listOf(
                H.w("عُصْفُور", "Sparrow", WordPosition.MEDIAL, "🐦", "sad_m1"),
                H.w("حِصَان", "Horse", WordPosition.MEDIAL, "🐴", "sad_m2"),
                H.w("بَصَل", "Onion", WordPosition.MEDIAL, "🧅", "sad_m3")
            ),
            finalWords = listOf(
                H.w("مِقَصّ", "Scissors", WordPosition.FINAL, "✂️", "sad_f1"),
                H.w("قَفَص", "Cage", WordPosition.FINAL, "🦜", "sad_f2"),
                H.w("إِجَّاص", "Pear", WordPosition.FINAL, "🍐", "sad_f3")
            )
        )
    )
}
