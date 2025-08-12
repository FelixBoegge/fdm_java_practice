
public class Runner {

	public static void main(String[] args) {
		Exam exam = new Exam();
		
		exam.addQuestion("Name 4 pillars of OOP");
		exam.addQuestion("What is the difference between classes and objects");
		exam.addQuestion("What does the static keyword do");
		
		Trainee trainee = new Trainee("John");
		trainee.takeExam(exam);
	}

}
