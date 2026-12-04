package com.diajak.app.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.diajak.app.ui.theme.*
import kotlinx.coroutines.delay

@Composable
private fun GoogleG(modifier: Modifier = Modifier) {
    // Pendekatan logo "G"; ganti dengan aset resmi Google untuk produksi.
    Canvas(modifier.size(Dim.iconMd)) {
        val sw = 4.dp.toPx()
        val inset = sw / 2f
        val box = Size(size.width - sw, size.height - sw)
        val tl = Offset(inset, inset)
        fun arc(color: Color, start: Float, sweep: Float) =
            drawArc(color, start, sweep, false, tl, box, style = Stroke(sw))
        arc(Color(0xFFEA4335), 210f, 105f)
        arc(Color(0xFFFBBC05), 150f, 60f)
        arc(Color(0xFF34A853), 60f, 90f)
        arc(Color(0xFF4285F4), -45f, 105f)
        drawLine(Color(0xFF4285F4), Offset(size.width / 2f, size.height / 2f),
            Offset(size.width - inset, size.height / 2f), sw)
    }
}

@Composable
private fun MiniTag(emoji: String, title: String, caption: String, front: Boolean, modifier: Modifier = Modifier) {
    val c = Diajak.colors
    val brush = if (front) Brush.linearGradient(listOf(AccentGradA, AccentGradB, AccentGradC))
    else Brush.linearGradient(listOf(c.chip, c.chip))
    val fg = if (front) OnAccent else c.mute
    Box(modifier.size(200.dp, 248.dp)) {
        Column(
            Modifier.fillMaxSize().then(if (front) Modifier.shadow(8.dp, TagShape) else Modifier)
                .clip(TagShape).background(brush)
                .then(if (!front) Modifier.border(1.dp, c.line, TagShape) else Modifier)
                .padding(start = Sp.x5, end = Sp.x5, top = 56.dp, bottom = Sp.x5),
        ) {
            Text(emoji, fontSize = 48.sp)
            Spacer(Modifier.weight(1f))
            Text(title, style = DiajakType.eventTitle.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.ExtraBold), color = fg)
            Text(caption, style = DiajakType.caption, color = fg.copy(alpha = 0.85f))
        }
        Box(Modifier.align(Alignment.TopCenter).offset(y = 13.dp).size(22.dp).border(3.dp, TagRing, CircleShape))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(accountName: String, accountEmail: String, onSuccess: () -> Unit) {
    val c = Diajak.colors
    var chooser by remember { mutableStateOf(false) }
    var loading by remember { mutableStateOf(false) }
    LaunchedEffect(loading) { if (loading) { delay(900); onSuccess() } }

    Column(
        Modifier.fillMaxSize().background(c.bg).statusBarsPadding().navigationBarsPadding()
            .padding(horizontal = Dim.screenH, vertical = Sp.x6),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("diajak", style = DiajakType.profileName, color = c.fg)
            Box(Modifier.padding(start = Sp.x1, top = 6.dp).size(8.dp).background(Accent, CircleShape))
        }
        Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
            MiniTag("☕", "Ngopi santai", "Minggu · 10.00", false,
                Modifier.offset(x = (-30).dp, y = 10.dp).rotate(-9f))
            MiniTag("🎲", "Malam board game", "Sabtu · 19.00", true,
                Modifier.offset(x = 26.dp, y = (-6).dp).rotate(6f))
        }
        Text("Cari teman, ajak, lalu jalan.", style = DiajakType.pageTitle, color = c.fg)
        Spacer(Modifier.height(Sp.x2))
        Text("Gabung ajakan seru di sekitarmu atau buat sendiri. Cukup satu akun Google.",
            style = DiajakType.body, color = c.mute)
        Spacer(Modifier.height(Sp.x6))
        Row(
            Modifier.fillMaxWidth().height(Dim.cta).clip(DiajakShapes.md)
                .border(1.dp, c.line, DiajakShapes.md)
                .clickable(enabled = !loading) { chooser = true },
            horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically,
        ) {
            if (loading) {
                CircularProgressIndicator(Modifier.size(Dim.iconMd), color = Accent, trackColor = c.line, strokeWidth = 3.dp)
                Spacer(Modifier.width(Sp.x3))
                Text("Menghubungkan…", style = DiajakType.button, color = c.fg)
            } else {
                GoogleG()
                Spacer(Modifier.width(Sp.x3))
                Text("Lanjutkan dengan Google", style = DiajakType.button, color = c.fg)
            }
        }
        Text("Dengan melanjutkan, kamu setuju dengan Syarat Layanan dan Kebijakan Privasi Diajak.",
            style = DiajakType.caption, color = c.mute, textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(top = Sp.x4, start = Sp.x2, end = Sp.x2))
    }

    if (chooser) {
        ModalBottomSheet(
            onDismissRequest = { chooser = false },
            containerColor = c.bg, shape = DiajakShapes.sheet,
        ) {
            Column(Modifier.padding(horizontal = Dim.screenH).padding(bottom = Sp.x6).navigationBarsPadding()) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(Sp.x3)) {
                    GoogleG()
                    Text("Pilih akun", style = DiajakType.sectionTitle, color = c.fg)
                }
                Text("untuk lanjut ke Diajak", style = DiajakType.caption, color = c.mute,
                    modifier = Modifier.padding(top = Sp.x1, bottom = Sp.x3))
                Row(
                    Modifier.fillMaxWidth().clickable { chooser = false; loading = true }.padding(vertical = Sp.x4),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(Sp.x3),
                ) {
                    Box(Modifier.size(Dim.tap).background(Accent, CircleShape), contentAlignment = Alignment.Center) {
                        Text(accountName.take(1), style = DiajakType.button, color = OnAccent)
                    }
                    Column {
                        Text(accountName, style = DiajakType.bodyBold, color = c.fg)
                        Text(accountEmail, style = DiajakType.caption, color = c.mute)
                    }
                }
            }
        }
    }
}
