package revision;

public class Vehicle extends Transportation {

//	final String vehicleName;
//	
//	
//	
//	public Vehicle(String vehicleName) {
//		super();
//		this.vehicleName = vehicleName;
//	}
	
	private int x;
	private int y;
	
	public Vehicle(int x) {
		this.x = x;
	}

	public Vehicle(int x, int y) {
		this(x);
		this.y = y;
	}

	public final void test(int x) {
		this.x = 2;
	}
	
//	public final void test(int x, int y) {
//		
//	}
	
//	public int test(int y) {
//		
//	}
}
