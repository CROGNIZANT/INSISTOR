package com.insistor.design.system

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.insistor.design.system.colors.InsistorColors

@Composable
fun InsistorMaterial3Theme(
    isTrueBlack: Boolean,
    dark: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (dark) insistorDarkColorScheme(isTrueBlack) else insistorLightColorScheme(),
        content = content,
    )
}

private fun insistorLightColorScheme(): ColorScheme = ColorScheme(
    primary = InsistorColors.Purple.primary,
    onPrimary = InsistorColors.White,
    primaryContainer = InsistorColors.Purple.light,
    onPrimaryContainer = InsistorColors.White,
    inversePrimary = InsistorColors.Purple.dark,
    secondary = InsistorColors.Green.primary,
    onSecondary = InsistorColors.White,
    secondaryContainer = InsistorColors.Green.light,
    onSecondaryContainer = InsistorColors.White,
    tertiary = InsistorColors.Green.primary,
    onTertiary = InsistorColors.White,
    tertiaryContainer = InsistorColors.Green.light,
    onTertiaryContainer = InsistorColors.White,

    error = InsistorColors.Red.primary,
    onError = InsistorColors.White,
    errorContainer = InsistorColors.Red.light,
    onErrorContainer = InsistorColors.White,

    background = InsistorColors.White,
    onBackground = InsistorColors.Black,
    surface = InsistorColors.White,
    onSurface = InsistorColors.Black,
    surfaceVariant = InsistorColors.ExtraLightGray,
    onSurfaceVariant = InsistorColors.Black,
    surfaceTint = InsistorColors.Black,
    inverseSurface = InsistorColors.DarkGray,
    inverseOnSurface = InsistorColors.White,

    outline = InsistorColors.Gray,
    outlineVariant = InsistorColors.DarkGray,
    scrim = InsistorColors.ExtraDarkGray.copy(alpha = 0.8f)
)

private fun insistorDarkColorScheme(isTrueBlack: Boolean): ColorScheme = ColorScheme(
    primary = InsistorColors.Purple.primary,
    onPrimary = InsistorColors.White,
    primaryContainer = InsistorColors.Purple.light,
    onPrimaryContainer = InsistorColors.White,
    inversePrimary = InsistorColors.Purple.dark,
    secondary = InsistorColors.Green.primary,
    onSecondary = InsistorColors.White,
    secondaryContainer = InsistorColors.Green.light,
    onSecondaryContainer = InsistorColors.White,
    tertiary = InsistorColors.Green.primary,
    onTertiary = InsistorColors.White,
    tertiaryContainer = InsistorColors.Green.light,
    onTertiaryContainer = InsistorColors.White,

    error = InsistorColors.Red.primary,
    onError = InsistorColors.White,
    errorContainer = InsistorColors.Red.light,
    onErrorContainer = InsistorColors.White,

    background = if (isTrueBlack) InsistorColors.TrueBlack else InsistorColors.Black,
    onBackground = InsistorColors.White,
    surface = if (isTrueBlack) InsistorColors.TrueBlack else InsistorColors.Black,
    onSurface = InsistorColors.White,
    surfaceVariant = InsistorColors.ExtraDarkGray,
    onSurfaceVariant = InsistorColors.White,
    surfaceTint = InsistorColors.White,
    inverseSurface = InsistorColors.LightGray,
    inverseOnSurface = if (isTrueBlack) InsistorColors.TrueBlack else InsistorColors.Black,

    outline = InsistorColors.Gray,
    outlineVariant = InsistorColors.LightGray,
    scrim = InsistorColors.ExtraLightGray.copy(alpha = 0.8f)
)
