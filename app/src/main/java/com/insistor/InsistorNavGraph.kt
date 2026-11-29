package com.insistor

import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.runtime.Composable
import com.insistor.attributions.AttributionsScreenImpl
import com.insistor.balance.BalanceScreen
import com.insistor.budgets.BudgetScreen
import com.insistor.categories.CategoriesScreen
import com.insistor.contributors.ContributorsScreenImpl
import com.insistor.disclaimer.DisclaimerScreenImpl
import com.insistor.exchangerates.ExchangeRatesScreen
import com.insistor.features.FeaturesScreenImpl
import com.insistor.importdata.csv.CSVScreen
import com.insistor.importdata.csvimport.ImportCSVScreen
import com.insistor.loans.loan.LoansScreen
import com.insistor.loans.loandetails.LoanDetailsScreen
import com.insistor.main.MainScreen
import com.insistor.navigation.AttributionsScreen
import com.insistor.navigation.BalanceScreen
import com.insistor.navigation.BudgetScreen
import com.insistor.navigation.CSVScreen
import com.insistor.navigation.CategoriesScreen
import com.insistor.navigation.ContributorsScreen
import com.insistor.navigation.DisclaimerScreen
import com.insistor.navigation.EditPlannedScreen
import com.insistor.navigation.EditTransactionScreen
import com.insistor.navigation.ExchangeRatesScreen
import com.insistor.navigation.FeaturesScreen
import com.insistor.navigation.ImportScreen
import com.insistor.navigation.LoanDetailsScreen
import com.insistor.navigation.LoansScreen
import com.insistor.navigation.MainScreen
import com.insistor.navigation.OnboardingScreen
import com.insistor.navigation.PieChartStatisticScreen
import com.insistor.navigation.PlannedPaymentsScreen
import com.insistor.navigation.PollScreen
import com.insistor.navigation.ReleasesScreen
import com.insistor.navigation.ReportScreen
import com.insistor.navigation.Screen
import com.insistor.navigation.SearchScreen
import com.insistor.navigation.SettingsScreen
import com.insistor.navigation.TransactionsScreen
import com.insistor.onboarding.OnboardingScreen
import com.insistor.piechart.PieChartStatisticScreen
import com.insistor.planned.edit.EditPlannedScreen
import com.insistor.planned.list.PlannedPaymentsScreen
import com.insistor.poll.impl.ui.PollScreen
import com.insistor.releases.ReleasesScreenImpl
import com.insistor.reports.ReportScreen
import com.insistor.search.SearchScreen
import com.insistor.settings.SettingsScreen
import com.insistor.transaction.EditTransactionScreen
import com.insistor.transactions.TransactionsScreen

@ExperimentalFoundationApi
@ExperimentalAnimationApi
@Composable
@Suppress("CyclomaticComplexMethod", "FunctionNaming")
fun BoxWithConstraintsScope.InsistorNavGraph(screen: Screen?) {
    when (screen) {
        null -> {
            // show nothing
        }

        is MainScreen -> MainScreen(screen = screen)
        is OnboardingScreen -> OnboardingScreen(screen = screen)
        is ExchangeRatesScreen -> ExchangeRatesScreen()
        is EditTransactionScreen -> EditTransactionScreen(screen = screen)
        is TransactionsScreen -> TransactionsScreen(screen = screen)
        is PieChartStatisticScreen -> PieChartStatisticScreen(screen = screen)
        is CategoriesScreen -> CategoriesScreen(screen = screen)
        is SettingsScreen -> SettingsScreen()
        is PlannedPaymentsScreen -> PlannedPaymentsScreen(screen = screen)
        is EditPlannedScreen -> EditPlannedScreen(screen = screen)
        is BalanceScreen -> BalanceScreen(screen = screen)
        is ImportScreen -> ImportCSVScreen(screen = screen)
        is ReportScreen -> ReportScreen(screen = screen)
        is BudgetScreen -> BudgetScreen(screen = screen)
        is LoansScreen -> LoansScreen(screen = screen)
        is LoanDetailsScreen -> LoanDetailsScreen(screen = screen)
        is SearchScreen -> SearchScreen(screen = screen)
        is CSVScreen -> CSVScreen(screen = screen)
        FeaturesScreen -> FeaturesScreenImpl()
        AttributionsScreen -> AttributionsScreenImpl()
        ContributorsScreen -> ContributorsScreenImpl()
        ReleasesScreen -> ReleasesScreenImpl()
        DisclaimerScreen -> DisclaimerScreenImpl()
        PollScreen -> PollScreen()
    }
}
