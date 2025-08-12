package com.fdmgroup.springdata.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.fdmgroup.springdata.model.Game;

/*
 * With Spring JPA we have the following operations implicitly implemented.
 * 
 * 1 - save
 * 2 - update
 * 3 - find all
 * 4 - find by id
 * 5 - delete
 */
public interface GameRepository extends JpaRepository<Game, Integer> {
	// Derived Queries
	Optional<Game> findByName(String name);
	List<Game> findByPublisherContainsIgnoreCase(String publisher);
	
	// Custom Queries
	@Query("SELECT g FROM Game g WHERE g.price < :givenPrice")
	List<Game> listAllByPriceLessThan(@Param("givenPrice") double price);
}
