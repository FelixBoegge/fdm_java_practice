
public class ForEachDemo {

	public static void main(String[] args) {
		double prices[] = {1.99, 2.99, 3.99, 4.99};
		for (double price:prices) {
			System.out.println(price);
		}
		
		String[] fruits = {"apple", "orange", "banana", "grape", "cherry"};
		for (String fruit:fruits) {
			System.out.println(fruit);
		}
	}

}
