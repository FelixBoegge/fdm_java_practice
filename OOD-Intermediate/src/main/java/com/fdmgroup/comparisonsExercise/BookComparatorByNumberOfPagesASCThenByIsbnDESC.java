package com.fdmgroup.comparisonsExercise;

import java.util.Comparator;

import com.fdmgroup.comparisonDemo.Person;

public class BookComparatorByNumberOfPagesASCThenByIsbnDESC implements Comparator<Book> {

	@Override
	public int compare(Book book1, Book book2) {
		if (book1.getNumberOfPages() == book2.getNumberOfPages()) {
			return book2.getIsbn() - book1.getIsbn();
		} else {
			return book1.getNumberOfPages() - book2.getNumberOfPages();
		}
	}
	

}
