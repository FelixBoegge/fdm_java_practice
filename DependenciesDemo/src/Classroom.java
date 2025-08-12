import java.util.ArrayList;

public class Classroom {
	
	private String name;
	private Trainer trainer;
	private ArrayList<Trainee> trainees = new ArrayList<>();
	private int capacity;
	
	
	public Classroom(String name, Trainer trainer, int capacity) {
		super();
		this.name = name;
		this.trainer = trainer;
		this.capacity = capacity;
	}
	
	public Classroom(String name, int capacity) {
		super();
		this.name = name;
		this.capacity = capacity;
	}


	public Trainer getTrainer() {
		return trainer;
	}

	public void setTrainer(Trainer trainer) {
		this.trainer = trainer;
	}
	
	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}
	
	public ArrayList<Trainee> getTrainees() {
		return trainees;
	}

	public void setTrainees(ArrayList<Trainee> trainees) {
		this.trainees = trainees;
	}
	
	

	public void teach() {
		System.out.println(trainer.getName() + " is " + trainer.teachSubject() + " in " + name);
	}
	
	public void addTrainee(Trainee trainee) {
		if (trainees.size() < capacity) {
			trainees.add(trainee);
		}
	}
	
	public void removeTrainee(Trainee trainee) {
		trainees.remove(trainee);
	}
	
}
