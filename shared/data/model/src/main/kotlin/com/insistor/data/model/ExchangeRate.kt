package com.insistor.data.model

import com.insistor.data.model.primitive.AssetCode
import com.insistor.data.model.primitive.PositiveDouble

data class ExchangeRate(
    val baseCurrency: AssetCode,
    val currency: AssetCode,
    val rate: PositiveDouble,
    val manualOverride: Boolean,
)
