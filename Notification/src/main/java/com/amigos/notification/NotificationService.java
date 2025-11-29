package com.amigos.notification;

import com.amigos.clients.notification.NotificationRequest;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * @author pc
 **/
@Service
@AllArgsConstructor
public class NotificationService {
    private NotificationRepo repo;

    public void postNotification(NotificationRequest notificationRequest) {
        repo.save(Notification.builder()
                        .toCustomerId(notificationRequest.toCustomerId())
                        .toCustomerEmail(notificationRequest.toCustomerEmail())
                        .sender("Myname")
                        .message(notificationRequest.message())
                        .sentAt(LocalDateTime.now())
                        .build());
    }
}
