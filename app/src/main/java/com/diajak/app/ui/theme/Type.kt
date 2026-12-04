package com.diajak.app.ui.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Ganti dengan Figtree: taruh figtree_*.ttf di res/font lalu
// FontFamily(Font(R.font.figtree_medium, FontWeight.Medium), ...)
val Figtree: FontFamily = FontFamily.Default

object DiajakType {
    private fun s(size: Int, w: FontWeight, lh: Int, ls: Float = 0f) = TextStyle(
        fontFamily = Figtree, fontSize = size.sp, fontWeight = w,
        lineHeight = lh.sp, letterSpacing = ls.sp,
    )

    val pageTitle = s(24, FontWeight.ExtraBold, 30, -0.4f)
    val sectionTitle = s(20, FontWeight.Bold, 25)
    val profileName = s(20, FontWeight.ExtraBold, 25, -0.4f)
    val eventTitle = s(17, FontWeight.Bold, 21)
    val eventTitleSm = s(15, FontWeight.Bold, 19)
    val price = s(17, FontWeight.ExtraBold, 23)
    val priceSm = s(15, FontWeight.ExtraBold, 20)
    val caps = s(13, FontWeight.SemiBold, 16, 1f)   // pakai .uppercase()
    val body = s(15, FontWeight.Medium, 20)
    val bodyBold = s(15, FontWeight.Bold, 20)
    val caption = s(13, FontWeight.Medium, 16)
    val button = s(17, FontWeight.Bold, 22)
    val buttonSm = s(15, FontWeight.Bold, 20)
    val chip = s(15, FontWeight.SemiBold, 20)
    val nav = s(13, FontWeight.SemiBold, 18)
    val status = s(13, FontWeight.SemiBold, 16)
}
