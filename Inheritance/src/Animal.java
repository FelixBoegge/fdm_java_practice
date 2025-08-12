
public abstract class Animal {
	
	// attributes
	private String name;
	
	
	
	
	public Animal() {
		super();
		// TODO Auto-generated constructor stub
	}


	// constructors
	public Animal(String name) {
		super();
		this.name = name;
	}
	
	
	// setter and getter
	public void setName(String name) {
		this.name = name;
	}
	public String getName() {
		return name;
	}
	
	
	// abstract method
	public abstract void makeNoise();
	
	// to string from mother class
	@Override
	public String toString() {
		return "Animal [name=" + name + "]";
	}
	
	
}
