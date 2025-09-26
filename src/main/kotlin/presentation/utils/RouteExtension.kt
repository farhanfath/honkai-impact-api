package com.training.presentation.utils

import com.training.data.model.response.base.BaseResponse
import io.ktor.http.*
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