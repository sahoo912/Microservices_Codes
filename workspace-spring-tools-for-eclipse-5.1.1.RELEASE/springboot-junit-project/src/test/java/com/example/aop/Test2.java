package com.example.aop;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

 
class TestClass2 {
 
	@Test
	@Tag("sanity")
	void test1() {
		
		System.out.println("inside the test1 - TestClass2");
	}
	
	@Test
	@Tag("health")
	void test2() {
		System.out.println("inside the test2 - TestClass2" );
	}
	
	
	@Test
	@Tag("smoke")
	void test3() {
		System.out.println("inside the test3 -  TestClass2");
	}
 
}
 
 
class LoginTest {
	
 
	@BeforeAll
	public static void beforeAllMethods() {
		System.out.println("This method will be executed before all methods..!");
	}
	
	@AfterAll
	public static  void afterAllMethods() {
		System.out.println("This method will be executed after all methods..!");
	}
	
	@BeforeEach
	public void beforeEveryMethod() {
		//create  the object
		System.out.println("This method will be executed before every method..!");
	}
	
	@AfterEach
	public void afterEveryMethod() {
		// close the object
		System.out.println("This method will be executed after every method..!");
	}
 
	@Test
	void test1() {
		
		System.out.println("inside the test1");
		
	}
	
	@Test
	@DisplayName("test to check both are positives")
	void test2() {
		System.out.println("inside the test2");
	}
	
	@Test
	void test3() {
		System.out.println("inside the test3");
	}
	
	/*
	@Test
	@DisabledOnOs(WINDOWS)
	void notOnWindows() {
		// ...
	}
	*/
}
 
 