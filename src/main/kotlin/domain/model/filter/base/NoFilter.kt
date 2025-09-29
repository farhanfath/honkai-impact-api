package com.training.domain.model.filter.base

object NoFilter : BaseFilter {
    override fun hasActiveFilters(): Boolean = false
}