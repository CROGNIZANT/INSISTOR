package com.insistor.wallet.domain.action.loan

import com.insistor.data.db.dao.read.LoanDao
import com.insistor.frp.action.FPAction
import com.insistor.frp.action.thenMap
import com.insistor.frp.then
import com.insistor.legacy.datamodel.Loan
import com.insistor.legacy.datamodel.temp.toLegacyDomain
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import javax.inject.Inject

class LoansAct @Inject constructor(
    private val loanDao: LoanDao
) : FPAction<Unit, ImmutableList<Loan>>() {
    override suspend fun Unit.compose(): suspend () -> ImmutableList<Loan> = suspend {
        loanDao.findAll()
    } thenMap { it.toLegacyDomain() } then { it.toImmutableList() }
}
