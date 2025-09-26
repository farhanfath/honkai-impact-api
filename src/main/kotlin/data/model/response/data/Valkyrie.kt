package com.training.data.model.response.data

import com.training.domain.pagination.model.PaginationMeta
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

//@Serializable
//data class Valkyrie(
//    val id: Int,
//    val name: String, // valkyrie name
//    val bio: String, // short description
//    val description: String, // long description
//    val image: String,
//    val region: String, // born place or local place
//    val battlesuit: List<BattleSuit>
//)
//
//@Serializable
//data class BattleSuit(
//    val name: String,
//    val type: BattleSuitType,
//    val element: Element
//)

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
enum class Element(
    val desc: String,
    val icon: String
) {
    FIRE("fire", "https://example.com/icons/fire.png"),
    ICE("ice", "https://example.com/icons/ice-icon.png"),
    LIGHTNING("lightning", "https://example.com/icons/lightning-icon.png"),
    PHYSICAL("physical", "https://example.com/icons/physical-icon.png"),
}

data class ValkyrieFilters(
    val query: String? = null,
    val battlesuitType: String? = null,
    val element: String? = null,
)
//
//@Serializable
//data class ValkyriePageResponse(
//    val pagination: PaginationMeta,
//    val valkyries: List<Valkyrie>,
//    val query: String? = null,
//    @SerialName("active_filters")
//    val activeFilters: Map<String, String?>? = null
//)