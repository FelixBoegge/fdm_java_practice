package com.example.demo;

import com.example.demo.controller.LoginController;
import com.example.demo.model.Validator;
import com.example.demo.model.ValidatorImpl;
import com.example.demo.view.ConsoleBasedView;
import com.example.demo.view.View;

public class Runner {

	public static void main(String[] args) {
		View view = new ConsoleBasedView();
		Validator validator = new ValidatorImpl();
	//	LoginController loginController = new LoginController(view, validator);
		//loginController.handle();
	}

}
