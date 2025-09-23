package com.training.model.response.data

import kotlinx.serialization.Serializable

@Serializable
data class Valkyrie(
    val id: Int,
    val name: String,
    val description: String,
    val image: String
)