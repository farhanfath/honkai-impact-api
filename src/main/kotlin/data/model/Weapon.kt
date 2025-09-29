package com.training.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

enum class Weapon(
    val desc: String,
    val icon: String
) {
    PISTOL("pistol", ""),
    KATANA("Katana", ""),
    CANNON("Cannon", ""),
    CROSS("Cross", ""),
    GREATSWORD("Greatsword", ""),
    GAUNTLET("Gauntlet", ""),
    SCYTHE("Scythe", ""),
    LANCE("Lance", ""),
    BOW("Bow", ""),
    CHAKRAM("Chakram", ""),
    JAVELIN("Javelin", ""),
    DRIVE_CORE("Drive Core", ""),
    RAPID_SHOT_CROSSBOW("Rapid Shot Crossbow", ""),
    ROCKET_HAMMER("Rocket Hammer", ""),
    CHAINED_BLADE("Chained Blade", ""),
    TRICK_STAFF("Trick Staff", ""),
}

@Serializable
data class WeaponData(
    @SerialName("name")
    val name: String,
    @SerialName("description")
    val description: String,
    @SerialName("icon")
    val icon: String
)

fun Weapon.toResponse() = WeaponData(
    name = this.name,
    description = this.desc,
    icon = this.icon
)