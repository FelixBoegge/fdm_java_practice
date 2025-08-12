package com.fdmgroup.tdd.gradecalculator;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GradeCalculatorServiceTest {
	
	GradeCalculator calculator;
	
	@BeforeEach
	void setup() {
		calculator = new GradeCalculator();
	}
	
	@Test
	void test_GradeCalculator_ReturnsFail_IfMarkIs0() {
		int mark = 0;
		String classification = calculator.getClassification(mark);
		assertEquals("fail", classification);
	}

	@Test
	void test_GradeCalculator_ReturnsFail_IfMarkIs74() {
		int mark = 74;
		String classification = calculator.getClassification(mark);
		assertEquals("fail", classification);
	}
	
	@Test
	void test_GradeCalculator_ReturnsPass_IfMarkIs75() {
		int mark = 75;
		String classification = calculator.getClassification(mark);
		assertEquals("pass", classification);
	}
	
	@Test
	void test_GradeCalculator_ReturnsPass_IfMarkIs79() {
		int mark = 79;
		String classification = calculator.getClassification(mark);
		assertEquals("pass", classification);
	}
	
	@Test
	void test_GradeCalculator_ReturnsMerit_IfMarkIs80() {
		int mark = 80;
		String classification = calculator.getClassification(mark);
		assertEquals("merit", classification);
	}
	
	@Test
	void test_GradeCalculator_ReturnsMerit_IfMarkIs89() {
		int mark = 89;
		String classification = calculator.getClassification(mark);
		assertEquals("merit", classification);
	}
	
	@Test
	void test_GradeCalculator_ReturnsDistinction_IfMarkIs90() {
		int mark = 90;
		String classification = calculator.getClassification(mark);
		assertEquals("distinction", classification);
	}
	
	@Test
	void test_GradeCalculator_ReturnsDistinction_IfMarkIs100() {
		int mark = 100;
		String classification = calculator.getClassification(mark);
		assertEquals("distinction", classification);
	}
}
