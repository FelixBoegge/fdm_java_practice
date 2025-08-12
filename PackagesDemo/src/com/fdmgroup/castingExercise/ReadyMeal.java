package com.fdmgroup.castingExercise;

public class ReadyMeal implements BasketItem, FoodItem {
	
	private String cuisineType;
	private String name;
	private double price;
	private int calories;
	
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
	@Override
	public int getCalories() {
		return this.calories;
	}
	@Override
	public void setCalories(int calories) {
		this.calories = calories;
	}
	public String getCuisineType() {
		return cuisineType;
	}
	public void setCuisineType(String cuisineType) {
		this.cuisineType = cuisineType;
	}
	
	
}
