package com.training.data.repository.valkyrie

import com.training.data.model.Valkyrie
import com.training.data.sample.ValkyrieDataStore
import com.training.domain.pagination.model.PaginatedResponse
import com.training.domain.pagination.model.PaginationMeta
import com.training.domain.pagination.model.PaginationParams

class ValkyrieRepositoryImpl : ValkyrieRepository {
    override suspend fun getAll(
        params: PaginationParams,
        query: String?,
        battlesuitType: String?
    ): PaginatedResponse<Valkyrie> {
        var filteredData = ValkyrieDataStore.valkyries.toList()

        when {
            !query.isNullOrBlank() -> {
                filteredData = filteredData.filter { valkyrie ->
                    valkyrie.name.contains(query, ignoreCase = true) ||
                    valkyrie.bio.contains(query, ignoreCase = true)
                }
            }

            !battlesuitType.isNullOrBlank() -> {
                filteredData = filteredData.filter { valkyrie ->
                    valkyrie.battleSuits.any { suit ->
                        suit.type.name.equals(battlesuitType, ignoreCase = true)
                    }
                }
            }
        }

        val totalItems  = filteredData.size
        val totalPages = (totalItems + params.size - 1) / params.size

        val startIndex = (params.page - 1) * params.size
        val endIndex = minOf(startIndex + params.size, totalItems)

        val paginatedItems = if (startIndex < totalItems) {
            filteredData.subList(startIndex, endIndex)
        } else {
            emptyList()
        }

        val paginationMeta = PaginationMeta(
            page = params.page,
            size = params.size,
            totalItems = totalItems,
            totalPages = totalPages,
            hasNext = params.page < totalPages,
            hasPrevious = params.page > 1
        )

        // 6️⃣ Return paginated response
        return PaginatedResponse(
            items = paginatedItems,
            pagination = paginationMeta
        )
    }

    override suspend fun getById(id: Int): Valkyrie? {
        return ValkyrieDataStore.getValkyrieById(id)
    }

}