package com.fdmgroup.bookstoreExercise;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CheckoutTest {
	
	Basket basket;
	Checkout checkout;
	Book book1, book2, book3, book4, book5, book6, book7, book8, book9, book10;
	
	@BeforeEach
	void setup() {
		basket = new Basket();
		checkout = new Checkout();
		book1 = new Book();
		book2 = new Book();
		book3 = new Book();
		book4 = new Book();
		book5 = new Book();
		book6 = new Book();
		book7 = new Book();
		book8 = new Book();
		book9 = new Book();
		book10 = new Book();

	}

	@Test
	public void test_CalculatePrice_ReturnsDoubleZeroPointZeroWhenPassedAnEmptyBasket() {
		double price = checkout.calculatePrice(basket);
		assertEquals(0.0, price);
	}
	
	@Test
	public void test_CalculatePrice_ReturnsPriceOfBookInBasket_WhenPassedBasketWithOneBook() {
		basket.addBook(book1);
		checkout.calculatePrice(basket);
		assertEquals(25.99, checkout.calculatePrice(basket));
	}
	
	@Test
	public void test_CalculatePrice_ReturnsPriceOfBookInBasket_WhenPassedBasketWithTwoBook() {
		basket.addBook(book1);
		basket.addBook(book2);
		checkout.calculatePrice(basket);
		assertEquals(51.98, checkout.calculatePrice(basket));
	}
	
	@Test
	public void test_CalculatePrice_ReturnsPriceOfBookInBasket_WhenPassedBasketWithThreeBook() {
		basket.addBook(book1);
		basket.addBook(book2);
		basket.addBook(book3);
		checkout.calculatePrice(basket);
		assertEquals(77.19, checkout.calculatePrice(basket), 0.01);
	}
	
	@Test
	public void test_CalculatePrice_ReturnsPriceOfBookInBasket_WhenPassedBasketWithSevenBook() {
		basket.addBook(book1);
		basket.addBook(book2);
		basket.addBook(book3);
		basket.addBook(book4);
		basket.addBook(book5);
		basket.addBook(book6);
		basket.addBook(book7);
		checkout.calculatePrice(basket);
		assertEquals(178.29, checkout.calculatePrice(basket), 0.01);
	}
	
	@Test
	public void test_CalculatePrice_ReturnsPriceOfBookInBasket_WhenPassedBasketWithTenBook() {
		basket.addBook(book1);
		basket.addBook(book2);
		basket.addBook(book3);
		basket.addBook(book4);
		basket.addBook(book5);
		basket.addBook(book6);
		basket.addBook(book7);
		basket.addBook(book8);
		basket.addBook(book9);
		basket.addBook(book10);
		checkout.calculatePrice(basket);
		assertEquals(226.11, checkout.calculatePrice(basket), 0.01);
	}


}
