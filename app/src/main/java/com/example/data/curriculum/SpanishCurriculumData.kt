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

object SpanishCurriculumData {
    val alphabet: List<LanguageAlphabetLetter> = listOf(
        LanguageAlphabetLetter("A", "a", "A", "/a/", "A, como Árbol", true, "Árbol", "🌳", "Tree", "Accented: Á / á"),
        LanguageAlphabetLetter("B", "b", "Be", "/b/", "B, como Ballena", false, "Ballena", "🐋", "Whale"),
        LanguageAlphabetLetter("C", "c", "Ce", "/k/ o /s/", "C, como Casa", false, "Casa", "🏠", "House"),
        LanguageAlphabetLetter("D", "d", "De", "/d/", "D, como Dado", false, "Dado", "🎲", "Dice"),
        LanguageAlphabetLetter("E", "e", "E", "/e/", "E, como Elefante", true, "Elefante", "🐘", "Elephant", "Accented: É / é"),
        LanguageAlphabetLetter("F", "f", "Efe", "/f/", "F, como Flor", false, "Flor", "🌸", "Flower"),
        LanguageAlphabetLetter("G", "g", "Ge", "/g/ o /x/", "G, como Gato", false, "Gato", "🐱", "Cat"),
        LanguageAlphabetLetter("H", "h", "Hache", "muda (silent)", "H, como Helado", false, "Helado", "🍦", "Ice cream", "H is silent in Spanish"),
        LanguageAlphabetLetter("I", "i", "I", "/i/", "I, como Isla", true, "Isla", "🏝️", "Island", "Accented: Í / í"),
        LanguageAlphabetLetter("J", "j", "Jota", "/x/ (strong h)", "J, como Jirafa", false, "Jirafa", "🦒", "Giraffe"),
        LanguageAlphabetLetter("K", "k", "Ka", "/k/", "K, como Koala", false, "Koala", "🐨", "Koala"),
        LanguageAlphabetLetter("L", "l", "Ele", "/l/", "L, como Luna", false, "Luna", "🌙", "Moon"),
        LanguageAlphabetLetter("M", "m", "Eme", "/m/", "M, como Manzana", false, "Manzana", "🍎", "Apple"),
        LanguageAlphabetLetter("N", "n", "Ene", "/n/", "N, como Nube", false, "Nube", "☁️", "Cloud"),
        LanguageAlphabetLetter("Ñ", "ñ", "Eñe", "/ɲ/ (ny)", "Ñ, como Ñandú", false, "Piña", "🍍", "Pineapple", "Special Spanish letter Ñ / ñ"),
        LanguageAlphabetLetter("O", "o", "O", "/o/", "O, como Oso", true, "Oso", "🐻", "Bear", "Accented: Ó / ó"),
        LanguageAlphabetLetter("P", "p", "Pe", "/p/", "P, como Perro", false, "Perro", "🐶", "Dog"),
        LanguageAlphabetLetter("Q", "q", "Cu", "/k/", "Q, como Queso", false, "Queso", "🧀", "Cheese", "Usually followed by u (que, qui)"),
        LanguageAlphabetLetter("R", "r", "Erre", "/ɾ/ o /r/", "R, como Ratón", false, "Ratón", "🐭", "Mouse"),
        LanguageAlphabetLetter("S", "s", "Ese", "/s/", "S, como Sol", false, "Sol", "☀️", "Sun"),
        LanguageAlphabetLetter("T", "t", "Te", "/t/", "T, como Tortuga", false, "Tortuga", "🐢", "Turtle"),
        LanguageAlphabetLetter("U", "u", "U", "/u/", "U, como Uvas", true, "Uvas", "🍇", "Grapes", "Accented: Ú / ú and Ü / ü"),
        LanguageAlphabetLetter("V", "v", "Uve", "/b/", "V, como Vaca", false, "Vaca", "🐄", "Cow"),
        LanguageAlphabetLetter("W", "w", "Uve doble", "/w/", "W, como Wafle", false, "Wafle", "🧇", "Waffle"),
        LanguageAlphabetLetter("X", "x", "Equis", "/ks/", "X, como Xilófono", false, "Xilófono", "🎶", "Xylophone"),
        LanguageAlphabetLetter("Y", "y", "Ye", "/ʝ/ o /i/", "Y, como Yoyo", false, "Yoyo", "🪀", "Yo-yo"),
        LanguageAlphabetLetter("Z", "z", "Zeta", "/s/ o /θ/", "Z, como Zapato", false, "Zapato", "👟", "Shoe")
    )

