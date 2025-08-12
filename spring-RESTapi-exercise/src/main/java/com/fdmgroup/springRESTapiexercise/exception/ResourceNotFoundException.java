package com.fdmgroup.springRESTapiexercise.exception;

public class ResourceNotFoundException extends RuntimeException {
	
	private static final long serialVersionUID = -6870254235178196631L;

	public ResourceNotFoundException(String message) {
		super(message);
	}
	
}
