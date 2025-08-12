package com.fdmgroup.library.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.fdmgroup.library.model.BookReview;

@DataJpaTest
class BookReviewRepositoryTest {
	
	@Autowired
	private BookReviewRepository repo;

	@Test
	void test_findWithHigherRating_returnsAllBookReviewsHigherThanCertainValue_whenCertainValueIsPassed() {
		List<BookReview> result = repo.findWithHigherRating("3");
		assertEquals(2, result.size());
	}
	
	@Test
	void test_findWithLowerRating_returnsAllBookReviewsLowerThanCertainValue_whenCertainValueIsPassed() {
		List<BookReview> result = repo.findWithLowerRating("3");
		assertEquals(1, result.size());
	}
	
	@Test
	void test_findByRating_returnsAllBookReviewWithCertainValue_whenCertainValueIsPassed() {
		List<BookReview> result = repo.findByRating("3");
		assertEquals(1, result.size());
	}
	
	@Test
	void test_findBookRiviewsContainingKeyword_returnsAllBookReviewsWithKeywordInContent_whenKeywordIsPassed() {
		List<BookReview> result = repo.findBookReviewsContainingKeyword("book");
		assertEquals(3, result.size());
	}

}
