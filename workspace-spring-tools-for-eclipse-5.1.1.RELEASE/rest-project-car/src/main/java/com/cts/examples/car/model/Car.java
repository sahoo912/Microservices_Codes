package com.cts.examples.car.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "car")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Car name cannot be empty")
    private String name;

    @NotBlank(message = "Brand cannot be empty")
    private String brand;

    @NotNull(message = "Price is mandatory")
    @Positive(message = "Price must be positive")
    private Double price;

    @NotNull(message = "Manufacture date is required")
    private LocalDate manufactureDate;

    @Column(name = "is_active")
    private Boolean active;

	public Car(Long id, @NotBlank(message = "Car name cannot be empty") String name,
			@NotBlank(message = "Brand cannot be empty") String brand,
			@NotNull(message = "Price is mandatory") @Positive(message = "Price must be positive") Double price,
			@NotNull(message = "Manufacture date is required") LocalDate manufactureDate, Boolean active) {
		super();
		this.id = id;
		this.name = name;
		this.brand = brand;
		this.price = price;
		this.manufactureDate = manufactureDate;
		this.active = active;
	}

	public Car() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public LocalDate getManufactureDate() {
		return manufactureDate;
	}

	public void setManufactureDate(LocalDate manufactureDate) {
		this.manufactureDate = manufactureDate;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

   
    
    
}
