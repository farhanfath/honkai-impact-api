package com.training.data.repository

import com.training.data.model.BattleSuit
import com.training.data.sample.ValkyrieDataStore
import com.training.domain.model.filter.BattleSuitFilters
import com.training.domain.pagination.BasePaginatedRepository
import com.training.domain.pagination.PaginatedRepository

interface BattleSuitRepository : PaginatedRepository<BattleSuit, BattleSuitFilters>

class BattleSuitRepositoryImpl :
        BasePaginatedRepository<BattleSuit, BattleSuitFilters>(), BattleSuitRepository {
    override suspend fun getAllData(): List<BattleSuit> {
        return ValkyrieDataStore.getAllBattleSuits()
    }

    override fun applyFilters(
        data: List<BattleSuit>,
        filters: BattleSuitFilters
    ): List<BattleSuit> {
        var result = data

        if (!filters.query.isNullOrBlank()) {
            result = result.filter { battleSuit ->
                battleSuit.name.contains(filters.query, ignoreCase = true) ||
                        battleSuit.character.contains(filters.query, ignoreCase = true)
            }
        }

        if (!filters.character.isNullOrBlank()) {
            result = result.filter { battleSuit ->
                battleSuit.character.contains(filters.character, ignoreCase = true)
            }
        }

        if (!filters.element.isNullOrBlank()) {
            result = result.filter { battleSuit ->
                battleSuit.element.name.equals(filters.element, ignoreCase = true)
            }
        }

        if (!filters.type.isNullOrBlank()) {
            result = result.filter { battleSuit ->
                battleSuit.type.name.equals(filters.type, ignoreCase = true)
            }
        }

        if (!filters.weapon.isNullOrBlank()) {
            result = result.filter { battleSuit ->
                battleSuit.weapon.name.equals(filters.weapon, ignoreCase = true)
            }
        }

        return result
    }

    override suspend fun getById(id: Int): BattleSuit? {
        return ValkyrieDataStore.getBattleSuitById(id)
    }

}