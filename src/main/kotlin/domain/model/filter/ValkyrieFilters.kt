package com.training.domain.model.filter

import com.training.domain.model.filter.base.BaseFilter

data class ValkyrieFilters(
    val query: String? = null
) : BaseFilter {
    override fun hasActiveFilters(): Boolean {
        return !query.isNullOrBlank()
    }
}