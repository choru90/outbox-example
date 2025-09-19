package com.qmit.notification.consumer

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import org.springframework.beans.factory.annotation.Value
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component

@Component
class NotificationConsumer(
    @Value("\${app.kafka.topic") private val topic: String,
) {
    private val mapper = jacksonObjectMapper()

    @KafkaListener(topics = ["\${app.kafka.topic}"], groupId = "\${spring.kafka.consumer.group-id}")
    fun onMessage(value: String){
        println("알림 발송 메시지 : ${value}")
    }

}