package com.cts.String;

import java.util.Scanner;
import java.lang.StringBuilder;
public class practiceexercise {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String ip = sc.nextLine();
		StringBuilder res = new StringBuilder();
		String[] iparr = ip.split(" ");
		
		for(String word : iparr) {
			if(word.length()>0) {
				res.append(Character.toUpperCase(word.charAt(0)))
				.append(word.substring(1))
				.append(" ");
				
			}
		}
		
		System.out.println(res.toString().trim());
		

	}

}
