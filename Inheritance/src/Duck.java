
public class Duck extends Animal implements Flyable, Swimable{
	
	@Override
	public void makeNoise() {
		System.out.println("quack");
	}
	
	@Override
	public void fly() {
		System.out.println("flap wings");
	}
		
	@Override
	public void swim() {
		System.out.println("swimming by paddling feed");
	}
	

}
