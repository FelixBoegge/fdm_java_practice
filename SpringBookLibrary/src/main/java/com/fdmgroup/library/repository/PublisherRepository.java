package com.fdmgroup.library.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.fdmgroup.library.model.Publisher;

public interface PublisherRepository extends JpaRepository<Publisher, Integer> {

	@Query ("SELECT p FROM Publisher p WHERE p.name = :publisherName")
	public List<Publisher> findByName(@Param("publisherName") String publisherName);
	
	@Query ("SELECT p FROM Publisher p WHERE p.address = :publisherAddress")
	public List<Publisher> findByAddress(@Param("publisherAddress") String publisherAddress);
}
