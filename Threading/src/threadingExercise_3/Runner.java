package threadingExercise_3;

public class Runner {

	public static void main(String[] args) {
		
		AverageCalculator averageCalculator = new AverageCalculator();
//		String fileName = "C:\\temp\\TestRecords.txt";
//		FileReaderThread thread = new FileReaderThread(averageCalculator, fileName);
//		
//		thread.start();
//		
//		try {
//			thread.join();
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
		
//		System.out.println("Total:   " + averageCalculator.getTotal());
//		System.out.println("Count:   " + averageCalculator.getCount());
//		System.out.println("Average: " + averageCalculator.calculateAverage());
		
		
		FileReaderThread fileReaderThread_1 = new FileReaderThread(averageCalculator, "C:\\temp\\records1.txt");
		FileReaderThread fileReaderThread_2 = new FileReaderThread(averageCalculator, "C:\\temp\\records2.txt");
		Thread currentTotalThread = new Thread(() -> {
			while(true) {
				System.out.println("Current Total: " + averageCalculator.getTotal());
				try {
					Thread.sleep(500);
				} catch (InterruptedException e) {
					break;
				}
			}
		});
		
		System.out.println("Application has started");
		fileReaderThread_1.start();
		fileReaderThread_2.start();
		currentTotalThread.start();
		
		try {
			fileReaderThread_1.join();
			fileReaderThread_2.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println("Total:   " + averageCalculator.getTotal());
		System.out.println("Count:   " + averageCalculator.getCount());
		System.out.println("Average: " + averageCalculator.calculateAverage());
		
		currentTotalThread.interrupt();
	}

}
