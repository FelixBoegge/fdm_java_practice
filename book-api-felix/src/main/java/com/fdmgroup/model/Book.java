package com.fdmgroup.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "BOOKS")
public class Book {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "book_id_gen")
	@SequenceGenerator(name = "book_id_gen", sequenceName = "book_id_seq", allocationSize = 1)
	private int id;
	
	@NotBlank(message = "Title must be provided.")
	@Size(min = 2, max= 100, message = "Title length must be between 2 and 100 characters.")
	private String title;
	
	@NotBlank(message = "Edition must be provided.")
	@Size(min = 1, max= 10, message = "Edition length must be between 1 and 10 characters.")
	private String edition;
	
	@Min(value = 10, message = "Pages minimum is 10.")
	@Max(value = 200000, message = "Pages maximum is 200,000.")
	private int pages;
	
	@DecimalMin(value = "1.00", message = "Price minimum is 1.00€")
	@DecimalMax(value = "500000.00", message = "Price maximum is 500,000.00€")
	private double price;
	
	public Book() {}

	public Book(String title, String edition, int pages, double price) {
		super();
		this.title = title;
		this.edition = edition;
		this.pages = pages;
		this.price = price;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getEdition() {
		return edition;
	}

	public void setEdition(String edition) {
		this.edition = edition;
	}

	public int getPages() {
		return pages;
	}

	public void setPages(int pages) {
		this.pages = pages;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Book [id=" + id + ", title=" + title + ", edition=" + edition + ", pages=" + pages + ", price=" + price
				+ "]";
	}

}
