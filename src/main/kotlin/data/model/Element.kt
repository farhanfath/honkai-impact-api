package com.training.data.model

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