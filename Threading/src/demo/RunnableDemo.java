package demo;

public class RunnableDemo {

	public static void main(String[] args) {
		System.out.println("Starting main method");
		
		MyRunnable runnable1 = new MyRunnable();
		MyRunnable runnable2 = new MyRunnable();
		
		Thread thread1 = new Thread(runnable1);
		Thread thread2 = new Thread(runnable2);
		
		Thread thread3 = new Thread(() -> {
			while(true) {
			System.out.println("Running background process");
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				break;
			}
//			if(Thread.interrupted()) {
//				break;
//			}
			}
		});
		
		thread1.start();
		thread2.start();
		thread3.start();
		
		try {
			thread1.join();
			thread2.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		thread3.interrupt();
	
		
		System.out.println("Ending main method");
	}

}
