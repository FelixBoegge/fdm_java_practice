package com.fdmgroup.library.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.fdmgroup.library.model.Author;
import com.fdmgroup.library.model.Book;
import com.fdmgroup.library.model.Publisher;

@DataJpaTest
class BookRepositoryTest {

	@Autowired
	private BookRepository repo;
	
	@Test
	void test_findByPublisher_returnsListWithSizeOneContainingTestBook_whenValidPublisherPassedIn() {
		Author testAuthor = new Author("testFirstName", "testLastName", "testBio");
		List<Author> authorList = new ArrayList<>();
		authorList.add(testAuthor);
		Publisher testPublisher = new Publisher("testName", "testAddress");
		Book book = new Book("TestTitle", "testIsbn", LocalDate.now(), 100, authorList, null, testPublisher);
		repo.save(book);
		
		List<Book> result = repo.findByPublisher(testPublisher);
		
		assertEquals(1, result.size());
		assertEquals(book.getTitle(), result.get(0).getTitle());
	}
	
	@Test
	void test_findByAuthorsContaining_returnsListWithSizeOneContainingCorrectBook_whenValidAuthorIsPassedIn() {
		Author testAuthor = new Author("testFirstName", "testLastName", "testBio");
		List<Author> authorList = new ArrayList<>();
		authorList.add(testAuthor);
		Publisher testPublisher = new Publisher("testName", "testAddress");
		Book book = new Book("TestTitle", "testIsbn", LocalDate.now(), 100, authorList, null, testPublisher);
		repo.save(book);
		
		List<Book> result = repo.findByAuthorsContaining(testAuthor);
		
		assertEquals(1, result.size());
		assertEquals(book.getTitle(), result.get(0).getTitle());
	}

}
