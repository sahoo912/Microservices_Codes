package com.example.bikeproject.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
 
import com.example.bikeproject.model.Bike;
 
public interface BikeDao extends JpaRepository<Bike,String> {
	public List<Bike> findAllByMake(String make);
}
