package com.fdmgroup.stubbingExercise;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TestRectangleStatistics {

	@Mock
	Rectangle mockRectangle = mock(Rectangle.class);
	
	RectangleStatistics rectangleStatistics = new RectangleStatistics();

	
	@Test
	void test_calculateArea_return20_whenRectangleWithWidth4AndLength5PassedIn() {
		when(mockRectangle.getWidth()).thenReturn(4);
		when(mockRectangle.getLength()).thenReturn(5);
		int result = rectangleStatistics.calculateArea(mockRectangle);
		assertEquals(20, result);
	}
	
	@Test
	void test_calculateArea_return35_whenRectangleWithWidt54AndLength7PassedIn() {
		when(mockRectangle.getWidth()).thenReturn(5);
		when(mockRectangle.getLength()).thenReturn(7);
		int result = rectangleStatistics.calculateArea(mockRectangle);
		assertEquals(35, result);
	}
	
	@Test
	void test_calculateCircumference_return22_whenRectangleWithWidth3AndLength8PassedIn() {
		when(mockRectangle.getWidth()).thenReturn(3);
		when(mockRectangle.getLength()).thenReturn(8);
		int result = rectangleStatistics.calculateCircumference(mockRectangle);
		assertEquals(22, result);
	}

	@Test
	void test_calculateCircumference_return60_whenRectangleWithWidth10AndLength20PassedIn() {
		when(mockRectangle.getWidth()).thenReturn(10);
		when(mockRectangle.getLength()).thenReturn(20);
		int result = rectangleStatistics.calculateCircumference(mockRectangle);
		assertEquals(60, result);
	}
	
}
