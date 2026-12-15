package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.example.R
import com.example.data.curriculum.MathCurriculumGenerator
import com.example.data.model.DifficultyLevel
import com.example.data.model.MathExercise
import com.example.data.model.MathTopic
import com.example.ui.components.ArabicText
import com.example.ui.components.BrotesTopBar
import com.example.ui.components.FeedbackBanner
import com.example.ui.components.ListenButton
import com.example.ui.components.PillChip
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.AmberTertiary
import com.example.ui.theme.CoralAccent
import com.example.ui.theme.CoralContainer
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SkySecondary
import com.example.ui.theme.TealAccent
import com.example.ui.theme.TealContainer
import com.example.viewmodel.BrotesViewModel
import kotlinx.coroutines.delay
import kotlin.random.Random

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MathScreen(
    viewModel: BrotesViewModel,
    onBack: () -> Unit
) {
    val activeProfile by viewModel.activeProfile.collectAsStateWithLifecycle()
    var topic by remember { mutableStateOf(MathTopic.NUMBERS) }
    var difficulty by remember { mutableStateOf(DifficultyLevel.EASY) }

    Scaffold(
        topBar = {
            BrotesTopBar(
                title = "الرِّيَاضِيَّاتُ",
                subtitle = topic.titleAr,
                onBack = onBack,
                stars = activeProfile?.totalStars,
                accentColor = TealAccent
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            Card(
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Box(modifier = Modifier.height(100.dp)) {
                    Image(
                        painter = painterResource(R.drawable.img_math_island),
                        contentDescription = "جزيرة مغامرة الرياضيات",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.25f))
                            .padding(12.dp),
                        contentAlignment = Alignment.BottomStart
                    ) {
                        Text(
                            "الْأَعْدَادُ ٠–٩٩٩ · الْجَمْعُ · الطَّرْحُ · الْمَسَائِلُ اللَّفْظِيَّةُ",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White
                        )
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(MathTopic.entries) { t ->
                    PillChip("${t.emoji} ${t.titleAr}", topic == t, { topic = t }, selectedColor = TealAccent)
                }
            }

            Spacer(Modifier.height(8.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                Text("الْمُسْتَوَى:", style = MaterialTheme.typography.labelLarge)
                DifficultyLevel.entries.forEach { d ->
                    PillChip(d.label, difficulty == d, { difficulty = d }, selectedColor = SkySecondary)
                }
            }

            Spacer(Modifier.height(8.dp))

            when (topic) {
                MathTopic.NUMBERS -> NumbersExplorerView(difficulty, viewModel)
                MathTopic.PLACE_VALUE -> PlaceValueAndQuizView(difficulty, viewModel)
                MathTopic.COMPARE -> CompareAndOrderView(difficulty, viewModel)
                MathTopic.ADDITION -> ArithmeticDrillView(isAddition = true, difficulty = difficulty, viewModel = viewModel)
                MathTopic.SUBTRACTION -> ArithmeticDrillView(isAddition = false, difficulty = difficulty, viewModel = viewModel)
                MathTopic.WORD_PROBLEMS -> WordProblemsView(difficulty, viewModel)
                MathTopic.CHALLENGE -> DailyMathChallengeView(difficulty, viewModel)
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun NumbersExplorerView(difficulty: DifficultyLevel, viewModel: BrotesViewModel) {
    val maxNum = when (difficulty) {
        DifficultyLevel.EASY -> 20
        DifficultyLevel.MEDIUM -> 120
        DifficultyLevel.HARD -> 999
    }
    var number by remember(difficulty) { mutableIntStateOf(if (difficulty == DifficultyLevel.HARD) 235 else 14) }
    var exercise by remember(difficulty) { mutableStateOf(MathCurriculumGenerator.generateNumbersExercise(difficulty)) }
    var picked by remember(exercise.id) { mutableStateOf<Int?>(null) }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = TealContainer)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text("مُسْتَكْشِفُ الْأَعْدَادِ التَّفَاعُلِيُّ (٠–$maxNum)", style = MaterialTheme.typography.titleMedium, color = TealAccent)
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = number.toString(),
                        style = MaterialTheme.typography.displayLarge,
                        color = TealAccent
                    )
                    ArabicText(text = MathCurriculumGenerator.numberToArabicWords(number), fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { if (number > 0) number-- }) {
                            Icon(Icons.Filled.Remove, contentDescription = "إنقاص")
                        }
                        Slider(
                            value = number.toFloat(),
                            onValueChange = { number = it.toInt() },
                            valueRange = 0f..maxNum.toFloat(),
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(onClick = { if (number < maxNum) number++ }) {
                            Icon(Icons.Filled.Add, contentDescription = "زيادة")
                        }
                    }
                    ListenButton("اِسْتَمِعْ لِلْعَدَدِ", onClick = {
                        viewModel.audioEngine.speak(MathCurriculumGenerator.numberToArabicWords(number), "ar")
                    })
                    if (number in 1..20) {
                        Spacer(Modifier.height(10.dp))
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            repeat(number) {
                                Text("🍎", fontSize = 20.sp)
                            }
                        }
                    }
                }
            }
        }

        item {
            MathQuizCard(
                exercise = exercise,
                picked = picked,
                onPick = { opt ->
                    picked = opt
                    val ok = opt == exercise.correctAnswer
                    if (ok) viewModel.audioEngine.playSuccessChime() else viewModel.audioEngine.playTryAgainTone()
                    viewModel.recordOutcome("math", "numbers", "رِيَاضِيَّاتٌ: الْعَدَدُ السَّابِقُ وَالتَّالِي", ok, starsEarned = if (ok) 1 else 0)
                },
                onNext = {
                    exercise = MathCurriculumGenerator.generateNumbersExercise(difficulty)
                }
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PlaceValueAndQuizView(difficulty: DifficultyLevel, viewModel: BrotesViewModel) {
    var ex by remember(difficulty) { mutableStateOf(MathCurriculumGenerator.generatePlaceValueExercise(difficulty)) }
    var picked by remember(ex.id) { mutableStateOf<Int?>(null) }

    val n = ex.a
    val h = n / 100
    val t = (n % 100) / 10
    val o = n % 10

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = SkyContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("مُكَعَّبَاتُ الْقِيمَةِ الْمَكَانِيَّةِ لِلْعَدَدِ $n", style = MaterialTheme.typography.titleMedium, color = SkySecondary)
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        PlaceColumn("الْآحَادُ", o, "🟨", Modifier.weight(1f))
                        PlaceColumn("الْعَشَرَاتُ", t, "🟩", Modifier.weight(1f))
                        PlaceColumn("الْمِئَاتُ", h, "🟦", Modifier.weight(1f))
                    }
                }
            }
        }
        item {
            MathQuizCard(
                exercise = ex,
                picked = picked,
                onPick = { opt ->
                    picked = opt
                    val ok = opt == ex.correctAnswer
                    if (ok) viewModel.audioEngine.playSuccessChime() else viewModel.audioEngine.playTryAgainTone()
                    viewModel.recordOutcome("math", "place_value", "رِيَاضِيَّاتٌ: الْقِيمَةُ الْمَكَانِيَّةُ", ok, starsEarned = if (ok) 1 else 0)
                },
                onNext = { ex = MathCurriculumGenerator.generatePlaceValueExercise(difficulty) }
            )
        }
    }
}

