package springjdbcproject.model;

import java.sql.ResultSet;
import java.sql.SQLException;
 
import org.springframework.jdbc.core.RowMapper;
 
public class EmployeeMapper implements RowMapper<Employee> {
 
	@Override
	public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
		// TODO Auto-generated method stub
		Employee emp = new Employee();
		emp.setEmp_id(rs.getInt(1));
		emp.setAge(rs.getInt(2));
		emp.setEmp_name(rs.getString(3));
		emp.setLocation(rs.getString(4));
		
		return emp;
	}
	
 
}