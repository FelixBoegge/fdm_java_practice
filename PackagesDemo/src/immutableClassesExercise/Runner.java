package immutableClassesExercise;

import java.util.ArrayList;

public class Runner {

	public static void main(String[] args) {
		
		Trainee trainee1 = new Trainee("Felix", "Java", 5);
		Trainee trainee2 = new Trainee("Jane", "BA", 8);
		Trainee trainee3 = new Trainee("Max", "Java", 2);
		
		ArrayList<Trainee> trainees = new ArrayList<>();
		trainees.add(trainee1);
		trainees.add(trainee2);
		trainees.add(trainee3);
		
		Trainer trainer1 = new Trainer("Thomas");
		trainer1.addStream("Java");
		trainer1.addStream("BA");
		trainer1.addStream("Python");
		
		CompletedClass cc = new CompletedClass("Java for beginners", trainer1, trainees);

		// reference
		System.out.println(cc.getTRAINEES());
		System.out.println(cc.getTRAINER());
		System.out.println("----------------------------");
		
		// change properties of trainees and trainer
		trainee1.setWeek(10);
		trainee2.setWeek(11);
		trainee3.setWeek(12);
		trainer1.addStream("French");

		// check for immutability
		System.out.println(cc.getTRAINEES());
		System.out.println(cc.getTRAINER());
		
		


	}

}
