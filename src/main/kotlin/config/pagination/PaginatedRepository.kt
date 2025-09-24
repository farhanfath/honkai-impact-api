package com.training.config.pagination

import com.training.config.pagination.model.PaginatedResponse
import com.training.config.pagination.model.PaginationParams

interface PaginatedRepository<T, F> {
    suspend fun getAll(filters: F, pagination: PaginationParams): PaginatedResponse<T>
    suspend fun getById(id: Int): T?
    suspend fun create(entity: T): T
    suspend fun update(id: Int, entity: T): T?
    suspend fun delete(id: Int): Boolean
}
