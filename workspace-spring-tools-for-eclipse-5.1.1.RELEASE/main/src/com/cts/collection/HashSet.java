package com.cts.collection;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class HashSet {

	public static void main(String[] args) {
//		Set<String> set = new java.util.HashSet<String>();
//		set.add("vino");
//		set.add(null);
//		set.add(null);
//		set.add("vino");
//		set.add("Tharun");
//		set.add("vimal");
//		System.out.println(set);
		
//		Set<String> set = new java.util.LinkedHashSet<>();
//		set.add("vino");
//		set.add(null);
//		set.add(null);
//		set.add("vino");
//		set.add("Tharun");
//		set.add("vimal");
//		System.out.println(set);
		
//		Set<String> set = new TreeSet<String>();
//		set.add("vino");
//		set.add(null);
//		set.add(null);
//		set.add("vino");
//		set.add("Tharun");
//		set.add("vimal");
//		System.out.println(set);
		
		List<Employee> empset = new ArrayList<Employee>();
		
		empset.add(new Employee(1,"Anu","Chn",LocalDate.parse("2009-10-10")));
		empset.add(new Employee(2,"Arjun","Chn",LocalDate.parse("2010-11-11")));
		empset.add(new Employee(3,"Arun","Chn",LocalDate.parse("2009-10-10")));
		
		for(Employee e : empset) {
			System.out.println(e);
		}
		
		Collections.sort(empset, new SortById());
		
		for(Employee e : empset) {
			System.out.println(e);
		}

	}

}
