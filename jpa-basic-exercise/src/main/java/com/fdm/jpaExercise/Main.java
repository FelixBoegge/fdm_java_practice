package com.fdm.jpaExercise;

import java.util.Optional;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Main {

	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpabasic");
		
		User user1 = new User(1, "john.smith", "apple123", "John", "Smith");
		User user2 = new User(2, "jane.doe", "banana456", "Jane", "Doe");
		User user3 = new User(3, "joe.bloggs", "orange789", "Joe", "Bloggs");
		
		UserDao userDao = new UserDao(emf);
		
		userDao.persist(user1);
		userDao.persist(user2);
		userDao.persist(user3);
		
		System.out.println("All users after creation:");
		userDao.findAll().forEach(System.out::println);
		
		Optional<User> optUserToUpdate = userDao.findByUsername("jane.doe");
		if (optUserToUpdate.isPresent()) {
			System.out.println("TEST");
			userDao.update(optUserToUpdate.get());
		}
		
		System.out.println("All users after updating password for user with username 'jane.doe':");
		userDao.findAll().forEach(System.out::println);
		
		userDao.deleteById(1);
		
		System.out.println("All users after deleting user with id=1:");
		userDao.findAll().forEach(System.out::println);

		
	}

}
