package playAround;

public class Diagonal {

	public static void main(String[] args) {
		
		int inputArray[] = { 1, 2, 3, 4 };
	    getMatrixDiagnoalSum(inputArray);

	}
	
	
	public static void getMatrixDiagnoalSum(int[] array) {

	    double n = Math.sqrt(array.length);
	    int sum = 0;

	    if (n % 1 != 0) {
	      System.out.println("Input array cannot form an NxN matrix.");
	    };

	    for (int i = 0; i<array.length; i += (int) n) {
	      sum += array[i];
	    }
	    System.out.println("Sum of diagonal: " + sum);
	    
	  };

}
