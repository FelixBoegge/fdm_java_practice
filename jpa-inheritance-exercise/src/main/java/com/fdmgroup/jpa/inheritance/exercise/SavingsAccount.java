package com.fdmgroup.jpa.inheritance.exercise;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.NamedQuery;

@Entity
@DiscriminatorValue("SAVINGS")
@NamedQuery(name = "SavingsAccount.findAll", query = "SELECT sa FROM SavingsAccount sa")
public class SavingsAccount extends BankAccount {

	public SavingsAccount() {
	}

	public SavingsAccount(double balance) {
		super(balance);
	}

	@Override
	public void withdraw(double amount) {
	}

	@Override
	public String toString() {
		return "SavingsAccount [getId()=" + getId() + ", getBalance()=" + getBalance() + "]";
	}

}
