package com.fdmgroup.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fdmgroup.exception.BookAlreadyExistsException;
import com.fdmgroup.exception.ResourceNotFoundException;
import com.fdmgroup.model.Book;
import com.fdmgroup.repository.BookRepository;

@Service
public class BookService {

	@Autowired private BookRepository bookRepo;
	
	public BookService(BookRepository bookRepo) {
		super();
		this.bookRepo = bookRepo;
	}

	public List<Book> getAllBooks() {
		return bookRepo.findAll();
	}

	public Book getBookById(int id) {
		Optional<Book> optBook = bookRepo.findById(id);
		if (optBook.isEmpty()) {
			throw new ResourceNotFoundException(getNotFoundExceptionMessage(id));
		}
		return optBook.get();
	}

	public Book addBook(Book book) {
		Optional<Book> optBook = bookRepo.findByTitleAndEdition(book.getTitle(), book.getEdition());
		if (optBook.isPresent()) {
			throw new BookAlreadyExistsException("Book with title '" + book.getTitle() + "' and edition '" + book.getEdition() + "' already exists.");
		}
		return bookRepo.save(book);
	}

	public Book updateBook(Book book, int id) {
		Optional<Book> optBook = bookRepo.findById(id);
		if (optBook.isEmpty()) {
			throw new ResourceNotFoundException(getNotFoundExceptionMessage(id));
		}
		book.setId(id);
		return bookRepo.save(book);
	}
	
	public void deleteBook(int id) {
		Optional<Book> optBook = bookRepo.findById(id);
		if (optBook.isEmpty()) {
			throw new ResourceNotFoundException(getNotFoundExceptionMessage(id));
		}
		bookRepo.deleteById(id);
	}
	
	private String getNotFoundExceptionMessage(int id) {
		return "Book with id " + id + " not found.";
	}
	
}
