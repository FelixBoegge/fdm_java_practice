package com.fdmgroup.service;

import java.util.List;

import com.fdmgroup.model.Book;

public interface RESTBookService {

	List<Book> getAllBooks();

	Book createBook(Book book);

	Book getBookById(int id);

	Book updateBook(int id, Book book);

	void deleteBook(int id);

}