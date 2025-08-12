package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.example.demo.model.Validator;
import com.example.demo.view.View;

@Component
public class LoginController {
	
	@Autowired
	@Qualifier("consoleBasedView")
	private View view;
	
	@Autowired
	private Validator validator;
	

	
	public void handle() {
		String credentials = view.getInput();
		validator.validate(credentials);
	}

}
