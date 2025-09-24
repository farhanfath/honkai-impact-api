package com.training.config.pagination.model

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
    val items: List<T>,
    val pagination: PaginationMeta
)