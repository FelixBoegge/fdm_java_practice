package com.fdmgroup.castingExercise;

import java.util.ArrayList;

public class Runner {

	public static void main(String[] args) {
		
		Toy lego = new Toy();
		lego.setName("lego");
		
		Laptop acer = new Laptop();
		acer.setName("acer");
		
		Snack doritos = new Snack();
		doritos.setCalories(600);
		doritos.setName("doritos");
		
		Snack apple = new Snack();
		apple.setCalories(50);
		apple.setName("apple");
		
		ReadyMeal pizza = new ReadyMeal();
		pizza.setCalories(800);
		pizza.setName("pizza");
		
		ReadyMeal sandwich = new ReadyMeal();
		sandwich.setCalories(400);
		sandwich.setName("sandwich");
		
		Basket b = new Basket();
		CalorieCounter cc = new CalorieCounter();
		
		b.addItem(lego);
		b.addItem(acer);
		b.addItem(doritos);
		b.addItem(apple);
		b.addItem(pizza);
		b.addItem(sandwich);
		
//		for (BasketItem item:b.getAllItems()) {
//			System.out.println(item.getName());
//		}
		
//		b.removeItem(pizza);
		
		for (BasketItem item:b.getAllItems()) {
			System.out.println(item.getName());
		}
		
		cc.addLowCalorieFood(doritos);
		cc.addLowCalorieFood(apple);
		cc.addLowCalorieFood(pizza);
		cc.addLowCalorieFood(sandwich);
//		cc.addLowCalorieFood(acer);
//		cc.addLowCalorieFood(lego);
		
		for (FoodItem item:cc.getAllLowCalorieFoods()) {
			System.out.println(item.getCalories());
		}
		
		
		// exercise casting
		System.out.println("---------------exercise casting--------------------");
		
		for (FoodItem lowCalorieFood:cc.getAllLowCalorieFoods()) {
			if (lowCalorieFood instanceof ReadyMeal) {
				ReadyMeal readyMeal = (ReadyMeal) lowCalorieFood;
				System.out.println(readyMeal.getName() + ", price: " + readyMeal.getPrice() + ", type: " + readyMeal.getCuisineType());
			}
			if (lowCalorieFood instanceof Snack) {
				Snack snack = (Snack) lowCalorieFood;
				System.out.println(snack.getName() + ", price: " + snack.getPrice() + ", fatContent: " + snack.getFatContent() + ", sugarContent: " + snack.getSugarContent());
			}
		}
		
		for (BasketItem item:b.getAllItems()) {
			System.out.println(item.getName());
		}
		
		System.out.println("----------------------part 3---------------------------");

		cc.removeHighCalorieFoodsFromBasket(b, 500);
		
		for (BasketItem item:b.getAllItems()) {
			System.out.println(item.getName());
		}
		
	}
}
