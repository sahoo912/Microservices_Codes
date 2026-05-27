package com.example.subscriber.dto;

public class OrderEvent {

    private String orderId;
    private String name;
    private double price;

    // ✅ REQUIRED
    public OrderEvent() {
    }

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "OrderEvent [orderId=" + orderId + ", name=" + name + ", price=" + price + "]";
	}

	public OrderEvent(String orderId, String name, double price) {
		super();
		this.orderId = orderId;
		this.name = name;
		this.price = price;
	}

    
}