@Composable
private fun PlaceColumn(label: String, count: Int, blockEmoji: String, modifier: Modifier = Modifier) {
    Surface(shape = RoundedCornerShape(16.dp), color = Color.White, modifier = modifier) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(10.dp)
        ) {
            Text(label, style = MaterialTheme.typography.labelSmall, textAlign = TextAlign.Center)
            Text(count.toString(), style = MaterialTheme.typography.headlineMedium, color = SkySecondary)
            Text(blockEmoji.repeat(count.coerceAtMost(9)), fontSize = 14.sp, textAlign = TextAlign.Center)
        }
    }
}

@Composable
private fun CompareAndOrderView(difficulty: DifficultyLevel, viewModel: BrotesViewModel) {
    var round by remember(difficulty) { mutableIntStateOf(0) }
    val maxV = when (difficulty) {
        DifficultyLevel.EASY -> 25
        DifficultyLevel.MEDIUM -> 120
        DifficultyLevel.HARD -> 999
    }
    val (a, b) = remember(round, difficulty) { Random.nextInt(1, maxV) to Random.nextInt(1, maxV) }
    val correctSym = when {
        a > b -> ">"
        a < b -> "<"
        else -> "="
    }
    var pickedSym by remember(round, difficulty) { mutableStateOf<String?>(null) }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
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
                    Text("قَارِنْ بَيْنَ الْعَدَدَيْنِ (< ، = ، >)", style = MaterialTheme.typography.titleMedium, color = TealAccent)
                    Spacer(Modifier.height(14.dp))
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Surface(shape = RoundedCornerShape(18.dp), color = SkyContainer) {
                                Text(a.toString(), style = MaterialTheme.typography.displayLarge, modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp))
                            }
                            Surface(shape = CircleShape, color = AmberContainer, modifier = Modifier.size(60.dp)) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(pickedSym ?: "؟", style = MaterialTheme.typography.headlineLarge, color = AmberTertiary)
                                }
                            }
                            Surface(shape = RoundedCornerShape(18.dp), color = SageContainer) {
                                Text(b.toString(), style = MaterialTheme.typography.displayLarge, modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp))
                            }
                        }
                    }
                    Spacer(Modifier.height(14.dp))
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            listOf("<", "=", ">").forEach { sym ->
                                Button(
                                    onClick = {
                                        pickedSym = sym
                                        val ok = sym == correctSym
                                        if (ok) viewModel.audioEngine.playSuccessChime() else viewModel.audioEngine.playTryAgainTone()
                                        viewModel.recordOutcome("math", "compare", "مُقَارَنَةُ $a وَ $b", ok, starsEarned = if (ok) 1 else 0)
                                    },
                                    enabled = pickedSym == null,
                                    shape = RoundedCornerShape(16.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = TealAccent)
                                ) {
                                    Text(sym, fontSize = 24.sp)
                                }
                            }
                        }
                    }
                    if (pickedSym != null) {
                        Spacer(Modifier.height(12.dp))
                        FeedbackBanner(
                            visible = true,
                            isCorrect = pickedSym == correctSym,
                            title = if (pickedSym == correctSym) "صَحِيحٌ! $a $correctSym $b" else "لِنَتَحَقَّقْ مَعاً!",
                            explanation = "الْعَدَدُ $a ${if (a > b) "أَكْبَرُ مِنْ" else if (a < b) "أَصْغَرُ مِنْ" else "يُسَاوِي"} $b."
                        )
                        Spacer(Modifier.height(8.dp))
                        Button(onClick = { round++ }) { Text("الْمُقَارَنَةُ التَّالِيَةُ") }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ArithmeticDrillView(
    isAddition: Boolean,
    difficulty: DifficultyLevel,
    viewModel: BrotesViewModel
) {
    var withRegrouping by remember { mutableStateOf(false) }
    var verticalMode by remember { mutableStateOf(true) }
    var ex by remember(isAddition, difficulty, withRegrouping) {
        mutableStateOf(
            if (isAddition) MathCurriculumGenerator.generateAdditionExercise(difficulty, withRegrouping)
            else MathCurriculumGenerator.generateSubtractionExercise(difficulty, withRegrouping)
        )
    }
    var picked by remember(ex.id) { mutableStateOf<Int?>(null) }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                PillChip(
                    if (isAddition) "دُونَ حَمْلٍ" else "دُونَ اسْتِلَافٍ",
                    !withRegrouping,
                    { withRegrouping = false },
                    selectedColor = TealAccent
                )
                PillChip(
                    if (isAddition) "مَعَ الْحَمْلِ" else "مَعَ الِاسْتِلَافِ",
                    withRegrouping,
                    { withRegrouping = true },
                    selectedColor = CoralAccent
                )
                Spacer(Modifier.weight(1f))
                PillChip(if (verticalMode) "عَمُودِيٌّ" else "أُفُقِيٌّ", true, { verticalMode = !verticalMode }, selectedColor = SkySecondary)
            }
        }

        item {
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
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        if (verticalMode) {
                            Column(horizontalAlignment = Alignment.End, modifier = Modifier.width(140.dp)) {
                                Text(ex.a.toString(), style = MaterialTheme.typography.displayLarge)
                                Text("${ex.operator} ${ex.b}", style = MaterialTheme.typography.displayLarge, color = TealAccent)
                                HorizontalDivider(thickness = 3.dp, color = MaterialTheme.colorScheme.onSurface)
                                Text(
                                    text = picked?.toString() ?: "?",
                                    style = MaterialTheme.typography.displayLarge,
                                    color = if (picked == ex.correctAnswer) SagePrimary else CoralAccent
                                )
                            }
                        } else {
                            Text(ex.prompt, style = MaterialTheme.typography.headlineLarge, color = TealAccent)
                        }
                    }

                    if (ex.a <= 20 && ex.b <= 20) {
                        Spacer(Modifier.height(10.dp))
                        Surface(shape = RoundedCornerShape(14.dp), color = SageContainer, modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text("مُجَسَّمَاتٌ بَصَرِيَّةٌ:", style = MaterialTheme.typography.labelSmall, color = SagePrimary)
                                FlowRow {
                                    repeat(ex.a) { Text("🟢", fontSize = 15.sp) }
                                    Text(if (isAddition) "  ➕  " else "  ➖  ", fontSize = 16.sp)
                                    repeat(ex.b) { Text(if (isAddition) "🔵" else "❌", fontSize = 15.sp) }
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            MathQuizCard(
                exercise = ex,
                picked = picked,
                onPick = { opt ->
                    picked = opt
                    val ok = opt == ex.correctAnswer
                    if (ok) viewModel.audioEngine.playSuccessChime() else viewModel.audioEngine.playTryAgainTone()
                    viewModel.recordOutcome(
                        sectionId = "math",
                        itemId = if (isAddition) "addition" else "subtraction",
                        activityTitle = "حِسَابٌ: ${ex.a} ${ex.operator} ${ex.b}",
                        isCorrect = ok,
                        starsEarned = if (ok) 2 else 0
                    )
                },
                onNext = {
                    ex = if (isAddition) MathCurriculumGenerator.generateAdditionExercise(difficulty, withRegrouping)
                    else MathCurriculumGenerator.generateSubtractionExercise(difficulty, withRegrouping)
                }
            )
        }
    }
}

