package com.example.inventoryservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class OrderEvent {
	
	private String orderId;
    private String product;
    private double amount;
    
    public OrderEvent() {
    	
    }
    
    
	public OrderEvent(String orderId, String product, double amount) {
		super();
		this.orderId = orderId;
		this.product = product;
		this.amount = amount;
	}


	@Override
	public String toString() {
		return "OrderEvent [orderId=" + orderId + ", product=" + product + ", amount=" + amount + "]";
	}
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

