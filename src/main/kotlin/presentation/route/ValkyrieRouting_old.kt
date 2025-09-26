package com.training.presentation.route

//import com.training.domain.pagination.extensions.validatePaginationAndRespond
//import com.training.presentation.controller.ValkyrieController_old
//import com.training.data.model.request.CreateValkyrieRequest
//import com.training.data.model.response.data.Valkyrie
//import com.training.presentation.utils.respondError
//import com.training.presentation.utils.respondNotFound
//import com.training.presentation.utils.respondSuccess
//import io.ktor.http.*
//import io.ktor.server.request.*
//import io.ktor.server.response.*
//import io.ktor.server.routing.*

//fun Route.valkyrieRouting_old() {
//    val controller = ValkyrieController_old()
//
//    route("/valkyrie") {
//        get {
//            try {
//                val result = controller.handleGetAll(call)
//                call.respond(HttpStatusCode.OK, result)
//            } catch (e: IllegalArgumentException) {
//                respondError(e.message ?: "Invalid request parameters")
//            } catch (e: Exception) {
//                respondError("Internal server error: ${e.message}")
//            }
//        }
//
//        get("/{id}") {
//            validatePaginationAndRespond { _ ->
//                val id = call.parameters["id"]?.toIntOrNull()
//                if (id == null) {
//                    respondError("ID tidak valid")
//                    return@validatePaginationAndRespond
//                }
//
//                val valkyrie = controller.repository.getById(id)
//                if (valkyrie == null) {
//                    respondNotFound<Valkyrie>("Valkyrie tidak ditemukan")
//                } else {
//                    respondSuccess(
//                        message = "Berhasil mendapatkan data valkyrie",
//                        data = mapOf("valkyrie" to valkyrie)
//                    )
//                }
//            }
//        }
//
//        post {
//            try {
//                val request = call.receive<CreateValkyrieRequest>()
//
//                when {
//                    request.name.isBlank() -> {
//                        respondError("Nama valkyrie tidak boleh kosong")
//                        return@post
//                    }
//                    else -> {
//                        val valkyrie = Valkyrie(
//                            id = 0,
//                            name = request.name,
//                            bio = request.bio,
//                            description = request.description,
//                            image = request.image,
//                            region = request.region,
//                            battlesuit = request.battlesuit
//                        )
//
//                        val newValkyrie = controller.repository.create(valkyrie)
//
//                        respondSuccess(
//                            message = "Berhasil menambahkan valkyrie baru",
//                            data = mapOf("valkyrie" to newValkyrie),
//                            status = HttpStatusCode.Created
//                        )
//
//                    }
//                }
//            } catch (e: IllegalArgumentException) {
//                respondError(e.message ?: "invalid request")
//            } catch (e: Exception) {
//                respondError("Data request tidak valid: ${e.message}")
//            }
//        }
//
////        delete("/{id}") {
////            val id = call.parameters["id"]?.toIntOrNull()
////            if (id == null) {
////                respondError("id tidak valid")
////                return@delete
////            }
////
////            val deleted = service.deleteValkyrie(id)
////            if (deleted) {
////                respondSuccessMessage("Valkyrie berhasil dihapus")
////            } else {
////                respondNotFound<Valkyrie>("Valkyrie dengan id $id tidak tersedia")
////            }
////        }
//    }
//}