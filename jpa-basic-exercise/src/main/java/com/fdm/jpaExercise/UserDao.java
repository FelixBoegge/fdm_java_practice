package com.fdm.jpaExercise;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;

public class UserDao implements IUserDao {

	private EntityManagerFactory emf;
	
	public UserDao(EntityManagerFactory emf) {
		super();
		this.emf = emf;
	}

	@Override
	public void persist(User user) {
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		em.persist(user);
		em.getTransaction().commit();
		em.close();
	}

	@Override
	public Optional<User> findById(int id) {
		EntityManager em = emf.createEntityManager();
		User foundUser = em.find(User.class, id);
		em.close();
		return Optional.empty();
	}

	@Override
	public Optional<User> findByUsername(String username) {
		EntityManager em = emf.createEntityManager();
		User foundUser = em
				.createQuery("SELECT u FROM User u WHERE u.username = :name", User.class)
				.setParameter("name", username)
				.getSingleResult();
		System.out.println("#########################" + foundUser);
		em.close();
		System.out.println("#########################" + Optional.empty().get());
		return Optional.empty();
	}

	@Override
	public void deleteById(int id) {
		EntityManager em = emf.createEntityManager();
		User userToDelete = null;
		em.getTransaction().begin();
		Optional<User> optUserToDelete = em.merge(this.findById(id));
		if (optUserToDelete.isPresent()) {
			userToDelete = optUserToDelete.get();
		}
		userToDelete = em.merge(userToDelete);
		em.remove(userToDelete);
		em.getTransaction().commit();
		em.close();		
	}

	@Override
	public void update(User user) {
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		User userToUpdate = em.merge(user);
		userToUpdate.setPassword("password");
		em.getTransaction().commit();
		em.close();		
	}

	@Override
	public List<User> findAll() {
		List<User> allUsers = new ArrayList<>();
		EntityManager em = emf.createEntityManager();
		allUsers = em
				.createQuery("SELECT u FROM User u", User.class)
				.getResultList();
		
		em.close();
		return allUsers;
	}

}
