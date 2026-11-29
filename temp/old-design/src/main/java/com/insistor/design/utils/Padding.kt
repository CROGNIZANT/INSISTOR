package com.insistor.design.utils

import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.insistor.design.l1_buildingBlocks.data.InsistorPadding

@Deprecated("Old design system. Use `:insistor-design` and Material3")
fun Modifier.insistorPadding(insistorPadding: InsistorPadding): Modifier {
    return this.padding(
        top = insistorPadding.top ?: 0.dp,
        bottom = insistorPadding.bottom ?: 0.dp,
        start = insistorPadding.start ?: 0.dp,
        end = insistorPadding.end ?: 0.dp
    )
}

@Deprecated("Old design system. Use `:insistor-design` and Material3")
fun padding(
    top: Dp? = null,
    start: Dp? = null,
    end: Dp? = null,
    bottom: Dp? = null
): InsistorPadding {
    return InsistorPadding(
        top = top,
        bottom = bottom,
        start = start,
        end = end
    )
}

@Deprecated("Old design system. Use `:insistor-design` and Material3")
fun padding(
    horizontal: Dp? = null,
    vertical: Dp? = null
): InsistorPadding {
    return InsistorPadding(
        top = vertical,
        bottom = vertical,
        start = horizontal,
        end = horizontal
    )
}

@Deprecated("Old design system. Use `:insistor-design` and Material3")
fun padding(
    all: Dp? = null
): InsistorPadding {
    return InsistorPadding(
        top = all,
        bottom = all,
        start = all,
        end = all
    )
}
