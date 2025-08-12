package com.fdmgroup.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.fdmgroup.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

	Optional<Employee> findByFirstNameAndLastName(String firstName, String lastName);
	
	@Query("SELECT e FROM Employee e WHERE LOWER(CONCAT(e.firstName, e.lastName)) LIKE CONCAT('%', LOWER(:name), '%')")
	List<Employee> findByName(@Param("name") String name);

}
