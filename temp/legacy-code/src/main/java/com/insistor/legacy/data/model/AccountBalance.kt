package com.insistor.legacy.data.model

import androidx.compose.runtime.Immutable
import com.insistor.legacy.datamodel.Account

@Immutable
data class AccountBalance(
    val account: Account,
    val balance: Double
)
