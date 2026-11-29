package com.insistor.home.customerjourney

import com.insistor.base.legacy.SharedPrefs
import com.insistor.base.legacy.stringRes
import com.insistor.base.model.TransactionType
import com.insistor.base.time.TimeProvider
import com.insistor.data.db.dao.read.PlannedPaymentRuleDao
import com.insistor.data.repository.TransactionRepository
import com.insistor.design.l0_system.Gradient
import com.insistor.design.l0_system.Green
import com.insistor.design.l0_system.GreenLight
import com.insistor.design.l0_system.Insistor
import com.insistor.design.l0_system.Orange
import com.insistor.design.l0_system.Red
import com.insistor.legacy.INSISTORCtx
import com.insistor.legacy.data.model.MainTab
import com.insistor.navigation.EditPlannedScreen
import com.insistor.navigation.Navigation
import com.insistor.navigation.PieChartStatisticScreen
import com.insistor.navigation.PollScreen
import com.insistor.poll.data.PollRepository
import com.insistor.poll.data.model.PollId
import com.insistor.ui.R
import com.insistor.widget.transaction.AddTransactionWidgetCompact
import java.time.LocalDate
import javax.inject.Inject

@Deprecated("Legacy code")
class CustomerJourneyCardsProvider @Inject constructor(
  private val transactionRepository: TransactionRepository,
  private val plannedPaymentRuleDao: PlannedPaymentRuleDao,
  private val sharedPrefs: SharedPrefs,
  private val insistorContext: INSISTORCtx,
  private val pollRepository: PollRepository,
  private val timeProvider: TimeProvider,
) {

  suspend fun loadCards(): List<CustomerJourneyCardModel> {
    val trnCount = transactionRepository.countHappenedTransactions().value
    val plannedPaymentsCount = plannedPaymentRuleDao.countPlannedPayments()
    val deps = CustomerJourneyDeps(
      pollRepository = pollRepository,
      timeProvider = timeProvider,
    )

    return ACTIVE_CARDS
      .filter {
        it.condition(
          trnCount,
          plannedPaymentsCount,
          insistorContext,
          deps
        ) && !isCardDismissed(it)
      }
  }

  private fun isCardDismissed(cardData: CustomerJourneyCardModel): Boolean {
    return sharedPrefs.getBoolean(sharedPrefsKey(cardData), false)
  }

  fun dismissCard(cardData: CustomerJourneyCardModel) {
    sharedPrefs.putBoolean(sharedPrefsKey(cardData), true)
  }

  private fun sharedPrefsKey(cardData: CustomerJourneyCardModel): String {
    return "${cardData.id}${SharedPrefs._CARD_DISMISSED}"
  }

  companion object {
    val ACTIVE_CARDS = listOf(
      adjustBalanceCard(),
      addPlannedPaymentCard(),
      didYouKnow_pinAddTransactionWidgetCard(),
      didYouKnow_expensesPieChart(),
      voteCard()
    )

    fun adjustBalanceCard() = CustomerJourneyCardModel(
      id = "adjust_balance",
      condition = { trnCount, _, _, _ ->
        trnCount == 0L
      },
      title = stringRes(R.string.adjust_initial_balance),
      description = stringRes(R.string.adjust_initial_balance_description),
      cta = stringRes(R.string.to_accounts),
      ctaIcon = R.drawable.ic_custom_account_s,
      background = Gradient.solid(Insistor),
      hasDismiss = false,
      onAction = { _, insistorContext, _ ->
        insistorContext.selectMainTab(MainTab.ACCOUNTS)
      }
    )

    fun addPlannedPaymentCard() = CustomerJourneyCardModel(
      id = "add_planned_payment",
      condition = { trnCount, plannedPaymentCount, _, _ ->
        trnCount >= 1 && plannedPaymentCount == 0L
      },
      title = stringRes(R.string.create_first_planned_payment),
      description = stringRes(R.string.create_first_planned_payment_description),
      cta = stringRes(R.string.add_planned_payment),
      ctaIcon = R.drawable.ic_planned_payments,
      background = Gradient.solid(Orange),
      hasDismiss = true,
      onAction = { navigation, _, _ ->
        navigation.navigateTo(
          EditPlannedScreen(
            type = TransactionType.EXPENSE,
            plannedPaymentRuleId = null
          )
        )
      }
    )

    fun didYouKnow_pinAddTransactionWidgetCard() = CustomerJourneyCardModel(
      id = "add_transaction_widget",
      condition = { trnCount, _, _, _ ->
        trnCount >= 3
      },
      title = stringRes(R.string.did_you_know),
      description = stringRes(R.string.widget_description),
      cta = stringRes(R.string.add_widget),
      ctaIcon = R.drawable.ic_custom_atom_s,
      background = Gradient.solid(GreenLight),
      hasDismiss = true,
      onAction = { _, _, insistorActivity ->
        insistorActivity.pinWidget(AddTransactionWidgetCompact::class.java)
      }
    )

    fun didYouKnow_expensesPieChart() = CustomerJourneyCardModel(
      id = "expenses_pie_chart",
      condition = { trnCount, _, _, _ ->
        trnCount >= 7
      },
      title = stringRes(R.string.did_you_know),
      description = stringRes(R.string.you_can_see_a_piechart),
      cta = stringRes(R.string.expenses_piechart),
      ctaIcon = R.drawable.ic_custom_bills_s,
      background = Gradient.solid(Red),
      hasDismiss = true,
      onAction = { navigation, _, _ ->
        navigation.navigateTo(PieChartStatisticScreen(type = TransactionType.EXPENSE))
      }
    )

    fun rateUsCard() = CustomerJourneyCardModel(
      id = "rate_us",
      condition = { trnCount, _, _, _ ->
        trnCount >= 10
      },
      title = stringRes(R.string.review_insistor_wallet),
      description = stringRes(R.string.review_insistor_wallet_description),
      cta = stringRes(R.string.rate_us_on_google_play),
      ctaIcon = R.drawable.ic_custom_star_s,
      background = Gradient.solid(Green),
      hasDismiss = true,
      onAction = { _, _, insistorActivity ->
        insistorActivity.reviewINSISTOR(dismissReviewCard = true)
      }
    )

    @Suppress("MaxLineLength", "NoImplicitFunctionReturnType", "MagicNumber")
    private fun voteCard() = CustomerJourneyCardModel(
      id = "vote_card",
      // to users that haven't voted
      condition = { trnCount, _, _, deps ->
        val expiry = LocalDate.of(2025, 7, 28)
        trnCount > 3 &&
            // set expiration
            deps.timeProvider.localDateNow().isBefore(expiry) &&
            !deps.pollRepository.hasVoted(PollId.PaidInsistor)
      },
      title = "How much are you willing to pay for INSISTOR?",
      description = "Google Play requires us to update INSISTOR to target API level 35 (Android 15). We'd like to know if you will be interested to pay on a subscription basis so we can maintain the app.",
      cta = "Vote",
      ctaIcon = R.drawable.ic_telegram_24dp,
      hasDismiss = false,
      background = Gradient.solid(Insistor),
      // navigate to PollScreen
      onAction = { navigation: Navigation, _, _ ->
        navigation.navigateTo(PollScreen)
      }
    )
  }
}
