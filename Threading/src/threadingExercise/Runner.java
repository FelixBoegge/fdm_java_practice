package threadingExercise;

public class Runner {

	public static void main(String[] args) {
		
		// Part1
		ThreadManager threadManager = new ThreadManager();
		threadManager.createThreads(8);
		threadManager.runThreads();
		
		// Part2
		ThreadManagerChild threadManagerChild = new ThreadManagerChild();
		threadManagerChild.createThreads(5);
		threadManagerChild.runThreads();
	}

}
