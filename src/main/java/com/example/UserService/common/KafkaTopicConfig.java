package com.example.UserService.common;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic userRegisterTopic() {
        return TopicBuilder.name("user-register-topic").partitions(3).replicas(1).build();
    }


    @Bean
    NewTopic userLoginTopic() {
        return TopicBuilder.name("payment-topic").partitions(3).replicas(1).build();
    }


}
