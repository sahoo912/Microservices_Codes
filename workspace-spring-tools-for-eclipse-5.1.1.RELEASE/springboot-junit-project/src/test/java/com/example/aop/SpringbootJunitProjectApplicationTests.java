package com.example.aop;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringbootJunitProjectApplicationTests {

	@Test
	@Disabled
	void contextLoads1() {
		System.out.println("Inside method-1");
	}
	
	@Test
	void contextLoads2() {
		System.out.println("Inside method-2");
	}

}
