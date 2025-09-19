package com.qmit.order.domain

enum class OutboxStatus {
    NEW,
    SENT,
    FAILED,
}