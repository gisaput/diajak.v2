package com.diajak.app

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.ConfirmationNumber
import androidx.compose.material.icons.outlined.Event
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import com.diajak.app.data.Me
import com.diajak.app.data.SampleEvents
import com.diajak.app.ui.components.BottomBar
import com.diajak.app.ui.components.NavItem
import com.diajak.app.ui.screens.*
import com.diajak.app.ui.theme.Diajak

private enum class Step { Detail, Review, Success }

private val UserNav = listOf(
    NavItem("home", "Beranda", Icons.Outlined.Home),
    NavItem("fav", "Favorit", Icons.Outlined.FavoriteBorder),
    NavItem("act", "Aktivitas", Icons.Outlined.ConfirmationNumber),
    NavItem("msg", "Pesan", Icons.Outlined.ChatBubbleOutline),
    NavItem("me", "Profil", Icons.Outlined.PersonOutline),
)
private val CreatorNav = listOf(
    NavItem("today", "Hari ini", Icons.Outlined.CalendarToday),
    NavItem("cact", "Aktivitas", Icons.Outlined.Event),
    NavItem("msg", "Pesan", Icons.Outlined.ChatBubbleOutline),
    NavItem("saldo", "Saldo", Icons.Outlined.AccountBalanceWallet),
    NavItem("jejak", "Jejak", Icons.Outlined.Explore),
)

@Composable
fun DiajakApp() {
    val c = Diajak.colors
    var loggedIn by rememberSaveable { mutableStateOf(false) }
    var creator by rememberSaveable { mutableStateOf(false) }
    var tab by rememberSaveable { mutableStateOf("home") }
    var openId by rememberSaveable { mutableStateOf<Int?>(null) }
    var step by rememberSaveable { mutableStateOf(Step.Detail) }
    var qty by rememberSaveable { mutableIntStateOf(1) }
    val favs = remember { mutableStateListOf(3) }
    val joined = remember { mutableStateListOf<Int>() }

    fun toggleFav(id: Int) { if (id in favs) favs.remove(id) else favs.add(id) }
    fun setMode(isCreator: Boolean) { creator = isCreator; tab = if (isCreator) "today" else "home" }

    val event = openId?.let { id -> SampleEvents.firstOrNull { it.id == id } }
    BackHandler(enabled = event != null) {
        when (step) {
            Step.Detail -> openId = null
            Step.Review -> step = Step.Detail
            Step.Success -> { openId = null; step = Step.Detail }
        }
    }

    Surface(Modifier.fillMaxSize(), color = c.bg, contentColor = c.fg) {
        if (!loggedIn) {
            LoginScreen(Me.name, Me.email) { loggedIn = true }
        } else if (event != null) {
            when (step) {
                Step.Detail -> DetailScreen(event, event.id in favs, { openId = null }, { toggleFav(event.id) }) {
                    qty = 1; step = Step.Review
                }
                Step.Review -> ReviewScreen(event, qty, { qty = if (qty >= 4) 1 else qty + 1 },
                    { step = Step.Detail }) {
                    if (event.id !in joined) joined.add(event.id)
                    step = Step.Success
                }
                Step.Success -> SuccessScreen(event) { openId = null; step = Step.Detail; tab = "act"; creator = false }
            }
        } else {
            Column(Modifier.fillMaxSize().statusBarsPadding()) {
                Box(Modifier.weight(1f)) {
                    when (tab) {
                        "home" -> HomeScreen(Me.first, SampleEvents, favs, ::toggleFav) { openId = it; step = Step.Detail }
                        "fav" -> FavoritesScreen(SampleEvents, favs, ::toggleFav) { openId = it; step = Step.Detail }
                        "act" -> ActivityScreen(SampleEvents, joined) { }
                        "msg" -> MessagesScreen()
                        "me" -> ProfileScreen(Me.name, Me.city, { setMode(true) }) { loggedIn = false; setMode(false) }
                        "today" -> CreatorTodayScreen()
                        "cact" -> CreatorActivitiesScreen(SampleEvents)
                        "saldo" -> CreatorBalanceScreen()
                        "jejak" -> CreatorReviewsScreen { setMode(false) }
                    }
                }
                BottomBar(if (creator) CreatorNav else UserNav, tab) { tab = it }
            }
        }
    }
}
