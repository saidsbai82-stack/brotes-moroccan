package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.curriculum.ArabicAlphabetCatalog
import com.example.data.model.DifficultyLevel
import com.example.ui.components.ArabicText
import com.example.ui.components.BrotesTopBar
import com.example.ui.components.FeedbackBanner
import com.example.ui.components.ListenButton
import com.example.ui.components.PillChip
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.AmberTertiary
import com.example.ui.theme.CairoFontFamily
import com.example.ui.theme.CoralContainer
import com.example.ui.theme.GoldStar
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SkySecondary
import com.example.viewmodel.BrotesViewModel
import kotlinx.coroutines.delay

enum class EducationalGameType(val title: String, val emoji: String, val desc: String) {
    LETTER_RECOGNITION("تَعَرُّفُ الْحُرُوفِ", "🔤", "اخْتَرِ الْحَرْفَ الْعَرَبِيَّ الْمَطْلُوبَ بِسُرْعَةٍ"),
    LETTER_IMAGE_MATCH("الْحَرْفُ وَالصُّورَةُ", "🖼️", "طَابِقِ الْحَرْفَ مَعَ الْكَلِمَةِ الْمُصَوَّرَةِ"),
    WORD_BUILDER("بِنَاءُ الْكَلِمَاتِ", "🧱", "اضْغَطِ الْحُرُوفَ بِالتَّرْتِيبِ لِتَكْوِينِ الْكَلِمَةِ"),
    SYLLABLE_PUZZLE("تَرْكِيبُ الْمَقَاطِعِ", "🧩", "اِدْمِجِ الْمَقْطَعَيْنِ لِتَكْوِينِ كَلِمَةٍ صَحِيحَةٍ"),
    MISSING_LETTER("الْحَرْفُ النَّاقِصُ", "❓", "أَكْمِلِ الْحَرْفَ النَّاقِصَ دَاخِلَ الْكَلِمَةِ"),
    WORD_ORDERING("تَرْتِيبُ الْجُمْلَةِ", "📝", "رَتِّبِ الْكَلِمَاتِ لِتَكْوِينِ جُمْلَةٍ مُفِيدَةٍ"),
    MEMORY_CARDS("لُعْبَةُ الذَّاكِرَةِ", "🃏", "اِقْلِبِ الْبِطَاقَاتِ وَطَابِقِ الصُّورَةَ بِكَلِمَتِهَا"),
    LISTEN_SELECT("اِسْتَمِعْ وَاخْتَرْ", "🎧", "اِسْتَمِعْ إِلَى الصَّوْتِ وَاخْتَرِ الْحَرْفَ الصَّحِيحَ"),
    HIDDEN_LETTER("الْحَرْفُ الْمُخْتَبِئُ", "🔍", "اِبْحَثْ عَنْ جَمِيعِ نُسَخِ الْحَرْفِ فِي الشَّبَكَةِ")
}

