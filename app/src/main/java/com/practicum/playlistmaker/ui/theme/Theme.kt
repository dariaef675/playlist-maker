package com.practicum.playlistmaker.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// Обязательная часть — светлая тема. Тёмная тема — задача со звёздочкой.
private val LightColorScheme = lightColorScheme(
    primary = YpBlue,
    onPrimary = YpWhite,
    background = YpWhite,
    onBackground = YpBlack,
    surface = YpWhite,
    onSurface = YpBlack,
    onSurfaceVariant = YpTextGray,
)

@Composable
fun PlaylistMakerTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content,
    )
}
