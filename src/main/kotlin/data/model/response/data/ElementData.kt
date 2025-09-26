package com.training.data.model.response.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ElementData(
    @SerialName("name")
    val name: String,
    @SerialName("description")
    val description: String,
    @SerialName("icon")
    val icon: String
)

fun Element.toResponse() = ElementData(
    name = this.name,
    description = this.desc,
    icon = this.icon
)   