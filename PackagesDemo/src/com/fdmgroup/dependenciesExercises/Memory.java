package com.fdmgroup.dependenciesExercises;

public class Memory {
	
	// instance attributes
	private final String MODEL;
	private final double CAPACITY;
	private double usedSpace = 0;
	private final double SPEED;
	
	
	// constructor
	public Memory(String model, double capacity, double speed) {
		MODEL = model;
		CAPACITY = capacity;
		SPEED = speed;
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
	
	public double getSPEED() {
		return SPEED;
	}
	
	
	// instance methods
	public void storeData(String data) {
		System.out.println("storeData " + data);
	}


	@Override
	public String toString() {
		return "Memory [MODEL=" + MODEL + ", CAPACITY=" + CAPACITY + ", usedSpace=" + usedSpace + ", SPEED=" + SPEED
				+ "]";
	}
	
	
}
