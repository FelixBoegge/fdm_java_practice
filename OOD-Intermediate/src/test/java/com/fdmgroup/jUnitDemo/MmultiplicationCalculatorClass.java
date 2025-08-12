package com.fdmgroup.jUnitDemo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MmultiplicationCalculatorClass {
	
	MultiplicationCalculator calculator;
	
	@BeforeEach
	void setUp() {
		calculator = new MultiplicationCalculator();							// Arrange
	}
	
	@Test
	void test_multiplyByTwo_returnsZero_whenZeroPassedAsArgument() {
		int result = calculator.multiplyByTwo(0);								// Act
		assertEquals(0, result);												// Assert
	}
	
	@Test
	void test_multiplyByTwo_returnsFour_whenTwoPassedAsArgument() {
		int result = calculator.multiplyByTwo(2);								// Act
		assertEquals(4, result);												// Assert
	}
	
	@Test
	void tet_multiplyByTwo_returnsMinusTen_whenMinusFivePassedAsArgument() {
		int result = calculator.multiplyByTwo(-5);								// Act
		assertEquals(-10, result);												// Assert
	}
	
}
