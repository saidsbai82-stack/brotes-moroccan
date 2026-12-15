package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.BrotesSection
import com.example.data.model.ChildLevel
import com.example.ui.components.BrotesTopBar
import com.example.ui.components.FeedbackBanner
import com.example.ui.components.PillChip
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SkySecondary
import com.example.viewmodel.BrotesViewModel

private enum class ParentTab(val label: String) {
    REPORTS("تَقَارِيرُ الطِّفْلِ"),
    ASSIGN("تَكْلِيفُ التَّمَارِينِ"),
    CONTENT("إِدَارَةُ الْمُحْتَوَى"),
    SETTINGS("الصَّوْتُ وَالْمُزَامَنَةُ")
}

@Composable
fun ParentDashboardScreen(
    viewModel: BrotesViewModel,
    onBack: () -> Unit
) {
    val profiles by viewModel.profiles.collectAsStateWithLifecycle()
    val activeProfile by viewModel.activeProfile.collectAsStateWithLifecycle()
    val progress by viewModel.progressRecords.collectAsStateWithLifecycle()
    val logs by viewModel.activityLogs.collectAsStateWithLifecycle()
    val assignments by viewModel.assignments.collectAsStateWithLifecycle()
    val customContent by viewModel.customContent.collectAsStateWithLifecycle()
    val sfxEnabled by viewModel.soundEffectsEnabled.collectAsStateWithLifecycle()
    val autoNarration by viewModel.autoNarrationEnabled.collectAsStateWithLifecycle()
    val cloudSync by viewModel.cloudSyncEnabled.collectAsStateWithLifecycle()

    var activeTab by remember { mutableStateOf(ParentTab.REPORTS) }

    Scaffold(
        topBar = {
            BrotesTopBar(
                title = "لَوْحَةُ الْوَالِدَيْنِ وَالْمُعَلِّمِ",
                subtitle = "مُتَابَعَةُ ${activeProfile?.name ?: "الطِّفْلِ"} · حِفْظٌ مَحَلِّيٌّ آمِنٌ",
                onBack = onBack,
                accentColor = SkySecondary
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(profiles, key = { it.id }) { p ->
                    PillChip("${p.avatarEmoji} ${p.name}", p.id == activeProfile?.id, { viewModel.switchProfile(p.id) }, selectedColor = SagePrimary)
                }
            }
            Spacer(Modifier.height(8.dp))
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(ParentTab.entries) { tab ->
                    PillChip(tab.label, activeTab == tab, { activeTab = tab }, selectedColor = SkySecondary)
                }
            }
            Spacer(Modifier.height(10.dp))

            when (activeTab) {
                ParentTab.REPORTS -> {
                    val correct = progress.sumOf { it.correctCount }
                    val wrong = progress.sumOf { it.wrongCount }
                    val accuracy = if (correct + wrong == 0) 0 else (correct * 100) / (correct + wrong)
                    val weak = progress.filter { it.wrongCount > it.correctCount }
                    val currentLvl = runCatching { ChildLevel.valueOf(activeProfile?.level ?: "") }.getOrDefault(ChildLevel.SEEDLING)

                    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        item {
                            Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = SkyContainer)) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text("مُلَخَّصُ تَعَلُّمِ الطِّفْلِ", style = MaterialTheme.typography.titleLarge, color = SkySecondary)
                                    Spacer(Modifier.height(8.dp))
                                    Text("مَجْمُوعُ النُّجُومِ: ${activeProfile?.totalStars ?: 0} ⭐")
                                    Text("الْأَنْشِطَةُ الْمُكْتَمِلَةُ: ${logs.size}")
                                    Text("نِسْبَةُ الدِّقَّةِ: $accuracy% ($correct صَحِيحَة / $wrong خَاطِئَة)")
                                    Text("وَقْتُ التَّعَلُّمِ: ${(activeProfile?.totalLearningSeconds ?: 0L) / 60L} دَقِيقَةً")
                                }
                            }
                        }

                        item {
                            Card(
                                shape = RoundedCornerShape(20.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text("تَحْدِيدُ الْمُسْتَوَى التَّعْلِيمِيِّ", style = MaterialTheme.typography.titleMedium)
                                    Spacer(Modifier.height(8.dp))
                                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        ChildLevel.entries.forEach { lvl ->
                                            PillChip(
                                                lvl.label,
                                                currentLvl == lvl,
                                                { activeProfile?.id?.let { id -> viewModel.updateChildLevel(id, lvl) } },
                                                selectedColor = SagePrimary
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        item {
                            Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = AmberContainer)) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text("نِقَاطُ الضَّعْفِ وَالْمُتَابَعَةِ", style = MaterialTheme.typography.titleMedium)
                                    Spacer(Modifier.height(6.dp))
                                    if (weak.isEmpty()) {
                                        Text("لَا تُوجَدُ نِقَاطُ ضَعْفٍ مُسَجَّلَةٌ حَالِيًّا. تَتَحَدَّثُ الْبَيَانَاتُ تِلْقَائِيًّا مِنَ التَّمَارِينِ.")
                                    } else {
                                        weak.forEach { w ->
                                            Text("• ${w.sectionId}: ${w.itemId} (${w.wrongCount} أَخْطَاءٍ)")
                                        }
                                    }
                                }
                            }
                        }

                        item {
                            Text("سِجِلُّ الْأَنْشِطَةِ الْأَخِيرَةِ", style = MaterialTheme.typography.titleMedium)
                        }
                        items(logs.take(12), key = { it.id }) { log ->
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.padding(12.dp)
                                ) {
                                    Text(log.activityTitle, modifier = Modifier.weight(1f))
                                    Text("${log.score}/${log.maxScore}", color = SagePrimary)
                                }
                            }
                        }
                    }
                }

                ParentTab.ASSIGN -> {
                    var selectedSection by remember { mutableStateOf(BrotesSection.ARABIC_LETTERS) }
                    var taskTitle by remember { mutableStateOf("") }
                    var taskNote by remember { mutableStateOf("") }
                    var assignedNotice by remember { mutableStateOf(false) }

                    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        item {
                            Card(
                                shape = RoundedCornerShape(22.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Text("تَكْلِيفُ تَمْرِينٍ جَدِيدٍ لِـ ${activeProfile?.name ?: "الطِّفْلِ"}", style = MaterialTheme.typography.titleMedium)
                                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        items(BrotesSection.entries) { sec ->
                                            PillChip(sec.titleEn, selectedSection == sec, { selectedSection = sec }, selectedColor = SkySecondary)
                                        }
                                    }
                                    OutlinedTextField(
                                        value = taskTitle,
                                        onValueChange = { taskTitle = it },
                                        label = { Text("عُنْوَانُ التَّمْرِينِ (مِثَالٌ: مُرَاجَعَةُ حَرْفِ البَاءِ)") },
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    OutlinedTextField(
                                        value = taskNote,
                                        onValueChange = { taskNote = it },
                                        label = { Text("تَعْلِيمَاتٌ إِضَافِيَّةٌ (اخْتِيَارِيٌّ)") },
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    Button(
                                        onClick = {
                                            val pid = activeProfile?.id ?: return@Button
                                            if (taskTitle.isNotBlank()) {
                                                viewModel.createAssignment(pid, selectedSection.id, selectedSection.id, taskTitle.trim(), taskNote.trim())
                                                taskTitle = ""
                                                taskNote = ""
                                                assignedNotice = true
                                            }
                                        },
                                        shape = RoundedCornerShape(16.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = SagePrimary),
                                        modifier = Modifier.fillMaxWidth().testTag("assign_exercise_button")
                                    ) {
                                        Icon(Icons.Filled.Add, contentDescription = null)
                                        Spacer(Modifier.width(6.dp))
                                        Text("إِرْسَالٌ إِلَى شَاشَةِ الطِّفْلِ")
                                    }
                                    FeedbackBanner(assignedNotice, true, "تَمَّ التَّكْلِيفُ!", "تَظْهَرُ الْمُهِمَّةُ الْآنَ فِي الشَّاشَةِ الرَّئِيسِيَّةِ لِلطِّفْلِ.") {
                                        assignedNotice = false
                                    }
                                }
                            }
                        }

                        item { Text("التَّكْلِيفَاتُ الْحَالِيَّةُ", style = MaterialTheme.typography.titleMedium) }
                        items(assignments, key = { it.id }) { a ->
                            Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = SageContainer)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth().padding(12.dp)
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("${if (a.completed) "✅" else "📌"} ${a.title}", style = MaterialTheme.typography.titleMedium)
                                        if (a.note.isNotBlank()) Text(a.note, style = MaterialTheme.typography.bodyMedium)
                                    }
                                    IconButton(onClick = { viewModel.deleteAssignment(a.id) }) {
                                        Icon(Icons.Filled.DeleteOutline, contentDescription = "حذف التكليف")
                                    }
                                }
                            }
                        }
                    }
                }

                ParentTab.CONTENT -> {
                    var contentType by remember { mutableStateOf("reading") }
                    var langCode by remember { mutableStateOf("ar") }
                    var title by remember { mutableStateOf("") }
                    var primary by remember { mutableStateOf("") }
                    var secondary by remember { mutableStateOf("") }
                    var savedNotice by remember { mutableStateOf(false) }

                    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        item {
                            Card(
                                shape = RoundedCornerShape(22.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Text("إِضَافَةُ مُحْتَوًى تَعْلِيمِيٍّ جَدِيدٍ", style = MaterialTheme.typography.titleMedium)
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        listOf("reading" to "نَصّ", "story" to "قِصَّة", "vocab" to "مُفْرَدَة", "worksheet" to "وَرَقَة عَمَل").forEach { (k, lbl) ->
                                            PillChip(lbl, contentType == k, { contentType = k }, selectedColor = SkySecondary)
                                        }
                                    }
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        listOf("ar" to "العَرَبِيَّة", "fr" to "الفَرَنْسِيَّة", "es" to "الإِسْبَانِيَّة", "en" to "الإِنْجِلِيزِيَّة").forEach { (k, lbl) ->
                                            PillChip(lbl, langCode == k, { langCode = k }, selectedColor = SagePrimary)
                                        }
                                    }
                                    OutlinedTextField(
                                        value = title,
                                        onValueChange = { title = it },
                                        label = { Text(if (contentType == "vocab") "الْكَلِمَةُ" else "الْعُنْوَانُ") },
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    OutlinedTextField(
                                        value = primary,
                                        onValueChange = { primary = it },
                                        label = {
                                            Text(
                                                when (contentType) {
                                                    "vocab" -> "الْمَعْنَى أَوِ التَّرْجَمَةُ"
                                                    "story" -> "صَفَحَاتُ الْقِصَّةِ (فَقْرَةٌ فِي كُلِّ سَطْرٍ)"
                                                    "worksheet" -> "عَنَاصِرُ وَرَقَةِ الْعَمَلِ (عُنْصُرٌ فِي كُلِّ سَطْرٍ)"
                                                    else -> "نَصُّ الْقِرَاءَةِ"
                                                }
                                            )
                                        },
                                        minLines = 3,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    OutlinedTextField(
                                        value = secondary,
                                        onValueChange = { secondary = it },
                                        label = {
                                            Text(
                                                when (contentType) {
                                                    "story" -> "الْعِبْرَةُ أَوِ الدَّرْسُ"
                                                    "vocab" -> "جُمْلَةٌ تَوْضِيحِيَّةٌ"
                                                    else -> "مُلَاحَظَاتٌ أَوْ تَعْلِيمَاتٌ"
                                                }
                                            )
                                        },
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    Button(
                                        onClick = {
                                            if (title.isNotBlank() && primary.isNotBlank()) {
                                                viewModel.addCustomContent(contentType, langCode, title.trim(), primary.trim(), secondary.trim())
                                                title = ""
                                                primary = ""
                                                secondary = ""
                                                savedNotice = true
                                            }
                                        },
                                        shape = RoundedCornerShape(16.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = SagePrimary),
                                        modifier = Modifier.fillMaxWidth().testTag("save_custom_content_button")
                                    ) {
                                        Text("حِفْظٌ فِي الْمَنْهَجِ")
                                    }
                                    FeedbackBanner(savedNotice, true, "تَمَّتِ الْإِضَافَةُ!", "الْمُحْتَوَى الْجَدِيدُ مُتَاحٌ الْآنَ فِي الْقِسْمِ الْمُخْتَصِّ.") {
                                        savedNotice = false
                                    }
                                }
                            }
                        }

                        item { Text("الْمُحْتَوَى الْمُضَافُ (${customContent.size})", style = MaterialTheme.typography.titleMedium) }
                        items(customContent, key = { it.id }) { item ->
                            Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = SkyContainer)) {
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().padding(12.dp)) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("[${item.contentType} · ${item.languageCode}] ${item.title}", style = MaterialTheme.typography.titleMedium)
                                        Text(item.primaryText.take(80), style = MaterialTheme.typography.bodyMedium)
                                    }
                                    IconButton(onClick = { viewModel.deleteCustomContent(item.id) }) {
                                        Icon(Icons.Filled.DeleteOutline, contentDescription = "حذف المحتوى")
                                    }
                                }
                            }
                        }
                    }
                }

                ParentTab.SETTINGS -> {
                    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        item {
                            Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)) {
                                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text("الْمُؤَثِّرَاتُ الصَّوْتِيَّةُ", style = MaterialTheme.typography.titleMedium)
                                            Text("نَغَمَاتُ التَّشْجِيعِ عِنْدَ الْإِجَابَةِ الصَّحِيحَةِ", style = MaterialTheme.typography.bodyMedium)
                                        }
                                        Switch(checked = sfxEnabled, onCheckedChange = { viewModel.setSoundEffectsEnabled(it) })
                                    }
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text("السَّرْدُ الصَّوْتِيُّ التِّلْقَائِيُّ فِي الْقِصَصِ", style = MaterialTheme.typography.titleMedium)
                                            Text("قِرَاءَةُ كُلِّ صَفْحَةٍ تِلْقَائِيًّا عِنْدَ فَتْحِهَا", style = MaterialTheme.typography.bodyMedium)
                                        }
                                        Switch(checked = autoNarration, onCheckedChange = { viewModel.setAutoNarrationEnabled(it) })
                                    }
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text("الْمُزَامَنَةُ السَّحَابِيَّةُ (اخْتِيَارِيَّةٌ مُسْتَقْبَلًا)", style = MaterialTheme.typography.titleMedium)
                                            Text("الْوَضْعُ الْحَالِيُّ: حِفْظٌ مَحَلِّيٌّ دُونَ إِنْتَرْنِت", style = MaterialTheme.typography.bodyMedium)
                                        }
                                        Switch(checked = cloudSync, onCheckedChange = { viewModel.setCloudSyncEnabled(it) })
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
