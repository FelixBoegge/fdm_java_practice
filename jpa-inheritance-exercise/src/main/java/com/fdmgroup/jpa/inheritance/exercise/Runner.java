package com.fdmgroup.jpa.inheritance.exercise;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Runner {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpainheritance");
		EntityManager em = emf.createEntityManager();

		// -----------------------------------------------------------------------------

		Person person = new Person("123 Fake Street", "John", "Smith");
		Company company = new Company("456 Real Street", "Google", 123456789);

		SavingsAccount savings1 = new SavingsAccount(1234.50);
		CheckingAccount checking1 = new CheckingAccount(-250.00);
		CheckingAccount checking2 = new CheckingAccount(-525.25);
		SavingsAccount savings2 = new SavingsAccount(10500.00);

		person.getAccounts().add(savings1);
		company.getAccounts().add(checking1);
		person.getAccounts().add(checking2);
		company.getAccounts().add(savings2);
		savings1.setCustomer(person);
		checking1.setCustomer(company);
		checking2.setCustomer(person);
		savings2.setCustomer(company);

		// -----------------------------------------------------------------------------

		em.getTransaction().begin();
		em.persist(person);
		em.persist(company);
		em.persist(savings1);
		em.persist(savings2);
		em.persist(checking1);
		em.persist(checking2);
		em.getTransaction().commit();

		// -----------------------------------------------------------------------------

		System.out.println("---------- Query for finding all bank accounts ----------");
		List<BankAccount> allBankAccounts = em.createNamedQuery("BankAccount.findAll", BankAccount.class)
				.getResultList();
		System.out.println("------------------- All bank accounts -------------------");
		allBankAccounts.forEach(System.out::println);

		
		System.out.println("-------- Query for finding all companies by name --------");
		List<Company> companiesWithNameGoogle = em.createNamedQuery("Company.findByName", Company.class)
				.setParameter("givenName", "Google").getResultList();
		System.out.println("-------------- All companies named 'Google' --------------");
		companiesWithNameGoogle.forEach(System.out::println);

		
		System.out.println("--------- Query for finding all saving saccounts ---------");
		List<SavingsAccount> allSavingsAccounts = em.createNamedQuery("SavingsAccount.findAll", SavingsAccount.class)
				.getResultList();
		System.out.println("------------------ All savings accounts ------------------");
		allSavingsAccounts.forEach(System.out::println);
		System.out.println("----- Savings accounts after depositing $100 to each -----");
		allSavingsAccounts.forEach(savingsAccount -> savingsAccount.setBalance(savingsAccount.getBalance() + 100));
		allSavingsAccounts.forEach(System.out::println);

		// -----------------------------------------------------------------------------

		em.close();
		emf.close();
	}

}
