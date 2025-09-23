package com.training.utils

import io.ktor.http.*
import io.ktor.server.response.*
import io.ktor.server.routing.*


suspend inline fun <reified T> RoutingContext.respondSuccess(
    message: String,
    data: T,
    status: HttpStatusCode = HttpStatusCode.OK
) {
    val response = ResponseHelper.success(message = message, data = data)
    call.respond(status, response)
}

suspend fun RoutingContext.respondSuccessMessage(
    message: String,
    status: HttpStatusCode = HttpStatusCode.OK
) {
    val response = ResponseHelper.success<Unit>(message = message, data = null)
    call.respond(status, response)
}

suspend fun RoutingContext.respondError(
    message: String,
    status: HttpStatusCode = HttpStatusCode.BadRequest
) {
    call.respond(status, ResponseHelper.error(message, status))
}

suspend fun <T> RoutingContext.respondNotFound(message: String = "Data not found") {
    call.respond(HttpStatusCode.NotFound, ResponseHelper.notFound<T>(message))
}