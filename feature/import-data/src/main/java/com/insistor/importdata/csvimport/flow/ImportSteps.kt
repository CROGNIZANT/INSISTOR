package com.insistor.importdata.csvimport.flow

import androidx.compose.runtime.Composable
import com.insistor.importdata.csvimport.flow.instructions.DefaultImportSteps
import com.insistor.importdata.csvimport.flow.instructions.FinancistoSteps
import com.insistor.importdata.csvimport.flow.instructions.FortuneCitySteps
import com.insistor.importdata.csvimport.flow.instructions.INSISTORSteps
import com.insistor.importdata.csvimport.flow.instructions.KTWMoneyManagerSteps
import com.insistor.importdata.csvimport.flow.instructions.MonefySteps
import com.insistor.importdata.csvimport.flow.instructions.MoneyManagerPraseSteps
import com.insistor.importdata.csvimport.flow.instructions.OneMoneySteps
import com.insistor.importdata.csvimport.flow.instructions.SpendeeSteps
import com.insistor.importdata.csvimport.flow.instructions.WalletByBudgetBakersSteps
import com.insistor.legacy.domain.deprecated.logic.csv.model.ImportType

@Composable
fun ImportType.ImportSteps(
    onUploadClick: () -> Unit
) {
    when (this) {
        ImportType.INSISTOR -> {
            INSISTORSteps(
                onUploadClick = onUploadClick
            )
        }

        ImportType.MONEY_MANAGER -> {
            MoneyManagerPraseSteps(
                onUploadClick = onUploadClick
            )
        }

        ImportType.WALLET_BY_BUDGET_BAKERS -> {
            WalletByBudgetBakersSteps(
                onUploadClick = onUploadClick
            )
        }

        ImportType.SPENDEE -> SpendeeSteps(
            onUploadClick = onUploadClick
        )

        ImportType.MONEFY -> MonefySteps(
            onUploadClick = onUploadClick
        )

        ImportType.ONE_MONEY -> OneMoneySteps(
            onUploadClick = onUploadClick
        )

        ImportType.BLUE_COINS -> DefaultImportSteps(
            onUploadClick = onUploadClick
        )

        ImportType.KTW_MONEY_MANAGER -> KTWMoneyManagerSteps(
            onUploadClick = onUploadClick
        )

        ImportType.FORTUNE_CITY -> FortuneCitySteps(
            onUploadClick = onUploadClick
        )

        ImportType.FINANCISTO -> FinancistoSteps(
            onUploadClick = onUploadClick
        )
    }
}
