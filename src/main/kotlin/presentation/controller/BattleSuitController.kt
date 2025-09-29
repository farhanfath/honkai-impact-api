package com.training.presentation.controller

import com.training.data.model.BattleSuit
import com.training.data.model.response.base.BaseResponse
import com.training.data.repository.BattleSuitRepository
import com.training.domain.mapper.toListDto
import com.training.domain.model.dto.BattleSuitListDto
import com.training.domain.model.filter.BattleSuitFilters
import com.training.domain.pagination.model.PaginatedResponse
import com.training.domain.pagination.model.PaginationParams
import com.training.presentation.utils.ResponseHelper
import io.ktor.server.application.ApplicationCall

class BattleSuitController (
    private val repository: BattleSuitRepository
) {
    suspend fun handleGetAll(
        call: ApplicationCall
    ) : BaseResponse<PaginatedResponse<BattleSuitListDto>> {
        val page = call.request.queryParameters["page"]?.toIntOrNull() ?: 1
        val size = call.request.queryParameters["size"]?.toIntOrNull() ?: 10
        val query = call.request.queryParameters["query"]
        val character = call.request.queryParameters["character"]
        val type = call.request.queryParameters["type"]
        val element = call.request.queryParameters["element"]
        val weapon = call.request.queryParameters["weapon"]

        val params = PaginationParams(page, size)
        if (!params.isValid()) {
            return ResponseHelper.error("Parameter pagination tidak valid")
        }

        val filters = BattleSuitFilters(
            query = query,
            weapon = weapon,
            element = element,
            type = type,
            character = character
        )

        val paginatedEntities = repository.getAll(params, filters)

        val paginatedDto = PaginatedResponse(
            pagination = paginatedEntities.pagination,
            items = paginatedEntities.items.map { it.toListDto() }
        )

        return ResponseHelper.success(
            message = "Berhasil mendapatkan data Battlesuit",
            data = paginatedDto
        )
    }

    suspend fun handleGetById(id: Int) : BaseResponse<BattleSuit?> {
        val entity = repository.getById(id) ?: return ResponseHelper.notFound("Valkyrie dengan ID $id tidak ditemukan")

        return ResponseHelper.success(
            message = "Berhasil mendapatkan detail Battlesuit",
            data = entity
        )
    }
}