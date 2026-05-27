package com.example.aop;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LoignTest {

	
	@BeforeEach
	void beforeAllMethods() {
		System.out.println("This method will be executed before all method..!");
	}
	
	@AfterEach
	void afterAllMethods() {
		System.out.println("This method will be executed after all method..!");
	}
	
	@Test
	@DisplayName("test to be checked")
	void test() {
		System.out.println("inside test 1");
	}

}
