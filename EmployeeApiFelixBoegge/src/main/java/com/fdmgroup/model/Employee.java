package com.fdmgroup.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="EMPLOYEES")
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "employee_id_gen")
	@SequenceGenerator(name = "employee_id_gen", sequenceName = "employee_id_seq", allocationSize = 1)
	private int id;
	
	@NotBlank(message = "First name must be provided")
	@Size(min = 2, max = 32, message = "First name must have 2-32 characters")
	private String firstName;
	
	@NotBlank(message = "Last name must be provided")
	@Size(min = 2, max = 32, message = "Last name must have 2-32 characters")
	private String lastName;
	
	@Digits(integer = 7, fraction = 2, message = "Maximum salary: 9,999,999.99")
	@DecimalMin(value = "500.00", inclusive = true, message = "Minimum salary: 500.00")
	private BigDecimal salary;
	
	@NotBlank(message = "State must be provided")
	@Size(min = 2, max = 64, message = "State must have 2-64 characters")
	private String state;
	
	@NotBlank(message = "Country must be provided")
	@Size(min = 2, max = 64, message = "Country must have 2-64 characters")
	private String country;
	
	public Employee() {}

	public Employee(String firstName, String lastName, BigDecimal salary, String state, String country) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.salary = salary;
		this.state = state;
		this.country = country;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public BigDecimal getSalary() {
		return salary;
	}

	public void setSalary(BigDecimal salary) {
		this.salary = salary;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", salary=" + salary
				+ ", state=" + state + ", country=" + country + "]";
	}

}
