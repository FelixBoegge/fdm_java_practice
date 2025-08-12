package com.fdmgroup.library.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.fdmgroup.library.model.Author;

@DataJpaTest
public class AuthorRepositoryTest {

	@Autowired
	private AuthorRepository repo;
	
	@Test
	void test_save_generatesEntityID_whenValidEntityPassed() {
		Author author = new Author();
		repo.save(author);
		assertTrue(author.getId()>0);
	}
	
	@Test
	void test_findById_returnsAuthorWithCorrectValue_whenAuthorHasBeenCreated() {
		Author author = new Author("testFirstName", "testLastName", "testBio");
		repo.save(author);
		assertTrue(author.getId() > 0);
		Optional<Author> result = repo.findById(author.getId());
		
		assertTrue(result.isPresent());
		assertEquals("testFirstName", result.get().getFirstName());
		assertEquals("testLastName", result.get().getLastName());
		assertEquals("testBio", result.get().getBiography());
	}
	
	@Test
	void test_save_updatedExistingAuthor_whenExistingAuthorRetrievedThenUpdated() {
		Optional<Author> authorOpt = repo.findById(1);
		assertTrue(authorOpt.isPresent());
		
		Author author = authorOpt.get();
		author.setFirstName("test1stName");
		repo.save(author);
		
		Author result = repo.findById(1).get();
		assertEquals("test1stName", result.getFirstName());
	}
	
//	@Test
//	void test_deleteById_removesExistingAuthor_whenValidIdPassedIn() {
//		long before = repo.count();
//		repo.deleteById(1);
//		long after= repo.count();
//		assertEquals(after, (before-1));
//	}
	
	@Test
	void test_findByFirstName_findsCorrectAuthorInAList_whenValidFirstNameIsPassedIn() {
		List<Author> result = repo.findByFirstName("Herman");
		assertTrue(!result.isEmpty());
		assertEquals("Herman", result.get(0).getFirstName());
		assertEquals("Melville", result.get(0).getLastName());
	}
	
	@Test
	void test_findByFirstNameCustomQuery_findsCorrectAuthorInAList_whenValidFirstNameIsPassedIn() {
		List<Author> result = repo.findByFirstNameCustomQuery("Herman");
		assertTrue(!result.isEmpty());
		assertEquals("Herman", result.get(0).getFirstName());
		assertEquals("Melville", result.get(0).getLastName());
	}
	
	@Test
	void test_findByFirstNameAndLastName_findsCorrectAuthorInAList_whenValidFirstNameAndLastNameArePassedIn() {
		List<Author> result = repo.findByFirstNameAndLastName("Herman", "Melville");
		assertTrue(!result.isEmpty());
		assertEquals("Herman", result.get(0).getFirstName());
		assertEquals("Melville", result.get(0).getLastName());
	}
	
	@Test
	void test_searchBiographiesByKeyword_findsAllMatchingAuthors_whenValidKeywordIsPassedIn() {
		List<Author> result = repo.searchBiographiesByKeyword("Software");
		assertEquals(2, result.size());
	}
}






