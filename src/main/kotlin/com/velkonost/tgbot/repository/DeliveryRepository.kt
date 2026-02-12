package com.velkonost.tgbot.repository

import com.velkonost.tgbot.model.Delivery
import org.springframework.data.jpa.repository.JpaRepository
import java.time.Instant

interface DeliveryRepository : JpaRepository<Delivery, Long> {
    fun deleteByDeliveredAtBefore(before: Instant): Long
}
