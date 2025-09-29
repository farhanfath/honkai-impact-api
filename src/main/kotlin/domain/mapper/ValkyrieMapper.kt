package com.training.domain.mapper

import com.training.data.model.Valkyrie
import com.training.domain.model.dto.ValkyrieListDto

fun Valkyrie.toListDto() : ValkyrieListDto {
    return ValkyrieListDto(
        id = id,
        name = name,
        bio = bio,
        image = image
    )
}