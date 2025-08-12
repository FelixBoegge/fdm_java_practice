package com.fdmgroup.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.fdmgroup.model.Employee;
import com.fdmgroup.service.EmployeeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value="/api/v1/employees")
public class EmployeeController {
	
	private EmployeeService service;

	public EmployeeController(EmployeeService service) {
		this.service = service;
	}
	
	// ---------------------------------------------------------------------------------------
	
	@Operation(
			summary = "retrieve all employee resources",
			description = "return all employees as JSON objects, ordered by ID",
			method = "GET",
			responses = {
				@ApiResponse(
					responseCode = "200",
					description = "JSON object list of employee resources in the body of the response",
					content = {@Content(mediaType = MediaType.APPLICATION_JSON_VALUE)}
				)
			}
		)
	@GetMapping
	public ResponseEntity<List<Employee>> getEmployees() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(service.getAllEmployees());
	}
	
	@Operation(
			summary = "find and retrieve single employee resource with given ID",
			method = "GET",
			responses = {
				@ApiResponse(
					responseCode = "200",
					description = "JSON object of employee resource successfully found and returned",
					content = {@Content(mediaType = MediaType.APPLICATION_JSON_VALUE)}
				),
				@ApiResponse(
					responseCode = "404",
					description = "employee resource not found",
					content = {@Content(mediaType = MediaType.TEXT_PLAIN_VALUE)}
				)
			}
		)
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployee(@PathVariable int id) {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(service.getEmployeeById(id));
	}
	
	@Operation(
			summary = "find and retrieve all employee resources with first- and lastName containing given name",
			method = "GET",
			responses = {
				@ApiResponse(
					responseCode = "200",
					description = "JSON object list of employee resources in the body of the response",
					content = {@Content(mediaType = MediaType.APPLICATION_JSON_VALUE)}
				),
				@ApiResponse(
					responseCode = "404",
					description = "employee resource not found",
					content = {@Content(mediaType = MediaType.TEXT_PLAIN_VALUE)}
				)
			}
		)
	@GetMapping("/name/{name}")
	public ResponseEntity<List<Employee>> getEmployeeByName(@PathVariable String name) {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(service.getEmployeeByName(name));
	}
	
	@Operation(
			summary = "create a new employee resource",
			method = "POST",
			responses = {
				@ApiResponse(
					responseCode = "201",
					description = "employee created",
					content = {@Content(mediaType = MediaType.APPLICATION_JSON_VALUE)},
					headers = {@Header(
						name = "location",
						description = "URI of new employee resource"
					)}
				),
				@ApiResponse(
						responseCode = "400",
						description = "supplied employee is invalid, returns '\n'-seperated string with validation messages",
						content = {@Content(mediaType = MediaType.TEXT_PLAIN_VALUE)}
				)
			}
		)
	@PostMapping
	public ResponseEntity<Employee> addEmployee(@Valid @RequestBody Employee employee) {
		employee = service.addEmployee(employee);
		URI location = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.path("{/id}")
				.buildAndExpand(employee.getId())
				.toUri();
		return ResponseEntity
				.created(location)
				.body(employee);	
	}
	
	@Operation(
			summary = "update the employee resource with given ID",
			method = "PUT",
			responses = {
				@ApiResponse(
					responseCode = "200",
					description = "employee updated",
					content = {@Content(mediaType = MediaType.APPLICATION_JSON_VALUE)}
				),
				@ApiResponse(
						responseCode = "404",
						description = "employee resource not found",
						content = {@Content(mediaType = MediaType.TEXT_PLAIN_VALUE)}
				),
				@ApiResponse(
						responseCode = "400",
						description = "supplied employee is invalid, returns '\n'-seperated string with validation messages",
						content = {@Content(mediaType = MediaType.TEXT_PLAIN_VALUE)}
				)
			}
		)
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable int id, @Valid @RequestBody Employee employee) {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(service.updateEmployeeById(id, employee));
	}
	
	@Operation(
			summary = "find and delete single employee resource with given ID",
			method = "DELETE",
			responses = {
				@ApiResponse(
					responseCode = "200",
					description = "JSON object of employee resource successfully found and deleted"
				),
				@ApiResponse(
					responseCode = "404",
					description = "employee resource not found",
					content = {@Content(mediaType = MediaType.TEXT_PLAIN_VALUE)}
				)
			}
		)
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteEmployee(@PathVariable int id) {
		service.deleteEmployeeById(id);
		return ResponseEntity
				.status(HttpStatus.OK)
				.build();
	}
	
}
