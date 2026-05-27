package springjdbcproject.dao;

import java.util.List;
import springjdbcproject.model.Employee;

public interface EmployeeDao {

    List<Employee> displayEmployees();

    boolean addEmployee(Employee employee);

    boolean deleteEmployee(int empid);
}