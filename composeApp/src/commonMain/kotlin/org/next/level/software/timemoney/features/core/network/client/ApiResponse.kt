package org.next.level.software.timemoney.features.core.network.client

import org.next.level.software.timemoney.features.core.domain.model.DomainException
import org.next.level.software.timemoney.features.core.network.dto.BaseResponseDto

class ApiResponse<T>(private val baseResponseDto: BaseResponseDto<T>) {

    val isSuccess: Boolean = baseResponseDto.success
    val data: T? = baseResponseDto.data
    val message: String? = baseResponseDto.message
    val code: Int? = baseResponseDto.code


    /**
     * Obtiene los datos o lanza excepción
     */
    fun getDataOrThrow(): T {
        return data ?: throw DomainException.NetworkException(
            message = message ?: "Respuesta sin datos"
        )
    }

    companion object {
        /**
         * Crea un ApiResponse desde un BaseResponse
         */
        fun <T> from(baseResponseDto: BaseResponseDto<T>): ApiResponse<T> {
            return ApiResponse(baseResponseDto)
        }

        /**
         * Crea un ApiResponse exitoso
         */
        fun <T> success(data: T, message: String? = null): ApiResponse<T> {
            return ApiResponse(
                BaseResponseDto(
                    success = true, data = data, message = message
                )
            )
        }

        /**
         * Crea un ApiResponse de error
         */
        fun <T> error(message: String, code: Int? = null): ApiResponse<T> {
            return ApiResponse(
                BaseResponseDto<T>(
                    success = false, message = message, code = code
                )
            )
        }
    }
}