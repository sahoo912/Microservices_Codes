package com.example.validation;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

/**
 * Kafka producer service for sending validation responses.
 */

@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, ValidationResponse> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, ValidationResponse> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    /**
        * Sends validation result to Kafka topic.
        */


    public void sendValidation(ValidationResponse response) {
        kafkaTemplate.send("is_valid-topic", response);
        System.out.println("Validation sent ✅");
    }
}