package com.insistor.domain.legacy.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.insistor.design.INSISTOR_COLOR_PICKER_COLORS_FREE
import com.insistor.design.INSISTOR_COLOR_PICKER_COLORS_PREMIUM
import com.insistor.design.l0_system.UI
import com.insistor.design.l0_system.dynamicContrast
import com.insistor.design.l0_system.style
import com.insistor.design.l1_buildingBlocks.InsistorIcon
import com.insistor.design.utils.densityScope
import com.insistor.design.utils.thenIf
import com.insistor.frp.test.TestingContext
import com.insistor.legacy.frp.onScreenStart
import com.insistor.legacy.insistorWalletCtx
import com.insistor.navigation.navigation
import com.insistor.ui.R
import kotlinx.coroutines.launch

@Deprecated("Old design system. Use `:insistor-design` and Material3")
private data class InsistorColor(
    val color: Color,
    val premium: Boolean
)

@Deprecated("Old design system. Use `:insistor-design` and Material3")
@Suppress("ParameterNaming")
@Composable
fun ColumnScope.InsistorColorPicker(
    selectedColor: Color,
    onColorSelected: (Color) -> Unit
) {
    Text(
        modifier = Modifier.padding(horizontal = 32.dp),
        text = stringResource(R.string.choose_color),
        style = UI.typo.b2.style(
            color = UI.colors.pureInverse,
            fontWeight = FontWeight.ExtraBold
        )
    )

    Spacer(Modifier.height(16.dp))

    val freeInsistorColors = INSISTOR_COLOR_PICKER_COLORS_FREE
        .map {
            InsistorColor(
                color = it,
                premium = false
            )
        }

    val premiumInsistorColors = INSISTOR_COLOR_PICKER_COLORS_PREMIUM
        .map {
            InsistorColor(
                color = it,
                premium = true
            )
        }

    val insistorColors = freeInsistorColors + premiumInsistorColors

    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    densityScope {
        onScreenStart {
            if (TestingContext.inTest) return@onScreenStart // listState.scrollToItem breaks the tests
            // java.lang.IllegalStateException: pending composition has not been applied

            val selectedColorIndex = insistorColors.indexOfFirst { it.color == selectedColor }
            if (selectedColorIndex != -1) {
                coroutineScope.launch {
                    listState.scrollToItem(
                        index = selectedColorIndex,
                        scrollOffset = 0
                    )
                }
            }
        }
    }

    val insistorContext = insistorWalletCtx()
    val navigation = navigation()

    LazyRow(
        modifier = Modifier
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        state = listState
    ) {
        items(
            count = insistorColors.size
        ) { index ->
            ColorItem(
                index = index,
                insistorColor = insistorColors[index],
                selectedColor = selectedColor,
                onSelected = {
                    onColorSelected(it.color)
                }
            )
        }
    }
}

@Composable
@Suppress("ParameterNaming")
private fun ColorItem(
    index: Int,
    insistorColor: InsistorColor,
    selectedColor: Color,
    onSelected: (InsistorColor) -> Unit
) {
    val color = insistorColor.color
    val selected = color == selectedColor

    if (index == 0) {
        Spacer(Modifier.width(24.dp))
    }

    val insistorContext = insistorWalletCtx()
    Box(
        modifier = Modifier
            .clip(CircleShape)
            .size(48.dp)
            .background(color, CircleShape)
            .thenIf(selected) {
                border(width = 4.dp, color = color.dynamicContrast(), CircleShape)
            }
            .clickable(onClick = {
                onSelected(insistorColor)
            })
            .testTag("color_item_${insistorColor.color.value}"),
        contentAlignment = Alignment.Center
    ) {
        if (insistorColor.premium && !insistorContext.isPremium) {
            InsistorIcon(
                icon = R.drawable.ic_custom_safe_s,
                tint = color.dynamicContrast()
            )
        }
    }

    Spacer(Modifier.width(if (selected) 16.dp else 24.dp))
}
