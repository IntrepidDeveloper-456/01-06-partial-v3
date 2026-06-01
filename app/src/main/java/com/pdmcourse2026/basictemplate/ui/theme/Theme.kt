package com.pdmcourse2026.basictemplate.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

/* Esquemas de color de la app. A proposito NO usamos dynamicColor (Material You):
   queremos que RankeUCA luzca siempre con su identidad verde, no con el
   wallpaper del telefono. */

private val LightScheme = lightColorScheme(
  primary = GreenPrimary,
  onPrimary = androidx.compose.ui.graphics.Color.White,
  primaryContainer = GreenContainer,
  onPrimaryContainer = GreenOnContainer,
  secondary = AmberAccent,
  onSecondary = androidx.compose.ui.graphics.Color.White,
  background = SurfaceLight,
  surface = SurfaceLight,
  surfaceVariant = SurfaceVariantLight,
)

private val DarkScheme = darkColorScheme(
  primary = GreenPrimaryDark,
  onPrimary = GreenOnContainer,
  primaryContainer = GreenContainerDark,
  onPrimaryContainer = GreenOnContainerDark,
  secondary = AmberAccentDark,
  background = SurfaceDark,
  surface = SurfaceDark,
  surfaceVariant = SurfaceVariantDark,
)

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
