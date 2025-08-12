package com.fdmgroup.pja.relationship.exercise;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.NamedQuery;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;

@Entity
@NamedQuery(name = "Trainee.findByStream",
			query = "SELECT t FROM Trainee t WHERE stream.name = :givenStream")
public class Trainee {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "trainee_gen")
	@SequenceGenerator(name = "trainee_gen", sequenceName = "trainee_seq", allocationSize = 1)
	@Column(name = "TRAINEE_ID", nullable = false)
	private int id;

	@Column(name = "FIRST_NAME", nullable = false, updatable = false)
	private String firstName;

	@Column(name = "LAST_NAME", nullable = false, updatable = false)
	private String lastName;

//	@Column (nullable = false)
	@OneToOne(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
	@JoinColumn(name = "FK_STREAM_ID")
	private Streamm stream;

	public Trainee() {
	}

	public Trainee(String firstName, String lastName) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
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

	public Streamm getStream() {
		return stream;
	}

	public void setStream(Streamm stream) {
		this.stream = stream;
	}

	@Override
	public String toString() {
		return "Trainee [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", stream=" + stream + "]";
	}

}
