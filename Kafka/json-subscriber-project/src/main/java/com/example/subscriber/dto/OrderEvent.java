package com.example.subscriber.dto;

public class OrderEvent {

    private String orderId;
    private String product;
    private double amount;

    // ✅ REQUIRED
    public OrderEvent() {
    }

    // ✅ FIXED constructor (include all fields)
    public OrderEvent(String orderId, String product, double amount) {
        this.orderId = orderId;
        this.product = product;
        this.amount = amount;
    }

    // ✅ getters and setters

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}