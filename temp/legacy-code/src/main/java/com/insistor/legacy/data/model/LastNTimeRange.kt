package com.insistor.legacy.data.model

import androidx.compose.runtime.Immutable
import com.insistor.base.time.TimeProvider
import com.insistor.data.model.IntervalType
import com.insistor.legacy.forDisplay
import com.insistor.legacy.incrementDate
import java.time.Instant

@Suppress("DataClassFunctions")
@Immutable
data class LastNTimeRange(
    val periodN: Int,
    val periodType: IntervalType,
) {
    fun fromDate(
        timeProvider: TimeProvider
    ): Instant = periodType.incrementDate(
        date = timeProvider.utcNow(),
        intervalN = -periodN.toLong()
    )

    fun forDisplay(): String =
        "$periodN ${periodType.forDisplay(periodN)}"
}
