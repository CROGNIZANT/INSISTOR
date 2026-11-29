package com.insistor.wallet.domain.action.viewmodel.transaction

import com.insistor.base.legacy.Transaction
import com.insistor.data.repository.TransactionRepository
import com.insistor.frp.action.FPAction
import com.insistor.frp.then
import com.insistor.legacy.datamodel.toEntity
import javax.inject.Inject

class SaveTrnLocallyAct @Inject constructor(
    private val transactionRepo: TransactionRepository,
) : FPAction<Transaction, Unit>() {
    override suspend fun Transaction.compose(): suspend () -> Unit = {
        this.copy(
            isSynced = false
        ).toEntity()
    } then {
        transactionRepo::save then {}
    }
}
