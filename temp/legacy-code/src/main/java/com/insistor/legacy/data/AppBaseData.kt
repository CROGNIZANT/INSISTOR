package com.insistor.legacy.data

import androidx.compose.runtime.Immutable
import com.insistor.data.model.Category
import com.insistor.legacy.datamodel.Account
import kotlinx.collections.immutable.ImmutableList

@Immutable
data class AppBaseData(
    val baseCurrency: String,
    val accounts: ImmutableList<Account>,
    val categories: ImmutableList<Category>
)
