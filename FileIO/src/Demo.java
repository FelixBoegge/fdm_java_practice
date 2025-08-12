import java.util.List;

public class Demo {

	public static void main(String[] args) {
		
		FileIOExercise IOexercise = new FileIOExercise();
		
		// user records file for exercises 2&3
		IOexercise.setUserRecordsFile("C:\\temp\\userRecords.csv");
		
//		String line = "This is a line of text.";
//		String file = "C:\\temp\\file.txt";
//		
//		FileIO fileIO = new FileIO();
//		fileIO.writeLineToFile(line, file);
//		
//		String fileContents = fileIO.readFromFile(file);
//		
//		System.out.println(fileContents);
		
		// exercise 1
		int letterCount = IOexercise.countLetters("C:\\temp\\file.txt", 'e');
		System.out.print(letterCount);
		
		// exercise 2
		IOexercise.registerUser("Felix Boegge", "Theodor-Heuss-Str. 166", "felixboegge@googlemail.com");
		IOexercise.registerUser("Yasmym Rodrigues", "Itumbiara Brazil", "y.rodrigues@gmail.com");
		IOexercise.registerUser("Lukas Bjay", "Paris France", "lukas.b@gmx.net");
		
		// exercise 3
		List<User> users = IOexercise.getAllUsers();
		
		for (User user : users) {
			System.out.println(user.getName() + " - " + user.getAddress() + " - " + user.getEmail());
		}
	}

}
