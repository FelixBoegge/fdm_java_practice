

public class Demo {

	public static void main(String[] args) {
//		System.out.println("hello world");
//		System.out.print("hello world");
		
//		int x = 10;
//		int y = 20;
//		int z = x+y;
//		System.out.println("z="+z);
//		
//		float a = 2.5f;
//		double b = 3.2;
//		
//		boolean flag1 = true;
//		boolean flag2 = false;
//		System.out.println(flag1 || flag2);
//		
//		char ch = 'a';
//		System.out.println(ch);
//		
//		long l = 9_000_000_000l;
//		double d = 6_000_000_000.000_000_007_04;
//		
//		int age = 35;
//		double doubleAge = age;
//		System.out.println("DoublePrice= " + doubleAge);
//		
//		double price = 11.5;
//		int intPrice = (int) price;
//		System.out.println("IntPrice= " + intPrice);
		
		student s1 = new student();
		student s2 = new student();
		
		s1.writeExam();
		s2.writeExam();
		
		int score = 90;
		score--;
		score++;
		score += 3;
		score -= 5;
		System.out.println(score);
		
		
	}

}
