package com.qmit.order.interfaces

import com.qmit.order.domain.dto.CreateOrderCommand
import com.qmit.order.domain.service.OrderService
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/orders")
class OrderController(
    private val service: OrderService
) {
    @PostMapping
    fun create(@RequestBody command: CreateOrderCommand)=  service.createOrder(command)

}