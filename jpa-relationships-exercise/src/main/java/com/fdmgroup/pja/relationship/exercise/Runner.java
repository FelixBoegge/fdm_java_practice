package com.fdmgroup.pja.relationship.exercise;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Runner {

	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jparelationship");
		EntityManager em = emf.createEntityManager();
		
		Streamm stream1 = new Streamm("Software Development");
		Streamm stream2 = new Streamm("BABI");
		
		Trainee trainee1 = new Trainee("Yasmym", "Rodrigues");
		Trainee trainee2 = new Trainee("Felix", "Bögge");
		Trainee trainee3 = new Trainee("Rob", "Stark");
		
		Module module1 = new Module("SQL");
		Module module2 = new Module("OOD");
		
		stream1.addModule(module1);
		stream1.addModule(module2);
		stream2.addModule(module1);
		
		trainee1.setStream(stream1);
		trainee2.setStream(stream2);
		trainee3.setStream(stream1);
		
		//-------------------------------------------------------------------
		
		em.getTransaction().begin();
		em.persist(stream1);
		em.persist(stream2);
		em.persist(trainee1);
		em.persist(trainee2);
		em.persist(trainee3);
		em.getTransaction().commit();
		
		//-------------------------------------------------------------------

		Streamm streamNamedBABI = em
				.createNamedQuery("Stream.findByStreamName", Streamm.class)
				.setParameter("givenName", "BABI")
				.getSingleResult();
		System.out.println("All modules of stream 'BABI:");
		streamNamedBABI.getModules().forEach(System.out::println);
		
		List<Trainee> trainees = em
				.createNamedQuery("Trainee.findByStream", Trainee.class)
				.setParameter("givenStream", "Software Development")
				.getResultList();
		System.out.println("All Trainees in 'Software Development' stream:");
		trainees.forEach(System.out::println);
		
		
		
		em.close();
		emf.close();
	}

}
