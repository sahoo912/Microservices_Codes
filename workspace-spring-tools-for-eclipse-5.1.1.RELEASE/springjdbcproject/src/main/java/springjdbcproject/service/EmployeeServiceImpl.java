package springjdbcproject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import springjdbcproject.dao.EmployeeDao;
import springjdbcproject.model.Employee;
 
 
@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	EmployeeDao dao;
 
	@Override
	public List<Employee> displayEmployees() {
		return dao.displayEmployees();
	}
 
	@Override
	public boolean addEmployee(Employee employee) {
		return dao.addEmployee(employee);
	}
 
	@Override
	public boolean deleteEmployee(int empid) {
		return dao.deleteEmployee(empid);
	}

	@Override
	public boolean findEmployee(int empid) {
		return false;
	}

	@Override
	public boolean updateEmployee(int empid) {
		return false;
	}
 
}
