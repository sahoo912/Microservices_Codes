package com.cts.exception;

public class AgeValidationMain {

	public static void main(String[] args)  {
		try {
			AgeValidation.ageCheck(17);
		}
		catch(AgeException e){
			System.out.println("Exception Caught "+ e.getMessage());
		}
		

	}

}
