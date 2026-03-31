package ru.isg.dto

data class CreateUserDto(
    val name: String,
    val emails: List<String> = emptyList()
)