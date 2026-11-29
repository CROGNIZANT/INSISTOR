package com.insistor.design.l1_buildingBlocks

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import com.insistor.design.l1_buildingBlocks.data.InsistorPadding
import com.insistor.design.utils.insistorPadding
import com.insistor.design.utils.thenIf

@Deprecated("Old design system. Use `:insistor-design` and Material3")
@Composable
fun InsistorText(
    modifier: Modifier = Modifier,
    text: String,
    typo: TextStyle,
    padding: InsistorPadding? = null
) {
    Text(
        modifier = Modifier
            .thenIf(padding != null) {
                insistorPadding(insistorPadding = padding!!)
            }
            .then(modifier),
        text = text,
        style = typo,
    )
}
