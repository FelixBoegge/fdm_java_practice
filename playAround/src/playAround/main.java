package playAround;

public class main {

	public static void main(String[] args) {

		int[] numbers = new int[] {1, 2, 3, 4, 5};
		printArray(numbers);
		int[] reversedNumbers = reverseArray(numbers);
		printArray(reversedNumbers);
		
	}

	
	public static void printArray(int[] numbers) {
		for (int number : numbers) {
			System.out.println(number);
		}
	}
	
	public static int[] reverseArray(int[] numbers) {
		int index = numbers.length -1;
		int[] reversedArray = new int[5];
		for (int i=0; i<numbers.length; i++) {
			reversedArray[index] = numbers[i];
			index--;
		}
		return reversedArray;
	}
}
