package ru.isg.db.repository

import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import ru.isg.db.entity.User

interface UserRepository : JpaRepository<User, Long> {

    @EntityGraph(attributePaths = ["emails"])
    fun findWithEmailsById(id: Long): User?
}