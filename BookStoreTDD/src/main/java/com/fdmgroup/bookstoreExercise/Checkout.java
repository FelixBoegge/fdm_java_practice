package com.fdmgroup.bookstoreExercise;

public class Checkout {

	public double calculatePrice(Basket basket) {
		double total = 0.0;
		int numberBooks = basket.getBooksInBasket().size();
		
		for (Book book : basket.getBooksInBasket()) {
			total += book.getPrice();
		}
		double discount = (int) numberBooks / 3;
		if (numberBooks >= 10) {
			discount += 10;
		}
		return total - (total * (discount/100));
	}

}
