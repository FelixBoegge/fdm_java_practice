import java.util.ArrayList;

public class Runner2 {

	public static void main(String[] args) {
		Classroom classroom = new Classroom("Classroom1", 5);
		
		// setter injection
		Trainer trainer = new Trainer("Kyle");
		trainer.setSubject("Java");
		classroom.setTrainer(trainer);
		
		// constructor injections
		Classroom classroom2 = new Classroom("Classroom2", trainer, 10);
		classroom2.teach();
		
		
		Trainee trainee1 = new Trainee("John");
		Trainee trainee2 = new Trainee("Jim");
		Trainee trainee3 = new Trainee("Jane");
		
		classroom.addTrainee(trainee1);
		classroom.addTrainee(trainee2);
		classroom.addTrainee(trainee3);
		
		ArrayList<Trainee> traineesInClassroom = classroom.getTrainees();
		
		for (Trainee trainee:traineesInClassroom) {
			System.out.println(trainee.getName());
		}
	}

}
