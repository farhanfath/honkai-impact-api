package com.training.data.model.response.base

import kotlinx.serialization.Serializable

@Serializable
data class BaseResponse<T>(
    val message: String,
    val status: Boolean,
    val data: T? = null
)