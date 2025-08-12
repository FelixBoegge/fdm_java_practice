package com.fdmgroup.threading;

public class RaceConditionDemo {

	public static void main(String[] args) {
		Counter counter = new Counter();
		
		Thread incrementThread = new Thread(() -> {
			for (int number = 1; number <= 1000000; number ++) {
				counter.increment();
			}
		});
		
		Thread decrementThread = new Thread(() -> {
			for (int number = 1; number <= 900000; number ++) {
				counter.decrement();
			}
		});
		
		incrementThread.start();
		decrementThread.start();
		
		try {
			incrementThread.join();
			decrementThread.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println(counter.getCount());

	}

}
