package com.fdmgroup.employee.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.fdmgroup.employee.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	/*
	 * With Spring JPA the following operations are implicitly implemented.
	 * 1 - save
	 * 2 - update
	 * 3 - find all
	 * 4 - find by id
	 * 5 - delete
	 * 
	 * Further we can used derived queries that are constructed by Spring JPA
	 * and custom queries, where the SQL query is individually created
	 */
	
	// derieved queries
	List<Employee> findByAddressContainsIgnoreCase(String address);
	
	// custom queries
	@Query("SELECT e FROM Employee e WHERE LOWER(CONCAT(e.firstName, ' ', e.lastName)) LIKE CONCAT('%', LOWER(:fullName), '%')")
	List<Employee> findByFullName(@Param("fullName") String fullName);

}
