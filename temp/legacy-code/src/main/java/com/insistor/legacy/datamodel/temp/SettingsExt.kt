package com.insistor.legacy.datamodel.temp

import com.insistor.data.db.entity.SettingsEntity
import com.insistor.legacy.datamodel.Settings

fun SettingsEntity.toLegacyDomain(): Settings = Settings(
    theme = theme,
    baseCurrency = currency,
    bufferAmount = bufferAmount.toBigDecimal(),
    name = name,
    id = id
)
