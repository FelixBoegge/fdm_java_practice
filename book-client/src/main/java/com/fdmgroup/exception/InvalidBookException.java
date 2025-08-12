package com.fdmgroup.exception;

import java.util.Arrays;
import java.util.List;

public class InvalidBookException extends RuntimeException {

	private static final long serialVersionUID = -8218292922141311088L;
	private final List<String> errorMessages;
	
	public InvalidBookException(String csvErrorMessages) {
		super("invalid book");
		this.errorMessages = Arrays.asList(csvErrorMessages.split(","));
	}

	public List<String> getErrorMessages() {
		return errorMessages;
	}

}
