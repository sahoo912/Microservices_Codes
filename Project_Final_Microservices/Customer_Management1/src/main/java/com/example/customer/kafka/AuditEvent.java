package com.example.customer.kafka;

/**
 * Event for audit logging.
 */
public class AuditEvent {

    private Long customerId;
    private String action;
    private String timestamp;
    private String details;

    public AuditEvent() {}

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
}
