package com.training.domain.pagination

import com.training.domain.pagination.model.PaginatedResponse
import com.training.domain.pagination.model.PaginationMeta
import com.training.domain.pagination.model.PaginationParams

/**
 * Abstract base repository with reusable pagination logic
 * T = Entity type
 * F = Filter type
 */
abstract class BasePaginatedRepository<T, F> : PaginatedRepository<T, F> {

    /**
     * Implementasi child class harus provide data source
     */
    protected abstract suspend fun getAllData(): List<T>

    /**
     * Implementasi child class harus provide filter logic
     */
    protected abstract fun applyFilters(data: List<T>, filters: F): List<T>

    /**
     * REUSABLE pagination logic - implement di base class
     */
    override suspend fun getAll(
        params: PaginationParams,
        filters: F
    ): PaginatedResponse<T> {

        // 1️⃣ Get all data
        val allData = getAllData()

        // 2️⃣ Apply filters (delegated ke child)
        val filteredData = applyFilters(allData, filters)

        // 3️⃣ Calculate pagination (reusable logic!)
        val totalItems = filteredData.size
        val totalPages = if (totalItems == 0) 0 else (totalItems + params.size - 1) / params.size

        // 4️⃣ Get paginated items
        val startIndex = (params.page - 1) * params.size
        val endIndex = minOf(startIndex + params.size, totalItems)

        val paginatedItems = if (startIndex < totalItems) {
            filteredData.subList(startIndex, endIndex)
        } else {
            emptyList()
        }

        // 5️⃣ Build pagination meta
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
}