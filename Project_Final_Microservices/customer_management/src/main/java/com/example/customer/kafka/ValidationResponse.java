package com.example.customer.kafka;

/**
 * Event received from Address Validation Service.
 */

public class ValidationResponse {

    private String requestId;
    private boolean valid;

    public ValidationResponse() {}

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public boolean isValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }
}