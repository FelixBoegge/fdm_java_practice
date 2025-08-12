package com.fdmgroup.staticKeywordExercises;

public class EnergyMatterCalculator {
	
	// class attributes (static)
	private static final double SPEED_OF_LIGHT = 299_792_458;
	
	// class methods (static)
	public static double matterToEnergy(double matter) {
		double E = matter * Math.pow(SPEED_OF_LIGHT, 2);
		return E;
	}
	
	public static double energyToMatter(double energy) {
		double M = energy / Math.pow(SPEED_OF_LIGHT, 2);
		return M;
	}

}
