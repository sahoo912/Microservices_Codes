package com.example.bikeproject.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "bike")
public class Bike {
	@Id
	String bikeid;
	String make;
	String model;
	
	public Bike() {
		
	}
	public Bike(String bikeid, String make, String model) {
		super();
		this.bikeid = bikeid;
		this.make = make;
		this.model = model;
	}
	public String getBikeid() {
		return bikeid;
	}
	public void setBikeid(String bikeid) {
		this.bikeid = bikeid;
	}
	
	public String getMake() {
		return make;
	}
	public void setMake(String make) {
		this.make = make;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	
	@Override
	public String toString() {
		return "Bike [bikeid=" + bikeid + ", make=" + make + ", model=" + model + "]";
	}
	

}
