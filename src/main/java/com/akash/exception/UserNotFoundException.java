package com.akash.exception;

public class UserNotFoundException  extends RuntimeException{

	public UserNotFoundException() {
		super("User Not Found..!");
	}
	
	public UserNotFoundException( String errorMessgae) {
		super(errorMessgae);
	}
	
	

}
