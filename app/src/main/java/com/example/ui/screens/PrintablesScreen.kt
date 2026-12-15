package com.example.ui.screens

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color as AndroidColor
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.os.Bundle
import android.os.CancellationSignal
import android.os.ParcelFileDescriptor
import android.print.PageRange
import android.print.PrintAttributes
import android.print.PrintDocumentAdapter
import android.print.PrintDocumentInfo
import android.print.PrintManager
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Print
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.res.ResourcesCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.model.DifficultyLevel
import com.example.data.model.PrintableWorksheet
import com.example.ui.components.BrotesTopBar
import com.example.ui.components.PillChip
import com.example.ui.theme.CairoFontFamily
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SkySecondary
import com.example.viewmodel.BrotesViewModel
import java.io.FileOutputStream

@Composable
fun PrintablesScreen(
    viewModel: BrotesViewModel,
    onBack: () -> Unit
) {
    val activeProfile by viewModel.activeProfile.collectAsStateWithLifecycle()
    val customContent by viewModel.customContent.collectAsStateWithLifecycle()
    val worksheets = remember(customContent) { viewModel.getAllWorksheets() }

    var langFilter by remember { mutableStateOf<String?>(null) }
    var diffFilter by remember { mutableStateOf<DifficultyLevel?>(null) }
    var blackAndWhite by remember { mutableStateOf(true) }
    var selectedSheet by remember { mutableStateOf<PrintableWorksheet?>(null) }

    BackHandler(enabled = selectedSheet != null) {
        selectedSheet = null
    }

    Scaffold(
        topBar = {
            BrotesTopBar(
                title = selectedSheet?.title ?: "مَوَارِدُ لِلطَّبْعِ",
                subtitle = selectedSheet?.let { "مُعَايَنَةُ A4 · ${if (blackAndWhite) "نُسْخَةُ أَبْيَضَ وَأَسْوَدَ لِلطِّبَاعَةِ" else "نُسْخَةٌ مُلَوَّنَةٌ"}" }
                    ?: "أَوْرَاقُ عَمَلٍ A4 وَتَحْمِيلُ PDF وَطِبَاعَةٌ",
                onBack = { if (selectedSheet != null) selectedSheet = null else onBack() },
                stars = activeProfile?.totalStars,
                accentColor = SagePrimary
            )
        }
    ) { padding ->
        if (selectedSheet == null) {
            val filtered = worksheets.filter { ws ->
                (langFilter == null || ws.languageCode == langFilter) &&
                    (diffFilter == null || ws.difficulty == diffFilter)
            }
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
            ) {
                LazyRow(contentPadding = PaddingValues(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item { PillChip("الْكُلُّ", langFilter == null, { langFilter = null }, selectedColor = SagePrimary) }
                    item { PillChip("الْعَرَبِيَّةُ", langFilter == "ar", { langFilter = "ar" }, selectedColor = SagePrimary) }
                    item { PillChip("الرِّيَاضِيَّاتُ", langFilter == "math", { langFilter = "math" }, selectedColor = SagePrimary) }
                    item { PillChip("الْفَرَنْسِيَّةُ", langFilter == "fr", { langFilter = "fr" }, selectedColor = SagePrimary) }
                    item { PillChip("الْإِسْبَانِيَّةُ", langFilter == "es", { langFilter = "es" }, selectedColor = SagePrimary) }
                    item { PillChip("الْإِنْجِلِيزِيَّةُ", langFilter == "en", { langFilter = "en" }, selectedColor = SagePrimary) }
                }
                Spacer(Modifier.height(6.dp))
                LazyRow(contentPadding = PaddingValues(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item { PillChip("كُلُّ الْمُسْتَوَيَاتِ", diffFilter == null, { diffFilter = null }, selectedColor = SkySecondary) }
                    items(DifficultyLevel.entries) { d ->
                        PillChip(d.label, diffFilter == d, { diffFilter = d }, selectedColor = SkySecondary)
                    }
                }
                Spacer(Modifier.height(8.dp))

                LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(filtered, key = { it.id }) { sheet ->
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedSheet = sheet }
                                .testTag("printable_card_${sheet.id}")
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(14.dp)) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(54.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(SageContainer)
                                ) {
                                    Text("📄", fontSize = 26.sp)
                                }
                                Spacer(Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(sheet.title, style = MaterialTheme.typography.titleMedium)
                                    Text("${sheet.category.label} · ${sheet.difficulty.label} · A4", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
        } else {
            PrintableWorksheetPreview(
                modifier = Modifier.padding(padding),
                sheet = selectedSheet!!,
                blackAndWhite = blackAndWhite,
                onToggleBw = { blackAndWhite = it },
                viewModel = viewModel
            )
        }
    }
}

@Composable
private fun PrintableWorksheetPreview(
    modifier: Modifier = Modifier,
    sheet: PrintableWorksheet,
    blackAndWhite: Boolean,
    onToggleBw: (Boolean) -> Unit,
    viewModel: BrotesViewModel
) {
    val context = LocalContext.current
    val arabicTypeface = remember {
        ResourcesCompat.getFont(context, R.font.cairo) ?: Typeface.DEFAULT
    }

    val createPdfLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri ->
        if (uri != null) {
            try {
                val doc = buildA4PdfDocument(sheet, blackAndWhite, arabicTypeface)
                context.contentResolver.openOutputStream(uri)?.use { out ->
                    doc.writeTo(out)
                }
                doc.close()
                viewModel.audioEngine.playSuccessChime()
                viewModel.recordOutcome("printables", sheet.id, "تَصْدِيرُ PDF: ${sheet.title}", true, starsEarned = 1)
                Toast.makeText(context, "تَمَّ حَفْظُ مَلَفِّ PDF بِنَجَاحٍ!", Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                Toast.makeText(context, "تَعَذَّرَ حَفْظُ مَلَفِّ PDF: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Printer-friendly toggle & Actions
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = if (blackAndWhite) MaterialTheme.colorScheme.surfaceVariant else SkyContainer)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("نُسْخَةُ أَبْيَضَ وَأَسْوَدَ لِلطِّبَاعَةِ", style = MaterialTheme.typography.titleMedium)
                    Switch(checked = blackAndWhite, onCheckedChange = onToggleBw)
                }
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    Button(
                        onClick = {
                            printWorksheet(context, sheet, blackAndWhite, arabicTypeface)
                            viewModel.recordOutcome("printables", sheet.id, "طِبَاعَةُ: ${sheet.title}", true, starsEarned = 1)
                        },
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SagePrimary),
                        modifier = Modifier.weight(1f).testTag("print_button")
                    ) {
                        Icon(Icons.Filled.Print, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("طِبَاعَةُ A4")
                    }
                    OutlinedButton(
                        onClick = {
                            val safeName = sheet.id.replace(Regex("[^a-zA-Z0-9_-]"), "_") + ".pdf"
                            createPdfLauncher.launch(safeName)
                        },
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.weight(1f).testTag("download_pdf_button")
                    ) {
                        Icon(Icons.Filled.Download, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("تَحْمِيلُ PDF")
                    }
                }
            }
        }

        // Visual A4 Sheet Preview
        val sheetBg = Color.White
        val headerBg = if (blackAndWhite) Color(0xFFF3F3F3) else SageContainer
        val accentText = if (blackAndWhite) Color.Black else SagePrimary

        CompositionLocalProvider(
            LocalLayoutDirection provides if (sheet.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = sheetBg,
                shadowElevation = 4.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.5.dp, Color.Gray.copy(alpha = 0.45f), RoundedCornerShape(12.dp))
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(headerBg)
                            .padding(12.dp)
                    ) {
                        Column {
                            Text(
                                text = sheet.headerText,
                                fontFamily = if (sheet.isRtl) CairoFontFamily else MaterialTheme.typography.titleLarge.fontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = accentText
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = sheet.instructions,
                                fontFamily = if (sheet.isRtl) CairoFontFamily else MaterialTheme.typography.bodyMedium.fontFamily,
                                fontSize = 13.sp,
                                color = Color.DarkGray
                            )
                        }
                    }

                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = if (sheet.isRtl) "الِاسْمُ: ____________________   التَّارِيخُ: ____________" else "Name: ____________________   Date: ____________",
                        fontFamily = if (sheet.isRtl) CairoFontFamily else MaterialTheme.typography.bodyMedium.fontFamily,
                        fontSize = 13.sp,
                        color = Color.Black
                    )
                    Spacer(Modifier.height(10.dp))
                    HorizontalDivider(color = Color.LightGray)

                    sheet.rows.forEach { row ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        ) {
                            Text(
                                text = "${if (!blackAndWhite && row.emojiHint.isNotBlank()) row.emojiHint + " " else ""}${row.leftText}",
                                fontFamily = if (sheet.isRtl) CairoFontFamily else MaterialTheme.typography.bodyLarge.fontFamily,
                                fontSize = 15.sp,
                                color = Color.Black,
                                modifier = Modifier.weight(1f)
                            )
                            if (row.traceSample.isNotBlank()) {
                                Text(
                                    text = row.traceSample,
                                    fontFamily = if (sheet.isRtl) CairoFontFamily else MaterialTheme.typography.titleLarge.fontFamily,
                                    fontSize = 20.sp,
                                    color = Color.LightGray,
                                    modifier = Modifier.padding(horizontal = 8.dp)
                                )
                            }
                            if (row.rightText.isNotBlank()) {
                                Text(
                                    text = row.rightText,
                                    fontFamily = if (sheet.isRtl) CairoFontFamily else MaterialTheme.typography.bodyMedium.fontFamily,
                                    fontSize = 14.sp,
                                    color = Color.DarkGray
                                )
                            }
                        }
                        HorizontalDivider(color = Color(0xFFEEEEEE))
                    }
                }
            }
        }
    }
}

