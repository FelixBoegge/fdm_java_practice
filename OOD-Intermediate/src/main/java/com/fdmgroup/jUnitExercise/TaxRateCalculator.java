package com.fdmgroup.jUnitExercise;

public class TaxRateCalculator {

	public int calculateTaxRate(int salary) {
		if (salary > 150_000) {
			return 45;
		} else if (salary > 50_000) {
			return 40;
		} else if (salary > 12500) {
			return 20;
		} else {
			return 0;
		}
	}

}
