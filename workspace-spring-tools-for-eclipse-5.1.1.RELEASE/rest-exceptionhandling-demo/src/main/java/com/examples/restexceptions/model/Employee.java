package com.examples.restexceptions.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
 
@Entity
@Table(name = "employees")
public class Employee {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @NotBlank(message = "Employee name is required")
    @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
    private String name;
 
    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
    @Column(unique = true)
    private String email;
 
    @Min(value = 18, message = "Employee age must be at least 18")
    @Max(value = 60, message = "Employee age cannot exceed 60")
    private int age;
 
    @NotNull(message = "Salary cannot be null")
    @Positive(message = "Salary must be positive")
    private Double salary;
 
    // Getters and Setters
    public Long getId() {
        return id;
    }
 
    public String getName() {
        return name;
    }
 
    public String getEmail() {
        return email;
    }
 
    public int getAge() {
        return age;
    }
 
    public Double getSalary() {
        return salary;
    }
 
    public void setId(Long id) {
        this.id = id;
    }
 
    public void setName(String name) {
        this.name = name;
    }
 
    public void setEmail(String email) {
        this.email = email;
    }
 
    public void setAge(int age) {
        this.age = age;
    }
 
    public void setSalary(Double salary) {
        this.salary = salary;
    }
}
