package com.fdmgroup.springRESTapiexercise.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fdmgroup.springRESTapiexercise.exception.ResourceNotFoundException;
import com.fdmgroup.springRESTapiexercise.exception.UserAlreadyExistsException;
import com.fdmgroup.springRESTapiexercise.model.User;
import com.fdmgroup.springRESTapiexercise.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired private UserRepository userRepo;

	public UserService(UserRepository userRepo) {
		super();
		this.userRepo = userRepo;
	}
	
	private String getNotFoundExceptionMessage(int id) {
		return "User with id '" + id + "' not found";
	}
	

	public List<User> getAllUsers() {
		return userRepo.findAll();
	}

	public User getUserById(int id) {
		Optional<User> optUser = userRepo.findById(id);
		if (optUser.isEmpty()) {
			throw new ResourceNotFoundException(getNotFoundExceptionMessage(id));
		}
		return optUser.get();
	}

	public User getUserByUsername(String username) {
		Optional<User> optUser = Optional.ofNullable(userRepo.findByUsername(username));
		if (optUser.isEmpty()) {
			throw new ResourceNotFoundException("User with username '" + username + "' not found");
		}
		return optUser.get();
	}

	public User addUser(User user) {
		Optional<User> optUser = userRepo.findByFirstNameAndLastName(user.getFirstName(), user.getLastName());
		if (optUser.isPresent()) {
			throw new UserAlreadyExistsException("User with first name '" + user.getFirstName() + "' and last name '" + user.getLastName() + "' already exists");
		}
		return userRepo.save(user);
	}

	public User updateUser(User user, int id) {
		Optional<User> optUser = userRepo.findById(id);
		if (optUser.isEmpty()) {
			throw new ResourceNotFoundException(getNotFoundExceptionMessage(id));
		}
		user.setId(id);
		return userRepo.save(user);
	}

	public void deleteUser(int id) {
		Optional<User> optUser = userRepo.findById(id);
		if (optUser.isEmpty()) {
			throw new ResourceNotFoundException(getNotFoundExceptionMessage(id));
		}
		userRepo.deleteById(id);
	}

}
