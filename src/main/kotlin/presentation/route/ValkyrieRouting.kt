package com.training.presentation.route

import com.training.presentation.controller.ValkyrieController
import com.training.presentation.utils.respondError
import io.ktor.http.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.valkyrieRouting(
    controller: ValkyrieController
) {
    route("/valkyrie") {
        get {
            val response = controller.handleGetAll(call)
            call.respond(HttpStatusCode.OK, response)

            get("/{id}") {
                val id = call.parameters["id"]?.toIntOrNull()

                if (id == null) {
                    respondError(
                        message = "ID tidak valid",
                        status = HttpStatusCode.BadRequest
                    )
                    return@get
                }

                val response = controller.handleGetById(id)

                val statusCode = if (response.status) {
                    HttpStatusCode.OK
                } else {
                    HttpStatusCode.NotFound
                }

                call.respond(statusCode, response)
            }
        }
    }
}