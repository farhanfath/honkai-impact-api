package com.training.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Valkyrie(
    val id: Int,
    val name: String,
    val battleSuits: List<BattleSuit>,
    val image: String,
    val region: String,
    val bio: String,
    val description: String,
    val birthday: String,
)