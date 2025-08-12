import java.util.ArrayList;
import java.util.Collections;

public class ArrayListDemo {

	public static void main(String[] args) {
		ArrayList<String> names = new ArrayList<>();
		names.add("Harry");
		names.add("Andrea");
		names.add("Pia");
		
		System.out.println(names.get(0));
		System.out.println(names.get(1));
		System.out.println(names.get(2));
		
		ArrayList<Double> prices = new ArrayList<>();
		prices.add(2.50);
		prices.add(1.99);
		prices.add(9.99);
		prices.add(4.95);
		
		System.out.println(prices.size());
		System.out.println(prices.get(0));
		System.out.println(prices.get(1));
		System.out.println(prices.get(2));
		System.out.println(prices.get(3));
		
		//System.out.println(prices.contains(9.99));
		//prices.remove(9.99);
		//System.out.println(prices.contains(9.99));
		
		Collections.sort(prices);
		System.out.println(prices);
		System.out.println(Collections.min(prices));
		System.out.println(Collections.max(prices));
		prices.add(2.50);
		System.out.println(Collections.frequency(prices, 2.5));



	}

}
