package com.fdmgroup.threading;

public class MyRunnable implements Runnable {

	@Override
	public void run() {
		System.out.println("Starting thread "+Thread.currentThread().getName());
		for (int count = 1; count <= 100; count ++) {
			System.out.println(Thread.currentThread().getName()+" "+count);
			try {
				Thread.sleep(1);// pauses the thread for 1 millisecond
			} catch (InterruptedException e) {
				e.printStackTrace();
			} 
		}
		System.out.println("Ending thread "+Thread.currentThread().getName());
	}

}
