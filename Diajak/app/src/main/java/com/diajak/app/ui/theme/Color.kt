package com.diajak.app.ui.theme

import androidx.compose.ui.graphics.Color

val Accent = Color(0xFFE61E4D)
val AccentGradA = Color(0xFFC91D5C)
val AccentGradB = Color(0xFFE61E4D)
val AccentGradC = Color(0xFFE0114A)
val OnAccent = Color(0xFFFFFFFF)
val TagRing = Color(0xFFCFD3D8)

/** fg = teks utama sekaligus warna "gelap utama" (tombol/chip aktif). */
data class DiajakColors(
    val bg: Color,
    val fg: Color,
    val mute: Color,
    val line: Color,
    val chip: Color,
    val ok: Color,
)

val LightColors = DiajakColors(
    bg = Color(0xFFFFFFFF), fg = Color(0xFF222222), mute = Color(0xFF6A6A6A),
    line = Color(0xFFE8E8E8), chip = Color(0xFFF3F3F3), ok = Color(0xFF0B7A4B),
)
val DarkColors = DiajakColors(
    bg = Color(0xFF121212), fg = Color(0xFFF2F2F2), mute = Color(0xFFA3A3A3),
    line = Color(0xFF2E2E2E), chip = Color(0xFF222222), ok = Color(0xFF4CC38A),
)
