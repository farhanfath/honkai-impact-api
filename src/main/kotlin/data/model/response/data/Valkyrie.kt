package com.training.data.model.response.data

import kotlinx.serialization.Serializable

@Serializable
data class Valkyrie(
    val id: Int,
    val name: String,
    val bio: String, // short description
    val description: String, // long description
    val image: String,
    val region: String, // born place or local place
    val battlesuit: List<BattleSuit>
)

@Serializable
data class BattleSuit(
    val name: String,
    val type: BattleSuitType
)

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