package org.next.level.software.timemoney.features.core.network.utils.mapper

import org.next.level.software.timemoney.features.core.domain.model.BaseResponse
import org.next.level.software.timemoney.features.core.network.dto.BaseResponseDto

object BaseResponseMapper {

    /**
     * Convierte BaseResponseDto<T> → BaseResponse<R>
     * @param dto El DTO de la API
     * @param transform Función para transformar T → R (opcional)
     */
    fun <T, R> mapToDomain(
        dto: BaseResponseDto<T>, transform: ((T) -> R)? = null
    ): BaseResponse<R> {
        return BaseResponse(
            success = dto.success, data = when {
                dto.data != null && transform != null -> transform(dto.data)
                dto.data != null && transform == null -> {
                    @Suppress("UNCHECKED_CAST") dto.data as R
                }

                else -> null
            }, message = dto.message, code = dto.code, timestamp = dto.timestamp
        )
    }

    /**
     * Convierte sin transformación (cuando T y R son del mismo tipo)
     * Esta es una función inline que facilita el uso común
     */
    inline fun <reified T> mapToDomain(dto: BaseResponseDto<T>): BaseResponse<T> {
        return BaseResponse(
            success = dto.success,
            data = dto.data,
            message = dto.message,
            code = dto.code,
            timestamp = dto.timestamp
        )
    }
}
