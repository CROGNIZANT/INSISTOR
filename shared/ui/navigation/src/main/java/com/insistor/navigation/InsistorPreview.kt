package com.insistor.navigation

import androidx.compose.runtime.Composable
import com.insistor.design.system.InsistorMaterial3Theme

@Composable
fun InsistorPreview(
    dark: Boolean = false,
    content: @Composable () -> Unit,
) {
    NavigationRoot(navigation = Navigation()) {
        InsistorMaterial3Theme(dark = dark, isTrueBlack = false, content = content)
    }
}
