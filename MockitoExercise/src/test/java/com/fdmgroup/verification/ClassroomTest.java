package com.fdmgroup.verification;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ClassroomTest {

	Classroom classroom;
	
	@Mock
	Trainer mockTrainer;
	
	@Mock
	Trainee mockTrainee1, mockTrainee2, mockTrainee3, mockTrainee4, mockTrainee5;
	
	@BeforeEach
	void setup() {
		classroom = new Classroom();
		classroom.setTrainer(mockTrainer);
		List<Trainee> threeTrainees = new ArrayList<>(Arrays.asList(mockTrainee1, mockTrainee2, mockTrainee3));
		List<Trainee> fiveTrainees = new ArrayList<>(Arrays.asList(mockTrainee1, mockTrainee2, mockTrainee3, mockTrainee4, mockTrainee5));
		classroom.setTrainees(threeTrainees);
	}
	
	@Test
	void test_startLesson_callsTrainersTeach_IfClassroomsStartLessonIsCalled() {
		classroom.startLesson();
		verify(mockTrainer, times(1)).teach();
	}
	
	@Test
	void test_endLesson_callsTrainersPrepareLesson_IfClassroomsEndLessonIsCalled() {
		classroom.endLesson();
		verify(mockTrainer, times(1)).prepareLesson();
	}
	
	@Test
	void test_startExam_callsTrainersInvigilateExam_IfClassroomsStartExamIsCalled() {
		classroom.startExam("Gentrification of European Cities");
		verify(mockTrainer, times(1)).inviglateExam("Gentrification of European Cities");
	}
	
	@Test
	void test_callsTrainersReviewTraineeCodeThreeTimes_IfClassroomsReviewAllTraineesCodeIsCalledOn3Trainees() {
		List<Trainee> threeTrainees = new ArrayList<>(Arrays.asList(mockTrainee1, mockTrainee2, mockTrainee3));
		classroom.setTrainees(threeTrainees);
		classroom.reviewAllTraineesCode();
		verify(mockTrainer, times(1)).reviewTraineeCode(mockTrainee1);
		verify(mockTrainer, times(1)).reviewTraineeCode(mockTrainee2);
		verify(mockTrainer, times(1)).reviewTraineeCode(mockTrainee3);
	}
	
	@Test
	void test_callsTrainersReviewTraineeCodeFiveTimes_IfClassroomsReviewAllTraineesCodeIsCalledOn5Trainees() {
		List<Trainee> fiveTrainees = new ArrayList<>(Arrays.asList(mockTrainee1, mockTrainee2, mockTrainee3, mockTrainee4, mockTrainee5));
		classroom.setTrainees(fiveTrainees);
		classroom.reviewAllTraineesCode();
		verify(mockTrainer, times(1)).reviewTraineeCode(mockTrainee1);
		verify(mockTrainer, times(1)).reviewTraineeCode(mockTrainee2);
		verify(mockTrainer, times(1)).reviewTraineeCode(mockTrainee3);
		verify(mockTrainer, times(1)).reviewTraineeCode(mockTrainee4);
		verify(mockTrainer, times(1)).reviewTraineeCode(mockTrainee5);
	}
	
	@Test
	void test_callsTraineesLearnThreeTimes_IfClassroomsStartLessonIsCalledOn3Trainees() {
		List<Trainee> threeTrainees = new ArrayList<>(Arrays.asList(mockTrainee1, mockTrainee2, mockTrainee3));
		classroom.setTrainees(threeTrainees);
		classroom.startLesson();
		verify(mockTrainee1, times(1)).learn();
		verify(mockTrainee2, times(1)).learn();
		verify(mockTrainee3, times(1)).learn();
	}
	
	@Test
	void test_callsTraineesLearnFiveTimes_IfClassroomsStartLessonIsCalledOn5Trainees() {
		List<Trainee> fiveTrainees = new ArrayList<>(Arrays.asList(mockTrainee1, mockTrainee2, mockTrainee3, mockTrainee4, mockTrainee5));
		classroom.setTrainees(fiveTrainees);
		classroom.startLesson();
		verify(mockTrainee1, times(1)).learn();
		verify(mockTrainee2, times(1)).learn();
		verify(mockTrainee3, times(1)).learn();
		verify(mockTrainee4, times(1)).learn();
		verify(mockTrainee5, times(1)).learn();
	}
}
