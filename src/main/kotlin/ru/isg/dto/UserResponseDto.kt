package ru.isg.dto

data class UserResponseDto(
    val id: Long,
    val name: String,
    val emails: List<EmailResponseDto>
)