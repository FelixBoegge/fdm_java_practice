package com.fdmgroup.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.fdmgroup.exception.BookException;
import com.fdmgroup.exception.InvalidBookException;

@ControllerAdvice
public class BookControllerAdvice {

	@ExceptionHandler(BookException.class)
	public String handleBookException(BookException ex, Model model) {
		model.addAttribute("errorCode", ex.getStatusCode());
		model.addAttribute("errorMessage", ex.getMessage());
		return "error-page";
	}
	
	@ExceptionHandler(InvalidBookException.class)
	public String handleInvalidBookException(InvalidBookException ex, Model model) {
		model.addAttribute("errorMessages", ex.getErrorMessages());
		return "forward:/addBook";
	}
}
