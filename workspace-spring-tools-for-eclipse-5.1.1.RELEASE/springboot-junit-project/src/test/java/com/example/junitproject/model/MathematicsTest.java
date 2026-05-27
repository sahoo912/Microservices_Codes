package com.example.junitproject.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledOnOs;
import org.junit.jupiter.api.condition.OS;

import com.example.junitproject.model.Mathematics;

class MathematicsTest {
	
	Mathematics maths;
	

	
	@BeforeEach
	public void createMathObject() {
		maths = new Mathematics();
	}
	
	@AfterEach
	public void disposeMathObject() {
		maths=null;
	}
 
	@Test
	void testWhenBothArePositives() {
		assertEquals(0,maths.add(10,10));
	}
	
	@Test
	void testExceptionIsRaised() {
		ArithmeticException exception =
				assertThrows(ArithmeticException.class, () -> {
					maths.div(16,0);
				});
			assertEquals("/ by zero", exception.getMessage());
	}
	
	
	
	@Test
	void testWhenNumeratorAndDenominatorArePositives() {
		assertEquals(4,maths.div(16,4));
	}
	

	@Test
    @EnabledOnOs(OS.MAC)
    void onlyOnMacOs() {
        System.out.println("This will only execute on Mac");
    }

	

}
