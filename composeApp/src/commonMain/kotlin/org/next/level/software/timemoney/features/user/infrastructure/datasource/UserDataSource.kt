package org.next.level.software.timemoney.features.user.infrastructure.datasource

import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer
import org.next.level.software.timemoney.features.auth.domain.request.UserRequest
import org.next.level.software.timemoney.features.user.infrastructure.dto.UserDto

interface UserDataSource {
    suspend fun saveUser(userRequest: UserRequest): ResultCustomer<UserDto, DataError>

    suspend fun getUserById(id: String): ResultCustomer<UserDto?, DataError>
    suspend fun updateUserById(user: UserDto): ResultCustomer<Boolean, DataError>
    suspend fun deleteUserById(userId: String): ResultCustomer<Boolean, DataError>
}