package com.practicum.playlistmaker.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// В макете используется YS Display. Когда файлы шрифта появятся в res/font,
// достаточно заменить FontFamily.Default на FontFamily(Font(R.font.ys_display_medium, FontWeight.Medium)).
val YsDisplay = FontFamily.Default

// YS/Medium/22 из макета
val YsMedium22 = TextStyle(
    fontFamily = YsDisplay,
    fontWeight = FontWeight.Medium,
    fontSize = 22.sp,
)

val Typography = Typography(
    titleLarge = YsMedium22,
)
