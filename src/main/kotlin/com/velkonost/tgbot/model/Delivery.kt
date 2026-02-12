package com.velkonost.tgbot.model

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "deliveries")
class Delivery(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reminder_id", nullable = false)
    val reminder: Reminder,

    @Column(name = "delivered_at", nullable = false)
    val deliveredAt: Instant = Instant.now(),

    @Column(nullable = false)
    val success: Boolean,
)
