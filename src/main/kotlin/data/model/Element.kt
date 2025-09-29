package com.training.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class Element(
    val desc: String,
    val icon: String
) {
    FIRE("fire", "https://example.com/icons/fire.png"),
    ICE("ice", "https://example.com/icons/ice-icon.png"),
    LIGHTNING("lightning", "https://example.com/icons/lightning-icon.png"),
    PHYSICAL("physical", "https://example.com/icons/physical-icon.png"),
}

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