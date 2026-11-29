package com.insistor.design.api

import com.insistor.base.legacy.Theme
import com.insistor.design.InsistorContext
import com.insistor.design.l0_system.InsistorColors
import com.insistor.design.l0_system.InsistorShapes
import com.insistor.design.l0_system.InsistorTypography

@Deprecated("Old design system. Use `:insistor-design` and Material3")
interface InsistorDesign {
    @Deprecated("Old design system. Use `:insistor-design` and Material3")
    fun context(): InsistorContext

    @Deprecated("Old design system. Use `:insistor-design` and Material3")
    fun typography(): InsistorTypography

    @Deprecated("Old design system. Use `:insistor-design` and Material3")
    fun colors(theme: Theme, isDarkModeEnabled: Boolean): InsistorColors

    @Deprecated("Old design system. Use `:insistor-design` and Material3")
    fun shapes(): InsistorShapes
}
