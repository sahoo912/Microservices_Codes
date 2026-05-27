package com.example.streams.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
 
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderEvents {
	
	public OrderEvents() {
		
	}
	
	@Id
	String orderid;
	
	String name;
	
	double price;

	public OrderEvents(String orderid, String name, double price) {
		super();
		this.orderid = orderid;
		this.name = name;
		this.price = price;
	}

	public String getOrderid() {
		return orderid;
	}

	public void setOrderid(String orderid) {
		this.orderid = orderid;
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
		return "OrderEvents [orderid=" + orderid + ", name=" + name + ", price=" + price + "]";
	}
	
	
 
}