package com.fdmgroup.employee.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.fdmgroup.employee.model.Employee;

@DataJpaTest
class EmployeeRepositoryTest {
	
	@Autowired EmployeeRepository repo;
	
	@BeforeEach
	void setup() {
		repo.save(new Employee(
				"someFirstName",
				"someLastName",
				LocalDate.parse("20-04-1987", DateTimeFormatter.ofPattern("dd-MM-yyyy")),
				"someAddress"));
	}

	@Test
	void test_findByAddressContainsIgnoreCase_findsListOfEmployees_whenAddressIsPassed() {
		List<Employee> result = repo.findByAddressContainsIgnoreCase("address");
		assertTrue(!result.isEmpty());
		assertEquals(1, result.size());
	}
	
	@Test
	void test_findByFullName_findsListOfEmployees_whenFullNameIsPassed() {
		List<Employee> result = repo.findByFullName("someFirstName somelast");
		assertTrue(!result.isEmpty());
		assertEquals(1, result.size());
	}

}
