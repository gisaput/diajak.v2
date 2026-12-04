package com.diajak.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.diajak.app.data.Event
import com.diajak.app.data.rupiah
import com.diajak.app.ui.components.*
import com.diajak.app.ui.theme.*

@Composable
private fun ActionBar(content: @Composable RowScope.() -> Unit) {
    val c = Diajak.colors
    Row(
        Modifier.fillMaxWidth().background(c.bg).topBorder(c.line).navigationBarsPadding()
            .height(Dim.actionBar).padding(horizontal = Dim.screenH),
        verticalAlignment = Alignment.CenterVertically, content = content,
    )
}

@Composable
private fun InfoRow(icon: ImageVector, label: String, value: String) {
    val c = Diajak.colors
    Row(
        Modifier.fillMaxWidth().topBorder(c.line).padding(vertical = Sp.x4),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(Sp.x3),
    ) {
        Box(Modifier.size(Dim.tap).clip(DiajakShapes.sm).background(c.chip), contentAlignment = Alignment.Center) {
            Icon(icon, null, tint = c.fg, modifier = Modifier.size(Dim.iconSm))
        }
        Column {
            Text(label.uppercase(), style = DiajakType.caps, color = c.mute)
            Text(value, style = DiajakType.bodyBold, color = c.fg)
        }
    }
}

@Composable
fun DetailScreen(e: Event, fav: Boolean, onBack: () -> Unit, onFav: () -> Unit, onJoin: () -> Unit) {
    val c = Diajak.colors
    Column(Modifier.fillMaxSize().background(c.bg)) {
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
            Box(
                Modifier.fillMaxWidth().height(Dim.heroHeight)
                    .background(Brush.linearGradient(listOf(e.g1, e.g2))),
            ) {
                Text(e.emoji, fontSize = 96.sp, modifier = Modifier.align(Alignment.Center))
                Row(
                    Modifier.fillMaxWidth().statusBarsPadding().padding(Sp.x4),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    RoundIconButton(Icons.AutoMirrored.Outlined.ArrowBack, "Kembali", onBack, container = Color.White, tint = Color(0xFF222222))
                    Row(horizontalArrangement = Arrangement.spacedBy(Sp.x2)) {
                        RoundIconButton(Icons.Outlined.Share, "Bagikan", {}, container = Color.White, tint = Color(0xFF222222))
                        RoundIconButton(
                            if (fav) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            "Favorit", onFav, container = Color.White,
                            tint = if (fav) Accent else Color(0xFF222222),
                        )
                    }
                }
            }
            Column(Modifier.padding(horizontal = Dim.screenH).padding(top = Sp.x5, bottom = Sp.x6)) {
                Text(e.title, style = DiajakType.pageTitle, color = c.fg)
                Text("★ ${e.rating} · ${e.reviews} ulasan", style = DiajakType.body, color = c.mute,
                    modifier = Modifier.padding(top = Sp.x1, bottom = Sp.x5))
                InfoRow(Icons.Outlined.CalendarToday, "Tanggal", e.day)
                InfoRow(Icons.Outlined.Schedule, "Waktu", e.time)
                InfoRow(Icons.Outlined.Place, "Lokasi", "${e.loc}\n${e.city}")
                InfoRow(Icons.Outlined.Person, "Penyelenggara", e.organizer)
                Text(e.desc, style = DiajakType.body, color = c.fg, modifier = Modifier.topBorder(c.line).padding(top = Sp.x4))
                Text("Sisa ${e.quota - e.joined} dari ${e.quota} kursi", style = DiajakType.caption,
                    color = c.mute, modifier = Modifier.padding(top = Sp.x3))
            }
        }
        ActionBar {
            Column(Modifier.weight(1f)) {
                Text(rupiah(e.price), style = DiajakType.price, color = c.fg)
                Text("per orang", style = DiajakType.caption, color = c.mute)
            }
            PrimaryButton("Ikuti", onJoin)
        }
    }
}

@Composable
fun ReviewScreen(e: Event, qty: Int, onQty: () -> Unit, onBack: () -> Unit, onNext: () -> Unit) {
    val c = Diajak.colors
    Column(Modifier.fillMaxSize().background(c.bg).statusBarsPadding()) {
        Column(
            Modifier.weight(1f).verticalScroll(rememberScrollState())
                .padding(horizontal = Dim.screenH).padding(top = Sp.x4, bottom = Sp.x6),
        ) {
            ScreenHeader("Tinjau", leading = {
                RoundIconButton(Icons.AutoMirrored.Outlined.ArrowBack, "Kembali", onBack)
            })
            Spacer(Modifier.height(Sp.x5))
            Row(
                Modifier.fillMaxWidth().height(IntrinsicSize.Min)
                    .clip(DiajakShapes.lg).border(1.dp, c.line, DiajakShapes.lg),
            ) {
                Box(
                    Modifier.width(112.dp).fillMaxHeight().background(Brush.linearGradient(listOf(e.g1, e.g2))),
                    contentAlignment = Alignment.Center,
                ) { Text(e.emoji, fontSize = 40.sp) }
                Column(Modifier.padding(Sp.x4), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(e.title, style = DiajakType.eventTitleSm, color = c.fg)
                    Text("${e.day} · ${e.time}", style = DiajakType.caption, color = c.mute)
                    Text(e.loc, style = DiajakType.caption, color = c.mute)
                }
            }
            Spacer(Modifier.height(Sp.x5))
            Row(Modifier.fillMaxWidth().padding(vertical = Sp.x2), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("PESERTA", style = DiajakType.caps, color = c.mute)
                    Text("$qty orang", style = DiajakType.bodyBold, color = c.fg)
                }
                SoftButton("Ubah", onQty)
            }
            Row(Modifier.fillMaxWidth().topBorder(c.line).padding(vertical = Sp.x4)) {
                Text("Total", style = DiajakType.price, color = c.fg, modifier = Modifier.weight(1f))
                Text(rupiah(e.price * qty), style = DiajakType.price, color = c.fg)
            }
            Text("Pembatalan gratis", style = DiajakType.status, color = c.ok)
        }
        ActionBar { PrimaryButton("Selanjutnya", onNext, Modifier.fillMaxWidth(), dark = true) }
    }
}

@Composable
fun SuccessScreen(e: Event, onDone: () -> Unit) {
    val c = Diajak.colors
    Column(Modifier.fillMaxSize().background(c.bg).statusBarsPadding()) {
        Column(
            Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = Dim.screenH)
                .padding(top = Sp.x6, bottom = Sp.x6),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text("Kamu sudah masuk! 🎉", style = DiajakType.profileName, color = c.fg, textAlign = TextAlign.Center)
            Text("Tunjukkan tag ini saat tiba di lokasi.", style = DiajakType.body, color = c.mute,
                textAlign = TextAlign.Center, modifier = Modifier.padding(top = Sp.x1, bottom = Sp.x6))
            TagCard(e, Modifier.fillMaxWidth())
        }
        ActionBar { PrimaryButton("Siap diajak", onDone, Modifier.fillMaxWidth()) }
    }
}
