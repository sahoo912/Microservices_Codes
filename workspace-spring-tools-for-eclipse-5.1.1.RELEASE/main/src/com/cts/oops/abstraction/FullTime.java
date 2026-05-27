package com.cts.oops.abstraction;

public class FullTime extends Academy{

	public FullTime(String name) {
		super(name);
		
	}
	
	@Override
	public void getAssessment() {
		System.out.println("Profile Assessment with Interim");
		
	}

	public static void main(String[] args) {
		Academy ad = new FullTime("Cognizant");
		ad.getAssessment();
		ad.getWorkingDays();

	}

	
	

}
