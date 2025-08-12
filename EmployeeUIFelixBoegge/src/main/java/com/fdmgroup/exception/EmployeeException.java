package com.fdmgroup.exception;

public class EmployeeException extends RuntimeException {

	private static final long serialVersionUID = -2173502170618575397L;
	private final String statusCode;

	public EmployeeException(String message, String status) {
		super(message);
		this.statusCode = status;
	}

	public String getStatusCode() {
		return statusCode;
	}

}
