package com.qmit.order.domain.service

import com.qmit.order.domain.Order
import com.qmit.order.domain.dto.CreateOrderCommand
import com.qmit.order.infrastructure.dto.OrderCreatedEvent

interface OrderService {
    fun createOrder(command: CreateOrderCommand): Order
}