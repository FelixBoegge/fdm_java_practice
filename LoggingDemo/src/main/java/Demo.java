
public class Demo {

	public static void main(String[] args) {

		String line = "This is a line of text.";
		String file = "C:\\temp\\file.txt";
		
		FileIO fileIO = new FileIO();
		fileIO.writeLineToFile(line, file);
		
		String fileContents = fileIO.readFromFile(file);
		
		System.out.println(fileContents);

	}

}
