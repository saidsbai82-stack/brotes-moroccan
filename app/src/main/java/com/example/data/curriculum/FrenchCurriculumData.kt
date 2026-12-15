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

object FrenchCurriculumData {
    private val vowels = setOf('A', 'E', 'I', 'O', 'U', 'Y')

    val alphabet: List<LanguageAlphabetLetter> = listOf(
        LanguageAlphabetLetter("A", "a", "A (ah)", "/a/", "A, comme Arbre", true, "Arbre", "🌳", "Tree"),
        LanguageAlphabetLetter("B", "b", "Bé", "/b/", "B, comme Ballon", false, "Ballon", "🎈", "Balloon"),
        LanguageAlphabetLetter("C", "c", "Cé", "/k/ ou /s/", "C, comme Chat", false, "Chat", "🐱", "Cat"),
        LanguageAlphabetLetter("D", "d", "Dé", "/d/", "D, comme Dauphin", false, "Dauphin", "🐬", "Dolphin"),
        LanguageAlphabetLetter("E", "e", "E (euh)", "/ə/", "E, comme Étoile", true, "Étoile", "⭐", "Star", "Accents: é, è, ê, ë"),
        LanguageAlphabetLetter("F", "f", "Effe", "/f/", "F, comme Fleur", false, "Fleur", "🌸", "Flower"),
        LanguageAlphabetLetter("G", "g", "Gé", "/g/ ou /ʒ/", "G, comme Girafe", false, "Girafe", "🦒", "Giraffe"),
        LanguageAlphabetLetter("H", "h", "Hache", "silencieux", "H, comme Hibou", false, "Hibou", "🦉", "Owl", "H is usually silent in French"),
        LanguageAlphabetLetter("I", "i", "I (ee)", "/i/", "I, comme Île", true, "Île", "🏝️", "Island"),
        LanguageAlphabetLetter("J", "j", "Ji", "/ʒ/", "J, comme Jardin", false, "Jardin", "🌻", "Garden"),
        LanguageAlphabetLetter("K", "k", "Ka", "/k/", "K, comme Kangourou", false, "Kangourou", "🦘", "Kangaroo"),
        LanguageAlphabetLetter("L", "l", "Elle", "/l/", "L, comme Lune", false, "Lune", "🌙", "Moon"),
        LanguageAlphabetLetter("M", "m", "Emme", "/m/", "M, comme Maison", false, "Maison", "🏠", "House"),
        LanguageAlphabetLetter("N", "n", "Enne", "/n/", "N, comme Nuage", false, "Nuage", "☁️", "Cloud"),
        LanguageAlphabetLetter("O", "o", "O", "/o/", "O, comme Orange", true, "Orange", "🍊", "Orange"),
        LanguageAlphabetLetter("P", "p", "Pé", "/p/", "P, comme Pomme", false, "Pomme", "🍎", "Apple"),
        LanguageAlphabetLetter("Q", "q", "Qu", "/k/", "Q, comme Quatre", false, "Quatre", "4️⃣", "Four"),
        LanguageAlphabetLetter("R", "r", "Erre", "/ʁ/", "R, comme Renard", false, "Renard", "🦊", "Fox"),
        LanguageAlphabetLetter("S", "s", "Esse", "/s/", "S, comme Soleil", false, "Soleil", "☀️", "Sun"),
        LanguageAlphabetLetter("T", "t", "Té", "/t/", "T, comme Tortue", false, "Tortue", "🐢", "Turtle"),
        LanguageAlphabetLetter("U", "u", "U (oo)", "/y/", "U, comme Usine", true, "Usine", "🏭", "Factory"),
        LanguageAlphabetLetter("V", "v", "Vé", "/v/", "V, comme Vélo", false, "Vélo", "🚲", "Bicycle"),
        LanguageAlphabetLetter("W", "w", "Double vé", "/w/ ou /v/", "W, comme Wagon", false, "Wagon", "🚃", "Train car"),
        LanguageAlphabetLetter("X", "x", "Ixe", "/ks/", "X, comme Xylophone", false, "Xylophone", "🎶", "Xylophone"),
        LanguageAlphabetLetter("Y", "y", "I grec", "/i/", "Y, comme Yaourt", true, "Yaourt", "🥛", "Yogurt"),
        LanguageAlphabetLetter("Z", "z", "Zède", "/z/", "Z, comme Zèbre", false, "Zèbre", "🦓", "Zebra")
    )

