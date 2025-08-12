package com.fdmgroup.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.model.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {

	Optional<Book> findByTitleAndEdition(String title, String edition);

	
	
}
