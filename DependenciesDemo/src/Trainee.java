import java.util.ArrayList;

public class Trainee {
	
	private String name;

	public Trainee(String name) {
		this.name = name;
	}
	
	public int takeExam(Exam exam) {
		ArrayList<String> questions = exam.getQuestion();
		
		for (String question:questions) {
			System.out.println(name + "is answering question: " + question);
		}
		return (int) Math.random()*100;
	}

	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	

}
