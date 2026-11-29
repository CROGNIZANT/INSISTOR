package com.insistor.wallet.domain.action.loan

import com.insistor.data.db.dao.read.LoanDao
import com.insistor.frp.action.FPAction
import com.insistor.legacy.datamodel.Loan
import com.insistor.legacy.datamodel.temp.toLegacyDomain
import java.util.UUID
import javax.inject.Inject

class LoanByIdAct @Inject constructor(
    private val loanDao: LoanDao
) : FPAction<UUID, Loan?>() {
    override suspend fun UUID.compose(): suspend () -> Loan? = suspend {
        loanDao.findById(this)?.toLegacyDomain()
    }
}
