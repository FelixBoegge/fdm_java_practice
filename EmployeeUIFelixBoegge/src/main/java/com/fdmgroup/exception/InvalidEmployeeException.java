package com.fdmgroup.exception;

import java.util.Arrays;
import java.util.List;

public class InvalidEmployeeException extends RuntimeException {

	private static final long serialVersionUID = 7347974241672209530L;
	private final List<String> errorMessages;
	
	public InvalidEmployeeException(String errorMessages) {
		super("invalid employee");
		this.errorMessages = Arrays.asList(errorMessages.split("\n"));
	}

	public List<String> getErrorMessages() {
		return errorMessages;
	}
	
}
