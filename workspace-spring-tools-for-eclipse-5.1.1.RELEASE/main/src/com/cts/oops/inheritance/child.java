package com.cts.oops.inheritance;

public class child extends parent {

	public static void main(String[] args) {
		parent p = new parent();
		child c = new child();
		parent p1 = c;
		System.out.println("Storing sub-class to super-class obj");
		
		parent p2 = new child();//upcasting or runtime polymorphism or dynamic method dispatch
		parent p3 = p2;
		
		if(p2 instanceof child) {
			child c1 = (child) p2;//p2;//can't add parent into child-Downcasting *but p2 is possible
			System.out.println("Downcasted");
		}
		else {
			System.out.println("Downcast not possible");
		}
		
		
		
	}

}
