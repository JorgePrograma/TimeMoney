package org.next.level.software.timemoney.features.core.domain.model

data class BaseResponse<T>(
    val success: Boolean,
    val data: T? = null,
    val message: String? = null,
    val code: Int? = null,
    val timestamp: String? = null
)