private fun buildA4PdfDocument(
    sheet: PrintableWorksheet,
    blackAndWhite: Boolean,
    arabicTypeface: Typeface
): PdfDocument {
    val doc = PdfDocument()
    // Standard A4 @ 72 DPI: 595 x 842 pt
    val pageWidth = 595
    val pageHeight = 842
    val margin = 42f
    val contentWidth = (pageWidth - margin * 2).toInt()

    var pageNum = 1
    var page = doc.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNum).create())
    var canvas = page.canvas

    val headerPaint = Paint().apply {
        color = if (blackAndWhite) AndroidColor.rgb(240, 240, 240) else AndroidColor.rgb(221, 245, 228)
    }
    val titlePaint = TextPaint().apply {
        isAntiAlias = true
        textSize = 17f
        typeface = if (sheet.isRtl) arabicTypeface else Typeface.DEFAULT_BOLD
        color = if (blackAndWhite) AndroidColor.BLACK else AndroidColor.rgb(45, 110, 72)
    }
    val bodyPaint = TextPaint().apply {
        isAntiAlias = true
        textSize = 13f
        typeface = if (sheet.isRtl) arabicTypeface else Typeface.DEFAULT
        color = AndroidColor.BLACK
    }
    val tracePaint = TextPaint().apply {
        isAntiAlias = true
        textSize = 18f
        typeface = if (sheet.isRtl) arabicTypeface else Typeface.DEFAULT_BOLD
        color = AndroidColor.LTGRAY
    }
    val linePaint = Paint().apply {
        color = AndroidColor.rgb(220, 220, 220)
        strokeWidth = 1f
    }

    fun drawWrappedText(c: Canvas, text: String, paint: TextPaint, x: Float, y: Float, maxW: Int): Float {
        val align = if (sheet.isRtl) Layout.Alignment.ALIGN_OPPOSITE else Layout.Alignment.ALIGN_NORMAL
        val layout = StaticLayout.Builder.obtain(text, 0, text.length, paint, maxW)
            .setAlignment(align)
            .build()
        c.save()
        c.translate(x, y)
        layout.draw(c)
        c.restore()
        return y + layout.height
    }

    canvas.drawRoundRect(margin, margin, pageWidth - margin, margin + 74f, 10f, 10f, headerPaint)
    var y = drawWrappedText(canvas, sheet.headerText, titlePaint, margin + 10f, margin + 12f, contentWidth - 20)
    y = drawWrappedText(canvas, sheet.instructions, bodyPaint, margin + 10f, y + 6f, contentWidth - 20)
    y = maxOf(y + 18f, margin + 90f)

    val nameLine = if (sheet.isRtl) "الِاسْمُ: ____________________   التَّارِيخُ: ____________" else "Name: ____________________   Date: ____________"
    y = drawWrappedText(canvas, nameLine, bodyPaint, margin, y, contentWidth) + 14f
    canvas.drawLine(margin, y, pageWidth - margin, y, linePaint)
    y += 12f

    for (row in sheet.rows) {
        if (y > pageHeight - 70f) {
            doc.finishPage(page)
            pageNum++
            page = doc.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNum).create())
            canvas = page.canvas
            y = margin
        }
        val rowText = buildString {
            append(row.leftText)
            if (row.rightText.isNotBlank()) append("   ·   ${row.rightText}")
        }
        y = drawWrappedText(canvas, rowText, bodyPaint, margin, y, contentWidth - 90)
        if (row.traceSample.isNotBlank()) {
            canvas.drawText(row.traceSample, pageWidth - margin - 75f, y - 4f, tracePaint)
        }
        y += 10f
        canvas.drawLine(margin, y, pageWidth - margin, y, linePaint)
        y += 10f
    }

    doc.finishPage(page)
    return doc
}

