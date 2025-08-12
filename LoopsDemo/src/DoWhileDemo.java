import java.util.Scanner;

public class DoWhileDemo {

	public static void main(String[] args) {
//		int counter = 0;
//		while (counter <= 10) {
//			System.out.println(counter);
//			counter++;
//		}
//		
//		counter = 0;
//		do {
//			System.out.println(counter++);
//		}while(counter <= 10);
		
		Scanner scanner = new Scanner(System.in);
		String password;
		
		do {
			System.out.println("Choose a new password of atleast 6 characters");
			password = scanner.nextLine();
		} while (password.length() < 6);
		
		System.out.println("Your new password is: " + password);
		scanner.close();
	}

}
