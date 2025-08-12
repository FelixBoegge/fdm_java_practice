package com.fdmgroup.library.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.fdmgroup.library.model.Category;

@DataJpaTest
class CategoryRepositoryTest {
	
	@Autowired
	private CategoryRepository repo;

	@Test
	void test_findByKeyword_findAllCategoriesThatContainKeyword_WhenKeywordIsPassed() {
		List<Category> result = repo.findByKeyword("Horror");
		assertEquals(2, result.size());
	}

}
