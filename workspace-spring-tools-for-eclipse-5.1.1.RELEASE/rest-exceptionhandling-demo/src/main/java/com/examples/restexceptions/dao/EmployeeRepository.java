package com.examples.restexceptions.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.examples.restexceptions.model.Employee;
 
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}