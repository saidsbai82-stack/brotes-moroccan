package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import com.example.data.model.ArabicLetter
import com.example.data.model.VowelVariant
import com.example.data.model.WordExample
import com.example.data.model.WordPosition
import com.example.ui.components.ArabicText
import com.example.ui.components.BrotesTopBar
import com.example.ui.components.FeedbackBanner
import com.example.ui.components.ListenButton
import com.example.ui.components.PillChip
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.AmberTertiary
import com.example.ui.theme.CairoFontFamily
import com.example.ui.theme.CoralContainer
import com.example.ui.theme.LavenderContainer
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SkySecondary
import com.example.ui.theme.SuccessGreen
import com.example.viewmodel.BrotesViewModel
import com.example.data.content.ContentPack
import com.example.ui.components.AssetImage

private enum class LetterTab(val label: String) {
    SHAPES("التَّعَرُّفُ وَالْأَشْكَالُ"),
    VOWELS("الْحَرَكَاتُ الْقَصِيرَةُ"),
    MADD_TANWEEN("الْمُدُودُ وَالتَّنْوِينُ"),
    DICTIONARY("الْقَامُوسُ الْمُصَوَّرُ"),
    EXERCISES("التَّمَارِينُ التَّفَاعُلِيَّةُ")
}

private enum class ArabicExType(val label: String) {
    IDENTIFY_LETTER("١. تَمْيِيزُ الْحَرْفِ"),
    FIND_IN_WORD("٢. ابْحَثْ فِي الْكَلِمَةِ"),
    POSITION("٣. مَوْقِعُ الْحَرْفِ"),
    MATCH_IMAGE("٤. الْحَرْفُ وَالصُّورَةُ"),
    LISTEN_SELECT("٥. اسْتَمِعْ وَاخْتَرْ"),
    MISSING_LETTER("٦. الْحَرْفُ النَّاقِصُ")
}

@Composable
fun ArabicLettersScreen(
    viewModel: BrotesViewModel,
    onBack: () -> Unit,
    onOpenWriting: (String) -> Unit
) {
    val activeProfile by viewModel.activeProfile.collectAsStateWithLifecycle()
    val masteredIds by viewModel.masteredArabicLetterIds.collectAsStateWithLifecycle()
    var selectedLetter by remember { mutableStateOf<ArabicLetter?>(null) }

    BackHandler(enabled = selectedLetter != null) {
        selectedLetter = null
    }

    Scaffold(
        topBar = {
            BrotesTopBar(
                title = selectedLetter?.let { "حَرْفُ ${it.nameAr}" } ?: "الْحُرُوفُ الْعَرَبِيَّةُ",
                subtitle = selectedLetter?.let { "الْحَرْفُ ${it.order} مِنْ ٢٨" } ?: "تَمَّ إِتْقَانُ ${masteredIds.size} مِنْ ٢٨ حَرْفاً",
                onBack = {
                    if (selectedLetter != null) selectedLetter = null else onBack()
                },
                stars = activeProfile?.totalStars,
                accentColor = SagePrimary
            )
        }
    ) { padding ->
        if (selectedLetter == null) {
            ArabicAlphabetGridView(
                modifier = Modifier.padding(padding),
                masteredIds = masteredIds,
                onSelectLetter = { letter ->
                    viewModel.audioEngine.playTapPop()
                    viewModel.audioEngine.speak(letter.nameAr, "ar", "ar_name_${letter.id}", letter.id)
                    selectedLetter = letter
                }
            )
        } else {
            ArabicLetterDetailView(
                modifier = Modifier.padding(padding),
                letter = selectedLetter!!,
                isMastered = selectedLetter!!.id in masteredIds,
                viewModel = viewModel,
                onOpenWriting = { onOpenWriting(selectedLetter!!.id) },
                onMarkMastered = {
                    viewModel.audioEngine.playStarFanfare()
                    viewModel.recordOutcome(
                        sectionId = "arabic_letters",
                        itemId = selectedLetter!!.id,
                        activityTitle = "إِتْقَانُ حَرْفِ ${selectedLetter!!.nameAr}",
                        isCorrect = true,
                        score = 100,
                        maxScore = 100,
                        starsEarned = 3,
                        markMastered = true
                    )
                }
            )
        }
    }
}

