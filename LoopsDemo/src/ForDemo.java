
public class ForDemo {

	public static void main(String[] args) {
		for (int i=0; i<=10; i++) {
			System.out.println(i);
		}
		
		for (int i=10; i>=1; i--) {
			System.out.println(i);
		}
		
		for (int i=0; i<=10; i+=2) {
			System.out.println(i);
		}
		
		for (char letter='a'; letter<='z'; letter++) {
			System.out.println(letter);
		}
		
		double prices[] = {1.99, 2.99, 3.99, 4.99};
		for (int i=0; i<prices.length; i++) {
			System.out.println(prices[i]);
		}
	}

}
