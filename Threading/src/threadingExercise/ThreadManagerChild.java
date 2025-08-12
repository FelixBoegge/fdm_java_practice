package threadingExercise;

public class ThreadManagerChild extends ThreadManager {
	
	@Override
	public void createThreads(int number) {
		for (int i=0; i<number; i++) {
			Thread thread = new Thread(() -> {
				while(true) {
					System.out.println("Running background process");
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						break;
					}
//					if(Thread.interrupted()) {
//						break;
//					}
					}
			});
			thread.setName("threadOnTheFly_" + Integer.toString(i + 1));
			threads.add(thread);

		}
	}

}
