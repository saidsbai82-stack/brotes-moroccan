package com.example.ui.screens

import android.graphics.Paint
import android.graphics.Typeface
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.res.ResourcesCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.curriculum.ArabicAlphabetCatalog
import com.example.ui.components.BrotesTopBar
import com.example.ui.components.FeedbackBanner
import com.example.ui.components.ListenButton
import com.example.ui.components.PillChip
import com.example.ui.theme.CoralAccent
import com.example.ui.theme.CoralContainer
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.SkySecondary
import com.example.viewmodel.BrotesViewModel
import kotlin.math.hypot

private enum class WritingScript(val label: String) {
    ARABIC_LETTERS("الْحُرُوفُ الْعَرَبِيَّةُ"),
    ARABIC_WORDS("مَقَاطِعُ وَكَلِمَاتٌ"),
    LATIN_UPPER("حُرُوفٌ كَبِيرَةٌ A–Z"),
    LATIN_LOWER("حُرُوفٌ صَغِيرَةٌ a–z"),
    MULTILINGUAL_WORDS("كَلِمَاتٌ فَرَنْسِيَّةٌ / إِسْبَانِيَّةٌ / إِنْجِلِيزِيَّةٌ")
}

private enum class ArabicWriteForm(val label: String) {
    ISOLATED("مُنْفَصِلٌ"),
    INITIAL("أَوَّلُ الْكَلِمَةِ"),
    MEDIAL("وَسَطُ الْكَلِمَةِ"),
    FINAL_CONNECTED("آخِرٌ مُتَّصِلٌ"),
    FINAL_ISOLATED("آخِرٌ مُنْفَصِلٌ")
}

private enum class WritingMode(val label: String) {
    TRACE("تَتَبُّعٌ"),
    COPY("نَسْخٌ"),
    MEMORY("مِنَ الذَّاكِرَةِ")
}

private data class DrawnStroke(
    val points: List<Offset>,
    val color: Color
)

