package com.empresa.demorabbitmq.rabbitmq_producer_service;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    private final OrderProducer producer;

    public OrderController(OrderProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/orders")
    public String createOrder(@RequestBody String order) {
        producer.send(order);
        return "Order enviado a RabbitMQ";
    }
}