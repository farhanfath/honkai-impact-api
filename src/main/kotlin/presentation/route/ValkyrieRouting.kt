package com.training.presentation.route

import com.training.presentation.controller.ValkyrieController
import com.training.presentation.utils.handleGetAll
import com.training.presentation.utils.handleGetById
import io.ktor.server.routing.*

fun Route.valkyrieRouting(
    controller: ValkyrieController
) {
    route("/valkyrie") {
        get {
            handleGetAll { call ->
                controller.handleGetAll(call)
            }
        }

        get("/{id}") {
            handleGetById { id ->
                controller.handleGetById(id)
            }
        }
    }
}