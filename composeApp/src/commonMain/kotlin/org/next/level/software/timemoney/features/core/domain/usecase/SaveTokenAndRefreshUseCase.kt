package org.next.level.software.timemoney.features.core.domain.usecase

import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer
import org.next.level.software.timemoney.features.core.domain.repository.token.TokenRepository

class SaveTokenAndRefreshUseCase(
    private val tokenRepository: TokenRepository
) {
    suspend operator fun invoke(
        token: String,
        refreshToken: String
    ): ResultCustomer<Unit, DataError> {
        return when (val tokenResult = tokenRepository.saveToken(token)) {
            is ResultCustomer.Success -> {
                when (val refreshResult = tokenRepository.saveRefreshToken(refreshToken)) {
                    is ResultCustomer.Success -> ResultCustomer.Success(Unit)
                    is ResultCustomer.Error -> refreshResult
                }
            }
            is ResultCustomer.Error -> tokenResult
        }
    }
}