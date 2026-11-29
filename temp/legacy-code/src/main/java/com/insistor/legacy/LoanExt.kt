package com.insistor.legacy

import com.insistor.base.legacy.stringRes
import com.insistor.data.model.LoanType
import com.insistor.legacy.datamodel.Loan
import com.insistor.ui.R

fun Loan.humanReadableType(): String {
    return if (type == LoanType.BORROW) {
        stringRes(R.string.borrowed_uppercase)
    } else {
        stringRes(R.string.lent_uppercase)
    }
}
