package ru.isg.db.repository

import org.springframework.data.jpa.repository.JpaRepository
import ru.isg.db.entity.Email

interface EmailRepository : JpaRepository<Email, Long> {
    fun existsByEmail(email: String): Boolean
}