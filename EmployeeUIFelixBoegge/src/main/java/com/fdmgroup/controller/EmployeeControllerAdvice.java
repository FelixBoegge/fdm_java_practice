package com.fdmgroup.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.fdmgroup.exception.EmployeeException;
import com.fdmgroup.exception.InvalidEmployeeException;

@ControllerAdvice
public class EmployeeControllerAdvice {

	@ExceptionHandler(EmployeeException.class)
	public String handleEmployeeException(EmployeeException ex, Model model) {
		model.addAttribute("errorCode", ex.getStatusCode());
		model.addAttribute("errorMessage", ex.getMessage());
		return "error-page";
	}
	
	@ExceptionHandler(InvalidEmployeeException.class)
	public String handleInvalidEmployeeException(InvalidEmployeeException ex, Model model) {
		model.addAttribute("errorMessages", ex.getErrorMessages());
		return "forward:/add-employee";
	}
}