private fun printWorksheet(
    context: Context,
    sheet: PrintableWorksheet,
    blackAndWhite: Boolean,
    arabicTypeface: Typeface
) {
    val printManager = context.getSystemService(Context.PRINT_SERVICE) as? PrintManager
    if (printManager == null) {
        Toast.makeText(context, "خِدْمَةُ الطِّبَاعَةِ غَيْرُ مُتَاحَةٍ عَلَى هٰذَا الْجِهَازِ.", Toast.LENGTH_SHORT).show()
        return
    }
    val adapter = object : PrintDocumentAdapter() {
        private var pdfDoc: PdfDocument? = null

        override fun onLayout(
            oldAttributes: PrintAttributes?,
            newAttributes: PrintAttributes?,
            cancellationSignal: CancellationSignal?,
            callback: LayoutResultCallback,
            extras: Bundle?
        ) {
            if (cancellationSignal?.isCanceled == true) {
                callback.onLayoutCancelled()
                return
            }
            pdfDoc = buildA4PdfDocument(sheet, blackAndWhite, arabicTypeface)
            val info = PrintDocumentInfo.Builder("${sheet.id}.pdf")
                .setContentType(PrintDocumentInfo.CONTENT_TYPE_DOCUMENT)
                .setPageCount(pdfDoc?.pages?.size ?: 1)
                .build()
            callback.onLayoutFinished(info, true)
        }

        override fun onWrite(
            pages: Array<out PageRange>?,
            destination: ParcelFileDescriptor?,
            cancellationSignal: CancellationSignal?,
            callback: WriteResultCallback
        ) {
            try {
                FileOutputStream(destination?.fileDescriptor).use { out ->
                    pdfDoc?.writeTo(out)
                }
                callback.onWriteFinished(arrayOf(PageRange.ALL_PAGES))
            } catch (e: Exception) {
                callback.onWriteFailed(e.message)
            } finally {
                pdfDoc?.close()
                pdfDoc = null
            }
        }
    }
    printManager.print("BROTES_${sheet.id}", adapter, PrintAttributes.Builder().setMediaSize(PrintAttributes.MediaSize.ISO_A4).build())
}
