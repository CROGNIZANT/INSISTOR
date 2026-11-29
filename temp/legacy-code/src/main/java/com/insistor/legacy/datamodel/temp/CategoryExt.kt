package com.insistor.legacy.datamodel.temp

import com.insistor.data.db.entity.CategoryEntity
import com.insistor.legacy.datamodel.Category

fun CategoryEntity.toLegacyDomain(): Category = Category(
    name = name,
    color = color,
    icon = icon,
    orderNum = orderNum,
    isSynced = isSynced,
    isDeleted = isDeleted,
    id = id
)
