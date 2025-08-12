package com.fdmgroup.service;

import java.util.List;

import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.fdmgroup.config.FeignClientCustomConfig;
import com.fdmgroup.model.Employee;

@FeignClient(name="EMPLOYEE-API", path="/api/v1/employees")
@LoadBalancerClient(value="EMPLOYEE-API", configuration=FeignClientCustomConfig.class)
public interface FeignClientEmployeeService {

	@GetMapping
	public List<Employee> getAllEmployees();
	
	@GetMapping("/{id}")
	public Employee getEmployeeById(@PathVariable(value = "id") int id);

	@PostMapping
	public Employee createEmployee(@RequestBody Employee employee);

	@PutMapping("/{id}")
	public Employee updateEmployeeById(@PathVariable(value = "id") int id, @RequestBody Employee employee);

	@DeleteMapping("/{id}")
	public void deleteEmployeeById(@PathVariable(value = "id") int id);

	@GetMapping("/name/{name}")
	public List<Employee> getEmployeesByName(@PathVariable(value = "name") String name);
	
}
