package ru.isg.controller


import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import ru.isg.dto.CreateUserDto
import ru.isg.dto.UpdateUserDto
import ru.isg.dto.UserResponseDto
import ru.isg.service.UserService

@RestController
@RequestMapping("/api/users")
class UserController(
    private val userService: UserService
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@RequestBody dto: CreateUserDto): UserResponseDto {
        return userService.create(dto)
    }

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): UserResponseDto {
        return userService.getById(id)
    }

    @GetMapping
    fun getAll(): List<UserResponseDto> {
        return userService.getAll()
    }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @RequestBody dto: UpdateUserDto
    ): UserResponseDto {
        return userService.update(id, dto)
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: Long) {
        userService.delete(id)
    }
}