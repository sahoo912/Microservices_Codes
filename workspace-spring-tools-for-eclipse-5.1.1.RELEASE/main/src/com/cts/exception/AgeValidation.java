package com.cts.exception;

public class AgeValidation  {
	public static void ageCheck(int age)throws AgeException {
		if(age<18) {	
			throw new AgeException("Not eleigible for vote");
		
		}
		else {
			System.out.println("Eligible to vote");
		}
	}
}
