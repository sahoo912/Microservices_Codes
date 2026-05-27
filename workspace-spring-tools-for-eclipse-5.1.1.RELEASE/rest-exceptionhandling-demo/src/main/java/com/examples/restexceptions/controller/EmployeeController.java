package com.examples.restexceptions.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 
import com.examples.restexceptions.dao.EmployeeRepository;
import com.examples.restexceptions.model.Employee;
 
import jakarta.validation.Valid;
 
@RestController
@RequestMapping("/employees")
public class EmployeeController {
 
    private final EmployeeRepository repository;
 
    public EmployeeController(EmployeeRepository repository) {
        this.repository = repository;
    }
 
    @PostMapping
    public Employee createEmployee(@Valid @RequestBody Employee employee) {
        return repository.save(employee);
    }
 
    @GetMapping
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }
}