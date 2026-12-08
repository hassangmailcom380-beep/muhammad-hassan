package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val FastServiceLightColorScheme =
  lightColorScheme(
    primary = BrandDeepBlue,
    onPrimary = Color.White,
    primaryContainer = BrandBlueSoft,
    onPrimaryContainer = BrandDeepBlueDark,
    secondary = BrandOrange,
    onSecondary = Color.White,
    secondaryContainer = BrandOrangeSoft,
    onSecondaryContainer = BrandOrangeDark,
    tertiary = BrandBlueMid,
    onTertiary = Color.White,
    background = BackgroundLight,
    onBackground = TextPrimaryLight,
    surface = SurfaceLight,
    onSurface = TextPrimaryLight,
    surfaceVariant = SurfaceVariantLight,
    onSurfaceVariant = TextSecondaryLight,
    outline = OutlineLight,
    error = StatusCancelledFg,
    onError = Color.White,
    errorContainer = StatusCancelledBg,
    onErrorContainer = StatusCancelledFg,
  )

private val FastServiceDarkColorScheme =
  darkColorScheme(
    primary = Color(0xFF7EB4F7),
    onPrimary = BrandDeepBlueDark,
    primaryContainer = BrandDeepBlue,
    onPrimaryContainer = Color(0xFFD6E7FF),
    secondary = BrandOrange,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF5A250E),
    onSecondaryContainer = BrandOrangeSoft,
    tertiary = Color(0xFF93C5FD),
    onTertiary = BrandDeepBlueDark,
    background = BackgroundDark,
    onBackground = TextPrimaryDark,
    surface = SurfaceDark,
    onSurface = TextPrimaryDark,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = TextSecondaryDark,
    outline = OutlineDark,
    error = Color(0xFFFCA5A5),
    onError = Color(0xFF450A0A),
    errorContainer = Color(0xFF7F1D1D),
    onErrorContainer = Color(0xFFFEE2E2),
  )

val FastServiceShapes =
  Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
  )

@Composable
fun FastServiceTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) FastServiceDarkColorScheme else FastServiceLightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = FastServiceTypography,
    shapes = FastServiceShapes,
    content = content,
  )
}
