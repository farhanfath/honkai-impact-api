package com.training.domain.model.filter

data class ValkyrieFilters(
    val query: String? = null
) : BaseFilter {
    override fun hasActiveFilters(): Boolean {
        return !query.isNullOrBlank()
    }
}