    val syllables: List<SyllablePattern> = listOf(
        SyllablePattern("ba - be - bi - bo - bu", "b + voyelle", "Bateau", "Boat", "⛵"),
        SyllablePattern("ma - me - mi - mo - mu", "m + voyelle", "Maman", "Mom", "👩"),
        SyllablePattern("la - le - li - lo - lu", "l + voyelle", "Livre", "Book", "📖"),
        SyllablePattern("pa - pe - pi - po - pu", "p + voyelle", "Papa", "Dad", "👨"),
        SyllablePattern("sa - se - si - so - su", "s + voyelle", "Soleil", "Sun", "☀️"),
        SyllablePattern("ch (chat)", "son 'sh'", "Chien", "Dog", "🐶"),
        SyllablePattern("ou (loup)", "son 'oo'", "Ours", "Bear", "🐻"),
        SyllablePattern("on (ballon)", "nasal 'on'", "Mouton", "Sheep", "🐑"),
        SyllablePattern("eau (cadeau)", "son 'o'", "Oiseau", "Bird", "🐦")
    )

    val vocabulary: List<LanguageVocabItem> = listOf(
        // Animals
        LanguageVocabItem("fr_v1", "fr", VocabCategory.ANIMALS, "Le chat", "The cat", "Le chat dort au soleil.", "🐱"),
        LanguageVocabItem("fr_v2", "fr", VocabCategory.ANIMALS, "Le chien", "The dog", "Le chien court dans le parc.", "🐶"),
        LanguageVocabItem("fr_v3", "fr", VocabCategory.ANIMALS, "Le lapin", "The rabbit", "Le lapin mange une carotte.", "🐰"),
        LanguageVocabItem("fr_v4", "fr", VocabCategory.ANIMALS, "L'oiseau", "The bird", "L'oiseau chante dans l'arbre.", "🐦"),
        // Colors
        LanguageVocabItem("fr_v5", "fr", VocabCategory.COLORS, "Rouge", "Red", "La pomme est rouge.", "🔴"),
        LanguageVocabItem("fr_v6", "fr", VocabCategory.COLORS, "Bleu", "Blue", "Le ciel est bleu.", "🔵"),
        LanguageVocabItem("fr_v7", "fr", VocabCategory.COLORS, "Vert", "Green", "L'herbe est verte.", "🟢"),
        LanguageVocabItem("fr_v8", "fr", VocabCategory.COLORS, "Jaune", "Yellow", "Le soleil est jaune.", "🟡"),
        // Numbers
        LanguageVocabItem("fr_v9", "fr", VocabCategory.NUMBERS, "Un, Deux, Trois", "One, Two, Three", "J'ai trois livres.", "3️⃣"),
        LanguageVocabItem("fr_v10", "fr", VocabCategory.NUMBERS, "Quatre, Cinq", "Four, Five", "Il y a cinq étoiles.", "5️⃣"),
        LanguageVocabItem("fr_v11", "fr", VocabCategory.NUMBERS, "Dix", "Ten", "J'ai dix doigts.", "🔟"),
        // Family
        LanguageVocabItem("fr_v12", "fr", VocabCategory.FAMILY, "Maman", "Mom", "Maman prépare le dîner.", "👩"),
        LanguageVocabItem("fr_v13", "fr", VocabCategory.FAMILY, "Papa", "Dad", "Papa lit une histoire.", "👨"),
        LanguageVocabItem("fr_v14", "fr", VocabCategory.FAMILY, "Ma sœur / Mon frère", "My sister / brother", "Je joue avec mon frère.", "👧"),
        // School
        LanguageVocabItem("fr_v15", "fr", VocabCategory.SCHOOL, "Le livre", "The book", "J'ouvre mon livre.", "📘"),
        LanguageVocabItem("fr_v16", "fr", VocabCategory.SCHOOL, "Le crayon", "The pencil", "Je dessine avec un crayon.", "✏️"),
        LanguageVocabItem("fr_v17", "fr", VocabCategory.SCHOOL, "Le cartable", "The schoolbag", "Mon cartable est prêt.", "🎒"),
        // Food
        LanguageVocabItem("fr_v18", "fr", VocabCategory.FOOD, "La pomme", "The apple", "Je mange une pomme sucrée.", "🍎"),
        LanguageVocabItem("fr_v19", "fr", VocabCategory.FOOD, "Le pain", "The bread", "Le pain est tout chaud.", "🥖"),
        LanguageVocabItem("fr_v20", "fr", VocabCategory.FOOD, "Le lait", "The milk", "Je bois du lait le matin.", "🥛"),
        // Nature
        LanguageVocabItem("fr_v21", "fr", VocabCategory.NATURE, "L'arbre", "The tree", "L'arbre a de grandes feuilles.", "🌳"),
        LanguageVocabItem("fr_v22", "fr", VocabCategory.NATURE, "La fleur", "The flower", "Cette fleur sent bon.", "🌸"),
        LanguageVocabItem("fr_v23", "fr", VocabCategory.NATURE, "La pluie", "The rain", "La pluie arrose le jardin.", "🌧️"),
        // Everyday
        LanguageVocabItem("fr_v24", "fr", VocabCategory.EVERYDAY, "La table", "The table", "Le vase est sur la table.", "🪑"),
        LanguageVocabItem("fr_v25", "fr", VocabCategory.EVERYDAY, "La porte", "The door", "Ouvre la porte, s'il te plaît.", "🚪"),
        LanguageVocabItem("fr_v26", "fr", VocabCategory.EVERYDAY, "La clé", "The key", "Voici la petite clé.", "🔑")
    )

