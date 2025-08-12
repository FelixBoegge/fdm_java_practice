package immutableClassesExercise;

import java.util.ArrayList;

public class CompletedClass {
	
	// attributes
	private final String SUBJECT;
	private final Trainer TRAINER;
	private final ArrayList<Trainee> TRAINEES;
	
	// constructor
	public CompletedClass(String subject, Trainer trainer, ArrayList<Trainee> trainees) {
		super();
		SUBJECT = subject;
		TRAINER = trainer;
		
		//Trainer TRAINER = new Trainer(tRAINER.getName());
		
		
		this.TRAINEES = new ArrayList<>();
		for (Trainee trainee : trainees) {
			Trainee cloneTrainee = new Trainee(trainee.getName(), trainee.getSteam(), trainee.getWeek());
			TRAINEES.add(cloneTrainee);
		}
	}
	
	// getters and setters
	public String getSUBJECT() {
		return SUBJECT;
	}

	public Trainer getTRAINER() {
		Trainer cloneTrainer = new Trainer(TRAINER.getName());
		for (String stream : TRAINER.getAllStreams()) {
			cloneTrainer.addStream(stream);
		}
		return cloneTrainer;
	}

	public ArrayList<Trainee> getTRAINEES() {
		return TRAINEES;
	}

}
