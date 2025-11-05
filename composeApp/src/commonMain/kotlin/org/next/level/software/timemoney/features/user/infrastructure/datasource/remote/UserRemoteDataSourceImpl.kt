package org.next.level.software.timemoney.features.user.infrastructure.datasource.remote

import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer
import org.next.level.software.timemoney.features.auth.domain.request.UserRequest
import org.next.level.software.timemoney.features.user.infrastructure.datasource.UserDataSource
import org.next.level.software.timemoney.features.user.infrastructure.dto.UserDto

expect class UserRemoteDataSourceImpl() : UserDataSource {
    override suspend fun saveUser(userRequest: UserRequest): ResultCustomer<UserDto, DataError>
    override suspend fun getUserById(id: String): ResultCustomer<UserDto?, DataError>
    override suspend fun updateUserById(user: UserDto): ResultCustomer<Boolean, DataError>
    override suspend fun deleteUserById(userId: String): ResultCustomer<Boolean, DataError>
}