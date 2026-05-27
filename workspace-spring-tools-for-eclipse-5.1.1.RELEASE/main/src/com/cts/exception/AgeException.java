package com.cts.exception;

public class AgeException extends Exception {//creating user defined checked exception

	public AgeException(String msg) {
		super(msg);//will call super class i.e exception one parameter exception
	}

}
