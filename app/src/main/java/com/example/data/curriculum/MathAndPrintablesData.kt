package com.example.data.curriculum

import com.example.data.model.DifficultyLevel
import com.example.data.model.MathExercise
import com.example.data.model.MathTopic
import com.example.data.model.PrintableCategory
import com.example.data.model.PrintableRow
import com.example.data.model.PrintableWorksheet
import kotlin.random.Random

object MathCurriculumGenerator {

    fun numberToWordsEn(n: Int): String {
        if (n == 0) return "Zero"
        val ones = arrayOf("", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
            "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen")
        val tens = arrayOf("", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety")
        val h = n / 100
        val rem = n % 100
        val parts = mutableListOf<String>()
        if (h > 0) parts += "${ones[h]} Hundred"
        if (rem in 1..19) {
            parts += ones[rem]
        } else if (rem >= 20) {
            val t = tens[rem / 10]
            val o = ones[rem % 10]
            parts += if (o.isNotEmpty()) "$t-$o" else t
        }
        return parts.joinToString(" ")
    }

    fun numberToArabicWords(n: Int): String {
        if (n == 0) return "صِفْر"
        val ones = arrayOf("", "وَاحِد", "اِثْنَان", "ثَلَاثَة", "أَرْبَعَة", "خَمْسَة", "سِتَّة", "سَبْعَة", "ثَمَانِيَة", "تِسْعَة")
        val tens = arrayOf("", "عَشَرَة", "عِشْرُون", "ثَلَاثُون", "أَرْبَعُون", "خَمْسُون", "سِتُّون", "سَبْعُون", "ثَمَانُون", "تِسْعُون")
        val hundreds = arrayOf("", "مِائَة", "مِائَتَان", "ثَلَاثُمِائَة", "أَرْبَعُمِائَة", "خَمْسُمِائَة", "سِتُّمِائَة", "سَبْعُمِائَة", "ثَمَانِمِائَة", "تِسْعُمِائَة")
        val h = n / 100
        val t = (n % 100) / 10
        val o = n % 10
        val parts = mutableListOf<String>()
        if (h > 0) parts += hundreds[h]
        if (n % 100 in 11..19) {
            val teens = arrayOf("", "أَحَدَ عَشَر", "اِثْنَا عَشَر", "ثَلَاثَةَ عَشَر", "أَرْبَعَةَ عَشَر", "خَمْسَةَ عَشَر", "سِتَّةَ عَشَر", "سَبْعَةَ عَشَر", "ثَمَانِيَةَ عَشَر", "تِسْعَةَ عَشَر")
            parts += teens[o]
        } else {
            if (o > 0) parts += ones[o]
            if (t > 0) parts += tens[t]
        }
        return parts.joinToString(" وَ")
    }

    fun buildOptions(correct: Int, minVal: Int = 0, maxVal: Int = 999): List<Int> {
        val set = linkedSetOf(correct)
        val offsets = listOf(-10, -2, -1, 1, 2, 3, 10, -5, 5)
        for (delta in offsets.shuffled()) {
            if (set.size >= 4) break
            val candidate = (correct + delta).coerceIn(minVal, maxVal)
            if (candidate != correct) set.add(candidate)
        }
        while (set.size < 4) {
            set.add(Random.nextInt(minVal, maxOf(minVal + 5, minOf(maxVal, correct + 15))))
        }
        return set.toList().shuffled()
    }

    fun generateNumbersExercise(difficulty: DifficultyLevel): MathExercise {
        val maxN = when (difficulty) {
            DifficultyLevel.EASY -> 20
            DifficultyLevel.MEDIUM -> 120
            DifficultyLevel.HARD -> 999
        }
        val n = Random.nextInt(1, maxN)
        val askAfter = Random.nextBoolean()
        val correct = if (askAfter) n + 1 else n - 1
        require(if (askAfter) correct == n + 1 else correct == n - 1)
        return MathExercise(
            id = "num_${System.nanoTime()}",
            topic = MathTopic.NUMBERS,
            prompt = if (askAfter) "مَا الْعَدَدُ الَّذِي يَأْتِي بَعْدَ $n مُبَاشَرَةً؟" else "مَا الْعَدَدُ الَّذِي يَأْتِي قَبْلَ $n مُبَاشَرَةً؟",
            a = n,
            b = 1,
            operator = "before_after",
            correctAnswer = correct,
            options = buildOptions(correct, 0, maxN + 2),
            explanation = if (askAfter) "عِنْدَ الْعَدِّ تَصَاعُدِيّاً بِمِقْدَارِ ١ بَعْدَ $n نَحْصُلُ عَلَى $correct." else "عِنْدَ الْعَدِّ تَنَازُلِيّاً بِمِقْدَارِ ١ قَبْلَ $n نَحْصُلُ عَلَى $correct."
        )
    }

    fun generatePlaceValueExercise(difficulty: DifficultyLevel): MathExercise {
        val minN = if (difficulty == DifficultyLevel.EASY) 10 else 100
        val maxN = if (difficulty == DifficultyLevel.EASY) 99 else 999
        val n = Random.nextInt(minN, maxN)
        val h = n / 100
        val t = (n % 100) / 10
        val o = n % 10
        val askPlace = when {
            difficulty == DifficultyLevel.EASY -> if (Random.nextBoolean()) 1 else 0
            else -> Random.nextInt(0, 3)
        }
        val (placeName, correct) = when (askPlace) {
            2 -> "الْمِئَاتِ" to h
            1 -> "الْعَشَرَاتِ" to t
            else -> "الْآحَادِ" to o
        }
        require(h * 100 + t * 10 + o == n)
        return MathExercise(
            id = "pv_${System.nanoTime()}",
            topic = MathTopic.PLACE_VALUE,
            prompt = "فِي الْعَدَدِ $n، مَا رَقْمُ خَانَةِ $placeName؟",
            a = n,
            b = askPlace,
            operator = "place",
            correctAnswer = correct,
            options = buildOptions(correct, 0, 9),
            explanation = "الْعَدَدُ $n = $h مِئَاتٍ + $t عَشَرَاتٍ + $o آحَادٍ. إِذَنْ رَقْمُ $placeName هُوَ $correct."
        )
    }

    fun generateAdditionExercise(difficulty: DifficultyLevel, withCarry: Boolean): MathExercise {
        var a: Int
        var b: Int
        when (difficulty) {
            DifficultyLevel.EASY -> {
                if (withCarry) {
                    val a1 = Random.nextInt(3, 10)
                    a = (if (Random.nextBoolean()) 10 else 0) + a1
                    b = Random.nextInt(10 - a1, 10)
                } else {
                    a = Random.nextInt(1, 15)
                    val maxOnes = 9 - (a % 10)
                    b = if (maxOnes >= 1) Random.nextInt(1, maxOnes + 1) else 0
                }
            }
            DifficultyLevel.MEDIUM -> {
                if (withCarry) {
                    val a1 = Random.nextInt(4, 9)
                    val b1 = Random.nextInt(10 - a1, 10)
                    a = Random.nextInt(1, 6) * 10 + a1
                    b = Random.nextInt(1, 4) * 10 + b1
                } else {
                    val a1 = Random.nextInt(1, 7)
                    val b1 = Random.nextInt(1, 9 - a1 + 1)
                    a = Random.nextInt(1, 5) * 10 + a1
                    b = Random.nextInt(1, 4) * 10 + b1
                }
            }
            DifficultyLevel.HARD -> {
                if (withCarry) {
                    a = Random.nextInt(125, 580)
                    b = Random.nextInt(118, 390)
                } else {
                    val h1 = Random.nextInt(1, 5)
                    val h2 = Random.nextInt(1, 9 - h1 + 1)
                    val t1 = Random.nextInt(1, 5)
                    val t2 = Random.nextInt(1, 9 - t1 + 1)
                    val o1 = Random.nextInt(1, 5)
                    val o2 = Random.nextInt(1, 9 - o1 + 1)
                    a = h1 * 100 + t1 * 10 + o1
                    b = h2 * 100 + t2 * 10 + o2
                }
            }
        }
        val ans = a + b
        val hasCarry = ((a % 10) + (b % 10) >= 10) || (((a / 10) % 10) + ((b / 10) % 10) >= 10)
        require(ans == a + b)
        return MathExercise(
            id = "add_${System.nanoTime()}",
            topic = MathTopic.ADDITION,
            prompt = "$a + $b = ؟",
            a = a,
            b = b,
            operator = "+",
            correctAnswer = ans,
            options = buildOptions(ans, 0, 999),
            requiresCarryOrBorrow = hasCarry,
            explanation = "نَجْمَعُ الْآحَادَ (${a % 10} + ${b % 10} = ${(a % 10) + (b % 10)}) ثُمَّ الْعَشَرَاتِ وَالْمِئَاتِ: $a + $b = $ans."
        )
    }

    fun generateSubtractionExercise(difficulty: DifficultyLevel, withBorrow: Boolean): MathExercise {
        var a: Int
        var b: Int
        when (difficulty) {
            DifficultyLevel.EASY -> {
                if (withBorrow) {
                    a = Random.nextInt(11, 19)
                    b = Random.nextInt((a % 10) + 1, 10)
                } else {
                    a = Random.nextInt(5, 19)
                    b = Random.nextInt(1, maxOf(2, (a % 10) + 1))
                }
            }
            DifficultyLevel.MEDIUM -> {
                if (withBorrow) {
                    val a1 = Random.nextInt(0, 7)
                    val b1 = Random.nextInt(a1 + 1, 10)
                    a = Random.nextInt(3, 9) * 10 + a1
                    b = Random.nextInt(1, (a / 10)) * 10 + b1
                } else {
                    val a1 = Random.nextInt(2, 9)
                    val b1 = Random.nextInt(1, a1 + 1)
                    a = Random.nextInt(3, 9) * 10 + a1
                    b = Random.nextInt(1, (a / 10)) * 10 + b1
                }
            }
            DifficultyLevel.HARD -> {
                if (withBorrow) {
                    val a1 = Random.nextInt(0, 6)
                    val b1 = Random.nextInt(a1 + 1, 10)
                    a = Random.nextInt(4, 9) * 100 + Random.nextInt(1, 8) * 10 + a1
                    b = Random.nextInt(1, (a / 100)) * 100 + Random.nextInt(1, 8) * 10 + b1
                } else {
                    val h1 = Random.nextInt(4, 9)
                    val h2 = Random.nextInt(1, h1)
                    val t1 = Random.nextInt(3, 9)
                    val t2 = Random.nextInt(1, t1)
                    val o1 = Random.nextInt(3, 9)
                    val o2 = Random.nextInt(1, o1)
                    a = h1 * 100 + t1 * 10 + o1
                    b = h2 * 100 + t2 * 10 + o2
                }
            }
        }
        if (b > a) {
            val tmp = a; a = b; b = tmp
        }
        val ans = a - b
        val hasBorrow = (a % 10) < (b % 10)
        require(ans == a - b && ans >= 0)
        return MathExercise(
            id = "sub_${System.nanoTime()}",
            topic = MathTopic.SUBTRACTION,
            prompt = "$a − $b = ؟",
            a = a,
            b = b,
            operator = "-",
            correctAnswer = ans,
            options = buildOptions(ans, 0, 999),
            requiresCarryOrBorrow = hasBorrow,
            explanation = "نَبْدَأُ مِنَ الْعَدَدِ $a وَنَطْرَحُ مِنْهُ $b: $a − $b = $ans."
        )
    }

    fun generateWordProblem(difficulty: DifficultyLevel): MathExercise {
        val isAdd = Random.nextBoolean()
        val maxV = when (difficulty) {
            DifficultyLevel.EASY -> 15
            DifficultyLevel.MEDIUM -> 45
            DifficultyLevel.HARD -> 180
        }
        val a = Random.nextInt(4, maxV)
        val b = if (isAdd) Random.nextInt(2, maxV / 2 + 2) else Random.nextInt(1, a)
        val ans = if (isAdd) a + b else a - b
        require(if (isAdd) ans == a + b else ans == a - b)

        val addTemplates = listOf(
            "قَطَفَتْ لِينَا $a تُفَّاحَةً فِي الصَّبَاحِ، وَ$b تُفَّاحَاتٍ فِي الْمَسَاءِ. كَمْ تُفَّاحَةً مَعَهَا بِالْكَامِلِ؟",
            "لَدَى سَامِي $a مُلْصَقاً، أَعْطَتْهُ أُخْتُهُ $b مُلْصَقاً إِضَافِيّاً. كَمْ مُلْصَقاً أَصْبَحَ مَعَهُ؟",
            "كَانَ عَلَى الشَّجَرَةِ $a عُصْفُوراً، ثُمَّ انْضَمَّ إِلَيْهَا $b عُصْفُوراً آخَرَ. كَمْ عُصْفُوراً عَلَى الشَّجَرَةِ الْآنَ؟"
        )
        val subTemplates = listOf(
            "كَانَ مَعَ عُمَرَ $a قَلَمَ تَلْوِينٍ، أَعْطَى صَدِيقَهُ $b مِنْهَا. كَمْ قَلَماً بَقِيَ مَعَهُ؟",
            "فِي السَّلَّةِ $a تَمْرَةً، أَكَلَتِ الْعَائِلَةُ $b تَمْرَةً. كَمْ تَمْرَةً بَقِيَتْ فِي السَّلَّةِ؟",
            "كَانَ فِي الْحَفْلَةِ $a بَالُوناً، طَارَ مِنْهَا $b بَالُوناً فِي السَّمَاءِ. كَمْ بَالُوناً بَقِيَ؟"
        )
        val prompt = if (isAdd) addTemplates.random() else subTemplates.random()
        val opHint = if (isAdd) "كَلِمَاتٌ مِثْلُ «إِضَافِيّاً» وَ«بِالْكَامِلِ» تَدُلُّ عَلَى الْجَمْعِ (+): $a + $b = $ans."
        else "كَلِمَاتٌ مِثْلُ «بَقِيَ» وَ«أَعْطَى» تَدُلُّ عَلَى الطَّرْحِ (−): $a − $b = $ans."

        return MathExercise(
            id = "wp_${System.nanoTime()}",
            topic = MathTopic.WORD_PROBLEMS,
            prompt = prompt,
            a = a,
            b = b,
            operator = if (isAdd) "+" else "-",
            correctAnswer = ans,
            options = buildOptions(ans, 0, 999),
            explanation = opHint
        )
    }

    fun generateDailyChallenge(difficulty: DifficultyLevel): List<MathExercise> = listOf(
        generateNumbersExercise(difficulty),
        generatePlaceValueExercise(difficulty),
        generateAdditionExercise(difficulty, withCarry = difficulty != DifficultyLevel.EASY),
        generateSubtractionExercise(difficulty, withBorrow = difficulty != DifficultyLevel.EASY),
        generateWordProblem(difficulty)
    )
}

object PrintablesCatalog {
    val defaultWorksheets: List<PrintableWorksheet> = listOf(
        PrintableWorksheet(
            id = "pr_ar_alpha",
            title = "لَوْحَةُ الْحُرُوفِ الْعَرَبِيَّةِ",
            subtitle = "الْحُرُوفُ مَعَ أَسْمَائِهَا وَأَمْثِلَةِ الْقِرَاءَةِ",
            languageCode = "ar",
            category = PrintableCategory.ARABIC_ALPHABET,
            difficulty = DifficultyLevel.EASY,
            isRtl = true,
            headerText = "بَرَاعِم — لَوْحَةُ الْحُرُوفِ الْعَرَبِيَّةِ",
            instructions = "اِقْرَأِ الْحَرْفَ وَاسْمَهُ وَلَوِّنِ النَّجْمَةَ بَعْدَ إِتْقَانِهِ.",
            rows = ArabicAlphabetCatalog.allLetters.take(14).map {
                PrintableRow("${it.displayLetter} — ${it.nameAr}", it.initialWords.first().word, it.displayLetter, it.initialWords.first().emoji)
            }
        ),
        PrintableWorksheet(
            id = "pr_ar_trace",
            title = "تَتَبُّعُ الْحُرُوفِ الْعَرَبِيَّةِ",
            subtitle = "نَمَاذِجُ مُنَقَّطَةٌ لِلشَّكْلِ الْمُنْفَصِلِ وَأَوَّلِ الْكَلِمَةِ",
            languageCode = "ar",
            category = PrintableCategory.ARABIC_TRACING,
            difficulty = DifficultyLevel.EASY,
            isRtl = true,
            headerText = "بَرَاعِم — تَمْرِينُ التَّتَبُّعِ وَالْخَطِّ",
            instructions = "تَتَبَّعِ النِّقَاطَ مِنَ الْيَمِينِ إِلَى الْيَسَارِ بِالْقَلَمِ.",
            rows = ArabicAlphabetCatalog.allLetters.take(10).map {
                PrintableRow("${it.nameAr} (${it.displayLetter})", "${it.forms.initial}  |  ${it.forms.medial}  |  ${it.forms.finalConnected}", it.displayLetter, "✏️")
            }
        ),
        PrintableWorksheet(
            id = "pr_ar_ident",
            title = "ابْحَثْ عَنِ الْحَرْفِ وَحَوِّطْهُ",
            subtitle = "تَحْدِيدُ مَوْقِعِ الْحَرْفِ فِي أَوَّلِ وَوَسَطِ وَآخِرِ الْكَلِمَةِ",
            languageCode = "ar",
            category = PrintableCategory.ARABIC_IDENTIFICATION,
            difficulty = DifficultyLevel.MEDIUM,
            isRtl = true,
            headerText = "بَرَاعِم — أَيْنَ يَقَعُ الْحَرْفُ؟",
            instructions = "ضَعْ دَائِرَةً حَوْلَ الْحَرْفِ الْمَطْلُوبِ فِي كُلِّ كَلِمَةٍ.",
            rows = listOf(
                PrintableRow("ب : بَيْت  |  جَبَل  |  عِنَب", "أوَّل / وَسَط / آخِر", "ب", "⭕"),
                PrintableRow("ت : تُفَّاح  |  كِتَاب  |  بَيْت", "أوَّل / وَسَط / آخِر", "ت", "⭕"),
                PrintableRow("ج : جَمَل  |  شَجَرَة  |  تَاج", "أوَّل / وَسَط / آخِر", "ج", "⭕"),
                PrintableRow("س : سَمَكَة  |  أَسَد  |  شَمْس", "أوَّل / وَسَط / آخِر", "س", "⭕"),
                PrintableRow("م : مَوْز  |  قَمَر  |  قَلَم", "أوَّل / وَسَط / آخِر", "م", "⭕")
            )
        ),
        PrintableWorksheet(
            id = "pr_ar_vocab",
            title = "مُفْرَدَاتٌ عَرَبِيَّةٌ مُصَوَّرَةٌ",
            subtitle = "قِرَاءَةُ وَنَسْخُ كَلِمَاتٍ عَرَبِيَّةٍ أَسَاسِيَّةٍ",
            languageCode = "ar",
            category = PrintableCategory.ARABIC_VOCABULARY,
            difficulty = DifficultyLevel.EASY,
            isRtl = true,
            headerText = "بَرَاعِم — مُفْرَدَاتِي الْأُولَى",
            instructions = "اِقْرَأِ الْكَلِمَةَ وَاكْتُبْهَا عَلَى السَّطْرِ.",
            rows = ArabicAlphabetCatalog.allLetters.take(10).map {
                val w = it.initialWords.first()
                PrintableRow(w.word, "..................", w.word, w.emoji)
            }
        ),
        PrintableWorksheet(
            id = "pr_ar_reading",
            title = "بِطَاقَةُ قِرَاءَةٍ عَرَبِيَّةٍ",
            subtitle = "نَصٌّ قَصِيرٌ مَشْكُولٌ مَعَ أَسْئِلَةِ الْفَهْمِ",
            languageCode = "ar",
            category = PrintableCategory.ARABIC_READING,
            difficulty = DifficultyLevel.MEDIUM,
            isRtl = true,
            headerText = "بَرَاعِم — القِرَاءَةُ وَالْفَهْمُ",
            instructions = "اِقْرَأِ النَّصَّ ثُمَّ أَجِبْ عَنِ الْأَسْئِلَةِ.",
            rows = ArabicReadingAndStoriesData.readingTexts.first().let { txt ->
                txt.sentences.map { PrintableRow(it, "", "", txt.themeEmoji) } +
                    txt.questions.map { PrintableRow("؟ ${it.prompt}", it.options.joinToString(" / "), "", "📝") }
            }
        ),
        PrintableWorksheet(
            id = "pr_story_sheet",
            title = "وَرَقَةُ نَشَاطِ الْحِكَايَةِ",
            subtitle = "تَلْخِيصُ حِكَايَةِ جِسْرِ الصَّدَاقَةِ وَالْعِبْرَةِ مِنْهَا",
            languageCode = "ar",
            category = PrintableCategory.STORIES,
            difficulty = DifficultyLevel.MEDIUM,
            isRtl = true,
            headerText = "بَرَاعِم — نَشَاطُ الْحِكَايَةِ",
            instructions = "اِقْرَأِ الْحِكَايَةَ وَاكْتُبِ الدَّرْسَ الْمُسْتَفَادَ.",
            rows = ArabicReadingAndStoriesData.stories.first().pages.map {
                PrintableRow("صَفْحَة ${it.pageNumber}: ${it.text}", "", "", it.sceneEmoji)
            } + listOf(PrintableRow("الْعِبْرَةُ: ${ArabicReadingAndStoriesData.stories.first().moral}", "", "", "💛"))
        ),
        PrintableWorksheet(
            id = "pr_math_add_sub",
            title = "تَمَارِينُ الْجَمْعِ وَالطَّرْحِ",
            subtitle = "مَسَائِلُ حِسَابِيَّةٌ مُتَدَرِّجَةٌ لِلطِّبَاعَةِ",
            languageCode = "math",
            category = PrintableCategory.MATH,
            difficulty = DifficultyLevel.EASY,
            isRtl = true,
            headerText = "بَرَاعِم — وَرَقَةُ عَمَلِ الرِّيَاضِيَّاتِ (+ وَ −)",
            instructions = "حُلَّ كُلَّ مَسْأَلَةٍ بِعِنَايَةٍ ثُمَّ تَحَقَّقْ مِنْ إِجَابَتِكَ!",
            rows = listOf(
                PrintableRow("١)   7 + 5 = ____", "٦)   14 − 6 = ____", "", "➕"),
                PrintableRow("٢)  12 + 8 = ____", "٧)   25 − 9 = ____", "", "➖"),
                PrintableRow("٣)  24 + 15 = ____", "٨)   48 − 13 = ____", "", "➕"),
                PrintableRow("٤)  37 + 16 = ____", "٩)   52 − 18 = ____", "", "➖"),
                PrintableRow("٥)  145 + 23 = ____", "١٠) 264 − 42 = ____", "", "🏆")
            )
        ),
        PrintableWorksheet(
            id = "pr_fr_alpha",
            title = "كُرَّاسُ الْأَبْجَدِيَّةِ الْفَرَنْسِيَّةِ",
            subtitle = "الْحُرُوفُ الْكَبِيرَةُ وَالصَّغِيرَةُ A–Z مَعَ كَلِمَاتٍ فَرَنْسِيَّةٍ",
            languageCode = "fr",
            category = PrintableCategory.FRENCH_ALPHABET,
            difficulty = DifficultyLevel.EASY,
            isRtl = false,
            headerText = "بَرَاعِم — كُرَّاسُ الْفَرَنْسِيَّةِ (Alphabet Français)",
            instructions = "تَتَبَّعِ الْحُرُوفَ الْفَرَنْسِيَّةَ وَاقْرَأْ كُلَّ كَلِمَةٍ بِصَوْتٍ وَاضِحٍ.",
            rows = FrenchCurriculumData.alphabet.take(12).map {
                PrintableRow("${it.upper}  ${it.lower}  (${it.letterName})", it.exampleWord, "${it.upper} ${it.lower}", it.exampleEmoji)
            }
        ),
        PrintableWorksheet(
            id = "pr_es_alpha",
            title = "كُرَّاسُ الْأَبْجَدِيَّةِ الْإِسْبَانِيَّةِ وَحَرْفِ Ñ",
            subtitle = "الْحُرُوفُ الْإِسْبَانِيَّةُ مَعَ كَلِمَاتٍ لِلْمُبْتَدِئِينَ",
            languageCode = "es",
            category = PrintableCategory.SPANISH_ALPHABET,
            difficulty = DifficultyLevel.EASY,
            isRtl = false,
            headerText = "بَرَاعِم — كُرَّاسُ الْإِسْبَانِيَّةِ (Alfabeto Español)",
            instructions = "تَتَبَّعْ كُلَّ حَرْفٍ وَانْطِقِ الْكَلِمَةَ بِصَوْتٍ وَاضِحٍ.",
            rows = SpanishCurriculumData.alphabet.take(12).map {
                PrintableRow("${it.upper}  ${it.lower}  (${it.letterName})", it.exampleWord, "${it.upper} ${it.lower}", it.exampleEmoji)
            }
        ),
        PrintableWorksheet(
            id = "pr_en_alpha",
            title = "وَرَقَةُ الْحُرُوفِ وَالصَّوْتِيَّاتِ الْإِنْجِلِيزِيَّةِ",
            subtitle = "أَسْمَاءُ الْحُرُوفِ وَأَصْوَاتُهَا وَنَمَاذِجُ التَّتَبُّعِ",
            languageCode = "en",
            category = PrintableCategory.ENGLISH_ALPHABET,
            difficulty = DifficultyLevel.EASY,
            isRtl = false,
            headerText = "بَرَاعِم — الْحُرُوفُ وَالصَّوْتِيَّاتُ الْإِنْجِلِيزِيَّةُ",
            instructions = "تَتَبَّعْ كُلَّ حَرْفٍ وَانْطِقِ اسْمَهُ وَصَوْتَهُ الصَّوْتِيَّ!",
            rows = EnglishCurriculumData.alphabet.take(12).map {
                PrintableRow("${it.upper}  ${it.lower}  [${it.phoneticSound}]", it.exampleWord, "${it.upper} ${it.lower}", it.exampleEmoji)
            }
        ),
        PrintableWorksheet(
            id = "pr_coloring",
            title = "صَفْحَةُ تَلْوِينِ كَائِنَاتِ الْحَدِيقَةِ",
            subtitle = "أَشْكَالٌ لِلتَّلْوِينِ مَعَ أَسْمَاءٍ مُتَعَدِّدَةِ اللُّغَاتِ",
            languageCode = "ar",
            category = PrintableCategory.COLORING,
            difficulty = DifficultyLevel.EASY,
            isRtl = true,
            headerText = "بَرَاعِم — لَوِّنْ وَتَعَلَّمْ!",
            instructions = "لَوِّنْ كُلَّ شَكْلٍ بِأَلْوَانٍ جَمِيلَةٍ وَاقْرَأِ اسْمَهُ بِالْعَرَبِيَّةِ وَاللُّغَاتِ.",
            rows = listOf(
                PrintableRow("☀️ شَمْس · Sun · Soleil · Sol", "[ لَوِّنْ بِالْأَصْفَرِ ]", "", "☀️"),
                PrintableRow("🌳 شَجَرَة · Tree · Arbre · Árbol", "[ لَوِّنْ بِالْأَخْضَرِ ]", "", "🌳"),
                PrintableRow("🦋 فَرَاشَة · Butterfly · Papillon", "[ أَلْوَانٌ زَاهِيَةٌ ]", "", "🦋"),
                PrintableRow("🐟 سَمَكَة · Fish · Poisson · Pez", "[ لَوِّنْ بِالْأَزْرَقِ ]", "", "🐟")
            )
        ),
        PrintableWorksheet(
            id = "pr_matching",
            title = "وَرَقَةُ تَوْصِيلِ الصُّورَةِ بِالْكَلِمَةِ",
            subtitle = "اُرْسُمْ خَطّاً لِتَوْصِيلِ كُلِّ صُورَةٍ بِكَلِمَتِهَا الصَّحِيحَةِ",
            languageCode = "ar",
            category = PrintableCategory.MATCHING,
            difficulty = DifficultyLevel.MEDIUM,
            isRtl = true,
            headerText = "بَرَاعِم — صِلِ الصُّورَةَ بِالْكَلِمَةِ",
            instructions = "صِلْ بِخَطٍّ بَيْنَ الرَّمْزِ وَالْكَلِمَةِ الصَّحِيحَةِ.",
            rows = listOf(
                PrintableRow("🦁", "بَيْت", "", "🦁"),
                PrintableRow("🏠", "شَمْس", "", "🏠"),
                PrintableRow("☀️", "أَسَد", "", "☀️"),
                PrintableRow("🍎", "قَمَر", "", "🍎"),
                PrintableRow("🌙", "تُفَّاح", "", "🌙")
            )
        )
    )
}
