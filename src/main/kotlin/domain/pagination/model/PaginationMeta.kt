package com.training.domain.pagination.model

import kotlinx.serialization.Serializable

@Serializable
data class PaginationMeta(
    val page: Int,
    val size: Int,
    val totalItems: Int,
    val totalPages: Int,
    val hasNext: Boolean,
    val hasPrevious: Boolean
)

@Serializable
data class PaginatedResponse<T>(
    val pagination: PaginationMeta,
    val items: List<T>
)