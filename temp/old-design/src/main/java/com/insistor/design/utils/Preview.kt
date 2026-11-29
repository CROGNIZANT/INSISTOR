package com.insistor.design.utils

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.insistor.base.resource.AndroidResourceProvider
import com.insistor.base.legacy.Theme
import com.insistor.base.time.impl.DeviceTimeProvider
import com.insistor.base.time.impl.StandardTimeConverter
import com.insistor.design.InsistorContext
import com.insistor.design.api.InsistorDesign
import com.insistor.design.api.InsistorUI
import com.insistor.design.api.systems.INSISTORDesign
import com.insistor.design.l0_system.UI
import com.insistor.ui.time.impl.AndroidDevicePreferences
import com.insistor.ui.time.impl.InsistorTimeFormatter

@Deprecated("Old design system. Use `:insistor-design` and Material3")
@Composable
fun InsistorComponentPreview(
    modifier: Modifier = Modifier,
    design: InsistorDesign = defaultDesign(),
    theme: Theme = Theme.LIGHT,
    content: @Composable BoxScope.() -> Unit
) {
    InsistorPreview(
        design = design,
        theme = theme
    ) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(UI.colors.pure),
            contentAlignment = Alignment.Center
        ) {
            content()
        }
    }
}

@Deprecated("Old design system. Use `:insistor-design` and Material3")
@Composable
fun InsistorPreview(
    design: InsistorDesign,
    theme: Theme = Theme.LIGHT,
    content: @Composable BoxWithConstraintsScope.() -> Unit
) {
    design.context().switchTheme(theme = theme)
    val timeProvider = DeviceTimeProvider()
    val timeConverter = StandardTimeConverter(timeProvider)
    InsistorUI(
        design = design,
        content = content,
        timeConverter = timeConverter,
        timeProvider = timeProvider,
        timeFormatter = InsistorTimeFormatter(
            resourceProvider = AndroidResourceProvider(LocalContext.current),
            timeProvider = timeProvider,
            converter = timeConverter,
            devicePreferences = AndroidDevicePreferences(LocalContext.current)
        )
    )
}

@Deprecated("Old design system. Use `:insistor-design` and Material3")
fun defaultDesign(): InsistorDesign = object : INSISTORDesign() {
    override fun context(): InsistorContext = object : InsistorContext() {
    }
}
