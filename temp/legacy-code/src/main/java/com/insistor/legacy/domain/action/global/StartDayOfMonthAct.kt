package com.insistor.wallet.domain.action.global

import com.insistor.frp.action.FPAction
import com.insistor.frp.then
import com.insistor.legacy.INSISTORCtx
import com.insistor.base.legacy.SharedPrefs
import javax.inject.Inject

class StartDayOfMonthAct @Inject constructor(
    private val sharedPrefs: SharedPrefs,
    private val insistorWalletCtx: INSISTORCtx
) : FPAction<Unit, Int>() {

    override suspend fun Unit.compose(): suspend () -> Int = suspend {
        sharedPrefs.getInt(SharedPrefs.START_DATE_OF_MONTH, 1)
    } then { startDay ->
        insistorWalletCtx.setStartDayOfMonth(startDay)
        startDay
    }
}
