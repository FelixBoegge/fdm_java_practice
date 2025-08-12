package com.fdmgroup.verification;

import java.util.List;

public class Classroom {

	private Trainer trainer;
	private List<Trainee> trainees;

	public Trainer getTrainer() {
		return trainer;
	}

	public void setTrainer(Trainer trainer) {
		this.trainer = trainer;
	}

	public List<Trainee> getTrainees() {
		return trainees;
	}

	public void setTrainees(List<Trainee> trainees) {
		this.trainees = trainees;
	}

	public void startLesson() {
		this.trainer.teach();
		for (Trainee trainee : trainees) {
			trainee.learn();
		}
	}

	public void endLesson() {
		this.trainer.prepareLesson();
	}

	public void startExam(String topic) {
		this.trainer.inviglateExam(topic);
	}

	public void reviewAllTraineesCode() {
		for (Trainee trainee : this.trainees) {
			this.trainer.reviewTraineeCode(trainee);
		}
	}

}
