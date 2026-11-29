package com.insistor.piechart

import androidx.compose.runtime.Immutable
import com.insistor.base.legacy.Transaction
import com.insistor.data.model.Category

@Immutable
data class CategoryAmount(
    val category: Category?,
    val amount: Double,
    val associatedTransactions: List<Transaction> = emptyList(),
    val isCategoryUnspecified: Boolean = false
)
