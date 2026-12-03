package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val TestForgeDarkColorScheme =
  darkColorScheme(
    primary = ForgeAmber,
    onPrimary = ForgeOnAmber,
    primaryContainer = ForgeAmberContainer,
    onPrimaryContainer = ForgeAmberSoft,
    secondary = ForgeCyan,
    onSecondary = ForgeOnCyan,
    secondaryContainer = ForgeCyanContainer,
    onSecondaryContainer = ForgeCyan,
    tertiary = ForgeEmerald,
    onTertiary = ForgeBackground,
    tertiaryContainer = ForgeEmeraldContainer,
    onTertiaryContainer = ForgeEmerald,
    background = ForgeBackground,
    onBackground = ForgeTextPrimary,
    surface = ForgeSurface,
    onSurface = ForgeTextPrimary,
    surfaceVariant = ForgeSurfaceVariant,
    onSurfaceVariant = ForgeTextSecondary,
    surfaceContainer = ForgeSurface,
    surfaceContainerHigh = ForgeSurfaceElevated,
    outline = ForgeOutline,
    outlineVariant = ForgeOutline,
  )

private val TestForgeShapes =
  Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp),
  )

@Composable
fun TestForgeTheme(content: @Composable () -> Unit) {
  MaterialTheme(
    colorScheme = TestForgeDarkColorScheme,
    typography = Typography,
    shapes = TestForgeShapes,
    content = content,
  )
}
