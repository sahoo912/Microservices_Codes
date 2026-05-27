package com.cts.exception;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		try {
			int a = 10;
			int b = 0;
			int c = a/b;
		}
		catch(ArithmeticException e){
			System.out.println("please eneter b value greater than zero");
			
		}
		finally {
			System.out.println("Finlly block");
		}
		System.out.println("Appln running");//unchecked therefore it's run time exception
		
		//null pointer exception
		
//		String s = null;
//		System.out.println(s.length());
//		
//		int[] arr = new int[2];
//		System.out.println(arr[4]);
		
//		Scanner sc = new Scanner(System.in);
//		int age = sc.nextInt();//input mismatch
		
		//Number format exception
		
//		String ab = "Himanshu";
//		int a = Integer.parseInt(ab);
		
	}
	
	
	
	

}
