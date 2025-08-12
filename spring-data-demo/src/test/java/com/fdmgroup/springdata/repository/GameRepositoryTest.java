package com.fdmgroup.springdata.repository;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;


import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.fdmgroup.springdata.model.Game;

@DataJpaTest
class GameRepositoryTest {
	
	@Autowired GameRepository repo;

	@Test
	void test_findByPublisherContainsIgnoreCase_findsListofGames_whenPublisherIsPassed() {
		List<Game> result= repo.findByPublisherContainsIgnoreCase("Capcom");
		assertTrue(!result.isEmpty());
		assertEquals(2, result.size());
		
	}

}
