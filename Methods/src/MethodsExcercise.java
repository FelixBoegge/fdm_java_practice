import java.util.Arrays;

public class MethodsExcercise {

	public static void main(String[] args) {
		//1.1
		String alienColor = "green";
		int points = getPoints(alienColor);
		System.out.println("You've scored " + points + " points!");
		
		//1.2
		int numToSumUpTo = 100;
		long sum = sumOfNumbersUpTo(numToSumUpTo);
		System.out.println("If you sum up all numbers up to " + numToSumUpTo + ", you will have a sum of " + sum);
		
		//1.3
		int times = 10;
		displayTimesTable(times);
		
		//2.1
		int year = 1900;
		if (leapYear(year) == true) {
			System.out.println(year + " is a leap year.");
		} else {
			System.out.println(year + " is not a leap year.");
		}
		
		//2.2
		String[] testArray = {"Felix", "Yasmym", "Lukas", "Benny", "David", "Jonas", "Mama"};
		String st = "Bob";
		System.out.println(arrayContains(testArray, st));
		
		//2.3
		int[] testIntArray = {1, 2, 6, 66, 4, 7, 86, 452, 65, 66, 2, 66};
		int testForInt = 66;
		System.out.println(arrayFrequency(testIntArray, testForInt));
		
		//2.4
		int[] nums = {-7, -4, -9};
		System.out.println(maxNumber(testIntArray));
		
		//2.5
		int[] testArray2 = {2, 5, 3, 7, 6, 7, 3, 4, 3};
		System.out.println(Arrays.toString(extractEvenArray(testArray2)));
		
		//2.6
		System.out.println(Arrays.toString(reverseStringArray(testArray)));
		
		//2.7
		System.out.println(isAnagram("Felix", "xileF"));
		
		//2.8
		double[] arr1 = {1.0, 2.0, 3.0, 4.0, 5.0};
		double[] arr2 = {7.4, 3.9, 1.2, 9.7, 2.3};
		double[] arr3 = {7.4, 3.9, 1.2, 9.7, 2.3, 8.2};
		System.out.println(medianNumber(arr3));
			
	}

	

	//1.1
	private static int getPoints(String color) {
		if(color == "green") {
			return 5;
		} else if(color == "red") {
			return 10;
		} else if(color == "yellow") {
			return 15;
		}
		return 0;
	}
	
	//1.2
	private static long sumOfNumbersUpTo(int num) {
		long sum = 0;
		for (int i=0; i<=num; i++) {
			sum += i;
		}
		return sum;
	}
	
	//1.3
	private static void displayTimesTable(int times) {
		for (int i=1; i<=12; i++) {
			System.out.println(i + " x " + times + " = " + i*times);
		}
	}
	
	
	//2.1
	private static boolean leapYear(int year) {
		if(year % 4 != 0) {
			return false;
		}
		if(year % 400 == 0) {
			return true;
		}
		if(year % 100 == 0) {
			return false;
		}
		return true;
	}
	
	//2.2
	private static boolean arrayContains(String[] targetArray, String targetString) {
		for(String st:targetArray) {
			if (st == targetString) {
				return true;
			}
		}
		return false;
	}
	
	//2.3
	private static int arrayFrequency(int[] targetArray, int targetInt) {
		int counter = 0;
		for (int num:targetArray) {
			if (num == targetInt) {
				counter++;
			}
		}
		return counter;
	}
	
	//2.4
	private static int maxNumber(int[] targetArray) {
		Arrays.sort(targetArray);
		int higestIndex = targetArray.length -1;
		int max = targetArray[higestIndex];
		return max;
	}
	
	//2.5
	private static int[] extractEvenArray(int[] targetArray) {
		int newArrayLength = 0;
		for (int number:targetArray) {
			if (number % 2 == 0) {
				newArrayLength++;
			}
		}
		
		int[] evenNumbers = new int[newArrayLength];
		int index = 0;
		for (int number:targetArray) {
			if (number % 2 == 0) {
				evenNumbers[index] = number;
				index++;
			}
		}
		return evenNumbers;
	}
	
	//2.6
	private static String[] reverseStringArray(String[] array) {
		String[] reversedArray = new String[array.length];
		int j = 0;
		for (int i=array.length-1; i>=0; i--) {
			reversedArray[j] = array[i];
			j++;
		}
		return reversedArray;
	}
	
	//2.7
	private static boolean isAnagram(String st1, String st2) {
		if (st1.length() != st2.length()) {
			return false;
		}
		char[] st1Array = st1.toCharArray();
		char[] st2Array = st2.toCharArray();
		Arrays.sort(st1Array);
		Arrays.sort(st2Array);
		st1 = new String(st1Array);
		st2 = new String(st2Array);
		
		return st1.equals(st2);
	}
	
	//2.8
	private static double medianNumber(double[] nums) {
		Arrays.sort(nums);
		if (nums.length % 2 == 0) {
			return (nums[nums.length/2] + nums[nums.length/2 -1]) / 2;
		} else {
			return nums[nums.length/2];
		}
	}
	
}
