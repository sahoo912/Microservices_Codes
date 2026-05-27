package com.cts.service;

import java.util.List;

import com.cts.entity.Employee;

public interface EmployeeService {
	Employee registerEmployee(Employee employee);
	
	List<Employee> getAllEmployees();
	
	Employee getEmployeeById(Integer id);
	
	void deleteEmployee(Integer id);
	
	Employee updateEmployee(Integer id, Employee employee);
	
	

}
