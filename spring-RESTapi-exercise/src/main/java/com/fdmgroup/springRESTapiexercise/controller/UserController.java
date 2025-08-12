package com.fdmgroup.springRESTapiexercise.controller;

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

import com.fdmgroup.springRESTapiexercise.model.User;
import com.fdmgroup.springRESTapiexercise.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
	
	private UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	@Operation(
			summary = "retrieving all user resources",
			description = "this is the longer version of the description of your endpoint",
			method = "GET",
			responses = {
				@ApiResponse(
					responseCode = "200",
					description = "json list of user resources in the body of the response",
					content = {@Content(mediaType = MediaType.APPLICATION_JSON_VALUE)}
				)
			}
		)
	@GetMapping
	public ResponseEntity<List<User>> getUsers() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(userService.getAllUsers());
	}
	
	@Operation(
			summary = "finds and returns single user resource with given id",
			method = "GET",
			responses = {
				@ApiResponse(
					responseCode = "200",
					description = "user resource successfully found and returned as JSON object",
					content = {@Content(mediaType = MediaType.APPLICATION_JSON_VALUE)}
				),
				@ApiResponse(
					responseCode = "404",
					description = "user resource not found",
					content = {@Content(mediaType = MediaType.TEXT_PLAIN_VALUE)}
				)
			}
		)
	@GetMapping("/{id}")
	public ResponseEntity<User> getUser(@PathVariable int id) {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(userService.getUserById(id));
	}
	
	@GetMapping("username/{username}")
	public ResponseEntity<User> getUserByUsername(@PathVariable String username) {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(userService.getUserByUsername(username));
	}
	
	@Operation(
			summary = "create a new user resource",
			method = "POST",
			responses = {
				@ApiResponse(
					responseCode = "201",
					description = "user created",
					content = {@Content(mediaType = MediaType.APPLICATION_JSON_VALUE)},
					headers = {@Header(
						name = "location",
						description = "uri of new user resource"
					)}
				),
				@ApiResponse(
					responseCode = "409",
					description = "user with first name and last nameare already present",
					content = {@Content(mediaType = MediaType.TEXT_PLAIN_VALUE)}
				),
				@ApiResponse(
						responseCode = "400",
						description = "supplied user is invalid, returns CSV string with validation messages",
						content = {@Content(mediaType = MediaType.TEXT_PLAIN_VALUE)}
				)
			}
		)
	@PostMapping
	public ResponseEntity<User> addUser(@Valid @RequestBody User user) {
		user = userService.addUser(user);
		URI location = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.path("{id}")
				.buildAndExpand(user.getId())
				.toUri();
		return ResponseEntity
				.created(location)
				.body(user);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<User> updateUser(@RequestBody User user, @PathVariable int id) {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(userService.updateUser(user, id));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<User> deleteUser(@PathVariable int id) {
		userService.deleteUser(id);
		return ResponseEntity
				.status(HttpStatus.OK)
				.build();
	}

}
