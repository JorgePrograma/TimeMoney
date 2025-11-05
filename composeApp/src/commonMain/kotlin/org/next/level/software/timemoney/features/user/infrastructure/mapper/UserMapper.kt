package org.next.level.software.timemoney.features.user.infrastructure.mapper

import org.next.level.software.timemoney.features.user.domain.model.User
import org.next.level.software.timemoney.features.user.infrastructure.dto.UserDto

class UserMapper {
    fun mapUserToDomain(userDto: UserDto): User {
        return User(
            userDto.id,
            userDto.numberDocument,
            userDto.typeDocument,
            userDto.names,
            userDto.lastName,
            userDto.profileImageUrl,
            userDto.email,
            userDto.cellPhone,
            userDto.address,
            userDto.createdAt,
            userDto.updatedAt,
        )
    }

    fun mapUserToModel(user: User): UserDto {
        return UserDto(
            user.id,
            user.numberDocument,
            user.typeDocument,
            user.names,
            user.lastName,
            user.profileImageUrl,
            user.email,
            user.cellPhone,
            user.address,
            user.createdAt,
            user.updatedAt,
        )
    }
}