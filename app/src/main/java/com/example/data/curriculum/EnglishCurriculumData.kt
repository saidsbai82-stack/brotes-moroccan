package com.example.data.curriculum

import com.example.data.model.ComprehensionQuestion
import com.example.data.model.DifficultyLevel
import com.example.data.model.LanguageAlphabetLetter
import com.example.data.model.LanguageVocabItem
import com.example.data.model.QuestionType
import com.example.data.model.ReadingText
import com.example.data.model.Story
import com.example.data.model.StoryPage
import com.example.data.model.StoryTheme
import com.example.data.model.SyllablePattern
import com.example.data.model.VocabCategory

object EnglishCurriculumData {
    val alphabet: List<LanguageAlphabetLetter> = listOf(
        LanguageAlphabetLetter("A", "a", "Ay", "/æ/ (short a) or /eɪ/", "Letter A. Sound: ah, as in Apple", true, "Apple", "🍎", "A red fruit", "Name is 'Ay', sound is short /æ/"),
        LanguageAlphabetLetter("B", "b", "Bee", "/b/", "Letter B. Sound: buh, as in Ball", false, "Ball", "⚽", "A round toy", "Name is 'Bee', sound is /b/"),
        LanguageAlphabetLetter("C", "c", "See", "/k/ or /s/", "Letter C. Sound: kuh, as in Cat", false, "Cat", "🐱", "A furry pet", "Hard /k/ in cat, soft /s/ in city"),
        LanguageAlphabetLetter("D", "d", "Dee", "/d/", "Letter D. Sound: duh, as in Dog", false, "Dog", "🐶", "A friendly pet"),
        LanguageAlphabetLetter("E", "e", "Ee", "/ɛ/ (short e) or /iː/", "Letter E. Sound: eh, as in Egg", true, "Egg", "🥚", "From a hen", "Name is 'Ee', short sound is /ɛ/"),
        LanguageAlphabetLetter("F", "f", "Eff", "/f/", "Letter F. Sound: fff, as in Fish", false, "Fish", "🐟", "Swims in water"),
        LanguageAlphabetLetter("G", "g", "Jee", "/g/ or /dʒ/", "Letter G. Sound: guh, as in Goat", false, "Goat", "🐐", "A farm animal"),
        LanguageAlphabetLetter("H", "h", "Aitch", "/h/", "Letter H. Sound: huh, as in Hat", false, "Hat", "👒", "Worn on your head", "Name 'Aitch' sounds very different from /h/!"),
        LanguageAlphabetLetter("I", "i", "Eye", "/ɪ/ (short i)", "Letter I. Sound: ih, as in Igloo", true, "Igloo", "🧊", "Ice house", "Name 'Eye' vs short sound /ɪ/"),
        LanguageAlphabetLetter("J", "j", "Jay", "/dʒ/", "Letter J. Sound: juh, as in Jam", false, "Jam", "🍓", "Sweet fruit spread"),
        LanguageAlphabetLetter("K", "k", "Kay", "/k/", "Letter K. Sound: kuh, as in Kite", false, "Kite", "🪁", "Flies in the wind"),
        LanguageAlphabetLetter("L", "l", "Ell", "/l/", "Letter L. Sound: lll, as in Lion", false, "Lion", "🦁", "Big wild cat"),
        LanguageAlphabetLetter("M", "m", "Em", "/m/", "Letter M. Sound: mmm, as in Moon", false, "Moon", "🌙", "Shines at night"),
        LanguageAlphabetLetter("N", "n", "En", "/n/", "Letter N. Sound: nnn, as in Nest", false, "Nest", "🪹", "A bird's home"),
        LanguageAlphabetLetter("O", "o", "Oh", "/ɒ/ (short o)", "Letter O. Sound: aw, as in Octopus", true, "Octopus", "🐙", "Eight-armed sea creature"),
        LanguageAlphabetLetter("P", "p", "Pee", "/p/", "Letter P. Sound: puh, as in Pen", false, "Pen", "🖊️", "Used for writing"),
        LanguageAlphabetLetter("Q", "q", "Cue", "/kw/", "Letter Q. Sound: kwuh, as in Queen", false, "Queen", "👑", "Royal ruler", "Almost always pairs with U (qu)"),
        LanguageAlphabetLetter("R", "r", "Are", "/r/", "Letter R. Sound: rrr, as in Rabbit", false, "Rabbit", "🐰", "Long-eared hopper"),
        LanguageAlphabetLetter("S", "s", "Ess", "/s/", "Letter S. Sound: sss, as in Sun", false, "Sun", "☀️", "Bright daytime star"),
        LanguageAlphabetLetter("T", "t", "Tee", "/t/", "Letter T. Sound: tuh, as in Tree", false, "Tree", "🌳", "Has trunk and leaves"),
        LanguageAlphabetLetter("U", "u", "You", "/ʌ/ (short u)", "Letter U. Sound: uh, as in Umbrella", true, "Umbrella", "☂️", "Keeps off rain", "Name 'You' vs short sound /ʌ/"),
        LanguageAlphabetLetter("V", "v", "Vee", "/v/", "Letter V. Sound: vvv, as in Van", false, "Van", "🚐", "A vehicle"),
        LanguageAlphabetLetter("W", "w", "Double-you", "/w/", "Letter W. Sound: wuh, as in Water", false, "Water", "💧", "Clear drink", "Name is 'Double-you', sound is /w/!"),
        LanguageAlphabetLetter("X", "x", "Ex", "/ks/", "Letter X. Sound: ks, as in Box", false, "Fox", "🦊", "Clever forest animal"),
        LanguageAlphabetLetter("Y", "y", "Why", "/j/", "Letter Y. Sound: yuh, as in Yellow", false, "Yellow", "💛", "Sunny color", "Sometimes acts as a vowel too!"),
        LanguageAlphabetLetter("Z", "z", "Zee / Zed", "/z/", "Letter Z. Sound: zzz, as in Zebra", false, "Zebra", "🦓", "Striped animal")
    )

