package com.fdmgroup.comparisonsExercise;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Runner {

	public static void main(String[] args) {

		Book book1 = new Book("Learn Java", 45678, 19.99, 500, 4.3);
		Book book2 = new Book("Learn UNIX", 45432, 17.50, 650, 3.9);
		Book book3 = new Book("Learn SQL", 87956, 9.75, 220, 4.4);
		Book book4 = new Book("Learn Agile", 35367, 25.50, 500, 4.4);
		Book book5 = new Book("Learn React", 55676, 28.75, 490, 4.8);
		Book book6 = new Book("Learn JavaScript", 34343, 14.99, 300, 4.4);
		Book book7 = new Book("Learn Python", 65767, 27.25, 500, 4.1);
		List<Book> books = new ArrayList<>(Arrays.asList(book1, book2, book3, book4, book5, book6, book7));

		// default
		System.out.println("Unsorted:");
		System.out.println("---------");
		printDetails(books);
		System.out.println("______________________________________________________");

		// exercise 1.2 | 1.
		Collections.sort(books, new BookComparatorByNumberOfPagesASC());
		System.out.println("Sorted by number of pages ascending:");
		System.out.println("---------");
		printDetails(books);
		System.out.println("______________________________________________________");

		// exercise 1.2 | 2.
		Collections.sort(books, new BookComparatorByTitleASC());
		System.out.println("Sorted by title ascending:");
		System.out.println("---------");
		printDetails(books);
		System.out.println("______________________________________________________");

		// exercise 1.2 | 3.
		Collections.sort(books, new BookComparatorByPriceDESC());
		System.out.println("Sorted by price descending:");
		System.out.println("---------");
		printDetails(books);
		System.out.println("______________________________________________________");

		// exercise 1.2 | 4.
		Collections.sort(books, new BookComparatorByNumberOfPagesASCThenByIsbnDESC());
		System.out.println("Sorted by number of pages ascending then by ISBN descending:");
		System.out.println("---------");
		printDetails(books);
		System.out.println("______________________________________________________");

		// exercise 1.2 | 5.
		Collections.sort(books, new BookComparatorByRatingDESCThenByPriceASC());
		System.out.println("Sorted by rating descending then by price ascending:");
		System.out.println("---------");
		printDetails(books);
		System.out.println("______________________________________________________");

		// exercise 1.4
		Set<Book> setOfBooks = new TreeSet<>(new BookComparatorByRatingDESCThenByPriceASC());
		setOfBooks.add(book1);
		setOfBooks.add(book2);
		setOfBooks.add(book3);
		setOfBooks.add(book4);
		setOfBooks.add(book5);
		setOfBooks.add(book6);
		setOfBooks.add(book7);
		System.out.println("TreeSet sorted by rating descending then by price ascending:");
		System.out.println("---------");
		printDetails(setOfBooks);
		System.out.println("______________________________________________________");

	}

	static void printDetails(Collection<Book> books) {
		for (Book book : books) {
			System.out.println(book.getTitle() + " - " + book.getIsbn() + " - " + book.getPrice() + " - "
					+ book.getNumberOfPages() + " - " + book.getRating());
		}
	}

}
