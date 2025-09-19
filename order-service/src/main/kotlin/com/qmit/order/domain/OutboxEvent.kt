package com.qmit.order.domain

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import jakarta.persistence.Lob
import jakarta.persistence.Table
import org.hibernate.annotations.CreationTimestamp
import java.time.OffsetDateTime
import java.util.UUID

@Entity
@Table(name = "outbox_event")
class OutboxEvent(
    @Id
    @GeneratedValue
    var id: UUID? = null,

    @Column(nullable = false)
    var aggregateType: String,

    @Column(nullable = false)
    var aggregateId: String,

    @Column(nullable = false)
    var eventType: String,

    @Lob
    @Column(nullable = false)
    var payload: String,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: OutboxStatus = OutboxStatus.NEW,
    var sentAt: OffsetDateTime? = null,
    @CreationTimestamp
    var createdAt: OffsetDateTime? = null,

    ) {
}