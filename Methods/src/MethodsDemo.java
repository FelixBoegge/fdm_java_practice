
public class MethodsDemo {

	public static void main(String[] args) {
		int length1 = 537;
		int length2 = 345;
		int longestLength = getLargestNumber(length1, length2);
		System.out.println("Longest length = " + longestLength);
		
		printTheLargestNumber(length1, length2);
		
		int speed1 = 78;
		int speed2 = 98;
		
		printTheLargestNumber(speed1, speed2);
		
		printNumbers(1, 2, 3, 4, 5, 6);
	}
		

	private static void printNumbers(int... numbers) {
		System.out.println("Printing variable arguments");
		for (int number:numbers) {
			System.out.println(number);
		}
	}


	private static int getLargestNumber(int num1, int num2) {
		if (num1 > num2) {
			return num1;
		} else {
			return num2;
		}
	}


	private static void printTheLargestNumber(int num1, int num2) {
		if (num1 > num2) {
			System.out.println("The largest number is: " + num1);
		} else {
			System.out.println("The largest number is: " + num2);
		}
	}
}
