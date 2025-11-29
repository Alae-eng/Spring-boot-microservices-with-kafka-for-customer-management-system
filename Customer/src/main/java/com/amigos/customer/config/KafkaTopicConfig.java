package com.amigos.customer.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

/**
 * @author pc
 **/
@Configuration
public class KafkaTopicConfig {
    public NewTopic myTopic(){
        return TopicBuilder.name("mytopic").build();
    }
}
