package com.insistor.legacy

import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import com.insistor.base.legacy.Theme
import com.insistor.base.legacy.appContext
import com.insistor.design.InsistorContext
import com.insistor.design.api.InsistorDesign
import com.insistor.design.api.insistorContext
import com.insistor.design.api.systems.INSISTORDesign
import com.insistor.design.l0_system.UI
import com.insistor.design.utils.InsistorPreview
import com.insistor.domain.RootScreen
import com.insistor.navigation.Navigation
import com.insistor.navigation.NavigationRoot

@Deprecated("Old design system. Use `:insistor-design` and Material3")
@Composable
fun insistorWalletCtx(): INSISTORCtx = insistorContext() as INSISTORCtx

@Deprecated("Old design system. Use `:insistor-design` and Material3")
@Composable
fun rootView(): View = LocalView.current

@Deprecated("Old design system. Use `:insistor-design` and Material3")
@Composable
fun rootActivity(): AppCompatActivity = LocalContext.current as AppCompatActivity

@Composable
fun rootScreen(): RootScreen = LocalContext.current as RootScreen

@Deprecated("Old design system. Use `:insistor-design` and Material3")
@Composable
fun INSISTORComponentPreview(
    theme: Theme = Theme.LIGHT,
    Content: @Composable BoxScope.() -> Unit
) {
    INSISTORPreview(
        theme = theme
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(UI.colors.pure),
            contentAlignment = Alignment.Center
        ) {
            Content()
        }
    }
}

@Deprecated("Old design system. Use `:insistor-design` and Material3")
@Composable
fun INSISTORPreview(
    theme: Theme = Theme.LIGHT,
    content: @Composable BoxWithConstraintsScope.() -> Unit
) {
    appContext = rootView().context
    InsistorPreview(
        theme = theme,
        design = appDesign(INSISTORCtx()),
    ) {
        NavigationRoot(navigation = Navigation()) {
            content()
        }
    }
}

@Deprecated("Old design system. Use `:insistor-design` and Material3")
fun appDesign(context: INSISTORCtx): InsistorDesign = object : INSISTORDesign() {
    override fun context(): InsistorContext = context
}
