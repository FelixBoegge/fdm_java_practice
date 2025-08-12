package com.fdmgroup.MockitoExtraExercise;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TestSalaryManager {

	SalaryManager salaryManager;
	
	@Mock
	Employee mockEmployee1, mockEmployee2, mockEmployee3;
	
	@Mock
	Department mockDepartment;
	
	@BeforeEach
	void setup() throws Exception {
		salaryManager = new SalaryManager();
	}
	
	// A1
	@Test
	void test_increaseSalary_callsGetSalaryMethod_WhenEmployeePassedIn() {
		salaryManager.increaseSalary(mockEmployee1, 6.0);
		verify(mockEmployee1, times(1)).getSalary();
	}
	
	// A2
	@Test
	void test_increaseSalary_callsSetSalaryWith110000_WhenSalaryIs100000AndPercentIs10(){
		when(mockEmployee1.getSalary()).thenReturn(100000);
		salaryManager.increaseSalary(mockEmployee1, 10.0);
		verify(mockEmployee1).setSalary(110000);
	}
	
	// A3
	@Test
	void test_increaseSalary_callsSetSalaryWith78750_WhenSalaryIs75000AndPercentIs5(){
		when(mockEmployee1.getSalary()).thenReturn(75000);
		salaryManager.increaseSalary(mockEmployee1, 5.0);
		verify(mockEmployee1).setSalary(78750);
	}
	
	// B1
	@Test
	void test_increaseDepartmentSalaries_callsGetEmployees_whenDepartmentPassedIn() {
		salaryManager.incraseDepartmentSalaries(mockDepartment, 15.0);
		verify(mockDepartment, times(1)).getEmployees();
	}
	
	// B2
	@Test
	void test_increaseDepartmentSalaries_callsGetSalaryTwice_WhenDepartmentWith2EmployeesPassedIn(){
		List<Employee> mockEmployees = new ArrayList<>(Arrays.asList(mockEmployee1, mockEmployee2));
		when(mockDepartment.getEmployees()).thenReturn(mockEmployees);
		salaryManager.incraseDepartmentSalaries(mockDepartment, 8.0);
		verify(mockEmployee1, times(1)).getSalary();
		verify(mockEmployee2, times(1)).getSalary();
	}
	
	// B3
	@Test
	void test_increaseDepartmentSalaries_callsGetSalaryThriceTimes_WhenDepartmentWith3EmployeesPassedIn(){
		List<Employee> mockEmployees = new ArrayList<>(Arrays.asList(mockEmployee1, mockEmployee2, mockEmployee3));
		when(mockDepartment.getEmployees()).thenReturn(mockEmployees);
		salaryManager.incraseDepartmentSalaries(mockDepartment, 8.0);
		verify(mockEmployee1, times(1)).getSalary();
		verify(mockEmployee2, times(1)).getSalary();
		verify(mockEmployee3, times(1)).getSalary();
	}
	
	// B4
	@Test
	void test_increaseDepartmentSalaries_callsSetSalaryTwiceWithCorrectVals_ForDeptWith2Employees(){
		List<Employee> mockEmployees = new ArrayList<>(Arrays.asList(mockEmployee1, mockEmployee2));
		when(mockDepartment.getEmployees()).thenReturn(mockEmployees);
		when(mockEmployee1.getSalary()).thenReturn(100000);
		when(mockEmployee2.getSalary()).thenReturn(50000);
		salaryManager.incraseDepartmentSalaries(mockDepartment, 1.0);
		verify(mockEmployee1).setSalary(101000);
		verify(mockEmployee2).setSalary(50500);
	}
	
	// B5
	@Test
	void test_increaseDepartmentSalaries_callsSetSalaryThriceWithCorrectVals_ForDeptWith3Employees(){
		List<Employee> mockEmployees = new ArrayList<>(Arrays.asList(mockEmployee1, mockEmployee2, mockEmployee3));
		when(mockDepartment.getEmployees()).thenReturn(mockEmployees);
		when(mockEmployee1.getSalary()).thenReturn(100000);
		when(mockEmployee2.getSalary()).thenReturn(50000);
		when(mockEmployee3.getSalary()).thenReturn(200000);
		salaryManager.incraseDepartmentSalaries(mockDepartment, 3.0);
		verify(mockEmployee1).setSalary(103000);
		verify(mockEmployee2).setSalary(51500);
		verify(mockEmployee3).setSalary(206000);
	}



}
