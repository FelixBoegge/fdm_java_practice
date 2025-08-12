import java.util.ArrayList;
import java.util.List;

public class Demo {

	public static void main(String[] args) {
//		List<String> list1 = new ArrayList<>();
//		List<Integer> list2 = new ArrayList<>();
//		List<Book> list3 = new ArrayList<>();
//		List list4 = new ArrayList<>();
//		
//		list4.add(new Book());
//		list4.add("string");
//		list4.add(3);
//		
//		list1.add("felix");
//		//list1.add(6);
		
		Basket<Toy> toyBasket = new Basket();
		Basket<Book> bookBasket = new Basket();
		
		toyBasket.addItem(new Toy());
		//toyBasket.addItem(new Book());
		//bookBasket.addItem(new Toy());
		bookBasket.addItem(new Book());
		
		GenericClass<Double, String> gc = new GenericClass();
		
		gc.setVar2("string");
		//gc.setVar(1);
		gc.setVar(1.1);
		//gc.setVar(new Book());
	}

}
