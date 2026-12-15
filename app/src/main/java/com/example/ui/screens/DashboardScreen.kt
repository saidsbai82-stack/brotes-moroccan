package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.model.BrotesSection
import com.example.data.model.ChildLevel
import com.example.ui.components.PillChip
import com.example.ui.components.sectionThemeFor
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.AmberTertiary
import com.example.ui.theme.CairoFontFamily
import com.example.ui.theme.GoldStar
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SkySecondary
import com.example.viewmodel.BrotesViewModel
import com.example.ui.components.AssetImage

@Composable
fun DashboardScreen(
    viewModel: BrotesViewModel,
    onOpenSection: (BrotesSection) -> Unit,
    onOpenChildProgress: () -> Unit,
    onOpenParentDashboard: () -> Unit
) {
    val activeProfile by viewModel.activeProfile.collectAsStateWithLifecycle()
    val profiles by viewModel.profiles.collectAsStateWithLifecycle()
    val assignments by viewModel.assignments.collectAsStateWithLifecycle()
    val pendingAssignments = remember(assignments) { assignments.filter { !it.completed } }

    var showProfileDialog by remember { mutableStateOf(false) }

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing
    ) { padding ->
        BoxWithConstraints(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            val isWide = maxWidth >= 700.dp
            val columns = if (isWide) GridCells.Fixed(3) else GridCells.Fixed(2)

            LazyVerticalGrid(
                columns = columns,
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 1100.dp)
                    .align(Alignment.TopCenter)
            ) {
                // Top Profile & Parent Bar
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Surface(
                            shape = RoundedCornerShape(24.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier
                                .clickable { showProfileDialog = true }
                                .minimumInteractiveComponentSize()
                                .testTag("profile_switcher_button")
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(CircleShape)
                                        .background(SageContainer)
                                ) {
                                    Text(activeProfile?.avatarEmoji ?: "🌱", fontSize = 22.sp)
                                }
                                Spacer(Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = activeProfile?.name ?: "نور",
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    val lvl = runCatching { ChildLevel.valueOf(activeProfile?.level ?: "") }
                                        .getOrDefault(ChildLevel.SEEDLING)
                                    Text(
                                        text = lvl.label,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SagePrimary
                                    )
                                }
                            }
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = AmberContainer,
                                modifier = Modifier
                                    .clickable(onClick = onOpenChildProgress)
                                    .minimumInteractiveComponentSize()
                                    .testTag("child_progress_button")
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                ) {
                                    Icon(Icons.Filled.Star, contentDescription = "النجوم", tint = GoldStar, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("${activeProfile?.totalStars ?: 0}", style = MaterialTheme.typography.labelLarge)
                                    Spacer(Modifier.width(6.dp))
                                    Icon(Icons.Filled.EmojiEvents, contentDescription = "الإنجازات", tint = AmberTertiary, modifier = Modifier.size(18.dp))
                                }
                            }

                            IconButton(
                                onClick = onOpenParentDashboard,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(SkyContainer)
                                    .minimumInteractiveComponentSize()
                                    .testTag("parent_dashboard_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AdminPanelSettings,
                                    contentDescription = "لوحة الوالدين والمعلم",
                                    tint = SkySecondary
                                )
                            }
                        }
                    }
                }

                // Hero Garden Banner
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Card(
                        shape = RoundedCornerShape(28.dp),
                        border = androidx.compose.foundation.BorderStroke(3.dp, com.example.ui.theme.GoldStar),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(modifier = Modifier.height(168.dp)) {
                            Image(
                                painter = painterResource(R.drawable.img_hero_garden),
                                contentDescription = "حديقة براعم التعليمية",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.horizontalGradient(
                                            listOf(
                                                Color(0xE61F6F6A),
                                                Color(0x802E9685),
                                                Color.Transparent
                                            )
                                        )
                                    )
                                    .padding(18.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.Bottom,
                                    modifier = Modifier
                                        .align(Alignment.BottomEnd)
                                        .height(142.dp)
                                ) {
                                    AssetImage("content/characters/yamin-stand.webp", Modifier.height(132.dp), contentDescription = "يامين")
                                    AssetImage("content/characters/salma-clap.webp", Modifier.height(142.dp), contentDescription = "سلمى")
                                }
                                Column(modifier = Modifier.align(Alignment.CenterStart)) {
                                    Text(
                                        text = "بَرَاعِم · BROTES",
                                        style = MaterialTheme.typography.headlineLarge,
                                        color = Color.White
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        text = "الْعَبْ وَاسْتَمِعْ وَاقْرَأْ وَتَعَلَّمْ بـ ٤ لُغَاتٍ",
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = Color.White.copy(alpha = 0.94f)
                                    )
                                    Spacer(Modifier.height(8.dp))
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = Color.White.copy(alpha = 0.92f)
                                    ) {
                                        Text(
                                            text = "١٠ أَقْسَامٍ تَعْلِيمِيَّةٍ · يَعْمَلُ دُونَ إِنْتَرْنِت",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = SagePrimary,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Assigned Exercises (if created by Parent/Teacher)
                if (pendingAssignments.isNotEmpty()) {
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        Card(
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(containerColor = AmberContainer)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.AssignmentTurnedIn, contentDescription = null, tint = AmberTertiary)
                                    Spacer(Modifier.width(8.dp))
                                    Text("مَهَامٌّ مُكَلَّفٌ بِهَا مِنَ الْوَالِدَيْنِ أَوِ الْمُعَلِّمِ", style = MaterialTheme.typography.titleMedium, color = AmberTertiary)
                                }
                                Spacer(Modifier.height(8.dp))
                                pendingAssignments.take(3).forEach { task ->
                                    val targetSection = BrotesSection.entries.find { it.id == task.sectionId } ?: BrotesSection.ARABIC_LETTERS
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = Color.White,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 3.dp)
                                            .clickable { onOpenSection(targetSection) }
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.padding(10.dp)
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(task.title, style = MaterialTheme.typography.titleMedium)
                                                if (task.note.isNotBlank()) {
                                                    Text(task.note, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                                }
                                            }
                                            IconButton(onClick = { viewModel.toggleAssignmentCompleted(task.id, true) }) {
                                                Icon(Icons.Filled.CheckCircle, contentDescription = "إتمام المهمة", tint = SagePrimary)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Section Title
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("أَقْسَامُ التَّعَلُّمِ", style = MaterialTheme.typography.titleLarge)
                        Text("اخْتَرْ مَسَارَكَ الْيَوْمَ", style = MaterialTheme.typography.labelLarge, color = SagePrimary)
                    }
                }

                // 10 Learning Sections Grid
                items(BrotesSection.entries, key = { it.id }) { section ->
                    val theme = sectionThemeFor(section)
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.5.dp, theme.container),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                viewModel.audioEngine.playTapPop()
                                onOpenSection(section)
                            }
                            .testTag("section_card_${section.id}")
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp)
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(RoundedCornerShape(18.dp))
                                    .background(theme.container)
                            ) {
                                Text(
                                    text = theme.emoji,
                                    fontFamily = if (section == BrotesSection.ARABIC_LETTERS) CairoFontFamily else MaterialTheme.typography.headlineLarge.fontFamily,
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = theme.accent
                                )
                            }
                            Spacer(Modifier.height(10.dp))
                            Text(
                                text = section.titleEn,
                                style = MaterialTheme.typography.titleMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = section.titleNative,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = theme.accent,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = section.subtitle,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }

    if (showProfileDialog) {
        ProfileSwitcherDialog(
            profiles = profiles,
            activeProfileId = activeProfile?.id ?: -1L,
            onSwitch = {
                viewModel.switchProfile(it)
                showProfileDialog = false
            },
            onCreate = { name, avatar, level ->
                viewModel.createProfile(name, avatar, level)
                showProfileDialog = false
            },
            onDismiss = { showProfileDialog = false }
        )
    }
}

