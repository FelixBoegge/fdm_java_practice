package com.fdmgroup.dependenciesExercises;

public class PowerSource {
	
	// attributes
	private double watts;
	
//	// constructor
//	public PowerSource(double watts) {
//		super();
//		this.watts = watts;
//	}
	
	// setter and getter
	public double getWatts() {
		return watts;
	}


	public void setWatts(double watts) {
		this.watts = watts;
	}


	// methods
	public double supplyPower() {
		return this.watts;
	}

}
