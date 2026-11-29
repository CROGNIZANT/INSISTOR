package com.insistor.wallet.domain.pure.data

import com.insistor.base.time.TimeProvider
import com.insistor.legacy.utils.insistorMinTime
import java.time.Instant

data class ClosedTimeRange(
    val from: Instant,
    val to: Instant,
) {
    companion object {
        fun allTimeInsistor(
            timeProvider: TimeProvider,
        ): ClosedTimeRange = ClosedTimeRange(
            from = insistorMinTime(),
            to = timeProvider.utcNow(),
        )

        fun to(to: Instant): ClosedTimeRange = ClosedTimeRange(
            from = insistorMinTime(),
            to = to
        )
    }
}
