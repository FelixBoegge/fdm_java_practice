package com.fdmgroup.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.fdmgroup.exception.UserException;
import com.fdmgroup.exception.InvalidUserException;

@ControllerAdvice
public class UserControllerAdvice {

	@ExceptionHandler(UserException.class)
	public String handleBookException(UserException ex, Model model) {
		model.addAttribute("errorCode", ex.getStatusCode());
		model.addAttribute("errorMessage", ex.getMessage());
		return "error-page";
	}
	
	@ExceptionHandler(InvalidUserException.class)
	public String handleInvalidBookException(InvalidUserException ex, Model model) {
		model.addAttribute("errorMessages", ex.getErrorMessages());
		return "forward:/registerPage";
	}
	
}
