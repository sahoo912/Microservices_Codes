package com.example.audit.service;

import com.example.audit.entity.Audit;
import com.example.audit.kafka.AuditEvent;
import com.example.audit.repository.AuditRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuditConsumerServiceTest {

    @Mock
    private AuditRepository auditRepository;

    @InjectMocks
    private AuditConsumerService service;

    // ✅ TEST: SUCCESSFUL EVENT CONSUME
    @Test
    void testConsume_Success() {

        AuditEvent event = new AuditEvent();
        event.setCustomerId(1L);
        event.setAction("CREATE");
        event.setTimestamp("2026-05-20T12:00:00"); // ✅ FIX HERE
        event.setDetails("Customer created");

        service.consume(event);

        verify(auditRepository, times(1)).save(any(Audit.class));
    }

    // ✅ TEST: NULL EVENT
    @Test
    void testConsume_NullEvent() {

        service.consume(null);

        verify(auditRepository, never()).save(any(Audit.class));
    }
}
