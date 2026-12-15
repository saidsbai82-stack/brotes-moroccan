package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.curriculum.ArabicAlphabetCatalog
import com.example.data.model.BrotesSection
import com.example.data.model.ChildLevel
import com.example.ui.components.BrotesTopBar
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.AmberTertiary
import com.example.ui.theme.CoralContainer
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SkySecondary
import com.example.viewmodel.BrotesViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ChildProgressAndProfilesScreen(
    viewModel: BrotesViewModel,
    onBack: () -> Unit
) {
    val activeProfile by viewModel.activeProfile.collectAsStateWithLifecycle()
    val progress by viewModel.progressRecords.collectAsStateWithLifecycle()
    val logs by viewModel.activityLogs.collectAsStateWithLifecycle()
    val masteredLetters by viewModel.masteredArabicLetterIds.collectAsStateWithLifecycle()

    val totalCorrect = progress.sumOf { it.correctCount }
    val totalWrong = progress.sumOf { it.wrongCount }
    val minutesSpent = (activeProfile?.totalLearningSeconds ?: 0L) / 60L

    val badges = listOf(
        Triple("🌱 الْخُطْوَةُ الْأُولَى", "أَكْمِلْ نَشَاطاً وَاحِداً", logs.isNotEmpty()),
        Triple("⭐ جَامِعُ النُّجُومِ", "اِحْصُلْ عَلَى ١٠ نُجُومٍ", (activeProfile?.totalStars ?: 0) >= 10),
        Triple("🔤 بُرْعُمُ الْحُرُوفِ", "أَتْقِنْ ٥ حُرُوفٍ عَرَبِيَّةٍ", masteredLetters.size >= 5),
        Triple("🧮 عَبْقَرِيُّ الْحِسَابِ", "أَجِبْ عَنْ ٥ مَسَائِلَ صَحِيحَةٍ", progress.filter { it.sectionId == "math" }.sumOf { it.correctCount } >= 5),
        Triple("📖 قَارِئٌ نَشِيطٌ", "أَنْهِ نَصَّيْنِ قِرَائِيَّيْنِ", progress.count { it.sectionId.endsWith("reading") && it.mastered } >= 2),
        Triple("✍️ خَطَّاطٌ مَاهِرٌ", "أَتْمِمْ ٣ تَدْرِيبَاتِ كِتَابَةٍ", progress.count { it.sectionId == "writing" && it.correctCount > 0 } >= 3)
    )

    val weakAreas = progress.filter { it.wrongCount > it.correctCount }

    Scaffold(
        topBar = {
            BrotesTopBar(
                title = "${activeProfile?.avatarEmoji ?: "🌱"} تَقَدُّمُ ${activeProfile?.name ?: "نور"}",
                subtitle = "إِحْصَائِيَّاتٌ وَأَوْسِمَةٌ حَقِيقِيَّةٌ",
                onBack = onBack,
                stars = activeProfile?.totalStars,
                accentColor = AmberTertiary
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = AmberContainer)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        val lvl = runCatching { ChildLevel.valueOf(activeProfile?.level ?: "") }.getOrDefault(ChildLevel.SEEDLING)
                        Text("${activeProfile?.name ?: "نور"} · ${lvl.label}", style = MaterialTheme.typography.titleLarge)
                        Spacer(Modifier.height(10.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                            StatBox("النُّجُومُ", "${activeProfile?.totalStars ?: 0} ⭐", Modifier.weight(1f))
                            StatBox("إِجَابَاتٌ صَحِيحَةٌ", "$totalCorrect", Modifier.weight(1f))
                            StatBox("وَقْتُ التَّعَلُّمِ", "${minutesSpent} د", Modifier.weight(1f))
                        }
                    }
                }
            }

            item {
                Text("الْأَوْسِمَةُ وَالْإِنْجَازَاتُ", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(6.dp))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    badges.forEach { (title, desc, unlocked) ->
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (unlocked) SageContainer else MaterialTheme.colorScheme.surfaceVariant,
                            border = BorderStroke(1.dp, if (unlocked) SagePrimary else MaterialTheme.colorScheme.outline)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(title, style = MaterialTheme.typography.titleMedium, color = if (unlocked) SagePrimary else Color.Gray)
                                Text(desc, style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("الْحُرُوفُ الْعَرَبِيَّةُ الْمُتْقَنَةُ (${masteredLetters.size} / ٢٨)", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = { masteredLetters.size / 28f },
                            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(6.dp)),
                            color = SagePrimary
                        )
                        Spacer(Modifier.height(10.dp))
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            ArabicAlphabetCatalog.allLetters.forEach { letter ->
                                val done = letter.id in masteredLetters
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clip(CircleShape)
                                        .background(if (done) SageContainer else MaterialTheme.colorScheme.surfaceVariant)
                                ) {
                                    Text(letter.displayLetter, fontSize = 16.sp, color = if (done) SagePrimary else Color.Gray)
                                }
                            }
                        }
                    }
                }
            }

            item {
                Text("التَّقَدُّمُ حَسَبَ الْمَادَّةِ", style = MaterialTheme.typography.titleLarge)
            }
            items(BrotesSection.entries) { sec ->
                val recs = progress.filter { it.sectionId == sec.id || (sec == BrotesSection.FRENCH && it.sectionId == "fr") || (sec == BrotesSection.SPANISH && it.sectionId == "es") || (sec == BrotesSection.ENGLISH && it.sectionId == "en") }
                val c = recs.sumOf { it.correctCount }
                val w = recs.sumOf { it.wrongCount }
                val mastered = recs.count { it.mastered }
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth().padding(14.dp)
                    ) {
                        Column {
                            Text(sec.titleEn, style = MaterialTheme.typography.titleMedium)
                            Text("إِتْقَانٌ: $mastered · صَحِيحٌ: $c · خَطَأٌ: $w", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            item {
                Text("نِقَاطٌ تَحْتَاجُ إِلَى تَدْرِيبٍ إِضَافِيٍّ", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(4.dp))
                if (weakAreas.isEmpty()) {
                    Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = SkyContainer)) {
                        Text(
                            text = if (totalCorrect + totalWrong == 0) "ابْدَأْ أَيَّ دَرْسٍ أَوْ لُعْبَةٍ لِتَظْهَرَ لَكَ التَّوْصِيَاتُ التَّعْلِيمِيَّةُ!"
                            else "أَدَاءٌ رَائِعٌ! واصِلِ الْقِرَاءَةَ وَالتَّدَرُّبَ عَلَى مَهَارَاتٍ جَدِيدَةٍ.",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        weakAreas.forEach { area ->
                            Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = CoralContainer)) {
                                Text(
                                    "${area.sectionId} · ${area.itemId} (${area.wrongCount} أَخْطَاءٍ مُقَابِلَ ${area.correctCount} صَحِيحَةٍ)",
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                    }
                }
            }

            item {
                Text("سِجِلُّ النَّشَاطِ", style = MaterialTheme.typography.titleLarge)
            }
            if (logs.isEmpty()) {
                item {
                    Text("لَمْ تَتِمَّ أَيُّ أَنْشِطَةٍ بَعْدُ.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            } else {
                items(logs.take(15), key = { it.id }) { log ->
                    Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth().padding(12.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(log.activityTitle, style = MaterialTheme.typography.titleMedium)
                                Text("الْقِسْمُ: ${log.sectionId} · النَّتِيجَةُ: ${log.score}/${log.maxScore}", style = MaterialTheme.typography.labelSmall)
                            }
                            if (log.starsEarned > 0) {
                                Text("+${log.starsEarned} ⭐", style = MaterialTheme.typography.labelLarge, color = AmberTertiary)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatBox(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(shape = RoundedCornerShape(16.dp), color = Color.White, modifier = modifier) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(10.dp)) {
            Text(value, style = MaterialTheme.typography.titleLarge, color = SkySecondary)
            Text(label, style = MaterialTheme.typography.labelSmall)
        }
    }
}
