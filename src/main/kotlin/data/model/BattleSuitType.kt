package com.training.data.model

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