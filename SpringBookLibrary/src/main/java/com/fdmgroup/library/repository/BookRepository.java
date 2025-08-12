package com.fdmgroup.library.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.library.model.Author;
import com.fdmgroup.library.model.Book;
import com.fdmgroup.library.model.Publisher;

public interface BookRepository extends JpaRepository<Book, Integer> {
	
	public List<Book> findByTitle(String title);
	
	public Book findByIsbn(String isbn);
	
	public List<Book> findByPublisher(Publisher publisher);
	
	public List<Book> findByAuthorsContaining(Author author);

}
