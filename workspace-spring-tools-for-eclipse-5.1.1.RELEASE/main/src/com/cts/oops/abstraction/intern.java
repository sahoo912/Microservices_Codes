package com.cts.oops.abstraction;

public class intern extends Academy {

	public intern(String name) {
		super(name);
		
	}

	public static void main(String[] args) {
		Academy ad1 = new intern("Cognizant");//upcasting
		ad1.getAssessment();
		ad1.getWorkingDays();

	}

	@Override
	public void getAssessment() {
		System.out.println("Qualifier with Interim for interns");
		
	}

}
