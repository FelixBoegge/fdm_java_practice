package com.fdmgroup.pja.relationship.exercise;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;

@Entity
@NamedQuery(name = "Stream.findByStreamName",
			query = "SELECT s FROM Streamm s WHERE s.name = :givenName")
public class Streamm {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "stream_gen")
	@SequenceGenerator(name = "stream_gen", sequenceName = "stream_seq", allocationSize = 1)
	@Column(name = "STREAM_ID", nullable = false)
	private int id;

	@Column(name = "STREAM_NAME", nullable = false, unique = true)
	private String name;

	@ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
	@JoinTable(name = "STREAM_MODULE", joinColumns = @JoinColumn(name = "FK_STREAM_ID"), inverseJoinColumns = @JoinColumn(name = "FK_MODULE_ID"))
	private List<Module> modules = new ArrayList<Module>();

	public Streamm() {
	}

	public Streamm(String name) {
		super();
		this.name = name;
	}

	public void addModule(Module module) {
		modules.add(module);
		module.getStreams().add(this);
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Module> getModules() {
		return modules;
	}

	public void setModules(List<Module> modules) {
		this.modules = modules;
	}

	@Override
	public String toString() {
		return "Streamm [id=" + id + ", name=" + name + ", modules=" + modules + "]";
	}

}
