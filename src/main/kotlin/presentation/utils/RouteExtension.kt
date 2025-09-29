package com.training.presentation.utils

import com.training.data.model.response.base.BaseResponse
import io.ktor.http.*
import io.ktor.server.application.ApplicationCall
import io.ktor.server.response.*
import io.ktor.server.routing.*

suspend inline fun <reified T> RoutingContext.respondSuccess(
    message: String,
    data: T,
    status: HttpStatusCode = HttpStatusCode.OK
) {
    val response: BaseResponse<T> = ResponseHelper.success(message = message, data = data)
    call.respond(status, response)
}

suspend fun RoutingContext.respondError(
    message: String,
    status: HttpStatusCode = HttpStatusCode.BadRequest
) {
    val response: BaseResponse<Nothing?> = ResponseHelper.error<Nothing?>(message)
    call.respond(status, response)
}

suspend inline fun <reified T> RoutingContext.respondNotFound(
    message: String = "Data not found"
) {
    val response: BaseResponse<T?> = ResponseHelper.notFound<T>(message)
    call.respond(HttpStatusCode.NotFound, response)
}

/**
 * pagination implementation routing
 */

suspend inline fun <reified T> RoutingContext.handleGetAll(
    crossinline handler: suspend (ApplicationCall) -> BaseResponse<T>
) {
    val response = handler(call)
    call.respond(HttpStatusCode.OK, response)
}

suspend inline fun <reified T> RoutingContext.handleGetById(
    crossinline handler: suspend (Int) -> BaseResponse<T>
) {
    val id = call.parameters["id"]?.toIntOrNull()

    if (id == null) {
        respondError(
            message = "ID tidak valid",
            status = HttpStatusCode.BadRequest
        )
        return
    }

    val response = handler(id)

    val statusCode = if (response.status) {
        HttpStatusCode.OK
    } else {
        HttpStatusCode.NotFound
    }

    call.respond(statusCode, response)
}