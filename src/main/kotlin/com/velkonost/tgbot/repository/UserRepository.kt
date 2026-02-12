package com.velkonost.tgbot.repository

import com.velkonost.tgbot.model.User
import org.springframework.data.jpa.repository.JpaRepository

interface UserRepository : JpaRepository<User, Long> {
    fun findByTelegramId(telegramId: Long): User?
}
