package com.fdmgroup.jpa.inheritance.exercise;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "ACCOUNT_TYPE")
@NamedQuery(name = "BankAccount.findAll", query = "SELECT ba FROM BankAccount ba")
public abstract class BankAccount {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "bankaccount_gen")
	@SequenceGenerator(name = "bankaccount_gen", sequenceName = "bankaccount_seq", allocationSize = 1)
	@Column(name = "ACCOUNT_ID", nullable = false)
	private int id;

	@Column(name = "BALANCE", nullable = false)
	private double balance;

	@ManyToOne()
	@JoinColumn(name = "FK_CUSTOMER_ID")
	private BankCustomer customer;

	public BankAccount() {
	}

	public BankAccount(double balance) {
		super();
		this.balance = balance;
	}

	public void deposit(double amount) {
		this.balance += amount;
	}

	public abstract void withdraw(double amount);

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public BankCustomer getCustomer() {
		return customer;
	}

	public void setCustomer(BankCustomer customer) {
		this.customer = customer;
	}

	@Override
	public String toString() {
		return "BankAccount [id=" + id + ", balance=" + balance + "]";
	}

}
