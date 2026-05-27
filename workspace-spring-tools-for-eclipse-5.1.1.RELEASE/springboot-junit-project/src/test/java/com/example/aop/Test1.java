package com.example.aop;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.ClassOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

//@TestMethodOrder(value = OrderAnnotation.class)
class TestClass1 {
 
	@Test
	@Tag("smoke")
	@Order(1)
	void test1() {
		
		System.out.println("inside the test1 - TestClass1");
		
	}
	
	@Test
	@Tag("sanity")
	@Order(3)
	void test2() {
		System.out.println("inside the test2 - TestClass1" );
	}
	
	@Test
	@Tag("health")
	@Order(2)
	void test3() {
		System.out.println("inside the test3 -  TestClass1");
	}
	
	@RepeatedTest(5)
	void repeatedTest() {
		System.out.println("inside the repatead test..!");
	}
	
	
	@ParameterizedTest
	@ValueSource(strings = { "racecar", "radar", "able was I ere I saw elba" })
	void palindromes(String candidate) {
		assertTrue(candidate.length()>=5);
	}
	
	
	@Timeout(3)
	@Test
	void setUp() {
		// fails if execution time exceeds 5 seconds
		System.out.println("The metho is passed..!");
		try {
			Thread.sleep(4000);
		}
		catch(Exception e) {
			
		}
	}
 
}