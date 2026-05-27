package com.example.customer.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Kafka topic configuration.
 */
@Configuration
public class KafkaTopicConfig {

    /**
     * Topic for sending address data.
     */
    @Bean
    public NewTopic addressTopic() {
        return new NewTopic("address-topic", 1, (short) 1);
    }

    /**
     * Topic for receiving validation result.
     */
    @Bean
    public NewTopic isValidTopic() {
        return new NewTopic("is_valid-topic", 1, (short) 1);
    }

    /**
     * Topic for audit logging.
     */
    @Bean
    public NewTopic roleActionTopic() {
        return new NewTopic("role-action-topic", 1, (short) 1);
    }
}

