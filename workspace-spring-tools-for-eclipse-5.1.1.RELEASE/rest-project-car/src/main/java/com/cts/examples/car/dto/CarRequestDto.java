package com.cts.examples.car.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class CarRequestDto {

    @NotBlank
    private String name;

    @NotBlank
    private String brand;

    @NotNull
    @Positive
    private Double price;

    @NotNull
    private LocalDate manufactureDate;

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

	public CarRequestDto(@NotBlank String name, @NotBlank String brand, @NotNull @Positive Double price,
			@NotNull LocalDate manufactureDate) {
		super();
		this.name = name;
		this.brand = brand;
		this.price = price;
		this.manufactureDate = manufactureDate;
	}

    
}