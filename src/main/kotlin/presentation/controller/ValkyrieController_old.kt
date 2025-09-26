package com.training.presentation.controller

//import com.training.domain.pagination.PaginatedController
//import com.training.domain.pagination.model.PaginatedResponse
//import com.training.data.model.response.data.Valkyrie
//import com.training.data.model.response.data.ValkyrieFilters
//import com.training.data.model.response.data.ValkyriePageResponse
//import com.training.data.repository.ValkyrieRepository
//import io.ktor.server.application.*

//class ValkyrieController_old : PaginatedController<Valkyrie, ValkyrieFilters, ValkyriePageResponse>() {
//    override val repository = ValkyrieRepository()
//    override val entityName = "valkyrie"
//
//    override fun parseFilters(call: ApplicationCall): ValkyrieFilters {
//        return ValkyrieFilters(
//            query = call.request.queryParameters["q"],
//            element = call.request.queryParameters["element"],
//            battlesuitType = call.request.queryParameters["type"]
//        )
//    }
//
//    override fun buildResponseData(
//        result: PaginatedResponse<Valkyrie>,
//        filters: ValkyrieFilters
//    ): ValkyriePageResponse {
//        val activeFilters = if (hasActiveFilters(filters)) {
//            mapOf(
//                "battlesuit_type" to filters.battlesuitType,
//                "element" to filters.element
//            ).filterValues { !it.isNullOrBlank() }
//        } else {
//            null
//        }
//
//        return ValkyriePageResponse(
//            valkyries = result.items,
//            pagination = result.pagination,
//            activeFilters = activeFilters,
//            query = filters.query
//        )
//    }
//
//    override fun hasActiveFilters(filters: ValkyrieFilters): Boolean {
//        return !filters.query.isNullOrBlank() ||
//                !filters.battlesuitType.isNullOrBlank() ||
//                !filters.element.isNullOrBlank()
//    }
//
//}