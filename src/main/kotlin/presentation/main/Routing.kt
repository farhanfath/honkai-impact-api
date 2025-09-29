package com.training.presentation.main

import com.training.data.model.response.data.BattleSuitType
import com.training.data.model.response.data.Element
import com.training.data.model.response.data.toResponse
import com.training.presentation.controller.ValkyrieController
import com.training.presentation.route.valkyrieRouting
import com.training.presentation.utils.respondSuccess
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.plugins.autohead.*
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.koin.ktor.ext.inject
import kotlin.getValue

fun Application.configureRouting() {
    install(StatusPages) {
        exception<Throwable> { call, cause ->
            call.respondText(text = "500: $cause", status = HttpStatusCode.InternalServerError)
        }
    }
    install(AutoHeadResponse)
    val controller by inject<ValkyrieController>()
    routing {
        route("/v1/api") {
            /**
             * route for valkyrie transactions
             */
            valkyrieRouting(controller)

            /**
             * route for battlesuit type list
             */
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
        }





    }
}
