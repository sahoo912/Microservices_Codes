package com.cts.examples.car.controller;

import com.cts.examples.car.dto.CarRequestDto;
import com.cts.examples.car.model.Car;
import com.cts.examples.car.service.CarService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @PostMapping
    public Car createCar(@Valid @RequestBody CarRequestDto dto) {
        return carService.saveCar(dto);
    }

    @GetMapping
    public List<Car> getAllCars() {
        return carService.getAllCars();
    }

    @GetMapping("/{id}")
    public Car getCar(@PathVariable Long id) {
        return carService.getCarById(id);
    }

    @GetMapping("/brand/{brand}")
    public List<Car> getByBrand(@PathVariable String brand) {
        return carService.getByBrand(brand);
    }

    @PutMapping("/deactivate/{id}")
    public String deactivate(@PathVariable Long id) {
        carService.deactivateCar(id);
        return "Car deactivated";
    }
}
