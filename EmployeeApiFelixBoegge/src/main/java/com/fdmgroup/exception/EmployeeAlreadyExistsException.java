package com.fdmgroup.exception;

public class EmployeeAlreadyExistsException extends RuntimeException {
	
	private static final long serialVersionUID = -2622948285117754814L;

	public EmployeeAlreadyExistsException(String message) {
		super(message);
	}
	
}
