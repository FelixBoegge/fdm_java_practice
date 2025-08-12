import java.util.Objects;

public class Student {
	
	private int rollNo;
	private int score;
	
	public Student(int rollNo, int score) {
		super();
		this.rollNo = rollNo;
		this.score = score;
	}

	public int getRollNo() {
		return rollNo;
	}
	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}

	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", score=" + score + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(rollNo, score);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return rollNo == other.rollNo && score == other.score;
	}
	
	
	
	
	
	

}
