import java.util.Arrays;

public class ArrayDemo {

	public static void main(String[] args) {
		int[] numbers = new int[5];
		numbers[2] = 8;
		
		System.out.println(numbers[0]);
		System.out.println(numbers[1]);
		System.out.println(numbers[2]);
		System.out.println(numbers[3]);
		System.out.println(numbers[4]);
		
		double[] prices = {3.99, 2.50, 7.56, 1.99};
		
		System.out.println("Number of prices: " + prices.length);
		Arrays.sort(prices);
		System.out.println(prices[0]);
		System.out.println(prices[1]);
		System.out.println(prices[2]);
		System.out.println(prices[3]);
		
		System.out.println(Arrays.toString(prices));
		System.out.println(Arrays.binarySearch(prices, 3.98));
		Arrays.fill(prices, 0);
		System.out.println(Arrays.toString(prices));
		
		prices[2] = 5.67;
		System.out.println(prices[2]);
		
		//prices[4] = 9.99;
		
		String sentence = "this is a sentence";
		String[] words = sentence.split(" ");
		System.out.println(words[0]);
		System.out.println(words[1]);
		System.out.println(words[2]);
		System.out.println(words[3]);


	}

}
