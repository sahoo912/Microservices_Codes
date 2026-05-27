package com.cts.java8;

import java.sql.Date;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {

	public static void main(String[] args) {
		
		//to form ArrayList 2nd form
		List<Integer> asList = Arrays.asList(12,33,55,56,21,12,10,98);
		
		//Converting Stream API to perform filtering Operation
		System.out.println(asList.stream().filter(i -> i%2==0).collect(Collectors.toList()));
		
		List<Integer> eveNum = asList.stream().filter(i -> i%2==0).collect(Collectors.toList());
		
		System.out.println(eveNum);
		
		//iterating for each
		asList.stream().filter(i -> i%2 == 0).forEach(i->System.out.println());
		
		//method references
		
		System.out.println("Using method refrences : ");
		asList.stream().filter(i -> i%2 == 0).forEach(System.out::println);
		
		//making each number square of itself
		
		//MAP
		System.out.println("Making square of each element");
		System.out.println(asList.stream().map(i->i*i).collect(Collectors.toList()));
		
		
		//for distinct number
		System.out.println("Distinct elements using stream");
		System.out.println(asList.stream().distinct().collect(Collectors.toList()));
		
		//Sorting
		System.out.println("Sorting elements in ascending order: ");
		System.out.println(asList.stream().sorted().collect(Collectors.toList()));
		System.out.println("Sorting elements in descending order: ");
		System.out.println(asList.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList()));
		
		
		//Counting
		System.out.println("Counting no of elements in list: ");
		System.out.println(asList.stream().count());
		
		LocalDate date = LocalDate.now();
		System.out.println(date);
		//To change format
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String formattedDate = formatter.format(date);
		System.out.println(formattedDate);
		
		DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("EEEE MM yyyy");//to get full day name if only short form for eg Tue then "EEE"
		String formattedDate2 = formatter2.format(date);
		System.out.println(formattedDate2);
		
	}

}
