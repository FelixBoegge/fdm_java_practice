package com.fdmgroup.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.fdmgroup.model.Book;
import com.fdmgroup.service.BookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/v1/books")
public class BookController {
	
	private BookService bookService;

	public BookController(BookService bookService) {
		this.bookService = bookService;
	}
	
	@GetMapping
	public ResponseEntity<List<Book>> getBooks() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(bookService.getAllBooks());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Book> getBook(@PathVariable int id) {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(bookService.getBookById(id));
	}
	
	@PostMapping
	public ResponseEntity<Book> addBook(@Valid @RequestBody Book book) {
		book = bookService.addBook(book);
		URI location = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.path("{id}")
				.buildAndExpand(book.getId())
				.toUri();
		return ResponseEntity
				.created(location)
				.body(book);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Book> updateBook(@Valid @RequestBody Book book, @PathVariable int id) {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(bookService.updateBook(book, id));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Book> deleteBook(@PathVariable int id) {
		bookService.deleteBook(id);
		return ResponseEntity
				.status(HttpStatus.OK)
				.build();
	}
	
//	@GetMapping("/{searchTerm}")
	
	
}
