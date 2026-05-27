package com.cts.java8;
@FunctionalInterface
interface Academy {
	void getTraining();
	
	static void test() {
		System.out.println("Static method");
	}
	
	static void getInfo() {
		System.out.println("Default Method");
	}
	
}
