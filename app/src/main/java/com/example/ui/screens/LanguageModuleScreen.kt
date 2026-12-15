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
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.curriculum.EnglishCurriculumData
import com.example.data.curriculum.FrenchCurriculumData
import com.example.data.curriculum.SpanishCurriculumData
import com.example.data.model.DifficultyLevel
import com.example.data.model.LanguageAlphabetLetter
import com.example.data.model.LanguageVocabItem
import com.example.data.model.ReadingText
import com.example.data.model.Story
import com.example.data.model.SyllablePattern
import com.example.data.model.VocabCategory
import com.example.ui.components.BrotesTopBar
import com.example.ui.components.FeedbackBanner
import com.example.ui.components.ListenButton
import com.example.ui.components.PillChip
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.CoralAccent
import com.example.ui.theme.CoralContainer
import com.example.ui.theme.LavenderAccent
import com.example.ui.theme.LavenderContainer
import com.example.ui.theme.RoseAccent
import com.example.ui.theme.RoseContainer
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SkySecondary
import com.example.viewmodel.BrotesViewModel

private enum class LanguageTab(val label: String) {
    ALPHABET("الْأَبْجَدِيَّةُ"),
    SYLLABLES("الْمَقَاطِعُ وَالصَّوْتِيَّاتُ"),
    VOCABULARY("الْمُفْرَدَاتُ"),
    LISTENING("الِاسْتِمَاعُ"),
    STORIES("الْقِصَصُ"),
    READING("١٦ نَصّاً"),
    GAMES("الْأَلْعَابُ")
}

@Composable
fun LanguageModuleScreen(
    viewModel: BrotesViewModel,
    languageCode: String, // "fr", "es", "en"
    onBack: () -> Unit
) {
    val activeProfile by viewModel.activeProfile.collectAsStateWithLifecycle()
    val customContent by viewModel.customContent.collectAsStateWithLifecycle()

    val (moduleTitle, accent, container) = when (languageCode) {
        "fr" -> Triple("اللُّغَةُ الْفَرَنْسِيَّةُ · Français", SkySecondary, SkyContainer)
        "es" -> Triple("اللُّغَةُ الْإِسْبَانِيَّةُ · Español", CoralAccent, CoralContainer)
        else -> Triple("اللُّغَةُ الْإِنْجِلِيزِيَّةُ · English", RoseAccent, RoseContainer)
    }

    val alphabet: List<LanguageAlphabetLetter> = when (languageCode) {
        "fr" -> FrenchCurriculumData.alphabet
        "es" -> SpanishCurriculumData.alphabet
        else -> EnglishCurriculumData.alphabet
    }
    val syllables: List<SyllablePattern> = when (languageCode) {
        "fr" -> FrenchCurriculumData.syllables
        "es" -> SpanishCurriculumData.syllables
        else -> EnglishCurriculumData.syllables
    }
    val vocabulary = remember(languageCode, customContent) { viewModel.getAllVocabulary(languageCode) }
    val stories = remember(languageCode, customContent) { viewModel.getAllStories(languageCode) }
    val readingTexts = remember(languageCode, customContent) { viewModel.getAllReadingTexts(languageCode) }

    var activeTab by remember { mutableStateOf(LanguageTab.ALPHABET) }
    var activeReadingText by remember { mutableStateOf<ReadingText?>(null) }
    var activeStory by remember { mutableStateOf<Story?>(null) }

    BackHandler(enabled = activeReadingText != null || activeStory != null) {
        viewModel.audioEngine.stopNarration()
        activeReadingText = null
        activeStory = null
    }

    DisposableEffect(Unit) {
        onDispose { viewModel.audioEngine.stopNarration() }
    }

    Scaffold(
        topBar = {
            BrotesTopBar(
                title = activeReadingText?.title ?: activeStory?.title ?: moduleTitle,
                subtitle = "${alphabet.size} حَرْفاً · ${readingTexts.size} نَصّاً · ${vocabulary.size} كَلِمَةً",
                onBack = {
                    viewModel.audioEngine.stopNarration()
                    when {
                        activeReadingText != null -> activeReadingText = null
                        activeStory != null -> activeStory = null
                        else -> onBack()
                    }
                },
                stars = activeProfile?.totalStars,
                accentColor = accent
            )
        }
    ) { padding ->
        if (activeReadingText != null) {
            ReadingDetailView(
                modifier = Modifier.padding(padding),
                text = activeReadingText!!,
                viewModel = viewModel
            )
        } else if (activeStory != null) {
            EmbeddedStoryViewer(
                modifier = Modifier.padding(padding),
                story = activeStory!!,
                accent = accent,
                viewModel = viewModel
            )
        } else {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
            ) {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(LanguageTab.entries) { tab ->
                        PillChip(tab.label, activeTab == tab, { activeTab = tab }, selectedColor = accent)
                    }
                }
                Spacer(Modifier.height(10.dp))

                when (activeTab) {
                    LanguageTab.ALPHABET -> LanguageAlphabetTab(alphabet, languageCode, accent, container, viewModel)
                    LanguageTab.SYLLABLES -> LanguageSyllablesTab(syllables, languageCode, accent, container, viewModel)
                    LanguageTab.VOCABULARY -> LanguageVocabTab(vocabulary, languageCode, accent, container, viewModel)
                    LanguageTab.LISTENING -> LanguageListeningTab(alphabet, vocabulary, languageCode, accent, viewModel)
                    LanguageTab.STORIES -> LanguageStoriesListTab(stories, accent, container) { activeStory = it }
                    LanguageTab.READING -> LanguageReadingListTab(readingTexts, accent, container) { activeReadingText = it }
                    LanguageTab.GAMES -> LanguageQuizGameTab(vocabulary, languageCode, accent, viewModel)
                }
            }
        }
    }
}

