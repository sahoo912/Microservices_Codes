package com.cts.oops.abstraction;

public abstract class Academy {
	
	String name;
	
	
	public Academy(String name) {
		super();
		this.name = name;
	}

	public abstract void getAssessment();//must have abstract keyword
	
	public void getWorkingDays() {//normal method 
		System.out.println("Mon to Fri");
	}
}