    val syllables: List<SyllablePattern> = listOf(
        SyllablePattern("-at (cat, hat, mat)", "short a + t", "Cat", "Furry pet", "🐱"),
        SyllablePattern("-an (can, fan, pan)", "short a + n", "Pan", "Cooking pan", "🍳"),
        SyllablePattern("-ig (big, dig, pig)", "short i + g", "Pig", "Farm animal", "🐷"),
        SyllablePattern("-op (hop, mop, top)", "short o + p", "Hop", "Jump", "🐇"),
        SyllablePattern("-un (fun, run, sun)", "short u + n", "Sun", "Daytime star", "☀️"),
        SyllablePattern("sh- (ship, shop, fish)", "digraph /ʃ/", "Ship", "Big boat", "🚢"),
        SyllablePattern("ch- (chat, chin, rich)", "digraph /tʃ/", "Chair", "Seat", "🪑"),
        SyllablePattern("th- (this, that, bath)", "digraph /θ/ or /ð/", "Three", "Number 3", "3️⃣")
    )

    val vocabulary: List<LanguageVocabItem> = listOf(
        LanguageVocabItem("en_v1", "en", VocabCategory.ANIMALS, "Cat", "Chat / قِطّ", "The cat naps on the rug.", "🐱"),
        LanguageVocabItem("en_v2", "en", VocabCategory.ANIMALS, "Elephant", "Éléphant / فِيل", "The elephant has a long trunk.", "🐘"),
        LanguageVocabItem("en_v3", "en", VocabCategory.ANIMALS, "Butterfly", "Papillon / فَرَاشَة", "The butterfly lands on a flower.", "🦋"),
        LanguageVocabItem("en_v4", "en", VocabCategory.COLORS, "Blue", "Bleu / أَزْرَق", "The ocean is blue.", "🔵"),
        LanguageVocabItem("en_v5", "en", VocabCategory.COLORS, "Green", "Vert / أَخْضَر", "The leaf is green.", "🟢"),
        LanguageVocabItem("en_v6", "en", VocabCategory.COLORS, "Yellow", "Jaune / أَصْفَر", "The banana is yellow.", "🟡"),
        LanguageVocabItem("en_v7", "en", VocabCategory.NUMBERS, "One, Two, Three", "1, 2, 3", "Count three stars.", "3️⃣"),
        LanguageVocabItem("en_v8", "en", VocabCategory.NUMBERS, "Ten", "10 / عَشَرَة", "We have ten fingers.", "🔟"),
        LanguageVocabItem("en_v9", "en", VocabCategory.FAMILY, "Mother & Father", "Maman et Papa", "My mother and father love me.", "👨‍👩‍👧"),
        LanguageVocabItem("en_v10", "en", VocabCategory.FAMILY, "Sister & Brother", "Sœur et Frère", "We play games together.", "👧"),
        LanguageVocabItem("en_v11", "en", VocabCategory.SCHOOL, "Book", "Livre / كِتَاب", "Read a story book.", "📘"),
        LanguageVocabItem("en_v12", "en", VocabCategory.SCHOOL, "Pencil", "Crayon / قَلَم", "Write neatly with a pencil.", "✏️"),
        LanguageVocabItem("en_v13", "en", VocabCategory.SCHOOL, "Backpack", "Cartable / حَقِيبَة", "Pack your backpack for school.", "🎒"),
        LanguageVocabItem("en_v14", "en", VocabCategory.FOOD, "Apple", "Pomme / تُفَّاحَة", "An apple is a healthy snack.", "🍎"),
        LanguageVocabItem("en_v15", "en", VocabCategory.FOOD, "Bread", "Pain / خُبْز", "Warm bread tastes great.", "🍞"),
        LanguageVocabItem("en_v16", "en", VocabCategory.NATURE, "Tree", "Arbre / شَجَرَة", "Birds build nests in the tree.", "🌳"),
        LanguageVocabItem("en_v17", "en", VocabCategory.NATURE, "Rain", "Pluie / مَطَر", "Rain helps flowers grow.", "🌧️"),
        LanguageVocabItem("en_v18", "en", VocabCategory.EVERYDAY, "Clock", "Horloge / سَاعَة", "The clock tells the time.", "⏰"),
        LanguageVocabItem("en_v19", "en", VocabCategory.EVERYDAY, "Chair", "Chaise / كُرْسِيّ", "Sit comfortably on the chair.", "🪑")
    )

