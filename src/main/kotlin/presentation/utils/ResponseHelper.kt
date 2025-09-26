package com.training.presentation.utils

import com.training.data.model.response.base.BaseResponse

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
        message: String = "Error"
    ) : BaseResponse<T> {
        return BaseResponse(
            message = message,
            status = false,
            data = null
        )
    }

    fun <T> notFound(
        message: String = "Data not found"
    ): BaseResponse<T?> {
        return BaseResponse(
            message = message,
            status = false,
            data = null
        )
    }
}