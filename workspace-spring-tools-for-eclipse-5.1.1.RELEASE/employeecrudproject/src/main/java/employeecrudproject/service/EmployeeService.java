package employeecrudproject.service;

import java.util.List;

import employeecrudproject.model.Employee;
 
public interface EmployeeService {
	
	public List<Employee> displayEmployees();
	public boolean addEmployee(Employee employee);
	public boolean deleteEmployee(int empid);
	public boolean findEmployee(int empid);
	public boolean updateEmployee(int empid);
 
}