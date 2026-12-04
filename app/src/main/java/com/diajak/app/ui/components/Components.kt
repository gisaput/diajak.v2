package com.diajak.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Search
import com.diajak.app.data.Event
import com.diajak.app.data.rupiah
import com.diajak.app.ui.theme.*

fun Modifier.topBorder(color: Color, width: Dp = 1.dp) = drawBehind {
    drawLine(color, Offset(0f, 0f), Offset(size.width, 0f), width.toPx())
}

fun Modifier.bottomBorder(color: Color, width: Dp = 1.dp) = drawBehind {
    drawLine(color, Offset(0f, size.height), Offset(size.width, size.height), width.toPx())
}

@Composable
fun ScreenHeader(
    title: String,
    leading: (@Composable () -> Unit)? = null,
    trailing: @Composable RowScope.() -> Unit = {},
) {
    Row(Modifier.fillMaxWidth().height(Dim.tap), verticalAlignment = Alignment.CenterVertically) {
        leading?.let { it(); Spacer(Modifier.width(Sp.x3)) }
        Text(title, style = DiajakType.pageTitle.copy(lineHeight = 40.sp), color = Diajak.colors.fg,
            modifier = Modifier.weight(1f))
        trailing()
    }
}

@Composable
fun SectionTitle(text: String, modifier: Modifier = Modifier) =
    Text(text, style = DiajakType.sectionTitle, color = Diajak.colors.fg, modifier = modifier)

@Composable
fun RoundIconButton(
    icon: ImageVector, desc: String, onClick: () -> Unit,
    modifier: Modifier = Modifier, container: Color = Diajak.colors.chip, tint: Color = Diajak.colors.fg,
) {
    Box(
        modifier.size(Dim.tap).clip(CircleShape).background(container)
            .clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) { Icon(icon, desc, tint = tint, modifier = Modifier.size(Dim.iconSm)) }
}

@Composable
fun PrimaryButton(
    text: String, onClick: () -> Unit, modifier: Modifier = Modifier,
    dark: Boolean = false, enabled: Boolean = true,
) {
    val c = Diajak.colors
    Button(
        onClick = onClick, enabled = enabled, shape = DiajakShapes.md,
        modifier = modifier.height(Dim.cta),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (dark) c.fg else Accent,
            contentColor = if (dark) c.bg else OnAccent,
        ),
        contentPadding = PaddingValues(horizontal = Sp.x6),
    ) { Text(text, style = DiajakType.button) }
}

/** Tombol abu-abu lembut (Ubah, Balas, Setujui, Tolak). */
@Composable
fun SoftButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier.height(Dim.tap).clip(DiajakShapes.md).background(Diajak.colors.chip)
            .clickable(role = Role.Button, onClick = onClick).padding(horizontal = Sp.x4),
        contentAlignment = Alignment.Center,
    ) { Text(text, style = DiajakType.buttonSm, color = Diajak.colors.fg) }
}

@Composable
fun FloatingPill(text: String, icon: ImageVector, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val c = Diajak.colors
    Row(
        modifier.height(Dim.cta).shadow(8.dp, DiajakShapes.pill).clip(DiajakShapes.pill)
            .background(c.fg).clickable(role = Role.Button, onClick = onClick).padding(horizontal = Sp.x6),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Sp.x2),
    ) {
        Icon(icon, null, tint = c.bg, modifier = Modifier.size(Dim.iconMd))
        Text(text, style = DiajakType.button, color = c.bg)
    }
}

@Composable
fun DiajakChip(text: String, selected: Boolean, onClick: () -> Unit) {
    val c = Diajak.colors
    Box(
        Modifier.height(Dim.tap).clip(DiajakShapes.pill)
            .background(if (selected) c.fg else c.bg)
            .border(1.dp, if (selected) c.fg else c.line, DiajakShapes.pill)
            .clickable(role = Role.Tab, onClick = onClick).padding(horizontal = Sp.x4),
        contentAlignment = Alignment.Center,
    ) { Text(text, style = DiajakType.chip, color = if (selected) c.bg else c.fg) }
}

