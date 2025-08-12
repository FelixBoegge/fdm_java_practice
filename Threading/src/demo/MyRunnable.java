package demo;

public class MyRunnable implements Runnable{

	@Override
	public void run() {
		System.out.println("Staring thread "+Thread.currentThread().getName());
		for(int count=1; count<=100; count++) {
			System.out.println(Thread.currentThread().getName()+" "+count);
			
		}
		System.out.println("Ending thread "+Thread.currentThread().getName());
		
	}

}
