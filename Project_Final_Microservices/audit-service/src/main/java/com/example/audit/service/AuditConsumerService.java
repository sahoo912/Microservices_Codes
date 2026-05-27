package com.example.audit.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.audit.entity.Audit;
import com.example.audit.kafka.AuditEvent;
import com.example.audit.repository.AuditRepository;

@Service
public class AuditConsumerService {

	private final AuditRepository auditRepository;

	public AuditConsumerService(AuditRepository auditRepository) {
		this.auditRepository = auditRepository;
	}

/**
     * Listens to Kafka topic and stores audit data in database.
     */


	@KafkaListener(topics = "role-action-topic", groupId = "audit-group")
	public void consume(AuditEvent event) {

		if (event == null) {
			System.out.println("⚠️ Received null event");
			return;
		}

		System.out.println("🔥 RECEIVED EVENT: " + event);

		Audit audit = new Audit();

		audit.setCustomerId(event.getCustomerId());
		audit.setAction(event.getAction());
		audit.setTimestamp(event.getTimestamp());
		audit.setDetails(event.getDetails());

		auditRepository.save(audit);

		System.out.println("Audit stored ✅");
	}
}
