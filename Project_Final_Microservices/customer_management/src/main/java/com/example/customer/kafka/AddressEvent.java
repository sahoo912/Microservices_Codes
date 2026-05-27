package com.example.customer.kafka;

/**
 * Event for sending address data to validation service.
 */
public class AddressEvent {

    private String city;
    private String state;
    private String pin;
    private String type;
    private String requestId;

    

    public AddressEvent() {}

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getPin() { return pin; }
    public void setPin(String pin) { this.pin = pin; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }
}