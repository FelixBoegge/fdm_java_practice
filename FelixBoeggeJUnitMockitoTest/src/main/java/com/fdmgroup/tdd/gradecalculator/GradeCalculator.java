package com.fdmgroup.tdd.gradecalculator;

public class GradeCalculator implements GradCalculatorService {

	@Override
	public String getClassification(double mark) {
		if (mark >= 90) {
			return "distinction";
		} else if (mark >= 80) {
			return "merit";
		} else if (mark >= 75) {
			return "pass";
		} else {
			return "fail";
		}
	}

	

}
