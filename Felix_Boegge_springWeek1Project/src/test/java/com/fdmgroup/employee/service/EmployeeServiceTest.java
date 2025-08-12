package com.fdmgroup.employee.service;

import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import com.fdmgroup.employee.model.Employee;
import com.fdmgroup.employee.repository.EmployeeRepository;

@SpringBootTest
class EmployeeServiceTest {
	
	@Autowired EmployeeService employeeService;
	
	// mock dependencies
	@MockBean EmployeeRepository mockRepo;
	@MockBean Employee mockEmployee;

	// test if repo's findAll() is called upon service's listAll()
	@Test
	void test_listAll_callFindAllFromEmployeeRepository_whenCalled() {
		employeeService.listAll();
		verify(mockRepo).findAll();
	}
	
	// test if repo's save() is called upon service's addEmployee() with all attributes provided
	@Test
	void test_addEmployee_callsSaveFromEmployeeRepository_whenAllAttributesAreProvided() {
		when(mockEmployee.getId()).thenReturn((long) 1);
		when(mockEmployee.getFirstName()).thenReturn("someFirstName");
		when(mockEmployee.getLastName()).thenReturn("someLastName");
		when(mockEmployee.getHireDate()).thenReturn(LocalDate.parse("11-04-2020", DateTimeFormatter.ofPattern("dd-MM-yyyy")));
		when(mockEmployee.getAddress()).thenReturn("someAddress");
		employeeService.addEmployee(mockEmployee);
		verify(mockRepo).save(mockEmployee);	
	}
	
	// test if repo's save() is NOT called upon service's addEmployee(), when firstName is NOT provided
	@Test
	void test_addEmployee_doesNotCallSaveFromRepository_whenFirstNameNotProvided() {
		when(mockEmployee.getFirstName()).thenReturn("");
		employeeService.addEmployee(mockEmployee);
		verify(mockRepo, never()).save(mockEmployee);
	}
	
	// test if repo's findById() is called upon service's getEmployee()
	@Test
	void test_getEmployee_callsFindByIdFromEmployeeRepository_whenIdIsPassedIn() {
		employeeService.getEmployee(1);
		verify(mockRepo).findById(1);
	}
	
	// test if repo's save() is NOT called upon service's updateEmployee(), when employee with specified id does NOT exist
	@Test
	void test_updateEmployee_doesNotCallSaveFromEmployeeRepository_whenEmployeeDoesNotExistInDB () {
		when(mockEmployee.getId()).thenReturn((long) 1);
		when(mockRepo.existsById(1)).thenReturn(false);
		employeeService.updateEmployee(mockEmployee);
		verify(mockRepo, never()).save(mockEmployee);
	}
	
	// test if repo's save() is called upon service's updateEmployee() with all attributes provided
	@Test
	void test_updateEmployee_callsSaveFromEmployeeRepository_whenAllAttributesAreProvided() {
		when(mockEmployee.getId()).thenReturn((long) 1);
		when(mockRepo.existsById(1)).thenReturn(true);
		when(mockEmployee.getFirstName()).thenReturn("someFirstName");
		when(mockEmployee.getLastName()).thenReturn("someLastName");
		when(mockEmployee.getHireDate()).thenReturn(LocalDate.parse("11-04-2020", DateTimeFormatter.ofPattern("dd-MM-yyyy")));
		when(mockEmployee.getAddress()).thenReturn("someAddress");
		employeeService.updateEmployee(mockEmployee);
		verify(mockRepo).save(mockEmployee);
	}
	
	// test if repo's deleteById() is called upon service's deleteEmployee(), both with same id
	@Test
	void test_deleteEmployee_callsDeleteByIdFromEmployeeRepository_whenValidIdIsPassedIn () {
		when(mockEmployee.getId()).thenReturn((long) 1);
		when(mockRepo.existsById(1)).thenReturn(true);
		employeeService.deleteEmployee(1);
		verify(mockRepo).deleteById(1);
	}
	
	// test if repo's findByAddressContainsIgnoreCase() is called upon service's findByAddress(), both with same address
	@Test
	void test_callsfindByAddressContainsIgnoreCaseFromEmployeeRepository_whenFindByAddressIsCalled() {
		employeeService.findByAddress("address");
		verify(mockRepo).findByAddressContainsIgnoreCase("address");
	}
	
	// test if repo's findByFullName() is called upon service's findByFullName(), both with same fullName
	@Test
	void test_callsfindByFullNameContainsIgnoreCaseFromEmployeeRepository_whenFindByFullNameIsCalled() {
		employeeService.findByFullName("fullName");
		verify(mockRepo).findByFullName("fullName");
	}
	
}
