package com.training.presentation.controller

import com.training.data.model.Valkyrie
import com.training.data.model.response.base.BaseResponse
import com.training.data.repository.valkyrie.ValkyrieRepository
import com.training.data.repository.valkyrie.ValkyrieRepositoryImpl
import com.training.domain.dto.ValkyrieListDto
import com.training.domain.mapper.toListDto
import com.training.domain.pagination.model.PaginatedResponse
import com.training.domain.pagination.model.PaginationParams
import com.training.presentation.utils.ResponseHelper
import io.ktor.server.application.ApplicationCall

class ValkyrieController {
    private val repository: ValkyrieRepository = ValkyrieRepositoryImpl()

    suspend fun handleGetAll(
        call: ApplicationCall
    ) : BaseResponse<PaginatedResponse<ValkyrieListDto>> {
        val page = call.request.queryParameters["page"]?.toIntOrNull() ?: 1
        val size = call.request.queryParameters["size"]?.toIntOrNull() ?: 10
        val query = call.request.queryParameters["query"]
        val battlesuitType = call.request.queryParameters["battlesuit_type"]

        val params = PaginationParams(page, size)
        if (!params.isValid()) {
            return ResponseHelper.error("Parameter pagination tidak valid")
        }

        val paginatedEntities = repository.getAll(
            params = params,
            query = query,
            battlesuitType = battlesuitType
        )

        val paginatedDto = PaginatedResponse(
            items = paginatedEntities.items.map { it.toListDto() },
            pagination = paginatedEntities.pagination
        )

        return ResponseHelper.success(
            message = "Berhasil mendapatkan data valkyrie",
            data = paginatedDto
        )
    }

    suspend fun handleGetById(id: Int): BaseResponse<Valkyrie?> {

        val entity = repository.getById(id) ?: return ResponseHelper.notFound("Valkyrie dengan ID $id tidak ditemukan")

        // 4️⃣ MAPPING 2: DTO → BaseResponse
        return ResponseHelper.success(
            message = "Berhasil mendapatkan detail valkyrie",
            data = entity
        )
    }
}