    val stories: List<Story> = listOf(
        Story(
            id = "en_story_1", languageCode = "en", theme = StoryTheme.GOOD_MANNERS, lengthLabel = "Short Story",
            title = "Benny Bear's Thank You", coverEmoji = "🐻",
            pages = listOf(
                StoryPage(1, "🐻", "Benny Bear baked sweet honey muffins for his woodland neighbors."),
                StoryPage(2, "🦊", "Fox helped carry the tray, and Rabbit set out colorful cups."),
                StoryPage(3, "🍯", "Benny smiled warmly and said, 'Thank you, friends!' Sharing made the picnic twice as sweet.")
            ),
            moral = "Saying thank you and working together brings everyone closer.",
            questions = listOf(
                ComprehensionQuestion("en_s1_1", QuestionType.MULTIPLE_CHOICE, "What did Benny Bear bake ?", listOf("Honey muffins", "Pizza", "Soup"), 0, "Benny baked sweet honey muffins."),
                ComprehensionQuestion("en_s1_2", QuestionType.TRUE_FALSE, "True or False: Fox and Rabbit helped Benny.", listOf("True", "False"), 0, "Yes, Fox carried the tray and Rabbit set out cups.")
            )
        ),
        Story(
            id = "en_story_2", languageCode = "en", theme = StoryTheme.ENVIRONMENT, lengthLabel = "Medium Story",
            title = "The Little Creek Cleanup", coverEmoji = "🦆",
            pages = listOf(
                StoryPage(1, "🦆", "Mia noticed plastic bottles floating near the duck pond."),
                StoryPage(2, "🧤", "She and her dad put on gloves and picked up every bottle safely."),
                StoryPage(3, "🌿", "The ducks splashed happily in the sparkling clean water.")
            ),
            moral = "Small acts of care keep nature clean for every creature.",
            questions = listOf(
                ComprehensionQuestion("en_s2_1", QuestionType.CHARACTER_EVENT, "Who helped Mia clean the pond ?", listOf("Her dad", "A tiger", "No one"), 0, "Mia and her dad picked up the bottles together.")
            )
        )
    )

