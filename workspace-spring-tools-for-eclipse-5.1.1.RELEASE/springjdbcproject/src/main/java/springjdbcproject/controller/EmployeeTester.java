package springjdbcproject.controller;

import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
 
import springjdbcproject.configs.EmployeeConfigs;
import springjdbcproject.model.Employee;
import springjdbcproject.service.EmployeeService;
import springjdbcproject.service.EmployeeServiceImpl;
 
public class EmployeeTester {
	
	public static void main(String args[]) {
		AnnotationConfigApplicationContext context =
				new AnnotationConfigApplicationContext(EmployeeConfigs.class);
		
		Scanner sc = new Scanner(System.in);
		EmployeeService service = context.getBean(EmployeeServiceImpl.class);
		
		/*
		//service.displayEmployees().forEach(System.out::println);
		
		//System.out.println("Enter empid to delete");
		//int empid = sc.nextInt();
		
		boolean result = service.deleteEmployee(empid);
		if(result)
			System.out.println("Employee record deleted.!");
		else
			System.out.println("Employee record not delted..!");*/
			
		
		System.out.println("Enter empid");
		int empid = sc.nextInt();
		
		System.out.println("Enter age");
		int age = sc.nextInt();
		
		System.out.println("Enter name");
		String name = sc.next();
		
		System.out.println("Enter location");
		String location = sc.next();
		
		
		
		Employee emp = new Employee(empid,age,name,location);
		service.addEmployee(emp);
		System.out.println("Record Added..!");
		service.displayEmployees().forEach(System.out::println);
		
		/*
		System.out.println("Enter empid");
		int empid = sc.nextInt();
		
		 boolean isDeleted = service.deleteEmployee(empid);
		if(isDeleted)
			System.out.println("Employee record deleted.!");
		else
			System.out.println("Not Deleted..!");
			*/
		
		//service.displayEmployees().forEach(System.out::println);
	}
 
}
