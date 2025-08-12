package com.fdmgroup.MockitoExtraExercise;

import java.util.List;

public class SalaryManager {

	public void increaseSalary(Employee employee, double raiseInPercent) {
		int salary = employee.getSalary();
		int increase = (int) (salary * raiseInPercent / 100);
		salary += increase;
		employee.setSalary(salary);
	}

	public void incraseDepartmentSalaries(Department department, double raiseInPercent) {
		List<Employee> employees = department.getEmployees();
		
		for (Employee employee : employees) {
			increaseSalary(employee, raiseInPercent);
		}
	}

}