@Composable
fun WritingBoardScreen(
    viewModel: BrotesViewModel,
    initialArabicLetterId: String? = null,
    onBack: () -> Unit
) {
    val activeProfile by viewModel.activeProfile.collectAsStateWithLifecycle()
    val writingHistory by viewModel.writingProgress.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val arabicTypeface = remember {
        ResourcesCompat.getFont(context, R.font.cairo) ?: Typeface.DEFAULT_BOLD
    }
    val latinTypeface = remember {
        ResourcesCompat.getFont(context, R.font.fredoka) ?: Typeface.DEFAULT_BOLD
    }

    var script by remember { mutableStateOf(WritingScript.ARABIC_LETTERS) }
    var arabicForm by remember { mutableStateOf(ArabicWriteForm.ISOLATED) }
    var mode by remember { mutableStateOf(WritingMode.TRACE) }
    var peekMemory by remember { mutableStateOf(false) }

    val arabicLetters = ArabicAlphabetCatalog.allLetters
    val initialIdx = remember(initialArabicLetterId) {
        arabicLetters.indexOfFirst { it.id == initialArabicLetterId }.coerceAtLeast(0)
    }
    var selectedArabicIdx by remember { mutableIntStateOf(initialIdx) }
    var selectedWordIdx by remember { mutableIntStateOf(0) }
    var selectedLatinIdx by remember { mutableIntStateOf(0) }

    val arabicSyllablesAndWords = remember {
        listOf(
            "بَ" to "بَاءٌ مَفْتُوحَةٌ", "بُو" to "بَاءٌ مَعَ مَدِّ الْوَاوِ", "بِي" to "بَاءٌ مَعَ مَدِّ الْيَاءِ",
            "بَيْت" to "بَيْتٌ", "قَمَر" to "قَمَرٌ", "شَمْس" to "شَمْسٌ", "أَسَد" to "أَسَدٌ", "كِتَاب" to "كِتَابٌ"
        )
    }
    val latinUpper = remember { ('A'..'Z').map { it.toString() } + listOf("Ñ", "É") }
    val latinLower = remember { ('a'..'z').map { it.toString() } + listOf("ñ", "é") }
    val multilingualWords = remember {
        listOf(
            Triple("Chat", "fr", "فَرَنْسِيَّةٌ: قِطٌّ"),
            Triple("Soleil", "fr", "فَرَنْسِيَّةٌ: شَمْسٌ"),
            Triple("Casa", "es", "إِسْبَانِيَّةٌ: بَيْتٌ"),
            Triple("Piña", "es", "إِسْبَانِيَّةٌ: أَنَانَاسٌ"),
            Triple("Apple", "en", "إِنْجِلِيزِيَّةٌ: تُفَّاحَةٌ"),
            Triple("Tree", "en", "إِنْجِلِيزِيَّةٌ: شَجَرَةٌ")
        )
    }

    val targetText: String
    val targetLang: String
    val directionHint: String
    when (script) {
        WritingScript.ARABIC_LETTERS -> {
            val l = arabicLetters[selectedArabicIdx]
            targetText = when (arabicForm) {
                ArabicWriteForm.ISOLATED -> l.forms.isolated
                ArabicWriteForm.INITIAL -> l.forms.initial
                ArabicWriteForm.MEDIAL -> l.forms.medial
                ArabicWriteForm.FINAL_CONNECTED -> l.forms.finalConnected
                ArabicWriteForm.FINAL_ISOLATED -> l.forms.finalIsolated
            }
            targetLang = "ar"
            directionHint = "← اُكْتُبْ مِنَ الْيَمِينِ إِلَى الْيَسَارِ"
        }
        WritingScript.ARABIC_WORDS -> {
            val pair = arabicSyllablesAndWords[selectedWordIdx % arabicSyllablesAndWords.size]
            targetText = pair.first
            targetLang = "ar"
            directionHint = "← صِلِ الْحُرُوفَ بِانْسِيَابِيَّةٍ مِنَ الْيَمِينِ إِلَى الْيَسَارِ (${pair.second})"
        }
        WritingScript.LATIN_UPPER -> {
            targetText = latinUpper[selectedLatinIdx % latinUpper.size]
            targetLang = "en"
            directionHint = "→ ابْدَأْ مِنَ الْأَعْلَى وَاكْتُبْ مِنَ الْيَسَارِ إِلَى الْيَمِينِ"
        }
        WritingScript.LATIN_LOWER -> {
            targetText = latinLower[selectedLatinIdx % latinLower.size]
            targetLang = "en"
            directionHint = "→ حَافِظْ عَلَى الْحُرُوفِ الصَّغِيرَةِ بَيْنَ السَّطْرَيْنِ"
        }
        WritingScript.MULTILINGUAL_WORDS -> {
            val item = multilingualWords[selectedWordIdx % multilingualWords.size]
            targetText = item.first
            targetLang = item.second
            directionHint = "→ ${item.third}"
        }
    }

    val strokes = remember(script, arabicForm, selectedArabicIdx, selectedLatinIdx, selectedWordIdx) {
        mutableStateListOf<DrawnStroke>()
    }
    var currentStroke by remember { mutableStateOf<List<Offset>>(emptyList()) }
    val penColors = listOf(Color(0xFF1F2A24), SagePrimary, SkySecondary, CoralAccent, Color(0xFF7B61C9))
    var activeColor by remember { mutableStateOf(penColors[1]) }

    var feedbackMsg by remember(script, arabicForm, selectedArabicIdx, selectedLatinIdx, selectedWordIdx) {
        mutableStateOf<Pair<Boolean, String>?>(null)
    }

    Scaffold(
        topBar = {
            BrotesTopBar(
                title = "لَوْحَةُ الْكِتَابَةِ وَالْخَطِّ",
                subtitle = "${writingHistory.size} تَدْرِيبَاتٍ مَحْفُوظَةٍ",
                onBack = onBack,
                stars = activeProfile?.totalStars,
                accentColor = CoralAccent
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(WritingScript.entries) { s ->
                    PillChip(s.label, script == s, {
                        script = s
                        peekMemory = false
                    }, selectedColor = CoralAccent)
                }
            }

            when (script) {
                WritingScript.ARABIC_LETTERS -> {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(arabicLetters.indices.toList()) { idx ->
                            val l = arabicLetters[idx]
                            PillChip(l.displayLetter, selectedArabicIdx == idx, {
                                selectedArabicIdx = idx
                                viewModel.audioEngine.speak(l.nameAr, "ar")
                            }, selectedColor = SagePrimary)
                        }
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(ArabicWriteForm.entries) { f ->
                            PillChip(f.label, arabicForm == f, { arabicForm = f }, selectedColor = SkySecondary)
                        }
                    }
                }
                WritingScript.ARABIC_WORDS -> {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(arabicSyllablesAndWords.indices.toList()) { idx ->
                            val w = arabicSyllablesAndWords[idx]
                            PillChip(w.first, selectedWordIdx % arabicSyllablesAndWords.size == idx, {
                                selectedWordIdx = idx
                                viewModel.audioEngine.speak(w.first, "ar")
                            }, selectedColor = SagePrimary)
                        }
                    }
                }
                WritingScript.LATIN_UPPER, WritingScript.LATIN_LOWER -> {
                    val list = if (script == WritingScript.LATIN_UPPER) latinUpper else latinLower
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(list.indices.toList()) { idx ->
                            val ch = list[idx]
                            PillChip(ch, selectedLatinIdx % list.size == idx, {
                                selectedLatinIdx = idx
                                viewModel.audioEngine.speak(ch, "en")
                            }, selectedColor = SkySecondary)
                        }
                    }
                }
                WritingScript.MULTILINGUAL_WORDS -> {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(multilingualWords.indices.toList()) { idx ->
                            val item = multilingualWords[idx]
                            PillChip(item.first, selectedWordIdx % multilingualWords.size == idx, {
                                selectedWordIdx = idx
                                viewModel.audioEngine.speak(item.first, item.second)
                            }, selectedColor = CoralAccent)
                        }
                    }
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                WritingMode.entries.forEach { m ->
                    PillChip(m.label, mode == m, {
                        mode = m
                        peekMemory = false
                    }, selectedColor = CoralAccent)
                }
                Spacer(Modifier.weight(1f))
                ListenButton(
                    label = "اِسْتَمِعْ",
                    onClick = { viewModel.audioEngine.speak(targetText, targetLang) }
                )
            }

            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = CoralContainer)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(directionHint, style = MaterialTheme.typography.bodyMedium)
                    }
                    if (mode == WritingMode.COPY) {
                        Surface(shape = RoundedCornerShape(14.dp), color = Color.White) {
                            Text(
                                text = targetText,
                                fontSize = 32.sp,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                            )
                        }
                    } else if (mode == WritingMode.MEMORY) {
                        OutlinedButton(
                            onClick = { peekMemory = !peekMemory },
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(if (peekMemory) Icons.Filled.VisibilityOff else Icons.Filled.Visibility, contentDescription = null)
                            Spacer(Modifier.width(4.dp))
                            Text(if (peekMemory) targetText else "تَلْمِيحٌ")
                        }
                    }
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
                    .clip(RoundedCornerShape(26.dp))
                    .background(Color.White)
                    .border(2.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(26.dp))
                    .testTag("writing_canvas")
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(script, arabicForm, selectedArabicIdx, selectedLatinIdx, selectedWordIdx, activeColor) {
                            detectDragGestures(
                                onDragStart = { start -> currentStroke = listOf(start) },
                                onDrag = { change, _ ->
                                    change.consume()
                                    currentStroke = currentStroke + change.position
                                },
                                onDragEnd = {
                                    if (currentStroke.isNotEmpty()) {
                                        strokes.add(DrawnStroke(currentStroke, activeColor))
                                    }
                                    currentStroke = emptyList()
                                }
                            )
                        }
                ) {
                    val w = size.width
                    val h = size.height

                    drawLine(Color(0xFFE5EAF0), Offset(24f, h * 0.25f), Offset(w - 24f, h * 0.25f), strokeWidth = 3f)
                    drawLine(Color(0xFFD5E3F0), Offset(24f, h * 0.50f), Offset(w - 24f, h * 0.50f), strokeWidth = 3f)
                    drawLine(Color(0xFFBFD4E8), Offset(24f, h * 0.72f), Offset(w - 24f, h * 0.72f), strokeWidth = 4f)

                    val isRtl = (targetLang == "ar")
                    val arrowY = h * 0.14f
                    val arrowStart = if (isRtl) w * 0.75f else w * 0.25f
                    val arrowEnd = if (isRtl) w * 0.25f else w * 0.75f
                    drawLine(CoralAccent.copy(alpha = 0.45f), Offset(arrowStart, arrowY), Offset(arrowEnd, arrowY), strokeWidth = 5f)
                    val headDx = if (isRtl) 20f else -20f
                    drawLine(CoralAccent.copy(alpha = 0.45f), Offset(arrowEnd, arrowY), Offset(arrowEnd + headDx, arrowY - 14f), strokeWidth = 5f)
                    drawLine(CoralAccent.copy(alpha = 0.45f), Offset(arrowEnd, arrowY), Offset(arrowEnd + headDx, arrowY + 14f), strokeWidth = 5f)

                    if (mode == WritingMode.TRACE || (mode == WritingMode.MEMORY && peekMemory)) {
                        val paint = Paint().apply {
                            isAntiAlias = true
                            textAlign = Paint.Align.CENTER
                            typeface = if (targetLang == "ar") arabicTypeface else latinTypeface
                            textSize = if (targetText.length <= 2) h * 0.56f else h * 0.34f
                            color = android.graphics.Color.argb(55, 62, 142, 94)
                            style = Paint.Style.STROKE
                            strokeWidth = 5f
                            pathEffect = android.graphics.DashPathEffect(floatArrayOf(16f, 12f), 0f)
                        }
                        drawContext.canvas.nativeCanvas.drawText(
                            targetText,
                            w / 2f,
                            h * 0.68f,
                            paint
                        )
                    }

                    val allToDraw = if (currentStroke.isNotEmpty()) {
                        strokes + DrawnStroke(currentStroke, activeColor)
                    } else {
                        strokes
                    }

                    allToDraw.forEach { s ->
                        if (s.points.size == 1) {
                            drawCircle(s.color, radius = 9f, center = s.points.first())
                        } else if (s.points.size > 1) {
                            val path = Path().apply {
                                moveTo(s.points.first().x, s.points.first().y)
                                for (i in 1 until s.points.size) {
                                    val prev = s.points[i - 1]
                                    val curr = s.points[i]
                                    quadraticTo(prev.x, prev.y, (prev.x + curr.x) / 2f, (prev.y + curr.y) / 2f)
                                }
                                lineTo(s.points.last().x, s.points.last().y)
                            }
                            drawPath(
                                path = path,
                                color = s.color,
                                style = Stroke(width = 16f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                            )
                        }
                    }
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                penColors.forEach { c ->
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(c)
                            .border(
                                width = if (activeColor == c) 3.dp else 1.dp,
                                color = if (activeColor == c) Color.Black else Color.LightGray,
                                shape = CircleShape
                            )
                            .clickable { activeColor = c }
                    )
                }
                Spacer(Modifier.weight(1f))
                OutlinedButton(
                    onClick = { if (strokes.isNotEmpty()) strokes.removeAt(strokes.lastIndex) },
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.AutoMirrored.Filled.Undo, contentDescription = "تراجع")
                }
                OutlinedButton(
                    onClick = {
                        strokes.clear()
                        feedbackMsg = null
                    },
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.Filled.DeleteOutline, contentDescription = "مسح")
                }
            }

            Button(
                onClick = {
                    val totalPoints = strokes.sumOf { it.points.size }
                    val totalLength = strokes.sumOf { s ->
                        var len = 0.0
                        for (i in 1 until s.points.size) {
                            len += hypot(
                                (s.points[i].x - s.points[i - 1].x).toDouble(),
                                (s.points[i].y - s.points[i - 1].y).toDouble()
                            )
                        }
                        len
                    }
                    if (totalPoints < 6 || totalLength < 80.0) {
                        viewModel.audioEngine.playTryAgainTone()
                        feedbackMsg = false to "اُكْتُبْ أَوْ تَتَبَّعْ «$targetText» عَلَى اللَّوْحَةِ قَبْلَ التَّحَقُّقِ!"
                    } else {
                        val accuracy = ((totalLength / 420.0) * 100.0).toInt().coerceIn(65, 98)
                        val scriptKey = if (targetLang == "ar") "arabic" else "latin"
                        val formKey = if (script == WritingScript.ARABIC_LETTERS) arabicForm.label else script.label
                        viewModel.recordWritingAttempt(scriptKey, targetText, formKey, accuracy) { stars ->
                            viewModel.audioEngine.playStarFanfare()
                            feedbackMsg = true to "خَطٌّ جَمِيلٌ! الدِّقَّةُ $accuracy% · حَصَلْتَ عَلَى +$stars ⭐ وَتَمَّ الْحِفْظُ!"
                        }
                    }
                },
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SagePrimary),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("check_writing_button")
            ) {
                Icon(Icons.Filled.Check, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("تَحَقَّقْ وَاحْفَظِ الْكِتَابَةَ")
            }

            feedbackMsg?.let { (ok, msg) ->
                FeedbackBanner(
                    visible = true,
                    isCorrect = ok,
                    title = if (ok) "أَحْسَنْتَ!" else "وَاصِلِ التَّدْرِيبَ!",
                    explanation = msg
                )
            }
        }
    }
}
