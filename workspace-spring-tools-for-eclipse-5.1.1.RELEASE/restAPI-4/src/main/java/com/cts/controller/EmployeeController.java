package com.cts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cts.entity.Employee;
import com.cts.service.EmployeeService;

import ch.qos.logback.core.pattern.util.RegularEscapeUtil;

@RestController
public class EmployeeController {
	@Autowired
	private EmployeeService employeeService;
	
	
	@PostMapping("/saveEmployee")
	public ResponseEntity<Employee> saveEmployee(@RequestBody Employee emp){
		
		Employee empl = employeeService.registerEmployee(emp);
		return new ResponseEntity<>(empl,HttpStatus.ACCEPTED);
		
	}
	
//	@GetMapping("/getEmployee/{id}")
//	public ResponseEntity<Employee> getEmployee(@PathVariable Integer id){
//		Employee employee = employeeService.getEmployeeById(id);
//		return new ResponseEntity<Employee>(employee,HttpStatus.OK);
//	}
	
	@GetMapping("/getEmployee")
	public ResponseEntity<Employee> getEmployee(@RequestParam Integer id){
		Employee employee = employeeService.getEmployeeById(id);
		return new ResponseEntity<Employee>(employee,HttpStatus.OK);
	}
	
	
	
	@GetMapping("/getAllEmployees")
	public ResponseEntity<List<Employee>> getAllEmployees(){
		List<Employee> employeeList = employeeService.getAllEmployees();
		return new ResponseEntity<List<Employee>>(employeeList,HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteEmployee/{id}")
	
	public ResponseEntity<String> deleteEmployee(@PathVariable Integer id){
		employeeService.deleteEmployee(id);
		return new ResponseEntity<String> ("Employee deleted "+id, HttpStatus.OK);
	}
	
	@PutMapping("/updateEmployee/{id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable Integer id, @RequestBody Employee emp){
		Employee updateEmployee = employeeService.updateEmployee(id, emp);
		return new ResponseEntity<Employee>(updateEmployee,HttpStatus.OK);
	}
	
	public String putMethodName(@PathVariable String id, @RequestBody String entity) {
		
		return entity;
	}
}

