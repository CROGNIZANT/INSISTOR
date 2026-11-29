package com.insistor.legacy.ui.component.transaction

import androidx.compose.runtime.Composable
import com.insistor.data.model.Category
import com.insistor.legacy.datamodel.Account
import com.insistor.legacy.insistorWalletCtx
import java.util.UUID

@Deprecated("Old design system. Use `:insistor-design` and Material3")
@Composable
fun category(
    categoryId: UUID?,
    categories: List<Category>
): Category? {
    val targetId = categoryId ?: return null
    return insistorWalletCtx().categoryMap[targetId] ?: categories.find { it.id.value == targetId }
}

@Deprecated("Old design system. Use `:insistor-design` and Material3")
@Composable
fun account(
    accountId: UUID?,
    accounts: List<Account>
): Account? {
    val targetId = accountId ?: return null
    return insistorWalletCtx().accountMap[targetId] ?: accounts.find { it.id == targetId }
}
