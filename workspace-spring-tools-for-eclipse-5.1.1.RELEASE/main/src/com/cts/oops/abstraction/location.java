package com.cts.oops.abstraction;

public interface location extends Training {
	void getProjectDetails();//implicitly public abstract method
	
	String ORGANIZATION_NAME = "CTS";//implicitly public static final variable
}