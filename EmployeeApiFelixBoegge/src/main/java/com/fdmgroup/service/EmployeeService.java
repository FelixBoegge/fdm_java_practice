package com.fdmgroup.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fdmgroup.exception.EmployeeAlreadyExistsException;
import com.fdmgroup.exception.ResourceNotFoundException;
import com.fdmgroup.model.Employee;
import com.fdmgroup.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	private EmployeeRepository repo;
	
	public EmployeeService(EmployeeRepository repo) {
		this.repo = repo;
	}
	
	// ---------------------------------------------------------------------------------------
	// retrieve all employees
	public List<Employee> getAllEmployees() {
		return repo.findAll();
	}

	// retrieve single employee by ID
	public Employee getEmployeeById(int id) {
		Optional<Employee> optEmployee = repo.findById(id);
		if (optEmployee.isEmpty()) {
			throw new ResourceNotFoundException("Employee with ID '" + id + "' not found");
		}
		return optEmployee.get();
	}
	
	// retrieve employee by name
	public List<Employee> getEmployeeByName(String name) {
		List<Employee> employeesByName = repo.findByName(name);
		if (employeesByName.size() == 0) {
			throw new ResourceNotFoundException("Employee with name '" + name + "' not found");
		}
		return employeesByName;
	}

	// add employee
	public Employee addEmployee(Employee employee) {
		Optional<Employee> optEmployee = repo.findByFirstNameAndLastName(employee.getFirstName(), employee.getLastName());
		if (optEmployee.isPresent()) {
			throw new EmployeeAlreadyExistsException("Employee with first name '" + employee.getFirstName() + "' and last name '" + employee.getLastName() + "' already exists");
		}
		return repo.save(employee);
	}

	// update employee by ID
	public Employee updateEmployeeById(int id, Employee employee) {
		Optional<Employee> optEmployee = repo.findById(id);
		if (optEmployee.isEmpty()) {
			throw new ResourceNotFoundException("Employee with ID '" + id + "' not found");
		}
		employee.setId(id);
		return repo.save(employee);
	}

	// delete employee by ID
	public void deleteEmployeeById(int id) {
		Optional<Employee> optEmployee = repo.findById(id);
		if (optEmployee.isEmpty()) {
			throw new ResourceNotFoundException("Employee with ID '" + id + "' not found");
		}
		repo.deleteById(id);	
	}

}
