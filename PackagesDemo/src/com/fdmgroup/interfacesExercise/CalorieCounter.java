package com.fdmgroup.interfacesExercise;

import java.util.ArrayList;

public class CalorieCounter implements FoodItem {

	private int calories;
	private ArrayList<FoodItem> lowCalorieFoods = new ArrayList<>();
	
	public void addLowCalorieFood(FoodItem foodItem) {
		if (foodItem.getCalories() < 500) {
			lowCalorieFoods.add(foodItem);
		}
	}
	
	public ArrayList<FoodItem> getAllLowCalorieFoods() {
		return this.lowCalorieFoods;
	}
	
	@Override
	public int getCalories() {
		return this.calories;
	}
	@Override
	public void setCalories(int calories) {
		this.calories = calories;
	}
}
