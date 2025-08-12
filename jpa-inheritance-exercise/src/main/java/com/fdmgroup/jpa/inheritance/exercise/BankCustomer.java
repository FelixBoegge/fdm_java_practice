package com.fdmgroup.jpa.inheritance.exercise;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class BankCustomer {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "bankcustomer_gen")
	@SequenceGenerator(name = "bankcustomer_gen", sequenceName = "bankcustomer_seq", allocationSize = 1)
	@Column(name = "CUSTOMER_ID")
	private int id;

	@Column(name = "ADDRESS", nullable = false)
	private String address;

	@OneToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
	@JoinColumn(name = "FK_CUSTOMER_ID")
	private List<BankAccount> accounts = new ArrayList<>();

	public BankCustomer() {
	}

	public BankCustomer(String address) {
		super();
		this.address = address;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public List<BankAccount> getAccounts() {
		return accounts;
	}

	public void setAccounts(List<BankAccount> accounts) {
		this.accounts = accounts;
	}

	@Override
	public String toString() {
		return "BankCustomer [id=" + id + ", address=" + address + ", accounts=" + accounts + "]";
	}

}
