package com.amigos.customer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class RabbitMQMessageProducer {

    private final RabbitTemplate rabbitTemplate;
    public RabbitMQMessageProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publish(Object payload, String exchange, String routingKey) {
        log.info("Publishing to exchange: {}, routing key: {}", exchange, routingKey);
        log.info("Payload: {}", payload);

        rabbitTemplate.convertAndSend(exchange, routingKey, payload);

        log.info("Message published successfully!");
    }
}