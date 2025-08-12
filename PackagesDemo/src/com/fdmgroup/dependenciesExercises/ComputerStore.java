package com.fdmgroup.dependenciesExercises;

import java.util.ArrayList;

public class ComputerStore {

	private String name;
	private ArrayList<Computer> computers = new ArrayList<>();
	
	// getter and setter
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	// constructor
	public ComputerStore(String name) {
		super();
		this.name = name;
	}
	
	// methods
	public void addComputer(Computer computer) {
		computers.add(computer);
	}
	
	public ArrayList<Computer> getAllComputers() {
		for (Computer computer:computers) {
			System.out.println(computer.toString());
		}
		return computers;
	}
	
	
}
