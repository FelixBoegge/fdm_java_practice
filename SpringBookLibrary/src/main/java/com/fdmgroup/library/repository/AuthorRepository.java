package com.fdmgroup.library.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.fdmgroup.library.model.Author;

public interface AuthorRepository extends JpaRepository<Author, Integer> {

	public List<Author> findByFirstName(String firstName);
	
	@Query ("SELECT a FROM Author a WHERE a.firstName = :input")
	public List<Author> findByFirstNameCustomQuery(@Param("input") String input);
	
	public List<Author> findByFirstNameAndLastName(String firstName, String lastName);
	
	public Optional<Author> findFirstByFirstName(String firstName);
	
	@Query ("SELECT a FROM Author a WHERE lower(a.biography) LIKE concat('%', lower(:keyword), '%')")
	public List<Author> searchBiographiesByKeyword(@Param("keyword") String keyword);
	
	@Query ("SELECT a FROM Author a WHERE "
			+ "lower(a.firstName) LIKE concat('%', lower(:keyword), '%') "
			+ "OR lower(a.lastName) LIKE concat('%', lower(:keyword), '%') "
			+ "OR lower(a.biography) LIKE concat('%', lower(:keyword), '%')")
	public List<Author> searchAuthor(@Param("keyword") String keyword);

}