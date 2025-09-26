package com.training.data.repository.valkyrie

import com.training.data.model.Valkyrie
import com.training.domain.pagination.model.PaginatedResponse
import com.training.domain.pagination.model.PaginationParams

interface ValkyrieRepository {
    suspend fun getAll(
        params: PaginationParams,
        query: String?,
        battlesuitType: String?
    ): PaginatedResponse<Valkyrie>

    suspend fun getById(id: Int): Valkyrie?
}