package com.example.bikeproject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.bikeproject.dao.BikeDao;
import com.example.bikeproject.model.Bike;

@Service
public class BikeServiceImpl implements BikeService {

	@Autowired
	BikeDao bikeDao;

	@Override
	public List<Bike> getAllBikes() {
		// TODO Auto-generated method stub
		return bikeDao.findAll();
	}

	@Override
	public boolean addBike(Bike bike) {
		// TODO Auto-generated method stub
		bikeDao.save(bike);
		return true;
	}

	@Override
	public List<Bike> searchBikes(String make) {
		// TODO Auto-generated method stub
		return bikeDao.findAllByMake(make);
	}

	@Override
	public boolean deleteBike(String bikeid) {
		// TODO Auto-generated method stub
		bikeDao.deleteById(bikeid);
		return true;
	}
}
