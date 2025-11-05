package org.next.level.software.timemoney.features.core.network.dto

import kotlinx.serialization.Serializable

@Serializable
data class ErrorResponse(
    val error: String,
    val message: String,
    val code: Int,
    val details: Map<String, String>? = null,
    val timestamp: String? = null
)