@Composable
private fun ProfileSwitcherDialog(
    profiles: List<com.example.data.local.ChildProfileEntity>,
    activeProfileId: Long,
    onSwitch: (Long) -> Unit,
    onCreate: (String, String, ChildLevel) -> Unit,
    onDismiss: () -> Unit
) {
    var creating by remember { mutableStateOf(false) }
    var newName by remember { mutableStateOf("") }
    val avatars = listOf("🌱", "🦊", "🦁", "🐰", "🦉", "🐢", "🦋", "🚀")
    var selectedAvatar by remember { mutableStateOf(avatars.first()) }
    var selectedLevel by remember { mutableStateOf(ChildLevel.SEEDLING) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (creating) "مَلَفُّ طِفْلٍ جَدِيدٌ" else "اخْتَرْ مَلَفَّ الطِّفْلِ") },
        text = {
            if (!creating) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    profiles.forEach { p ->
                        val active = p.id == activeProfileId
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (active) SageContainer else MaterialTheme.colorScheme.surfaceVariant,
                            border = if (active) BorderStroke(1.5.dp, SagePrimary) else null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onSwitch(p.id) }
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(12.dp)
                            ) {
                                Text(p.avatarEmoji, fontSize = 24.sp)
                                Spacer(Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(p.name, style = MaterialTheme.typography.titleMedium)
                                    Text("${p.totalStars} ⭐", style = MaterialTheme.typography.labelSmall)
                                }
                                if (active) Icon(Icons.Filled.CheckCircle, contentDescription = "نشط", tint = SagePrimary)
                            }
                        }
                    }
                    OutlinedButton(
                        onClick = { creating = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Filled.PersonAdd, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("إِضَافَةُ طِفْلٍ جَدِيدٍ")
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = newName,
                        onValueChange = { newName = it },
                        label = { Text("الِاسْمُ أَوِ اللَّقَبُ") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text("الصُّورَةُ الرَّمْزِيَّةُ:", style = MaterialTheme.typography.labelLarge)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(avatars) { av ->
                            PillChip(av, selectedAvatar == av, { selectedAvatar = av }, selectedColor = SagePrimary)
                        }
                    }
                    Text("الْمُسْتَوَى:", style = MaterialTheme.typography.labelLarge)
                    ChildLevel.entries.forEach { lvl ->
                        PillChip(lvl.label, selectedLevel == lvl, { selectedLevel = lvl }, selectedColor = SkySecondary)
                    }
                }
            }
        },
        confirmButton = {
            if (creating) {
                Button(onClick = { onCreate(newName.ifBlank { "برعم" }, selectedAvatar, selectedLevel) }) {
                    Text("إِنْشَاءٌ")
                }
            } else {
                TextButton(onClick = onDismiss) { Text("إِغْلَاقٌ") }
            }
        },
        dismissButton = {
            if (creating) {
                TextButton(onClick = { creating = false }) { Text("رُجُوعٌ") }
            }
        }
    )
}
