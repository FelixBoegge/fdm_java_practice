package com.fdmgroup.exception;

public class ResourceNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 5001936534517536269L;

	public ResourceNotFoundException(String message) {
		super(message);
	}

}
