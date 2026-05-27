package springjdbcproject.dao;
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
 
import springjdbcproject.model.Employee;
import springjdbcproject.model.EmployeeMapper;
 
 
@Repository
public class EmployeeDaoImpl implements EmployeeDao {
	
	@Autowired
	JdbcTemplate template;
 
	@Override
	public List<Employee> displayEmployees() {
		// TODO Auto-generated method stub
		return template.query("select * from employee", new EmployeeMapper());
		
	}
 
	@Override
	public boolean addEmployee(Employee employee) {
		// TODO Auto-generated method stub
		String sql = "insert into employee values (?,?,?,?)";
		int k= template.update(sql,employee.getEmp_id(),employee.getAge(),
				employee.getEmp_name(),
				employee.getLocation());
		if(k>=1)
		return true;
		else
			return false;
	}
 
	@Override
	public boolean deleteEmployee(int empid) {
		// TODO Auto-generated method stub
		String sql = "delete from employee where empid=?";
		int k = template.update(sql,empid);
		if(k>=1)
			return true;
			else
				return false;
	}
 
}