package com.example.data.model

import androidx.compose.ui.graphics.Color

enum class BrotesSection(
    val id: String,
    val titleEn: String,
    val titleNative: String,
    val subtitle: String,
    val route: String
) {
    ARABIC_LETTERS("arabic_letters", "الحروف العربية", "٢٨ حرفاً", "الحركات والمدود والقاموس المصور", "arabic_letters"),
    WRITING("writing", "الكتابة والخط", "لوحة تفاعلية", "تدريب الكتابة العربية واللاتينية", "writing"),
    ARABIC_READING("arabic_reading", "القراءة والنصوص", "١٦ نصاً متدرجاً", "قراءة صوتية وفهم المقروء", "arabic_reading"),
    STORIES("stories", "الحكايات والقصص", "قصص مصورة", "حكايات تربوية مشوقة وعِبر", "stories"),
    GAMES("games", "الألعاب التربوية", "٩ ألعاب ذكية", "تركيب الكلمات والذاكرة والحروف", "games"),
    MATH("math", "الرياضيات", "من ٠ إلى ٩٩٩", "الجمع والطرح والمسائل اللفظية", "math"),
    FRENCH("french", "اللغة الفرنسية", "Français", "الحروف والمقاطع و١٦ نصاً ومفردات", "french"),
    SPANISH("spanish", "اللغة الإسبانية", "Español", "الحروف و Ñ والقراءة والألعاب", "spanish"),
    ENGLISH("english", "اللغة الإنجليزية", "English", "الصوتيات والمفردات و١٦ نصاً", "english"),
    PRINTABLES("printables", "موارد للطبع", "أوراق عمل A4", "تصدير PDF وطباعة فورية", "printables")
}

enum class ChildLevel(val label: String, val arabicLabel: String) {
    SEEDLING("مبتدئ (٤–٦ سنوات)", "مبتدئ"),
    SPROUT("متوسط (٦–٨ سنوات)", "متوسط"),
    BLOOM("متقدم (٨–١٠ سنوات)", "متقدم")
}

enum class DifficultyLevel(val label: String, val arabicLabel: String) {
    EASY("سهل", "سهل"),
    MEDIUM("متوسط", "متوسط"),
    HARD("متقدم", "متقدم")
}

enum class WordPosition(val labelEn: String, val labelAr: String) {
    INITIAL("في البداية", "في البداية"),
    MEDIAL("في الوسط", "في الوسط"),
    FINAL("في النهاية", "في النهاية")
}

data class ArabicForms(
    val isolated: String,
    val initial: String,
    val medial: String,
    val finalConnected: String,
    val finalIsolated: String,
    val shapeExplanationAr: String,
    val shapeExplanationEn: String,
    val connectsLeft: Boolean = true
)

data class VowelVariant(
    val symbol: String,
    val labelAr: String,
    val labelEn: String,
    val soundHint: String,
    val exampleWord: String,
    val exampleMeaning: String,
    val audioText: String
)

data class WordExample(
    val word: String,
    val meaning: String,
    val position: WordPosition,
    val emoji: String,
    val audioKey: String
)

data class ArabicLetter(
    val id: String,
    val order: Int,
    val baseChar: Char,
    val displayLetter: String,
    val nameAr: String,
    val nameEn: String,
    val phoneticSound: String,
    val phoneticSpeech: String,
    val strokeHint: String,
    val forms: ArabicForms,
    val shortVowels: List<VowelVariant>,
    val longVowels: List<VowelVariant>,
    val tanween: List<VowelVariant>,
    val initialWords: List<WordExample>,
    val medialWords: List<WordExample>,
    val finalWords: List<WordExample>
) {
    val allWords: List<WordExample> get() = initialWords + medialWords + finalWords
}

enum class QuestionType {
    MULTIPLE_CHOICE,
    TRUE_FALSE,
    CHARACTER_EVENT,
    VOCABULARY,
    INFERENCE
}

