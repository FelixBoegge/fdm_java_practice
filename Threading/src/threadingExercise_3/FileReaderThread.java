package threadingExercise_3;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileReaderThread extends Thread {
	
	private AverageCalculator averageCalculator;
	private String fileName;
	
	
	public FileReaderThread(AverageCalculator averageCalculator, String fileName) {
		super();
		this.averageCalculator = averageCalculator;
		this.fileName = fileName;
	}
	
	@Override
	public void run() {
//		ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
		File file = new File(fileName);
		List<Integer> numbers = new ArrayList<>();
		FileReader fileReader = null;
		BufferedReader bufferedReader = null;
		String currentLine = null;
		try {
			fileReader = new FileReader(file);
			bufferedReader = new BufferedReader(fileReader);
			while ((currentLine = bufferedReader.readLine())!=null) {
				for (String number : currentLine.split(",")) {
					numbers.add(Integer.parseInt(number));	
				}
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				bufferedReader.close();
				fileReader.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
		for (int number : numbers) {
			averageCalculator.addToTotal(number);
		}
	
	}
	
	

}
