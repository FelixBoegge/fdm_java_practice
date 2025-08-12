package com.fdmgroup.jpa.inheritance.exercise;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@Entity
@DiscriminatorValue("CHECKING")
public class CheckingAccount extends BankAccount {

	public CheckingAccount() {
	}

	public CheckingAccount(double balance) {
		super(balance);
	}

	@Override
	public void withdraw(double amount) {
		// TODO Auto-generated method stub

	}

	@Override
	public String toString() {
		return "CheckingAccount [getId()=" + getId() + ", getBalance()=" + getBalance() + "]";
	}

}
