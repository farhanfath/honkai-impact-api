package com.training.domain.mapper

import com.training.data.model.BattleSuit
import com.training.domain.model.dto.BattleSuitListDto

fun BattleSuit.toListDto() : BattleSuitListDto {
    return BattleSuitListDto(
        id = id,
        name = name,
        type = type,
        element = element,
        image = image
    )
}