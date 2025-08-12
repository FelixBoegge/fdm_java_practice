package com.fdmgroup.dependenciesExercises;

public class Computer {
	
	//instance attributes
	private final String MODEL;
	private HardDrive hardDrive;
	private Memory memory;
	private final Processor processor;
	
	// constructor
	public Computer(String model, HardDrive hardDrive, Memory memory, Processor processor) {
		super();
		MODEL = model;
		this.hardDrive = hardDrive;
		this.memory = memory;
		this.processor = processor;
	}
	
	
	
	// instance methods
	public void turnOn() {
		System.out.println("turn computer on");
	}
	
	public void turnOFF() {
		System.out.println("turn computer off");
	}
	
	public void getPower(PowerSource powerSource) {
		System.out.println(powerSource.supplyPower() + " watt");
	}



	@Override
	public String toString() {
		return "Computer [MODEL=" + MODEL + ", hardDrive=" + hardDrive + ", memory=" + memory + ", processor="
				+ processor + "]";
	}
	
	

}
