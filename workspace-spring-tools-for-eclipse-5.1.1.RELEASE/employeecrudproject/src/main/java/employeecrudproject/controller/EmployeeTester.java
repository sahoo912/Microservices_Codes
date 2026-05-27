package employeecrudproject.controller;

import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
 
import employeecrudproject.configs.EmployeeConfigs;
import employeecrudproject.model.Employee;
import employeecrudproject.service.EmployeeService;
import employeecrudproject.service.EmployeeServiceImpl;
 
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
			System.out.println("Employee record not delted..!");
			*/
		
		System.out.println("Enter empid 1");
		int empid1 = sc.nextInt();
		
		System.out.println("Enter empid 2");
		int empid2 = sc.nextInt();
		
//		System.out.println("Enter age");
//		int age = sc.nextInt();
//		
//		System.out.println("Enter name");
//		String name = sc.next();
//		
//		System.out.println("Enter locatoin");
//		String location = sc.next();
		
		
		
		//Employee emp = new Employee(empid,age,name,location);
		boolean result = service.findEmployee(empid1);
		
		if(result) {
			System.out.println("The employee record is found...");
		}
		else {
			System.out.println("The employee record is not found...");
		}
		
		boolean res1 = service.updateEmployee(empid2);
		
		if(res1) {
			System.out.println("The Employee got updated...");
		}
		else {
			System.out.println("Sorry couldn't update...");
		}
		
		
		
		service.displayEmployees().forEach(System.out::println);
	}
 
}
