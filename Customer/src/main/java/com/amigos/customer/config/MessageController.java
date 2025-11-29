package com.amigos.customer.config;

import com.amigos.clients.notification.MessageRequest;
import com.amigos.clients.notification.NotificationRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**well
 * @author pc
 **/
@RestController
@RequestMapping("api/v1/messages")
public class MessageController {

    private final KafkaMessageProducer kafkaMessageProducer;

    public MessageController(KafkaMessageProducer kafkaMessageProducer) {
        this.kafkaMessageProducer = kafkaMessageProducer;
    }

    @PostMapping
    public ResponseEntity<String> publishMessage(@RequestBody NotificationRequest notificationRequest) {
        kafkaMessageProducer.publish(notificationRequest, "myTopic");
        return ResponseEntity.ok("Message published successfully");
    }


}
