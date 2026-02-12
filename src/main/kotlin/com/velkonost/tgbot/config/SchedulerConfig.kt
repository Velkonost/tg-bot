package com.velkonost.tgbot.config

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "scheduler")
data class SchedulerConfig(
    val reminderCheckInterval: Long,
    val cleanupCron: String,
    val cleanupRetentionDays: Long,
)
