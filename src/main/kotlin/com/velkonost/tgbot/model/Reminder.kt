package com.velkonost.tgbot.model

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "reminders")
class Reminder(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    val user: User,

    @Column(nullable = false, columnDefinition = "TEXT")
    var text: String,

    @Column(name = "next_run_utc", nullable = false)
    var nextRunUtc: Instant,

    @Column(length = 32)
    var recurrence: String? = null,

    @Column(nullable = false, length = 16)
    @Enumerated(EnumType.STRING)
    var status: ReminderStatus = ReminderStatus.ACTIVE,

    @Column(name = "created_at", nullable = false, updatable = false)
    val createdAt: Instant = Instant.now(),

    @Column(name = "updated_at", nullable = false)
    var updatedAt: Instant = Instant.now(),
)

enum class ReminderStatus {
    ACTIVE, COMPLETED
}
