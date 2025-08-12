package com.fdmgroup.library.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.fdmgroup.library.model.BookReview;

public interface BookReviewRepository extends JpaRepository<BookReview, Integer> {

	@Query ("SELECT br FROM BookReview br WHERE br.rating > :score")
	public List<BookReview> findWithHigherRating(@Param("score") String score);
	
	@Query ("SELECT br FROM BookReview br WHERE br.rating < :score")
	public List<BookReview> findWithLowerRating(@Param("score") String score);
	
	@Query ("SELECT br FROM BookReview br WHERE br.rating = :score")
	public List<BookReview> findByRating(@Param("score") String score);
	
	@Query ("SELECT br FROM BookReview br WHERE lower(br.content) LIKE concat('%', lower(:keyword), '%')")
	public List<BookReview> findBookReviewsContainingKeyword(@Param("keyword") String keyword);
}
