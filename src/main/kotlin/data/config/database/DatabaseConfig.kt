package com.training.data.config.database

import com.training.data.config.database.BattleSuitsTable
import com.training.data.config.database.ValkyriesTable
import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.transactions.transaction

object DatabaseConfig {
    fun init() {
        val database = Database.Companion.connect(createHikariDataSource())

        transaction(database) {
            SchemaUtils.create(ValkyriesTable, BattleSuitsTable)
        }
    }

    private fun createHikariDataSource(): HikariDataSource {
        val config = HikariConfig().apply {
            // Ganti dengan credentials Supabase kamu
            jdbcUrl = "jdbc:postgresql://db.xxxxxxxxxxxx.supabase.co:5432/postgres"
            driverClassName = "org.postgresql.Driver"
            username = "postgres"
            password = "your-supabase-password"

            // Connection pool settings
            maximumPoolSize = 10
            isAutoCommit = false
            transactionIsolation = "TRANSACTION_REPEATABLE_READ"

            validate()
        }
        return HikariDataSource(config)
    }
}