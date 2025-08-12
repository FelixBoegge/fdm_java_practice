package threadingExercise;

import java.util.ArrayList;
import java.util.List;

public class ThreadManager {
	
	protected List<Thread> threads = new ArrayList<>();
	
	public void createThreads(int number) {
		for (int i=0; i<number; i++) {
			MyRunnable runnable = new MyRunnable();
			Thread thread = new Thread(runnable);
			thread.setName("thread_" + Integer.toString(i + 1));
			threads.add(thread);
		}
		
	}

	public void runThreads() {
		for (Thread thread : threads) {
			thread.start();
		}
	}
	
}
