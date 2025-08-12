import java.util.ArrayList;
import java.util.List;

public class FileIOExercise {

	private FileIO fileIO = new FileIO();
	private String userRecordsFile;
	
	public String getUserRecordsFile() {
		return userRecordsFile;
	}
	
	public void setUserRecordsFile(String userRecordsFile) {
		this.userRecordsFile = userRecordsFile;
	}
	
	public int countLetters(String file, char letter) {
		int count = 0;
		String fileContents = fileIO.readFromFile(file);
		char[] characters = fileContents.toCharArray();
		
		for (char character : characters) {
			if (character == letter) {
				count ++;
			}
		}
		return count;
	}
	
	public void registerUser(String name, String address, String email) {
		String record = name + "," + address + "," + email;
		fileIO.writeLineToFile(record, userRecordsFile);
	}
	
	public List<User> getAllUsers() {
		List<User> users = new ArrayList<>();
		
		String fileContents = fileIO.readFromFile(userRecordsFile);
		String[] records = fileContents.split("\n");
		
		for (String record : records) {
			String[] userFields = record.split(",");
			User user = new User(userFields[0], userFields[1], userFields[2]);
			users.add(user);
		}
		return users;
	}
	
	
	
	
}
