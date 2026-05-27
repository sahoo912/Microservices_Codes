package com.cts.examples.car.dao;

import com.cts.examples.car.model.Car;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {

    // Derived Query
    List<Car> findByBrand(String brand);

    // JPQL Query
    @Query("SELECT c FROM Car c WHERE c.price > :price AND c.active = true")
    List<Car> findExpensiveActiveCars(Double price);

    // Modifying Query (UPDATE)
    @Modifying
    @Transactional
    @Query("UPDATE Car c SET c.active = false WHERE c.id = :id")
    int deactivateCar(Long id);

    // Native Query
    @Query(value = "SELECT * FROM car WHERE YEAR(manufacture_date) < :year", nativeQuery = true)
    List<Car> findCarsManufacturedBefore(int year);
}