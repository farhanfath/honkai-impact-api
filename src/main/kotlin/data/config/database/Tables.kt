package com.training.data.config.database

import org.jetbrains.exposed.sql.Table

object ValkyriesTable : Table("valkyries") {
    val id = integer("id").autoIncrement()
    val name = text("name")
    val bio = text("bio")
    val description = text("description")
    val image = text("image")
    val region = text("region")
    val birthday = text("birthday").nullable()

    override val primaryKey = PrimaryKey(id)
}

object BattleSuitsTable : Table("battlesuits") {
    val id = integer("id").autoIncrement()
    val name = text("name")
    val character = text("character")
    val type = text("type")
    val element = text("element")
    val image = text("image")
    val weapon = text("weapon")
    val valkyrieId = integer("valkyrie_id").references(ValkyriesTable.id)

    override val primaryKey = PrimaryKey(id)
}