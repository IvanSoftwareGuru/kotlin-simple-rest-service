package ru.isg.controller

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import ru.isg.dto.CreateEmailDto
import ru.isg.dto.UserResponseDto
import ru.isg.service.EmailService

@RestController
@RequestMapping("/api/users/{userId}/emails")
class EmailController(
    private val emailService: EmailService
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun addEmail(
        @PathVariable userId: Long,
        @RequestBody dto: CreateEmailDto
    ): UserResponseDto {
        return emailService.addEmailToUser(userId, dto)
    }

    @DeleteMapping("/{emailId}")
    fun deleteEmail(
        @PathVariable userId: Long,
        @PathVariable emailId: Long
    ): UserResponseDto {
        return emailService.deleteEmail(userId, emailId)
    }
}