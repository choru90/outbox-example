package com.qmit.order.domain.service

import com.qmit.order.domain.OutboxEvent
import com.qmit.order.domain.OutboxStatus
import com.qmit.order.infrastructure.OrderRepository
import com.qmit.order.infrastructure.OutboxEventRepository
import org.springframework.beans.factory.annotation.Value
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.scheduling.annotation.EnableScheduling
import org.springframework.stereotype.Component
import java.time.OffsetDateTime

@EnableScheduling
@Component
class OutboxRelay(
    private val outboxRepository: OutboxEventRepository,
    private val kafkaTemplate: KafkaTemplate<String, String>,
    @Value("\${app.kafka.topic}") private val topic: String
) {

    fun pollAndPublish(outboxEvents: List<OutboxEvent>) {
        val events = outboxRepository.findBatchNew().take(50)
        events.forEach { e ->
            try {
                kafkaTemplate.send(topic, e.aggregateId, e.payload).get()
                e.status = OutboxStatus.SENT
                e.sentAt = OffsetDateTime.now()
            } catch (ex: Exception) {
                e.status = OutboxStatus.FAILED
            }
        }
    }
}