    val syllables: List<SyllablePattern> = listOf(
        SyllablePattern("ma - me - mi - mo - mu", "m + vocal", "Mamá", "Mom", "👩"),
        SyllablePattern("pa - pe - pi - po - pu", "p + vocal", "Papá", "Dad", "👨"),
        SyllablePattern("la - le - li - lo - lu", "l + vocal", "Luna", "Moon", "🌙"),
        SyllablePattern("sa - se - si - so - su", "s + vocal", "Sopa", "Soup", "🍲"),
        SyllablePattern("ña - ñe - ñi - ño - ñu", "ñ + vocal", "Niño", "Child", "🧒"),
        SyllablePattern("cha - che - chi - cho - chu", "ch + vocal", "Leche", "Milk", "🥛"),
        SyllablePattern("lla - lle - lli - llo - llu", "ll + vocal", "Lluvia", "Rain", "🌧️"),
        SyllablePattern("rra - rre - rri - rro - rru", "strong rr", "Perro", "Dog", "🐶")
    )

    val vocabulary: List<LanguageVocabItem> = listOf(
        LanguageVocabItem("es_v1", "es", VocabCategory.ANIMALS, "El gato", "The cat", "El gato juega con la pelota.", "🐱"),
        LanguageVocabItem("es_v2", "es", VocabCategory.ANIMALS, "El perro", "The dog", "El perro corre feliz.", "🐶"),
        LanguageVocabItem("es_v3", "es", VocabCategory.ANIMALS, "La mariposa", "The butterfly", "La mariposa vuela alto.", "🦋"),
        LanguageVocabItem("es_v4", "es", VocabCategory.ANIMALS, "El pez", "The fish", "El pez nada en el mar.", "🐟"),
        LanguageVocabItem("es_v5", "es", VocabCategory.COLORS, "Rojo", "Red", "La fresa es roja.", "🔴"),
        LanguageVocabItem("es_v6", "es", VocabCategory.COLORS, "Azul", "Blue", "El mar es azul.", "🔵"),
        LanguageVocabItem("es_v7", "es", VocabCategory.COLORS, "Verde", "Green", "La hoja es verde.", "🟢"),
        LanguageVocabItem("es_v8", "es", VocabCategory.COLORS, "Amarillo", "Yellow", "El plátano es amarillo.", "🟡"),
        LanguageVocabItem("es_v9", "es", VocabCategory.NUMBERS, "Uno, Dos, Tres", "One, Two, Three", "Tengo tres lápices.", "3️⃣"),
        LanguageVocabItem("es_v10", "es", VocabCategory.NUMBERS, "Cuatro, Cinco", "Four, Five", "Hay cinco flores.", "5️⃣"),
        LanguageVocabItem("es_v11", "es", VocabCategory.FAMILY, "Mamá y Papá", "Mom and Dad", "Mamá y papá me cuidan.", "👨‍👩‍👧"),
        LanguageVocabItem("es_v12", "es", VocabCategory.FAMILY, "El abuelo", "Grandfather", "El abuelo cuenta cuentos.", "👴"),
        LanguageVocabItem("es_v13", "es", VocabCategory.SCHOOL, "El libro", "The book", "Leo un libro bonito.", "📖"),
        LanguageVocabItem("es_v14", "es", VocabCategory.SCHOOL, "El lápiz", "The pencil", "Escribo con mi lápiz.", "✏️"),
        LanguageVocabItem("es_v15", "es", VocabCategory.SCHOOL, "La mochila", "The backpack", "Mi mochila es ligera.", "🎒"),
        LanguageVocabItem("es_v16", "es", VocabCategory.FOOD, "La manzana", "The apple", "La manzana es dulce.", "🍎"),
        LanguageVocabItem("es_v17", "es", VocabCategory.FOOD, "El pan", "The bread", "El pan huele muy bien.", "🍞"),
        LanguageVocabItem("es_v18", "es", VocabCategory.FOOD, "El agua", "The water", "Bebo agua fresca.", "💧"),
        LanguageVocabItem("es_v19", "es", VocabCategory.NATURE, "El sol", "The sun", "El sol calienta la tierra.", "☀️"),
        LanguageVocabItem("es_v20", "es", VocabCategory.NATURE, "La montaña", "The mountain", "La montaña es muy alta.", "⛰️"),
        LanguageVocabItem("es_v21", "es", VocabCategory.EVERYDAY, "La mesa", "The table", "El libro está en la mesa.", "🪑"),
        LanguageVocabItem("es_v22", "es", VocabCategory.EVERYDAY, "La ventana", "The window", "Miro por la ventana.", "🪟")
    )

