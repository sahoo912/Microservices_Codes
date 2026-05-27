package com.cts.collection;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

public class EmployeeList {

	public static void main(String[] args) {
		List<Employee> emp = new ArrayList();
		List<Integer> age = new ArrayList<>();
		emp.add(new Employee(1,"Anu","Chn",LocalDate.parse("2009-10-10")));
		emp.add(new Employee(2,"Arjun","Chn",LocalDate.parse("2010-11-11")));
		emp.add(new Employee(3,"Arun","Chn",LocalDate.parse("2009-10-10")));
		
		
		for(Employee e:emp) {
			Period p = Period.between(e.getDob() , LocalDate.now());
			int a = p.getYears();
			age.add(a);
		}
		
		for(Integer i : age) {
			System.out.println(i);
		}

	}

}
