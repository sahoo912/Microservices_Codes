package com.cts.String;

import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) {
		String s1 = new String("Java Learning");
		String s2 = new String("Java Learning");//s1 and s2 will be stored in heap
		
		System.out.println(s1==s2);//false as both stored in new heap memory(references)
		System.out.println(s1.equals(s2));//here it will check the content unlike obj where it checks refrences as String class overwrites object class equal method
		String s3 = "java";//stored in SCP
		String s4 = "java";
		
		System.out.println(s3==s4);//as both are in scp
		
		//s1.charAt(0);
		//s1.indexOf(0);
		//System.out.println(s1.join(",", s1,s2));
		//s1.concat(s4);
		//s1.compareTo(s2);//comapre based on ASCII code
		//s1.intern();//to move from heap to SCP but not vice versa
		
		
		StringBuffer buffer = new StringBuffer(s1);
		buffer.append(s2);
		System.out.println(buffer);
		
		String s5 = "mam";
		StringBuffer sb = new StringBuffer(s5);
		System.out.println(sb.reverse().toString().equals(s5));//can't directly use .equals() threfore first convert to string
		//for splitting the strigs 
		StringTokenizer str = new StringTokenizer(s1," ");//delimeter is space
		while(str.hasMoreTokens()) {
			System.out.println(str.nextToken());
		}
		
		//i/p :welcome to java programming
		//o/p :Welcome To Java Programming

	}

}
