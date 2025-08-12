
public class Sparrow extends Animal implements Flyable{
	
	@Override
	public void makeNoise() {
		System.out.println("tweet");
	}
	
	@Override
	public void fly() {
		System.out.println("flap wings");
	}

}
