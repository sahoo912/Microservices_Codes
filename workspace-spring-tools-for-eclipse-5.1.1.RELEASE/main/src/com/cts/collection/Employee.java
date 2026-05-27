package com.cts.collection;

import java.time.LocalDate;

public class Employee implements Comparable<Employee>{
	private Integer empId;
	private String empName;
	private String location;
	private LocalDate dob;
	
	
	
	public Integer getEmpId() {
		return empId;
	}



	public void setEmpId(Integer empId) {
		this.empId = empId;
	}



	public String getEmpName() {
		return empName;
	}



	public void setEmpName(String empName) {
		this.empName = empName;
	}



	public String getLocation() {
		return location;
	}



	public void setLocation(String location) {
		this.location = location;
	}



	public LocalDate getDob() {
		return dob;
	}



	public void setDob(LocalDate dob) {
		this.dob = dob;
	}



	public Employee(Integer empId, String empName, String location, LocalDate dob) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.location = location;
		this.dob = dob;
	}
	
	public void dispalyDetails() {
		System.out.println("Employee details");
	}



	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", location=" + location + ", dob=" + dob + "]";
	}



	@Override
	public int compareTo(Employee o) {
		
		return this.empId-o.empId;
	}

}
