package com.qmit.order.common.event

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.qmit.order.domain.OutboxEvent
import com.qmit.order.infrastructure.OutboxEventRepository
import com.qmit.order.infrastructure.dto.OrderCreatedEvent
import org.springframework.stereotype.Component
import org.springframework.transaction.event.TransactionPhase
import org.springframework.transaction.event.TransactionalEventListener

@Component
class OrderEventHandler(
    private val outboxEventRepository: OutboxEventRepository
) {
    private val mapper = jacksonObjectMapper()

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    fun onOrderCreated(event: OrderCreatedEvent) {
        val payload = mapper.writeValueAsString(event)
        outboxEventRepository.save(
            OutboxEvent(
                aggregateType = "Order",
                aggregateId = event.orderId.toString(),
                eventType = "OrderCreated",
                payload = payload,
            )
        )
    }

}