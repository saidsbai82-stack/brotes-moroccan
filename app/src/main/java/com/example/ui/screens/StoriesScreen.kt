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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.model.Story
import com.example.data.model.StoryTheme
import com.example.ui.components.BrotesTopBar
import com.example.ui.components.FeedbackBanner
import com.example.ui.components.PillChip
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.AmberTertiary
import com.example.ui.theme.CairoFontFamily
import com.example.ui.theme.CoralContainer
import com.example.ui.theme.LavenderAccent
import com.example.ui.theme.LavenderContainer
import com.example.ui.theme.SageContainer
import com.example.viewmodel.BrotesViewModel
import com.example.data.content.ContentPack
import com.example.ui.components.AssetImage
import com.example.ui.components.StoryFrameImage

@Composable
fun StoriesScreen(
    viewModel: BrotesViewModel,
    languageFilter: String? = null,
    onBack: () -> Unit
) {
    val activeProfile by viewModel.activeProfile.collectAsStateWithLifecycle()
    val customContent by viewModel.customContent.collectAsStateWithLifecycle()
    val stories = remember(languageFilter, customContent) { viewModel.getAllStories(languageFilter) }

    var selectedTheme by remember { mutableStateOf<StoryTheme?>(null) }
    var activeStory by remember { mutableStateOf<Story?>(null) }

    BackHandler(enabled = activeStory != null) {
        viewModel.audioEngine.stopNarration()
        activeStory = null
    }

    DisposableEffect(Unit) {
        onDispose { viewModel.audioEngine.stopNarration() }
    }

    Scaffold(
        topBar = {
            BrotesTopBar(
                title = activeStory?.title ?: "الْحِكَايَاتُ وَالْقِصَصُ",
                subtitle = activeStory?.let { "${it.theme.emoji} ${it.theme.labelAr} · ${it.lengthLabel}" }
                    ?: "قِصَصٌ تَعْلِيمِيَّةٌ مُصَوَّرَةٌ حَسَبَ الْمَوْضُوعِ",
                onBack = {
                    viewModel.audioEngine.stopNarration()
                    if (activeStory != null) activeStory = null else onBack()
                },
                stars = activeProfile?.totalStars,
                accentColor = LavenderAccent
            )
        }
    ) { padding ->
        if (activeStory == null) {
            val filtered = if (selectedTheme == null) stories else stories.filter { it.theme == selectedTheme }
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
                    Box(modifier = Modifier.height(120.dp)) {
                        Image(
                            painter = painterResource(R.drawable.img_story_forest),
                            contentDescription = "غابة الحكايات",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.Black.copy(alpha = 0.22f))
                                .padding(14.dp),
                            contentAlignment = Alignment.BottomStart
                        ) {
                            Text(
                                text = "اِقْرَأْ وَاسْتَمِعْ وَتَعَلَّمْ أَجْمَلَ الْعِبَرِ",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White
                            )
                        }
                    }
                }
                Spacer(Modifier.height(10.dp))

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        PillChip("كُلُّ الْمَوْضُوعَاتِ", selectedTheme == null, { selectedTheme = null }, selectedColor = LavenderAccent)
                    }
                    items(StoryTheme.entries) { theme ->
                        PillChip(
                            "${theme.emoji} ${theme.labelAr}",
                            selectedTheme == theme,
                            { selectedTheme = theme },
                            selectedColor = LavenderAccent
                        )
                    }
                }
                Spacer(Modifier.height(10.dp))

                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filtered, key = { it.id }) { story ->
                        Card(
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { activeStory = story }
                                .testTag("story_card_${story.id}")
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(14.dp)
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(60.dp)
                                        .clip(RoundedCornerShape(18.dp))
                                        .background(LavenderContainer)
                                ) {
                                    val coverContext = androidx.compose.ui.platform.LocalContext.current
                                    val coverPicture = androidx.compose.runtime.remember(story.id) {
                                        ContentPack.get(coverContext).storyCoverPath(story.id)
                                    }
                                    if (coverPicture != null) {
                                        AssetImage(coverPicture, Modifier.fillMaxSize(), ContentScale.Crop)
                                    } else {
                                        Text(story.coverEmoji, fontSize = 30.sp)
                                    }
                                }
                                Spacer(Modifier.width(14.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = story.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontFamily = CairoFontFamily
                                    )
                                    Text(
                                        text = "${story.theme.labelAr} · ${story.lengthLabel} · ${story.pages.size} صَفَحَاتٍ",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }
        } else {
            StoryReaderView(
                modifier = Modifier.padding(padding),
                story = activeStory!!,
                viewModel = viewModel
            )
        }
    }
}

