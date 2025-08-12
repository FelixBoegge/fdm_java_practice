import java.util.ArrayList;
import java.util.List;


class MyCode {
	public static void main (String[] args) {
		
		int n = 20;
		System.out.println(primes(n));
   
	}
	
	public static List<Integer> primes(int n) {
		List<Integer> primeNums = new ArrayList<>();
		List<Integer> excludedNums = new ArrayList<>();
		
		for (int i=0; i<n; i++) {
			for (int exNum : excludedNums) {
				if (i == exNum) {
					break;
				}
			
				for (int j=1; j<i; j++) {
					if (i % j == 0) {
						continue;
					} else {
						primeNums.add(i);
						for (int k=1; i*k < n; k++) {
							excludedNums.add(i*k);
							
						}
						
					}
				}
			}
		}
		return primeNums;
	}

}
