package com.insistor.home

import androidx.compose.runtime.Immutable
import com.insistor.base.legacy.Theme
import com.insistor.base.legacy.TransactionHistoryItem
import com.insistor.home.customerjourney.CustomerJourneyCardModel
import com.insistor.legacy.data.AppBaseData
import com.insistor.legacy.data.BufferInfo
import com.insistor.legacy.data.LegacyDueSection
import com.insistor.legacy.data.model.TimePeriod
import com.insistor.wallet.domain.pure.data.IncomeExpensePair
import kotlinx.collections.immutable.ImmutableList
import java.math.BigDecimal

@Immutable
data class HomeState(
    val theme: Theme,
    val name: String,

    val period: TimePeriod,
    val baseData: AppBaseData,

    val history: ImmutableList<TransactionHistoryItem>,
    val stats: IncomeExpensePair,

    val balance: BigDecimal,

    val buffer: BufferInfo,

    val upcoming: LegacyDueSection,
    val overdue: LegacyDueSection,

    val customerJourneyCards: ImmutableList<CustomerJourneyCardModel>,
    val hideBalance: Boolean,
    val hideIncome: Boolean,
    val expanded: Boolean,
    val shouldShowAccountSpecificColorInTransactions: Boolean
)