@Composable
private fun WordProblemsView(difficulty: DifficultyLevel, viewModel: BrotesViewModel) {
    var ex by remember(difficulty) { mutableStateOf(MathCurriculumGenerator.generateWordProblem(difficulty)) }
    var picked by remember(ex.id) { mutableStateOf<Int?>(null) }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = AmberContainer)) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("مِفْتَاحُ الْحَلِّ", style = MaterialTheme.typography.titleMedium, color = AmberTertiary)
                    Text("كَلِمَاتُ «بِالْكَامِلِ / إِضَافِيّاً» تَدُلُّ عَلَى الْجَمْعِ (+). وَكَلِمَاتُ «بَقِيَ / أَعْطَى» تَدُلُّ عَلَى الطَّرْحِ (−).")
                }
            }
        }
        item {
            MathQuizCard(
                exercise = ex,
                picked = picked,
                onPick = { opt ->
                    picked = opt
                    val ok = opt == ex.correctAnswer
                    if (ok) viewModel.audioEngine.playSuccessChime() else viewModel.audioEngine.playTryAgainTone()
                    viewModel.recordOutcome("math", "word_problems", "مَسْأَلَةٌ لَفْظِيَّةٌ", ok, starsEarned = if (ok) 2 else 0)
                },
                onNext = { ex = MathCurriculumGenerator.generateWordProblem(difficulty) }
            )
        }
    }
}

