package com.fdmgroup.exception;

public class BookException extends RuntimeException {

	private static final long serialVersionUID = 7468178392616325361L;
	private final String statusCode;
	
	public BookException(String message, String status) {
		super(message);
		this.statusCode = status;
	}

	public String getStatusCode() {
		return statusCode;
	}

}
