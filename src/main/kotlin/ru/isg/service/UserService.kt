package ru.isg.service


import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import ru.isg.db.entity.Email
import ru.isg.db.entity.User
import ru.isg.db.repository.EmailRepository
import ru.isg.db.repository.UserRepository
import ru.isg.dto.CreateUserDto
import ru.isg.dto.UpdateUserDto
import ru.isg.dto.UserResponseDto
import ru.isg.mapper.UserMapper

@Service
class UserService(
    private val userRepository: UserRepository,
    private val emailRepository: EmailRepository,
    private val userMapper: UserMapper
) {

    @Transactional
    fun create(dto: CreateUserDto): UserResponseDto {
        validateEmails(dto.emails)

        val user = User(
            name = dto.name
        )

        dto.emails.forEach { emailValue ->
            user.addEmail(Email(email = emailValue))
        }

        val savedUser = userRepository.save(user)
        return userMapper.toDto(savedUser)
    }

    @Transactional(readOnly = true)
    fun getById(id: Long): UserResponseDto {
        val user = userRepository.findWithEmailsById(id)
            ?: throw EntityNotFoundException("User with id=$id not found")
        return userMapper.toDto(user)
    }

    @Transactional(readOnly = true)
    fun getAll(): List<UserResponseDto> {
        return userRepository.findAll()
            .map { user ->
                val loadedUser = userRepository.findWithEmailsById(user.id!!)
                    ?: throw EntityNotFoundException("User with id=${user.id} not found")
                userMapper.toDto(loadedUser)
            }
    }

    @Transactional
    fun update(id: Long, dto: UpdateUserDto): UserResponseDto {
        val user = userRepository.findById(id)
            .orElseThrow { EntityNotFoundException("User with id=$id not found") }

        user.name = dto.name

        return userMapper.toDto(
            userRepository.findWithEmailsById(user.id!!)
                ?: throw EntityNotFoundException("User with id=${user.id} not found")
        )
    }

    @Transactional
    fun delete(id: Long) {
        val user = userRepository.findById(id)
            .orElseThrow { EntityNotFoundException("User with id=$id not found") }

        userRepository.delete(user)
    }

    private fun validateEmails(emails: List<String>) {
        val duplicatesInRequest = emails.groupingBy { it }.eachCount().filter { it.value > 1 }.keys
        if (duplicatesInRequest.isNotEmpty()) {
            throw IllegalArgumentException("Duplicate emails in request: $duplicatesInRequest")
        }

        emails.forEach {
            if (emailRepository.existsByEmail(it)) {
                throw IllegalArgumentException("Email already exists: $it")
            }
        }
    }
}