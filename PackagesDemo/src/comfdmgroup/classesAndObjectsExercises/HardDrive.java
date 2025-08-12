package comfdmgroup.classesAndObjectsExercises;

public class HardDrive {
	
	// instance attributes
	private final String MODEL;
	private final double CAPACITY;
	private double usedSpace = 0;
	
	
	// constructor
	public HardDrive(String model, double capacity) {
		MODEL = model;
		CAPACITY = capacity;
	}
	
	
	// getters and setters
	public double getUsedSpace() {
		return usedSpace;
	}
	
	public void setUsedSpace(double usedSpace) {
		this.usedSpace = usedSpace;
	}
	
	public String getMODEL() {
		return MODEL;
	}
	
	public double getCAPACITY() {
		return CAPACITY;
	}
	
	
	// instance methods
	public String readData(String file) {
		return "data from " + file;
	}
	
	public void writeData(String data, String file) {
		System.out.println("writeData " + data + " " + file);
	}	
}