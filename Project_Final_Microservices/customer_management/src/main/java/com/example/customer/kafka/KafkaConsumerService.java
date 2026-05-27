package com.example.customer.kafka;

import com.example.customer.dto.CustomerRequestDto;
import com.example.customer.entity.Customer;
import com.example.customer.repository.CustomerRepository;
import com.example.customer.service.CustomerServiceImpl;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

/**
 * Kafka Consumer for validation result.
 */
@Service
public class KafkaConsumerService {

    private final CustomerRepository customerRepository;
    private final KafkaProducerService producerService;
    private final CustomerServiceImpl customerService;

    public KafkaConsumerService(CustomerRepository customerRepository,
                                KafkaProducerService producerService,
                                CustomerServiceImpl customerService) {
        this.customerRepository = customerRepository;
        this.producerService = producerService;
        this.customerService = customerService;
    }

    @KafkaListener(topics = "is_valid-topic", groupId = "customer-group")
    public void listenValidationResult(ValidationResponse response) {

        System.out.println("Received validation: " + response.isValid());

        String requestId = response.getRequestId();
        if (response.getRequestId() == null) {
            System.out.println("Invalid message: requestId missing ❌");
            return;
        }

        CustomerRequestDto request = customerService.getPendingRequest(requestId);

        if (request == null) {
            System.out.println("No pending request found");
            return;
        }

        if (response.isValid()) {

            // ✅ Save to DB
            Customer customer = customerService.mapToEntity(request);
            Customer saved = customerRepository.save(customer);

            // ✅ Audit event
            AuditEvent audit = new AuditEvent();
            audit.setCustomerId(saved.getId());
            audit.setAction("CREATE");
            audit.setTimestamp(java.time.LocalDateTime.now().toString());
            audit.setDetails("Customer created after validation");

            producerService.sendAuditEvent(audit);

            System.out.println("Customer saved after validation ✅");
        } else {
            System.out.println("Validation failed ❌");
        }

        // ✅ Remove from pending map
        customerService.removePendingRequest(requestId);
        
    }
    
    
}