package com.fdmgroup.library.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.fdmgroup.library.model.Publisher;

@DataJpaTest
class PublisherRepositoryTest {

	@Autowired
	private PublisherRepository repo;
	
	@Test
	void test_getByName_returnsPublisherWithName_whenNameIsPassed() {
		List<Publisher> result = repo.findByName("Springer");
		assertEquals("Springer", result.get(0).getName());
	}
	
	@Test
	void test_findByAddress_returnsAllPublishersWithAddress_whenAddressIsPassed() {
		List<Publisher> result = repo.findByAddress("Main Square 14");
		assertEquals("Springer", result.get(0).getName());
	}

}
