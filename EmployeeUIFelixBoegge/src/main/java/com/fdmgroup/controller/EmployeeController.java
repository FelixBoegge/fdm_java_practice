package com.fdmgroup.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.fdmgroup.model.Employee;
import com.fdmgroup.service.FeignClientEmployeeService;

@Controller
public class EmployeeController {

	private final FeignClientEmployeeService service;

	public EmployeeController(FeignClientEmployeeService service) {
		this.service = service;
	}
	
	@GetMapping("")
	public String goToIndex() {
		return "index";
	}
	
	@RequestMapping("allEmployees")
	public String getAllEmployees(Model model) {
		model.addAttribute("allEmployees", service.getAllEmployees());
		return "all-employees";
	}
	
	@RequestMapping("addEmployee")
	public String addBook(Model model) {
		model.addAttribute("employee", new Employee());
		return "add-employee";
	}
	
	@PostMapping("addEmployeeSubmit")
	public String addEmployeeSubmit(Model model, @ModelAttribute Employee employee) {
		service.createEmployee(employee);
		return getAllEmployees(model);
	}
	
	@GetMapping("detailEmployee")
	public String getSingleEmployee(@RequestParam int id, Model model) {
		model.addAttribute("employee", service.getEmployeeById(id));
		return "details-employee";
	}
	
	@GetMapping("editEmployee")
	public String editEmployeeById(@RequestParam int id, Model model) {
		model.addAttribute("employee", service.getEmployeeById(id));
		return "edit-employee";
	}
	
	@PostMapping("editEmployeeSubmit")
	public String editEmployeeSubmit(@ModelAttribute Employee employee) {
		service.updateEmployeeById(employee.getId(), employee);
		return "forward:/allEmployees";
	}
	
	@GetMapping("deleteEmployee")
	public String deleteEmployeeById(@RequestParam int id) {
		service.deleteEmployeeById(id);
		return "forward:/allEmployees";
	}
	
	@GetMapping("searchByName")
	public String getEmployeesByName(@RequestParam String name, Model model) {
		model.addAttribute("allEmployees", service.getEmployeesByName(name));
		return "all-employees";
	}
	
}
