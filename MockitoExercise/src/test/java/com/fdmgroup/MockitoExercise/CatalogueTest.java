package com.fdmgroup.MockitoExercise;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CatalogueTest {
	
	Catalogue catalogue;
	
	@Mock
	Book mockBook1, mockBook2, mockBook3;
	
	@Mock
	ReadItemCommand mockReadItemCommand;
	
	@Mock
	WriteItemCommand mockWriteItemCommand;
	
	@BeforeEach
	void setup() throws Exception {
		catalogue = new Catalogue(mockReadItemCommand, mockWriteItemCommand);
	}

	//1
	@Test
	public void getAllBooks_ReturnsEmptyBookList_IfNoBooksAreInTheCatalogue() {
		List<Book> books = catalogue.getAllBooks();
		assertEquals(0, books.size());	
	}
	
	//2
	@Test
	public void getAllBooks_CallsReadAllMethodOfReadItemCommand_WhenCalled() {
		catalogue.getAllBooks();
		verify(mockReadItemCommand, times(1)).readAll();
	}
	
	//3
	@Test
	public void getAllBooks_ReturnsListOfBooksItReceivesFromReadAllMethodOfReadItemCommand_WhenCalled() {
		List<Book> mockBooks = new ArrayList<Book>(Arrays.asList(mockBook1, mockBook2));
		when(mockReadItemCommand.readAll()).thenReturn(mockBooks);
		List<Book> returnedBookList = catalogue.getAllBooks();
		assertEquals(mockBooks, returnedBookList);
	}
	
	//4
	@Test
	public void addBook_CallsInsertItemMethodOfWriteItemCommand_WhenCalled() {
		catalogue.addBook(mockBook1);
		verify(mockWriteItemCommand, times(1)).insertItem(mockBook1);
	}
	
	//5
	@Test
	public void addBooks_CallsInsertItemMethodOfWriteItemCommandTwice_WhenCalledWithTwoBooks() {
		List<Book> mockBooks = new ArrayList<Book>(Arrays.asList(mockBook1, mockBook2));
		catalogue.addBooks(mockBooks);
		verify(mockWriteItemCommand, times(2)).insertItem(any(Book.class));
	}
	
	//6
	@Test
	public void getBook_returnsBookWithISBN123_whenCalledWithArgument123() {
		String isbn = "1234";
		when(mockReadItemCommand.getItem(isbn)).thenReturn(mockBook1);
		when(mockBook1.getIsbn()).thenReturn(isbn);
		Book book = catalogue.getBook(isbn);
		assertEquals(isbn, book.getIsbn());
	}
	
	//7
	@Test
	public void deleteBook_callWriteItemCommandsDeleteItemWithBook_WhenCalledWithSameBook() {
		catalogue.deleteBook(mockBook1);
		verify(mockWriteItemCommand, times(1)).deleteItem(mockBook1);
	}
	
	//8
	@Test
	public void deleteAllBooks_callsWriteItemCommandsdeleteAllItemsMethod() {
		List<Book> mockBooks = new ArrayList<Book>(Arrays.asList(mockBook1, mockBook2, mockBook3));
		when(mockReadItemCommand.readAll()).thenReturn(mockBooks);
		catalogue.deleteAllBooks();
		verify(mockReadItemCommand).readAll();
		verify(mockWriteItemCommand, times(3)).deleteItem(any(Book.class));
	}
	

}
