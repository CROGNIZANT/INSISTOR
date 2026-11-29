package com.insistor.legacy.datamodel.temp

import com.insistor.data.db.entity.ExchangeRateEntity
import com.insistor.legacy.datamodel.ExchangeRate

fun ExchangeRateEntity.toLegacyDomain(): ExchangeRate = ExchangeRate(
    baseCurrency = baseCurrency,
    currency = currency,
    rate = rate
)
