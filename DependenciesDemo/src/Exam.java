import java.util.ArrayList;

public class Exam {
	
	private ArrayList<String> questions = new ArrayList<>();
	
	public void addQuestion(String question) {
		questions.add(question);
	}
	
	public ArrayList<String> getQuestion() {
		return questions;
	}
}
