package com.insistor.onboarding

import androidx.compose.runtime.Immutable
import com.insistor.data.model.Category
import com.insistor.legacy.data.model.AccountBalance
import com.insistor.wallet.domain.data.InsistorCurrency
import com.insistor.wallet.domain.deprecated.logic.model.CreateAccountData
import com.insistor.wallet.domain.deprecated.logic.model.CreateCategoryData
import kotlinx.collections.immutable.ImmutableList

@Immutable
data class OnboardingDetailState(
    val currency: InsistorCurrency,
    val accounts: ImmutableList<AccountBalance>,
    val accountSuggestions: ImmutableList<CreateAccountData>,
    val categories: ImmutableList<Category>,
    val categorySuggestions: ImmutableList<CreateCategoryData>
)
