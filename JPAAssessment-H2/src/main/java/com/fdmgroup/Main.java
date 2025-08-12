package com.fdmgroup;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.fdmgroup.model.Department;
import com.fdmgroup.model.FullTimeEmployee;
import com.fdmgroup.model.PartTimeEmployee;

public class Main {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("JpaAssessment");
		EntityManager em = emf.createEntityManager();	
		System.out.println("Connected to h2 database");
		
		Department department1 = new Department("Academy");
		Department department2 = new Department("Sales");
		
		FullTimeEmployee employee1 = new FullTimeEmployee("John Doe", "Trainer", 100_000);
		FullTimeEmployee employee2 = new FullTimeEmployee("Jane Doe", "Executive", 120_000);
		PartTimeEmployee employee3 = new PartTimeEmployee("James Smith", "Trainer", 80);
		
		department1.addEmployee(employee1);
		department1.addEmployee(employee3);
		department2.addEmployee(employee2);
		
		//------------------------------------------------------------------------------------------------
		
		em.getTransaction().begin();
		em.persist(department1);
		em.persist(department2);
		em.getTransaction().commit();
		
		//------------------------------------------------------------------------------------------------
		
		System.out.println("All departments called 'Academy' and their employees:");
		List<Department> allDepartmentsWithNameAcademy = em.createNamedQuery("Department.findByDeptName", Department.class)
				.setParameter("givenName", "Academy")
				.getResultList();
		allDepartmentsWithNameAcademy.forEach(System.out::println);

		
		
		em.close();		
		emf.close();
	}

}
