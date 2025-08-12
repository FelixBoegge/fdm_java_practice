package com.fdmgroup.threading;

public class MyThreadClass extends Thread {

	@Override
	public void run() {
		System.out.println("Starting thread "+getName());
		for (int count = 1; count <= 100; count ++) {
			System.out.println(getName()+" "+count);
			try {
				sleep(1);// pauses the thread for 1 millisecond
			} catch (InterruptedException e) {
				e.printStackTrace();
			} 
		}
		System.out.println("Ending thread "+getName());
	}
	
}
