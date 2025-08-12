package com.fdmgroup.jUnitExercise;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class testCalculateTaxRate {
	
	TaxRateCalculator calculator;
	
	@BeforeEach
	void setup() {
		calculator = new TaxRateCalculator();
	}
	
	@Test
	void test_taxRateCalculator_returns0percent_ifSalaryIs0() {
		int salary = 0;
		int taxRate = calculator.calculateTaxRate(salary);
		assertEquals(0, taxRate);
	}
	
	@Test
	void test_taxRateCalculator_returns0percent_ifSalaryIs12_500() {
		int salary = 12_500;
		int taxRate = calculator.calculateTaxRate(salary);
		assertEquals(0, taxRate);
	}
	
	@Test
	void test_taxRateCalculator_returns20percent_ifSalaryIs12_501() {
		int salary = 12_501;
		int taxRate = calculator.calculateTaxRate(salary);
		assertEquals(20, taxRate);
	}
	
	@Test
	void test_taxRateCalculator_returns20percent_ifSalaryIs50_000() {
		int salary = 50_000;
		int taxRate = calculator.calculateTaxRate(salary);
		assertEquals(20, taxRate);
	}
	@Test
	void test_taxRateCalculator_returns40percent_ifSalaryIs50_001() {
		int salary = 50_001;
		int taxRate = calculator.calculateTaxRate(salary);
		assertEquals(40, taxRate);
	}
	
	@Test
	void test_taxRateCalculator_returns40percent_ifSalaryIs150_000() {
		int salary = 150_000;
		int taxRate = calculator.calculateTaxRate(salary);
		assertEquals(40, taxRate);
	}
	
	@Test
	void test_taxRateCalculator_returns45percent_ifSalaryIs150_001() {
		int salary = 150_001;
		int taxRate = calculator.calculateTaxRate(salary);
		assertEquals(45, taxRate);
	}

}
