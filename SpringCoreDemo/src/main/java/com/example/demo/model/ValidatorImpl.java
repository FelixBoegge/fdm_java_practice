package com.example.demo.model;

import org.springframework.stereotype.Component;

@Component
public class ValidatorImpl implements Validator{

	@Override
	public void validate(String credentials) {
		System.out.println("Validating credentials");
	}

}
