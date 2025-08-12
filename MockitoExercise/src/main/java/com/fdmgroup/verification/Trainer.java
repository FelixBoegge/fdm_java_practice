package com.fdmgroup.verification;

public interface Trainer {

	public void teach();
	public void prepareLesson();
	public void inviglateExam(String topic);
	public void reviewTraineeCode(Trainee trainee);
}
