package com.training.presentation.route

import com.training.presentation.controller.BattleSuitController
import com.training.presentation.utils.handleGetAll
import com.training.presentation.utils.handleGetById
import io.ktor.server.routing.*

fun Route.battleSuitRouting(
    controller: BattleSuitController
) {
    route("/battle-suit") {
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