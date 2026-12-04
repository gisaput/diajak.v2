package com.diajak.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.SwapHoriz
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.diajak.app.data.SampleChats
import com.diajak.app.ui.components.*
import com.diajak.app.ui.theme.*

@Composable
fun MessagesScreen() {
    val c = Diajak.colors
    var seg by rememberSaveable { mutableStateOf("Grup") }
    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = Dim.screenH, end = Dim.screenH, top = Sp.x4, bottom = Sp.x6),
    ) {
        item { ScreenHeader("Pesan") }
        item {
            Row(Modifier.padding(top = Sp.x4, bottom = Sp.x5), horizontalArrangement = Arrangement.spacedBy(Sp.x2)) {
                listOf("Grup", "Anggota").forEach { s -> DiajakChip(s, s == seg) { seg = s } }
            }
        }
        items(SampleChats) { chat ->
            Row(
                Modifier.fillMaxWidth().bottomBorder(c.line).padding(vertical = Sp.x4),
                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(Sp.x3),
            ) {
                Box(Modifier.size(Dim.tap).clip(CircleShape).background(c.chip), contentAlignment = Alignment.Center) {
                    Text(chat.emoji, fontSize = 20.sp)
                }
                Column(Modifier.weight(1f)) {
                    Text(chat.name, style = DiajakType.bodyBold, color = c.fg)
                    Text(chat.last, style = DiajakType.caption, color = c.mute, maxLines = 1)
                }
                Text(chat.time, style = DiajakType.caption, color = c.mute)
            }
        }
    }
}

@Composable
private fun MenuRow(icon: ImageVector, label: String, onClick: () -> Unit = {}) {
    val c = Diajak.colors
    Row(
        Modifier.fillMaxWidth().clickable(onClick = onClick).bottomBorder(c.line).padding(vertical = Sp.x4),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(Sp.x3),
    ) {
        Icon(icon, null, tint = c.fg, modifier = Modifier.size(Dim.iconMd))
        Text(label, style = DiajakType.body, color = c.fg, modifier = Modifier.weight(1f))
        Icon(Icons.Outlined.ChevronRight, null, tint = c.mute, modifier = Modifier.size(Dim.iconSm))
    }
}

@Composable
fun ProfileScreen(name: String, city: String, onCreator: () -> Unit, onLogout: () -> Unit) {
    val c = Diajak.colors
    Box(Modifier.fillMaxSize()) {
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = Dim.screenH)
                .padding(top = Sp.x4, bottom = 96.dp),
        ) {
            ScreenHeader("Profil")
            Column(Modifier.fillMaxWidth().padding(vertical = Sp.x5), horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.size(96.dp).clip(CircleShape).background(Accent), contentAlignment = Alignment.Center) {
                    Text(name.take(1), fontSize = 40.sp, color = OnAccent, style = DiajakType.pageTitle.copy(fontSize = 40.sp, lineHeight = 48.sp))
                }
                Text(name, style = DiajakType.profileName, color = c.fg, modifier = Modifier.padding(top = Sp.x3))
                Text(city, style = DiajakType.caption, color = c.mute, textAlign = TextAlign.Center)
            }
            StatsCard("12" to "Ajakan", "8" to "Ulasan", "34" to "Teman")
            Spacer(Modifier.height(Sp.x5))
            MenuRow(Icons.Outlined.Settings, "Pengaturan")
            MenuRow(Icons.Outlined.HelpOutline, "Pusat bantuan")
            MenuRow(Icons.AutoMirrored.Outlined.Logout, "Keluar", onLogout)
        }
        FloatingPill(
            "Pindah ke mode kreator", Icons.Outlined.SwapHoriz, onCreator,
            Modifier.align(Alignment.BottomCenter).padding(bottom = Sp.x4),
        )
    }
}
