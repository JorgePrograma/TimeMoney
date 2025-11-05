package org.next.level.software.timemoney.features.core.network.dto

import kotlinx.serialization.Serializable

@Serializable
data class PaginatedResponse<T>(
    val items: List<T>,
    val totalCount: Int,
    val currentPage: Int,
    val pageSize: Int,
    val totalPages: Int,
    val hasNextPage: Boolean,
    val hasPreviousPage: Boolean,
) {
    companion object {
        fun <T> empty() = PaginatedResponse<T>(
            items = emptyList(),
            totalCount = 0,
            currentPage = 0,
            pageSize = 0,
            totalPages = 0,
            hasNextPage = false,
            hasPreviousPage = false
        )
    }
}