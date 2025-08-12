package com.fdmgroup.library.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;

@Entity
public class BookReview {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "reviewgen")
	@SequenceGenerator(name = "reviewgen", sequenceName = "review_id_seq", allocationSize = 1)
	private int id;

	private String content;
	private int rating;

	public BookReview() {
		super();
	}

	public BookReview(String content, int rating) {
		super();
		this.content = content;
		this.rating = rating;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

}
