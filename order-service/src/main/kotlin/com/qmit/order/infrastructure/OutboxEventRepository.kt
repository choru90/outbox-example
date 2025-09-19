package com.qmit.order.infrastructure

import com.qmit.order.domain.OutboxEvent
import jakarta.persistence.LockModeType
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Lock
import org.springframework.data.jpa.repository.Query
import java.util.UUID

interface OutboxEventRepository: JpaRepository<OutboxEvent, UUID> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        select e from OutboxEvent e
        where e.status = 'NEW'
        order by e.createdAt asc
    """)
    fun findBatchNew(): List<OutboxEvent>
}