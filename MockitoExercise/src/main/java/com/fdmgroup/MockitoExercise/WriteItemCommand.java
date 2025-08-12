package com.fdmgroup.MockitoExercise;

public interface WriteItemCommand {

	void insertItem(Book book);
	void deleteItem(Book book);

}
