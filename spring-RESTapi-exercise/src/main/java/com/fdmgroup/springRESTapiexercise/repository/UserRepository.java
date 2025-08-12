package com.fdmgroup.springRESTapiexercise.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.springRESTapiexercise.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {
	
	User findByUsername(String username);

	Optional<User> findByFirstNameAndLastName(String firstName, String lastName);

}
