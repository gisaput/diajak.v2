package com.diajak.app.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathOperation
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

object DiajakShapes {
    val xs = RoundedCornerShape(2.dp)
    val sm = RoundedCornerShape(12.dp)   // kotak ikon, badge
    val md = RoundedCornerShape(16.dp)   // foto Beranda, tombol, field
    val lg = RoundedCornerShape(24.dp)   // kartu ringkasan, tag, bubel
    val pill = RoundedCornerShape(percent = 50)
    val sheet = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
}

/** Kartu tag: radius 24 dp, lubang diameter 16 dp, pusat 24 dp dari tepi atas. */
object TagShape : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val r = with(density) { 24.dp.toPx() }
        val hr = with(density) { 8.dp.toPx() }
        val card = Path().apply {
            addRoundRect(RoundRect(0f, 0f, size.width, size.height, CornerRadius(r)))
        }
        val hole = Path().apply {
            addOval(Rect(Offset(size.width / 2f, r), hr))
        }
        return Outline.Generic(Path.combine(PathOperation.Difference, card, hole))
    }
}
