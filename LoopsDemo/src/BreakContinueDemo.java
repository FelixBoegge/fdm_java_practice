import java.util.Scanner;

public class BreakContinueDemo {

	public static void main(String[] args) {
//		for (int i=1; i<=10; i++) {
//			if (i == 5) {
//				continue;
//			}
//			System.out.println(i);
//		}
		
		String password = "";
		String oldPassword = "old password";
		Scanner scanner = new Scanner(System.in);
		
		while (true) {
			System.out.println("Choose a new password of atleast 6 characters");
			password = scanner.nextLine();
			
			if (password.equals(oldPassword)) {
				System.out.println("password is same as old password");
				continue;
			}
			
			if (password.length() >=6 ) {
				break;
			}
			System.out.println("Password is too short");
		}
		System.out.println("Your new password is " + password);
		scanner.close();
	}

}
