package com.fdmgroup.comparisonsExercise;

import java.util.Comparator;

public class BookComparatorByNumberOfPagesASC implements Comparator<Book> {

	@Override
	public int compare(Book book1, Book book2) {
		return book1.getNumberOfPages() - book2.getNumberOfPages();
	}

}
