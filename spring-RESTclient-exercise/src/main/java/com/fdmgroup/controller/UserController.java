package com.fdmgroup.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.fdmgroup.model.User;
import com.fdmgroup.service.WebClientUserService;

@Controller
public class UserController {

	private final WebClientUserService service;

	public UserController(WebClientUserService service) {
		this.service = service;
	}
	
	@RequestMapping("homepage")
	public String goToIndex() {
		return "index";
	}
	
	@GetMapping("loginPage")
	public String goToLoginPage(Model model) {
		model.addAttribute("user", new User());
		return "login";
	}
	
	@GetMapping("loginSubmit")
	public String loginSubmit(Model model, @ModelAttribute User user, @RequestParam String username, @RequestParam String password) {
		User DBuser = service.getUserByUsername(username);
		if (DBuser == null) {
			return "error-page";
		}
		if (password.equals(DBuser.getPassword())) {
			return "forward:homepage";
		}
		
		return "error-page";
	}
	
	@RequestMapping("registerPage")
	public String goToRegisterPage(Model model) {
		model.addAttribute(new User());
		return "registration";
	}
	
	@PostMapping("registrationSubmit")
	public String registrationSubmit(Model model, @ModelAttribute User user) {
		service.createUser(user);
		return "forward:homepage";
	}
	
	
}