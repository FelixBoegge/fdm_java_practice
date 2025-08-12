package com.fdmgroup.employee.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fdmgroup.employee.model.Employee;
import com.fdmgroup.employee.repository.EmployeeRepository;

@Service
public class EmployeeService {

	EmployeeRepository repo;
	
	@Autowired
	public EmployeeService(EmployeeRepository empRepo) {
		this.repo = empRepo;
	}
	
	// add employee, if all attributes are provided
	public Employee addEmployee(Employee employee) {
        if(employee.getFirstName().length() > 0
        		&& employee.getLastName().length() > 0
        		&& employee.getHireDate() != null
        		&& employee.getAddress().length() > 0) {
            return repo.save(employee);
        }
        return null;
    }
	
	// retrieve employee by ID
	public Employee getEmployee(long id) {
        Optional<Employee> optEmployee = repo.findById((int) id);
        if(optEmployee.isPresent()) {
            return optEmployee.get();
        }
        return null;
    }
	
	// update/ edit employee, if all attributes are provided
	public Employee updateEmployee(Employee employee) {
        if(repo.existsById((int) employee.getId())
        		&& employee.getFirstName().length() > 0
        		&& employee.getLastName().length() > 0
        		&& employee.getHireDate() != null
        		&& employee.getAddress().length() > 0) {
            repo.save(employee);
            return employee;
        } 
        return null;
    }
	
	public void deleteEmployee(long id) {
        repo.deleteById((int) id);
    }

    public List<Employee> listAll() {
        return repo.findAll();
    }
    
    // find all employees with given substring in their address, case insensitive
    public List<Employee> findByAddress(String address) {
    	return repo.findByAddressContainsIgnoreCase(address);
    }
    
     // find all employees with given substring in their full name
     // (concatinated first- and last name with space inbetween), case insensitive
    public List<Employee> findByFullName(String fullName) {
    	return repo.findByFullName(fullName);
    }
    
 
    	
}