    val stories: List<Story> = listOf(
        Story(
            id = "es_story_1", languageCode = "es", theme = StoryTheme.NATURE, lengthLabel = "Cuento corto",
            title = "La Semilla Valiente", coverEmoji = "🌱",
            pages = listOf(
                StoryPage(1, "🌱", "Una pequeña semilla duerme bajo la tierra tibia del jardín."),
                StoryPage(2, "🌧️", "Llega la lluvia suave y el sol la saluda con su luz dorada."),
                StoryPage(3, "🌻", "Pronto nace un brote verde que crece hasta convertirse en un girasol alegre.")
            ),
            moral = "Con paciencia y cuidado, cada pequeño comienzo crece fuerte.",
            questions = listOf(
                ComprehensionQuestion("es_s1_1", QuestionType.MULTIPLE_CHOICE, "¿En qué se convierte la semilla?", listOf("En un girasol", "En una piedra", "En un reloj"), 0, "La semilla crece hasta convertirse en un girasol alegre."),
                ComprehensionQuestion("es_s1_2", QuestionType.TRUE_FALSE, "Verdadero o falso: La lluvia y el sol ayudan a la semilla.", listOf("Verdadero", "Falso"), 0, "Sí, la lluvia y el sol la ayudan a crecer.")
            )
        ),
        Story(
            id = "es_story_2", languageCode = "es", theme = StoryTheme.COOPERATION, lengthLabel = "Cuento mediano",
            title = "El Barco de Papel", coverEmoji = "⛵",
            pages = listOf(
                StoryPage(1, "📄", "Sofía y Mateo doblan una hoja blanca para hacer un barco de papel."),
                StoryPage(2, "🌊", "Lo ponen en un charco después de la lluvia y el viento lo empuja suavemente."),
                StoryPage(3, "🐜", "Una hormiguita sube a bordo y navega feliz hasta la orilla segura.")
            ),
            moral = "La imaginación y el juego compartido crean grandes aventuras.",
            questions = listOf(
                ComprehensionQuestion("es_s2_1", QuestionType.CHARACTER_EVENT, "¿Quién sube al barco de papel ?", listOf("Una hormiguita", "Un elefante", "Un tigre"), 0, "Una hormiguita sube al barco y navega hasta la orilla.")
            )
        )
    )

