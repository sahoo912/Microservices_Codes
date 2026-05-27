package com.example.bikeproject.service;

import java.util.List;

import com.example.bikeproject.model.Bike;
 
public interface BikeService {
	public List<Bike> getAllBikes();// findAll()
	public boolean addBike(Bike bike); //save
	public List<Bike> searchBikes(String make);
	public boolean deleteBike(String bikeid); //deleteById
 
}
