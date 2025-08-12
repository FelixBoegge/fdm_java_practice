package com.fdmgroup.exception;

public class UserException extends RuntimeException {

	private static final long serialVersionUID = 5243471241590948879L;
	private final String statusCode;
	
	public UserException(String message, String status) {
		super(message);
		this.statusCode = status;
	}

	public String getStatusCode() {
		return statusCode;
	}

	

}
