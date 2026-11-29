package com.insistor.data.model

import com.insistor.data.model.primitive.ColorInt
import com.insistor.data.model.primitive.IconAsset
import com.insistor.data.model.primitive.NotBlankTrimmedString
import com.insistor.data.model.sync.Identifiable
import com.insistor.data.model.sync.UniqueId
import java.util.UUID

@JvmInline
value class CategoryId(override val value: UUID) : UniqueId

data class Category(
    override val id: CategoryId,
    val name: NotBlankTrimmedString,
    val color: ColorInt,
    val icon: IconAsset?,
    override val orderNum: Double,
) : Identifiable<CategoryId>, Reorderable