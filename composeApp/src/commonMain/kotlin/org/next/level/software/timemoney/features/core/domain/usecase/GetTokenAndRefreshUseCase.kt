package org.next.level.software.timemoney.features.core.domain.usecase

import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer
import org.next.level.software.timemoney.features.core.domain.repository.token.TokenRepository

class GetTokenAndRefreshUseCase(
    private val tokenRepository: TokenRepository
) {
    suspend operator fun invoke(): ResultCustomer<Pair<String, String>, DataError> {
        return when (val tokenResult = tokenRepository.getToken()) {
            is ResultCustomer.Error -> tokenResult
            is ResultCustomer.Success -> {
                val token = tokenResult.data
                if (token.isNullOrBlank()) {
                    return ResultCustomer.Error(DataError.Local.NOT_FOUND)
                }

                when (val refreshResult = tokenRepository.getRefreshToken()) {
                    is ResultCustomer.Error -> refreshResult
                    is ResultCustomer.Success -> {
                        val refreshToken = refreshResult.data
                        if (refreshToken.isNullOrBlank()) {
                            ResultCustomer.Error(DataError.Local.NOT_FOUND)
                        } else {
                            ResultCustomer.Success(Pair(token, refreshToken))
                        }
                    }
                }
            }
        }
    }
}