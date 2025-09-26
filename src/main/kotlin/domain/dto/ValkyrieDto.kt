package com.training.domain.dto

import com.training.data.model.response.data.BattleSuitType
import com.training.data.model.response.data.Element
import kotlinx.serialization.Serializable

@Serializable
data class ValkyrieListItemDto(
    val id: Int,
    val name: String,
    val image: String,
    val type: BattleSuitType,
    val element: Element
)