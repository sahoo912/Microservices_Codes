package com.example.customer.kafka;


import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

/**
 * Kafka Producer Service for sending messages to topics.
 */
@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    /**
     * Sends address data for validation.
     */
    public void sendAddressEvent(AddressEvent event) {
        kafkaTemplate.send("address-topic", event);
    }

    /**
     * Sends audit event.
     */
    public void sendAuditEvent(AuditEvent event) {
        kafkaTemplate.send("role-action-topic", event);
    }
}
