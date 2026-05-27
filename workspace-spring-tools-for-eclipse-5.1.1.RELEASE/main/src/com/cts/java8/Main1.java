package com.cts.java8;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main1 {

    public static void main(String[] args) {

        Employee emp = new Employee(23, "Himanshu", "Chennai", LocalDate.parse("2005-07-08"));
        Employee emp1 = new Employee(54, "Sai", "Chennai", LocalDate.parse("2004-07-08"));
        Employee emp2 = new Employee(63, "Kundu", "Chennai", LocalDate.parse("2003-07-08"));

        
        List<Integer> numbers = Arrays.asList(emp.getEmpId(), emp1.getEmpId(), emp2.getEmpId());

        // Filtering even numbers
        List<Integer> evenNumbers = numbers.stream()
                .filter(i -> i % 2 == 0)
                .collect(Collectors.toList());

        System.out.println("Even Numbers: " + evenNumbers);

        // Iterating using forEach
        evenNumbers.forEach(i -> System.out.println(i));

        // Method reference
        System.out.println("Using method references:");
        evenNumbers.forEach(System.out::println);

        // Square of each number
        System.out.println("Square of each number:");
        System.out.println(
                numbers.stream()
                        .map(i -> i * i)
                        .collect(Collectors.toList())
        );

        // Distinct elements
        System.out.println("Distinct elements:");
        System.out.println(
                numbers.stream()
                        .distinct()
                        .collect(Collectors.toList())
        );

        // Sorting
        System.out.println("Ascending order:");
        System.out.println(
                numbers.stream()
                        .sorted()
                        .collect(Collectors.toList())
        );

        System.out.println("Descending order:");
        System.out.println(
                numbers.stream()
                        .sorted(Comparator.reverseOrder())
                        .collect(Collectors.toList())
        );

        // Counting
        System.out.println("Count:");
        System.out.println(numbers.stream().count());

        // Date handling
        LocalDate date = LocalDate.now();
        System.out.println(date);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println(formatter.format(date));

        DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("EEEE MM yyyy");
        System.out.println(formatter2.format(date));
    }
}