    val stories: List<Story> = listOf(
        Story(
            id = "fr_story_1", languageCode = "fr", theme = StoryTheme.FRIENDSHIP, lengthLabel = "Histoire courte",
            title = "Le Petit Nuage Curieux", coverEmoji = "☁️",
            pages = listOf(
                StoryPage(1, "☁️", "Petit Nuage voyage dans le grand ciel bleu avec son amie Hirondelle."),
                StoryPage(2, "🌻", "En bas, ils voient un jardin tout sec qui attend de l'eau fraîche."),
                StoryPage(3, "🌧️", "Petit Nuage donne une douce pluie. Les fleurs sourient et disent merci !")
            ),
            moral = "Aider les autres apporte toujours de la joie.",
            questions = listOf(
                ComprehensionQuestion("fr_s1_1", QuestionType.MULTIPLE_CHOICE, "Qui est l'amie de Petit Nuage ?", listOf("Hirondelle", "Le lion", "Le train"), 0, "Hirondelle voyage avec Petit Nuage."),
                ComprehensionQuestion("fr_s1_2", QuestionType.TRUE_FALSE, "Vrai ou faux : Le jardin était sec avant la pluie.", listOf("Vrai", "Faux"), 0, "Oui, le jardin attendait de l'eau fraîche.")
            )
        ),
        Story(
            id = "fr_story_2", languageCode = "fr", theme = StoryTheme.ANIMALS, lengthLabel = "Histoire moyenne",
            title = "Léo le Petit Hérisson", coverEmoji = "🦔",
            pages = listOf(
                StoryPage(1, "🦔", "Léo le hérisson cherche des pommes rouges sous les arbres de la forêt."),
                StoryPage(2, "🐿️", "Il rencontre Mimi l'écureuil qui a perdu ses noisettes dans l'herbe."),
                StoryPage(3, "🍎", "Ensemble, ils trouvent les noisettes et partagent une grande pomme sucrée.")
            ),
            moral = "L'entraide rend chaque promenade plus belle.",
            questions = listOf(
                ComprehensionQuestion("fr_s2_1", QuestionType.CHARACTER_EVENT, "Qu'a perdu Mimi l'écureuil ?", listOf("Ses noisettes", "Son chapeau", "Sa montre"), 0, "Mimi avait perdu ses noisettes dans l'herbe."),
                ComprehensionQuestion("fr_s2_2", QuestionType.MULTIPLE_CHOICE, "Que partagent-ils à la fin ?", listOf("Une pomme sucrée", "Une glace", "Un gâteau"), 0, "Ils partagent ensemble une grande pomme sucrée.")
            )
        )
    )

