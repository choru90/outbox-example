package com.qmit.order.domain

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "orders")
class Order(
    @Id
    @GeneratedValue
    var id: UUID? = null,

    var userId: String,
    var productId: String,
    var amount: Int,
)
