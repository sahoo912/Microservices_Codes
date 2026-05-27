package com.example.validation;


public class AddressEvent {

    private String requestId;
    private String city;

    public AddressEvent() {}

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}