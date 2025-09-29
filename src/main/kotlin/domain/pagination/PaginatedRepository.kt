package com.training.domain.pagination

import com.training.domain.pagination.model.PaginatedResponse
import com.training.domain.pagination.model.PaginationParams

/**
 * Base repository interface dengan pagination support
 * - T = Entity type
 * - F = Filter type
 */
interface PaginatedRepository<T, F> {

    /**
     * Get all items with pagination and filters
     */
    suspend fun getAll(
        params: PaginationParams,
        filters: F
    ): PaginatedResponse<T>

    /**
     * Get single item by ID
     */
    suspend fun getById(id: Int): T?
}