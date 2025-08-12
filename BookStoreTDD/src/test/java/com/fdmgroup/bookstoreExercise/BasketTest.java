package com.fdmgroup.bookstoreExercise;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BasketTest {
	
	Basket basket;
	Book book1, book2;

	@BeforeEach
	void setup() {
		basket = new Basket();													// Arrange
		book1 = new Book();														// Arrange
		book2 = new Book();														// Arrange
	}

	@Test
	void test_GetBooksInBasket_ReturnsEmptyBookList_IfNoBooksHaveBeenAdded() {
		List<Book> returnedBooks = basket.getBooksInBasket();					// Act
		assertEquals(0, returnedBooks.size());									// Assert
	}
	
	@Test
	void test_GetBooksInBasket_ReturnsArrayOfLengthOne_AfterAddBookMethodIsCalledWithOneBook() {
		basket.addBook(book1);													// Act
		assertEquals(1, basket.getBooksInBasket().size());						// Assert
	}
	
	@Test
	void test_GetBooksInBasket_ReturnsArrayOfLengthTwo_AfterAddBookMethodIsCalledTwiceWithOneBook() {
		basket.addBook(book1);													// Act
		basket.addBook(book2);													// Act
		assertEquals(2, basket.getBooksInBasket().size());						// Assert
	}

	

}
