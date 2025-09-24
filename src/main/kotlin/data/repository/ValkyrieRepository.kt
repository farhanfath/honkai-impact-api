package com.training.data.repository

import com.training.config.pagination.model.PaginatedResponse
import com.training.data.model.response.data.BattleSuitType
import com.training.data.model.response.data.Valkyrie
import com.training.data.model.response.data.ValkyrieFilters
import com.training.config.pagination.PaginatedRepository
import com.training.config.pagination.extensions.paginate
import com.training.config.pagination.model.PaginationParams
import com.training.config.sample.ValkyrieDataStore
import com.training.data.model.response.data.Element

class ValkyrieRepository : PaginatedRepository<Valkyrie, ValkyrieFilters> {
    override suspend fun getAll(
        filters: ValkyrieFilters,
        pagination: PaginationParams
    ): PaginatedResponse<Valkyrie> {
        var filteredValkyries = ValkyrieDataStore.valkyries.asSequence()

        // Apply filters
        filters.query?.let { query ->
            if (query.isNotBlank()) {
                filteredValkyries = filteredValkyries.filter { valkyrie ->
                    valkyrie.name.contains(query, ignoreCase = true) ||
                            valkyrie.bio.contains(query, ignoreCase = true) ||
                            valkyrie.region.contains(query, ignoreCase = true)
                }
            }
        }

        filters.element?.let { element ->
            if (element.isNotBlank()) {
                val targetElement = Element.entries
                    .find { it.name.equals(element, ignoreCase = true) }

                if (targetElement != null) {
                    filteredValkyries = filteredValkyries.filter { valkyrie ->
                        valkyrie.battlesuit.any { it.element == targetElement }
                    }
                }
            }
        }

        filters.battlesuitType?.let { type ->
            if (type.isNotBlank()) {
                val targetType = BattleSuitType.entries
                    .find { it.name.equals(type, ignoreCase = true) }

                if (targetType != null) {
                    filteredValkyries = filteredValkyries.filter { valkyrie ->
                        valkyrie.battlesuit.any { it.type == targetType }
                    }
                }
            }
        }

        return filteredValkyries.toList().paginate(pagination)
    }

    override suspend fun getById(id: Int): Valkyrie? {
        return ValkyrieDataStore.getValkyrieById(id)
    }

    override suspend fun create(entity: Valkyrie): Valkyrie {
        return ValkyrieDataStore.createValkyrie(
            entity.name, entity.bio, entity.description,
            entity.image, entity.region, entity.battlesuit
        )
    }

    override suspend fun update(
        id: Int,
        entity: Valkyrie
    ): Valkyrie? {
        return ValkyrieDataStore.updateValkyrie(id, entity)
    }

    override suspend fun delete(id: Int): Boolean {
        return ValkyrieDataStore.deleteValkyrie(id)
    }

}