package com.training.model.response

import kotlinx.serialization.Serializable

@Serializable
data class BaseResponse<T>(
    val message: String,
    val status: Boolean,
    val data: T? = null
)

object ResponseHelper {
    fun <T> success(
        message: String = "Success",
        data: T? = null
    ) : BaseResponse<T> {
        return BaseResponse(
            message = message,
            status = true,
            data = data
        )
    }

    fun <T> error(
        message: String = "Error",
        data: T? = null
    ) : BaseResponse<T> {
        return BaseResponse(
            message = message,
            status = false,
            data = null
        )
    }
}