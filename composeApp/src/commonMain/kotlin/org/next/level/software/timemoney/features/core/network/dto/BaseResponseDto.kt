package org.next.level.software.timemoney.features.core.network.dto

import kotlinx.serialization.Serializable

@Serializable
data class BaseResponseDto<T>(
    val success: Boolean,
    val data: T? = null,
    val message: String? = null,
    val code: Int? = null,
    val timestamp: String? = null
)
