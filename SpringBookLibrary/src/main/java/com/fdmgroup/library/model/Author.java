package com.fdmgroup.library.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;

@Entity
public class Author {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "authorgen")
	@SequenceGenerator(name = "authorgen", sequenceName = "author_id_seq", allocationSize = 1)
	private int id;

	private String firstName;
	private String lastName;
	private String biography;

	public Author() {
		super();
	}

	public Author(String firstName, String lastName, String biography) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.biography = biography;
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

	public String getBiography() {
		return biography;
	}

	public void setBiography(String biography) {
		this.biography = biography;
	}

}
