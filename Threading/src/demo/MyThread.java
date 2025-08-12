package demo;

public class MyThread extends Thread{
	public void run() {
		System.out.println("Staring thread "+getName());
		for(int count=1; count<=100; count++) {
			System.out.println(getName()+" "+count);
			
			try {
				sleep(1);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		System.out.println("Ending thread "+getName());
	}
}
