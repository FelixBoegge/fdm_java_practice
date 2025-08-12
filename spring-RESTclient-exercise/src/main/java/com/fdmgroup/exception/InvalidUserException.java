package com.fdmgroup.exception;

import java.util.Arrays;
import java.util.List;

public class InvalidUserException extends RuntimeException {

	private static final long serialVersionUID = 7010082565071081631L;
	private final List<String> errorMessages;
	
	public InvalidUserException(String csvErrorMessages) {
		super("invalid user");
		this.errorMessages = Arrays.asList(csvErrorMessages.split("\n"));
	}

	public List<String> getErrorMessages() {
		return errorMessages;
	}

}
