package com.fdmgroup.employee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.fdmgroup.employee.model.Employee;
import com.fdmgroup.employee.service.EmployeeService;


@Controller
public class EmployeeController {

	private EmployeeService employeeService;
	
	@Autowired
	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}
	
	//----------------------------------------------------------------------------------------------------------------
	// show all employees
	@GetMapping("/show-employees")
	public String displayEmployees(Model model) {
		model.addAttribute("employees", employeeService.listAll());
		return "showEmployees";
	}
	
	// show page to add employees
	@GetMapping("/add-employee")
	public String displayAddEmployee(Model model, @ModelAttribute Employee employee) {
		model.addAttribute("employee", new Employee());
		if (employee != null) {
			model.addAttribute("employee", employee);
		}
		return "addEmployee";
	}
	
	// submit new employee and redirect to all employees list
	// if not all attributes are provided, an error message is thrown
	@PostMapping("/submit-new-employee")
	public String handleSubmitNewEmployee(@ModelAttribute Employee employee, RedirectAttributes redirectAttributes) {
		if (employeeService.addEmployee(employee) == null) {
			redirectAttributes.addFlashAttribute("errorMessege", "Unable to add employee, please provide data for all attributes.");
			redirectAttributes.addFlashAttribute("employee", employee);
			return "redirect:/add-employee";
		}
		return "redirect:/show-employees";
	}
	
	// delete employee and redirect to all employees list
	@GetMapping("/delete-employee")
	public String handleDeleteEmployee(@RequestParam("id") long id) {
		employeeService.deleteEmployee(id);
		return "redirect:/show-employees";
	}
	
	// show page to edit employee
	@GetMapping("/edit-employee")
	public String displayEditEmloyee(Model model, @RequestParam("id") long id) {
		model.addAttribute("employee", employeeService.getEmployee(id));
		return "editEmployee";
	}
	
	// submit edited employee and redirect to all employees list
	// if not all attributes are provided, an error message is thrown
	@PostMapping("/submit-edit-employee")
	public String handleSubmitEditEmployee(@ModelAttribute Employee employee, RedirectAttributes redirectAttributes) {
		if (employeeService.updateEmployee(employee) == null) {
			redirectAttributes.addFlashAttribute("errorMessege", "Unable to edit employee, please provide data for all attributes.");
			redirectAttributes.addFlashAttribute("employee", employee);
			redirectAttributes.addAttribute("id", employee.getId());
			return "redirect:/edit-employee";
		}
		return "redirect:/show-employees";
	}
	
	// shows list of all found employees with given substring in their address
	@PostMapping("search-by-address")
	public String handleSearchByAddress(Model model, @RequestParam("address") String address) {
		if (employeeService.findByAddress(address).isEmpty()) {
			return "errorPage";
		}
		model.addAttribute("employees", employeeService.findByAddress(address));
		return "showEmployees";
	}
	
	// shows list of all found employees with given substring in their full name
	@PostMapping("search-by-fullName")
	public String handleSearchbyName(Model model, @RequestParam("fullName") String fullName) {
		if (employeeService.findByFullName(fullName).isEmpty()) {
			return "errorPage";
		}
		model.addAttribute("employees", employeeService.findByFullName(fullName));
		return "showEmployees";
	}
	
}
