package com.cts.oops.abstraction;

public class SiruseriLoc implements location{
	@Override
	public void getProjectDetails() {
		System.out.println("Training Loaction");
		
	}
	@Override
	public void getTrainingtrack() {
		System.out.println("Java track");
		
	}
	public static void main(String[] args) {
		location l1 = new SiruseriLoc();
		l1.getProjectDetails();
		
		System.out.println(ORGANIZATION_NAME);

	}

	

}