data class ComprehensionQuestion(
    val id: String,
    val type: QuestionType,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class ReadingText(
    val id: String,
    val languageCode: String,
    val level: DifficultyLevel,
    val levelLabel: String,
    val title: String,
    val themeEmoji: String,
    val sentences: List<String>,
    val vocabularyNotes: List<Pair<String, String>>,
    val questions: List<ComprehensionQuestion>,
    val isCustom: Boolean = false
) {
    val fullText: String get() = sentences.joinToString(" ")
}

enum class StoryTheme(val labelEn: String, val labelAr: String, val emoji: String) {
    FRIENDSHIP("الصداقة", "الصداقة", "🤝"),
    FAMILY("العائلة", "العائلة", "🏡"),
    SCHOOL("المدرسة", "المدرسة", "🎒"),
    NATURE("الطبيعة", "الطبيعة", "🌿"),
    ANIMALS("الحيوانات", "الحيوانات", "🦊"),
    GOOD_MANNERS("الأخلاق الحسنة", "الأخلاق الحسنة", "💛"),
    COOPERATION("التعاون", "التعاون", "🌱"),
    ENVIRONMENT("البيئة", "البيئة", "🌍")
}

data class StoryPage(
    val pageNumber: Int,
    val sceneEmoji: String,
    val text: String,
    val highlightWords: List<String> = emptyList()
)

data class Story(
    val id: String,
    val languageCode: String,
    val theme: StoryTheme,
    val lengthLabel: String,
    val title: String,
    val coverEmoji: String,
    val pages: List<StoryPage>,
    val moral: String,
    val questions: List<ComprehensionQuestion>,
    val isCustom: Boolean = false
)

enum class VocabCategory(val labelEn: String, val labelNativeFr: String, val labelNativeEs: String, val emoji: String) {
    ANIMALS("الحيوانات", "الحيوانات · Animaux", "الحيوانات · Animales", "🐾"),
    COLORS("الألوان", "الألوان · Couleurs", "الألوان · Colores", "🎨"),
    NUMBERS("الأرقام", "الأرقام · Nombres", "الأرقام · Números", "🔢"),
    FAMILY("العائلة", "العائلة · Famille", "العائلة · Familia", "👨‍👩‍👧‍👦"),
    SCHOOL("المدرسة", "المدرسة · École", "المدرسة · Escuela", "📚"),
    FOOD("الطعام", "الطعام · Nourriture", "الطعام · Comida", "🍎"),
    NATURE("الطبيعة", "الطبيعة · Nature", "الطبيعة · Naturaleza", "🌻"),
    EVERYDAY("أشياء يومية", "أشياء يومية · Objets", "أشياء يومية · Objetos", "🪑")
}

data class LanguageAlphabetLetter(
    val upper: String,
    val lower: String,
    val letterName: String,
    val phoneticSound: String,
    val speechText: String,
    val isVowel: Boolean,
    val exampleWord: String,
    val exampleEmoji: String,
    val exampleMeaning: String,
    val specialNote: String = ""
)

data class SyllablePattern(
    val pattern: String,
    val pronunciationHint: String,
    val exampleWord: String,
    val exampleMeaning: String,
    val emoji: String
)

data class LanguageVocabItem(
    val id: String,
    val languageCode: String,
    val category: VocabCategory,
    val word: String,
    val translation: String,
    val exampleSentence: String,
    val emoji: String,
    val isCustom: Boolean = false
)

enum class MathTopic(val titleEn: String, val titleAr: String, val emoji: String) {
    NUMBERS("الأعداد ٠–٩٩٩", "الأعداد ٠-٩٩٩", "🔢"),
    PLACE_VALUE("القيمة المكانية", "القيمة المكانية", "🧱"),
    COMPARE("المقارنة والترتيب", "المقارنة والترتيب", "⚖️"),
    ADDITION("الجمع", "الجمع", "➕"),
    SUBTRACTION("الطرح", "الطرح", "➖"),
    WORD_PROBLEMS("مسائل لفظية", "مسائل لفظية", "📖"),
    CHALLENGE("تحديات الحساب", "تحديات الحساب", "🏆")
}

data class MathExercise(
    val id: String,
    val topic: MathTopic,
    val prompt: String,
    val a: Int,
    val b: Int,
    val operator: String,
    val correctAnswer: Int,
    val options: List<Int>,
    val requiresCarryOrBorrow: Boolean = false,
    val explanation: String
)

enum class PrintableCategory(val label: String) {
    ARABIC_ALPHABET("الحروف العربية"),
    ARABIC_TRACING("تتبع الحروف"),
    ARABIC_IDENTIFICATION("تحديد الحرف"),
    ARABIC_VOCABULARY("مفردات عربية"),
    ARABIC_READING("فهم المقروء"),
    STORIES("نشاط الحكاية"),
    MATH("تمارين الرياضيات"),
    FRENCH_ALPHABET("الأبجدية الفرنسية"),
    SPANISH_ALPHABET("الأبجدية الإسبانية"),
    ENGLISH_ALPHABET("الأبجدية الإنجليزية"),
    COLORING("صفحات تلوين"),
    MATCHING("التوصيل والتصنيف")
}

data class PrintableWorksheet(
    val id: String,
    val title: String,
    val subtitle: String,
    val languageCode: String,
    val category: PrintableCategory,
    val difficulty: DifficultyLevel,
    val isRtl: Boolean,
    val headerText: String,
    val instructions: String,
    val rows: List<PrintableRow>,
    val isCustom: Boolean = false
)

data class PrintableRow(
    val leftText: String,
    val rightText: String = "",
    val traceSample: String = "",
    val emojiHint: String = ""
)

data class SectionVisualTheme(
    val accent: Color,
    val container: Color,
    val emoji: String
)
