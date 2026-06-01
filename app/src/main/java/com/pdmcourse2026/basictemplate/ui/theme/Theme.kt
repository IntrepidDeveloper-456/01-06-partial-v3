package com.pdmcourse2026.basictemplate.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// Esquemas de color basicos (solo el color primario, el resto por defecto)
private val LightScheme = lightColorScheme(primary = BluePrimary)
private val DarkScheme = darkColorScheme(primary = BluePrimaryDark)

@Composable
fun RankeUcaTheme(
  useDarkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit,
) {
  MaterialTheme(
    colorScheme = if (useDarkTheme) DarkScheme else LightScheme,
    typography = Typography,
    content = content,
  )
}
