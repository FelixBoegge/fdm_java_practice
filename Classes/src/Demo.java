
public class Demo {

	public static void main(String[] args) {
		System.out.println(Student.getNumberOfStudents());
		Student s1 = new Student(1, 1, 95, 26);
		System.out.println(Student.getNumberOfStudents());
		Student s2 = new Student(2);
		System.out.println(Student.getNumberOfStudents());

//		s1.writeExam();
//		s2.setRollNumber(2);
//		s2.setScore(98);
//		s2.setAge(20);
//		
//		System.out.println(s1.getRollNumber());
//		System.out.println(s1.getScore());
//		System.out.println(s1.getAge());
//		
//		System.out.println(s1);
//		System.out.println(s2);

	}

}
