package com.training.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class BattleSuitType(
    val desc: String,
    val icon: String,
) {
    MECH("Mecha", "https://example.com/icons/mech.png"),
    BIO("Biologic", "https://example.com/icons/bio.png"),
    PSY("Psychic", "https://example.com/icons/psy.png"),
    IMG("Imaginary", "https://example.com/icons/img.png"),
    QUA("Quantum", "https://example.com/icons/qua.png"),
    SD("Stardust", "https://example.com/icons/sd.png")
}

@Serializable
data class BattleSuitTypeData(
    @SerialName("name")
    val name: String,
    @SerialName("description")
    val description: String,
    @SerialName("icon")
    val icon: String
)

fun BattleSuitType.toResponse() = BattleSuitTypeData(
    name = this.name,
    description = this.desc,
    icon = this.icon
)