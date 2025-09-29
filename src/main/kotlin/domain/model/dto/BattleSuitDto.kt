package com.training.domain.model.dto

import com.training.data.model.BattleSuitType
import com.training.data.model.Element
import kotlinx.serialization.Serializable

@Serializable
data class BattleSuitListDto(
    val id: Int,
    val name: String,
    val type: BattleSuitType,
    val element: Element,
    val image: String,
)