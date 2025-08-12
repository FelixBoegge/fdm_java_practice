
public class Dog extends Animal{
	
	// constructor
	public Dog() {
		this("default_name");
	}
	
	public Dog(String name) {
		super(name);
	}
	
	@Override
	public void makeNoise() {
		System.out.println("bow wow");
	}
	
	public void playFetch() {
		System.out.println("play fetch");
	}
}
