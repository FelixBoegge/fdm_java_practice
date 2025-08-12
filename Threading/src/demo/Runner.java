package demo;

public class Runner {

	public static void main(String[] args) {
		System.out.println("Starting main thread");
		
		MyThread thread1 = new MyThread();
		MyThread thread2 = new MyThread();
		
		thread1.setName("thread1");
		thread2.setName("thread2");
		
		thread1.start();
		thread2.start();
		System.out.println("Ending main thread");
	}

}
