package com.fdmgroup.MockitoStubbingExercise2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TestCompanyFinanceCalculator {
	
	@Mock
	Department mockDepartment;
	
	@Mock
	Employee mockEmployee1;
	
	@Mock
	Employee mockEmployee2;
	
	@Mock
	Employee mockEmployee3;
	
	CompanyFinanceCalculator calculator;
	
	@Test
	void test_calculateDepartmentWageBill_returns90k_whenDepartmentWithEmployeesEarning30kAnd60kPassedIn() {
		CompanyFinanceCalculator calculator = new CompanyFinanceCalculator();
		when(mockEmployee1.getSalary()).thenReturn(30000);
		when(mockEmployee2.getSalary()).thenReturn(60000);
		List<Employee> employees = new ArrayList<Employee>();
		employees.add(mockEmployee1);
		employees.add(mockEmployee2);
		mockDepartment.addEmployees(mockEmployee1);
		mockDepartment.addEmployees(mockEmployee2);
		when(mockDepartment.getAllEmployees()).thenReturn(employees);
		
		int wage = calculator.calculateDepartmentWageBill(mockDepartment);
		
		assertEquals(90000, wage);
	}
	
	@Test
	void test_calculateDepartmentWageBill_returns230k_whenDepartmentWithEmployeesEarning50kAnd60kAnd120kPassedIn() {
		CompanyFinanceCalculator calculator = new CompanyFinanceCalculator();
		when(mockEmployee1.getSalary()).thenReturn(50000);
		when(mockEmployee2.getSalary()).thenReturn(60000);
		when(mockEmployee3.getSalary()).thenReturn(120000);
		List<Employee> employees = new ArrayList<Employee>();
		employees.add(mockEmployee1);
		employees.add(mockEmployee2);
		employees.add(mockEmployee3);
		when(mockDepartment.getAllEmployees()).thenReturn(employees);

		int wage = calculator.calculateDepartmentWageBill(mockDepartment);
		
		assertEquals(230000, wage);

	}
	
}
