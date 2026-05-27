package com.cts.main;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) throws CloneNotSupportedException {
		System.out.println("java Learnig");
		//system is a class form default package and out is object for system and print ln is a metod
		Scanner sc = new Scanner(System.in);
		String ip = sc.nextLine();
		
		String[] iparr = ip.split(",");
		Seat st1 = new Seat(iparr);
		
		String ip1 = sc.nextLine();
		String[] ip1arr = ip1.split(",");
		Seat st2 = new Seat(ip1arr);
		
		System.out.println(st1);
		System.out.println(st2);
		
		System.out.println(st1.equals(st2));
//		Employee emp = new Employee(001, "Somu", "Chennai");
//		Employee emp2 = new Employee(001, "Somu", "Chennai");
//		System.out.println(emp);
//		
//		System.out.println(emp.hashCode());
//		System.out.println(emp2.hashCode());
//		
//		System.out.println(emp.equals(emp2));
//		
//		Employee emp3 = (Employee) emp.clone();
//		System.out.println(emp3);
	}

}
