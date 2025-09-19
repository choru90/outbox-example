package com.qmit.order.infrastructure.dto

import java.util.UUID

data class OrderCreatedEvent(
    val orderId: UUID,
    val userId: String,
    val productId: String,
    val amount: Int,
)
