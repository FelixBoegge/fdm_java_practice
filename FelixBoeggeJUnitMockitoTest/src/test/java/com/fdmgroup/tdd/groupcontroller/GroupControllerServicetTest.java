package com.fdmgroup.tdd.groupcontroller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class GroupControllerServicetTest {
	
	GroupController controller;
	
	@Mock
	DatabaseReader mockReader;
	
	@Mock
	DatabaseWriter mockWriter;
	
	@Mock
	Trainee mockTrainee1, mockTrainee2, mockTrainee3;
	
	@BeforeEach
	void setup() {
		controller = new GroupController(mockReader, mockWriter);
	}
	
	@Test
	void test_getAllTrainees_returnsEmptyMap_IfNoTraineesAreInTheGroup() {
		Map<String, Trainee> trainees = controller.getAllTrainees();
		assertEquals(0, trainees.size());
		}
	
	@Test
	void test_addTrainee_testIfDatabaseWritersAddTraineeMethodWasCalled() {
		controller.addTrainee(mockTrainee1);
		verify(mockWriter, times(1)).addTrainee(mockTrainee1);
	}
	
	@Test
	void test_getAllTrainees_returnsOneTrainee_IfOneTraineeWasAddedToGroup() {
		Map<String, Trainee> mockTrainees = new HashMap<>();
		mockTrainees.put("name", mockTrainee1);
		when(controller.getAllTrainees()).thenReturn(mockTrainees);
		controller.addTrainee(mockTrainee1);
		Map<String, Trainee> Trainees = controller.getAllTrainees();
		assertEquals(mockTrainees, Trainees);	
	}
	
	@Test
	void test_removeTrainee_testIfDatabaseWritersDeleteTraineeByNameMethodWasCalled() {
		controller.removeTraineeByUsername("name");
		verify(mockWriter, times(1)).deleteTraineeByUsername("name");
	}

	@Test
	void test_getAllTrainees_returnsEmptyMap_AfterOneTraineeWasAddedAndThenRemoved() {
		controller.addTrainee(mockTrainee1);
		controller.removeTraineeByUsername("name");
		Map<String, Trainee> trainees = controller.getAllTrainees();
		assertEquals(0, trainees.size());
	}
}
