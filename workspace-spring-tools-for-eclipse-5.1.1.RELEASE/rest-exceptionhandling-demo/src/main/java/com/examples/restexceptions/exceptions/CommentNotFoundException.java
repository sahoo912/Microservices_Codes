package com.examples.restexceptions.exceptions;

public class CommentNotFoundException extends RuntimeException{
	
	public CommentNotFoundException(int cid) {
		super("Comments with given "+cid+" is not found");
	}
 
}