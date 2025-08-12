package com.fdmgroup.comparisonsExercise;

import java.util.Comparator;

public class BookComparatorByRatingDESCThenByPriceASC implements Comparator<Book> {

	@Override
	public int compare(Book book1, Book book2) {
		if (book1.getRating() == book2.getRating()) {
			return book1.getPrice() >= book2.getPrice() ? 1 : -1;
		} else {
			return book2.getRating() >= book1.getRating() ? 1 : -1;
		}
	}
}
