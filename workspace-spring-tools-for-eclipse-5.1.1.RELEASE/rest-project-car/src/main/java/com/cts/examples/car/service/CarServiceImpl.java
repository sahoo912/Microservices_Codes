package com.cts.examples.car.service;

import com.cts.examples.car.dao.CarRepository;
import com.cts.examples.car.dto.CarRequestDto;
import com.cts.examples.car.model.Car;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarServiceImpl implements CarService {

    private final CarRepository carRepository;

    public CarServiceImpl(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @Override
    public Car saveCar(CarRequestDto dto) {
        Car car = new Car();
        car.setName(dto.getName());
        car.setBrand(dto.getBrand());
        car.setPrice(dto.getPrice());
        car.setManufactureDate(dto.getManufactureDate());
        car.setActive(true);
        return carRepository.save(car);
    }

    @Override
    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    @Override
    public Car getCarById(Long id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found"));
    }

    @Override
    public List<Car> getByBrand(String brand) {
        return carRepository.findByBrand(brand);
    }

    @Override
    public void deactivateCar(Long id) {
        carRepository.deactivateCar(id);
    }
}
