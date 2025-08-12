package playAround;

public class codingChallengeWeek2 {

	public static void main(String[] args) {
		int length = 3;
		int [][] grid = {
				{8, 2, 22, 97, 38, 15, 0, 40, 0, 75},
				{49, 49, 99, 40, 17, 81, 18, 57, 60, 87},
		        {81, 49, 31, 73, 55, 79, 14, 29, 93, 71},
		        {52, 70, 95, 23, 4, 60, 11, 42, 69, 24},
		        {22, 31, 16, 71, 51, 67, 63, 89, 41, 92},
		        {24, 47, 32, 60, 99, 3, 45, 2, 44, 75},
		        {32, 98, 81, 28, 64, 23, 67, 10, 26, 38},
		        {67, 26, 20, 68, 2, 62, 12, 20, 95, 63},
		        {24, 55, 58, 5, 66, 73, 99, 26, 97, 17},
		        {21, 36, 23, 9, 75, 0, 76, 44, 20, 45}
		};
		
		System.out.println("The greatest Product is: " + findProduct(grid, length));
	}
	
	
	public static long findProduct(int[][] grid, int length) {
		long greatestProduct = 0;
		
		// covering all horizontal products
		for (int i=0; i<grid.length; i++) {
			for (int j=0; j<grid[0].length -length +1; j++) {
				long currentProduct = 1;
				for (int k=0; k<length; k++) {	
					currentProduct *= grid[i][j+k];
				}
				if (currentProduct > greatestProduct) {
					greatestProduct = currentProduct;
					currentProduct = 1;
				}
			}
		}
		
		// covering all vertical products
		for (int i=0; i<grid[0].length; i++) {
			for (int j=0; j<grid.length -length +1; j++) {
				long currentProduct = 1;
				for (int k=0; k<length; k++) {	
					currentProduct *= grid[j+k][i];
				}
				if (currentProduct > greatestProduct) {
					greatestProduct = currentProduct;
					currentProduct = 1;
				}
			}
		}
		
		return greatestProduct;
	}

}
