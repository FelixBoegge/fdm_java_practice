package com.fdmgroup.library.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.fdmgroup.library.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

	@Query ("SELECT c FROM Category c WHERE lower(c.categoryType) LIKE concat('%', lower(:keyword), '%')")
	public List<Category> findByKeyword(@Param("keyword") String keyword);
}
