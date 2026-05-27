package com.example.audit.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.audit.entity.Audit;
import com.example.audit.repository.AuditRepository;

@RestController
@RequestMapping("/audit")
public class AuditController {

    private final AuditRepository auditRepository;

    public AuditController(AuditRepository auditRepository) {
        this.auditRepository = auditRepository;
    }

    // ✅ ADMIN: see all logs
    @GetMapping("/all")
    public List<Audit> getAllLogs() {
        return auditRepository.findAll();
    }

    // ✅ USER: see logs by customerId
    @GetMapping("/{customerId}")
    public List<Audit> getByCustomer(@PathVariable Long customerId) {
        return auditRepository.findAll()
                .stream()
                .filter(a -> a.getCustomerId().equals(customerId))
                .toList();
    }
}
