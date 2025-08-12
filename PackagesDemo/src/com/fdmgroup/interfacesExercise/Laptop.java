package com.fdmgroup.interfacesExercise;

public class Laptop implements BasketItem {
	
	private double cpuSpeed;
	private double memory;
	private double hardDrive;
	private String name;
	private double price;
	
	@Override
	public String getName() {
		return this.name;
	}
	@Override
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public double getPrice() {
		return this.price;
	}
	@Override
	public void setPrice(double price) {
		this.price = price;		
	}
	
}
