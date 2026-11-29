package com.insistor.domain.model

import com.insistor.data.model.primitive.AssetCode
import com.insistor.data.model.primitive.NonNegativeInt
import com.insistor.data.model.primitive.PositiveDouble

data class StatSummary(
    val trnCount: NonNegativeInt,
    val values: Map<AssetCode, PositiveDouble>,
) {
    companion object {
        val Zero = StatSummary(
            values = emptyMap(),
            trnCount = NonNegativeInt.Zero
        )
    }
}