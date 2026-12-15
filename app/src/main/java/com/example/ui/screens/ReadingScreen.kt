package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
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
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.model.DifficultyLevel
import com.example.data.model.ReadingText
import com.example.ui.components.BrotesTopBar
import com.example.ui.components.FeedbackBanner
import com.example.ui.components.PillChip
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.AmberTertiary
import com.example.ui.theme.CairoFontFamily
import com.example.ui.theme.CoralContainer
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SkySecondary
import com.example.ui.theme.SuccessGreen
import com.example.viewmodel.BrotesViewModel

@Composable
fun ReadingLibraryScreen(
    viewModel: BrotesViewModel,
    languageCode: String = "ar",
    onBack: () -> Unit
) {
    val activeProfile by viewModel.activeProfile.collectAsStateWithLifecycle()
    val progressRecords by viewModel.progressRecords.collectAsStateWithLifecycle()
    val customContent by viewModel.customContent.collectAsStateWithLifecycle()
    val texts = remember(languageCode, customContent) { viewModel.getAllReadingTexts(languageCode) }

    var selectedLevel by remember { mutableStateOf<DifficultyLevel?>(null) }
    var activeText by remember { mutableStateOf<ReadingText?>(null) }

    BackHandler(enabled = activeText != null) {
        viewModel.audioEngine.stopNarration()
        activeText = null
    }

    DisposableEffect(Unit) {
        onDispose { viewModel.audioEngine.stopNarration() }
    }

    val title = when (languageCode) {
        "ar" -> "الْقِرَاءَةُ وَالنُّصُوصُ"
        "fr" -> "نُصُوصُ الْقِرَاءَةِ الْفَرَنْسِيَّةُ"
        "es" -> "نُصُوصُ الْقِرَاءَةِ الْإِسْبَانِيَّةُ"
        else -> "نُصُوصُ الْقِرَاءَةِ الْإِنْجِلِيزِيَّةُ"
    }

    Scaffold(
        topBar = {
            BrotesTopBar(
                title = activeText?.title ?: title,
                subtitle = activeText?.levelLabel ?: "${texts.size} نَصّاً مُتَدَرِّجاً",
                onBack = {
                    viewModel.audioEngine.stopNarration()
                    if (activeText != null) activeText = null else onBack()
                },
                stars = activeProfile?.totalStars,
                accentColor = SkySecondary
            )
        }
    ) { padding ->
        if (activeText == null) {
            val filtered = if (selectedLevel == null) texts else texts.filter { it.level == selectedLevel }
            val sectionId = if (languageCode == "ar") "arabic_reading" else "${languageCode}_reading"
            val scoreMap = progressRecords.filter { it.sectionId == sectionId }.associateBy { it.itemId }

            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
            ) {
                if (languageCode == "ar") {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                    ) {
                        Box(modifier = Modifier.height(110.dp)) {
                            Image(
                                painter = painterResource(R.drawable.img_arabic_adventure),
                                contentDescription = "مكتبة القراءة العربية",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color.Black.copy(alpha = 0.25f))
                                    .padding(14.dp),
                                contentAlignment = Alignment.BottomStart
                            ) {
                                Text(
                                    text = "١٦ نَصّاً مُتَدَرِّجاً مَعَ التَّشْكِيلِ وَفَهْمِ الْمَقْرُوءِ",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                }

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        PillChip("الْكُلُّ (${texts.size})", selectedLevel == null, { selectedLevel = null }, selectedColor = SkySecondary)
                    }
                    items(DifficultyLevel.entries) { lvl ->
                        PillChip(lvl.label, selectedLevel == lvl, { selectedLevel = lvl }, selectedColor = SkySecondary)
                    }
                }

                Spacer(Modifier.height(10.dp))

                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filtered, key = { it.id }) { text ->
                        val rec = scoreMap[text.id]
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { activeText = text }
                                .testTag("reading_card_${text.id}")
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(14.dp)
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(56.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(SkyContainer)
                                ) {
                                    Text(text.themeEmoji, fontSize = 28.sp)
                                }
                                Spacer(Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = text.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontFamily = CairoFontFamily
                                    )
                                    Text(
                                        text = "${text.levelLabel} · ${text.questions.size} أَسْئِلَةٍ",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                if (rec != null) {
                                    Surface(shape = RoundedCornerShape(12.dp), color = SageContainer) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        ) {
                                            Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(16.dp))
                                            Spacer(Modifier.width(4.dp))
                                            Text("${rec.bestScore}%", style = MaterialTheme.typography.labelSmall, color = SagePrimary)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            ReadingDetailView(
                modifier = Modifier.padding(padding),
                text = activeText!!,
                viewModel = viewModel
            )
        }
    }
}

@Composable
fun ReadingDetailView(
    modifier: Modifier = Modifier,
    text: ReadingText,
    viewModel: BrotesViewModel
) {
    val narration by viewModel.narrationState.collectAsStateWithLifecycle()
    val answers = remember(text.id) { mutableStateMapOf<String, Int>() }
    val isRtl = text.languageCode == "ar"
    val sectionId = if (text.languageCode == "ar") "arabic_reading" else "${text.languageCode}_reading"

    val allAnswered = answers.size == text.questions.size && text.questions.isNotEmpty()
    val correctCount = text.questions.count { q -> answers[q.id] == q.correctIndex }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = SkyContainer)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        Text(text.themeEmoji, fontSize = 32.sp)
                        Spacer(Modifier.width(10.dp))
                        Column {
                            Text(text = text.title, style = MaterialTheme.typography.titleMedium)
                            Text(text.levelLabel, style = MaterialTheme.typography.labelSmall, color = SkySecondary)
                        }
                    }
                    val isThisSpeaking = narration.isSpeaking && narration.activeTag == text.id
                    Button(
                        onClick = {
                            if (isThisSpeaking) {
                                viewModel.audioEngine.stopNarration()
                            } else {
                                viewModel.audioEngine.narrateSentences(text.sentences, text.languageCode, text.id)
                            }
                        },
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SkySecondary)
                    ) {
                        Icon(
                            imageVector = if (isThisSpeaking) Icons.Filled.Stop else Icons.Filled.PlayArrow,
                            contentDescription = "استماع للنص"
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(if (isThisSpeaking) "إِيقَافٌ" else "قِرَاءَةٌ صَوْتِيَّةٌ")
                    }
                }
            }
        }

        item {
            CompositionLocalProvider(
                LocalLayoutDirection provides if (isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
            ) {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        text.sentences.forEachIndexed { idx, sentence ->
                            val highlighted = narration.isSpeaking &&
                                narration.activeTag == text.id &&
                                narration.activeSentenceIndex == idx
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (highlighted) AmberContainer else Color.Transparent,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable {
                                        viewModel.audioEngine.narrateSentences(
                                            sentences = text.sentences,
                                            languageCode = text.languageCode,
                                            tag = text.id,
                                            startIndex = idx
                                        )
                                    }
                            ) {
                                Text(
                                    text = sentence,
                                    fontFamily = if (isRtl) CairoFontFamily else MaterialTheme.typography.bodyLarge.fontFamily,
                                    fontSize = if (isRtl) 22.sp else 18.sp,
                                    lineHeight = if (isRtl) 36.sp else 28.sp,
                                    fontWeight = if (highlighted) FontWeight.Bold else FontWeight.Normal,
                                    color = if (highlighted) AmberTertiary else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(8.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        if (text.vocabularyNotes.isNotEmpty()) {
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = AmberContainer)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text("مُفْرَدَاتٌ مُسَاعِدَةٌ", style = MaterialTheme.typography.titleMedium, color = AmberTertiary)
                        Spacer(Modifier.height(6.dp))
                        text.vocabularyNotes.forEach { (word, meaning) ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { viewModel.audioEngine.speak(word, text.languageCode) }
                                    .padding(vertical = 4.dp)
                            ) {
                                Text(text = word, fontWeight = FontWeight.Bold)
                                Text(" — $meaning", style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = "أَسْئِلَةُ الْفَهْمِ وَالِاسْتِيعَابِ",
                style = MaterialTheme.typography.titleLarge,
                color = SagePrimary
            )
        }

        itemsIndexed(text.questions) { qIndex, q ->
            val picked = answers[q.id]
            CompositionLocalProvider(
                LocalLayoutDirection provides if (isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
            ) {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "${qIndex + 1}. ${q.prompt}",
                            fontFamily = if (isRtl) CairoFontFamily else MaterialTheme.typography.titleMedium.fontFamily,
                            fontSize = if (isRtl) 18.sp else 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(8.dp))
                        q.options.forEachIndexed { oIdx, opt ->
                            val isSelected = picked == oIdx
                            val isRight = oIdx == q.correctIndex
                            val bg = when {
                                picked == null -> MaterialTheme.colorScheme.surfaceVariant
                                isRight -> SageContainer
                                isSelected -> CoralContainer
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            }
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = bg,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable(enabled = picked == null) {
                                        answers[q.id] = oIdx
                                        val ok = oIdx == q.correctIndex
                                        if (ok) viewModel.audioEngine.playSuccessChime()
                                        else viewModel.audioEngine.playTryAgainTone()
                                        if (answers.size == text.questions.size) {
                                            val totalRight = text.questions.count { qq -> answers[qq.id] == qq.correctIndex }
                                            val pct = (totalRight * 100) / text.questions.size
                                            viewModel.recordOutcome(
                                                sectionId = sectionId,
                                                itemId = text.id,
                                                activityTitle = "قِرَاءَةٌ: ${text.title}",
                                                isCorrect = pct >= 60,
                                                score = pct,
                                                maxScore = 100,
                                                starsEarned = if (pct >= 80) 3 else 1,
                                                markMastered = pct >= 75
                                            )
                                        }
                                    }
                                    .minimumInteractiveComponentSize()
                            ) {
                                Text(
                                    text = opt,
                                    fontFamily = if (isRtl) CairoFontFamily else MaterialTheme.typography.bodyLarge.fontFamily,
                                    fontSize = if (isRtl) 17.sp else 15.sp,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                        if (picked != null) {
                            Spacer(Modifier.height(6.dp))
                            FeedbackBanner(
                                visible = true,
                                isCorrect = picked == q.correctIndex,
                                title = if (picked == q.correctIndex) "إِجَابَةٌ صَحِيحَةٌ!" else "لِنَتَحَقَّقْ مَعاً:",
                                explanation = q.explanation
                            )
                        }
                    }
                }
            }
        }

        if (allAnswered) {
            item {
                val pct = (correctCount * 100) / text.questions.size
                FeedbackBanner(
                    visible = true,
                    isCorrect = pct >= 60,
                    title = "النَّتِيجَةُ: $correctCount / ${text.questions.size} ($pct%)",
                    explanation = "تَمَّ حِفْظُ نَتِيجَةِ الْفَهْمِ فِي مَلَفِّكَ!"
                )
            }
        }
    }
}
