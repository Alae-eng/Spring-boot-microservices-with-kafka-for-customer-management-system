package com.amigos.customer;

import com.amigos.clients.notification.NotificationRequest;
import com.amigos.customer.config.KafkaMessageProducer;
import com.amigos.customer.config.KafkaProducerConfig;
import com.amigos.customer.config.MessageController;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Service
public record CustomerService(
        CustomerRepo repo,
        RestTemplate restTemplate,
        KafkaMessageProducer kafkaMessageProducer
) {

    public void registerCustomer(CustomerRegistrationRequest request) {
        Customer customer = Customer.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .build();
        repo.saveAndFlush(customer);

        // Check if customer is fraudster
        FraudCheckResponse fraudCheckResponse = restTemplate.getForObject(
                "http://FRAUD/api/v1/fraud-check/{customerId}",
                FraudCheckResponse.class,
                customer.getId()
        );

        if (fraudCheckResponse.isFraudster()) {
            throw new IllegalStateException("Fraudster");
        }

        // Send notification via RabbitMQ
        NotificationRequest notificationRequest = new NotificationRequest(
                customer.getId(),
                customer.getEmail(),
                String.format("Hi %s, welcome to Amigoscode...",
                        customer.getFirstName())
        );

        System.out.println("Publishing notification to Kafka...");

        kafkaMessageProducer.publish(
                notificationRequest,
                "myTopic"
        );


        System.out.println("Notification published successfully!");
    }
}






//package com.amigos.customer;
//
//import com.amigos.clients.notification.NotificationRequest;
//import com.amigos.customer.config.KafkaProducerConfig;
//import com.amigos.customer.config.MessageController;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
//
//
//@Service
//public record CustomerService(
//        CustomerRepo repo,
//        RestTemplate restTemplate,
//        RabbitMQMessageProducer rabbitMQMessageProducer
//) {
//
//    public void registerCustomer(CustomerRegistrationRequest request) {
//        Customer customer = Customer.builder()
//                .firstName(request.firstName())
//                .lastName(request.lastName())
//                .email(request.email())
//                .build();
//        repo.saveAndFlush(customer);
//
//        // Check if customer is fraudster
//        FraudCheckResponse fraudCheckResponse = restTemplate.getForObject(
//                "http://FRAUD/api/v1/fraud-check/{customerId}",
//                FraudCheckResponse.class,
//                customer.getId()
//        );
//
//        if (fraudCheckResponse.isFraudster()) {
//            throw new IllegalStateException("Fraudster");
//        }
//
//        // Send notification via RabbitMQ
//        NotificationRequest notificationRequest = new NotificationRequest(
//                customer.getId(),
//                customer.getEmail(),
//                String.format("Hi %s, welcome to Amigoscode...",
//                        customer.getFirstName())
//        );
//
//        System.out.println("✉️ Publishing notification to RabbitMQ...");
//        //for RabbitMQ
//        rabbitMQMessageProducer.publish(
//                notificationRequest,
//                "internal.exchange",
//                "internal.notification.routing-key"
//        );
//
//
//        System.out.println("Notification published successfully!");
//    }
//}