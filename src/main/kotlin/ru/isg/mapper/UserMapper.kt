package ru.isg.mapper

import org.springframework.stereotype.Component
import ru.isg.db.entity.User
import ru.isg.dto.EmailResponseDto
import ru.isg.dto.UserResponseDto

@Component
class UserMapper {

    fun toDto(user: User): UserResponseDto {
        return UserResponseDto(
            id = user.id!!,
            name = user.name,
            emails = user.emails.map {
                EmailResponseDto(
                    id = it.id!!,
                    email = it.email
                )
            }
        )
    }
}