@Composable
private fun LanguageAlphabetTab(
    alphabet: List<LanguageAlphabetLetter>,
    languageCode: String,
    accent: Color,
    container: Color,
    viewModel: BrotesViewModel
) {
    var filterMode by remember { mutableStateOf("all") } // all, vowels, consonants
    var selectedLetter by remember { mutableStateOf(alphabet.first()) }
    val filtered = when (filterMode) {
        "vowels" -> alphabet.filter { it.isVowel }
        "consonants" -> alphabet.filter { !it.isVowel }
        else -> alphabet
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = container),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(14.dp)
            ) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    Surface(shape = RoundedCornerShape(18.dp), color = Color.White, modifier = Modifier.size(76.dp)) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("${selectedLetter.upper} ${selectedLetter.lower}", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = accent)
                        }
                    }
                }
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "الِاسْمُ: ${selectedLetter.letterName} · الصَّوْتُ: ${selectedLetter.phoneticSound}",
                        style = MaterialTheme.typography.titleMedium,
                        color = accent
                    )
                    Text(
                        text = "${selectedLetter.exampleEmoji} ${selectedLetter.exampleWord} (${selectedLetter.exampleMeaning})",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    if (selectedLetter.specialNote.isNotBlank()) {
                        Text(selectedLetter.specialNote, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                ListenButton("اِسْتَمِعْ", onClick = {
                    viewModel.audioEngine.speak(selectedLetter.speechText, languageCode)
                })
            }
        }

        Spacer(Modifier.height(8.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            PillChip("الْكُلُّ (${alphabet.size})", filterMode == "all", { filterMode = "all" }, selectedColor = accent)
            PillChip("حُرُوفُ الْعِلَّةِ", filterMode == "vowels", { filterMode = "vowels" }, selectedColor = SagePrimary)
            PillChip("السَّاكِنَةُ", filterMode == "consonants", { filterMode = "consonants" }, selectedColor = SkySecondary)
        }
        Spacer(Modifier.height(8.dp))

        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 84.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filtered, key = { it.upper }) { item ->
                    val isSel = selectedLetter.upper == item.upper
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSel) container else MaterialTheme.colorScheme.surface
                        ),
                        border = BorderStroke(if (isSel) 2.dp else 1.dp, if (isSel) accent else MaterialTheme.colorScheme.outline),
                        modifier = Modifier.clickable {
                            selectedLetter = item
                            viewModel.audioEngine.speak(item.speechText, languageCode)
                        }
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp)
                        ) {
                            Text("${item.upper}${item.lower}", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = accent)
                            Text(if (item.isVowel) "عِلَّةٌ" else "سَاكِنٌ", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LanguageSyllablesTab(
    syllables: List<SyllablePattern>,
    languageCode: String,
    accent: Color,
    container: Color,
    viewModel: BrotesViewModel
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(syllables) { s ->
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { viewModel.audioEngine.speak("${s.pattern}. ${s.exampleWord}", languageCode) }
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(14.dp)) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(container)
                    ) {
                        Text(s.emoji, fontSize = 28.sp)
                    }
                    Spacer(Modifier.width(12.dp))
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(s.pattern, style = MaterialTheme.typography.titleMedium, color = accent)
                            Text("${s.pronunciationHint} · ${s.exampleWord} (${s.exampleMeaning})", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                    Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "اِسْتَمِعْ", tint = accent)
                }
            }
        }
    }
}