@Composable
fun SearchBar(value: String, onChange: (String) -> Unit, placeholder: String) {
    val c = Diajak.colors
    Row(
        Modifier.fillMaxWidth().height(Dim.field).clip(DiajakShapes.pill).background(c.chip)
            .padding(horizontal = Sp.x4),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Sp.x2),
    ) {
        Icon(Icons.Outlined.Search, null, tint = c.mute, modifier = Modifier.size(Dim.iconSm))
        Box(Modifier.weight(1f)) {
            if (value.isEmpty()) Text(placeholder, style = DiajakType.body, color = c.mute)
            BasicTextField(
                value = value, onValueChange = onChange, singleLine = true,
                textStyle = DiajakType.body.copy(color = c.fg),
                cursorBrush = SolidColor(Accent), modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Composable
fun EventCard(e: Event, fav: Boolean, onFav: () -> Unit, onClick: () -> Unit) {
    val c = Diajak.colors
    Column(Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Box(
            Modifier.fillMaxWidth().aspectRatio(4f / 3f).clip(DiajakShapes.md)
                .background(Brush.linearGradient(listOf(e.g1, e.g2))),
        ) {
            Text(e.emoji, fontSize = 72.sp, modifier = Modifier.align(Alignment.Center))
            Box(
                Modifier.align(Alignment.TopEnd).padding(Sp.x2).size(Dim.tap)
                    .clickable(role = Role.Button, onClick = onFav),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    if (fav) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    if (fav) "Hapus dari favorit" else "Simpan ke favorit",
                    tint = if (fav) Accent else Color.White, modifier = Modifier.size(Dim.iconMd),
                )
            }
        }
        Column(Modifier.padding(horizontal = Sp.x1).padding(top = Sp.x3), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Text(e.title, style = DiajakType.eventTitle, color = c.fg, maxLines = 2,
                    overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
                Spacer(Modifier.width(Sp.x2))
                Icon(Icons.Filled.Star, null, tint = c.fg, modifier = Modifier.size(16.dp).padding(top = 2.dp))
                Text(" ${e.rating}", style = DiajakType.body, color = c.fg)
            }
            Text("${e.day} · ${e.time}", style = DiajakType.body, color = c.mute)
            Text(e.loc, style = DiajakType.body, color = c.mute)
            Text("${rupiah(e.price)} / orang", style = DiajakType.price, color = c.fg)
        }
    }
}

/** Kartu tag dengan lubang (Aktivitas & Sukses). compact = tag kecil di daftar. */
@Composable
fun TagCard(e: Event, modifier: Modifier = Modifier, compact: Boolean = false) {
    val c = Diajak.colors
    Box(modifier) {
        Column(
            Modifier.fillMaxWidth().shadow(8.dp, TagShape).background(c.bg).border(1.dp, c.line, TagShape),
        ) {
            Box(
                Modifier.fillMaxWidth().height(if (compact) 112.dp else 168.dp)
                    .background(Brush.linearGradient(listOf(e.g1, e.g2))),
                contentAlignment = Alignment.Center,
            ) { Text(e.emoji, fontSize = if (compact) 40.sp else 64.sp, modifier = Modifier.padding(top = Sp.x6)) }

            Column(Modifier.padding(horizontal = Sp.x5).padding(top = Sp.x4)) {
                Text(e.title, style = DiajakType.eventTitle, color = c.fg, maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
            Canvas(Modifier.fillMaxWidth().height(Sp.x6).padding(top = Sp.x1)) {
                val y = size.height / 2f
                drawCircle(c.bg, 12.dp.toPx(), Offset(0f, y))
                drawCircle(c.bg, 12.dp.toPx(), Offset(size.width, y))
                drawLine(
                    c.line, Offset(20.dp.toPx(), y), Offset(size.width - 20.dp.toPx(), y),
                    strokeWidth = 1.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f)),
                )
            }
            Column(
                Modifier.padding(horizontal = Sp.x5).padding(top = Sp.x2, bottom = Sp.x4),
                verticalArrangement = Arrangement.spacedBy(Sp.x3),
            ) {
                val rows = if (compact) listOf("TANGGAL" to e.day)
                else listOf("TANGGAL" to e.day, "WAKTU" to e.time, "LOKASI" to e.loc)
                rows.forEach { (k, v) ->
                    Column {
                        Text(k, style = DiajakType.caps, color = c.mute)
                        Text(v, style = DiajakType.bodyBold, color = c.fg)
                    }
                }
            }
        }
        // cincin lubang: diameter 22 dp, garis 3 dp
        Box(
            Modifier.align(Alignment.TopCenter).offset(y = 13.dp).size(22.dp).border(3.dp, TagRing, CircleShape),
        )
    }
}

@Composable
fun StatsCard(vararg stats: Pair<String, String>) {
    val c = Diajak.colors
    Row(Modifier.fillMaxWidth().border(1.dp, c.line, DiajakShapes.lg).clip(DiajakShapes.lg)) {
        stats.forEachIndexed { i, (value, label) ->
            Column(
                Modifier.weight(1f).padding(vertical = Sp.x4).then(
                    if (i < stats.size - 1) Modifier.drawBehind {
                        drawLine(c.line, Offset(size.width, 0f), Offset(size.width, size.height), 1.dp.toPx())
                    } else Modifier,
                ),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(value, style = DiajakType.sectionTitle, color = c.fg)
                Text(label, style = DiajakType.caption, color = c.mute)
            }
        }
    }
}

data class NavItem(val route: String, val label: String, val icon: ImageVector)

@Composable
fun BottomBar(items: List<NavItem>, selected: String, onSelect: (String) -> Unit) {
    val c = Diajak.colors
    Row(Modifier.fillMaxWidth().background(c.bg).topBorder(c.line).navigationBarsPadding()) {
        items.forEach { item ->
            val on = item.route == selected
            Column(
                Modifier.weight(1f).clickable(role = Role.Tab) { onSelect(item.route) }.padding(vertical = Sp.x2),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(Sp.x1),
            ) {
                Icon(item.icon, item.label, tint = if (on) Accent else c.mute, modifier = Modifier.size(Dim.iconMd))
                Text(item.label, style = DiajakType.nav, color = if (on) Accent else c.mute)
            }
        }
    }
}
