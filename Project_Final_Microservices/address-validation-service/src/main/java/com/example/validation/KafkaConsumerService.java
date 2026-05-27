package com.example.validation;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

/**
 * Kafka consumer service for processing address validation events.
 */
@Service
public class KafkaConsumerService {

    private final KafkaProducerService producer;

    public KafkaConsumerService(KafkaProducerService producer) {
        this.producer = producer;
    }

    /**
     * Consumes address events, performs validation, and sends response.
     */
    @KafkaListener(topics = "address-topic", groupId = "address-group")
    public void consume(AddressEvent event) {

        // Log received message
        System.out.println("Received address: " + event.getCity());

        // Simple validation logic

boolean isValid =
            event != null &&
            event.getRequestId() != null &&

            // ✅ City validation
            event.getCity() != null && !event.getCity().isBlank() &&
            event.getCity().length() >= 3 ;


        // Prepare validation response
        ValidationResponse response = new ValidationResponse();
        response.setRequestId(event.getRequestId());
        response.setValid(isValid);

        // Send validation result back
        producer.sendValidation(response);
    }
}