@Composable
private fun LanguageVocabTab(
    vocabulary: List<LanguageVocabItem>,
    languageCode: String,
    accent: Color,
    container: Color,
    viewModel: BrotesViewModel
) {
    var selectedCat by remember { mutableStateOf<VocabCategory?>(null) }
    val filtered = if (selectedCat == null) vocabulary else vocabulary.filter { it.category == selectedCat }

    Column(modifier = Modifier.fillMaxSize()) {
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                PillChip("الْكُلُّ (${vocabulary.size})", selectedCat == null, { selectedCat = null }, selectedColor = accent)
            }
            items(VocabCategory.entries) { cat ->
                val catLabel = when (languageCode) {
                    "fr" -> "${cat.emoji} ${cat.labelNativeFr}"
                    "es" -> "${cat.emoji} ${cat.labelNativeEs}"
                    else -> "${cat.emoji} ${cat.labelEn}"
                }
                PillChip(catLabel, selectedCat == cat, { selectedCat = cat }, selectedColor = accent)
            }
        }
        Spacer(Modifier.height(8.dp))
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(filtered, key = { it.id }) { v ->
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.audioEngine.speak("${v.word}. ${v.exampleSentence}", languageCode) }
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(14.dp)) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(56.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(container)
                        ) {
                            Text(v.emoji, fontSize = 28.sp)
                        }
                        Spacer(Modifier.width(12.dp))
                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("${v.word} · ${v.translation}", style = MaterialTheme.typography.titleMedium, color = accent)
                                Text(v.exampleSentence, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                        Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "اِسْتَمِعْ", tint = accent)
                    }
                }
            }
        }
    }
}

