package com.fdmgroup.comparisonsExercise;

import java.util.Comparator;

public class BookComparatorByPriceDESC implements Comparator<Book> {

	@Override
	public int compare(Book book1, Book book2) {
		return book2.getPrice() >= book1.getPrice() ? 1 : -1;
	}

}
