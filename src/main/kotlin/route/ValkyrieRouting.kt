package com.training.route

import com.training.data.model.request.CreateValkyrieRequest
import com.training.data.model.response.data.BattleSuitType
import com.training.data.model.response.data.Valkyrie
import com.training.data.model.response.data.toResponse
import com.training.data.service.ValkyrieService
import com.training.utils.respondError
import com.training.utils.respondNotFound
import com.training.utils.respondSuccess
import com.training.utils.respondSuccessMessage
import io.ktor.http.*
import io.ktor.server.request.*
import io.ktor.server.routing.*

fun Route.valkyrieRouting(service: ValkyrieService) {
    route("/api/valkyrie") {

        get {
            val valkyries = service.getAllValkyries()
            respondSuccess(
                message = "Berhasil mendapatkan list valkyrie",
                data = mapOf("valkyries" to valkyries)
            )
        }

        get("/{id}") {
            val valkyrieId = call.parameters["id"]?.toIntOrNull()
            if (valkyrieId == null) {
                respondError(message = "id tidak valid")
                return@get
            }

            val valkyrie = service.getValkyrieById(id = valkyrieId)
            when {
                valkyrie == null -> respondNotFound<Valkyrie>(message = "Valkyrie dengan ID $valkyrieId tidak ditemukan")
                else -> {
                    respondSuccess(
                        message = "Berhasil mendapatkan data valkyrie",
                        data = mapOf("valkyrie" to valkyrie)
                    )
                }
            }
        }

        get("/battlesuit-types") {
            val types = BattleSuitType.entries.map { it.toResponse() }

            respondSuccess(
                message = "Berhasil mendapatkan data tipe battlesuit",
                data = mapOf("battlesuit_types" to types)
            )
        }

        get("/type/{type}") {
            val typeParam = call.parameters["type"]?.uppercase()
            if (typeParam == null) {
                respondError("Type parameter is required")
                return@get
            }

            val battleSuitType = try {
                BattleSuitType.valueOf(typeParam)
            } catch (e: IllegalArgumentException) {
                respondError("Invalid battlesuit type. Available types: ${BattleSuitType.entries.joinToString()}")
                return@get
            }

            val filteredValkyries = service.getAllValkyries().filter { valkyrie ->
                valkyrie.battlesuit.any { it.type == battleSuitType }
            }

            respondSuccess(
                message = "Berhasil mendapatkan data valkyrie",
                data = mapOf("valkyries" to filteredValkyries)
            )
        }

        post {
            try {
                val request = call.receive<CreateValkyrieRequest>()
                val valkyrie = service.postValkyrie(request)
                respondSuccess(
                    message = "Berhasil menambahkan data valkyrie",
                    data = mapOf("valkyries" to valkyrie),
                    status = HttpStatusCode.Created
                )
            } catch (e: IllegalArgumentException) {
              respondError(e.message ?: "invalid request")
            } catch (e: Exception) {
                respondError("invalid request body")
            }
        }

        delete("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
            if (id == null) {
                respondError("id tidak valid")
                return@delete
            }

            val deleted = service.deleteValkyrie(id)
            if (deleted) {
                respondSuccessMessage("Valkyrie berhasil dihapus")
            } else {
                respondNotFound<Valkyrie>("Valkyrie dengan id $id tidak tersedia")
            }
        }
    }
}