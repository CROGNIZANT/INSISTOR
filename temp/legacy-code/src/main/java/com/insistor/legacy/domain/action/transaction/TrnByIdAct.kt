package com.insistor.wallet.domain.action.transaction

import com.insistor.base.legacy.Transaction
import com.insistor.data.model.TransactionId
import com.insistor.data.repository.TransactionRepository
import com.insistor.data.repository.mapper.TransactionMapper
import com.insistor.frp.action.FPAction
import com.insistor.frp.then
import com.insistor.legacy.datamodel.temp.toLegacy
import java.util.UUID
import javax.inject.Inject

class TrnByIdAct @Inject constructor(
    private val transactionRepo: TransactionRepository,
    private val mapper: TransactionMapper
) : FPAction<UUID, Transaction?>() {
    override suspend fun UUID.compose(): suspend () -> Transaction? = suspend {
        this // transactionId
    } then {
        transactionRepo.findById(TransactionId(it))
    } then {
        it?.toLegacy(mapper)
    }
}
