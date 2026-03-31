package ru.isg.service

import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import ru.isg.db.entity.Email
import ru.isg.db.repository.EmailRepository
import ru.isg.db.repository.UserRepository
import ru.isg.dto.CreateEmailDto
import ru.isg.dto.UserResponseDto
import ru.isg.mapper.UserMapper

@Service
class EmailService(
    private val userRepository: UserRepository,
    private val emailRepository: EmailRepository,
    private val userMapper: UserMapper
) {

    @Transactional
    fun addEmailToUser(userId: Long, dto: CreateEmailDto): UserResponseDto {
        val user = userRepository.findWithEmailsById(userId)
            ?: throw EntityNotFoundException("User with id=$userId not found")

        if (emailRepository.existsByEmail(dto.email)) {
            throw IllegalArgumentException("Email already exists: ${dto.email}")
        }

        user.addEmail(Email(email = dto.email))

        val savedUser = userRepository.save(user)
        return userMapper.toDto(savedUser)
    }

    @Transactional
    fun deleteEmail(userId: Long, emailId: Long): UserResponseDto {
        val user = userRepository.findWithEmailsById(userId)
            ?: throw EntityNotFoundException("User with id=$userId not found")

        val email = user.emails.firstOrNull { it.id == emailId }
            ?: throw EntityNotFoundException("Email with id=$emailId not found for user id=$userId")

        user.removeEmail(email)

        val savedUser = userRepository.save(user)
        return userMapper.toDto(savedUser)
    }
}