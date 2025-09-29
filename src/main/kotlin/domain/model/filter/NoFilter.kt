package com.training.domain.model.filter

object NoFilter : BaseFilter {
    override fun hasActiveFilters(): Boolean = false
}