package com.training.presentation.main

import com.training.data.model.BattleSuitType
import com.training.data.model.Element
import com.training.data.model.Weapon
import com.training.data.model.toResponse
import com.training.presentation.controller.BattleSuitController
import com.training.presentation.controller.ValkyrieController
import com.training.presentation.route.battleSuitRouting
import com.training.presentation.route.valkyrieRouting
import com.training.presentation.utils.respondSuccess
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.plugins.autohead.*
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.koin.ktor.ext.inject

fun Application.configureRouting() {
    install(StatusPages) {
        exception<Throwable> { call, cause ->
            call.respondText(text = "500: $cause", status = HttpStatusCode.InternalServerError)
        }
    }
    install(AutoHeadResponse)

    val valkyrieController by inject<ValkyrieController>()
    val battleSuitController by inject<BattleSuitController>()

    routing {
        route("/v1/api") {
            // route for valkyrie
            valkyrieRouting(valkyrieController)

            // route for battlesuit
            battleSuitRouting(battleSuitController)

            // attribute list endpoint
            get("/battlesuit-types") {
                val types = BattleSuitType.entries.map { it.toResponse() }

                respondSuccess(
                    message = "Berhasil mendapatkan data tipe battlesuit",
                    data = mapOf("battlesuit_types" to types)
                )
            }

            get("/elements") {
                val elements = Element.entries.map { it.toResponse() }

                respondSuccess(
                    message = "Berhasil mendapatkan data jenis element",
                    data = mapOf("elements" to elements)
                )
            }

            get("/weapons") {
                val weapons = Weapon.entries.map { it.toResponse() }

                respondSuccess(
                    message = "Berhasil mendapatkan data jenis weapons",
                    data = mapOf("weapons" to weapons)
                )
            }
        }
    }
}
