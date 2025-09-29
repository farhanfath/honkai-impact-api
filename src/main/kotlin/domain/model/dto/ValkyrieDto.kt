package com.training.domain.model.dto

import com.training.data.model.BattleSuit
import kotlinx.serialization.Serializable

@Serializable
data class ValkyrieListDto(
    val id: Int,
    val name: String,
    val bio: String,
    val image: String
)