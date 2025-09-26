package com.training.domain.pagination.extensions

import com.training.domain.pagination.model.PaginatedResponse
import com.training.domain.pagination.model.PaginationMeta
import com.training.domain.pagination.model.PaginationParams
import com.training.presentation.utils.respondError
import io.ktor.server.application.ApplicationCall
import io.ktor.server.routing.RoutingContext

fun ApplicationCall.getPaginationParams(): PaginationParams {
    val page = request.queryParameters["page"]?.toIntOrNull() ?: 1
    val size = request.queryParameters["size"]?.toIntOrNull() ?: 10
    return PaginationParams(page, size)
}

// Extension untuk RoutingContext
suspend fun RoutingContext.validatePaginationAndRespond(
    action: suspend (PaginationParams) -> Unit
) {
    val pagination = call.getPaginationParams()

    if (!pagination.isValid()) {
        respondError("Page harus >= 1 dan size harus antara 1-${pagination.maxSize}")
        return
    }

    action(pagination)
}

// Generic paginate function untuk List
fun <T> List<T>.paginate(params: PaginationParams): PaginatedResponse<T> {
    val totalItems = this.size
    val totalPages = if (totalItems == 0) 0 else (totalItems + params.size - 1) / params.size

    val startIndex = (params.page - 1) * params.size
    val endIndex = minOf(startIndex + params.size, totalItems)

    val items = if (startIndex < totalItems) {
        this.subList(startIndex, endIndex)
    } else {
        emptyList()
    }

    return PaginatedResponse(
        items = items,
        pagination = PaginationMeta(
            page = params.page,
            size = params.size,
            totalItems = totalItems,
            totalPages = totalPages,
            hasNext = params.page < totalPages,
            hasPrevious = params.page > 1
        )
    )
}