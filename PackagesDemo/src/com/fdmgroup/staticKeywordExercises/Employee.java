package com.fdmgroup.staticKeywordExercises;

public class Employee {
	
	// instance attributes
	private String name;
	private String jobTitle;
	private double hourlyWage;
	
	// class attributes
	private static double minimumWage;

	// constructor
	public Employee(String name, String jobTitle) {
		this.name = name;
		this.jobTitle = jobTitle;
	}

	// getters and setters
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getJobTitle() {
		return jobTitle;
	}
	
	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}
	
	public double getHourlyWage() {
		return hourlyWage;
	}
	
	public void setHourlyWage(double hourlyWage) {
		if (hourlyWage < minimumWage) {
			this.hourlyWage = minimumWage;
		} else {
			this.hourlyWage = hourlyWage;
		}
	}
	
	public static double getMinimumWage() {
		return minimumWage;
	}
	
	public static void setMinimumWage(double minimumWage) {
		Employee.minimumWage = minimumWage;
	}
	
	
	
	

}
