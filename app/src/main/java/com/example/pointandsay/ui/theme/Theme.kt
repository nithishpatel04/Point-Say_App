package com.example.pointandsay.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AppColors = lightColorScheme(
    primary = Color(0xFF5E60CE),
    secondary = Color(0xFF60A5FA),
    tertiary = Color(0xFF2DD4BF)
)

@Composable
fun PointAndSayTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AppColors,
        typography = Typography(),   // <- use default instead of AppTypography
        content = content
    )
}