@Composable
private fun StoryReaderView(
    modifier: Modifier = Modifier,
    story: Story,
    viewModel: BrotesViewModel
) {
    val narration by viewModel.narrationState.collectAsStateWithLifecycle()
    val autoNarratePref by viewModel.autoNarrationEnabled.collectAsStateWithLifecycle()
    var autoNarration by remember(story.id) { mutableStateOf(autoNarratePref) }
    var pageIndex by remember(story.id) { mutableIntStateOf(0) }
    val isRtl = story.languageCode == "ar"
    val answers = remember(story.id) { mutableStateMapOf<String, Int>() }

    val onEndScreen = pageIndex >= story.pages.size

    LaunchedEffect(pageIndex, autoNarration) {
        if (autoNarration && !onEndScreen) {
            val page = story.pages[pageIndex]
            viewModel.audioEngine.speak(page.text, story.languageCode, tag = "story_${story.id}_$pageIndex")
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = LavenderContainer)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 8.dp)
            ) {
                Text(
                    text = if (onEndScreen) "الْعِبْرَةُ وَالْأَسْئِلَةُ" else "الصَّفْحَةُ ${pageIndex + 1} مِنْ ${story.pages.size}",
                    style = MaterialTheme.typography.titleMedium,
                    color = LavenderAccent
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("قِرَاءَةٌ تِلْقَائِيَّةٌ", style = MaterialTheme.typography.labelLarge)
                    Spacer(Modifier.width(6.dp))
                    Switch(checked = autoNarration, onCheckedChange = { autoNarration = it })
                }
            }
        }

        if (!onEndScreen) {
            val page = story.pages[pageIndex]
            val speakingThis = narration.isSpeaking && narration.activeTag == "story_${story.id}_$pageIndex"

            Card(
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.5.dp, LavenderAccent.copy(alpha = 0.35f))
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    val pageContext = androidx.compose.ui.platform.LocalContext.current
                    val pageFrames = androidx.compose.runtime.remember(story.id, page.pageNumber) {
                        ContentPack.get(pageContext).storyFrames(story.id, page.pageNumber)
                    }
                    if (pageFrames.isNotEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(220.dp)
                                .clip(RoundedCornerShape(28.dp))
                                .background(LavenderContainer)
                        ) {
                            StoryFrameImage(pageFrames, Modifier.fillMaxSize())
                        }
                    } else {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(130.dp)
                                .clip(RoundedCornerShape(32.dp))
                                .background(LavenderContainer)
                        ) {
                            Text(page.sceneEmoji, fontSize = 68.sp)
                        }
                    }
                    Spacer(Modifier.height(16.dp))

                    CompositionLocalProvider(
                        LocalLayoutDirection provides if (isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
                    ) {
                        val annotated = buildAnnotatedString {
                            val words = page.text.split(" ")
                            words.forEachIndexed { i, w ->
                                val clean = w.trim('،', '.', '؟', '!', ':', '«', '»')
                                val isKey = page.highlightWords.any { clean.contains(it) } || speakingThis
                                withStyle(
                                    SpanStyle(
                                        background = if (speakingThis) AmberContainer else if (isKey) SageContainer else Color.Transparent,
                                        fontWeight = if (isKey) FontWeight.Bold else FontWeight.Normal,
                                        color = if (speakingThis) AmberTertiary else MaterialTheme.colorScheme.onSurface
                                    )
                                ) {
                                    append(w)
                                }
                                if (i < words.lastIndex) append(" ")
                            }
                        }
                        Text(
                            text = annotated,
                            fontFamily = if (isRtl) CairoFontFamily else MaterialTheme.typography.bodyLarge.fontFamily,
                            fontSize = if (isRtl) 22.sp else 19.sp,
                            lineHeight = if (isRtl) 38.sp else 30.sp,
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(Modifier.height(16.dp))
                    Button(
                        onClick = {
                            if (speakingThis) {
                                viewModel.audioEngine.stopNarration()
                            } else {
                                viewModel.audioEngine.speak(page.text, story.languageCode, tag = "story_${story.id}_$pageIndex")
                            }
                        },
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = LavenderAccent)
                    ) {
                        Icon(if (speakingThis) Icons.Filled.Stop else Icons.Filled.PlayArrow, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text(if (speakingThis) "إِيقَافُ السَّرْدِ" else "اِسْتَمِعْ لِلصَّفْحَةِ")
                    }
                }
            }
        } else {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = AmberContainer)
            ) {
                CompositionLocalProvider(
                    LocalLayoutDirection provides if (isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "✨ الْعِبْرَةُ مِنَ الْقِصَّةِ",
                            style = MaterialTheme.typography.titleMedium,
                            color = AmberTertiary
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = story.moral,
                            fontFamily = if (isRtl) CairoFontFamily else MaterialTheme.typography.bodyLarge.fontFamily,
                            fontSize = if (isRtl) 20.sp else 17.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            story.questions.forEachIndexed { idx, q ->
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
                                text = "${idx + 1}. ${q.prompt}",
                                fontFamily = if (isRtl) CairoFontFamily else MaterialTheme.typography.titleMedium.fontFamily,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(8.dp))
                            q.options.forEachIndexed { oIdx, opt ->
                                val bg = when {
                                    picked == null -> MaterialTheme.colorScheme.surfaceVariant
                                    oIdx == q.correctIndex -> SageContainer
                                    picked == oIdx -> CoralContainer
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
                                            if (answers.size == story.questions.size) {
                                                val right = story.questions.count { qq -> answers[qq.id] == qq.correctIndex }
                                                viewModel.recordOutcome(
                                                    sectionId = "stories",
                                                    itemId = story.id,
                                                    activityTitle = "حِكَايَةٌ: ${story.title}",
                                                    isCorrect = right >= 1,
                                                    score = (right * 100) / story.questions.size.coerceAtLeast(1),
                                                    maxScore = 100,
                                                    starsEarned = 3,
                                                    markMastered = true
                                                )
                                            }
                                        }
                                        .minimumInteractiveComponentSize()
                                ) {
                                    Text(
                                        text = opt,
                                        fontFamily = if (isRtl) CairoFontFamily else MaterialTheme.typography.bodyLarge.fontFamily,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                            if (picked != null) {
                                Spacer(Modifier.height(6.dp))
                                FeedbackBanner(
                                    visible = true,
                                    isCorrect = picked == q.correctIndex,
                                    title = if (picked == q.correctIndex) "اِسْتِمَاعٌ رَائِعٌ!" else "لِنُرَاجِعْ مَعاً:",
                                    explanation = q.explanation
                                )
                            }
                        }
                    }
                }
            }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedButton(
                onClick = {
                    viewModel.audioEngine.stopNarration()
                    if (pageIndex > 0) pageIndex--
                },
                enabled = pageIndex > 0,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.weight(1f)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text("السَّابِقُ")
            }
            Button(
                onClick = {
                    viewModel.audioEngine.stopNarration()
                    if (pageIndex < story.pages.size) pageIndex++
                },
                enabled = pageIndex < story.pages.size,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = LavenderAccent),
                modifier = Modifier.weight(1f)
            ) {
                Text(if (pageIndex == story.pages.lastIndex) "الْعِبْرَةُ وَالْأَسْئِلَةُ" else "الصَّفْحَةُ التَّالِيَةُ")
                Spacer(Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
            }
        }
    }
}
