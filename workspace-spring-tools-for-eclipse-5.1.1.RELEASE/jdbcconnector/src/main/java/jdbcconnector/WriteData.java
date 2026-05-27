package jdbcconnector;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class WriteData {

	public static void main(String[] args) throws SQLException, ClassNotFoundException {

		Scanner sc = new Scanner(System.in);

		// 1. Load the driver
		Class.forName("com.mysql.cj.jdbc.Driver");

		// 2. establish the connection
		String url = "jdbc:mysql://localhost:3306/db1";
		String username = "root";
		String password = "110572@Hs";
		Connection con = DriverManager.getConnection(url, username, password);

		// 3. create the prepared statement object
		String sql = "INSERT INTO employee (emp_id, age, emp_name) VALUES (?,?,?)";
		;
		PreparedStatement pst = con.prepareStatement(sql);

		// 4. read the values for three columns
		System.out.println("Enter emp id");
		int empid = sc.nextInt();

		System.out.println("Enter age");
		int age = sc.nextInt();

		System.out.println("Enter emp name");
		String empname = sc.next();

		// 4. execute the query
		pst.setInt(1, empid);// replace 1st ? with empid
		pst.setInt(2, age);
		pst.setString(3, empname);
		int k = pst.executeUpdate();// for eg when u execute a record in sql it shows 1 row inserted that 1 is k

		if (k >= 1)
			System.out.println("Record Inserted..!");
		else

			System.out.println("Not inserted..!");

		// 6. close the connections

		pst.close();
		con.close();

	}

}