package com.qmit.order.domain.service

import com.qmit.order.domain.Order
import com.qmit.order.domain.dto.CreateOrderCommand
import com.qmit.order.infrastructure.OrderRepository
import com.qmit.order.infrastructure.dto.OrderCreatedEvent
import org.springframework.context.ApplicationEventPublisher
import org.springframework.stereotype.Service

@Service
class OrderServiceImpl(
    private val orderRepository: OrderRepository,
    private val eventPublisher: ApplicationEventPublisher
): OrderService {

    override fun createOrder(command: CreateOrderCommand): Order {
        val saved = orderRepository.save(
            Order(
                userId = command.userId,
                productId = command.productId,
                amount = command.amount,
            )
        )

        eventPublisher.publishEvent(OrderCreatedEvent(
            orderId = saved.id!!,
            userId = saved.userId,
            productId = saved.productId,
            amount = saved.amount,
        ))

        return saved
    }
}