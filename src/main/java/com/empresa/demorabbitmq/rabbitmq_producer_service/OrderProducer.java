package com.empresa.demorabbitmq.rabbitmq_producer_service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    private final RabbitTemplate rabbitTemplate;

    public OrderProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void send(String order) {
        rabbitTemplate.convertAndSend("orders-exchange", "orders-routing-key", order);
        System.out.println("Mensaje enviado a RabbitMQ: " + order);
    }
}