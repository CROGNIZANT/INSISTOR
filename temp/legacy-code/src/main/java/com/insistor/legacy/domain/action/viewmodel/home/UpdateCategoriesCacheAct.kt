package com.insistor.wallet.domain.action.viewmodel.home

import com.insistor.data.model.Category
import com.insistor.frp.action.FPAction
import com.insistor.legacy.INSISTORCtx
import javax.inject.Inject

class UpdateCategoriesCacheAct @Inject constructor(
    private val insistorWalletCtx: INSISTORCtx
) : FPAction<List<Category>, List<Category>>() {
    override suspend fun List<Category>.compose(): suspend () -> List<Category> = suspend {
        val categories = this

        insistorWalletCtx.categoryMap.clear()
        insistorWalletCtx.categoryMap.putAll(categories.map { it.id.value to it })

        categories
    }
}
