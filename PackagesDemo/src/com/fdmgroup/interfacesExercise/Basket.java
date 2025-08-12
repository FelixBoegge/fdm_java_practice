package com.fdmgroup.interfacesExercise;

import java.util.ArrayList;

public class Basket implements BasketItem {
	
	private String name;
	private double price;
	private ArrayList<BasketItem> basketItems = new ArrayList<>();
	
	public void addItem(BasketItem basketItem) {
		basketItems.add(basketItem);
	}
	
	public void removeItem(BasketItem basketItem) {
		basketItems.remove(basketItem);
	}
	
	public ArrayList<BasketItem> getAllItems() {
		return this.basketItems;
	}
	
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
