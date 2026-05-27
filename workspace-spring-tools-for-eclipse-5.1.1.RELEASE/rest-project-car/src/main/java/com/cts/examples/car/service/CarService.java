package com.cts.examples.car.service;



import com.cts.examples.car.dto.CarRequestDto;
import com.cts.examples.car.model.Car;

import java.util.List;

public interface CarService {

    Car saveCar(CarRequestDto dto);

    List<Car> getAllCars();

    Car getCarById(Long id);

    List<Car> getByBrand(String brand);

    void deactivateCar(Long id);
}
