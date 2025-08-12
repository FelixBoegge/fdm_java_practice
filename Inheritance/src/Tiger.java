
public class Tiger extends Animal {
	
	private int lengthOfClaw;
	
	// construcdtor
	public Tiger() {
		this("default_name");
	}
	
	public Tiger(String name) {
		super(name);
	}
	
	public void hunt() {
		System.out.println("hunting");
	}
	
	@Override
	public void makeNoise() {
		System.out.println("roar");
	}

	public Tiger(String name, int lengthOfClaw) {
		super(name);
		this.lengthOfClaw = lengthOfClaw;
	}
	
	
}
