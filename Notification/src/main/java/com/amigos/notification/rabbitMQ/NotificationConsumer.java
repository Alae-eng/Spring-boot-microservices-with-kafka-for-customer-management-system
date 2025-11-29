package com.amigos.notification.rabbitMQ;

import com.amigos.clients.notification.NotificationRequest;
import com.amigos.notification.NotificationService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
@Slf4j
public class NotificationConsumer {
    private final NotificationService notificationService;

    @RabbitListener(queues = "${rabbitmq.queue.name}")  // ✅ FIXED
    public void consume(NotificationRequest notificationRequest) {
        log.info("Consumed notification request: {} from the queue", notificationRequest);
        notificationService.postNotification(notificationRequest);
    }
}