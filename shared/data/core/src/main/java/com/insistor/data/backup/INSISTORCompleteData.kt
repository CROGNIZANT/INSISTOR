package com.insistor.data.backup

import androidx.annotation.Keep
import com.insistor.data.db.entity.AccountEntity
import com.insistor.data.db.entity.BudgetEntity
import com.insistor.data.db.entity.CategoryEntity
import com.insistor.data.db.entity.LoanEntity
import com.insistor.data.db.entity.LoanRecordEntity
import com.insistor.data.db.entity.PlannedPaymentRuleEntity
import com.insistor.data.db.entity.SettingsEntity
import com.insistor.data.db.entity.TagAssociationEntity
import com.insistor.data.db.entity.TagEntity
import com.insistor.data.db.entity.TransactionEntity
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
@Suppress("DataClassDefaultValues")
data class INSISTORCompleteData(
    @SerialName("accounts")
    val accounts: List<AccountEntity> = emptyList(),
    @SerialName("budgets")
    val budgets: List<BudgetEntity> = emptyList(),
    @SerialName("categories")
    val categories: List<CategoryEntity> = emptyList(),
    @SerialName("loanRecords")
    val loanRecords: List<LoanRecordEntity> = emptyList(),
    @SerialName("loans")
    val loans: List<LoanEntity> = emptyList(),
    @SerialName("plannedPaymentRules")
    val plannedPaymentRules: List<PlannedPaymentRuleEntity> = emptyList(),
    @SerialName("settings")
    val settings: List<SettingsEntity> = emptyList(),
    @SerialName("transactions")
    val transactions: List<TransactionEntity> = emptyList(),
    @SerialName("sharedPrefs")
    val sharedPrefs: HashMap<String, String> = HashMap(),
    @SerialName("tags")
    val tags: List<TagEntity> = emptyList(),
    @SerialName("tagAssociations")
    val tagAssociations: List<TagAssociationEntity> = emptyList()
)
