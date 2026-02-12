package com.velkonost.tgbot.config

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "telegram.bot")
data class BotConfig(
    val token: String,
)
