
public class Student {

	// instance attributes
	private final int STUDENT_ID;
	private int rollNumber;
	private int score;
	private int age;
	
	// class attributes (static)
	private static int numberOfStudents;
	private static final double PI=3.1415;
	
	// constructor
	public Student(int id, int rollNumber, int score, int age) {
		this.STUDENT_ID = id;
		this.rollNumber = rollNumber;
		this.score = score;
		this.age = age;
		numberOfStudents++;
	}
	
	// default constructor
	public Student(int id) {
		numberOfStudents++;
		this.STUDENT_ID = id;
	}
	
	
	public int getSTUDENT_ID() {
		return STUDENT_ID;
	}
	
	public static int getNumberOfStudents() {
		return numberOfStudents;
	}

	public int getRollNumber() {
		return rollNumber;
	}

	public void setRollNumber(int rollNumber) {
		this.rollNumber = rollNumber;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		if (age > 100) {
			System.out.println("Age must be lower than 100!");
		} else {
			this.age = age;
		}
	}
			
	public void writeExam() {
		System.out.println("Writing exam");
	}

	@Override
	public String toString() {
		return "Student [rollNumber=" + rollNumber + ", score=" + score + ", age=" + age + "]";
	}
	
}