@Composable
private fun DailyMathChallengeView(difficulty: DifficultyLevel, viewModel: BrotesViewModel) {
    var questions by remember(difficulty) { mutableStateOf(MathCurriculumGenerator.generateDailyChallenge(difficulty)) }
    var index by remember(questions) { mutableIntStateOf(0) }
    var score by remember(questions) { mutableIntStateOf(0) }
    var picked by remember(questions, index) { mutableStateOf<Int?>(null) }
    var timerEnabled by remember { mutableStateOf(false) }
    var secondsLeft by remember(questions, index, timerEnabled) { mutableIntStateOf(20) }

    LaunchedEffect(timerEnabled, index, picked) {
        if (timerEnabled && picked == null && index < questions.size) {
            while (secondsLeft > 0) {
                delay(1000)
                secondsLeft--
            }
        }
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = SkyContainer)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                ) {
                    Text("التَّحَدِّي الْيَوْمِيُّ · ${minOf(index + 1, questions.size)}/${questions.size} · النِّقَاطُ: $score", style = MaterialTheme.typography.titleMedium)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Timer, contentDescription = null, modifier = Modifier.size(18.dp))
                        if (timerEnabled) Text(" ${secondsLeft}ث ", style = MaterialTheme.typography.labelLarge)
                        Switch(checked = timerEnabled, onCheckedChange = { timerEnabled = it })
                    }
                }
            }
        }

        if (index < questions.size) {
            val q = questions[index]
            item {
                MathQuizCard(
                    exercise = q,
                    picked = picked,
                    onPick = { opt ->
                        picked = opt
                        val ok = opt == q.correctAnswer
                        if (ok) {
                            score++
                            viewModel.audioEngine.playSuccessChime()
                        } else {
                            viewModel.audioEngine.playTryAgainTone()
                        }
                        if (index == questions.lastIndex) {
                            viewModel.recordOutcome(
                                sectionId = "math",
                                itemId = "daily_challenge",
                                activityTitle = "التَّحَدِّي الْيَوْمِيُّ ($score/${questions.size})",
                                isCorrect = score >= 3,
                                score = (score * 100) / questions.size,
                                maxScore = 100,
                                starsEarned = score
                            )
                        }
                    },
                    onNext = { index++ }
                )
            }
        } else {
            item {
                FeedbackBanner(
                    visible = true,
                    isCorrect = score >= 3,
                    title = "أَنْهَيْتَ التَّحَدِّيَ الْيَوْمِيَّ! $score / ${questions.size}",
                    explanation = "عَمَلٌ رَائِعٌ فِي الْحِسَابِ الذِّهْنِيِّ! يُمْكِنُكَ تَجْرِبَةُ تَحَدٍّ جَدِيدٍ فِي أَيِّ وَقْتٍ."
                )
                Spacer(Modifier.height(10.dp))
                Button(onClick = { questions = MathCurriculumGenerator.generateDailyChallenge(difficulty) }) {
                    Text("تَحَدٍّ يَوْمِيٌّ جَدِيدٌ")
                }
            }
        }
    }
}

