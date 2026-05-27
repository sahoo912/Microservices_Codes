package com.example.customer.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.util.backoff.FixedBackOff;



/**
 * Configuration for Kafka retry and dead-letter handling.
 */

@Configuration
public class KafkaRetryConfig {
	
	

/**
     * Configures retry mechanism and sends failed messages to DLQ.
     */

    @Bean
    public DefaultErrorHandler errorHandler(KafkaTemplate<String, Object> template) {

        // Send failed messages to DLQ
        DeadLetterPublishingRecoverer recoverer =
                new DeadLetterPublishingRecoverer(template);

        // Retry 3 times with 3 sec gap
        FixedBackOff backOff = new FixedBackOff(3000L, 3);

        return new DefaultErrorHandler(recoverer, backOff);
    }
}
