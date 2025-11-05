package org.next.level.software.timemoney.features.splash.domain.usecases.token

import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer
import org.next.level.software.timemoney.features.core.domain.repository.token.TokenRepository

class GetTokenUseCase(private val tokenRepository: TokenRepository) {
    suspend operator fun invoke(): ResultCustomer<String?, DataError> {
        return tokenRepository.getToken()
    }
}