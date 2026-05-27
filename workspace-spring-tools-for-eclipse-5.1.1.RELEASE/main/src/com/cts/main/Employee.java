package com.cts.main;

import java.util.Objects;

public class Employee implements Cloneable{
	private Integer empId;
	private String empName;
	private String location;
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
	public Employee(Integer empId, String empName, String location) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.location = location;
	}
//	
//	Employee(){
//		System.out.println("Understanding");
//	}
	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", location=" + location + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(empId, empName, location);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return Objects.equals(empId, other.empId) && Objects.equals(empName, other.empName)
				&& Objects.equals(location, other.location);
	}
	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}
	
	
	
	
	
	
	
	

}
