package com.fdmgroup.threading;

public class Runner {

	public static void main(String[] args) {
		System.out.println("Starting main method");
		
		MyThreadClass thread1 = new MyThreadClass();
		MyThreadClass thread2 = new MyThreadClass();

		thread1.setName("thread1");
		thread2.setName("thread2");
		
		thread1.start();
		thread2.start();
		
		System.out.println("Ending main method");
	}

}
