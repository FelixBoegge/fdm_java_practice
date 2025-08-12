package com.fdmgroup.springRESTapiexercise.exception;

public class UserAlreadyExistsException extends RuntimeException {

	private static final long serialVersionUID = 7311467363260975992L;

	public UserAlreadyExistsException(String message) {
		super(message);
	}
	
}
