package com.insistor.home.customerjourney

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable
import com.insistor.base.time.TimeProvider
import com.insistor.design.l0_system.Gradient
import com.insistor.domain.RootScreen
import com.insistor.legacy.INSISTORCtx
import com.insistor.navigation.Navigation
import com.insistor.poll.data.PollRepository

@Immutable
data class CustomerJourneyCardModel(
    val id: String,
    @Suppress("MaximumLineLength", "ParameterWrapping", "MaxLineLength", "ParameterListWrapping")
    val condition: suspend (trnCount: Long, plannedPaymentsCount: Long, insistorContext: INSISTORCtx, deps: CustomerJourneyDeps) -> Boolean,
    val title: String,
    val description: String,
    val cta: String?,
    @DrawableRes val ctaIcon: Int,

    val hasDismiss: Boolean = true,

    val background: Gradient,
    val onAction: (Navigation, INSISTORCtx, RootScreen) -> Unit
)

@Immutable
data class CustomerJourneyDeps(
    val pollRepository: PollRepository,
    val timeProvider: TimeProvider,
)