    private fun esText(
        idx: Int, level: DifficultyLevel, label: String, title: String, emoji: String,
        sentences: List<String>, vocab: List<Pair<String, String>>,
        q1: String, opts1: List<String>, ans1: Int, exp1: String,
        q2: String, tfAns: Int, exp2: String
    ) = ReadingText(
        id = "es_read_$idx", languageCode = "es", level = level, levelLabel = label,
        title = title, themeEmoji = emoji, sentences = sentences, vocabularyNotes = vocab,
        questions = listOf(
            ComprehensionQuestion("es_r${idx}_1", QuestionType.MULTIPLE_CHOICE, q1, opts1, ans1, exp1),
            ComprehensionQuestion("es_r${idx}_2", QuestionType.TRUE_FALSE, q2, listOf("Verdadero", "Falso"), tfAns, exp2)
        )
    )

    val readingTexts: List<ReadingText> = listOf(
        esText(1, DifficultyLevel.EASY, "Nivel 1 · Muy corto", "Mi perro Coco", "🐶",
            listOf("Coco es un perro pequeño.", "Tiene las orejas muy suaves.", "Le gusta correr en el jardín."),
            listOf("perro" to "dog", "orejas" to "ears"),
            "¿Cómo es Coco ?", listOf("Pequeño", "Gigante", "Verde"), 0, "El texto dice que Coco es un perro pequeño.",
            "Verdadero o falso : A Coco le gusta correr en el jardín.", 0, "Sí, le gusta correr en el jardín."),
        esText(2, DifficultyLevel.EASY, "Nivel 1 · Muy corto", "La luna brillante", "🌙",
            listOf("Es de noche en el pueblo.", "La luna brilla en el cielo oscuro.", "Las estrellas parecen pequeñas luces."),
            listOf("luna" to "moon", "estrellas" to "stars"),
            "¿Cuándo brilla la luna ?", listOf("De noche", "Al mediodía", "Bajo el agua"), 0, "La luna brilla de noche en el cielo.",
            "Verdadero o falso : Las estrellas parecen luces.", 0, "Sí, parecen pequeñas luces."),
        esText(3, DifficultyLevel.EASY, "Nivel 1 · Muy corto", "Fruta fresca", "🍌",
            listOf("En la mesa hay un plátano amarillo.", "También hay uvas moradas.", "La fruta nos da energía para jugar."),
            listOf("plátano" to "banana", "uvas" to "grapes"),
            "¿De qué color son las uvas ?", listOf("Moradas", "Negras", "Grises"), 0, "En la mesa hay uvas moradas.",
            "Verdadero o falso : La fruta nos da energía.", 0, "Sí, la fruta nos da energía para jugar."),
        esText(4, DifficultyLevel.EASY, "Nivel 1 · Muy corto", "El autobús amarillo", "🚌",
            listOf("El autobús escolar es amarillo.", "Lleva a los niños a la escuela.", "Todos saludan al conductor con alegría."),
            listOf("autobús" to "bus", "escuela" to "school"),
            "¿Adónde lleva el autobús a los niños ?", listOf("A la escuela", "A la luna", "Al fondo del mar"), 0, "Los lleva a la escuela.",
            "Verdadero o falso : El autobús es rojo.", 1, "No, el autobús escolar es amarillo."),
        esText(5, DifficultyLevel.EASY, "Nivel 2 · Párrafos", "Un día en el parque", "🛝",
            listOf("Lucía va al parque con su hermano.", "Suben al tobogán y se ríen mucho.", "Después descansan bajo la sombra de un árbol."),
            listOf("tobogán" to "slide", "sombra" to "shade"),
            "¿Dónde descansan después de jugar ?", listOf("Bajo un árbol", "En un barco", "En la tienda"), 0, "Descansan bajo la sombra de un árbol.",
            "Verdadero o falso : Lucía va sola al parque.", 1, "Lucía va con su hermano."),
        esText(6, DifficultyLevel.EASY, "Nivel 2 · Párrafos", "La tortuga lenta", "🐢",
            listOf("Tita la tortuga camina paso a paso.", "Lleva su casita dura sobre la espalda.", "Cuando tiene sueño, descansa cerca del río."),
            listOf("despacio" to "slowly", "espalda" to "back"),
            "¿Qué lleva Tita sobre la espalda ?", listOf("Su casita dura", "Una maleta", "Un libro"), 0, "Su caparazón es como una casita dura.",
            "Verdadero o falso : Tita descansa cerca del río.", 0, "Sí, descansa cerca del río."),
        esText(7, DifficultyLevel.EASY, "Nivel 2 · Párrafos", "Pintar con acuarelas", "🎨",
            listOf("Pablo abre su caja de acuarelas.", "Mezcla azul y amarillo para hacer verde.", "Pinta un campo lleno de flores alegres."),
            listOf("mezcla" to "mixes", "campo" to "field"),
            "¿Qué colores mezcla Pablo para hacer verde ?", listOf("Azul y amarillo", "Rojo y negro", "Blanco y gris"), 0, "Azul y amarillo forman el color verde.",
            "Verdadero o falso : Pablo pinta un campo de flores.", 0, "Sí, pinta un campo lleno de flores."),
        esText(8, DifficultyLevel.EASY, "Nivel 2 · Párrafos", "El desayuno saludable", "🥛",
            listOf("Por la mañana, Nora toma leche y pan tostado.", "También come unas rodajas de naranja.", "Así empieza el día con fuerza y buen humor."),
            listOf("desayuno" to "breakfast", "naranja" to "orange"),
            "¿Qué bebe Nora en el desayuno ?", listOf("Leche", "Café muy fuerte", "Refresco"), 0, "Nora toma leche en su desayuno.",
            "Verdadero o falso : Nora empieza el día con buen humor.", 0, "Sí, empieza con fuerza y buen humor."),
        esText(9, DifficultyLevel.MEDIUM, "Nivel 3 · Intermedio", "La biblioteca mágica", "📚",
            listOf("En la biblioteca hay libros de aventuras, animales y estrellas.", "Cada niño elige un libro y lee en silencio.", "Los libros nos permiten viajar sin salir de nuestra silla."),
            listOf("biblioteca" to "library", "viajar" to "to travel"),
            "¿Cómo debemos leer en la biblioteca ?", listOf("En silencio", "Gritando", "Corriendo"), 0, "Cada niño lee en silencio para respetar a los demás.",
            "Verdadero o falso : Los libros solo hablan de comida.", 1, "Hay libros de aventuras, animales y estrellas."),
        esText(10, DifficultyLevel.MEDIUM, "Nivel 3 · Intermedio", "El arcoíris después de la lluvia", "🌈",
            listOf("Cuando llueve y sale el sol al mismo tiempo, ocurre algo especial.", "Un arcoíris gigante aparece dibujado en el cielo.", "Tiene siete colores hermosos que encantan a todos."),
            listOf("arcoíris" to "rainbow", "llueve" to "it rains"),
            "¿Cuándo aparece el arcoíris ?", listOf("Cuando llueve y sale el sol", "Solo en la oscuridad", "Dentro de casa"), 0, "Aparece cuando la luz del sol atraviesa la lluvia.",
            "Verdadero o falso : El arcoíris tiene siete colores.", 0, "Sí, tiene siete colores hermosos."),
        esText(11, DifficultyLevel.MEDIUM, "Nivel 3 · Intermedio", "Cuidar a las mascotas", "🐾",
            listOf("Tener una mascota es una responsabilidad muy bonita.", "Necesita agua limpia, comida adecuada y cariño todos los días.", "También es importante llevarla al veterinario para cuidar su salud."),
            listOf("mascota" to "pet", "veterinario" to "vet"),
            "¿Quién cuida la salud de las mascotas ?", listOf("El veterinario", "El panadero", "El piloto"), 0, "El veterinario es el médico de los animales.",
            "Verdadero o falso : Las mascotas necesitan agua limpia cada día.", 0, "Sí, necesitan agua, comida y cariño."),
        esText(12, DifficultyLevel.MEDIUM, "Nivel 3 · Intermedio", "El tren de las montañas", "🚂",
            listOf("El tren rojo cruza puentes altos y túneles largos.", "Por la ventana se ven pinos verdes y cabras blancas.", "Los viajeros saludan a las familias que viven en el valle."),
            listOf("puentes" to "bridges", "valle" to "valley"),
            "¿Qué se ve por la ventana del tren ?", listOf("Pinos verdes y cabras", "Barcos piratas", "Rascacielos"), 0, "Se ven pinos verdes y cabras blancas.",
            "Verdadero o falso : El tren cruza puentes y túneles.", 0, "Sí, cruza puentes altos y túneles largos."),
        esText(13, DifficultyLevel.HARD, "Nivel 4 · Lecturas largas", "Reciclar es ayudar", "♻️",
            listOf("En el colegio de Elena hay contenedores de colores para reciclar.", "El papel va en el contenedor azul y los envases en el amarillo.", "Separar los residuos ayuda a fabricar cosas nuevas sin gastar tanta energía."),
            listOf("contenedores" to "bins", "residuos" to "waste"),
            "¿Dónde va el papel ?", listOf("En el contenedor azul", "En el suelo", "En el mar"), 0, "El papel se coloca en el contenedor azul.",
            "Verdadero o falso : Reciclar ayuda a ahorrar energía.", 0, "Sí, ayuda a fabricar cosas nuevas cuidando el planeta."),
        esText(14, DifficultyLevel.HARD, "Nivel 4 · Lecturas largas", "El observatorio de aves", "🦜",
            listOf("Desde una cabaña de madera, Diego observa aves con sus prismáticos.", "Anota en su cuaderno el color de sus plumas y el sonido de su canto.", "Aprende que cada ave tiene una misión importante en el bosque."),
            listOf("prismáticos" to "binoculars", "plumas" to "feathers"),
            "¿Qué usa Diego para ver las aves de lejos ?", listOf("Prismáticos", "Un martillo", "Una cuchara"), 0, "Usa sus prismáticos desde la cabaña.",
            "Verdadero o falso : Diego anota lo que observa en su cuaderno.", 0, "Sí, anota colores y cantos en su cuaderno."),
        esText(15, DifficultyLevel.HARD, "Nivel 4 · Lecturas largas", "La feria de ciencias", "🔬",
            listOf("Los alumnos preparan experimentos divertidos para la feria escolar.", "Ana muestra cómo un imán atrae clips metálicos sin tocarlos.", "Todos aplauden sorprendidos al descubrir los secretos de la ciencia."),
            listOf("imán" to "magnet", "atrae" to "attracts"),
            "¿Qué usa Ana en su experimento ?", listOf("Un imán y clips metálicos", "Una pelota", "Un globo"), 0, "Ana muestra cómo un imán atrae clips metálicos.",
            "Verdadero o falso : Los alumnos preparan experimentos.", 0, "Sí, para la feria de ciencias."),
        esText(16, DifficultyLevel.HARD, "Nivel 4 · Lecturas largas", "El reloj de sol", "🕰️",
            listOf("Hace muchos siglos, la gente medía el tiempo observando la sombra del sol.", "Al moverse el sol por el cielo, la sombra cambiaba de lugar sobre la piedra.", "Hoy tenemos relojes digitales, pero el reloj de sol nos recuerda la historia de la ciencia."),
            listOf("sombra" to "shadow", "siglos" to "centuries"),
            "¿Qué usaba el reloj de sol para marcar la hora ?", listOf("La sombra del sol", "Pilas", "Internet"), 0, "Medía el tiempo observando cómo se movía la sombra.",
            "Verdadero o falso : El reloj de sol funciona sin electricidad.", 0, "Sí, solo necesita la luz del sol.")
    )
}
