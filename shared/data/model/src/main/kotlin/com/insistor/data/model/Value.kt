package com.insistor.data.model

import com.insistor.data.model.primitive.AssetCode
import com.insistor.data.model.primitive.NonZeroDouble
import com.insistor.data.model.primitive.PositiveDouble

/**
 * Represents monetary value. (like 10 USD, 5 EUR, 0.005 BTC, 12 GOLD_GRAM)
 */
data class PositiveValue(
    val amount: PositiveDouble,
    val asset: AssetCode,
)

data class Value(
    val amount: NonZeroDouble,
    val asset: AssetCode,
)