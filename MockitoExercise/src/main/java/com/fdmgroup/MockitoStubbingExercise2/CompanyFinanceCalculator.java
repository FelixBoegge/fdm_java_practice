package com.fdmgroup.MockitoStubbingExercise2;

public class CompanyFinanceCalculator {

	public int calculateDepartmentWageBill(Department department) {
		int wage = 0;
		for (Employee employee : department.getAllEmployees()) {
			wage += employee.getSalary();
		}
		return wage;
	}

}
