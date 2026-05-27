package com.example.junitproject.model;

public class Mathematics {
	public int add(int a , int b) {
		return a+b;
	}

	public double div(int i, int j) {
		if(j==0) throw new NullPointerException();
		return i/j;
	}
}
