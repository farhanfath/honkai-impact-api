package com.training.domain.model.filter

import com.training.domain.model.filter.base.BaseFilter

data class BattleSuitFilters(
    val query: String? = null,
    val weapon: String? = null,
    val element: String? = null,
    val type: String? = null,
    val character: String? = null,
) : BaseFilter {
    override fun hasActiveFilters(): Boolean {
        return !query.isNullOrBlank() ||
                !weapon.isNullOrBlank() ||
                !element.isNullOrBlank() ||
                !type.isNullOrBlank() ||
                !character.isNullOrBlank()
    }
}