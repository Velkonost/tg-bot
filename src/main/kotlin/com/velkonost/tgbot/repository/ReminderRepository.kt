package com.velkonost.tgbot.repository

import com.velkonost.tgbot.model.Reminder
import com.velkonost.tgbot.model.ReminderStatus
import org.springframework.data.jpa.repository.JpaRepository
import java.time.Instant

interface ReminderRepository : JpaRepository<Reminder, Long> {
    fun findByStatusAndNextRunUtcBefore(status: ReminderStatus, before: Instant): List<Reminder>
    fun findByUserIdAndStatus(userId: Long, status: ReminderStatus): List<Reminder>
    fun deleteByStatusAndUpdatedAtBefore(status: ReminderStatus, before: Instant): Long
}
