package com.training.data.model

import kotlinx.serialization.Serializable

@Serializable
data class BattleSuit(
    val id: Int,
    val name: String, // battlesuit name
    val character: String, // valkyrie author name
    val type: BattleSuitType,
    val element: Element,
    val image: String,
    val weapon: Weapon
)