@Composable
private fun LanguageListeningTab(
    alphabet: List<LanguageAlphabetLetter>,
    vocabulary: List<LanguageVocabItem>,
    languageCode: String,
    accent: Color,
    viewModel: BrotesViewModel
) {
    var modeLetters by remember { mutableStateOf(true) }
    var round by remember { mutableIntStateOf(0) }
    var picked by remember(modeLetters, round) { mutableStateOf<String?>(null) }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PillChip("تَمْيِيزُ الْحُرُوفِ", modeLetters, { modeLetters = true; round++ }, selectedColor = accent)
                PillChip("تَمْيِيزُ الْكَلِمَاتِ", !modeLetters, { modeLetters = false; round++ }, selectedColor = accent)
            }
        }
        item {
            if (modeLetters) {
                val target = remember(round) { alphabet.random() }
                val opts = remember(round) { (listOf(target) + alphabet.filter { it.upper != target.upper }.shuffled().take(3)).shuffled() }
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth().padding(18.dp)) {
                        Text("اِسْتَمِعْ وَاخْتَرِ الْحَرْفَ الصَّحِيحَ!", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(8.dp))
                        ListenButton("تَشْغِيلُ الصَّوْتِ", onClick = { viewModel.audioEngine.speak(target.speechText, languageCode) })
                        Spacer(Modifier.height(12.dp))
                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                opts.forEach { o ->
                                    val ok = o.upper == target.upper
                                    Surface(
                                        shape = RoundedCornerShape(16.dp),
                                        color = when {
                                            picked == null -> AmberContainer
                                            ok -> SageContainer
                                            picked == o.upper -> CoralContainer
                                            else -> MaterialTheme.colorScheme.surfaceVariant
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .clickable(enabled = picked == null) {
                                                picked = o.upper
                                                if (ok) viewModel.audioEngine.playSuccessChime() else viewModel.audioEngine.playTryAgainTone()
                                                viewModel.recordOutcome(languageCode, "listen_${o.upper}", "اِسْتِمَاعٌ ($languageCode)", ok, starsEarned = if (ok) 1 else 0)
                                            }
                                            .minimumInteractiveComponentSize()
                                    ) {
                                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(14.dp)) {
                                            Text("${o.upper}${o.lower}", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }
                        if (picked != null) {
                            Spacer(Modifier.height(10.dp))
                            FeedbackBanner(true, picked == target.upper, if (picked == target.upper) "مُمْتَازٌ!" else "اِسْتَمِعْ مَرَّةً أُخْرَى!", "${target.upper}: ${target.speechText}")
                            Spacer(Modifier.height(8.dp))
                            Button(onClick = { round++ }) { Text("التَّالِي") }
                        }
                    }
                }
            } else {
                val target = remember(round) { vocabulary.random() }
                val opts = remember(round) { (listOf(target) + vocabulary.filter { it.id != target.id }.shuffled().take(2)).shuffled() }
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth().padding(18.dp)) {
                        Text("اِسْتَمِعْ وَاخْتَرِ الْكَلِمَةَ الْمُطَابِقَةَ!", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(8.dp))
                        ListenButton("سَمَاعُ الْكَلِمَةِ", onClick = { viewModel.audioEngine.speak(target.word, languageCode) })
                        Spacer(Modifier.height(12.dp))
                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                            Column {
                                opts.forEach { o ->
                                    val ok = o.id == target.id
                                    Surface(
                                        shape = RoundedCornerShape(16.dp),
                                        color = when {
                                            picked == null -> MaterialTheme.colorScheme.surfaceVariant
                                            ok -> SageContainer
                                            picked == o.id -> CoralContainer
                                            else -> MaterialTheme.colorScheme.surfaceVariant
                                        },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 4.dp)
                                            .clickable(enabled = picked == null) {
                                                picked = o.id
                                                if (ok) viewModel.audioEngine.playSuccessChime() else viewModel.audioEngine.playTryAgainTone()
                                                viewModel.recordOutcome(languageCode, "vocab_${o.id}", "مُفْرَدَاتٌ ($languageCode)", ok, starsEarned = if (ok) 1 else 0)
                                            }
                                            .minimumInteractiveComponentSize()
                                    ) {
                                        Text("${o.emoji}  ${o.word} (${o.translation})", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(14.dp))
                                    }
                                }
                            }
                        }
                        if (picked != null) {
                            Spacer(Modifier.height(8.dp))
                            Button(onClick = { round++ }) { Text("الْكَلِمَةُ التَّالِيَةُ") }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LanguageStoriesListTab(
    stories: List<Story>,
    accent: Color,
    container: Color,
    onSelect: (Story) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(stories, key = { it.id }) { story ->
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelect(story) }
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(14.dp)) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(container)
                    ) {
                        Text(story.coverEmoji, fontSize = 28.sp)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(story.title, style = MaterialTheme.typography.titleMedium, color = accent)
                        Text("${story.lengthLabel} · ${story.pages.size} صَفَحَاتٍ", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

@Composable
private fun LanguageReadingListTab(
    texts: List<ReadingText>,
    accent: Color,
    container: Color,
    onSelect: (ReadingText) -> Unit
) {
    var levelFilter by remember { mutableStateOf<DifficultyLevel?>(null) }
    val filtered = if (levelFilter == null) texts else texts.filter { it.level == levelFilter }

    Column(modifier = Modifier.fillMaxSize()) {
        LazyRow(contentPadding = PaddingValues(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item { PillChip("الْكُلُّ (${texts.size})", levelFilter == null, { levelFilter = null }, selectedColor = accent) }
            items(DifficultyLevel.entries) { lvl ->
                PillChip(lvl.label, levelFilter == lvl, { levelFilter = lvl }, selectedColor = accent)
            }
        }
        Spacer(Modifier.height(8.dp))
        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(filtered, key = { it.id }) { t ->
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelect(t) }
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(14.dp)) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(52.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(container)
                        ) {
                            Text(t.themeEmoji, fontSize = 26.sp)
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(t.title, style = MaterialTheme.typography.titleMedium, color = accent)
                            Text("${t.levelLabel} · ${t.questions.size} أَسْئِلَةٍ", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LanguageQuizGameTab(
    vocabulary: List<LanguageVocabItem>,
    languageCode: String,
    accent: Color,
    viewModel: BrotesViewModel
) {
    var round by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    val target = remember(round) { vocabulary.random() }
    val opts = remember(round) { (listOf(target) + vocabulary.filter { it.id != target.id }.shuffled().take(3)).shuffled() }
    var pickedId by remember(round) { mutableStateOf<String?>(null) }

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth().padding(18.dp)) {
                    Text("مُطَابَقَةُ الصُّوَرِ وَالْمُفْرَدَاتِ · النِّقَاطُ: $score", style = MaterialTheme.typography.titleMedium, color = accent)
                    Spacer(Modifier.height(10.dp))
                    Text(target.emoji, fontSize = 58.sp)
                    Text("الْمَعْنَى: ${target.translation}", style = MaterialTheme.typography.bodyMedium)
                    Spacer(Modifier.height(12.dp))
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        Column {
                            opts.forEach { o ->
                                val ok = o.id == target.id
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = when {
                                        pickedId == null -> MaterialTheme.colorScheme.surfaceVariant
                                        ok -> SageContainer
                                        pickedId == o.id -> CoralContainer
                                        else -> MaterialTheme.colorScheme.surfaceVariant
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                        .clickable(enabled = pickedId == null) {
                                            pickedId = o.id
                                            if (ok) {
                                                score += 10
                                                viewModel.audioEngine.playSuccessChime()
                                                viewModel.audioEngine.speak(target.word, languageCode)
                                            } else {
                                                viewModel.audioEngine.playTryAgainTone()
                                            }
                                            viewModel.recordOutcome(languageCode, "game_${target.id}", "لُعْبَةُ مُفْرَدَاتٍ ($languageCode)", ok, starsEarned = if (ok) 2 else 0)
                                        }
                                        .minimumInteractiveComponentSize()
                                ) {
                                    Text(o.word, style = MaterialTheme.typography.titleMedium, textAlign = TextAlign.Center, modifier = Modifier.padding(14.dp))
                                }
                            }
                        }
                    }
                    if (pickedId != null) {
                        Spacer(Modifier.height(10.dp))
                        Button(
                            onClick = { round++ },
                            colors = ButtonDefaults.buttonColors(containerColor = accent)
                        ) {
                            Icon(Icons.Filled.Refresh, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("الْبِطَاقَةُ التَّالِيَةُ")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmbeddedStoryViewer(
    modifier: Modifier = Modifier,
    story: Story,
    accent: Color,
    viewModel: BrotesViewModel
) {
    var pageIdx by remember(story.id) { mutableIntStateOf(0) }
    val onEnd = pageIdx >= story.pages.size

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (!onEnd) {
            val page = story.pages[pageIdx]
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, accent.copy(alpha = 0.4f))
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth().padding(20.dp)) {
                        Text("الصَّفْحَةُ ${page.pageNumber} مِنْ ${story.pages.size}", style = MaterialTheme.typography.labelLarge, color = accent)
                        Spacer(Modifier.height(12.dp))
                        Text(page.sceneEmoji, fontSize = 64.sp)
                        Spacer(Modifier.height(12.dp))
                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                            Text(page.text, style = MaterialTheme.typography.titleLarge, textAlign = TextAlign.Center)
                        }
                        Spacer(Modifier.height(14.dp))
                        ListenButton("قِرَاءَةُ الصَّفْحَةِ", onClick = { viewModel.audioEngine.speak(page.text, story.languageCode) })
                    }
                }
            }
        } else {
            item {
                Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = LavenderContainer)) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text("✨ الْعِبْرَةُ", style = MaterialTheme.typography.titleMedium, color = LavenderAccent)
                        Spacer(Modifier.height(6.dp))
                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                            Text(story.moral, style = MaterialTheme.typography.titleMedium)
                        }
                    }
                }
            }
        }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = { if (pageIdx > 0) pageIdx-- },
                    enabled = pageIdx > 0,
                    modifier = Modifier.weight(1f)
                ) { Text("السَّابِقُ") }
                Button(
                    onClick = { if (pageIdx < story.pages.size) pageIdx++ },
                    enabled = pageIdx < story.pages.size,
                    colors = ButtonDefaults.buttonColors(containerColor = accent),
                    modifier = Modifier.weight(1f)
                ) { Text(if (pageIdx == story.pages.lastIndex) "إِنْهَاءٌ" else "التَّالِي") }
            }
        }
    }
}
