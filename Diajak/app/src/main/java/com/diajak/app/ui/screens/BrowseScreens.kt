package com.diajak.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.diajak.app.data.Categories
import com.diajak.app.data.Event
import com.diajak.app.ui.components.*
import com.diajak.app.ui.theme.*

private val ListPadding = PaddingValues(start = Dim.screenH, end = Dim.screenH, top = Sp.x4, bottom = Sp.x6)

@Composable
fun HomeScreen(
    firstName: String, events: List<Event>, favs: List<Int>,
    onFav: (Int) -> Unit, onOpen: (Int) -> Unit,
) {
    var q by rememberSaveable { mutableStateOf("") }
    var cat by rememberSaveable { mutableStateOf("Semua") }
    val shown = events.filter {
        (cat == "Semua" || it.cat == cat) &&
            (q.isBlank() || it.title.contains(q, true) || it.loc.contains(q, true))
    }
    LazyColumn(Modifier.fillMaxSize(), contentPadding = ListPadding, verticalArrangement = Arrangement.spacedBy(Sp.x5)) {
        item {
            ScreenHeader("Malam $firstName") {
                RoundIconButton(Icons.Outlined.NotificationsNone, "Notifikasi", {})
            }
        }
        item { SearchBar(q, { q = it }, "Cari ajakan seru") }
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(Sp.x2)) {
                items(Categories) { name -> DiajakChip(name, name == cat) { cat = name } }
            }
        }
        items(shown, key = { it.id }) { e -> EventCard(e, e.id in favs, { onFav(e.id) }, { onOpen(e.id) }) }
        if (shown.isEmpty()) item {
            Text("Belum ada ajakan yang cocok.", style = DiajakType.body, color = Diajak.colors.mute,
                textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth().padding(top = Sp.x6))
        }
    }
}

@Composable
fun FavoritesScreen(events: List<Event>, favs: List<Int>, onFav: (Int) -> Unit, onOpen: (Int) -> Unit) {
    val shown = events.filter { it.id in favs }
    LazyColumn(Modifier.fillMaxSize(), contentPadding = ListPadding, verticalArrangement = Arrangement.spacedBy(Sp.x5)) {
        item { ScreenHeader("Favorit") }
        items(shown, key = { it.id }) { e -> EventCard(e, true, { onFav(e.id) }, { onOpen(e.id) }) }
        if (shown.isEmpty()) item {
            Text("Belum ada favorit. Ketuk ikon hati di kartu ajakan.", style = DiajakType.body,
                color = Diajak.colors.mute, modifier = Modifier.padding(top = Sp.x2))
        }
    }
}

@Composable
fun ActivityScreen(events: List<Event>, joined: List<Int>, onOpen: (Int) -> Unit) {
    val shown = events.filter { it.id in joined }
    LazyColumn(Modifier.fillMaxSize(), contentPadding = ListPadding, verticalArrangement = Arrangement.spacedBy(Sp.x5)) {
        item { ScreenHeader("Aktivitas") }
        items(shown, key = { it.id }) { e -> TagCard(e, compact = true) }
        if (shown.isEmpty()) item {
            Text("Belum ada aktivitas. Ikuti ajakan dari Beranda.", style = DiajakType.body,
                color = Diajak.colors.mute, modifier = Modifier.padding(top = Sp.x2))
        }
    }
}
