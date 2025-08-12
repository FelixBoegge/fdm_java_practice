
public class Demo {

	public static void main(String[] args) {
		Sparrow s = new Sparrow();
		Duck d = new Duck();
		Airplane a = new Airplane();
		
		s.fly();
		d.fly();
		a.fly();
		d.swim();
		
		Flyable f1 = new Sparrow();
		Flyable f2 = new Duck();
		Flyable f3 = new Airplane();		

	}
	
	private static void makeAniamlMakeSomeNoice(Animal a) {
		a.makeNoise();
	}

}
