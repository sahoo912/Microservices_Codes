package employeecrudproject.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import employeecrudproject.model.Employee;

@Repository
public class EmployeeDaoImpl implements EmployeeDao {

	@Override
	public List<Employee> displayEmployees() {
		List<Employee> employees = new ArrayList<>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			// 2. establish the connection
			String url = "jdbc:mysql://localhost:3306/db1";
			String username = "root";
			String password = "110572@Hs";
			Connection con = DriverManager.getConnection(url, username, password);

			// 3. create the statement object
			Statement st = con.createStatement();

			// 4. write the query and execute the query
			String sql = "select * from employee";
			ResultSet rs = st.executeQuery(sql);

			// 5. fetch the result and process it

			while (rs.next()) {
				Employee emp = new Employee(rs.getInt(1), rs.getInt(2), rs.getString(3), rs.getString(4));
				employees.add(emp);
			}

			// 6. close the connections
			rs.close();
			st.close();
			con.close();
		} catch (Exception e) {

		}
		return employees;
	}

	@Override
	public boolean addEmployee(Employee employee) {
		boolean flag = false;
		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			// 2. establish the connection
			String url = "jdbc:mysql://localhost:3306/db1";
			String username = "root";
			String password = "110572@Hs";
			Connection con = DriverManager.getConnection(url, username, password);

			// 3. create the prepared statement object
			String sql = "insert into employee values (?,?,?,?)";
			PreparedStatement pst = con.prepareStatement(sql);

			// 4. execute the query
			pst.setInt(1, employee.getEmp_id());
			pst.setInt(2, employee.getAge());
			pst.setString(3, employee.getEmp_name());
			pst.setString(4, employee.getLocation());

			int k = pst.executeUpdate();

			if (k >= 1)
				flag = true;

			// 6. close the connections

			pst.close();
			con.close();

		} catch (Exception e) {

		}
		return flag;
	}

	@Override
	public boolean deleteEmployee(int empid) {
		boolean flag = false;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			// 2. establish the connection
			String url = "jdbc:mysql://localhost:3306/db1";
			String username = "root";
			String password = "110572@Hs";
			Connection con = DriverManager.getConnection(url, username, password);

			// 3. create the prepared statement object
			String sql = "delete from employee where emp_id=?";
			PreparedStatement pst = con.prepareStatement(sql);

			// 4. execute the query
			pst.setInt(1, empid);

			int k = pst.executeUpdate();

			if (k >= 1)
				flag = true;

			// 6. close the connections

			pst.close();
			con.close();

		} catch (Exception e) {

		}

		return flag;
	}

	@Override
	public boolean findEmployee(int empid) {
		boolean flag = false;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			// 2. establish the connection
			String url = "jdbc:mysql://localhost:3306/db1";
			String username = "root";
			String password = "110572@Hs";
			Connection con = DriverManager.getConnection(url, username, password);

			String sql = "select * from employee where emp_id = ?";
			PreparedStatement pst = con.prepareStatement(sql);

			pst.setInt(1, empid);

			ResultSet rs = pst.executeQuery();

			if (rs.next()) {
				flag = true;
			}

			rs.close();
			pst.close();
			con.close();

		} catch (Exception e) {

		}
		return flag;
	}

	@Override
	public boolean updateEmployee(int empid) {
		boolean flag = false;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			// 2. establish the connection
			String url = "jdbc:mysql://localhost:3306/db1";
			String username = "root";
			String password = "110572@Hs";
			Connection con = DriverManager.getConnection(url, username, password);

			String sql = "UPDATE employee SET age = 30, location = 'Chennai' WHERE emp_id = ?";
			PreparedStatement pst = con.prepareStatement(sql);

			pst.setInt(1, empid);

			int k = pst.executeUpdate();

			if (k >= 1) {
				flag = true;
			}

		}

		catch (Exception e) {

		}
		return flag;
	}

}
