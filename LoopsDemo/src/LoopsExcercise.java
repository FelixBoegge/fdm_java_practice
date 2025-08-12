import java.util.ArrayList;
import java.util.Arrays;

public class LoopsExcercise {

	public static void main(String[] args) {
		//1.1
		String[] courses = {"UNIX", "SQL", "Java", "Python", "Web Apps"};
		for (String course:courses) {
			System.out.println("I love learning " + course);
		}
		
		//1.2
		ArrayList<String> courses2 = new ArrayList<>();
		for (String course:courses) {
			courses2.add(course);
		}
		System.out.println(courses2);
		
		//1.3
		for (String course:courses2) {
			System.out.println(course);
		}
		
		//1.4
		ArrayList<Double> prices = new ArrayList<>();
		prices.add(4.50);
		prices.add(1.99);
		prices.add(9.75);
		prices.add(3.15);
		prices.add(10.25);
		Double total = 0.0;
		for (Double price:prices) {
			total += price;
		}
		System.out.println(total);
		
		//1.5
		int index = 0;
		Double[] prices2 = new Double[5];
		for (Double price:prices) {
			prices2[index] = price;
			index++;
		}
		System.out.println(Arrays.toString(prices2));
		
		//1.6
		String numbersString = "10,7,25,3,8";
		int total2 = 0;
		String[] numbers = numbersString.split(",");
		for (String number:numbers) {
			total2 += Integer.parseInt(number);
		}
		System.out.println(total2);
		
		//1.7
		String textAsString = "desrever neeb sah txet siht";
		char[] textAsChar = textAsString.toCharArray();
		String reverse = "";
		for (char letter:textAsChar) {
			reverse = letter + reverse;
		}
		System.out.println(reverse);
		
		
		//2.1
//		for (int i=0; i<=1000000; i++) {
//			System.out.println(i);
//		}
		
		//2.2
		long sum = 0;
		for (int i=0; i<=1000000; i++) {
			sum += i;
		}
		System.out.println(sum);
		
		//2.3
		for (int i=1; i<=20; i+=2) {
			System.out.println(i);
		}
		
		//2.4
		for (int i=1; i<=12; i++) {
			System.out.println(i + " x 3 = " + i*3);
		}
		
		//2.5
		int[] scores = {25, 15, 99, 75, 47, 59, 82};
		for (int i=1; i<7; i+=2) {
			scores[i]++;
		}
		for (int i=0; i<7; i++) {
			System.out.println(scores[i]);
		}
		
		//2.6
		char[] alphabet = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
		for (int i=1; i<26; i+=2) {
			System.out.println(alphabet[i]);
		}
		
		//2.7
		for (int i=1; i<=12; i++) {
			for (int j=1; j<=12; j++) {
				System.out.println(i + " x " + j + " = " + i*j);
			}
		}
		
		
		//3.1
//		int counter = 0;
//		while (counter <= 1000000) {
//			System.out.println(counter);
//			counter++;
//		}
		
		//3.2
		int counter = 0;
		while (counter < 26) {
			System.out.println(alphabet[counter]);
			counter++;
		}
		
		//3.3
		int previousNumber = 1;
		int currentNumber = 0;
		while (currentNumber < 1000) {
			System.out.println(currentNumber);
			int tmp = currentNumber;
			currentNumber += previousNumber;
			previousNumber = tmp;
		}
		
		
		//4.1
		String[] cities = {"Glasgow", "London", "Birmingham", "Cardiff", "Manchester", "Newcastle"};
		for (String city:cities) {
			if (city.charAt(0) == 'B') {
				System.out.println(city + " - match");
				break;
			} else {
				System.out.println(city + " - doesn't match");
			}
		}
		
		//4.2
		int[] nums = {6, 15, 75, 32, 89, 24, 103, 17, 5, 250, 63, 91};
		for (int num:nums) {
			if (num > 100) {
				System.out.println(num);
				break;
			}
		}
		
		
	}
}