@Composable
private fun MathQuizCard(
    exercise: MathExercise,
    picked: Int?,
    onPick: (Int) -> Unit,
    onNext: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(exercise.prompt, style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                exercise.options.forEach { opt ->
                    val isRight = opt == exercise.correctAnswer
                    val isPicked = picked == opt
                    val bg = when {
                        picked == null -> TealContainer
                        isRight -> SageContainer
                        isPicked -> CoralContainer
                        else -> MaterialTheme.colorScheme.surfaceVariant
                    }
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = bg,
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(16.dp))
                            .clickable(enabled = picked == null) { onPick(opt) }
                            .minimumInteractiveComponentSize()
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(14.dp)) {
                            Text(opt.toString(), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
            if (picked != null) {
                Spacer(Modifier.height(10.dp))
                FeedbackBanner(
                    visible = true,
                    isCorrect = picked == exercise.correctAnswer,
                    title = if (picked == exercise.correctAnswer) "إِجَابَةٌ صَحِيحَةٌ! ⭐" else "قَرِيبٌ جِدّاً!",
                    explanation = exercise.explanation
                )
                Spacer(Modifier.height(10.dp))
                Button(
                    onClick = onNext,
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = TealAccent),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("الْمَسْأَلَةُ التَّالِيَةُ")
                }
            }
        }
    }
}
