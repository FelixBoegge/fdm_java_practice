import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class FileIO {
	private Logger logger = LogManager.getLogger(FileIO.class);

/*	public void writeLineToFile(String line, String file) {
		BufferedWriter bufferedWriter=null;
		try {
			FileWriter fileWriter = new FileWriter(file, true);
			bufferedWriter = new BufferedWriter(fileWriter);
			bufferedWriter.write(line);
			bufferedWriter.newLine();
			System.out.println("Line written to file");
		} catch (IOException e) {
		
			e.printStackTrace();
		}finally {
			try {
				bufferedWriter.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		*/
	
	//Try with resources
	/**
	 * Writes a line of text to a specified text file
	 * @param line -the line of text to be written
	 * @param file -the path to the file where all text will be written
	 */
	public void writeLineToFile(String line, String file) {
		logger.trace("Inside writeLineToFile method");
		logger.debug("Writing to File "+file);
		FileWriter fileWriter = null;
		BufferedWriter bufferedWriter = null;
		try {
			fileWriter = new FileWriter(file);
			bufferedWriter = new BufferedWriter(fileWriter);
			logger.trace("Inside try block");
			bufferedWriter.write(line);
			bufferedWriter.newLine();
			logger.info("Line written to file");
		} catch (IOException e) {
			logger.error("Failed to write line to file");
			e.printStackTrace();
		}
		
			
		}
	
	/**
	 * Reads text from a file and returns it to the application
	 * @param file -the path to the file which will be read
	 * @return -a String containing the contents of the file
	 */
	public String readFromFile(String file) {
		FileReader fileReader = null;
		BufferedReader bufferedReader = null;
		String currentLine = null;
		StringBuilder fileContents = new StringBuilder();
		try {
			fileReader = new FileReader(file);
			bufferedReader = new BufferedReader(fileReader);
			while ((currentLine = bufferedReader.readLine())!=null) {
				fileContents.append(currentLine + "\n");
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				bufferedReader.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return fileContents.toString();		
	}
	

}