    private fun enText(
        idx: Int, level: DifficultyLevel, label: String, title: String, emoji: String,
        sentences: List<String>, vocab: List<Pair<String, String>>,
        q1: String, opts1: List<String>, ans1: Int, exp1: String,
        q2: String, tfAns: Int, exp2: String
    ) = ReadingText(
        id = "en_read_$idx", languageCode = "en", level = level, levelLabel = label,
        title = title, themeEmoji = emoji, sentences = sentences, vocabularyNotes = vocab,
        questions = listOf(
            ComprehensionQuestion("en_r${idx}_1", QuestionType.MULTIPLE_CHOICE, q1, opts1, ans1, exp1),
            ComprehensionQuestion("en_r${idx}_2", QuestionType.TRUE_FALSE, q2, listOf("True", "False"), tfAns, exp2)
        )
    )

    val readingTexts: List<ReadingText> = listOf(
        enText(1, DifficultyLevel.EASY, "Level 1 · Very Short", "Sam's Red Hat", "🧢",
            listOf("Sam has a red hat.", "He wears it in the sun.", "Sam likes his hat."),
            listOf("hat" to "cap worn on head", "sun" to "bright star in sky"),
            "What color is Sam's hat?", listOf("Red", "Green", "Pink"), 0, "The text says Sam has a red hat.",
            "True or False: Sam wears his hat in the sun.", 0, "Yes, he wears it in the sun."),
        enText(2, DifficultyLevel.EASY, "Level 1 · Very Short", "A Big Bug", "🐞",
            listOf("Look at the red bug.", "It sits on a green leaf.", "The bug can fly away."),
            listOf("bug" to "small insect", "leaf" to "green part of a plant"),
            "Where does the bug sit?", listOf("On a green leaf", "In a shoe", "On a car"), 0, "It sits on a green leaf.",
            "True or False: The bug cannot fly.", 1, "The text says the bug can fly away."),
        enText(3, DifficultyLevel.EASY, "Level 1 · Very Short", "The Happy Frog", "🐸",
            listOf("A green frog sits by the pond.", "Splash! It jumps into the water.", "The frog swims fast."),
            listOf("pond" to "small pool of water", "swims" to "moves in water"),
            "Where does the frog jump?", listOf("Into the water", "Onto a bus", "Into a bed"), 0, "It jumps into the water.",
            "True or False: The frog is green.", 0, "Yes, it is a green frog."),
        enText(4, DifficultyLevel.EASY, "Level 1 · Very Short", "Hot Milk", "🥛",
            listOf("Mom pours warm milk in a cup.", "Tom eats a soft muffin.", "It is a cozy morning."),
            listOf("warm" to "nicely heated", "cozy" to "comfortable"),
            "What is in the cup?", listOf("Warm milk", "Cold soup", "Sand"), 0, "Mom pours warm milk in a cup.",
            "True or False: Tom eats a muffin.", 0, "Yes, Tom eats a soft muffin."),
        enText(5, DifficultyLevel.EASY, "Level 2 · Short Paragraphs", "The Kite in the Sky", "🪁",
            listOf("Amy takes her kite to the grassy hill.", "The wind blows gently and lifts the kite up.", "It dances high beside the white clouds."),
            listOf("wind" to "moving air", "lifts" to "raises up"),
            "What lifts the kite into the sky?", listOf("The wind", "The rain", "A bicycle"), 0, "The wind blows and lifts the kite.",
            "True or False: Amy flies her kite in a library.", 1, "No, she goes to the grassy hill."),
        enText(6, DifficultyLevel.EASY, "Level 2 · Short Paragraphs", "Planting a Seed", "🌱",
            listOf("Leo digs a tiny hole in the soft soil.", "He drops a bean seed inside and covers it.", "With water and sunlight, a green sprout pops out."),
            listOf("soil" to "dirt for plants", "sprout" to "baby plant"),
            "What does Leo plant?", listOf("A bean seed", "A stone", "A button"), 0, "Leo drops a bean seed into the soil.",
            "True or False: A sprout needs water and sunlight.", 0, "Yes, water and sunlight help it grow."),
        enText(7, DifficultyLevel.EASY, "Level 2 · Short Paragraphs", "Busy Ants", "🐜",
            listOf("Little ants walk in a neat line across the path.", "Each ant carries a crumb of food back home.", "Working together helps the whole colony."),
            listOf("crumb" to "tiny piece of food", "colony" to "ant family group"),
            "How do the ants walk?", listOf("In a neat line", "Flying in the sky", "Swimming"), 0, "They walk in a neat line across the path.",
            "True or False: Each ant carries a crumb.", 0, "Yes, they carry food back home."),
        enText(8, DifficultyLevel.EASY, "Level 2 · Short Paragraphs", "Rainy Day Boots", "🥾",
            listOf("Raindrops tap softly on the window glass.", "Omar puts on his bright yellow rain boots.", "He laughs as he steps into a shallow puddle."),
            listOf("puddle" to "small pool of rainwater", "shallow" to "not deep"),
            "What color are Omar's boots?", listOf("Yellow", "Purple", "Black"), 0, "Omar puts on bright yellow rain boots.",
            "True or False: Omar looks angry about the rain.", 1, "No, Omar laughs happily."),
        enText(9, DifficultyLevel.MEDIUM, "Level 3 · Intermediate", "The Friendly Baker", "🥐",
            listOf("Every morning at six, Mr. Karim turns on the bakery oven.", "Soon, the street fills with the sweet smell of fresh bread.", "Children wave to him on their way to school."),
            listOf("oven" to "warm baking appliance", "fresh" to "newly made"),
            "What happens when Mr. Karim bakes?", listOf("The street smells like fresh bread", "It starts snowing", "Everyone falls asleep"), 0, "The street fills with the smell of fresh bread.",
            "True or False: Children wave to Mr. Karim on their way to school.", 0, "Yes, they wave warmly to him."),
        enText(10, DifficultyLevel.MEDIUM, "Level 3 · Intermediate", "How Owls See at Night", "🦉",
            listOf("Owls are awake when most other birds are sleeping.", "Their large eyes gather faint moonlight to spot mice in the grass.", "Soft feathers also help owls glide quietly through the trees."),
            listOf("faint" to "dim or soft", "glide" to "fly smoothly"),
            "Why do owls have soft feathers?", listOf("To glide quietly", "To swim underwater", "To dig tunnels"), 0, "Soft feathers let owls fly almost silently.",
            "True or False: Owls sleep all night long.", 1, "Owls are awake at night."),
        enText(11, DifficultyLevel.MEDIUM, "Level 3 · Intermediate", "Sharing the Swing", "🛝",
            listOf("At recess, two friends wanted to use the only empty swing.", "Instead of arguing, Maya pushed Noah while counting to twenty.", "Then they switched places so both had a joyful turn."),
            listOf("recess" to "school break time", "switched" to "traded turns"),
            "How did Maya and Noah solve the problem?", listOf("By taking turns and counting", "By walking away", "By shouting"), 0, "They took turns so both could enjoy the swing.",
            "True or False: Taking turns made both friends happy.", 0, "Yes, both had a joyful turn."),
        enText(12, DifficultyLevel.MEDIUM, "Level 3 · Intermediate", "Why We Brush Our Teeth", "🪥",
            listOf("Tiny bits of food stay on teeth after meals.", "Brushing gently for two minutes removes sugar and keeps enamel strong.", "A bright smile starts with morning and bedtime care."),
            listOf("enamel" to "hard outer layer of teeth", "gently" to "softly and carefully"),
            "How long should we brush our teeth?", listOf("Two minutes", "Two seconds", "One hour"), 0, "Brushing gently for two minutes keeps teeth clean.",
            "True or False: We should brush only once a month.", 1, "Morning and bedtime brushing keeps teeth healthy."),
        enText(13, DifficultyLevel.HARD, "Level 4 · Longer Texts", "The Honeybee Dance", "🐝",
            listOf("When a scout bee finds a meadow full of flowers, she flies back to the hive.", "Inside, she performs a clever figure-eight waggle dance for the other bees.", "The angle and speed of her dance tell her sisters exactly which way to fly for nectar."),
            listOf("scout" to "explorer", "nectar" to "sweet liquid in flowers"),
            "Why does the scout bee dance inside the hive?", listOf("To show where the flowers are", "Because she is cold", "To chase birds away"), 0, "Her dance shares the direction and distance to flowers.",
            "True or False: Bees can communicate using movement.", 0, "Yes, the waggle dance shares directions."),
        enText(14, DifficultyLevel.HARD, "Level 4 · Longer Texts", "Building a Paper Bridge", "🌉",
            listOf("In science class, students tried to make one sheet of paper hold toy blocks.", "Flat paper bent immediately when a single block sat in the middle.", "Then Lina folded the paper like a zigzag accordion, and it held ten blocks easily!"),
            listOf("folded" to "creased cleanly", "accordion" to "pleated zigzag shape"),
            "How did Lina make the paper bridge stronger?", listOf("She folded it into a zigzag", "She tore it into pieces", "She soaked it in water"), 0, "Zigzag folds distribute weight and make paper much stronger.",
            "True or False: Flat paper held ten blocks.", 1, "Flat paper bent right away; folded paper held ten."),
        enText(15, DifficultyLevel.HARD, "Level 4 · Longer Texts", "The Journey of Mail", "📬",
            listOf("When you drop a letter in a mailbox, its adventure begins right away.", "Sorting machines read the postal code and group letters heading to the same town.", "Soon a carrier delivers the envelope straight to your friend's door."),
            listOf("postal code" to "town address number", "carrier" to "person delivering mail"),
            "What helps sorting machines group letters?", listOf("The postal code", "The envelope color", "The weather"), 0, "Machines read the postal code to route mail quickly.",
            "True or False: Mail carriers deliver envelopes to doors.", 0, "Yes, they deliver mail straight to people's homes."),
        enText(16, DifficultyLevel.HARD, "Level 4 · Longer Texts", "Stars in the Night Sky", "🌌",
            listOf("Even though stars look like tiny pinpricks, they are actually giant glowing balls of gas.", "Our Sun is a star too, and it looks huge only because it is much closer to Earth.", "Looking up at the night sky reminds us how vast and wonderful our universe is."),
            listOf("glowing" to "shining with light", "vast" to "very huge"),
            "Why does the Sun look bigger than other stars?", listOf("Because it is much closer to Earth", "Because it is made of ice", "Because it is square"), 0, "The Sun is our closest star, so it looks large and bright.",
            "True or False: The Sun is actually a star.", 0, "Yes, the Sun is a star.")
    )
}