    private fun frText(
        idx: Int, level: DifficultyLevel, label: String, title: String, emoji: String,
        sentences: List<String>, vocab: List<Pair<String, String>>,
        q1: String, opts1: List<String>, ans1: Int, exp1: String,
        q2: String, tfAns: Int, exp2: String
    ) = ReadingText(
        id = "fr_read_$idx", languageCode = "fr", level = level, levelLabel = label,
        title = title, themeEmoji = emoji, sentences = sentences, vocabularyNotes = vocab,
        questions = listOf(
            ComprehensionQuestion("fr_r${idx}_1", QuestionType.MULTIPLE_CHOICE, q1, opts1, ans1, exp1),
            ComprehensionQuestion("fr_r${idx}_2", QuestionType.TRUE_FALSE, q2, listOf("Vrai", "Faux"), tfAns, exp2)
        )
    )

    val readingTexts: List<ReadingText> = listOf(
        frText(1, DifficultyLevel.EASY, "Niveau 1 · Très court", "Le chat gris", "🐱",
            listOf("Voici un petit chat gris.", "Il aime boire du lait frais.", "Il dort sur le tapis doux."),
            listOf("chat" to "cat", "lait" to "milk"),
            "De quelle couleur est le chat ?", listOf("Gris", "Noir", "Vert"), 0, "Le texte dit : un petit chat gris.",
            "Vrai ou faux : Le chat dort sur le tapis.", 0, "Oui, il dort sur le tapis doux."),
        frText(2, DifficultyLevel.EASY, "Niveau 1 · Très court", "Ma pomme", "🍎",
            listOf("J'ai une belle pomme rouge.", "Elle est dans mon panier.", "Je la partage avec mon ami."),
            listOf("panier" to "basket", "partage" to "share"),
            "Où est la pomme ?", listOf("Dans mon panier", "Sous la table", "Dans le jardin"), 0, "Elle est dans mon panier.",
            "Vrai ou faux : La pomme est bleue.", 1, "Non, la pomme est rouge."),
        frText(3, DifficultyLevel.EASY, "Niveau 1 · Très court", "Le soleil brille", "☀️",
            listOf("Le matin, le soleil brille.", "Les oiseaux chantent dans le jardin.", "Il fait très beau aujourd'hui."),
            listOf("soleil" to "sun", "oiseaux" to "birds"),
            "Qui chante dans le jardin ?", listOf("Les oiseaux", "Les poissons", "Les voitures"), 0, "Les oiseaux chantent dans le jardin.",
            "Vrai ou faux : Il fait beau aujourd'hui.", 0, "Oui, il fait très beau aujourd'hui."),
        frText(4, DifficultyLevel.EASY, "Niveau 1 · Très court", "Mon vélo bleu", "🚲",
            listOf("Léo a un vélo bleu.", "Il porte toujours son casque.", "Il roule prudemment dans le parc."),
            listOf("vélo" to "bicycle", "casque" to "helmet"),
            "Que porte Léo sur sa tête ?", listOf("Son casque", "Une couronne", "Un parapluie"), 0, "Léo porte toujours son casque pour sa sécurité.",
            "Vrai ou faux : Léo roule dans le parc.", 0, "Oui, il roule prudemment dans le parc."),
        frText(5, DifficultyLevel.EASY, "Niveau 2 · Paragraphes", "À l'école", "🎒",
            listOf("Nina arrive à l'école avec son cartable.", "Elle dit bonjour à sa maîtresse.", "Aujourd'hui, la classe dessine des fleurs colorées."),
            listOf("maîtresse" to "teacher", "dessine" to "draws"),
            "Que dessine la classe aujourd'hui ?", listOf("Des fleurs colorées", "Des maisons", "Des bateaux"), 0, "La classe dessine des fleurs colorées.",
            "Vrai ou faux : Nina oublie de dire bonjour.", 1, "Nina est polie : elle dit bonjour à sa maîtresse."),
        frText(6, DifficultyLevel.EASY, "Niveau 2 · Paragraphes", "Le goûter", "🍓",
            listOf("À quatre heures, c'est l'heure du goûter.", "Sami prépare une tartine et des fraises.", "Il boit aussi un grand verre d'eau."),
            listOf("goûter" to "afternoon snack", "fraises" to "strawberries"),
            "À quelle heure est le goûter ?", listOf("À quatre heures", "À minuit", "À six heures du matin"), 0, "C'est à quatre heures.",
            "Vrai ou faux : Sami mange des fraises.", 0, "Oui, il prépare une tartine et des fraises."),
        frText(7, DifficultyLevel.EASY, "Niveau 2 · Paragraphes", "La pluie douce", "🌧️",
            listOf("De petites gouttes tombent du ciel.", "Sara ouvre son parapluie jaune.", "Les plantes du balcon sont très contentes."),
            listOf("gouttes" to "drops", "parapluie" to "umbrella"),
            "De quelle couleur est le parapluie ?", listOf("Jaune", "Noir", "Violet"), 0, "Sara ouvre son parapluie jaune.",
            "Vrai ou faux : Les plantes aiment la pluie.", 0, "Oui, les plantes sont très contentes."),
        frText(8, DifficultyLevel.EASY, "Niveau 2 · Paragraphes", "Le petit poisson", "🐟",
            listOf("Dans l'eau claire nage un poisson doré.", "Il tourne autour d'un joli coquillage.", "Puis il retrouve tous ses amis sous une algue."),
            listOf("coquillage" to "seashell", "algue" to "seaweed"),
            "Où nage le poisson doré ?", listOf("Dans l'eau claire", "Dans le désert", "Sur la route"), 0, "Il nage dans l'eau claire.",
            "Vrai ou faux : Le poisson est tout seul pour toujours.", 1, "Il retrouve tous ses amis sous une algue."),
        frText(9, DifficultyLevel.MEDIUM, "Niveau 3 · Intermédiaire", "La boulangerie du matin", "🥖",
            listOf("Chaque matin, une odeur chaude sort de la boulangerie.", "Le boulanger prépare des pains dorés et des croissants.", "Adam achète une baguette pour le petit déjeuner de sa famille."),
            listOf("boulangerie" to "bakery", "odeur" to "smell"),
            "Que prépare le boulanger ?", listOf("Des pains et des croissants", "Des chaussures", "Des jouets"), 0, "Il prépare des pains dorés et des croissants.",
            "Vrai ou faux : Adam achète une baguette pour sa famille.", 0, "Oui, pour le petit déjeuner de sa famille."),
        frText(10, DifficultyLevel.MEDIUM, "Niveau 3 · Intermédiaire", "Les quatre saisons", "🍂",
            listOf("En hiver, la neige couvre les montagnes.", "Au printemps, les arbres portent des fleurs roses.", "En été, le soleil réchauffe la plage, et en automne les feuilles tombent doucement."),
            listOf("printemps" to "spring", "feuilles" to "leaves"),
            "Quand les fleurs apparaissent-elles sur les arbres ?", listOf("Au printemps", "En hiver", "La nuit"), 0, "Au printemps, les arbres portent des fleurs roses.",
            "Vrai ou faux : En automne, les feuilles tombent.", 0, "Oui, en automne les feuilles tombent doucement."),
        frText(11, DifficultyLevel.MEDIUM, "Niveau 3 · Intermédiaire", "Visite au musée", "🏛️",
            listOf("La classe visite un musée d'histoire naturelle.", "Les enfants observent un grand squelette de dinosaure.", "Ils posent beaucoup de questions intéressantes au guide."),
            listOf("musée" to "museum", "observent" to "observe"),
            "Que regardent les enfants au musée ?", listOf("Un squelette de dinosaure", "Un match de football", "Une cuisine"), 0, "Ils observent un grand squelette de dinosaure.",
            "Vrai ou faux : Les enfants posent des questions au guide.", 0, "Oui, ils sont curieux et posent des questions."),
        frText(12, DifficultyLevel.MEDIUM, "Niveau 3 · Intermédiaire", "Le potager de grand-père", "🥕",
            listOf("Grand-père cultive des carottes et des tomates dans son potager.", "Chaque samedi, Lina l'aide à arroser la terre.", "En récoltant les légumes, ils sont fiers de leur travail."),
            listOf("potager" to "vegetable garden", "arroser" to "to water"),
            "Qui aide grand-père chaque samedi ?", listOf("Lina", "Le voisin", "Le facteur"), 0, "Lina aide son grand-père à arroser la terre.",
            "Vrai ou faux : Grand-père cultive des carottes et des tomates.", 0, "Oui, ce sont les légumes de son potager."),
        frText(13, DifficultyLevel.HARD, "Niveau 4 · Textes longs", "Protéger la forêt", "🌲",
            listOf("La forêt est la maison de nombreux animaux comme le cerf et l'écureuil.", "Les promeneurs doivent garder les sentiers propres et ne jamais laisser de déchets.", "Planter de jeunes arbres aide la planète à mieux respirer."),
            listOf("sentiers" to "trails", "déchets" to "trash"),
            "Pourquoi faut-il garder la forêt propre ?", listOf("Pour protéger la maison des animaux", "Pour faire du bruit", "Pour couper les arbres"), 0, "La forêt abrite beaucoup d'animaux qui ont besoin d'un milieu sain.",
            "Vrai ou faux : Planter des arbres aide la planète.", 0, "Oui, les arbres aident la planète à respirer."),
        frText(14, DifficultyLevel.HARD, "Niveau 4 · Textes longs", "Le voyage du facteur", "✉️",
            listOf("Très tôt, le facteur trie les lettres et les colis colorés.", "Il parcourt le village à vélo, même quand le vent souffle.", "Les habitants sont toujours ravis de recevoir des nouvelles de leurs proches."),
            listOf("trie" to "sorts", "colis" to "parcels"),
            "Comment le facteur parcourt-il le village ?", listOf("À vélo", "En avion", "À cheval"), 0, "Il parcourt le village à vélo.",
            "Vrai ou faux : Le facteur dort toute la matinée.", 1, "Non, il commence très tôt le matin."),
        frText(15, DifficultyLevel.HARD, "Niveau 4 · Textes longs", "L'atelier de musique", "🎵",
            listOf("Dans la salle de musique, chacun essaie un instrument différent.", "Maya frappe doucement sur le tambour tandis que Noah joue du piano.", "Ensemble, ils créent une mélodie joyeuse que toute l'école applaudit."),
            listOf("instrument" to "instrument", "mélodie" to "melody"),
            "De quel instrument joue Noah ?", listOf("Du piano", "De la flûte", "Du violon"), 0, "Noah joue du piano pendant que Maya joue du tambour.",
            "Vrai ou faux : Toute l'école applaudit leur mélodie.", 0, "Oui, ils ont créé une mélodie joyeuse."),
        frText(16, DifficultyLevel.HARD, "Niveau 4 · Textes longs", "Observer les étoiles", "🔭",
            listOf("Par une nuit claire, Youssef installe un petit télescope sur la terrasse.", "Il découvre la lune brillante et des milliers d'étoiles lointaines.", "Son père lui explique que la lumière des étoiles voyage très longtemps avant d'arriver jusqu'à nous."),
            listOf("télescope" to "telescope", "lointaines" to "distant"),
            "Avec quoi Youssef observe-t-il le ciel ?", listOf("Un télescope", "Une loupe", "Des lunettes de soleil"), 0, "Il utilise un petit télescope sur la terrasse.",
            "Vrai ou faux : Youssef observe le ciel pendant une nuit claire.", 0, "Oui, les étoiles sont visibles par une nuit claire.")
    )
}
