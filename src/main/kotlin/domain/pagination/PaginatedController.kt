package com.training.domain.pagination

import com.training.domain.pagination.extensions.getPaginationParams
import com.training.domain.pagination.model.PaginatedResponse
import com.training.data.model.response.base.BaseResponse
import com.training.presentation.utils.ResponseHelper
import io.ktor.server.application.*

abstract class PaginatedController<T, F, R> {
    abstract val repository: PaginatedRepository<T, F>
    abstract val entityName: String

    abstract fun parseFilters(call: ApplicationCall): F
    abstract fun buildResponseData(result: PaginatedResponse<T>, filters: F): R

    // ✅ Return BaseResponse<R> bukan BaseResponse<Any>
    suspend fun handleGetAll(call: ApplicationCall): BaseResponse<R> {
        val pagination = call.getPaginationParams()

        if (!pagination.isValid()) {
            return ResponseHelper.error("Page harus >= 1 dan size harus antara 1-${pagination.maxSize}")
        }

        val filters = parseFilters(call)
        val result = repository.getAll(filters, pagination)

        val message = if (hasActiveFilters(filters)) {
            "Berhasil mencari data $entityName dengan filter"
        } else {
            "Berhasil mendapatkan data $entityName"
        }

        return ResponseHelper.success(
            message = message,
            data = buildResponseData(result, filters)
        )
    }

    abstract fun hasActiveFilters(filters: F): Boolean
}