package com.cts.oops.inheritance;

import java.time.LocalDate;

public class Manager extends Employee {
	private String managaerId;
	private String department;
	
	

	public Manager(Integer empId, String empName, String location, LocalDate dob, String managaerId,
			String department) {
		super(empId, empName, location, dob);
		this.managaerId = managaerId;
		this.department = department;
	}
	
	public void displayDetails() {
		System.out.println("Manager Details");
		super.dispalyDetails();
	}
	
	


	@Override
	public String toString() {
		return "Manager [managaerId=" + managaerId + ", department=" + department + ", getEmpId()=" + getEmpId()
				+ ", getEmpName()=" + getEmpName() + ", getLocation()=" + getLocation() + ", getDob()=" + getDob()
				+ ", toString()=" + super.toString() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ "]";
	}

	public static void main(String[] args) {
		
		Manager manager = new Manager(001,"Himanshu","Chennai",LocalDate.parse("2000-10-10"),"M001","sales");
		System.out.println(manager);
		manager.displayDetails();
		

	}

}
