package com.diajak.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.SwapHoriz
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.sp
import com.diajak.app.data.Event
import com.diajak.app.data.SampleReviews
import com.diajak.app.ui.components.*
import com.diajak.app.ui.theme.*

private val CreatorPadding = PaddingValues(start = Dim.screenH, end = Dim.screenH, top = Sp.x4, bottom = Sp.x6)

@Composable
fun CreatorTodayScreen() {
    val c = Diajak.colors
    val pending = remember { mutableStateListOf("Rina Putri", "Budi Santoso", "Sari Dewi") }
    LazyColumn(Modifier.fillMaxSize(), contentPadding = CreatorPadding) {
        item { ScreenHeader("Hari ini") }
        item { Spacer(Modifier.height(Sp.x4)) }
        item { StatsCard("4" to "Ajakan aktif", "156" to "Peserta", "4.9" to "Rating") }
        item { SectionTitle("Perlu tindakan", Modifier.padding(top = Sp.x5, bottom = Sp.x3)) }
        items(pending.toList(), key = { it }) { who ->
            Row(
                Modifier.fillMaxWidth().topBorder(c.line).padding(vertical = Sp.x4),
                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(Sp.x3),
            ) {
                Box(Modifier.size(Dim.tap).clip(CircleShape).background(Accent), contentAlignment = Alignment.Center) {
                    Text(who.take(1), style = DiajakType.button, color = OnAccent)
                }
                Column(Modifier.weight(1f)) {
                    Text(who, style = DiajakType.bodyBold, color = c.fg, maxLines = 1)
                    Text("Minta bergabung", style = DiajakType.caption, color = c.mute)
                }
                SoftButton("Tolak", { pending.remove(who) })
                SoftButton("Setujui", { pending.remove(who) })
            }
        }
        if (pending.isEmpty()) item { Text("Semua permintaan sudah ditangani.", style = DiajakType.body, color = c.mute) }
    }
}

@Composable
fun CreatorActivitiesScreen(events: List<Event>) {
    val c = Diajak.colors
    LazyColumn(Modifier.fillMaxSize(), contentPadding = CreatorPadding) {
        item { ScreenHeader("Aktivitas") }
        item { Spacer(Modifier.height(Sp.x4)) }
        items(events, key = { it.id }) { e ->
            Row(
                Modifier.fillMaxWidth().topBorder(c.line).padding(vertical = Sp.x4),
                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(Sp.x3),
            ) {
                Box(
                    Modifier.size(Dim.tap).clip(DiajakShapes.sm).background(Brush.linearGradient(listOf(e.g1, e.g2))),
                    contentAlignment = Alignment.Center,
                ) { Text(e.emoji, fontSize = 20.sp) }
                Column(Modifier.weight(1f)) {
                    Text(e.title, style = DiajakType.bodyBold, color = c.fg, maxLines = 1)
                    Text("${e.day} · ${e.joined}/${e.quota} peserta", style = DiajakType.caption, color = c.mute, maxLines = 1)
                }
                SoftButton("Kelola", {})
            }
        }
    }
}

@Composable
fun CreatorBalanceScreen() {
    val c = Diajak.colors
    LazyColumn(Modifier.fillMaxSize(), contentPadding = CreatorPadding) {
        item { ScreenHeader("Saldo") }
        item {
            Column(Modifier.fillMaxWidth().padding(vertical = Sp.x5)) {
                Text("SALDO TERSEDIA", style = DiajakType.caps, color = c.mute)
                Text("Rp1.250.000", style = DiajakType.pageTitle, color = c.fg)
            }
        }
        item { PrimaryButton("Tarik saldo", {}, Modifier.fillMaxWidth(), dark = true) }
        item { SectionTitle("Riwayat", Modifier.padding(top = Sp.x5, bottom = Sp.x3)) }
        items(listOf("Fun Run 5K" to "+Rp420.000", "Mabar Futsal" to "+Rp315.000", "Yoga Sunrise" to "+Rp515.000")) { (n, v) ->
            Row(Modifier.fillMaxWidth().topBorder(c.line).padding(vertical = Sp.x4)) {
                Text(n, style = DiajakType.bodyBold, color = c.fg, modifier = Modifier.weight(1f))
                Text(v, style = DiajakType.bodyBold, color = c.ok)
            }
        }
    }
}

@Composable
fun CreatorReviewsScreen(onUserMode: () -> Unit) {
    val c = Diajak.colors
    Box(Modifier.fillMaxSize()) {
        LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(
            start = Dim.screenH, end = Dim.screenH, top = Sp.x4, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(Sp.x5),
        ) {
            item { ScreenHeader("Jejak") }
            item { SectionTitle("Jejak terbaru") }
            items(SampleReviews) { r ->
                Column(verticalArrangement = Arrangement.spacedBy(Sp.x1)) {
                    Text(r.who, style = DiajakType.bodyBold, color = c.fg)
                    Text("★".repeat(r.stars), style = DiajakType.body, color = Accent)
                    Text(r.text, style = DiajakType.body, color = c.fg)
                    SoftButton("Balas", {}, Modifier.padding(top = Sp.x3))
                }
            }
        }
        FloatingPill(
            "Pindah ke mode diajak", Icons.Outlined.SwapHoriz, onUserMode,
            Modifier.align(Alignment.BottomCenter).padding(bottom = Sp.x4),
        )
    }
}
