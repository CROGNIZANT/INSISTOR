package com.insistor.wallet.domain.action.viewmodel.home

import com.insistor.frp.action.FPAction
import com.insistor.legacy.INSISTORCtx
import com.insistor.legacy.datamodel.Account
import javax.inject.Inject

class UpdateAccCacheAct @Inject constructor(
    private val insistorWalletCtx: INSISTORCtx
) : FPAction<List<Account>, List<Account>>() {
    override suspend fun List<Account>.compose(): suspend () -> List<Account> = suspend {
        val accounts = this

        insistorWalletCtx.accountMap.clear()
        insistorWalletCtx.accountMap.putAll(accounts.map { it.id to it })

        accounts
    }
}