@Composable
private fun ArabicAlphabetGridView(
    modifier: Modifier = Modifier,
    masteredIds: Set<String>,
    onSelectLetter: (ArabicLetter) -> Unit
) {
    val letters = ArabicAlphabetCatalog.allLetters
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = SageContainer),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "تَقَدُّمُ الْأَبْجَدِيَّةِ",
                        style = MaterialTheme.typography.titleMedium,
                        color = SagePrimary
                    )
                    Text(
                        text = "${masteredIds.size} / ٢٨",
                        style = MaterialTheme.typography.titleMedium,
                        color = SagePrimary
                    )
                }
                Spacer(Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { masteredIds.size / 28f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    color = SagePrimary,
                    trackColor = Color.White.copy(alpha = 0.7f)
                )
                Spacer(Modifier.height(6.dp))
                ArabicText(
                    text = "اِضْغَطْ عَلَى أَيِّ حَرْفٍ لِتَعَلُّمِ نُطْقِهِ وَأَشْكَالِهِ وَالْكَلِمَاتِ",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 86.dp),
            contentPadding = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(letters, key = { it.id }) { letter ->
                val mastered = letter.id in masteredIds
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (mastered) SageContainer else MaterialTheme.colorScheme.surface
                    ),
                    border = BorderStroke(
                        width = if (mastered) 2.dp else 1.dp,
                        color = if (mastered) SagePrimary else MaterialTheme.colorScheme.outline
                    ),
                    modifier = Modifier
                        .clickable { onSelectLetter(letter) }
                        .minimumInteractiveComponentSize()
                        .testTag("arabic_letter_card_${letter.id}")
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp)
                    ) {
                        if (mastered) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = "مُتْقَنٌ",
                                tint = SuccessGreen,
                                modifier = Modifier
                                    .size(18.dp)
                                    .align(Alignment.TopEnd)
                            )
                        }
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = letter.displayLetter,
                                fontFamily = CairoFontFamily,
                                fontSize = 36.sp,
                                fontWeight = FontWeight.Bold,
                                color = SagePrimary
                            )
                            Text(
                                text = letter.nameAr,
                                fontFamily = CairoFontFamily,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ArabicLetterDetailView(
    modifier: Modifier = Modifier,
    letter: ArabicLetter,
    isMastered: Boolean,
    viewModel: BrotesViewModel,
    onOpenWriting: () -> Unit,
    onMarkMastered: () -> Unit
) {
    var activeTab by remember(letter.id) { mutableStateOf(LetterTab.SHAPES) }
    val narration by viewModel.narrationState.collectAsStateWithLifecycle()

    Column(modifier = modifier.fillMaxSize()) {
        Card(
            shape = RoundedCornerShape(26.dp),
            colors = CardDefaults.cardColors(containerColor = SageContainer),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(16.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = Color.White,
                    shadowElevation = 2.dp,
                    modifier = Modifier.size(92.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        ArabicText(
                            text = letter.displayLetter,
                            fontSize = 54.sp,
                            fontWeight = FontWeight.Bold,
                            color = SagePrimary
                        )
                    }
                }
                Spacer(Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    ArabicText(
                        text = "حَرْفُ ${letter.nameAr}",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "صَوْتُ الْحَرْفِ: ${letter.phoneticSpeech}",
                        style = MaterialTheme.typography.bodyLarge,
                        color = SagePrimary
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        ListenButton(
                            label = "اسْمُ الْحَرْفِ",
                            isSpeaking = narration.activeTag == "name_${letter.id}",
                            onClick = {
                                viewModel.audioEngine.speak(
                                    text = letter.nameAr,
                                    languageCode = "ar",
                                    audioKey = "ar_name_${letter.id}",
                                    tag = "name_${letter.id}"
                                )
                            }
                        )
                        ListenButton(
                            label = "صَوْتُهُ",
                            isSpeaking = narration.activeTag == "sound_${letter.id}",
                            containerColor = SkyContainer,
                            contentColor = SkySecondary,
                            onClick = {
                                viewModel.audioEngine.speak(
                                    text = letter.phoneticSpeech,
                                    languageCode = "ar",
                                    audioKey = "ar_sound_${letter.id}",
                                    tag = "sound_${letter.id}"
                                )
                            }
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(10.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(LetterTab.entries) { tab ->
                PillChip(
                    text = tab.label,
                    selected = activeTab == tab,
                    onClick = { activeTab = tab },
                    selectedColor = SagePrimary
                )
            }
        }

        Spacer(Modifier.height(10.dp))

        Box(modifier = Modifier.weight(1f)) {
            when (activeTab) {
                LetterTab.SHAPES -> ShapesAndRecognitionTab(
                    letter = letter,
                    isMastered = isMastered,
                    onSpeak = { txt, key -> viewModel.audioEngine.speak(txt, "ar", key, key) },
                    onOpenWriting = onOpenWriting,
                    onMarkMastered = onMarkMastered
                )
                LetterTab.VOWELS -> VowelsTab(
                    title = "الْحَرَكَاتُ الْقَصِيرَةُ",
                    subtitle = "اِضْغَطْ عَلَى كُلِّ حَرَكَةٍ لِلِاسْتِمَاعِ إِلَى نُطْقِهَا مَعَ الْمِثَالِ.",
                    items = letter.shortVowels,
                    onSpeak = { txt, key -> viewModel.audioEngine.speak(txt, "ar", key, key) }
                )
                LetterTab.MADD_TANWEEN -> MaddAndTanweenTab(
                    longVowels = letter.longVowels,
                    tanween = letter.tanween,
                    onSpeak = { txt, key -> viewModel.audioEngine.speak(txt, "ar", key, key) }
                )
                LetterTab.DICTIONARY -> IllustratedDictionaryTab(
                    letter = letter,
                    onSpeak = { txt, key -> viewModel.audioEngine.speak(txt, "ar", key, key) }
                )
                LetterTab.EXERCISES -> ArabicLetterExercisesTab(
                    letter = letter,
                    viewModel = viewModel
                )
            }
        }
    }
}

@Composable
private fun ShapesAndRecognitionTab(
    letter: ArabicLetter,
    isMastered: Boolean,
    onSpeak: (String, String) -> Unit,
    onOpenWriting: () -> Unit,
    onMarkMastered: () -> Unit
) {
    val forms = listOf(
        Triple("مُنْفَصِلٌ", letter.forms.isolated, "Isolated"),
        Triple("أَوَّلُ الْكَلِمَةِ", letter.forms.initial, "Initial"),
        Triple("وَسَطُ الْكَلِمَةِ", letter.forms.medial, "Medial"),
        Triple("آخِرٌ مُتَّصِلٌ", letter.forms.finalConnected, "Final Connected"),
        Triple("آخِرٌ مُنْفَصِلٌ", letter.forms.finalIsolated, "Final Isolated")
    )

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("كَيْفَ يَتَغَيَّرُ شَكْلُ حَرْفِ ${letter.nameAr}؟", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(6.dp))
                    ArabicText(text = letter.forms.shapeExplanationAr, fontSize = 18.sp, color = SagePrimary)
                }
            }
        }

        item {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                forms.take(3).forEach { (label, shape, key) ->
                    ShapeCard(
                        label = label,
                        shape = shape,
                        onClick = { onSpeak(letter.phoneticSpeech, "shape_${letter.id}_$key") },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                forms.drop(3).forEach { (label, shape, key) ->
                    ShapeCard(
                        label = label,
                        shape = shape,
                        onClick = { onSpeak(letter.phoneticSpeech, "shape_${letter.id}_$key") },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = AmberContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("تَدَرَّبْ عَلَى كِتَابَةِ حَرْفِ ${letter.nameAr}", style = MaterialTheme.typography.titleMedium, color = AmberTertiary)
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = onOpenWriting,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Filled.Edit, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("تَدْرِيبُ الْكِتَابَةِ")
                        }
                        OutlinedButton(
                            onClick = onMarkMastered,
                            enabled = !isMastered,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (isMastered) "تَمَّ الْإِتْقَانُ!" else "أَتْقَنْتُ الْحَرْفَ")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ShapeCard(
    label: String,
    shape: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = modifier.clickable(onClick = onClick)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            ArabicText(
                text = shape,
                fontSize = 38.sp,
                fontWeight = FontWeight.Bold,
                color = SagePrimary
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun VowelsTab(
    title: String,
    subtitle: String,
    items: List<VowelVariant>,
    onSpeak: (String, String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(title, style = MaterialTheme.typography.titleMedium, color = SagePrimary)
            Spacer(Modifier.height(4.dp))
            Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        items(items) { v ->
            VowelCard(variant = v, containerColor = SkyContainer, accent = SkySecondary, onSpeak = onSpeak)
        }
    }
}

@Composable
private fun MaddAndTanweenTab(
    longVowels: List<VowelVariant>,
    tanween: List<VowelVariant>,
    onSpeak: (String, String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("الْحُرُوفُ مَعَ الْمُدُودِ", style = MaterialTheme.typography.titleMedium, color = SagePrimary)
        }
        items(longVowels) { v ->
            VowelCard(variant = v, containerColor = SageContainer, accent = SagePrimary, onSpeak = onSpeak)
        }
        item {
            Spacer(Modifier.height(4.dp))
            Text("التَّنْوِينُ (فَتْحٌ وَضَمٌّ وَكَسْرٌ)", style = MaterialTheme.typography.titleMedium, color = AmberTertiary)
        }
        items(tanween) { v ->
            VowelCard(variant = v, containerColor = AmberContainer, accent = AmberTertiary, onSpeak = onSpeak)
        }
    }
}

@Composable
private fun VowelCard(
    variant: VowelVariant,
    containerColor: Color,
    accent: Color,
    onSpeak: (String, String) -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSpeak(variant.audioText, "vowel_${variant.symbol}") }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(14.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(containerColor)
            ) {
                ArabicText(
                    text = variant.symbol,
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Bold,
                    color = accent
                )
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                ArabicText(text = variant.labelAr, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("مِثَالٌ: ${variant.exampleWord}", style = MaterialTheme.typography.bodyLarge, color = accent)
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                contentDescription = "استمع",
                tint = accent,
                modifier = Modifier.size(26.dp)
            )
        }
    }
}

@Composable
private fun IllustratedDictionaryTab(
    letter: ArabicLetter,
    onSpeak: (String, String) -> Unit
) {
    var selectedPos by remember { mutableStateOf<WordPosition?>(null) }
    val filtered = when (selectedPos) {
        WordPosition.INITIAL -> letter.initialWords
        WordPosition.MEDIAL -> letter.medialWords
        WordPosition.FINAL -> letter.finalWords
        null -> letter.allWords
    }

    Column(modifier = Modifier.fillMaxSize()) {
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                PillChip("كُلُّ الْكَلِمَاتِ (٩)", selectedPos == null, { selectedPos = null }, selectedColor = SagePrimary)
            }
            items(WordPosition.entries) { pos ->
                PillChip(pos.labelAr, selectedPos == pos, { selectedPos = pos }, selectedColor = SagePrimary)
            }
        }
        Spacer(Modifier.height(10.dp))
        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(filtered, key = { it.audioKey }) { word ->
                WordDictionaryCard(word = word, onSpeak = onSpeak)
            }
        }
    }
}

@Composable
private fun WordDictionaryCard(
    word: WordExample,
    onSpeak: (String, String) -> Unit
) {
    val badgeColor = when (word.position) {
        WordPosition.INITIAL -> SageContainer
        WordPosition.MEDIAL -> SkyContainer
        WordPosition.FINAL -> LavenderContainer
    }
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSpeak(word.word, word.audioKey) }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(14.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(badgeColor)
            ) {
                val packContext = androidx.compose.ui.platform.LocalContext.current
                val wordPicture = androidx.compose.runtime.remember(word.word) {
                    ContentPack.get(packContext).wordImagePath(word.word)
                }
                if (wordPicture != null) {
                    AssetImage(
                        wordPicture,
                        Modifier.fillMaxSize().padding(2.dp),
                        contentDescription = word.meaning
                    )
                } else {
                    Text(word.emoji, fontSize = 30.sp)
                }
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                ArabicText(text = word.word, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text(
                    text = "مَوْقِعُ الْحَرْفِ: ${word.position.labelAr}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                contentDescription = "نطق ${word.word}",
                tint = SagePrimary,
                modifier = Modifier.size(26.dp)
            )
        }
    }
}

@Composable
private fun ArabicLetterExercisesTab(
    letter: ArabicLetter,
    viewModel: BrotesViewModel
) {
    var exType by remember(letter.id) { mutableStateOf(ArabicExType.IDENTIFY_LETTER) }
    var round by remember(letter.id, exType) { mutableIntStateOf(0) }
    var selectedOpt by remember(letter.id, exType, round) { mutableStateOf<Int?>(null) }

    val allLetters = ArabicAlphabetCatalog.allLetters
    val distractors = remember(letter.id, round) {
        allLetters.filter { it.id != letter.id }.shuffled().take(3)
    }

    data class ExData(
        val title: String,
        val prompt: String,
        val displayAr: String,
        val emoji: String,
        val audioPrompt: String?,
        val options: List<String>,
        val correctIdx: Int,
        val explanation: String
    )

    val exData = remember(letter.id, exType, round) {
        when (exType) {
            ArabicExType.IDENTIFY_LETTER -> {
                val opts = (listOf(letter.displayLetter) + distractors.map { it.displayLetter }).shuffled()
                ExData(
                    title = "تَمْيِيزُ حَرْفِ ${letter.nameAr}",
                    prompt = "اِضْغَطْ عَلَى حَرْفِ ${letter.nameAr}:",
                    displayAr = letter.nameAr,
                    emoji = "🔎",
                    audioPrompt = letter.nameAr,
                    options = opts,
                    correctIdx = opts.indexOf(letter.displayLetter),
                    explanation = "الْحَرْفُ ${letter.displayLetter} هُوَ حَرْفُ ${letter.nameAr}."
                )
            }
            ArabicExType.FIND_IN_WORD -> {
                val targetWord = letter.allWords.random()
                val otherWords = allLetters.filter { it.id != letter.id && !it.initialWords.first().word.contains(letter.baseChar) }
                    .shuffled().take(2).map { it.initialWords.first().word }
                val opts = (listOf(targetWord.word) + otherWords).shuffled()
                ExData(
                    title = "اِبْحَثْ عَنْ حَرْفِ ${letter.displayLetter}",
                    prompt = "أَيُّ كَلِمَةٍ تَحْتَوِي عَلَى حَرْفِ ${letter.displayLetter} (${letter.nameAr})؟",
                    displayAr = letter.displayLetter,
                    emoji = "📖",
                    audioPrompt = letter.nameAr,
                    options = opts,
                    correctIdx = opts.indexOf(targetWord.word),
                    explanation = "كَلِمَةُ ${targetWord.word} تَحْتَوِي عَلَى حَرْفِ ${letter.displayLetter} ${targetWord.position.labelAr}."
                )
            }
            ArabicExType.POSITION -> {
                val sample = when (round % 3) {
                    0 -> letter.initialWords.first()
                    1 -> letter.medialWords.first()
                    else -> letter.finalWords.first()
                }
                val opts = listOf("فِي الْبِدَايَةِ", "فِي الْوَسَطِ", "فِي النِّهَايَةِ")
                val idx = when (sample.position) {
                    WordPosition.INITIAL -> 0
                    WordPosition.MEDIAL -> 1
                    WordPosition.FINAL -> 2
                }
                ExData(
                    title = "أَيْنَ يَقَعُ حَرْفُ ${letter.displayLetter}؟",
                    prompt = "أَيْنَ يَقَعُ حَرْفُ ${letter.displayLetter} فِي كَلِمَةِ «${sample.word}»؟",
                    displayAr = sample.word,
                    emoji = sample.emoji,
                    audioPrompt = sample.word,
                    options = opts,
                    correctIdx = idx,
                    explanation = "فِي كَلِمَةِ ${sample.word} يَقَعُ حَرْفُ ${letter.displayLetter} ${sample.position.labelAr}."
                )
            }
            ArabicExType.MATCH_IMAGE -> {
                val correctWord = letter.initialWords[round % letter.initialWords.size]
                val wrongWords = distractors.take(2).map { it.initialWords.first() }
                val mixed = (listOf(correctWord) + wrongWords).shuffled()
                ExData(
                    title = "طَابِقِ الصُّورَةَ بِالْحَرْفِ ${letter.displayLetter}",
                    prompt = "أَيُّ كَلِمَةٍ مُصَوَّرَةٍ تَبْدَأُ بِحَرْفِ ${letter.displayLetter} (${letter.nameAr})؟",
                    displayAr = letter.displayLetter,
                    emoji = "🖼️",
                    audioPrompt = letter.phoneticSpeech,
                    options = mixed.map { "${it.emoji} ${it.word}" },
                    correctIdx = mixed.indexOf(correctWord),
                    explanation = "${correctWord.emoji} ${correctWord.word} تَبْدَأُ بِحَرْفِ ${letter.displayLetter}."
                )
            }
            ArabicExType.LISTEN_SELECT -> {
                val opts = (listOf(letter.displayLetter) + distractors.map { it.displayLetter }).shuffled()
                ExData(
                    title = "اِسْتَمِعْ وَاخْتَرِ الْحَرْفَ",
                    prompt = "اِضْغَطْ عَلَى «اِسْتَمِعْ» ثُمَّ اخْتَرِ الْحَرْفَ الصَّحِيحَ!",
                    displayAr = "🎧",
                    emoji = "🔊",
                    audioPrompt = letter.phoneticSpeech,
                    options = opts,
                    correctIdx = opts.indexOf(letter.displayLetter),
                    explanation = "الصَّوْتُ ${letter.phoneticSpeech} هُوَ لِحَرْفِ ${letter.displayLetter} (${letter.nameAr})."
                )
            }
            ArabicExType.MISSING_LETTER -> {
                val w = letter.initialWords[round % letter.initialWords.size]
                val masked = if (w.word.length > 1) "ـ" + w.word.substring(1) else "ـ"
                val opts = (listOf(letter.displayLetter) + distractors.map { it.displayLetter }).shuffled()
                ExData(
                    title = "أَكْمِلِ الْحَرْفَ النَّاقِصَ",
                    prompt = "أَكْمِلِ الْكَلِمَةَ الْمُنَاسِبَةَ لِـ ${w.emoji}:",
                    displayAr = masked,
                    emoji = w.emoji,
                    audioPrompt = w.word,
                    options = opts,
                    correctIdx = opts.indexOf(letter.displayLetter),
                    explanation = "إِضَافَةُ حَرْفِ ${letter.displayLetter} تُكْمِلُ كَلِمَةَ ${w.word}."
                )
            }
        }
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(ArabicExType.entries) { t ->
                    PillChip(t.label, exType == t, { exType = t }, selectedColor = SkySecondary)
                }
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
                    Text(exData.title, style = MaterialTheme.typography.titleMedium, color = SkySecondary)
                    Spacer(Modifier.height(6.dp))
                    Text(exData.prompt, style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(12.dp))
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = CoralContainer
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 14.dp)
                        ) {
                            Text(exData.emoji, fontSize = 32.sp)
                            Spacer(Modifier.width(12.dp))
                            ArabicText(text = exData.displayAr, fontSize = 36.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    if (exData.audioPrompt != null) {
                        Spacer(Modifier.height(10.dp))
                        ListenButton(
                            label = "اِسْتَمِعْ",
                            onClick = { viewModel.audioEngine.speak(exData.audioPrompt, "ar") }
                        )
                    }
                    Spacer(Modifier.height(14.dp))
                    exData.options.forEachIndexed { idx, opt ->
                        val picked = selectedOpt == idx
                        val isCorrect = idx == exData.correctIdx
                        val bg = when {
                            selectedOpt == null -> MaterialTheme.colorScheme.surfaceVariant
                            isCorrect -> SageContainer
                            picked -> CoralContainer
                            else -> MaterialTheme.colorScheme.surfaceVariant
                        }
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = bg,
                            border = BorderStroke(
                                1.5.dp,
                                if (picked) (if (isCorrect) SagePrimary else MaterialTheme.colorScheme.error) else MaterialTheme.colorScheme.outline
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .clickable(enabled = selectedOpt == null) {
                                    selectedOpt = idx
                                    val ok = idx == exData.correctIdx
                                    if (ok) viewModel.audioEngine.playSuccessChime() else viewModel.audioEngine.playTryAgainTone()
                                    viewModel.recordOutcome(
                                        sectionId = "arabic_letters",
                                        itemId = letter.id,
                                        activityTitle = "${exData.title} (${letter.nameAr})",
                                        isCorrect = ok,
                                        starsEarned = if (ok) 1 else 0
                                    )
                                }
                                .minimumInteractiveComponentSize()
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(14.dp)
                            ) {
                                ArabicText(text = opt, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
        if (selectedOpt != null) {
            item {
                val ok = selectedOpt == exData.correctIdx
                FeedbackBanner(
                    visible = true,
                    isCorrect = ok,
                    title = if (ok) "أَحْسَنْتَ! (+١ ⭐)" else "حَاوِلْ مَرَّةً أُخْرَى!",
                    explanation = exData.explanation
                )
                Spacer(Modifier.height(10.dp))
                Button(
                    onClick = { round++ },
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SagePrimary),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("السُّؤَالُ التَّالِي")
                }
            }
        }
    }
}
