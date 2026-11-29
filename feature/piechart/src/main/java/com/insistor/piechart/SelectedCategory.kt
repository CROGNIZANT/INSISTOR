package com.insistor.piechart

import androidx.compose.runtime.Immutable
import com.insistor.data.model.Category

@Immutable
data class SelectedCategory(
    val category: Category // null - Unspecified
)
