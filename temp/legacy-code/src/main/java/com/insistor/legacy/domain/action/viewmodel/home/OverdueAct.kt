package com.insistor.wallet.domain.action.viewmodel.home

import com.insistor.frp.action.FPAction
import com.insistor.frp.then
import com.insistor.legacy.utils.insistorMinTime
import com.insistor.wallet.domain.pure.data.ClosedTimeRange
import com.insistor.wallet.domain.pure.data.IncomeExpensePair
import com.insistor.wallet.domain.pure.transaction.isOverdue
import java.time.Instant
import javax.inject.Inject

class OverdueAct @Inject constructor(
    private val dueTrnsInfoAct: DueTrnsInfoAct
) : FPAction<OverdueAct.Input, OverdueAct.Output>() {

    override suspend fun Input.compose(): suspend () -> Output = suspend {
        DueTrnsInfoAct.Input(
            range = ClosedTimeRange(
                from = insistorMinTime(),
                to = toRange
            ),
            baseCurrency = baseCurrency,
            dueFilter = ::isOverdue
        )
    } then dueTrnsInfoAct then {
        Output(
            overdue = it.dueIncomeExpense,
            overdueTrns = it.dueTrns
        )
    }

    data class Input(
        val toRange: Instant,
        val baseCurrency: String
    )

    data class Output(
        val overdue: IncomeExpensePair,
        val overdueTrns: List<com.insistor.data.model.Transaction>
    )
}
