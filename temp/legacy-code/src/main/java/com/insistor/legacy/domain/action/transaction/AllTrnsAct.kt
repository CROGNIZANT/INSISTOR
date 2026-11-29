package com.insistor.wallet.domain.action.transaction

import com.insistor.data.model.Transaction
import com.insistor.data.repository.TransactionRepository
import com.insistor.frp.action.FPAction
import javax.inject.Inject

class AllTrnsAct @Inject constructor(
    private val transactionRepository: TransactionRepository
) : FPAction<Unit, List<Transaction>>() {
    override suspend fun Unit.compose(): suspend () -> List<Transaction> = suspend {
        transactionRepository.findAll()
    }
}
