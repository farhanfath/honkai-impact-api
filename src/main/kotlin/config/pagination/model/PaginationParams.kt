package com.training.config.pagination.model

data class PaginationParams(
    val page: Int,
    val size: Int,
    val maxSize: Int = 100
) {
    fun isValid(): Boolean = page >= 1 && size in 1..maxSize
}