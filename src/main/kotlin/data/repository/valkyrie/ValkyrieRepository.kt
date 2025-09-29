package com.training.data.repository.valkyrie

import com.training.data.model.Valkyrie
import com.training.data.sample.ValkyrieDataStore
import com.training.domain.model.filter.ValkyrieFilters
import com.training.domain.pagination.BasePaginatedRepository
import com.training.domain.pagination.PaginatedRepository

interface ValkyrieRepository : PaginatedRepository<Valkyrie, ValkyrieFilters>

class ValkyrieRepositoryImpl :
    BasePaginatedRepository<Valkyrie, ValkyrieFilters>(), ValkyrieRepository{
    override suspend fun getAllData(): List<Valkyrie> {
        return ValkyrieDataStore.valkyries.toList()
    }

    override fun applyFilters(
        data: List<Valkyrie>,
        filters: ValkyrieFilters
    ): List<Valkyrie> {
        var result = data

        if (!filters.query.isNullOrBlank()) {
            result = result.filter { valkyrie ->
                valkyrie.name.contains(filters.query, ignoreCase = true) ||
                        valkyrie.bio.contains(filters.query, ignoreCase = true)
            }
        }

        return result
    }

    override suspend fun getById(id: Int): Valkyrie? {
        return ValkyrieDataStore.getValkyrieById(id)
    }
}