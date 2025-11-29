package com.amigos.notification.config;

import com.amigos.clients.notification.NotificationRequest;
import com.amigos.notification.NotificationService;
import org.springframework.stereotype.Component;
import org.springframework.kafka.annotation.KafkaListener;
/**
 * @author pc
 **/
@Component
public class KafkaListeners {
    private final NotificationService notificationService;

    public KafkaListeners(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @KafkaListener(
            topics="myTopic",
            groupId = "GROUPID")
        //this is important especially when we'll scale(if we create more instances of the same application)
        // we'll need a group ID so that all of them listen to the same topic or partition
    void listener(NotificationRequest notificationRequest){
        System.out.println("Listener received notification: " + notificationRequest );
        notificationService.postNotification(notificationRequest) ;
    }

}