@Composable
fun EducationalGamesScreen(
    viewModel: BrotesViewModel,
    onBack: () -> Unit
) {
    val activeProfile by viewModel.activeProfile.collectAsStateWithLifecycle()
    var activeGame by remember { mutableStateOf<EducationalGameType?>(null) }
    var difficulty by remember { mutableStateOf(DifficultyLevel.EASY) }
    var sessionScore by remember { mutableIntStateOf(0) }

    BackHandler(enabled = activeGame != null) {
        activeGame = null
    }

    Scaffold(
        topBar = {
            BrotesTopBar(
                title = activeGame?.title ?: "الْأَلْعَابُ التَّرْبَوِيَّةُ",
                subtitle = activeGame?.let { "النِّقَاطُ: $sessionScore · ${difficulty.label} (بِلَا ضَغْطٍ!)" } ?: "٩ أَلْعَابٍ تَفَاعُلِيَّةٍ مُمْتِعَةٍ",
                onBack = { if (activeGame != null) activeGame = null else onBack() },
                stars = activeProfile?.totalStars,
                accentColor = AmberTertiary
            )
        }
    ) { padding ->
        if (activeGame == null) {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("الْمُسْتَوَى:", style = MaterialTheme.typography.titleMedium)
                    DifficultyLevel.entries.forEach { lvl ->
                        PillChip(lvl.label, difficulty == lvl, { difficulty = lvl }, selectedColor = AmberTertiary)
                    }
                }
                Spacer(Modifier.height(10.dp))
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 156.dp),
                    contentPadding = PaddingValues(bottom = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(EducationalGameType.entries) { game ->
                        Card(
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier
                                .clickable {
                                    viewModel.audioEngine.playTapPop()
                                    activeGame = game
                                }
                                .testTag("game_card_${game.name}")
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp)
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(56.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(AmberContainer)
                                ) {
                                    Text(game.emoji, fontSize = 28.sp)
                                }
                                Spacer(Modifier.height(8.dp))
                                ArabicText(text = game.title, fontSize = 16.sp, color = AmberTertiary, textAlign = TextAlign.Center)
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    game.desc,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }
        } else {
            GameArena(
                modifier = Modifier.padding(padding),
                game = activeGame!!,
                difficulty = difficulty,
                sessionScore = sessionScore,
                onScoreDelta = { delta, isWin, itemLabel ->
                    sessionScore += delta
                    viewModel.recordOutcome(
                        sectionId = "games",
                        itemId = activeGame!!.name.lowercase(),
                        activityTitle = "لُعْبَةٌ: $itemLabel",
                        isCorrect = isWin,
                        score = sessionScore,
                        maxScore = 100,
                        starsEarned = if (isWin) 2 else 0,
                        markMastered = sessionScore >= 30
                    )
                },
                viewModel = viewModel
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun GameArena(
    modifier: Modifier = Modifier,
    game: EducationalGameType,
    difficulty: DifficultyLevel,
    sessionScore: Int,
    onScoreDelta: (Int, Boolean, String) -> Unit,
    viewModel: BrotesViewModel
) {
    var round by remember(game, difficulty) { mutableIntStateOf(0) }
    val letters = ArabicAlphabetCatalog.allLetters
    val optionCount = when (difficulty) {
        DifficultyLevel.EASY -> 3
        DifficultyLevel.MEDIUM -> 4
        DifficultyLevel.HARD -> 6
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = AmberContainer)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(game.emoji, fontSize = 26.sp)
                        Spacer(Modifier.width(8.dp))
                        Text("${game.title} · الْجَوْلَةُ ${round + 1}", style = MaterialTheme.typography.titleMedium)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Star, contentDescription = null, tint = GoldStar, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("$sessionScore نُقْطَةً", style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
        }

        item {
            when (game) {
                EducationalGameType.LETTER_RECOGNITION,
                EducationalGameType.LETTER_IMAGE_MATCH,
                EducationalGameType.LISTEN_SELECT -> {
                    val target = remember(game, round) { letters.random() }
                    val targetWord = remember(target, round) { target.initialWords.random() }
                    val choices = remember(target, round, optionCount) {
                        (listOf(target) + letters.filter { it.id != target.id }.shuffled().take(optionCount - 1)).shuffled()
                    }
                    var pickedId by remember(game, round) { mutableStateOf<String?>(null) }

                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp)
                        ) {
                            when (game) {
                                EducationalGameType.LETTER_RECOGNITION -> {
                                    Text("اِضْغَطْ عَلَى حَرْفِ:", style = MaterialTheme.typography.titleMedium)
                                    ArabicText(text = target.nameAr, fontSize = 32.sp, fontWeight = FontWeight.Bold, color = SagePrimary)
                                }
                                EducationalGameType.LETTER_IMAGE_MATCH -> {
                                    Text("بِأَيِّ حَرْفٍ تَبْدَأُ هٰذِهِ الْكَلِمَةُ؟", style = MaterialTheme.typography.titleMedium)
                                    Text(targetWord.emoji, fontSize = 54.sp)
                                    ArabicText(text = targetWord.word, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                                }
                                else -> {
                                    Text("اِسْتَمِعْ وَاخْتَرِ الْحَرْفَ الْمُطَابِقَ!", style = MaterialTheme.typography.titleMedium)
                                    Spacer(Modifier.height(8.dp))
                                    ListenButton("اِسْتَمِعْ لِلصَّوْتِ", onClick = {
                                        viewModel.audioEngine.speak(target.nameAr, "ar")
                                    })
                                }
                            }
                            Spacer(Modifier.height(14.dp))
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                choices.forEach { ch ->
                                    val ok = ch.id == target.id
                                    val bg = when {
                                        pickedId == null -> SkyContainer
                                        ok -> SageContainer
                                        pickedId == ch.id -> CoralContainer
                                        else -> MaterialTheme.colorScheme.surfaceVariant
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(18.dp),
                                        color = bg,
                                        modifier = Modifier
                                            .size(86.dp)
                                            .clip(RoundedCornerShape(18.dp))
                                            .clickable(enabled = pickedId == null) {
                                                pickedId = ch.id
                                                if (ok) {
                                                    viewModel.audioEngine.playSuccessChime()
                                                    onScoreDelta(10, true, game.title)
                                                } else {
                                                    viewModel.audioEngine.playTryAgainTone()
                                                    onScoreDelta(0, false, game.title)
                                                }
                                            }
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            ArabicText(text = ch.displayLetter, fontSize = 36.sp, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                            if (pickedId != null) {
                                Spacer(Modifier.height(12.dp))
                                FeedbackBanner(
                                    visible = true,
                                    isCorrect = pickedId == target.id,
                                    title = if (pickedId == target.id) "أَحْسَنْتَ! +١٠ نِقَاطٍ" else "لِنُحَاوِلْ مَرَّةً أُخْرَى!",
                                    explanation = "الْإِجَابَةُ الصَّحِيحَةُ هِيَ ${target.displayLetter} (${target.nameAr})."
                                )
                                Spacer(Modifier.height(8.dp))
                                Button(onClick = { round++ }, shape = RoundedCornerShape(16.dp)) {
                                    Icon(Icons.Filled.Refresh, contentDescription = null)
                                    Spacer(Modifier.width(6.dp))
                                    Text("الْجَوْلَةُ التَّالِيَةُ")
                                }
                            }
                        }
                    }
                }

                EducationalGameType.WORD_BUILDER -> {
                    val wordChoices = remember {
                        listOf(
                            Triple("أَسَد", listOf("أَ", "سَ", "د"), "🦁 أَسَدٌ"),
                            Triple("بَيْت", listOf("بَ", "يْ", "ت"), "🏠 بَيْتٌ"),
                            Triple("قَمَر", listOf("قَ", "مَ", "ر"), "🌙 قَمَرٌ"),
                            Triple("شَمْس", listOf("شَ", "مْ", "س"), "☀️ شَمْسٌ"),
                            Triple("جَمَل", listOf("جَ", "مَ", "ل"), "🐪 جَمَلٌ"),
                            Triple("سَمَك", listOf("سَ", "مَ", "ك"), "🐟 سَمَكٌ")
                        )
                    }
                    val target = wordChoices[round % wordChoices.size]
                    val scrambled = remember(round) { target.second.shuffled() }
                    val picked = remember(round) { mutableStateListOf<Int>() }
                    val built = picked.joinToString("") { scrambled[it] }
                    val isComplete = picked.size == target.second.size
                    val isWin = isComplete && picked.map { scrambled[it] } == target.second

                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp)
                        ) {
                            Text("كَوِّنْ كَلِمَةَ: ${target.third}", style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.height(8.dp))
                            ListenButton("اِسْتَمِعْ لِلْكَلِمَةِ", onClick = { viewModel.audioEngine.speak(target.first, "ar") })
                            Spacer(Modifier.height(12.dp))
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = SkyContainer,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(16.dp)) {
                                    ArabicText(
                                        text = if (built.isEmpty()) "___" else built,
                                        fontSize = 34.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            Spacer(Modifier.height(12.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                scrambled.forEachIndexed { idx, part ->
                                    val used = idx in picked
                                    Surface(
                                        shape = RoundedCornerShape(16.dp),
                                        color = if (used) Color.LightGray.copy(alpha = 0.35f) else AmberContainer,
                                        modifier = Modifier
                                            .size(68.dp)
                                            .clip(RoundedCornerShape(16.dp))
                                            .clickable(enabled = !used) {
                                                picked.add(idx)
                                                viewModel.audioEngine.playTapPop()
                                                if (picked.size == target.second.size) {
                                                    val won = picked.map { scrambled[it] } == target.second
                                                    if (won) {
                                                        viewModel.audioEngine.playStarFanfare()
                                                        onScoreDelta(15, true, "بِنَاءُ الْكَلِمَاتِ")
                                                    } else {
                                                        viewModel.audioEngine.playTryAgainTone()
                                                        onScoreDelta(0, false, "بِنَاءُ الْكَلِمَاتِ")
                                                    }
                                                }
                                            }
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            ArabicText(text = part, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                            Spacer(Modifier.height(10.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                OutlinedButton(onClick = { picked.clear() }) { Text("إِعَادَةٌ") }
                                if (isComplete) {
                                    Button(onClick = { round++ }) { Text("الْكَلِمَةُ التَّالِيَةُ") }
                                }
                            }
                            if (isComplete) {
                                Spacer(Modifier.height(10.dp))
                                FeedbackBanner(
                                    visible = true,
                                    isCorrect = isWin,
                                    title = if (isWin) "رَائِعٌ! كَوَّنْتَ «${target.first}» (+١٥ نُقْطَةً)" else "قَرِيبٌ جِدّاً! جَرِّبِ الْإِعَادَةَ",
                                    explanation = "التَّهْجِئَةُ الصَّحِيحَةُ: ${target.first} (${target.third})"
                                )
                            }
                        }
                    }
                }

                EducationalGameType.SYLLABLE_PUZZLE -> {
                    val puzzles = remember {
                        listOf(
                            Triple("بَا + ب", "بَاب", "🚪 بَابٌ") to listOf("بَاب", "بَيْت", "كُوب"),
                            Triple("مَا + ء", "مَاء", "💧 مَاءٌ") to listOf("مَاء", "نَار", "شَاي"),
                            Triple("فِي + ل", "فِيل", "🐘 فِيلٌ") to listOf("فِيل", "تِين", "دِيك"),
                            Triple("تُو + ت", "تُوت", "🫐 تُوتٌ") to listOf("تُوت", "حُوت", "خُوخ")
                        )
                    }
                    val (promptTriple, opts) = puzzles[round % puzzles.size]
                    var picked by remember(round) { mutableStateOf<String?>(null) }

                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp)
                        ) {
                            Text("اِدْمِجِ الْمَقْطَعَيْنِ:", style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.height(8.dp))
                            ArabicText(text = promptTriple.first, fontSize = 32.sp, fontWeight = FontWeight.Bold, color = SkySecondary)
                            Text(promptTriple.third, style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.height(12.dp))
                            opts.shuffled().forEach { opt ->
                                val ok = opt == promptTriple.second
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = when {
                                        picked == null -> MaterialTheme.colorScheme.surfaceVariant
                                        ok -> SageContainer
                                        picked == opt -> CoralContainer
                                        else -> MaterialTheme.colorScheme.surfaceVariant
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                        .clickable(enabled = picked == null) {
                                            picked = opt
                                            if (ok) {
                                                viewModel.audioEngine.playSuccessChime()
                                                onScoreDelta(10, true, "تَرْكِيبُ الْمَقَاطِعِ")
                                            } else {
                                                viewModel.audioEngine.playTryAgainTone()
                                                onScoreDelta(0, false, "تَرْكِيبُ الْمَقَاطِعِ")
                                            }
                                        }
                                        .minimumInteractiveComponentSize()
                                ) {
                                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(12.dp)) {
                                        ArabicText(text = opt, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                            if (picked != null) {
                                Spacer(Modifier.height(10.dp))
                                Button(onClick = { round++ }) { Text("اللُّغْزُ التَّالِي") }
                            }
                        }
                    }
                }

                EducationalGameType.MISSING_LETTER -> {
                    val items = remember {
                        listOf(
                            Triple("تُفَّا...", "ح", "🍎 تُفَّاحٌ") to listOf("ح", "س", "ر"),
                            Triple("...َمْس", "ش", "☀️ شَمْسٌ") to listOf("ش", "م", "ق"),
                            Triple("بَ...ْت", "ي", "🏠 بَيْتٌ") to listOf("ي", "و", "ل"),
                            Triple("قَلَ...", "م", "✏️ قَلَمٌ") to listOf("م", "ن", "د")
                        )
                    }
                    val (qTriple, opts) = items[round % items.size]
                    var picked by remember(round) { mutableStateOf<String?>(null) }

                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp)
                        ) {
                            Text("اِخْتَرِ الْحَرْفَ النَّاقِصَ لِكَلِمَةِ ${qTriple.third}", style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.height(10.dp))
                            ArabicText(text = qTriple.first, fontSize = 36.sp, fontWeight = FontWeight.Bold, color = SagePrimary)
                            Spacer(Modifier.height(12.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                opts.forEach { opt ->
                                    val ok = opt == qTriple.second
                                    Surface(
                                        shape = RoundedCornerShape(16.dp),
                                        color = when {
                                            picked == null -> AmberContainer
                                            ok -> SageContainer
                                            picked == opt -> CoralContainer
                                            else -> MaterialTheme.colorScheme.surfaceVariant
                                        },
                                        modifier = Modifier
                                            .size(72.dp)
                                            .clickable(enabled = picked == null) {
                                                picked = opt
                                                if (ok) {
                                                    viewModel.audioEngine.playSuccessChime()
                                                    onScoreDelta(10, true, "الْحَرْفُ النَّاقِصُ")
                                                } else {
                                                    viewModel.audioEngine.playTryAgainTone()
                                                }
                                            }
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            ArabicText(text = opt, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                            if (picked != null) {
                                Spacer(Modifier.height(10.dp))
                                Button(onClick = { round++ }) { Text("التَّالِي") }
                            }
                        }
                    }
                }

                EducationalGameType.WORD_ORDERING -> {
                    val sentences = remember {
                        listOf(
                            listOf("يَعِيشُ", "الْأَسَدُ", "فِي", "الْغَابَةِ"),
                            listOf("تَسْقِي", "نُورُ", "الْوَرْدَ", "الْجَمِيلَ"),
                            listOf("يَقْرَأُ", "سَامِي", "كِتَاباً", "مُمْتِعاً"),
                            listOf("تُشْرِقُ", "الشَّمْسُ", "فِي", "الصَّبَاحِ")
                        )
                    }
                    val target = sentences[round % sentences.size]
                    val scrambled = remember(round) { target.shuffled() }
                    val picked = remember(round) { mutableStateListOf<Int>() }
                    val builtList = picked.map { scrambled[it] }
                    val done = picked.size == target.size
                    val won = done && builtList == target

                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp)
                        ) {
                            Text("اِضْغَطِ الْكَلِمَاتِ بِالتَّرْتِيبِ لِتَكْوِينِ جُمْلَةٍ:", style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.height(10.dp))
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = SkyContainer,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = if (builtList.isEmpty()) "..." else builtList.joinToString(" "),
                                    fontSize = 20.sp,
                                    fontFamily = CairoFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(14.dp)
                                )
                            }
                            Spacer(Modifier.height(12.dp))
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                scrambled.forEachIndexed { idx, w ->
                                    val used = idx in picked
                                    PillChip(
                                        text = w,
                                        selected = !used,
                                        onClick = {
                                            if (!used) {
                                                picked.add(idx)
                                                viewModel.audioEngine.playTapPop()
                                                if (picked.size == target.size) {
                                                    val ok = picked.map { scrambled[it] } == target
                                                    if (ok) {
                                                        viewModel.audioEngine.playStarFanfare()
                                                        onScoreDelta(15, true, "تَرْتِيبُ الْجُمْلَةِ")
                                                    } else {
                                                        viewModel.audioEngine.playTryAgainTone()
                                                    }
                                                }
                                            }
                                        },
                                        selectedColor = SkySecondary
                                    )
                                }
                            }
                            Spacer(Modifier.height(12.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                OutlinedButton(onClick = { picked.clear() }) { Text("مَسْحٌ") }
                                if (done) {
                                    Button(onClick = { round++ }) { Text("الْجُمْلَةُ التَّالِيَةُ") }
                                }
                            }
                            if (done) {
                                Spacer(Modifier.height(10.dp))
                                FeedbackBanner(
                                    visible = true,
                                    isCorrect = won,
                                    title = if (won) "جُمْلَةٌ مُتْقَنَةٌ! +١٥ نُقْطَةً" else "جَرِّبْ تَرْتِيباً آخَرَ!",
                                    explanation = target.joinToString(" ")
                                )
                            }
                        }
                    }
                }

                EducationalGameType.MEMORY_CARDS -> {
                    val pairs = remember {
                        listOf("🦁" to "أَسَد", "🏠" to "بَيْت", "🌙" to "قَمَر", "🍎" to "تُفَّاح")
                    }
                    val deck = remember(round) {
                        pairs.flatMapIndexed { idx, (emoji, word) ->
                            listOf(idx to emoji, idx to word)
                        }.shuffled()
                    }
                    val flipped = remember(round) { mutableStateListOf<Int>() }
                    val matchedPairs = remember(round) { mutableStateListOf<Int>() }

                    LaunchedEffect(flipped.size) {
                        if (flipped.size == 2) {
                            val a = flipped[0]
                            val b = flipped[1]
                            if (deck[a].first == deck[b].first) {
                                viewModel.audioEngine.playSuccessChime()
                                matchedPairs.add(deck[a].first)
                                flipped.clear()
                                if (matchedPairs.size == pairs.size) {
                                    onScoreDelta(20, true, "لُعْبَةُ الذَّاكِرَةِ")
                                }
                            } else {
                                delay(650)
                                flipped.clear()
                            }
                        }
                    }

                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Text("طَابِقْ كُلَّ صُورَةٍ بِكَلِمَتِهَا (${matchedPairs.size}/${pairs.size})", style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.height(12.dp))
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                deck.forEachIndexed { idx, (pairId, label) ->
                                    val revealed = (idx in flipped) || (pairId in matchedPairs)
                                    Surface(
                                        shape = RoundedCornerShape(16.dp),
                                        color = when {
                                            pairId in matchedPairs -> SageContainer
                                            revealed -> AmberContainer
                                            else -> SkyContainer
                                        },
                                        modifier = Modifier
                                            .size(width = 78.dp, height = 74.dp)
                                            .clickable(enabled = !revealed && flipped.size < 2) {
                                                flipped.add(idx)
                                                viewModel.audioEngine.playTapPop()
                                            }
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = if (revealed) label else "🌱",
                                                fontFamily = CairoFontFamily,
                                                fontSize = if (revealed) 20.sp else 24.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                            if (matchedPairs.size == pairs.size) {
                                Spacer(Modifier.height(12.dp))
                                Button(onClick = { round++ }) { Text("اِلْعَبْ مَرَّةً أُخْرَى (+٢٠ نُقْطَةً)") }
                            }
                        }
                    }
                }

                EducationalGameType.HIDDEN_LETTER -> {
                    val target = remember(round) { letters.random() }
                    val gridSize = when (difficulty) {
                        DifficultyLevel.EASY -> 9
                        DifficultyLevel.MEDIUM -> 12
                        DifficultyLevel.HARD -> 16
                    }
                    val targetCount = 3
                    val grid = remember(round, difficulty) {
                        val distractors = letters.filter { it.id != target.id }.shuffled()
                        val list = MutableList(gridSize) { idx ->
                            if (idx < targetCount) target else distractors[idx % distractors.size]
                        }
                        list.shuffled()
                    }
                    val foundIndices = remember(round, difficulty) { mutableStateListOf<Int>() }

                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Text("جِدْ جَمِيعَ حُرُوفِ «${target.displayLetter}» (${target.nameAr}) الْمُخْتَبِئَةِ ($targetCount)", style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.height(12.dp))
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                grid.forEachIndexed { idx, l ->
                                    val found = idx in foundIndices
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = if (found) SageContainer else MaterialTheme.colorScheme.surfaceVariant,
                                        modifier = Modifier
                                            .size(66.dp)
                                            .clickable(enabled = !found) {
                                                if (l.id == target.id) {
                                                    foundIndices.add(idx)
                                                    viewModel.audioEngine.playSuccessChime()
                                                    if (foundIndices.size == targetCount) {
                                                        onScoreDelta(15, true, "الْحَرْفُ الْمُخْتَبِئُ")
                                                    }
                                                } else {
                                                    viewModel.audioEngine.playTryAgainTone()
                                                }
                                            }
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            ArabicText(text = l.displayLetter, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                            if (foundIndices.size == targetCount) {
                                Spacer(Modifier.height(12.dp))
                                Button(onClick = { round++ }) { Text("وَجَدْتَهَا كُلَّهَا! التَّالِي (+١٥ نُقْطَةً)") }
                            }
                        }
                    }
                }
            }
        }
    }
}
