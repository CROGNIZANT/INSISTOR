package com.insistor.design.l0_system

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.insistor.base.legacy.Theme
import com.insistor.design.api.InsistorDesign
import com.insistor.design.system.InsistorMaterial3Theme

@Deprecated("Old design system. Use `:insistor-design` and Material3")
val LocalInsistorColors = compositionLocalOf<InsistorColors> { error("No InsistorColors") }

@Deprecated("Old design system. Use `:insistor-design` and Material3")
val LocalInsistorTypography = compositionLocalOf<InsistorTypography> { error("No InsistorTypography") }

@Deprecated("Old design system. Use `:insistor-design` and Material3")
val LocalInsistorShapes = compositionLocalOf<InsistorShapes> { error("No InsistorShapes") }

@Deprecated("Old design system. Use `:insistor-design` and Material3")
object UI {
    val colors: InsistorColors
        @Composable
        @ReadOnlyComposable
        get() = LocalInsistorColors.current

    val typo: InsistorTypography
        @Composable
        @ReadOnlyComposable
        get() = LocalInsistorTypography.current

    val shapes: InsistorShapes
        @Composable
        @ReadOnlyComposable
        get() = LocalInsistorShapes.current
}

@Deprecated("Old design system. Use `:insistor-design` and Material3")
@Composable
fun InsistorTheme(
    theme: Theme,
    design: InsistorDesign,
    isDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = design.colors(theme, isDarkTheme)
    val typography = design.typography()
    val shapes = design.shapes()

    CompositionLocalProvider(
        LocalInsistorColors provides colors,
        LocalInsistorTypography provides typography,
        LocalInsistorShapes provides shapes
    ) {
        val view = LocalView.current
        if (!view.isInEditMode && view.context is Activity) {
            SideEffect {
                val window = (view.context as Activity).window
                window.statusBarColor = Color.Transparent.toArgb()
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars =
                    colors.isLight
            }
        }

        InsistorMaterial3Theme(
            dark = !colors.isLight,
            isTrueBlack = theme == Theme.AMOLED_DARK,
            content = content,
        )
    }
}
