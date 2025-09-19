package com.qmit.order.domain.dto

data class CreateOrderCommand(
    val userId: String,
    val productId: String,
    val amount: Int,
)
