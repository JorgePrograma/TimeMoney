package org.next.level.software.timemoney.features.user.infrastructure.datasource.remote

import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.auth.domain.request.UserRequest
import org.next.level.software.timemoney.features.user.infrastructure.datasource.UserDataSource
import org.next.level.software.timemoney.features.user.infrastructure.dto.UserDto

actual class UserRemoteDataSourceImpl :
    UserDataSource {
    actual override suspend fun saveUser(userRequest: UserRequest): Result<UserDto, DataError> {
        TODO("Not yet implemented")
    }

    actual override suspend fun getUserById(id: String): Result<UserDto?, DataError> {
        TODO("Not yet implemented")
    }

    actual override suspend fun updateUserById(user: UserDto): Result<Boolean, DataError> {
        TODO("Not yet implemented")
    }

    actual override suspend fun deleteUserById(userId: String): Result<Boolean, DataError> {
        TODO("Not yet implemented")
    }
}