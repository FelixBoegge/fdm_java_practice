package com.fdmgroup.castingExercise;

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
	
	public void removeHighCalorieFoodsFromBasket(Basket basket, int calories) {
		for (int i=0; i<basket.getAllItems().size(); i++) {
			if (basket.getAllItems().get(i) instanceof FoodItem) {
				FoodItem food = (FoodItem) basket.getAllItems().get(i);
				if (food.getCalories() > calories) {
					BasketItem item = (BasketItem) food;
					basket.removeItem(item);
				}
			}
		}
	}
}
