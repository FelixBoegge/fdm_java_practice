package com.fdmgroup.library.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;

@Entity
public class Category {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "categorygen")
	@SequenceGenerator(name = "categorygen", sequenceName = "category_id_seq", allocationSize = 1)
	private int id;

	private String categoryType;

	public Category() {
		super();
	}

	public Category(String categoryType) {
		super();
		this.categoryType = categoryType;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCategoryType() {
		return categoryType;
	}

	public void setCategoryType(String categoryType) {
		this.categoryType = categoryType;
	}

}
